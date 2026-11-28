.class Lcom/sun/jersey/api/client/Client$2;
.super Lcom/sun/jersey/core/util/LazyVal;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/Client;->init(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/sun/jersey/core/util/LazyVal<",
        "Ljava/util/concurrent/ExecutorService;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/Client;

.field final synthetic val$threadpoolSize:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/Client;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/Client$2;->this$0:Lcom/sun/jersey/api/client/Client;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/Client$2;->val$threadpoolSize:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/sun/jersey/core/util/LazyVal;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic instance()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/Client$2;->instance()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    return-object v0
.end method

.method public instance()Ljava/util/concurrent/ExecutorService;
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client$2;->val$threadpoolSize:Ljava/lang/Object;

    if-eqz v0, :cond_0

    instance-of v1, v0, Ljava/lang/Integer;

    if-eqz v1, :cond_0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-lez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client$2;->val$threadpoolSize:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newFixedThreadPool(I)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    return-object v0

    .line 4
    :cond_0
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    return-object v0
.end method
