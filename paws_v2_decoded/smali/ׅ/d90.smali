.class public final Lׅ/d90;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljavax/net/ssl/X509TrustManager;


# instance fields
.field public final В:[Ljava/security/cert/X509Certificate;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v0, v0, [Ljava/security/cert/X509Certificate;

    .line 6
    .line 7
    iput-object v0, p0, Lׅ/d90;->В:[Ljava/security/cert/X509Certificate;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final checkClientTrusted([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final checkServerTrusted([Ljava/security/cert/X509Certificate;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final getAcceptedIssuers()[Ljava/security/cert/X509Certificate;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/d90;->В:[Ljava/security/cert/X509Certificate;

    .line 2
    .line 3
    return-object v0
.end method
