.class Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "RxFilePermission"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$GetEnsureDialogCallback;
    }
.end annotation


# instance fields
.field mEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$GetEnsureDialogCallback;

.field private mPermissionPathList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;",
            ">;"
        }
    .end annotation
.end field

.field private mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;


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
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mPermissionPathList:Ljava/util/List;

    .line 6
    .line 7
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->lambda$request2$0(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->ensurePermissionPathList()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->getFileUriIfPermissionGranted(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic access$1300(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1400(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->notifyFilePermissionRequestFailed()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic access$900(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Ljava/lang/String;)Lja/B;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestPermissionFromSystem(Ljava/lang/String;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private checkIfAlreadyHasPermission(Ljava/lang/String;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lja/B<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$4;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$4;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lja/B;->map(Lra/o;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method private declared-synchronized ensurePermissionPathList()V
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mPermissionPathList:Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const-string v1, "key_file_permissions_json"

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$7;

    .line 30
    .line 31
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$7;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/google/gson/reflect/TypeToken;->getType()Ljava/lang/reflect/Type;

    .line 35
    .line 36
    .line 37
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 38
    :try_start_2
    invoke-virtual {v1, v0, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/util/List;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mPermissionPathList:Ljava/util/List;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    goto :goto_1

    .line 49
    :catch_0
    move-exception v0

    .line 50
    :try_start_3
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mPermissionPathList:Ljava/util/List;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    .line 61
    :goto_0
    monitor-exit p0

    .line 62
    return-void

    .line 63
    :goto_1
    monitor-exit p0

    .line 64
    throw v0
.end method

.method private getFileUriIfPermissionGranted(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;
    .locals 7

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroid/content/ContentResolver;->getPersistedUriPermissions()Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mPermissionPathList:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    if-eqz v3, :cond_4

    .line 32
    .line 33
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    check-cast v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;

    .line 38
    .line 39
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 40
    .line 41
    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->getUri()Landroid/net/Uri;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-static {v4, v5}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getPath(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->getPath()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v5

    .line 55
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-nez v5, :cond_1

    .line 60
    .line 61
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->getPath()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    invoke-virtual {p1, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_1

    .line 70
    .line 71
    invoke-virtual {p1, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-eqz v4, :cond_1

    .line 76
    .line 77
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->getUri()Landroid/net/Uri;

    .line 78
    .line 79
    .line 80
    move-result-object v4

    .line 81
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v6

    .line 89
    if-eqz v6, :cond_1

    .line 90
    .line 91
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v6

    .line 95
    check-cast v6, Landroid/content/UriPermission;

    .line 96
    .line 97
    invoke-virtual {v6}, Landroid/content/UriPermission;->getUri()Landroid/net/Uri;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    invoke-virtual {v6, v4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v6

    .line 105
    if-eqz v6, :cond_2

    .line 106
    .line 107
    invoke-virtual {v4}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->getPath()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    if-eqz v1, :cond_3

    .line 120
    .line 121
    const-string p1, ""

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_3
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->getPath()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    add-int/lit8 v1, v1, 0x1

    .line 133
    .line 134
    invoke-virtual {p1, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    :goto_0
    invoke-static {v4, v0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$1500(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 143
    .line 144
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->getUri()Landroid/net/Uri;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;->getPath()Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    invoke-direct {v0, v1, v2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;-><init>(Landroid/net/Uri;Ljava/lang/String;Landroid/net/Uri;)V

    .line 153
    .line 154
    .line 155
    return-object v0

    .line 156
    :cond_4
    return-object v1
.end method

.method private getSDCardUuid(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string v0, ":"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    array-length v2, v1

    .line 10
    const/4 v3, 0x2

    .line 11
    if-lt v2, v3, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    aget-object p1, v1, p1

    .line 15
    .line 16
    new-instance v1, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    :cond_0
    return-object p1
.end method

.method private static synthetic lambda$request2$0(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p1, v0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method private notifyFilePermissionRequestFailed()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->rxResult:LOa/e;

    .line 4
    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 6
    .line 7
    sget v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 8
    .line 9
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 10
    .line 11
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 12
    .line 13
    const/4 v4, 0x0

    .line 14
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, LOa/e;->onNext(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 21
    .line 22
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->rxResult:LOa/e;

    .line 23
    .line 24
    invoke-virtual {v0}, LOa/e;->onComplete()V

    .line 25
    .line 26
    .line 27
    iput-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 28
    .line 29
    return-void
.end method

.method private requestPermissionFromSystem(Ljava/lang/String;)Lja/B;
    .locals 4
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lja/B<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$1200(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    const-string v0, "tag-f sActivity is null"

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 18
    .line 19
    sget v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 20
    .line 21
    new-instance v3, Ljava/io/File;

    .line 22
    .line 23
    invoke-direct {v3, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    return-object p1

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 35
    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    const-string v0, "tag-f already has a request."

    .line 39
    .line 40
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 44
    .line 45
    sget v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_FAILED:I

    .line 46
    .line 47
    new-instance v3, Ljava/io/File;

    .line 48
    .line 49
    invoke-direct {v3, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-direct {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    return-object p1

    .line 60
    :cond_1
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 61
    .line 62
    new-instance v2, Ljava/io/File;

    .line 63
    .line 64
    invoke-direct {v2, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    invoke-direct {v0, v2, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;-><init>(Ljava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestCallback;)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 71
    .line 72
    invoke-static {}, LOa/e;->j()LOa/e;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 77
    .line 78
    iput-object p1, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->rxResult:LOa/e;

    .line 79
    .line 80
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$GetEnsureDialogCallback;

    .line 81
    .line 82
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$5;

    .line 83
    .line 84
    invoke-direct {v1, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$5;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)V

    .line 85
    .line 86
    .line 87
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$6;

    .line 88
    .line 89
    invoke-direct {v2, p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$6;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v0, v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$GetEnsureDialogCallback;->getEnsureDialog(Landroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;)Landroid/app/Dialog;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    .line 97
    .line 98
    .line 99
    return-object p1
.end method

.method private savePermissionPathList()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getGsonMapper()Lcom/google/gson/Gson;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mPermissionPathList:Ljava/util/List;

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const-string v2, "key_file_permissions_json"

    .line 24
    .line 25
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 26
    .line 27
    .line 28
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public getRequest()Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 2
    .line 3
    return-object v0
.end method

.method public onRequestResult(IILandroid/content/Intent;)V
    .locals 5

    .line 1
    const/16 v0, 0x2a

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, -0x1

    .line 5
    if-ne p1, v0, :cond_1

    .line 6
    .line 7
    if-ne p2, v2, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    invoke-virtual {p1, p2, v1}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    const/16 v0, 0x2712

    .line 26
    .line 27
    if-eq p1, v0, :cond_2

    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    if-eq p2, v2, :cond_3

    .line 31
    .line 32
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->notifyFilePermissionRequestFailed()V

    .line 33
    .line 34
    .line 35
    const-string p1, "tag-f permission denied."

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_3
    invoke-virtual {p3}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->getPath(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    if-eqz p3, :cond_4

    .line 58
    .line 59
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->notifyFilePermissionRequestFailed()V

    .line 60
    .line 61
    .line 62
    new-instance p2, Ljava/lang/StringBuilder;

    .line 63
    .line 64
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string p3, "tag-f invalid uri : "

    .line 68
    .line 69
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_4
    new-instance p3, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 90
    .line 91
    .line 92
    const-string v0, "tag-f onActivityResult uri : "

    .line 93
    .line 94
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p3

    .line 108
    invoke-static {p3}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    invoke-static {p3, p2, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/DocumentsUtils;->saveTreeUri(Landroid/content/Context;Ljava/lang/String;Landroid/net/Uri;)Z

    .line 116
    .line 117
    .line 118
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 119
    .line 120
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 121
    .line 122
    invoke-virtual {p3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object p3

    .line 126
    invoke-virtual {p3, p2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 127
    .line 128
    .line 129
    move-result p3

    .line 130
    if-nez p3, :cond_5

    .line 131
    .line 132
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->notifyFilePermissionRequestFailed()V

    .line 133
    .line 134
    .line 135
    const-string p1, "tag-f wrong path."

    .line 136
    .line 137
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :cond_5
    invoke-static {}, Lcom/auraudio/music/smartplayer/InitUtil;->getApplicationContext()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    move-result-object p3

    .line 145
    invoke-virtual {p3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 146
    .line 147
    .line 148
    move-result-object p3

    .line 149
    invoke-virtual {p3, p1, v1}, Landroid/content/ContentResolver;->takePersistableUriPermission(Landroid/net/Uri;I)V

    .line 150
    .line 151
    .line 152
    new-instance p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;

    .line 153
    .line 154
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    invoke-direct {p3, v0, p2}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$PermissionPath;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mPermissionPathList:Ljava/util/List;

    .line 162
    .line 163
    invoke-interface {v0, p3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-nez v0, :cond_6

    .line 168
    .line 169
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mPermissionPathList:Ljava/util/List;

    .line 170
    .line 171
    invoke-interface {v0, p3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    :cond_6
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->savePermissionPathList()V

    .line 175
    .line 176
    .line 177
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 178
    .line 179
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 180
    .line 181
    invoke-virtual {p3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p3

    .line 185
    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result p3

    .line 189
    if-eqz p3, :cond_7

    .line 190
    .line 191
    const-string p3, ""

    .line 192
    .line 193
    goto :goto_0

    .line 194
    :cond_7
    iget-object p3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 195
    .line 196
    iget-object p3, p3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 197
    .line 198
    invoke-virtual {p3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p3

    .line 202
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    add-int/lit8 v0, v0, 0x1

    .line 207
    .line 208
    invoke-virtual {p3, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 209
    .line 210
    .line 211
    move-result-object p3

    .line 212
    :goto_0
    invoke-virtual {p1}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->getSDCardUuid(Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-static {p1, v0, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager;->access$1500(Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 221
    .line 222
    .line 223
    move-result-object p3

    .line 224
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 225
    .line 226
    iget-object v0, v0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->rxResult:LOa/e;

    .line 227
    .line 228
    if-eqz v0, :cond_8

    .line 229
    .line 230
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 231
    .line 232
    sget v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_OK:I

    .line 233
    .line 234
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 235
    .line 236
    iget-object v3, v3, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->file:Ljava/io/File;

    .line 237
    .line 238
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 239
    .line 240
    invoke-direct {v4, p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;-><init>(Landroid/net/Uri;Ljava/lang/String;Landroid/net/Uri;)V

    .line 241
    .line 242
    .line 243
    invoke-direct {v1, v2, v3, v4}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0, v1}, LOa/e;->onNext(Ljava/lang/Object;)V

    .line 247
    .line 248
    .line 249
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 250
    .line 251
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;->rxResult:LOa/e;

    .line 252
    .line 253
    invoke-virtual {p1}, LOa/e;->onComplete()V

    .line 254
    .line 255
    .line 256
    :cond_8
    const/4 p1, 0x0

    .line 257
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mRequest:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RequestingObject;

    .line 258
    .line 259
    return-void
.end method

.method public request(Ljava/lang/String;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lja/B<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$3;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public request2(Ljava/lang/String;)Lja/B;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lja/B<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->checkIfAlreadyHasPermission(Ljava/lang/String;)Lja/B;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->requestPermissionFromSystem(Ljava/lang/String;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/f;

    .line 10
    .line 11
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/f;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-static {v0, p1, v1}, Lja/B;->zip(Lja/G;Lja/G;Lra/c;)Lja/B;

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1
.end method

.method public requestSync(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->ensurePermissionPathList()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->path:Ljava/lang/String;

    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->getFileUriIfPermissionGranted(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v2, v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;->fileUri:Landroid/net/Uri;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    new-instance p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 17
    .line 18
    sget v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$Result;->RESULT_OK:I

    .line 19
    .line 20
    new-instance v3, Ljava/io/File;

    .line 21
    .line 22
    invoke-direct {v3, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p1, v2, v3, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;-><init>(ILjava/io/File;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FileDocumentInfo;)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :cond_0
    invoke-static {v0}, Lja/B;->just(Ljava/lang/Object;)Lja/B;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {v1, v2}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$2;

    .line 42
    .line 43
    invoke-direct {v2, p0, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$2;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Lja/B;->flatMap(Lra/o;)Lja/B;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-static {}, LNa/b;->c()Lja/J;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$1;

    .line 59
    .line 60
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$1;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v1}, Lja/B;->subscribe(Lra/g;)Loa/c;

    .line 64
    .line 65
    .line 66
    :goto_0
    iget-boolean v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->done:Z

    .line 67
    .line 68
    if-nez v0, :cond_1

    .line 69
    .line 70
    iget-object v0, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->lock:Ljava/lang/Object;

    .line 71
    .line 72
    monitor-enter v0

    .line 73
    :try_start_0
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->lock:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :catchall_0
    move-exception p1

    .line 80
    goto :goto_2

    .line 81
    :catch_0
    move-exception v1

    .line 82
    :try_start_1
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 83
    .line 84
    .line 85
    :goto_1
    monitor-exit v0

    .line 86
    goto :goto_0

    .line 87
    :goto_2
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 88
    throw p1

    .line 89
    :cond_1
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$FilePermissionRequest;->resp:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$AcquireFileResult;

    .line 90
    .line 91
    return-object p1
.end method

.method public setEnsureDialogCallback(Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$GetEnsureDialogCallback;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission;->mEnsureDialogCallback:Lcom/auraudio/music/smartplayer/mediaprovider/local/FileIoManager$RxFilePermission$GetEnsureDialogCallback;

    .line 2
    .line 3
    return-void
.end method
