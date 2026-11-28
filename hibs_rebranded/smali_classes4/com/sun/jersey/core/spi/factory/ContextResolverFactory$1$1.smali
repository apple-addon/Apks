.class Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$1;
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


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1$1;->this$1:Lcom/sun/jersey/core/spi/factory/ContextResolverFactory$1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getValue()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
