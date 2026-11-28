.class public final synthetic Lׅ/wb2;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljavax/net/ssl/HostnameVerifier;


# instance fields
.field public final synthetic B:Ljava/net/URL;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Ljava/net/URL;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/wb2;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/wb2;->B:Ljava/net/URL;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 1

    .line 1
    iget v0, p0, Lׅ/wb2;->В:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/wb2;->B:Ljava/net/URL;

    .line 7
    .line 8
    invoke-static {v0, p1, p2}, Lru/rustore/sdk/metrics/internal/w;->a(Ljava/net/URL;Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1

    .line 13
    :pswitch_0
    iget-object v0, p0, Lׅ/wb2;->B:Ljava/net/URL;

    .line 14
    .line 15
    invoke-static {v0, p1, p2}, Lru/rustore/sdk/pay/internal/bt;->a(Ljava/net/URL;Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
