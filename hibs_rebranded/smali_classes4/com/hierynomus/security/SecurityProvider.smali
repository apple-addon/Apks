.class public interface abstract Lcom/hierynomus/security/SecurityProvider;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract getCipher(Ljava/lang/String;)Lcom/hierynomus/security/Cipher;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation
.end method

.method public abstract getDigest(Ljava/lang/String;)Lcom/hierynomus/security/MessageDigest;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation
.end method

.method public abstract getMac(Ljava/lang/String;)Lcom/hierynomus/security/Mac;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/hierynomus/security/SecurityException;
        }
    .end annotation
.end method
