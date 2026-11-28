.class Lcom/sun/jersey/api/client/Client$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/Errors$Closure;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/Client;-><init>(Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/inject/Errors$Closure<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/Client;

.field final synthetic val$config:Lcom/sun/jersey/api/client/config/ClientConfig;

.field final synthetic val$provider:Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;

.field final synthetic val$root:Lcom/sun/jersey/api/client/ClientHandler;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/Client$1;->this$0:Lcom/sun/jersey/api/client/Client;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/Client$1;->val$root:Lcom/sun/jersey/api/client/ClientHandler;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/sun/jersey/api/client/Client$1;->val$config:Lcom/sun/jersey/api/client/config/ClientConfig;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/sun/jersey/api/client/Client$1;->val$provider:Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic f()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/Client$1;->f()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method

.method public f()Ljava/lang/Void;
    .locals 4

    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Lcom/sun/jersey/spi/inject/Errors;->setReportMissingDependentFieldOrMethod(Z)V

    .line 3
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client$1;->this$0:Lcom/sun/jersey/api/client/Client;

    iget-object v1, p0, Lcom/sun/jersey/api/client/Client$1;->val$root:Lcom/sun/jersey/api/client/ClientHandler;

    iget-object v2, p0, Lcom/sun/jersey/api/client/Client$1;->val$config:Lcom/sun/jersey/api/client/config/ClientConfig;

    iget-object v3, p0, Lcom/sun/jersey/api/client/Client$1;->val$provider:Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;

    invoke-static {v0, v1, v2, v3}, Lcom/sun/jersey/api/client/Client;->access$000(Lcom/sun/jersey/api/client/Client;Lcom/sun/jersey/api/client/ClientHandler;Lcom/sun/jersey/api/client/config/ClientConfig;Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProviderFactory;)V

    const/4 v0, 0x0

    return-object v0
.end method
