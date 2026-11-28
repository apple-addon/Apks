.class public final Lru/rustore/sdk/pay/internal/bt;
.super Ljava/lang/Object;
.source "_"


# direct methods
.method public static final a(Ljava/net/URL;)Ljavax/net/ssl/HostnameVerifier;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lׅ/wb2;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lׅ/wb2;-><init>(Ljava/net/URL;I)V

    return-object v0
.end method

.method public static final a(Ljava/net/URL;Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 0

    .line 2
    invoke-virtual {p0}, Ljava/net/URL;->getHost()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method
