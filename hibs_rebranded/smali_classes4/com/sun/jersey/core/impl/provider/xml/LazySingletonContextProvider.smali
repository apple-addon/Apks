.class public abstract Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/InjectableProvider;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/inject/InjectableProvider<",
        "Ljavax/ws/rs/core/Context;",
        "Ljava/lang/reflect/Type;",
        ">;"
    }
.end annotation


# instance fields
.field private final rf:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final t:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->rf:Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    .line 11
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->t:Ljava/lang/Class;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic access$000(Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private get()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->rf:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->getInstance()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->rf:Ljava/util/concurrent/atomic/AtomicReference;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-static {v1, v2, v0}, Landroidx/lifecycle/v;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->rf:Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_0
    return-object v0
.end method


# virtual methods
.method public bridge synthetic getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljava/lang/annotation/Annotation;Ljava/lang/Object;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 0

    .line 1
    check-cast p2, Ljavax/ws/rs/core/Context;

    check-cast p3, Ljava/lang/reflect/Type;

    invoke-virtual {p0, p1, p2, p3}, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;

    move-result-object p1

    return-object p1
.end method

.method public getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/sun/jersey/core/spi/component/ComponentContext;",
            "Ljavax/ws/rs/core/Context;",
            "Ljava/lang/reflect/Type;",
            ")",
            "Lcom/sun/jersey/spi/inject/Injectable<",
            "TT;>;"
        }
    .end annotation

    .line 2
    iget-object p1, p0, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->t:Ljava/lang/Class;

    if-ne p3, p1, :cond_0

    .line 3
    new-instance p1, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider$1;

    invoke-direct {p1, p0}, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider$1;-><init>(Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;)V

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public abstract getInstance()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation
.end method

.method public getScope()Lcom/sun/jersey/core/spi/component/ComponentScope;
    .locals 1

    .line 1
    sget-object v0, Lcom/sun/jersey/core/spi/component/ComponentScope;->Singleton:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 2
    .line 3
    return-object v0
.end method
