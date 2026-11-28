.class public final synthetic Lsb/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljavax/net/ssl/HostnameVerifier;


# instance fields
.field public final synthetic a:Ljavax/net/ssl/HostnameVerifier;


# direct methods
.method public synthetic constructor <init>(Ljavax/net/ssl/HostnameVerifier;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lsb/j;->a:Ljavax/net/ssl/HostnameVerifier;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 5

    .line 1
    const-string v0, "1.2.840.113635.100.6.27.2"

    .line 2
    .line 3
    const-string v1, "1.2.840.113635.100.6.2.12"

    .line 4
    .line 5
    const-string v2, "get(...)"

    .line 6
    .line 7
    iget-object p0, p0, Lsb/j;->a:Ljavax/net/ssl/HostnameVerifier;

    .line 8
    .line 9
    invoke-interface {p0, p1, p2}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v3, 0x0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    goto :goto_3

    .line 17
    :cond_0
    const-string p0, "gsd.apple.com"

    .line 18
    .line 19
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    const/4 p1, 0x1

    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_1
    :try_start_0
    invoke-interface {p2}, Ljavax/net/ssl/SSLSession;->getPeerCertificates()[Ljava/security/cert/Certificate;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    array-length p2, p0

    .line 32
    const/4 v4, 0x2

    .line 33
    if-ge p2, v4, :cond_2

    .line 34
    .line 35
    goto :goto_3

    .line 36
    :cond_2
    aget-object p2, p0, v3

    .line 37
    .line 38
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    instance-of v4, p2, Ljava/security/cert/X509Certificate;

    .line 42
    .line 43
    if-nez v4, :cond_3

    .line 44
    .line 45
    move p2, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_3
    check-cast p2, Ljava/security/cert/X509Certificate;

    .line 48
    .line 49
    invoke-interface {p2}, Ljava/security/cert/X509Extension;->getNonCriticalExtensionOIDs()Ljava/util/Set;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-interface {p2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    :goto_0
    if-nez p2, :cond_4

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    aget-object p0, p0, p1

    .line 61
    .line 62
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    instance-of p2, p0, Ljava/security/cert/X509Certificate;

    .line 66
    .line 67
    if-nez p2, :cond_5

    .line 68
    .line 69
    move p0, v3

    .line 70
    goto :goto_1

    .line 71
    :cond_5
    check-cast p0, Ljava/security/cert/X509Certificate;

    .line 72
    .line 73
    invoke-interface {p0}, Ljava/security/cert/X509Extension;->getNonCriticalExtensionOIDs()Ljava/util/Set;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-interface {p0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p0
    :try_end_0
    .catch Ljavax/net/ssl/SSLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 81
    :goto_1
    if-nez p0, :cond_6

    .line 82
    .line 83
    goto :goto_3

    .line 84
    :cond_6
    :goto_2
    return p1

    .line 85
    :catch_0
    :goto_3
    return v3
.end method
