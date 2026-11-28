.class public Lcom/hierynomus/smbj/auth/AuthenticateResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private negToken:[B

.field private netBiosName:Ljava/lang/String;

.field private signingKey:[B

.field private windowsVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>([B)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->negToken:[B

    return-void
.end method


# virtual methods
.method public getNegToken()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->negToken:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getNetBiosName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->netBiosName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getSigningKey()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->signingKey:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public getWindowsVersion()Lcom/hierynomus/ntlm/messages/WindowsVersion;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->windowsVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 2
    .line 3
    return-object v0
.end method

.method public setNegToken([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->negToken:[B

    .line 2
    .line 3
    return-void
.end method

.method public setNetBiosName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->netBiosName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setSigningKey([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->signingKey:[B

    .line 2
    .line 3
    return-void
.end method

.method public setWindowsVersion(Lcom/hierynomus/ntlm/messages/WindowsVersion;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hierynomus/smbj/auth/AuthenticateResponse;->windowsVersion:Lcom/hierynomus/ntlm/messages/WindowsVersion;

    .line 2
    .line 3
    return-void
.end method
