.class public Lcom/auraudio/music/helpers/SdCardCallBack;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/helpers/SdCardCallBack$SdCardNotification;
    }
.end annotation


# static fields
.field public static sdCardCallBack:Lcom/auraudio/music/helpers/SdCardCallBack;


# instance fields
.field private sdCardNotification:Lcom/auraudio/music/helpers/SdCardCallBack$SdCardNotification;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/auraudio/music/helpers/SdCardCallBack;->sdCardNotification:Lcom/auraudio/music/helpers/SdCardCallBack$SdCardNotification;

    .line 6
    .line 7
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/helpers/SdCardCallBack;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/helpers/SdCardCallBack;->sdCardCallBack:Lcom/auraudio/music/helpers/SdCardCallBack;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/helpers/SdCardCallBack;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/helpers/SdCardCallBack;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/helpers/SdCardCallBack;->sdCardCallBack:Lcom/auraudio/music/helpers/SdCardCallBack;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/helpers/SdCardCallBack;->sdCardCallBack:Lcom/auraudio/music/helpers/SdCardCallBack;

    .line 13
    .line 14
    return-object v0
.end method


# virtual methods
.method public deletePathNotification(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SdCardCallBack;->sdCardNotification:Lcom/auraudio/music/helpers/SdCardCallBack$SdCardNotification;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-interface {v0, p1}, Lcom/auraudio/music/helpers/SdCardCallBack$SdCardNotification;->deletePath(Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public getSdCardNotificationListener()Lcom/auraudio/music/helpers/SdCardCallBack$SdCardNotification;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/helpers/SdCardCallBack;->sdCardNotification:Lcom/auraudio/music/helpers/SdCardCallBack$SdCardNotification;

    .line 2
    .line 3
    return-object v0
.end method

.method public setSdCardNotificationListener(Lcom/auraudio/music/helpers/SdCardCallBack$SdCardNotification;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/helpers/SdCardCallBack;->sdCardNotification:Lcom/auraudio/music/helpers/SdCardCallBack$SdCardNotification;

    .line 2
    .line 3
    return-void
.end method
