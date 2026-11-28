.class Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/Injectable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/inject/Injectable<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider$1;->this$0:Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;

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
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider$1;->this$0:Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;->access$000(Lcom/sun/jersey/core/impl/provider/xml/LazySingletonContextProvider;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
