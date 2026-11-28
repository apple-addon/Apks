.class public LF4/h;
.super Ljavax/mail/Authenticator;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljavax/mail/Authenticator;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LF4/h;->a:Ljava/lang/String;

    .line 3
    iput-object v0, p0, LF4/h;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljavax/mail/Authenticator;-><init>()V

    .line 5
    iput-object p1, p0, LF4/h;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, LF4/h;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getPasswordAuthentication()Ljavax/mail/PasswordAuthentication;
    .locals 3

    .line 1
    new-instance v0, Ljavax/mail/PasswordAuthentication;

    .line 2
    .line 3
    iget-object v1, p0, LF4/h;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, LF4/h;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljavax/mail/PasswordAuthentication;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
