##1. ID Generation using  strategy = GenerationType.SEQUENCE,

The below code shows how the primary keys can be generated using a custom sequence created using @SequenceGenerator

```java

@Id
@GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = "author_sequence"
)
@SequenceGenerator(
        name = "author_sequence",
        sequenceName = "author_sequence",
        allocationSize = 1
)
private Integer id;
```


##2. ID Generation using   strategy = GenerationType.TABLE
```java
   @Id
    @GeneratedValue(
            strategy = GenerationType.TABLE,
            generator = "author_id_gen"
    )
    @TableGenerator(
            name = "author_id_gen",
            table = "id_generator",
            pkColumnName = "id_name",
            valueColumnName = "id_value",
            allocationSize = 1
    )
    private Integer id;
```

##3. ID Generation using   strategy = GenerationType.TABLE