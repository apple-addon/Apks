.class public Lcom/hierynomus/security/bc/BCSecurityProvider;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/hierynomus/security/SecurityProvider;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getCipher(Ljava/lang/String;)Lcom/hierynomus/security/Cipher;
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/hierynomus/security/bc/BCCipherFactory;->create(Ljava/lang/String;)Lcom/hierynomus/security/Cipher;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getDigest(Ljava/lang/String;)Lcom/hierynomus/security/MessageDigest;
    .locals 1

    .line 1
    new-instance v0, Lcom/hierynomus/security/bc/BCMessageDigest;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/hierynomus/security/bc/BCMessageDigest;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getMac(Ljava/lang/String;)Lcom/hierynomus/security/Mac;
    .locals 1

    .line 1
    new-instance v0, Lcom/hierynomus/security/bc/BCMac;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lcom/hierynomus/security/bc/BCMac;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
