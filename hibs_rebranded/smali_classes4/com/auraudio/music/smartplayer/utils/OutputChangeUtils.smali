.class public Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "OutputChangeUtils"

.field private static volatile utils:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;


# instance fields
.field private mContentOb:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->utils:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->utils:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->utils:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->utils:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;

    .line 27
    .line 28
    return-object v0
.end method


# virtual methods
.method public regsiterLiseter()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->mContentOb:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;-><init>(Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->mContentOb:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;

    .line 11
    .line 12
    :cond_0
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v1, "sys.audio.hw.output"

    .line 21
    .line 22
    invoke-static {v1}, Landroid/provider/Settings$Global;->getUriFor(Ljava/lang/String;)Landroid/net/Uri;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x1

    .line 27
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->mContentOb:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;

    .line 28
    .line 29
    invoke-virtual {v0, v1, v2, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public unregisterLisenter()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->mContentOb:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->mContentOb:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils;->mContentOb:Lcom/auraudio/music/smartplayer/utils/OutputChangeUtils$SettingsValueChangeContentObserver;

    .line 20
    .line 21
    :cond_0
    return-void
.end method
