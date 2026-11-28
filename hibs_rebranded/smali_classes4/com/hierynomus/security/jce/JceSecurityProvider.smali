.class public Lcom/hierynomus/security/jce/JceSecurityProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/security/SecurityProvider;


# instance fields
.field private final jceProvider:Ljava/security/Provider;

.field private final providerName:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->jceProvider:Ljava/security/Provider;

    .line 3
    iput-object v0, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->providerName:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->providerName:Ljava/lang/String;

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->jceProvider:Ljava/security/Provider;

    return-void
.end method

.method public constructor <init>(Ljava/security/Provider;)V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->providerName:Ljava/lang/String;

    .line 9
    iput-object p1, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->jceProvider:Ljava/security/Provider;

    return-void
.end method


# virtual methods
.method public getCipher(Ljava/lang/String;)Lcom/hierynomus/security/Cipher;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/hierynomus/security/jce/JceCipher;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->jceProvider:Ljava/security/Provider;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->providerName:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lcom/hierynomus/security/jce/JceCipher;-><init>(Ljava/lang/String;Ljava/security/Provider;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public getDigest(Ljava/lang/String;)Lcom/hierynomus/security/MessageDigest;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/hierynomus/security/jce/JceMessageDigest;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->jceProvider:Ljava/security/Provider;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->providerName:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lcom/hierynomus/security/jce/JceMessageDigest;-><init>(Ljava/lang/String;Ljava/security/Provider;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public getMac(Ljava/lang/String;)Lcom/hierynomus/security/Mac;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/hierynomus/security/jce/JceMac;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->jceProvider:Ljava/security/Provider;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/hierynomus/security/jce/JceSecurityProvider;->providerName:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lcom/hierynomus/security/jce/JceMac;-><init>(Ljava/lang/String;Ljava/security/Provider;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
