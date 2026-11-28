.class Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/spi/component/ComponentConstructor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ConstructorInjectablePair"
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
.field private final con:Ljava/lang/reflect/Constructor;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/reflect/Constructor<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final is:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/sun/jersey/spi/inject/Injectable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/lang/reflect/Constructor;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Constructor<",
            "TT;>;",
            "Ljava/util/List<",
            "Lcom/sun/jersey/spi/inject/Injectable;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->con:Ljava/lang/reflect/Constructor;

    .line 4
    iput-object p2, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->is:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/reflect/Constructor;Ljava/util/List;Lcom/sun/jersey/core/spi/component/ComponentConstructor$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;-><init>(Ljava/lang/reflect/Constructor;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic access$000(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->is:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$100(Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;)Ljava/lang/reflect/Constructor;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/sun/jersey/core/spi/component/ComponentConstructor$ConstructorInjectablePair;->con:Ljava/lang/reflect/Constructor;

    .line 2
    .line 3
    return-object p0
.end method
