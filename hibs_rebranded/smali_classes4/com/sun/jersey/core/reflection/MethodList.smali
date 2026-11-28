.class public Lcom/sun/jersey/core/reflection/MethodList;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/sun/jersey/core/reflection/MethodList$Filter;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Lcom/sun/jersey/core/reflection/AnnotatedMethod;",
        ">;"
    }
.end annotation


# instance fields
.field private methods:[Lcom/sun/jersey/core/reflection/AnnotatedMethod;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/core/reflection/MethodList;-><init>(Ljava/lang/Class;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Z)V
    .locals 0

    if-eqz p2, :cond_0

    .line 2
    invoke-static {p1}, Lcom/sun/jersey/core/reflection/MethodList;->getAllDeclaredMethods(Ljava/lang/Class;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lcom/sun/jersey/core/reflection/MethodList;->getMethods(Ljava/lang/Class;)Ljava/util/List;

    move-result-object p1

    :goto_0
    invoke-direct {p0, p1}, Lcom/sun/jersey/core/reflection/MethodList;-><init>(Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/reflect/Method;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/reflect/Method;

    .line 6
    invoke-virtual {v1}, Ljava/lang/reflect/Method;->isBridge()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v1}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Ljava/lang/Object;

    if-eq v2, v3, :cond_0

    .line 7
    new-instance v2, Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    invoke-direct {v2, v1}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;-><init>(Ljava/lang/reflect/Method;)V

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p1

    new-array p1, p1, [Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList;->methods:[Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList;->methods:[Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    return-void
.end method

.method public varargs constructor <init>([Lcom/sun/jersey/core/reflection/AnnotatedMethod;)V
    .locals 0

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList;->methods:[Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    return-void
.end method

.method public varargs constructor <init>([Ljava/lang/reflect/Method;)V
    .locals 6

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, p1, v2

    .line 13
    invoke-virtual {v3}, Ljava/lang/reflect/Method;->isBridge()Z

    move-result v4

    if-nez v4, :cond_0

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->getDeclaringClass()Ljava/lang/Class;

    move-result-object v4

    const-class v5, Ljava/lang/Object;

    if-eq v4, v5, :cond_0

    .line 14
    new-instance v4, Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    invoke-direct {v4, v3}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;-><init>(Ljava/lang/reflect/Method;)V

    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 15
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p1

    new-array p1, p1, [Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList;->methods:[Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    .line 16
    invoke-interface {v0, p1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList;->methods:[Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    return-void
.end method

.method private static getAllDeclaredMethods(Ljava/lang/Class;)Ljava/util/List;
    .locals 2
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
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    :goto_0
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const-class v1, Ljava/lang/Object;

    .line 9
    .line 10
    if-eq p0, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Class;->getDeclaredMethods()[Ljava/lang/reflect/Method;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    return-object v0
.end method

.method private static getMethods(Ljava/lang/Class;)Ljava/util/List;
    .locals 0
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
    invoke-virtual {p0}, Ljava/lang/Class;->getMethods()[Ljava/lang/reflect/Method;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public filter(Lcom/sun/jersey/core/reflection/MethodList$Filter;)Lcom/sun/jersey/core/reflection/MethodList;
    .locals 7

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/sun/jersey/core/reflection/MethodList;->methods:[Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    .line 7
    .line 8
    array-length v2, v1

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    :goto_0
    if-ge v4, v2, :cond_1

    .line 12
    .line 13
    aget-object v5, v1, v4

    .line 14
    .line 15
    invoke-interface {p1, v5}, Lcom/sun/jersey/core/reflection/MethodList$Filter;->keep(Lcom/sun/jersey/core/reflection/AnnotatedMethod;)Z

    .line 16
    .line 17
    .line 18
    move-result v6

    .line 19
    if-eqz v6, :cond_0

    .line 20
    .line 21
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    new-instance p1, Lcom/sun/jersey/core/reflection/MethodList;

    .line 28
    .line 29
    new-array v1, v3, [Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, [Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    .line 36
    .line 37
    invoke-direct {p1, v0}, Lcom/sun/jersey/core/reflection/MethodList;-><init>([Lcom/sun/jersey/core/reflection/AnnotatedMethod;)V

    .line 38
    .line 39
    .line 40
    return-object p1
.end method

.method public hasAnnotation(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/sun/jersey/core/reflection/MethodList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/reflection/MethodList$5;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/core/reflection/MethodList$5;-><init>(Lcom/sun/jersey/core/reflection/MethodList;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->filter(Lcom/sun/jersey/core/reflection/MethodList$Filter;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public hasMetaAnnotation(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/sun/jersey/core/reflection/MethodList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/reflection/MethodList$6;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/core/reflection/MethodList$6;-><init>(Lcom/sun/jersey/core/reflection/MethodList;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->filter(Lcom/sun/jersey/core/reflection/MethodList$Filter;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public hasNotAnnotation(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/sun/jersey/core/reflection/MethodList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/reflection/MethodList$7;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/core/reflection/MethodList$7;-><init>(Lcom/sun/jersey/core/reflection/MethodList;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->filter(Lcom/sun/jersey/core/reflection/MethodList$Filter;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public hasNotMetaAnnotation(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "Lcom/sun/jersey/core/reflection/MethodList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/reflection/MethodList$8;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/core/reflection/MethodList$8;-><init>(Lcom/sun/jersey/core/reflection/MethodList;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->filter(Lcom/sun/jersey/core/reflection/MethodList$Filter;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public hasNumParams(I)Lcom/sun/jersey/core/reflection/MethodList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/annotation/Annotation;",
            ">(I)",
            "Lcom/sun/jersey/core/reflection/MethodList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/reflection/MethodList$2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/core/reflection/MethodList$2;-><init>(Lcom/sun/jersey/core/reflection/MethodList;I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->filter(Lcom/sun/jersey/core/reflection/MethodList$Filter;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public hasReturnType(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "*>;)",
            "Lcom/sun/jersey/core/reflection/MethodList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/reflection/MethodList$3;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/core/reflection/MethodList$3;-><init>(Lcom/sun/jersey/core/reflection/MethodList;Ljava/lang/Class;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->filter(Lcom/sun/jersey/core/reflection/MethodList$Filter;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public isNotPublic()Lcom/sun/jersey/core/reflection/MethodList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/annotation/Annotation;",
            ">()",
            "Lcom/sun/jersey/core/reflection/MethodList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/reflection/MethodList$1;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/sun/jersey/core/reflection/MethodList$1;-><init>(Lcom/sun/jersey/core/reflection/MethodList;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->filter(Lcom/sun/jersey/core/reflection/MethodList$Filter;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/sun/jersey/core/reflection/AnnotatedMethod;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/reflection/MethodList;->methods:[Lcom/sun/jersey/core/reflection/AnnotatedMethod;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public nameStartsWith(Ljava/lang/String;)Lcom/sun/jersey/core/reflection/MethodList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/String;",
            ")",
            "Lcom/sun/jersey/core/reflection/MethodList;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/sun/jersey/core/reflection/MethodList$4;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/sun/jersey/core/reflection/MethodList$4;-><init>(Lcom/sun/jersey/core/reflection/MethodList;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/sun/jersey/core/reflection/MethodList;->filter(Lcom/sun/jersey/core/reflection/MethodList$Filter;)Lcom/sun/jersey/core/reflection/MethodList;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
