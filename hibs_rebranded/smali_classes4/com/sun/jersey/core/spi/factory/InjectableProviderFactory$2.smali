.class Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->configureProviders(Lcom/sun/jersey/core/spi/component/ProviderServices;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/core/spi/component/ProviderServices$ProviderListener<",
        "Lcom/sun/jersey/spi/inject/InjectableProvider;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$2;->this$0:Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onAdd(Lcom/sun/jersey/spi/inject/InjectableProvider;)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$2;->this$0:Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;

    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory;->add(Lcom/sun/jersey/spi/inject/InjectableProvider;)V

    return-void
.end method

.method public bridge synthetic onAdd(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/sun/jersey/spi/inject/InjectableProvider;

    invoke-virtual {p0, p1}, Lcom/sun/jersey/core/spi/factory/InjectableProviderFactory$2;->onAdd(Lcom/sun/jersey/spi/inject/InjectableProvider;)V

    return-void
.end method
