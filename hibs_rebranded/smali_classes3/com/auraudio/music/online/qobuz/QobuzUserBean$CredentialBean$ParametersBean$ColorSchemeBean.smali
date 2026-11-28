.class public Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean$ColorSchemeBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ColorSchemeBean"
.end annotation


# instance fields
.field private logo:Ljava/lang/String;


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
.method public getLogo()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean$ColorSchemeBean;->logo:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public setLogo(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean$ColorSchemeBean;->logo:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
