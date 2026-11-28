.class Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProcessor;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;->get(Ljava/lang/Class;Lcom/sun/jersey/core/spi/component/ComponentScope;)Lcom/sun/jersey/core/spi/component/ioc/IoCComponentProcessor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;

.field final synthetic val$ci:Lcom/sun/jersey/core/spi/component/ComponentInjector;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;Lcom/sun/jersey/core/spi/component/ComponentInjector;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl$1;->this$1:Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl$1;->val$ci:Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public postConstruct(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client$ComponentProcessorFactoryImpl$1;->val$ci:Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/sun/jersey/core/spi/component/ComponentInjector;->inject(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public preConstruct()V
    .locals 0

    return-void
.end method
