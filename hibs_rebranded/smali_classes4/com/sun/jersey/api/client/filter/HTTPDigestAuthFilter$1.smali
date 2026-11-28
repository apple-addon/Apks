.class Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$1;
.super Ljava/lang/ThreadLocal;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/ThreadLocal<",
        "Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$1;->this$0:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/ThreadLocal;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public initialValue()Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;
    .locals 3

    .line 2
    new-instance v0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    iget-object v1, p0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$1;->this$0:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;-><init>(Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$1;)V

    return-object v0
.end method

.method public bridge synthetic initialValue()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$1;->initialValue()Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;

    move-result-object v0

    return-object v0
.end method
