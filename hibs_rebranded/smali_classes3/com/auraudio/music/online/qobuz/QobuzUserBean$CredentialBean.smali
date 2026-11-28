.class public Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/online/qobuz/QobuzUserBean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "CredentialBean"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;
    }
.end annotation


# instance fields
.field private description:Ljava/lang/String;

.field private id:I

.field private label:Ljava/lang/String;

.field private parameters:Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;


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
.method public getDescription()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;->id:I

    .line 2
    .line 3
    return v0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getParameters()Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;->parameters:Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;

    .line 2
    .line 3
    return-object v0
.end method

.method public setDescription(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;->description:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setId(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;->id:I

    .line 2
    .line 3
    return-void
.end method

.method public setLabel(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setParameters(Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean;->parameters:Lcom/auraudio/music/online/qobuz/QobuzUserBean$CredentialBean$ParametersBean;

    .line 2
    .line 3
    return-void
.end method
