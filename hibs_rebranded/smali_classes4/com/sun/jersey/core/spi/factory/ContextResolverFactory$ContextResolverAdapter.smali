.class final Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljavax/ws/rs/ext/ContextResolver;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ContextResolverAdapter"
.end annotation


# instance fields
.field private final cra:[Ljavax/ws/rs/ext/ContextResolver;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/ContextResolver;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    new-array v0, v0, [Ljavax/ws/rs/ext/ContextResolver;

    invoke-interface {p1, v0}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljavax/ws/rs/ext/ContextResolver;

    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;->cra:[Ljavax/ws/rs/ext/ContextResolver;

    return-void
.end method

.method public varargs constructor <init>([Ljavax/ws/rs/ext/ContextResolver;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;->removeNull([Ljavax/ws/rs/ext/ContextResolver;)Ljava/util/List;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;-><init>(Ljava/util/List;)V

    return-void
.end method

.method private static varargs removeNull([Ljavax/ws/rs/ext/ContextResolver;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljavax/ws/rs/ext/ContextResolver;",
            ")",
            "Ljava/util/List<",
            "Ljavax/ws/rs/ext/ContextResolver;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    array-length v1, p0

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    array-length v1, p0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 10
    .line 11
    aget-object v3, p0, v2

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return-object v0
.end method


# virtual methods
.method public getContext(Ljava/lang/Class;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;->cra:[Ljavax/ws/rs/ext/ContextResolver;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_1

    .line 6
    .line 7
    aget-object v3, v0, v2

    .line 8
    .line 9
    invoke-interface {v3, p1}, Ljavax/ws/rs/ext/ContextResolver;->getContext(Ljava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    return-object v3

    .line 16
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p1, 0x0

    .line 20
    return-object p1
.end method

.method public reduce()Ljavax/ws/rs/ext/ContextResolver;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$ContextResolverAdapter;->cra:[Ljavax/ws/rs/ext/ContextResolver;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    invoke-static {}, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory;->access$200()Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$NullContextResolverAdapter;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0

    .line 11
    :cond_0
    array-length v1, v0

    .line 12
    const/4 v2, 0x1

    .line 13
    if-ne v1, v2, :cond_1

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    aget-object v0, v0, v1

    .line 17
    .line 18
    return-object v0

    .line 19
    :cond_1
    return-object p0
.end method
