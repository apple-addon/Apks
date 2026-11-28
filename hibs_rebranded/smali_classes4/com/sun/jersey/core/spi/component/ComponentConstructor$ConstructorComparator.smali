.class Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorComparator;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/component/ComponentConstructor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ConstructorComparator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair<",
        "TT;>;>;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/core/spi/component/ComponentConstructor$1;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorComparator;-><init>()V

    return-void
.end method


# virtual methods
.method public compare(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)I
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair<",
            "TT;>;",
            "Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair<",
            "TT;>;)I"
        }
    .end annotation

    .line 2
    invoke-static {p1}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$000(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ljava/util/Collections;->frequency(Ljava/util/Collection;Ljava/lang/Object;)I

    move-result v0

    invoke-static {p2}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$000(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/util/List;

    move-result-object v2

    invoke-static {v2, v1}, Ljava/util/Collections;->frequency(Ljava/util/Collection;Ljava/lang/Object;)I

    move-result v1

    sub-int/2addr v0, v1

    if-eqz v0, :cond_0

    return v0

    .line 3
    :cond_0
    invoke-static {p2}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$100(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/lang/reflect/Constructor;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object p2

    array-length p2, p2

    invoke-static {p1}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->access$100(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/lang/reflect/Constructor;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/reflect/Constructor;->getParameterTypes()[Ljava/lang/Class;

    move-result-object p1

    array-length p1, p1

    sub-int/2addr p2, p1

    return p2
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;

    check-cast p2, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;

    invoke-virtual {p0, p1, p2}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorComparator;->compare(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)I

    move-result p1

    return p1
.end method
