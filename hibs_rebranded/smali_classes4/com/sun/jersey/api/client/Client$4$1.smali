.class Lcom/sun/jersey/api/client/Client$4$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/spi/inject/Injectable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/api/client/Client$4;->getInjectable(Lcom/sun/jersey/core/spi/component/ComponentContext;Ljavax/ws/rs/core/Context;Ljava/lang/reflect/Type;)Lcom/sun/jersey/spi/inject/Injectable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/sun/jersey/spi/inject/Injectable<",
        "Lcom/sun/jersey/spi/inject/Injectable;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lcom/sun/jersey/api/client/Client$4;

.field final synthetic val$i:Lcom/sun/jersey/spi/inject/Injectable;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/Client$4;Lcom/sun/jersey/spi/inject/Injectable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/Client$4$1;->this$1:Lcom/sun/jersey/api/client/Client$4;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/api/client/Client$4$1;->val$i:Lcom/sun/jersey/spi/inject/Injectable;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getValue()Lcom/sun/jersey/spi/inject/Injectable;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/sun/jersey/api/client/Client$4$1;->val$i:Lcom/sun/jersey/spi/inject/Injectable;

    return-object v0
.end method

.method public bridge synthetic getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/Client$4$1;->getValue()Lcom/sun/jersey/spi/inject/Injectable;

    move-result-object v0

    return-object v0
.end method
