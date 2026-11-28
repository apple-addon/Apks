.class Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/Injectable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;

.field final synthetic val$cr:Ljavax/ws/rs/ext/ContextResolver;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;Ljavax/ws/rs/ext/ContextResolver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$2;->this$1:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$2;->val$cr:Ljavax/ws/rs/ext/ContextResolver;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$2;->val$cr:Ljavax/ws/rs/ext/ContextResolver;

    .line 2
    .line 3
    return-object v0
.end method
