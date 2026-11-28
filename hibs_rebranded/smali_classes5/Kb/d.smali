.class public LKb/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljavax/security/auth/Subject;


# direct methods
.method public constructor <init>()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/security/auth/login/LoginException;
        }
    .end annotation

    .line 1
    const-string v0, "jaaslounge.sso.jaas.config"

    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, LKb/d;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/security/auth/login/LoginException;
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljavax/security/auth/login/LoginContext;

    invoke-direct {v0, p1}, Ljavax/security/auth/login/LoginContext;-><init>(Ljava/lang/String;)V

    .line 4
    invoke-virtual {v0}, Ljavax/security/auth/login/LoginContext;->login()V

    .line 5
    invoke-virtual {v0}, Ljavax/security/auth/login/LoginContext;->getSubject()Ljavax/security/auth/Subject;

    move-result-object p1

    iput-object p1, p0, LKb/d;->a:Ljavax/security/auth/Subject;

    return-void
.end method


# virtual methods
.method public a(I)Ljavax/security/auth/kerberos/KerberosKey;
    .locals 4

    .line 1
    iget-object v0, p0, LKb/d;->a:Ljavax/security/auth/Subject;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljavax/security/auth/Subject;->getPrivateCredentials()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const/4 v1, 0x0

    .line 12
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    instance-of v3, v2, Ljavax/security/auth/kerberos/KerberosKey;

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    check-cast v2, Ljavax/security/auth/kerberos/KerberosKey;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljavax/security/auth/kerberos/KerberosKey;->getKeyType()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-ne v3, p1, :cond_0

    .line 33
    .line 34
    move-object v1, v2

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return-object v1
.end method

.method public b()[Ljavax/security/auth/kerberos/KerberosKey;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LKb/d;->a:Ljavax/security/auth/Subject;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljavax/security/auth/Subject;->getPrivateCredentials()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    instance-of v3, v2, Ljavax/security/auth/kerberos/KerberosKey;

    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    check-cast v2, Ljavax/security/auth/kerberos/KerberosKey;

    .line 31
    .line 32
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v1, 0x0

    .line 37
    new-array v1, v1, [Ljavax/security/auth/kerberos/KerberosKey;

    .line 38
    .line 39
    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, [Ljavax/security/auth/kerberos/KerberosKey;

    .line 44
    .line 45
    return-object v0
.end method

.method public c()Ljavax/security/auth/Subject;
    .locals 1

    .line 1
    iget-object v0, p0, LKb/d;->a:Ljavax/security/auth/Subject;

    .line 2
    .line 3
    return-object v0
.end method
