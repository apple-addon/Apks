.class public LLb/t0;
.super Ljavax/security/auth/login/Configuration;
.source "SourceFile"


# instance fields
.field public a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljavax/security/auth/login/Configuration;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, LLb/t0;->a:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljavax/security/auth/login/Configuration;-><init>()V

    .line 4
    iput-object p1, p0, LLb/t0;->a:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)[Ljavax/security/auth/login/AppConfigurationEntry;
    .locals 3

    .line 1
    new-instance p1, Ljavax/security/auth/login/AppConfigurationEntry;

    .line 2
    .line 3
    sget-object v0, Ljavax/security/auth/login/AppConfigurationEntry$LoginModuleControlFlag;->REQUIRED:Ljavax/security/auth/login/AppConfigurationEntry$LoginModuleControlFlag;

    .line 4
    .line 5
    iget-object v1, p0, LLb/t0;->a:Ljava/util/Map;

    .line 6
    .line 7
    const-string v2, "com.sun.security.auth.module.Krb5LoginModule"

    .line 8
    .line 9
    invoke-direct {p1, v2, v0, v1}, Ljavax/security/auth/login/AppConfigurationEntry;-><init>(Ljava/lang/String;Ljavax/security/auth/login/AppConfigurationEntry$LoginModuleControlFlag;Ljava/util/Map;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    new-array v0, v0, [Ljavax/security/auth/login/AppConfigurationEntry;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    aput-object p1, v0, v1

    .line 17
    .line 18
    return-object v0
.end method
