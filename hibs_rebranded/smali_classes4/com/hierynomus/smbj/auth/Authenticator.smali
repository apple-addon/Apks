.class public interface abstract Lcom/hierynomus/smbj/auth/Authenticator;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract authenticate(Lcom/hierynomus/smbj/auth/AuthenticationContext;[BLcom/hierynomus/smbj/session/Session;)Lcom/hierynomus/smbj/auth/AuthenticateResponse;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract init(Lcom/hierynomus/smbj/SmbConfig;)V
.end method

.method public abstract supports(Lcom/hierynomus/smbj/auth/AuthenticationContext;)Z
.end method
