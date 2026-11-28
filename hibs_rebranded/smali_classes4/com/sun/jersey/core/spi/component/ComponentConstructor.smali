.class public Lcom/sun/jersey/core/spi/component/ComponentConstructor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorComparator;,
        Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final c:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final ci:Lcom/sun/jersey/core/spi/component/ComponentInjector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/sun/jersey/core/spi/component/ComponentInjector<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

.field private final postConstructs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/reflect/Method;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/InjectableProviderContext;Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentInjector;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/spi/inject/InjectableProviderContext;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lcom/sun/jersey/core/spi/component/ComponentInjector<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->ci:Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 9
    .line 10
    invoke-static {p2}, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->getPostConstructMethods(Ljava/lang/Class;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->postConstructs:Ljava/util/List;

    .line 15
    .line 16
    return-void
.end method

.method private _getInstance()Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InstantiationException;,
            Ljava/lang/IllegalAccessException;,
            Ljava/lang/IllegalArgumentException;,
            Ljava/lang/reflect/InvocationTargetException;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->getConstructor()Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    invoke-static {v0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$000(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    goto :goto_2

    .line 18
    :cond_0
    invoke-static {v0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$000(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    const/4 v1, 0x0

    .line 31
    :goto_0
    invoke-static {v0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$000(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/util/List;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-ge v1, v3, :cond_2

    .line 40
    .line 41
    invoke-static {v0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$000(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    if-nez v3, :cond_1

    .line 50
    .line 51
    invoke-static {v0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$100(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/lang/reflect/Constructor;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    invoke-static {v3, v1}, Lcom/sun/jersey/spi/inject/Errors;->missingDependency(Ljava/lang/reflect/Constructor;I)V

    .line 56
    .line 57
    .line 58
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-static {v0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$000(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/util/List;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    new-array v1, v1, [Ljava/lang/Object;

    .line 70
    .line 71
    invoke-static {v0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$000(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    if-eqz v4, :cond_4

    .line 84
    .line 85
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    check-cast v4, Lcom/sun/jersey/spi/inject/Injectable;

    .line 90
    .line 91
    if-eqz v4, :cond_3

    .line 92
    .line 93
    add-int/lit8 v5, v2, 0x1

    .line 94
    .line 95
    invoke-interface {v4}, Lcom/sun/jersey/spi/inject/Injectable;->getValue()Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    aput-object v4, v1, v2

    .line 100
    .line 101
    move v2, v5

    .line 102
    goto :goto_1

    .line 103
    :cond_4
    invoke-static {v0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$100(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/lang/reflect/Constructor;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    return-object v0

    .line 112
    :cond_5
    :goto_2
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 113
    .line 114
    invoke-virtual {v0}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    return-object v0
.end method

.method private getConstructor()Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair<",
            "TT;>;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Class;->getConstructors()[Ljava/lang/reflect/Constructor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    array-length v1, v1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    return-object v2

    .line 14
    :cond_0
    new-instance v1, Ljava/util/TreeSet;

    .line 15
    .line 16
    new-instance v3, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorComparator;

    .line 17
    .line 18
    invoke-direct {v3, v2}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorComparator;-><init>(Lcom/sun/jersey/core/spi/component/ComponentConstructor$1;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v1, v3}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    .line 22
    .line 23
    .line 24
    new-instance v3, Lcom/sun/jersey/core/spi/component/AnnotatedContext;

    .line 25
    .line 26
    invoke-direct {v3}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;-><init>()V

    .line 27
    .line 28
    .line 29
    iget-object v4, v0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/Class;->getConstructors()[Ljava/lang/reflect/Constructor;

    .line 32
    .line 33
    .line 34
    move-result-object v10

    .line 35
    array-length v11, v10

    .line 36
    const/4 v12, 0x0

    .line 37
    const/4 v13, 0x0

    .line 38
    :goto_0
    if-ge v13, v11, :cond_3

    .line 39
    .line 40
    aget-object v14, v10, v13

    .line 41
    .line 42
    new-instance v15, Ljava/util/ArrayList;

    .line 43
    .line 44
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v14}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    array-length v9, v4

    .line 52
    invoke-virtual {v3, v14}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->setAccessibleObject(Ljava/lang/reflect/AccessibleObject;)V

    .line 53
    .line 54
    .line 55
    const/4 v8, 0x0

    .line 56
    :goto_1
    if-ge v8, v9, :cond_2

    .line 57
    .line 58
    invoke-virtual {v14}, Ljava/lang/reflect/Constructor;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    aget-object v16, v4, v8

    .line 63
    .line 64
    invoke-virtual {v14}, Ljava/lang/reflect/Constructor;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    aget-object v7, v4, v8

    .line 69
    .line 70
    invoke-virtual {v3, v7}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->setAnnotations([Ljava/lang/annotation/Annotation;)V

    .line 71
    .line 72
    .line 73
    array-length v6, v7

    .line 74
    move-object v4, v2

    .line 75
    const/4 v5, 0x0

    .line 76
    :goto_2
    if-ge v5, v6, :cond_1

    .line 77
    .line 78
    aget-object v17, v7, v5

    .line 79
    .line 80
    iget-object v4, v0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->ipc:Lcom/sun/jersey/spi/inject/InjectableProviderContext;

    .line 81
    .line 82
    invoke-interface/range {v17 .. v17}, Ljava/lang/annotation/Annotation;->annotationType()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    move-result-object v18

    .line 86
    sget-object v19, Lcom/sun/jersey/core/spi/component/ComponentScope;->UNDEFINED_SINGLETON:Ljava/util/List;

    .line 87
    .line 88
    move/from16 v20, v5

    .line 89
    .line 90
    move-object/from16 v5, v18

    .line 91
    .line 92
    move/from16 v18, v6

    .line 93
    .line 94
    move-object v6, v3

    .line 95
    move-object/from16 v21, v7

    .line 96
    .line 97
    move-object/from16 v7, v17

    .line 98
    .line 99
    move/from16 v17, v8

    .line 100
    .line 101
    move-object/from16 v8, v16

    .line 102
    .line 103
    move/from16 v22, v9

    .line 104
    .line 105
    move-object/from16 v9, v19

    .line 106
    .line 107
    invoke-interface/range {v4 .. v9}, Lcom/sun/jersey/spi/inject/InjectableProviderContext;->getInjectable(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;Ljava/util/List;)Lcom/sun/jersey/spi/inject/Injectable;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    add-int/lit8 v5, v20, 0x1

    .line 112
    .line 113
    move/from16 v8, v17

    .line 114
    .line 115
    move/from16 v6, v18

    .line 116
    .line 117
    move-object/from16 v7, v21

    .line 118
    .line 119
    move/from16 v9, v22

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_1
    move/from16 v17, v8

    .line 123
    .line 124
    move/from16 v22, v9

    .line 125
    .line 126
    invoke-interface {v15, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    add-int/lit8 v8, v17, 0x1

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_2
    new-instance v4, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;

    .line 133
    .line 134
    invoke-direct {v4, v14, v15, v2}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;-><init>(Ljava/lang/reflect/Constructor;Ljava/util/List;Lcom/sun/jersey/core/spi/component/ComponentConstructor$1;)V

    .line 135
    .line 136
    .line 137
    invoke-interface {v1, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    add-int/lit8 v13, v13, 0x1

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_3
    invoke-interface {v1}, Ljava/util/SortedSet;->first()Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    check-cast v1, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;

    .line 148
    .line 149
    return-object v1
.end method

.method private static getPostConstructMethods(Ljava/lang/Class;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/reflect/Method;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "javax.annotation.PostConstruct"

    .line 2
    .line 3
    invoke-static {v0}, Lcom/sun/jersey/core/reflection/ReflectionHelper;->classForName(Ljava/lang/String;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/util/LinkedList;

    .line 8
    .line 9
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v2, Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 15
    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    new-instance v3, Lcom/sun/jersey/core/reflection/MethodList;

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    invoke-direct {v3, p0, v4}, Lcom/sun/jersey/core/reflection/MethodList;-><init>(Ljava/lang/Class;Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3, v0}, Lcom/sun/jersey/core/reflection/MethodList;->hasAnnotation(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->hasNumParams(I)Lcom/sun/jersey/core/reflection/MethodList;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    sget-object v0, Ljava/lang/Void;->TYPE:Ljava/lang/Class;

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->hasReturnType(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Lcom/sun/jersey/core/reflection/MethodList;->iterator()Ljava/util/Iterator;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    .line 55
    .line 56
    invoke-virtual {v0}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getMethod()Ljava/lang/reflect/Method;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v2, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    if-eqz v3, :cond_0

    .line 69
    .line 70
    invoke-static {v0}, Lcom/sun/jersey/core/reflection/ReflectionHelper;->setAccessibleMethod(Ljava/lang/reflect/Method;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_1
    return-object v1
.end method


# virtual methods
.method public getInstance()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InstantiationException;,
            Ljava/lang/IllegalAccessException;,
            Ljava/lang/IllegalArgumentException;,
            Ljava/lang/reflect/InvocationTargetException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getModifiers()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-nez v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 14
    .line 15
    invoke-static {v1}, Lcom/sun/jersey/spi/inject/Errors;->nonPublicClass(Ljava/lang/Class;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isInterface(I)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 31
    .line 32
    invoke-static {v1}, Lcom/sun/jersey/spi/inject/Errors;->interfaceClass(Ljava/lang/Class;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 37
    .line 38
    invoke-static {v1}, Lcom/sun/jersey/spi/inject/Errors;->abstractClass(Ljava/lang/Class;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_0
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 42
    .line 43
    invoke-virtual {v1}, Ljava/lang/Class;->getEnclosingClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    if-eqz v1, :cond_3

    .line 48
    .line 49
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_3

    .line 54
    .line 55
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 56
    .line 57
    invoke-static {v1}, Lcom/sun/jersey/spi/inject/Errors;->innerClass(Ljava/lang/Class;)V

    .line 58
    .line 59
    .line 60
    :cond_3
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_4

    .line 65
    .line 66
    invoke-static {v0}, Ljava/lang/reflect/Modifier;->isAbstract(I)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_4

    .line 71
    .line 72
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Class;->getConstructors()[Ljava/lang/reflect/Constructor;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    array-length v0, v0

    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->c:Ljava/lang/Class;

    .line 82
    .line 83
    invoke-static {v0}, Lcom/sun/jersey/spi/inject/Errors;->nonPublicConstructor(Ljava/lang/Class;)V

    .line 84
    .line 85
    .line 86
    :cond_4
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->_getInstance()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->ci:Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 91
    .line 92
    invoke-virtual {v1, v0}, Lcom/sun/jersey/core/spi/component/ComponentInjector;->inject(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor;->postConstructs:Ljava/util/List;

    .line 96
    .line 97
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    if-eqz v2, :cond_5

    .line 106
    .line 107
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    check-cast v2, Ljava/lang/reflect/Method;

    .line 112
    .line 113
    const/4 v3, 0x0

    .line 114
    new-array v3, v3, [Ljava/lang/Object;

    .line 115
    .line 116
    invoke-virtual {v2, v0, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    goto :goto_1

    .line 120
    :cond_5
    return-object v0
.end method
