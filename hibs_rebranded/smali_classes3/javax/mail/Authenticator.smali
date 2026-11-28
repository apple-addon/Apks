.class public abstract Ljavax/mail/Authenticator;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private requestingPort:I

.field private requestingPrompt:Ljava/lang/String;

.field private requestingProtocol:Ljava/lang/String;

.field private requestingSite:Ljava/net/InetAddress;

.field private requestingUserName:Ljava/lang/String;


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

.method private reset()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Ljavax/mail/Authenticator;->requestingSite:Ljava/net/InetAddress;

    .line 3
    .line 4
    const/4 v1, -0x1

    .line 5
    iput v1, p0, Ljavax/mail/Authenticator;->requestingPort:I

    .line 6
    .line 7
    iput-object v0, p0, Ljavax/mail/Authenticator;->requestingProtocol:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Ljavax/mail/Authenticator;->requestingPrompt:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Ljavax/mail/Authenticator;->requestingUserName:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final getDefaultUserName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/mail/Authenticator;->requestingUserName:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPasswordAuthentication()Ljavax/mail/PasswordAuthentication;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final getRequestingPort()I
    .locals 1

    .line 1
    iget v0, p0, Ljavax/mail/Authenticator;->requestingPort:I

    .line 2
    .line 3
    return v0
.end method

.method public final getRequestingPrompt()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/mail/Authenticator;->requestingPrompt:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRequestingProtocol()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/mail/Authenticator;->requestingProtocol:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getRequestingSite()Ljava/net/InetAddress;
    .locals 1

    .line 1
    iget-object v0, p0, Ljavax/mail/Authenticator;->requestingSite:Ljava/net/InetAddress;

    .line 2
    .line 3
    return-object v0
.end method

.method public final requestPasswordAuthentication(Ljava/net/InetAddress;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljavax/mail/PasswordAuthentication;
    .locals 0

    .line 1
    invoke-direct {p0}, Ljavax/mail/Authenticator;->reset()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljavax/mail/Authenticator;->requestingSite:Ljava/net/InetAddress;

    .line 5
    .line 6
    iput p2, p0, Ljavax/mail/Authenticator;->requestingPort:I

    .line 7
    .line 8
    iput-object p3, p0, Ljavax/mail/Authenticator;->requestingProtocol:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Ljavax/mail/Authenticator;->requestingPrompt:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Ljavax/mail/Authenticator;->requestingUserName:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljavax/mail/Authenticator;->getPasswordAuthentication()Ljavax/mail/PasswordAuthentication;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
