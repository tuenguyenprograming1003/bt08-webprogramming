package com.example.graphqlshop.controller;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.example.graphqlshop.dto.CategoryInput;
import com.example.graphqlshop.dto.ProductInput;
import com.example.graphqlshop.dto.UserInput;
import com.example.graphqlshop.model.Category;
import com.example.graphqlshop.model.Product;
import com.example.graphqlshop.model.User;
import com.example.graphqlshop.repository.CategoryRepository;
import com.example.graphqlshop.repository.ProductRepository;
import com.example.graphqlshop.repository.UserRepository;

@Controller
public class GraphQLController {

    private final ProductRepository productRepo;
    private final UserRepository userRepo;
    private final CategoryRepository categoryRepo;

    public GraphQLController(ProductRepository productRepo, UserRepository userRepo, CategoryRepository categoryRepo){
        this.productRepo = productRepo;
        this.userRepo = userRepo;
        this.categoryRepo = categoryRepo;
    }

    @QueryMapping
    public List<Product> productsSortedByPrice(){
        return productRepo.findAllByOrderByPriceAsc();
    }

    @QueryMapping
    public List<Product> productsByCategory(@Argument Long categoryId){
        return productRepo.findByCategoriesId(categoryId);
    }

    @QueryMapping
    public List<Product> products(){ return productRepo.findAll(); }

    @QueryMapping
    public Product product(@Argument Long id){
        return productRepo.findById(id).orElse(null);
    }

    @QueryMapping
    public List<User> users(){ return userRepo.findAll(); }

    @QueryMapping
    public User user(@Argument Long id){ return userRepo.findById(id).orElse(null); }

    @QueryMapping
    public List<Category> categories(){ return categoryRepo.findAll(); }

    @MutationMapping
    public User createUser(@Argument UserInput input){
        User u = new User();
        u.setFullname(input.getFullname());
        u.setEmail(input.getEmail());
        u.setPassword(input.getPassword());
        u.setPhone(input.getPhone());
        if(input.getCategoryIds()!=null){
            Set<Category> cats = new HashSet<>();
            for(Long cid: input.getCategoryIds()){
                categoryRepo.findById(cid).ifPresent(cats::add);
            }
            u.setCategories(cats);
        }
        return userRepo.save(u);
    }

    @MutationMapping
    public Category createCategory(@Argument CategoryInput input){
        Category c = new Category();
        c.setName(input.getName());
        c.setImages(input.getImages());
        if(input.getProductIds()!=null){
            Set<Product> ps = new HashSet<>();
            for(Long pid: input.getProductIds()){
                productRepo.findById(pid).ifPresent(ps::add);
            }
            c.setProducts(ps);
        }
        return categoryRepo.save(c);
    }

    @MutationMapping
    public Product createProduct(@Argument ProductInput input){
        Product p = new Product();
        p.setTitle(input.getTitle());
        p.setQuantity(input.getQuantity());
        p.setDesc(input.getDesc());
        p.setPrice(input.getPrice());
        if(input.getOwnerId()!=null){
            userRepo.findById(input.getOwnerId()).ifPresent(p::setOwner);
        }
        if(input.getCategoryIds()!=null){
            Set<Category> cats = new HashSet<>();
            for(Long cid: input.getCategoryIds()){
                categoryRepo.findById(cid).ifPresent(cats::add);
            }
            p.setCategories(cats);
        }
        return productRepo.save(p);
    }

    @QueryMapping
    public Category category(@Argument Long id){
        return categoryRepo.findById(id).orElse(null);
    }

    @MutationMapping
    public User updateUser(@Argument Long id, @Argument UserInput input){
        Optional<User> ou = userRepo.findById(id);
        if(!ou.isPresent()) return null;
        User u = ou.get();
        u.setFullname(input.getFullname());
        u.setEmail(input.getEmail());
        u.setPassword(input.getPassword());
        u.setPhone(input.getPhone());
        if(input.getCategoryIds()!=null){
            Set<Category> cats = new HashSet<>();
            for(Long cid: input.getCategoryIds()){
                categoryRepo.findById(cid).ifPresent(cats::add);
            }
            u.setCategories(cats);
        }
        return userRepo.save(u);
    }

    @MutationMapping
    public Boolean deleteUser(@Argument Long id){
        if(userRepo.existsById(id)){
            userRepo.deleteById(id);
            return true;
        }
        return false;
    }

    @MutationMapping
    public Category updateCategory(@Argument Long id, @Argument CategoryInput input){
        Optional<Category> oc = categoryRepo.findById(id);
        if(!oc.isPresent()) return null;
        Category c = oc.get();
        c.setName(input.getName());
        c.setImages(input.getImages());
        if(input.getProductIds()!=null){
            Set<Product> ps = new HashSet<>();
            for(Long pid: input.getProductIds()){
                productRepo.findById(pid).ifPresent(ps::add);
            }
            c.setProducts(ps);
        }
        return categoryRepo.save(c);
    }

    @MutationMapping
    public Boolean deleteCategory(@Argument Long id){
        if(categoryRepo.existsById(id)){
            categoryRepo.deleteById(id);
            return true;
        }
        return false;
    }

    @MutationMapping
    public Product updateProduct(@Argument Long id, @Argument ProductInput input){
        Optional<Product> op = productRepo.findById(id);
        if(!op.isPresent()) return null;
        Product p = op.get();
        p.setTitle(input.getTitle());
        p.setQuantity(input.getQuantity());
        p.setDesc(input.getDesc());
        p.setPrice(input.getPrice());
        if(input.getOwnerId()!=null){
            userRepo.findById(input.getOwnerId()).ifPresent(p::setOwner);
        } else {
            p.setOwner(null);
        }
        if(input.getCategoryIds()!=null){
            Set<Category> cats = new HashSet<>();
            for(Long cid: input.getCategoryIds()){
                categoryRepo.findById(cid).ifPresent(cats::add);
            }
            p.setCategories(cats);
        }
        return productRepo.save(p);
    }

    @MutationMapping
    public Boolean deleteProduct(@Argument Long id){
        if(productRepo.existsById(id)){
            productRepo.deleteById(id);
            return true;
        }
        return false;
    }

    // update and delete can be implemented similarly; omitted for brevity
}
