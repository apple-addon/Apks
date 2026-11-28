.class public Lcom/sun/jersey/client/urlconnection/HTTPSProperties;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final PROPERTY_HTTPS_PROPERTIES:Ljava/lang/String; = "com.sun.jersey.client.impl.urlconnection.httpsProperties"


# instance fields
.field private hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

.field private sslContext:Ljavax/net/ssl/SSLContext;


# direct methods
.method public constructor <init>()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 1
    const-string v0, "SSL"

    invoke-static {v0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object v0

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;-><init>(Ljavax/net/ssl/HostnameVerifier;Ljavax/net/ssl/SSLContext;)V

    return-void
.end method

.method public constructor <init>(Ljavax/net/ssl/HostnameVerifier;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/NoSuchAlgorithmException;
        }
    .end annotation

    .line 2
    const-string v0, "SSL"

    invoke-static {v0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;-><init>(Ljavax/net/ssl/HostnameVerifier;Ljavax/net/ssl/SSLContext;)V

    return-void
.end method

.method public constructor <init>(Ljavax/net/ssl/HostnameVerifier;Ljavax/net/ssl/SSLContext;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    .line 5
    iput-object v0, p0, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;->sslContext:Ljavax/net/ssl/SSLContext;

    if-eqz p2, :cond_0

    .line 6
    iput-object p1, p0, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    .line 7
    iput-object p2, p0, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;->sslContext:Ljavax/net/ssl/SSLContext;

    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "SSLContext must not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public getHostnameVerifier()Ljavax/net/ssl/HostnameVerifier;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSSLContext()Ljavax/net/ssl/SSLContext;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;->sslContext:Ljavax/net/ssl/SSLContext;

    .line 2
    .line 3
    return-object v0
.end method

.method public setConnection(Ljavax/net/ssl/HttpsURLConnection;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;->hostnameVerifier:Ljavax/net/ssl/HostnameVerifier;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljavax/net/ssl/HttpsURLConnection;->setHostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/sun/jersey/client/urlconnection/HTTPSProperties;->sslContext:Ljavax/net/ssl/SSLContext;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0}, Ljavax/net/ssl/HttpsURLConnection;->setSSLSocketFactory(Ljavax/net/ssl/SSLSocketFactory;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
