.class Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "State"
.end annotation


# instance fields
.field algorithm:Ljava/lang/String;

.field counter:I

.field domain:Ljava/lang/String;

.field nextNonce:Ljava/lang/String;

.field opaque:Ljava/lang/String;

.field qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

.field realm:Ljava/lang/String;

.field final synthetic this$0:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;


# direct methods
.method private constructor <init>(Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->this$0:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->qop:Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$QOP;

    const/4 p1, 0x1

    .line 3
    iput p1, p0, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;->counter:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$1;)V
    .locals 0

    .line 4
    invoke-direct {p0, p1}, Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter$State;-><init>(Lcom/sun/jersey/api/client/filter/HTTPDigestAuthFilter;)V

    return-void
.end method
