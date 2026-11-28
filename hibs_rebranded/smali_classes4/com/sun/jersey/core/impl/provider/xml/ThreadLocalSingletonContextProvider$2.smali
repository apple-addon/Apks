.class Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/Injectable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;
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
.field final synthetic this$0:Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider$2;->this$0:Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;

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
    iget-object v0, p0, Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider$2;->this$0:Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;->access$000(Lcom/sun/jersey/core/impl/provider/xml/ThreadLocalSingletonContextProvider;)Ljava/lang/ThreadLocal;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
