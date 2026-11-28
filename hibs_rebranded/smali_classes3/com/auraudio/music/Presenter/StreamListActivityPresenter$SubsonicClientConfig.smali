.class public Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/StreamListActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SubsonicClientConfig"
.end annotation


# instance fields
.field public allowSelfSignedCertificate:Z

.field public baseUrl:Ljava/lang/String;

.field public clientID:Ljava/lang/String;

.field public debug:Z

.field public forcePlainTextPassword:Z

.field private id:Ljava/lang/String;

.field public isRealProtocolVersion:Z

.field public minimalProtocolVersion:Ljava/lang/String;

.field public name:Ljava/lang/String;

.field public password:Ljava/lang/String;

.field public username:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->baseUrl:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->username:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->password:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->minimalProtocolVersion:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->clientID:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->name:Ljava/lang/String;

    .line 15
    .line 16
    iput-boolean p7, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->allowSelfSignedCertificate:Z

    .line 17
    .line 18
    const-string p1, ""

    .line 19
    .line 20
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->id:Ljava/lang/String;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;

    .line 6
    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    return v0

    .line 10
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->id:Ljava/lang/String;

    .line 11
    .line 12
    check-cast p1, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->id:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->id:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/StreamListActivityPresenter$SubsonicClientConfig;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
