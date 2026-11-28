.class public Lcom/auraudio/music/smartplayer/JsonRecorder;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/IPlayerStateRecorder;


# static fields
.field public static final MY_KEY:Ljava/lang/String; = "JsonRecorder"

.field private static final logger:Lorg/apache/log4j/Logger;


# instance fields
.field detail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

.field index:I

.field transient mAutoSave:Z

.field transient mContext:Landroid/content/Context;

.field mode:Ljava/lang/String;

.field playlist:Ljava/lang/String;

.field position:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/JsonRecorder;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/JsonRecorder;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mAutoSave:Z

    .line 11
    .line 12
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mContext:Landroid/content/Context;

    .line 13
    .line 14
    return-void
.end method

.method private restore()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "JsonRecorder"

    .line 9
    .line 10
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    :try_start_0
    const-class v2, Lcom/auraudio/music/smartplayer/JsonRecorder;

    .line 21
    .line 22
    invoke-virtual {v1, v0, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/auraudio/music/smartplayer/JsonRecorder;

    .line 27
    .line 28
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/JsonRecorder;->playlist:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->playlist:Ljava/lang/String;

    .line 31
    .line 32
    iget v1, v0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 33
    .line 34
    iput v1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 35
    .line 36
    iget v1, v0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 37
    .line 38
    iput v1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 39
    .line 40
    iget-object v1, v0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mode:Ljava/lang/String;

    .line 41
    .line 42
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mode:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/JsonRecorder;->detail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->detail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    return-void

    .line 49
    :catch_0
    move-exception v0

    .line 50
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    const/4 v0, -0x1

    .line 54
    iput v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 55
    .line 56
    iput v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 57
    .line 58
    :cond_0
    return-void
.end method


# virtual methods
.method public autoSave(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mAutoSave:Z

    .line 2
    .line 3
    return-void
.end method

.method public clear()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mContext:Landroid/content/Context;

    .line 7
    .line 8
    const-string v3, "JsonRecorder"

    .line 9
    .line 10
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->detail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->restore()V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->restore()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->detail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 12
    .line 13
    return-object v0
.end method

.method public index()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->restore()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 9
    .line 10
    return v0
.end method

.method public mode()Lcom/auraudio/music/smartplayer/meta/PlayMode;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mode:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->restore()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mode:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/PlayMode;->valueOf(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/PlayMode;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public playlist()Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->playlist:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->restore()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->playlist:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    sget-object v0, Lcom/auraudio/music/smartplayer/JsonRecorder;->logger:Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    const-string v1, "restore playlist failed."

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    return-object v0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->playlist:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->get(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public position()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 2
    .line 3
    if-gez v0, :cond_0

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->restore()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 9
    .line 10
    return v0
.end method

.method public record(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;II)Z
    .locals 0

    .line 4
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->playlist:Ljava/lang/String;

    .line 5
    iput p2, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 6
    iput p3, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 7
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mAutoSave:Z

    if-eqz p1, :cond_0

    .line 8
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->save()Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public record(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;IILcom/auraudio/music/smartplayer/meta/PlayMode;)Z
    .locals 0

    .line 14
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->playlist:Ljava/lang/String;

    .line 15
    iput p2, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 16
    iput p3, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 17
    invoke-virtual {p4}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mode:Ljava/lang/String;

    .line 18
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mAutoSave:Z

    if-eqz p1, :cond_0

    .line 19
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->save()Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public record(Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;ILcom/auraudio/music/smartplayer/meta/PlayMode;)Z
    .locals 0

    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->name()Ljava/lang/String;

    move-result-object p3

    iput-object p3, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->playlist:Ljava/lang/String;

    .line 10
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/meta/playlist/Playlist;->getPosition()I

    move-result p1

    iput p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 11
    iput p2, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 12
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mAutoSave:Z

    if-eqz p1, :cond_0

    .line 13
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->save()Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public record(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)Z
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->detail:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 2
    iget-boolean p1, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mAutoSave:Z

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/JsonRecorder;->save()Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public save()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->playlist:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_2

    .line 9
    .line 10
    iget v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->index:I

    .line 11
    .line 12
    if-ltz v0, :cond_2

    .line 13
    .line 14
    iget v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->position:I

    .line 15
    .line 16
    if-ltz v0, :cond_2

    .line 17
    .line 18
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mode:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    :try_start_0
    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    goto :goto_0

    .line 36
    :catch_0
    move-exception v0

    .line 37
    sget-object v2, Lcom/auraudio/music/smartplayer/JsonRecorder;->logger:Lorg/apache/log4j/Logger;

    .line 38
    .line 39
    const-string v3, "Serialize failed."

    .line 40
    .line 41
    invoke-virtual {v2, v3}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 45
    .line 46
    .line 47
    const/4 v0, 0x0

    .line 48
    :goto_0
    if-nez v0, :cond_1

    .line 49
    .line 50
    sget-object v0, Lcom/auraudio/music/smartplayer/JsonRecorder;->logger:Lorg/apache/log4j/Logger;

    .line 51
    .line 52
    const-string v2, "Serialize got null.."

    .line 53
    .line 54
    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return v1

    .line 58
    :cond_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const-string v2, "JsonRecorder"

    .line 63
    .line 64
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/JsonRecorder;->mContext:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {v1, v2, v0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 67
    .line 68
    .line 69
    const/4 v0, 0x1

    .line 70
    return v0

    .line 71
    :cond_2
    :goto_1
    const-string v0, "tag-f JsonRecorder update error because of invalid params."

    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return v1
.end method
