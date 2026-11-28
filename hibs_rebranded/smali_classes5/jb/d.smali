.class public Ljb/d;
.super Ljavax/servlet/http/HttpServletRequestWrapper;
.source "SourceFile"


# instance fields
.field public a:Ljava/security/Principal;


# direct methods
.method public constructor <init>(Ljavax/servlet/http/HttpServletRequest;Ljava/security/Principal;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljavax/servlet/http/HttpServletRequestWrapper;-><init>(Ljavax/servlet/http/HttpServletRequest;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ljb/d;->a:Ljava/security/Principal;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAuthType()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NTLM"

    .line 2
    .line 3
    return-object v0
.end method

.method public getRemoteUser()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Ljb/d;->a:Ljava/security/Principal;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/security/Principal;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getUserPrincipal()Ljava/security/Principal;
    .locals 1

    .line 1
    iget-object v0, p0, Ljb/d;->a:Ljava/security/Principal;

    .line 2
    .line 3
    return-object v0
.end method
