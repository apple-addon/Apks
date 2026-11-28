.class public Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ServerTokenConfig"
.end annotation


# instance fields
.field private account:Ljava/lang/String;

.field private alias:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private isAnonymous:Z

.field private password:Ljava/lang/String;

.field private serverUrl:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->serverUrl:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->account:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->password:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getAccount()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->account:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAlias()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->alias:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPassword()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->password:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getServerUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->serverUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public isAnonymous()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->isAnonymous:Z

    .line 2
    .line 3
    return v0
.end method

.method public setAccount(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->account:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setAlias(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->alias:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setAnonymous(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->isAnonymous:Z

    .line 2
    .line 3
    return-void
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setPassword(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->password:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setServerUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/webdav/WebdavManager$TokenCache$ServerTokenConfig;->serverUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
