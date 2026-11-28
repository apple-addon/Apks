.class public Lr7/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LE7/a;
.implements Lr7/e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lr7/m$l;,
        Lr7/m$k;
    }
.end annotation


# static fields
.field public static final v:Ljava/lang/String; = "AsyncSSLSocketWrapper"

.field public static w:Ljavax/net/ssl/SSLContext;

.field public static x:Ljavax/net/ssl/SSLContext;

.field public static y:[Ljavax/net/ssl/TrustManager;

.field public static z:Ljavax/net/ssl/HostnameVerifier;


# instance fields
.field public a:Lr7/A;

.field public b:Lr7/E;

.field public c:Z

.field public d:Ljavax/net/ssl/SSLEngine;

.field public e:Z

.field public f:I

.field public g:Ljava/lang/String;

.field public h:Z

.field public i:Ljavax/net/ssl/HostnameVerifier;

.field public j:Lr7/m$k;

.field public k:[Ljava/security/cert/X509Certificate;

.field public l:Ls7/j;

.field public m:Ls7/d;

.field public n:[Ljavax/net/ssl/TrustManager;

.field public o:Z

.field public p:Z

.field public q:Ljava/lang/Exception;

.field public final r:Lr7/G;

.field public final s:Ls7/d;

.field public t:Lr7/G;

.field public u:Ls7/a;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    const-string v0, "TLS"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    :try_start_0
    const-string v4, "Default"

    .line 7
    .line 8
    invoke-static {v4}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    sput-object v4, Lr7/m;->w:Ljavax/net/ssl/SSLContext;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception v4

    .line 16
    :try_start_1
    invoke-static {v0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    sput-object v5, Lr7/m;->w:Ljavax/net/ssl/SSLContext;

    .line 21
    .line 22
    new-array v5, v2, [Ljavax/net/ssl/TrustManager;

    .line 23
    .line 24
    new-instance v6, Lr7/m$b;

    .line 25
    .line 26
    invoke-direct {v6}, Lr7/m$b;-><init>()V

    .line 27
    .line 28
    .line 29
    aput-object v6, v5, v1

    .line 30
    .line 31
    sget-object v6, Lr7/m;->w:Ljavax/net/ssl/SSLContext;

    .line 32
    .line 33
    invoke-virtual {v6, v3, v5, v3}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :catch_1
    move-exception v5

    .line 38
    invoke-virtual {v4}, Ljava/lang/Throwable;->printStackTrace()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v5}, Ljava/lang/Throwable;->printStackTrace()V

    .line 42
    .line 43
    .line 44
    :goto_0
    :try_start_2
    invoke-static {v0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lr7/m;->x:Ljavax/net/ssl/SSLContext;

    .line 49
    .line 50
    new-array v0, v2, [Ljavax/net/ssl/TrustManager;

    .line 51
    .line 52
    new-instance v2, Lr7/m$c;

    .line 53
    .line 54
    invoke-direct {v2}, Lr7/m$c;-><init>()V

    .line 55
    .line 56
    .line 57
    aput-object v2, v0, v1

    .line 58
    .line 59
    sput-object v0, Lr7/m;->y:[Ljavax/net/ssl/TrustManager;

    .line 60
    .line 61
    sget-object v1, Lr7/m;->x:Ljavax/net/ssl/SSLContext;

    .line 62
    .line 63
    invoke-virtual {v1, v3, v0, v3}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, Lr7/f;

    .line 67
    .line 68
    invoke-direct {v0}, Lr7/f;-><init>()V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lr7/m;->z:Ljavax/net/ssl/HostnameVerifier;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :catch_2
    move-exception v0

    .line 75
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 76
    .line 77
    .line 78
    :goto_1
    return-void
.end method

.method public constructor <init>(Lr7/A;Ljava/lang/String;ILjavax/net/ssl/SSLEngine;[Ljavax/net/ssl/TrustManager;Ljavax/net/ssl/HostnameVerifier;Z)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lr7/G;

    .line 5
    .line 6
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr7/m;->r:Lr7/G;

    .line 10
    .line 11
    new-instance v0, Lr7/m$g;

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lr7/m$g;-><init>(Lr7/m;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lr7/m;->s:Ls7/d;

    .line 17
    .line 18
    new-instance v1, Lr7/G;

    .line 19
    .line 20
    invoke-direct {v1}, Lr7/G;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lr7/m;->t:Lr7/G;

    .line 24
    .line 25
    iput-object p1, p0, Lr7/m;->a:Lr7/A;

    .line 26
    .line 27
    iput-object p6, p0, Lr7/m;->i:Ljavax/net/ssl/HostnameVerifier;

    .line 28
    .line 29
    iput-boolean p7, p0, Lr7/m;->o:Z

    .line 30
    .line 31
    iput-object p5, p0, Lr7/m;->n:[Ljavax/net/ssl/TrustManager;

    .line 32
    .line 33
    iput-object p4, p0, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 34
    .line 35
    iput-object p2, p0, Lr7/m;->g:Ljava/lang/String;

    .line 36
    .line 37
    iput p3, p0, Lr7/m;->f:I

    .line 38
    .line 39
    invoke-virtual {p4, p7}, Ljavax/net/ssl/SSLEngine;->setUseClientMode(Z)V

    .line 40
    .line 41
    .line 42
    new-instance p2, Lr7/E;

    .line 43
    .line 44
    invoke-direct {p2, p1}, Lr7/E;-><init>(Lr7/L;)V

    .line 45
    .line 46
    .line 47
    iput-object p2, p0, Lr7/m;->b:Lr7/E;

    .line 48
    .line 49
    new-instance p1, Lr7/m$e;

    .line 50
    .line 51
    invoke-direct {p1, p0}, Lr7/m$e;-><init>(Lr7/m;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, p1}, Lr7/E;->setWriteableCallback(Ls7/j;)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lr7/m;->a:Lr7/A;

    .line 58
    .line 59
    new-instance p2, Lr7/m$f;

    .line 60
    .line 61
    invoke-direct {p2, p0}, Lr7/m$f;-><init>(Lr7/m;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1, p2}, Lr7/I;->L(Ls7/a;)V

    .line 65
    .line 66
    .line 67
    iget-object p1, p0, Lr7/m;->a:Lr7/A;

    .line 68
    .line 69
    invoke-interface {p1, v0}, Lr7/I;->m(Ls7/d;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public static H(Lr7/y;Ljava/lang/String;ILs7/b;)Lu7/a;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0, p3}, Lr7/m;->I(Lr7/y;Ljava/lang/String;IZLs7/b;)Lu7/a;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static I(Lr7/y;Ljava/lang/String;IZLs7/b;)Lu7/a;
    .locals 8

    .line 1
    new-instance v6, Lu7/M;

    .line 2
    .line 3
    invoke-direct {v6}, Lu7/M;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v7, Lr7/h;

    .line 7
    .line 8
    move-object v0, v7

    .line 9
    move-object v1, v6

    .line 10
    move-object v2, p4

    .line 11
    move-object v3, p1

    .line 12
    move v4, p2

    .line 13
    move v5, p3

    .line 14
    invoke-direct/range {v0 .. v5}, Lr7/h;-><init>(Lu7/M;Ls7/b;Ljava/lang/String;IZ)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, v7}, Lr7/y;->u(Ljava/lang/String;ILs7/b;)Lu7/a;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {v6, p0}, Lu7/M;->b(Lu7/a;)Z

    .line 22
    .line 23
    .line 24
    return-object v6
.end method

.method public static M()Ljavax/net/ssl/SSLContext;
    .locals 1

    .line 1
    sget-object v0, Lr7/m;->w:Ljavax/net/ssl/SSLContext;

    .line 2
    .line 3
    return-object v0
.end method

.method public static Q(Lr7/A;Ljava/lang/String;ILjavax/net/ssl/SSLEngine;[Ljavax/net/ssl/TrustManager;Ljavax/net/ssl/HostnameVerifier;ZLr7/m$k;)V
    .locals 10

    .line 1
    move-object/from16 v0, p7

    .line 2
    .line 3
    new-instance v9, Lr7/m;

    .line 4
    .line 5
    move-object v1, v9

    .line 6
    move-object v2, p0

    .line 7
    move-object v3, p1

    .line 8
    move v4, p2

    .line 9
    move-object v5, p3

    .line 10
    move-object v6, p4

    .line 11
    move-object v7, p5

    .line 12
    move/from16 v8, p6

    .line 13
    .line 14
    invoke-direct/range {v1 .. v8}, Lr7/m;-><init>(Lr7/A;Ljava/lang/String;ILjavax/net/ssl/SSLEngine;[Ljavax/net/ssl/TrustManager;Ljavax/net/ssl/HostnameVerifier;Z)V

    .line 15
    .line 16
    .line 17
    iput-object v0, v9, Lr7/m;->j:Lr7/m$k;

    .line 18
    .line 19
    new-instance v1, Lr7/m$d;

    .line 20
    .line 21
    invoke-direct {v1, v0}, Lr7/m$d;-><init>(Lr7/m$k;)V

    .line 22
    .line 23
    .line 24
    move-object v0, p0

    .line 25
    invoke-interface {p0, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 26
    .line 27
    .line 28
    :try_start_0
    iget-object v0, v9, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->beginHandshake()V

    .line 31
    .line 32
    .line 33
    iget-object v0, v9, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v9, v0}, Lr7/m;->P(Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;)V
    :try_end_0
    .catch Ljavax/net/ssl/SSLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_0
    move-exception v0

    .line 44
    invoke-direct {v9, v0}, Lr7/m;->d0(Ljava/lang/Exception;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void
.end method

.method public static synthetic R(Lu7/M;Ls7/b;Ljava/lang/String;IZLjava/lang/Exception;Lr7/A;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p5, :cond_1

    .line 3
    .line 4
    invoke-virtual {p0}, Lu7/M;->h()Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-interface {p1, p5, v0}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void

    .line 14
    :cond_1
    if-eqz p4, :cond_2

    .line 15
    .line 16
    sget-object p5, Lr7/m;->x:Ljavax/net/ssl/SSLContext;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_2
    sget-object p5, Lr7/m;->w:Ljavax/net/ssl/SSLContext;

    .line 20
    .line 21
    :goto_0
    invoke-virtual {p5, p2, p3}, Ljavax/net/ssl/SSLContext;->createSSLEngine(Ljava/lang/String;I)Ljavax/net/ssl/SSLEngine;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    if-eqz p4, :cond_3

    .line 26
    .line 27
    sget-object p5, Lr7/m;->y:[Ljavax/net/ssl/TrustManager;

    .line 28
    .line 29
    move-object v5, p5

    .line 30
    goto :goto_1

    .line 31
    :cond_3
    move-object v5, v0

    .line 32
    :goto_1
    if-eqz p4, :cond_4

    .line 33
    .line 34
    sget-object v0, Lr7/m;->z:Ljavax/net/ssl/HostnameVerifier;

    .line 35
    .line 36
    :cond_4
    move-object v6, v0

    .line 37
    new-instance v8, Lr7/k;

    .line 38
    .line 39
    invoke-direct {v8, p0, p1}, Lr7/k;-><init>(Lu7/M;Ls7/b;)V

    .line 40
    .line 41
    .line 42
    const/4 v7, 0x1

    .line 43
    move-object v1, p6

    .line 44
    move-object v2, p2

    .line 45
    move v3, p3

    .line 46
    invoke-static/range {v1 .. v8}, Lr7/m;->Q(Lr7/A;Ljava/lang/String;ILjavax/net/ssl/SSLEngine;[Ljavax/net/ssl/TrustManager;Ljavax/net/ssl/HostnameVerifier;ZLr7/m$k;)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public static synthetic S(Landroid/content/Context;Ljava/lang/String;Lr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V
    .locals 6

    .line 1
    :try_start_0
    invoke-static {p0, p1}, Lr7/m;->f0(Landroid/content/Context;Ljava/lang/String;)Landroid/util/Pair;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p1, p0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p1, Ljava/security/KeyPair;

    .line 8
    .line 9
    iget-object p0, p0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 10
    .line 11
    move-object v2, p0

    .line 12
    check-cast v2, Ljava/security/cert/Certificate;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    move-object v0, p3

    .line 19
    move-object v3, p4

    .line 20
    move v4, p5

    .line 21
    move-object v5, p6

    .line 22
    invoke-static/range {v0 .. v5}, Lr7/m;->Z(Lr7/y;Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Ljava/net/InetAddress;ILs7/e;)Lr7/d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iput-object p0, p2, Lr7/m$l;->a:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p0

    .line 30
    invoke-interface {p6, p0}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 31
    .line 32
    .line 33
    :goto_0
    return-void
.end method

.method public static synthetic T([B[BLr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V
    .locals 8

    .line 1
    :try_start_0
    new-instance v0, Ljava/security/spec/PKCS8EncodedKeySpec;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/security/spec/PKCS8EncodedKeySpec;-><init>([B)V

    .line 4
    .line 5
    .line 6
    const-string p0, "X.509"

    .line 7
    .line 8
    invoke-static {p0}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance v1, Ljava/io/ByteArrayInputStream;

    .line 13
    .line 14
    invoke-direct {v1, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    const-string p0, "RSA"

    .line 22
    .line 23
    invoke-static {p0}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;)Ljava/security/KeyFactory;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, v0}, Ljava/security/KeyFactory;->generatePrivate(Ljava/security/spec/KeySpec;)Ljava/security/PrivateKey;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    move-object v2, p3

    .line 32
    move-object v5, p4

    .line 33
    move v6, p5

    .line 34
    move-object v7, p6

    .line 35
    invoke-static/range {v2 .. v7}, Lr7/m;->Z(Lr7/y;Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Ljava/net/InetAddress;ILs7/e;)Lr7/d;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    iput-object p0, p2, Lr7/m$l;->a:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catch_0
    move-exception p0

    .line 43
    invoke-interface {p6, p0}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method

.method public static synthetic U(Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Lr7/y;Ljava/net/InetAddress;ILs7/e;Lr7/m$l;)V
    .locals 5

    .line 1
    :try_start_0
    invoke-static {}, Ljava/security/KeyStore;->getDefaultType()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Ljava/security/KeyStore;->load(Ljava/security/KeyStore$LoadStoreParameter;)V

    .line 11
    .line 12
    .line 13
    const-string v2, "key"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    new-array v3, v3, [Ljava/security/cert/Certificate;

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    aput-object p1, v3, v4

    .line 20
    .line 21
    invoke-virtual {v0, v2, p0, v1, v3}, Ljava/security/KeyStore;->setKeyEntry(Ljava/lang/String;Ljava/security/Key;[C[Ljava/security/cert/Certificate;)V

    .line 22
    .line 23
    .line 24
    const-string v2, "X509"

    .line 25
    .line 26
    invoke-static {v2}, Ljavax/net/ssl/KeyManagerFactory;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/KeyManagerFactory;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const-string v3, ""

    .line 31
    .line 32
    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v2, v0, v3}, Ljavax/net/ssl/KeyManagerFactory;->init(Ljava/security/KeyStore;[C)V

    .line 37
    .line 38
    .line 39
    invoke-static {}, Ljavax/net/ssl/TrustManagerFactory;->getDefaultAlgorithm()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {v3}, Ljavax/net/ssl/TrustManagerFactory;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/TrustManagerFactory;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3, v0}, Ljavax/net/ssl/TrustManagerFactory;->init(Ljava/security/KeyStore;)V

    .line 48
    .line 49
    .line 50
    const-string v0, "TLS"

    .line 51
    .line 52
    invoke-static {v0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v2}, Ljavax/net/ssl/KeyManagerFactory;->getKeyManagers()[Ljavax/net/ssl/KeyManager;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v3}, Ljavax/net/ssl/TrustManagerFactory;->getTrustManagers()[Ljavax/net/ssl/TrustManager;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    invoke-virtual {v0, v2, v3, v1}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 65
    .line 66
    .line 67
    invoke-static {p2, v0, p3, p4, p5}, Lr7/m;->b0(Lr7/y;Ljavax/net/ssl/SSLContext;Ljava/net/InetAddress;ILs7/e;)Lr7/z;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    new-instance p3, Lr7/m$i;

    .line 72
    .line 73
    invoke-direct {p3, p0, p1, p2}, Lr7/m$i;-><init>(Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Lr7/z;)V

    .line 74
    .line 75
    .line 76
    iput-object p3, p6, Lr7/m$l;->a:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 77
    .line 78
    goto :goto_0

    .line 79
    :catch_0
    move-exception p0

    .line 80
    invoke-interface {p5, p0}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 81
    .line 82
    .line 83
    :goto_0
    return-void
.end method

.method public static synthetic V(Lu7/M;Ls7/b;Ljava/lang/Exception;Lr7/e;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lu7/M;->h()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_1

    .line 6
    .line 7
    if-eqz p3, :cond_0

    .line 8
    .line 9
    invoke-interface {p3}, Lr7/I;->close()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void

    .line 13
    :cond_1
    const/4 p0, 0x0

    .line 14
    if-eqz p2, :cond_2

    .line 15
    .line 16
    invoke-interface {p1, p2, p0}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_2
    invoke-interface {p1, p0, p3}, Ls7/b;->a(Ljava/lang/Exception;Lr7/A;)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public static synthetic W(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public static X(Landroid/content/Context;Lr7/y;Ljava/lang/String;Ljava/net/InetAddress;ILs7/e;)Lr7/d;
    .locals 10

    .line 1
    new-instance v8, Lr7/m$l;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v8, v0}, Lr7/m$l;-><init>(Lr7/m$b;)V

    .line 5
    .line 6
    .line 7
    new-instance v9, Lr7/i;

    .line 8
    .line 9
    move-object v0, v9

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p2

    .line 12
    move-object v3, v8

    .line 13
    move-object v4, p1

    .line 14
    move-object v5, p3

    .line 15
    move v6, p4

    .line 16
    move-object v7, p5

    .line 17
    invoke-direct/range {v0 .. v7}, Lr7/i;-><init>(Landroid/content/Context;Ljava/lang/String;Lr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v9}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, v8, Lr7/m$l;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lr7/d;

    .line 26
    .line 27
    return-object p0
.end method

.method public static Y(Lr7/y;Ljava/lang/String;Ljava/lang/String;Ljava/net/InetAddress;ILs7/e;)Lr7/d;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 3
    .line 4
    .line 5
    move-result-object v2

    .line 6
    invoke-static {p2, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    move-object v1, p0

    .line 11
    move-object v4, p3

    .line 12
    move v5, p4

    .line 13
    move-object v6, p5

    .line 14
    invoke-static/range {v1 .. v6}, Lr7/m;->a0(Lr7/y;[B[BLjava/net/InetAddress;ILs7/e;)Lr7/d;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static Z(Lr7/y;Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Ljava/net/InetAddress;ILs7/e;)Lr7/d;
    .locals 10

    .line 1
    new-instance v8, Lr7/m$l;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v8, v0}, Lr7/m$l;-><init>(Lr7/m$b;)V

    .line 5
    .line 6
    .line 7
    new-instance v9, Lr7/j;

    .line 8
    .line 9
    move-object v0, v9

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v3, p0

    .line 13
    move-object v4, p3

    .line 14
    move v5, p4

    .line 15
    move-object v6, p5

    .line 16
    move-object v7, v8

    .line 17
    invoke-direct/range {v0 .. v7}, Lr7/j;-><init>(Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Lr7/y;Ljava/net/InetAddress;ILs7/e;Lr7/m$l;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v9}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, v8, Lr7/m$l;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lr7/d;

    .line 26
    .line 27
    return-object p0
.end method

.method public static a0(Lr7/y;[B[BLjava/net/InetAddress;ILs7/e;)Lr7/d;
    .locals 10

    .line 1
    new-instance v8, Lr7/m$l;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {v8, v0}, Lr7/m$l;-><init>(Lr7/m$b;)V

    .line 5
    .line 6
    .line 7
    new-instance v9, Lr7/g;

    .line 8
    .line 9
    move-object v0, v9

    .line 10
    move-object v1, p1

    .line 11
    move-object v2, p2

    .line 12
    move-object v3, v8

    .line 13
    move-object v4, p0

    .line 14
    move-object v5, p3

    .line 15
    move v6, p4

    .line 16
    move-object v7, p5

    .line 17
    invoke-direct/range {v0 .. v7}, Lr7/g;-><init>([B[BLr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v9}, Lr7/y;->h0(Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, v8, Lr7/m$l;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lr7/d;

    .line 26
    .line 27
    return-object p0
.end method

.method public static b0(Lr7/y;Ljavax/net/ssl/SSLContext;Ljava/net/InetAddress;ILs7/e;)Lr7/z;
    .locals 2

    .line 1
    new-instance v0, Lr7/m$j;

    .line 2
    .line 3
    invoke-direct {v0}, Lr7/m$j;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lr7/m$a;

    .line 7
    .line 8
    invoke-direct {v1, p3, v0, p1, p4}, Lr7/m$a;-><init>(ILv7/M;Ljavax/net/ssl/SSLContext;Ls7/e;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p2, p3, v1}, Lr7/y;->U(Ljava/net/InetAddress;ILs7/e;)Lr7/z;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private d0(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lr7/m;->j:Lr7/m$k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lr7/m;->j:Lr7/m$k;

    .line 7
    .line 8
    iget-object v2, p0, Lr7/m;->a:Lr7/A;

    .line 9
    .line 10
    new-instance v3, Ls7/d$a;

    .line 11
    .line 12
    invoke-direct {v3}, Ls7/d$a;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {v2, v3}, Lr7/I;->m(Ls7/d;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lr7/m;->a:Lr7/A;

    .line 19
    .line 20
    invoke-interface {v2}, Lr7/L;->end()V

    .line 21
    .line 22
    .line 23
    iget-object v2, p0, Lr7/m;->a:Lr7/A;

    .line 24
    .line 25
    invoke-interface {v2, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 26
    .line 27
    .line 28
    iget-object v2, p0, Lr7/m;->a:Lr7/A;

    .line 29
    .line 30
    invoke-interface {v2}, Lr7/I;->close()V

    .line 31
    .line 32
    .line 33
    invoke-interface {v0, p1, v1}, Lr7/m$k;->a(Ljava/lang/Exception;Lr7/e;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-virtual {p0}, Lr7/m;->h()Ls7/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    invoke-interface {v0, p1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 44
    .line 45
    .line 46
    :cond_1
    return-void
.end method

.method public static synthetic e(Landroid/content/Context;Ljava/lang/String;Lr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lr7/m;->S(Landroid/content/Context;Ljava/lang/String;Lr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static e0(Ljava/security/KeyPair;Ljava/lang/String;)Ljava/security/cert/Certificate;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/bouncycastle/jce/provider/BouncyCastleProvider;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/bouncycastle/jce/provider/BouncyCastleProvider;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Ljava/security/Security;->addProvider(Ljava/security/Provider;)I

    .line 7
    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    new-instance v6, Ljava/util/Date;

    .line 14
    .line 15
    invoke-direct {v6, v1, v2}, Ljava/util/Date;-><init>(J)V

    .line 16
    .line 17
    .line 18
    new-instance v8, Lorg/bouncycastle/asn1/x500/X500Name;

    .line 19
    .line 20
    new-instance v3, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 23
    .line 24
    .line 25
    const-string v4, "CN="

    .line 26
    .line 27
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v8, p1}, Lorg/bouncycastle/asn1/x500/X500Name;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    new-instance v5, Ljava/math/BigInteger;

    .line 41
    .line 42
    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v5, p1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-virtual {p1, v6}, Ljava/util/Calendar;->setTime(Ljava/util/Date;)V

    .line 54
    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    invoke-virtual {p1, v1, v1}, Ljava/util/Calendar;->add(II)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/util/Calendar;->getTime()Ljava/util/Date;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    new-instance p1, Lorg/bouncycastle/operator/jcajce/JcaContentSignerBuilder;

    .line 65
    .line 66
    const-string v2, "SHA256WithRSA"

    .line 67
    .line 68
    invoke-direct {p1, v2}, Lorg/bouncycastle/operator/jcajce/JcaContentSignerBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {p1, v2}, Lorg/bouncycastle/operator/jcajce/JcaContentSignerBuilder;->build(Ljava/security/PrivateKey;)Lorg/bouncycastle/operator/ContentSigner;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    new-instance v2, Lorg/bouncycastle/cert/jcajce/JcaX509v3CertificateBuilder;

    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/security/KeyPair;->getPublic()Ljava/security/PublicKey;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    move-object v3, v2

    .line 86
    move-object v4, v8

    .line 87
    invoke-direct/range {v3 .. v9}, Lorg/bouncycastle/cert/jcajce/JcaX509v3CertificateBuilder;-><init>(Lorg/bouncycastle/asn1/x500/X500Name;Ljava/math/BigInteger;Ljava/util/Date;Ljava/util/Date;Lorg/bouncycastle/asn1/x500/X500Name;Ljava/security/PublicKey;)V

    .line 88
    .line 89
    .line 90
    new-instance p0, Lorg/bouncycastle/asn1/x509/BasicConstraints;

    .line 91
    .line 92
    invoke-direct {p0, v1}, Lorg/bouncycastle/asn1/x509/BasicConstraints;-><init>(Z)V

    .line 93
    .line 94
    .line 95
    new-instance v3, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;

    .line 96
    .line 97
    const-string v4, "2.5.29.19"

    .line 98
    .line 99
    invoke-direct {v3, v4}, Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;-><init>(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v2, v3, v1, p0}, Lorg/bouncycastle/cert/jcajce/JcaX509v3CertificateBuilder;->addExtension(Lorg/bouncycastle/asn1/ASN1ObjectIdentifier;ZLorg/bouncycastle/asn1/ASN1Encodable;)Lorg/bouncycastle/cert/X509v3CertificateBuilder;

    .line 103
    .line 104
    .line 105
    new-instance p0, Lorg/bouncycastle/cert/jcajce/JcaX509CertificateConverter;

    .line 106
    .line 107
    invoke-direct {p0}, Lorg/bouncycastle/cert/jcajce/JcaX509CertificateConverter;-><init>()V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, v0}, Lorg/bouncycastle/cert/jcajce/JcaX509CertificateConverter;->setProvider(Ljava/security/Provider;)Lorg/bouncycastle/cert/jcajce/JcaX509CertificateConverter;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    invoke-virtual {v2, p1}, Lorg/bouncycastle/cert/jcajce/JcaX509v3CertificateBuilder;->build(Lorg/bouncycastle/operator/ContentSigner;)Lorg/bouncycastle/cert/X509CertificateHolder;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-virtual {p0, p1}, Lorg/bouncycastle/cert/jcajce/JcaX509CertificateConverter;->getCertificate(Lorg/bouncycastle/cert/X509CertificateHolder;)Ljava/security/cert/X509Certificate;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0
.end method

.method public static synthetic f(Lu7/M;Ls7/b;Ljava/lang/String;IZLjava/lang/Exception;Lr7/A;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lr7/m;->R(Lu7/M;Ls7/b;Ljava/lang/String;IZLjava/lang/Exception;Lr7/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static f0(Landroid/content/Context;Ljava/lang/String;)Landroid/util/Pair;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            ")",
            "Landroid/util/Pair<",
            "Ljava/security/KeyPair;",
            "Ljava/security/cert/Certificate;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    const-string v0, "RSA"

    .line 2
    .line 3
    const-string v1, "\n"

    .line 4
    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v3, "-key.txt"

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-virtual {p0, v2}, Landroid/content/Context;->getFileStreamPath(Ljava/lang/String;)Ljava/io/File;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const/4 v2, 0x2

    .line 27
    :try_start_0
    invoke-static {p0}, LD7/k;->e(Ljava/io/File;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v3, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    new-instance v4, Ljava/security/spec/X509EncodedKeySpec;

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    aget-object v6, v3, v5

    .line 39
    .line 40
    invoke-static {v6, v5}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    invoke-direct {v4, v6}, Ljava/security/spec/X509EncodedKeySpec;-><init>([B)V

    .line 45
    .line 46
    .line 47
    new-instance v6, Ljava/security/spec/PKCS8EncodedKeySpec;

    .line 48
    .line 49
    const/4 v7, 0x1

    .line 50
    aget-object v7, v3, v7

    .line 51
    .line 52
    invoke-static {v7, v5}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-direct {v6, v7}, Ljava/security/spec/PKCS8EncodedKeySpec;-><init>([B)V

    .line 57
    .line 58
    .line 59
    const-string v7, "X.509"

    .line 60
    .line 61
    invoke-static {v7}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    new-instance v8, Ljava/io/ByteArrayInputStream;

    .line 66
    .line 67
    aget-object v3, v3, v2

    .line 68
    .line 69
    invoke-static {v3, v5}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    invoke-direct {v8, v3}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v7, v8}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v0}, Ljava/security/KeyFactory;->getInstance(Ljava/lang/String;)Ljava/security/KeyFactory;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    new-instance v7, Ljava/security/KeyPair;

    .line 85
    .line 86
    invoke-virtual {v5, v4}, Ljava/security/KeyFactory;->generatePublic(Ljava/security/spec/KeySpec;)Ljava/security/PublicKey;

    .line 87
    .line 88
    .line 89
    move-result-object v4

    .line 90
    invoke-virtual {v5, v6}, Ljava/security/KeyFactory;->generatePrivate(Ljava/security/spec/KeySpec;)Ljava/security/PrivateKey;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-direct {v7, v4, v5}, Ljava/security/KeyPair;-><init>(Ljava/security/PublicKey;Ljava/security/PrivateKey;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 95
    .line 96
    .line 97
    goto :goto_0

    .line 98
    :catch_0
    invoke-static {v0}, Ljava/security/KeyPairGenerator;->getInstance(Ljava/lang/String;)Ljava/security/KeyPairGenerator;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    const/16 v3, 0x800

    .line 103
    .line 104
    invoke-virtual {v0, v3}, Ljava/security/KeyPairGenerator;->initialize(I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0}, Ljava/security/KeyPairGenerator;->generateKeyPair()Ljava/security/KeyPair;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    invoke-static {v7, p1}, Lr7/m;->e0(Ljava/security/KeyPair;Ljava/lang/String;)Ljava/security/cert/Certificate;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    new-instance p1, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v7}, Ljava/security/KeyPair;->getPublic()Ljava/security/PublicKey;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    invoke-interface {v0}, Ljava/security/Key;->getEncoded()[B

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    invoke-static {v0, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v7}, Ljava/security/KeyPair;->getPrivate()Ljava/security/PrivateKey;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    invoke-interface {v0}, Ljava/security/Key;->getEncoded()[B

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-static {v0, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3}, Ljava/security/cert/Certificate;->getEncoded()[B

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {v0, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v0

    .line 164
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    invoke-static {p0, p1}, LD7/k;->j(Ljava/io/File;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    :goto_0
    new-instance p0, Landroid/util/Pair;

    .line 175
    .line 176
    invoke-direct {p0, v7, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    return-object p0
.end method

.method public static synthetic l(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lr7/m;->W(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic q(Lu7/M;Ls7/b;Ljava/lang/Exception;Lr7/e;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lr7/m;->V(Lu7/M;Ls7/b;Ljava/lang/Exception;Lr7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic r(Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Lr7/y;Ljava/net/InetAddress;ILs7/e;Lr7/m$l;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lr7/m;->U(Ljava/security/PrivateKey;Ljava/security/cert/Certificate;Lr7/y;Ljava/net/InetAddress;ILs7/e;Lr7/m$l;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic s([B[BLr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V
    .locals 0

    .line 1
    invoke-static/range {p0 .. p6}, Lr7/m;->T([B[BLr7/m$l;Lr7/y;Ljava/net/InetAddress;ILs7/e;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t(Lr7/m;Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lr7/m;->P(Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic w(Lr7/m;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lr7/m;->d0(Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public E()Lr7/I;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public G(I)I
    .locals 0

    .line 1
    mul-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    div-int/lit8 p1, p1, 0x2

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    const/16 p1, 0x2000

    .line 8
    .line 9
    :cond_0
    return p1
.end method

.method public K()Ls7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->m:Ls7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public L(Ls7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/m;->u:Ls7/a;

    .line 2
    .line 3
    return-void
.end method

.method public N()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public O()I
    .locals 1

    .line 1
    iget v0, p0, Lr7/m;->f:I

    .line 2
    .line 3
    return v0
.end method

.method public final P(Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;)V
    .locals 6

    .line 1
    sget-object v0, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NEED_TASK:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljavax/net/ssl/SSLEngine;->getDelegatedTask()Ljava/lang/Runnable;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-object v0, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NEED_WRAP:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 15
    .line 16
    if-ne p1, v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lr7/m;->t:Lr7/G;

    .line 19
    .line 20
    invoke-virtual {p0, v0}, Lr7/m;->write(Lr7/G;)V

    .line 21
    .line 22
    .line 23
    :cond_1
    sget-object v0, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NEED_UNWRAP:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 24
    .line 25
    if-ne p1, v0, :cond_2

    .line 26
    .line 27
    iget-object p1, p0, Lr7/m;->s:Ls7/d;

    .line 28
    .line 29
    new-instance v0, Lr7/G;

    .line 30
    .line 31
    invoke-direct {v0}, Lr7/G;-><init>()V

    .line 32
    .line 33
    .line 34
    invoke-interface {p1, p0, v0}, Ls7/d;->w(Lr7/I;Lr7/G;)V

    .line 35
    .line 36
    .line 37
    :cond_2
    :try_start_0
    iget-boolean p1, p0, Lr7/m;->e:Z

    .line 38
    .line 39
    if-nez p1, :cond_a

    .line 40
    .line 41
    iget-object p1, p0, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 42
    .line 43
    invoke-virtual {p1}, Ljavax/net/ssl/SSLEngine;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object v0, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NOT_HANDSHAKING:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 48
    .line 49
    if-eq p1, v0, :cond_3

    .line 50
    .line 51
    iget-object p1, p0, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljavax/net/ssl/SSLEngine;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    sget-object v0, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->FINISHED:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 58
    .line 59
    if-ne p1, v0, :cond_a

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catch_0
    move-exception p1

    .line 63
    goto/16 :goto_4

    .line 64
    .line 65
    :cond_3
    :goto_0
    iget-boolean p1, p0, Lr7/m;->o:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 66
    .line 67
    const/4 v0, 0x1

    .line 68
    const/4 v1, 0x0

    .line 69
    if-eqz p1, :cond_8

    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    :try_start_1
    iget-object v2, p0, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 73
    .line 74
    invoke-virtual {v2}, Ljavax/net/ssl/SSLEngine;->getSession()Ljavax/net/ssl/SSLSession;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-interface {v2}, Ljavax/net/ssl/SSLSession;->getPeerCertificates()[Ljava/security/cert/Certificate;

    .line 79
    .line 80
    .line 81
    move-result-object v2

    .line 82
    check-cast v2, [Ljava/security/cert/X509Certificate;

    .line 83
    .line 84
    iput-object v2, p0, Lr7/m;->k:[Ljava/security/cert/X509Certificate;

    .line 85
    .line 86
    iget-object v2, p0, Lr7/m;->g:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v2, :cond_6

    .line 89
    .line 90
    iget-object v3, p0, Lr7/m;->i:Ljavax/net/ssl/HostnameVerifier;

    .line 91
    .line 92
    if-nez v3, :cond_4

    .line 93
    .line 94
    new-instance v2, Lorg/apache/http/conn/ssl/StrictHostnameVerifier;

    .line 95
    .line 96
    invoke-direct {v2}, Lorg/apache/http/conn/ssl/StrictHostnameVerifier;-><init>()V

    .line 97
    .line 98
    .line 99
    iget-object v3, p0, Lr7/m;->g:Ljava/lang/String;

    .line 100
    .line 101
    iget-object v4, p0, Lr7/m;->k:[Ljava/security/cert/X509Certificate;

    .line 102
    .line 103
    aget-object v4, v4, p1

    .line 104
    .line 105
    invoke-static {v4}, Lorg/apache/http/conn/ssl/AbstractVerifier;->getCNs(Ljava/security/cert/X509Certificate;)[Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    iget-object v5, p0, Lr7/m;->k:[Ljava/security/cert/X509Certificate;

    .line 110
    .line 111
    aget-object v5, v5, p1

    .line 112
    .line 113
    invoke-static {v5}, Lorg/apache/http/conn/ssl/AbstractVerifier;->getDNSSubjectAlts(Ljava/security/cert/X509Certificate;)[Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    invoke-virtual {v2, v3, v4, v5}, Lorg/apache/http/conn/ssl/StrictHostnameVerifier;->verify(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :catch_1
    move-exception v2

    .line 122
    goto :goto_2

    .line 123
    :cond_4
    iget-object v4, p0, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 124
    .line 125
    invoke-virtual {v4}, Ljavax/net/ssl/SSLEngine;->getSession()Ljavax/net/ssl/SSLSession;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    invoke-interface {v3, v2, v4}, Ljavax/net/ssl/HostnameVerifier;->verify(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    .line 130
    .line 131
    .line 132
    move-result v2

    .line 133
    if-eqz v2, :cond_5

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    new-instance v2, Ljavax/net/ssl/SSLException;

    .line 137
    .line 138
    new-instance v3, Ljava/lang/StringBuilder;

    .line 139
    .line 140
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 141
    .line 142
    .line 143
    const-string v4, "hostname <"

    .line 144
    .line 145
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-object v4, p0, Lr7/m;->g:Ljava/lang/String;

    .line 149
    .line 150
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v4, "> has been denied"

    .line 154
    .line 155
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    invoke-direct {v2, v3}, Ljavax/net/ssl/SSLException;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    throw v2
    :try_end_1
    .catch Ljavax/net/ssl/SSLException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 166
    :cond_6
    :goto_1
    move-object v2, v1

    .line 167
    const/4 p1, 0x1

    .line 168
    :goto_2
    :try_start_2
    iput-boolean v0, p0, Lr7/m;->e:Z

    .line 169
    .line 170
    if-nez p1, :cond_9

    .line 171
    .line 172
    new-instance p1, Lr7/c;

    .line 173
    .line 174
    invoke-direct {p1, v2}, Lr7/c;-><init>(Ljava/lang/Throwable;)V

    .line 175
    .line 176
    .line 177
    invoke-direct {p0, p1}, Lr7/m;->d0(Ljava/lang/Exception;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1}, Lr7/c;->a()Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-eqz v0, :cond_7

    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_7
    throw p1

    .line 188
    :cond_8
    iput-boolean v0, p0, Lr7/m;->e:Z

    .line 189
    .line 190
    :cond_9
    :goto_3
    iget-object p1, p0, Lr7/m;->j:Lr7/m$k;

    .line 191
    .line 192
    invoke-interface {p1, v1, p0}, Lr7/m$k;->a(Ljava/lang/Exception;Lr7/e;)V

    .line 193
    .line 194
    .line 195
    iput-object v1, p0, Lr7/m;->j:Lr7/m$k;

    .line 196
    .line 197
    iget-object p1, p0, Lr7/m;->a:Lr7/A;

    .line 198
    .line 199
    invoke-interface {p1, v1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0}, Lr7/m;->getServer()Lr7/y;

    .line 203
    .line 204
    .line 205
    move-result-object p1

    .line 206
    new-instance v0, Lr7/m$h;

    .line 207
    .line 208
    invoke-direct {v0, p0}, Lr7/m$h;-><init>(Lr7/m;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p1, v0}, Lr7/y;->b0(Ljava/lang/Runnable;)Lu7/a;

    .line 212
    .line 213
    .line 214
    invoke-virtual {p0}, Lr7/m;->c0()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 215
    .line 216
    .line 217
    goto :goto_5

    .line 218
    :goto_4
    invoke-direct {p0, p1}, Lr7/m;->d0(Ljava/lang/Exception;)V

    .line 219
    .line 220
    .line 221
    :cond_a
    :goto_5
    return-void
.end method

.method public b()Ljavax/net/ssl/SSLEngine;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()[Ljava/security/cert/X509Certificate;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->k:[Ljava/security/cert/X509Certificate;

    .line 2
    .line 3
    return-object v0
.end method

.method public c0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lr7/m;->r:Lr7/G;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lr7/b0;->a(Lr7/I;Lr7/G;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lr7/m;->p:Z

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lr7/m;->r:Lr7/G;

    .line 11
    .line 12
    invoke-virtual {v0}, Lr7/G;->w()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lr7/m;->u:Ls7/a;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    iget-object v1, p0, Lr7/m;->q:Ljava/lang/Exception;

    .line 23
    .line 24
    invoke-interface {v0, v1}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 25
    .line 26
    .line 27
    :cond_0
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public end()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/L;->end()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public getClosedCallback()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/L;->getClosedCallback()Ls7/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getServer()Lr7/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/A;->getServer()Lr7/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getSocket()Lr7/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public getWriteableCallback()Ls7/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->l:Ls7/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Ls7/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->u:Ls7/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public isChunked()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->isChunked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isOpen()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/L;->isOpen()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isPaused()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->isPaused()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public m(Ls7/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/m;->m:Ls7/d;

    .line 2
    .line 3
    return-void
.end method

.method public pause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->pause()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public resume()V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0}, Lr7/I;->resume()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lr7/m;->c0()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setClosedCallback(Ls7/a;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr7/m;->a:Lr7/A;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lr7/L;->setClosedCallback(Ls7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setWriteableCallback(Ls7/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/m;->l:Ls7/j;

    .line 2
    .line 3
    return-void
.end method

.method public v()Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public write(Lr7/G;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lr7/m;->h:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lr7/m;->b:Lr7/E;

    .line 7
    .line 8
    invoke-virtual {v0}, Lr7/E;->l()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-lez v0, :cond_1

    .line 13
    .line 14
    return-void

    .line 15
    :cond_1
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lr7/m;->h:Z

    .line 17
    .line 18
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p0, v0}, Lr7/m;->G(I)I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-static {v0}, Lr7/G;->y(I)Ljava/nio/ByteBuffer;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v1, 0x0

    .line 31
    move-object v2, v1

    .line 32
    :cond_2
    iget-boolean v3, p0, Lr7/m;->e:Z

    .line 33
    .line 34
    if-eqz v3, :cond_3

    .line 35
    .line 36
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_3

    .line 41
    .line 42
    goto/16 :goto_3

    .line 43
    .line 44
    :cond_3
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    :try_start_0
    invoke-virtual {p1}, Lr7/G;->o()[Ljava/nio/ByteBuffer;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    iget-object v5, p0, Lr7/m;->d:Ljavax/net/ssl/SSLEngine;

    .line 53
    .line 54
    invoke-virtual {v5, v4, v0}, Ljavax/net/ssl/SSLEngine;->wrap([Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)Ljavax/net/ssl/SSLEngineResult;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {p1, v4}, Lr7/G;->c([Ljava/nio/ByteBuffer;)Lr7/G;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 62
    .line 63
    .line 64
    iget-object v4, p0, Lr7/m;->t:Lr7/G;

    .line 65
    .line 66
    invoke-virtual {v4, v0}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 67
    .line 68
    .line 69
    iget-object v4, p0, Lr7/m;->t:Lr7/G;

    .line 70
    .line 71
    invoke-virtual {v4}, Lr7/G;->P()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-lez v4, :cond_4

    .line 76
    .line 77
    iget-object v4, p0, Lr7/m;->b:Lr7/E;

    .line 78
    .line 79
    iget-object v5, p0, Lr7/m;->t:Lr7/G;

    .line 80
    .line 81
    invoke-virtual {v4, v5}, Lr7/E;->write(Lr7/G;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :catch_0
    move-exception v4

    .line 86
    goto :goto_1

    .line 87
    :cond_4
    :goto_0
    invoke-virtual {v0}, Ljava/nio/Buffer;->capacity()I

    .line 88
    .line 89
    .line 90
    move-result v0
    :try_end_0
    .catch Ljavax/net/ssl/SSLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    :try_start_1
    invoke-virtual {v2}, Ljavax/net/ssl/SSLEngineResult;->getStatus()Ljavax/net/ssl/SSLEngineResult$Status;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    sget-object v5, Ljavax/net/ssl/SSLEngineResult$Status;->BUFFER_OVERFLOW:Ljavax/net/ssl/SSLEngineResult$Status;

    .line 96
    .line 97
    if-ne v4, v5, :cond_5

    .line 98
    .line 99
    mul-int/lit8 v0, v0, 0x2

    .line 100
    .line 101
    invoke-static {v0}, Lr7/G;->y(I)Ljava/nio/ByteBuffer;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    const/4 v3, -0x1

    .line 106
    goto :goto_2

    .line 107
    :catch_1
    move-exception v4

    .line 108
    move-object v0, v1

    .line 109
    goto :goto_1

    .line 110
    :cond_5
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    invoke-virtual {p0, v0}, Lr7/m;->G(I)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    invoke-static {v0}, Lr7/G;->y(I)Ljava/nio/ByteBuffer;

    .line 119
    .line 120
    .line 121
    move-result-object v0
    :try_end_1
    .catch Ljavax/net/ssl/SSLException; {:try_start_1 .. :try_end_1} :catch_1

    .line 122
    :try_start_2
    invoke-virtual {v2}, Ljavax/net/ssl/SSLEngineResult;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {p0, v4}, Lr7/m;->P(Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;)V
    :try_end_2
    .catch Ljavax/net/ssl/SSLException; {:try_start_2 .. :try_end_2} :catch_0

    .line 127
    .line 128
    .line 129
    goto :goto_2

    .line 130
    :goto_1
    invoke-direct {p0, v4}, Lr7/m;->d0(Ljava/lang/Exception;)V

    .line 131
    .line 132
    .line 133
    :goto_2
    invoke-virtual {p1}, Lr7/G;->P()I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    if-ne v3, v4, :cond_6

    .line 138
    .line 139
    if-eqz v2, :cond_7

    .line 140
    .line 141
    invoke-virtual {v2}, Ljavax/net/ssl/SSLEngineResult;->getHandshakeStatus()Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    sget-object v4, Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;->NEED_WRAP:Ljavax/net/ssl/SSLEngineResult$HandshakeStatus;

    .line 146
    .line 147
    if-ne v3, v4, :cond_7

    .line 148
    .line 149
    :cond_6
    iget-object v3, p0, Lr7/m;->b:Lr7/E;

    .line 150
    .line 151
    invoke-virtual {v3}, Lr7/E;->l()I

    .line 152
    .line 153
    .line 154
    move-result v3

    .line 155
    if-eqz v3, :cond_2

    .line 156
    .line 157
    :cond_7
    :goto_3
    const/4 p1, 0x0

    .line 158
    iput-boolean p1, p0, Lr7/m;->h:Z

    .line 159
    .line 160
    invoke-static {v0}, Lr7/G;->M(Ljava/nio/ByteBuffer;)V

    .line 161
    .line 162
    .line 163
    return-void
.end method

.method public z(Lr7/G;Ljava/nio/ByteBuffer;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/nio/Buffer;->hasRemaining()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lr7/G;->a(Ljava/nio/ByteBuffer;)Lr7/G;

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {p2}, Lr7/G;->M(Ljava/nio/ByteBuffer;)V

    .line 15
    .line 16
    .line 17
    :goto_0
    return-void
.end method
