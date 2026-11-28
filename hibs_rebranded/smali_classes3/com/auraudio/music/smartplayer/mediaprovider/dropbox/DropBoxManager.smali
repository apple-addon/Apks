.class public Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager$HttpData;
    }
.end annotation


# static fields
.field private static final APP_KEY:Ljava/lang/String; = "hwchkf62q1m6yso"

.field private static final APP_SECRET:Ljava/lang/String; = "gibvtuc2541oc00"

.field private static final DROPBOX_OAUTH_SECRET:Ljava/lang/String; = "DROPBOX_OAUTH_SECRET"

.field private static final DROPBOX_OAUTH_TOKEN:Ljava/lang/String; = "DROPBOX_OAUTH_TOKEN"

.field private static final DROPBOX_UID:Ljava/lang/String; = "DROPBOX_UID"

.field private static access_token:Ljava/lang/String; = null

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static final mObject:Ljava/lang/Object;

.field public static final mRootPath:Ljava/lang/String; = ""

.field private static sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

.field private static sSecurityProvider:Lcom/dropbox/core/android/AuthActivity$SecurityProvider;


# instance fields
.field private enable:Z

.field private mAudioCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;",
            ">;"
        }
    .end annotation
.end field

.field private mContext:Landroid/content/Context;

.field private mDbxClient:Lcom/dropbox/core/v2/DbxClientV2;

.field private mFileCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/dropbox/core/v2/files/Metadata;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private mLoadingPath:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private mTrackCache:Landroid/util/LruCache;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/LruCache<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager$1;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager$1;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->sSecurityProvider:Lcom/dropbox/core/android/AuthActivity$SecurityProvider;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->access_token:Ljava/lang/String;

    .line 18
    .line 19
    new-instance v0, Ljava/lang/Object;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mObject:Ljava/lang/Object;

    .line 25
    .line 26
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Landroid/util/LruCache;

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mFileCache:Landroid/util/LruCache;

    .line 18
    .line 19
    new-instance v0, Landroid/util/LruCache;

    .line 20
    .line 21
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mAudioCache:Landroid/util/LruCache;

    .line 25
    .line 26
    new-instance v0, Landroid/util/LruCache;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mTrackCache:Landroid/util/LruCache;

    .line 33
    .line 34
    const/4 v0, 0x0

    .line 35
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->enable:Z

    .line 36
    .line 37
    invoke-static {}, Lcom/hiby/music/sdk/HibyMusicSdk;->context()Landroid/content/Context;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 42
    .line 43
    const-string v1, "hwchkf62q1m6yso"

    .line 44
    .line 45
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->checkAppBeforeAuth(Landroid/content/Context;Ljava/lang/String;)Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iput-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->enable:Z

    .line 50
    .line 51
    return-void
.end method

.method public static checkAppBeforeAuth(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 5

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.intent.action.VIEW"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v2, "db-"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, "://"

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v3, "/connect"

    .line 43
    .line 44
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    const/4 v3, 0x0

    .line 63
    invoke-virtual {v1, v0, v3}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const-class v1, Lcom/dropbox/core/android/AuthActivity;

    .line 68
    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    if-nez v4, :cond_0

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    if-le v4, v2, :cond_1

    .line 83
    .line 84
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 85
    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 89
    .line 90
    .line 91
    const-string v1, "There are multiple apps registered for the AuthActivity URI scheme ("

    .line 92
    .line 93
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string p1, ").  Another app may be trying to  impersonate this app, so authentication will be disabled."

    .line 100
    .line 101
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    return v3

    .line 112
    :cond_1
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    check-cast v0, Landroid/content/pm/ResolveInfo;

    .line 117
    .line 118
    if-eqz v0, :cond_3

    .line 119
    .line 120
    iget-object v4, v0, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 121
    .line 122
    if-eqz v4, :cond_3

    .line 123
    .line 124
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    iget-object v0, v0, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 129
    .line 130
    iget-object v0, v0, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 131
    .line 132
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    if-nez p0, :cond_2

    .line 137
    .line 138
    goto :goto_0

    .line 139
    :cond_2
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 140
    .line 141
    const-string p1, "tag-s checkAppBeforeAuth success!"

    .line 142
    .line 143
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    return v2

    .line 147
    :cond_3
    :goto_0
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 148
    .line 149
    new-instance v0, Ljava/lang/StringBuilder;

    .line 150
    .line 151
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 152
    .line 153
    .line 154
    const-string v2, "There must be a "

    .line 155
    .line 156
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v1

    .line 163
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    const-string v1, " within your app\'s package registered for your URI scheme ("

    .line 167
    .line 168
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    const-string p1, "). However, it appears that an activity in a different package is registered for that scheme instead. If you have multiple apps that all want to use the same accesstoken pair, designate one of them to do authentication and have the other apps launch it and then retrieve the token pair from it."

    .line 175
    .line 176
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    return v3

    .line 187
    :cond_4
    :goto_1
    sget-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 188
    .line 189
    new-instance v0, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 192
    .line 193
    .line 194
    const-string v2, "URI scheme in your app\'s manifest is not set up correctly. You should have a "

    .line 195
    .line 196
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    const-string v1, " with the scheme: "

    .line 207
    .line 208
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    invoke-virtual {p0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 219
    .line 220
    .line 221
    return v3
.end method

.method private clearAllMemory()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mFileCache:Landroid/util/LruCache;

    .line 7
    .line 8
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mAudioCache:Landroid/util/LruCache;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mTrackCache:Landroid/util/LruCache;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method private static createStateNonce()Ljava/lang/String;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x10

    .line 3
    .line 4
    new-array v2, v1, [B

    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->getSecureRandom()Ljava/security/SecureRandom;

    .line 7
    .line 8
    .line 9
    move-result-object v3

    .line 10
    invoke-virtual {v3, v2}, Ljava/security/SecureRandom;->nextBytes([B)V

    .line 11
    .line 12
    .line 13
    new-instance v3, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v4, "oauth2:"

    .line 19
    .line 20
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    const/4 v5, 0x0

    .line 25
    :goto_0
    if-ge v5, v1, :cond_0

    .line 26
    .line 27
    aget-byte v6, v2, v5

    .line 28
    .line 29
    and-int/lit16 v6, v6, 0xff

    .line 30
    .line 31
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    new-array v7, v0, [Ljava/lang/Object;

    .line 36
    .line 37
    aput-object v6, v7, v4

    .line 38
    .line 39
    const-string v6, "%02x"

    .line 40
    .line 41
    invoke-static {v6, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    add-int/2addr v5, v0

    .line 49
    goto :goto_0

    .line 50
    :cond_0
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    return-object v0
.end method

.method private generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;
    .locals 14

    .line 1
    new-instance v13, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    .line 2
    .line 3
    const/4 v10, 0x0

    .line 4
    const/4 v11, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x0

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v7, 0x0

    .line 9
    const/4 v8, 0x1

    .line 10
    move-object v0, v13

    .line 11
    move-object v1, p1

    .line 12
    move-object/from16 v2, p2

    .line 13
    .line 14
    move-object/from16 v6, p3

    .line 15
    .line 16
    move-object/from16 v9, p4

    .line 17
    .line 18
    move-object/from16 v12, p5

    .line 19
    .line 20
    invoke-direct/range {v0 .. v12}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    return-object v13
.end method

.method private generateUriList(Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/dropbox/core/v2/files/Metadata;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager$HttpData;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "[common]"

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->getStreamPath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v2, 0x0

    .line 28
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-ge v2, v3, :cond_0

    .line 33
    .line 34
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    check-cast v3, Lcom/dropbox/core/v2/files/Metadata;

    .line 39
    .line 40
    invoke-virtual {v3}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {p0, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->getExtraHeader(Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    new-instance v4, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager$HttpData;

    .line 49
    .line 50
    invoke-direct {v4, p0, v1, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager$HttpData;-><init>(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    add-int/lit8 v2, v2, 0x1

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_0
    return-object v0
.end method

.method private getHttpEncoding(Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {}, Lvd/b;->c()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Ljava/net/URL;

    .line 6
    .line 7
    invoke-direct {v1, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/net/HttpURLConnection;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v1, Ljava/io/BufferedInputStream;

    .line 21
    .line 22
    invoke-direct {v1, p1}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    .line 23
    .line 24
    .line 25
    const/16 p1, 0xc8

    .line 26
    .line 27
    invoke-static {v1, p1}, Lvd/b;->f(Ljava/io/InputStream;I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move-object v0, p1

    .line 35
    :goto_0
    return-object v0
.end method

.method public static getInstance()Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 13
    .line 14
    invoke-direct {v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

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
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->sInstance:Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;

    .line 27
    .line 28
    return-object v0
.end method

.method public static getLoginUrl()Ljava/lang/String;
    .locals 9

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v7, "state"

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->createStateNonce()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v8

    .line 11
    const-string v1, "k"

    .line 12
    .line 13
    const-string v2, "hwchkf62q1m6yso"

    .line 14
    .line 15
    const-string v3, "n"

    .line 16
    .line 17
    const-string v4, "0"

    .line 18
    .line 19
    const-string v5, "api"

    .line 20
    .line 21
    const-string v6, "1"

    .line 22
    .line 23
    filled-new-array/range {v1 .. v8}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0}, Ljava/util/Locale;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v2, "www.dropbox.com"

    .line 32
    .line 33
    const-string v3, "1/connect"

    .line 34
    .line 35
    invoke-static {v0, v2, v3, v1}, Lcom/dropbox/core/DbxRequestUtil;->buildUrlWithParams(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
.end method

.method private static getSecureRandom()Ljava/security/SecureRandom;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->getSecurityProvider()Lcom/dropbox/core/android/AuthActivity$SecurityProvider;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-interface {v0}, Lcom/dropbox/core/android/AuthActivity$SecurityProvider;->getSecureRandom()Ljava/security/SecureRandom;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/security/SecureRandom;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method private static getSecurityProvider()Lcom/dropbox/core/android/AuthActivity$SecurityProvider;
    .locals 2

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mObject:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->sSecurityProvider:Lcom/dropbox/core/android/AuthActivity$SecurityProvider;

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw v1
.end method

.method private initClient(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/dropbox/core/DbxRequestConfig;

    .line 2
    .line 3
    const-string v1, "dropbox/java-tutorial"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/dropbox/core/DbxRequestConfig;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Lcom/dropbox/core/v2/DbxClientV2;

    .line 9
    .line 10
    invoke-direct {v1, v0, p1}, Lcom/dropbox/core/v2/DbxClientV2;-><init>(Lcom/dropbox/core/DbxRequestConfig;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mDbxClient:Lcom/dropbox/core/v2/DbxClientV2;

    .line 14
    .line 15
    return-void
.end method

.method private isEnable()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->enable:Z

    .line 2
    .line 3
    return v0
.end method

.method private resolveFileList(Ljava/util/List;I)Ljava/util/Map;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/dropbox/core/v2/files/Metadata;",
            ">;I)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/dropbox/core/v2/files/Metadata;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_4

    .line 7
    .line 8
    new-instance p2, Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v2, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    if-eqz p1, :cond_3

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    const/4 v4, 0x0

    .line 27
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-ge v4, v5, :cond_3

    .line 32
    .line 33
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Lcom/dropbox/core/v2/files/Metadata;

    .line 38
    .line 39
    instance-of v6, v5, Lcom/dropbox/core/v2/files/FolderMetadata;

    .line 40
    .line 41
    if-eqz v6, :cond_0

    .line 42
    .line 43
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_0
    instance-of v6, v5, Lcom/dropbox/core/v2/files/FileMetadata;

    .line 48
    .line 49
    if-eqz v6, :cond_2

    .line 50
    .line 51
    sget-object v6, Lcom/auraudio/music/smartplayer/utils/RecorderL;->supportTypeArray_File:[Ljava/lang/String;

    .line 52
    .line 53
    array-length v7, v6

    .line 54
    const/4 v8, 0x0

    .line 55
    :goto_1
    if-ge v8, v7, :cond_2

    .line 56
    .line 57
    aget-object v9, v6, v8

    .line 58
    .line 59
    invoke-virtual {v5}, Lcom/dropbox/core/v2/files/Metadata;->getName()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v10

    .line 63
    invoke-static {v10}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v10

    .line 67
    if-eqz v10, :cond_1

    .line 68
    .line 69
    invoke-virtual {v10, v9}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    if-eqz v9, :cond_1

    .line 74
    .line 75
    invoke-interface {p2, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_1
    add-int/lit8 v8, v8, 0x1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    invoke-interface {v2, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 86
    .line 87
    .line 88
    invoke-interface {v2, p2}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 89
    .line 90
    .line 91
    const-string p1, "dir_list"

    .line 92
    .line 93
    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    const-string p1, "file_list"

    .line 97
    .line 98
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    const-string p1, "everything"

    .line 102
    .line 103
    invoke-interface {v0, p1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    :cond_4
    return-object v0
.end method

.method public static setSecurityProvider(Lcom/dropbox/core/android/AuthActivity$SecurityProvider;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mObject:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sput-object p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->sSecurityProvider:Lcom/dropbox/core/android/AuthActivity$SecurityProvider;

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-void

    .line 8
    :catchall_0
    move-exception p0

    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    throw p0
.end method


# virtual methods
.method public checkIsLogin()Z
    .locals 6

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "DROPBOX_OAUTH_TOKEN"

    .line 8
    .line 9
    const/4 v3, 0x0

    .line 10
    invoke-virtual {v0, v2, v1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const-string v2, "DROPBOX_OAUTH_SECRET"

    .line 15
    .line 16
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v0, v2, v4, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    const-string v4, "DROPBOX_UID"

    .line 23
    .line 24
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 25
    .line 26
    invoke-virtual {v0, v4, v5, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    const-string v3, ""

    .line 33
    .line 34
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_0

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_0

    .line 55
    .line 56
    sput-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->access_token:Ljava/lang/String;

    .line 57
    .line 58
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->initClient(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    return v0

    .line 63
    :cond_0
    const/4 v0, 0x0

    .line 64
    return v0
.end method

.method public deleteFile(Ljava/lang/String;)Z
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mDbxClient:Lcom/dropbox/core/v2/DbxClientV2;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/dropbox/core/v2/DbxClientV2Base;->files()Lcom/dropbox/core/v2/files/DbxUserFilesRequests;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/dropbox/core/v2/files/DbxUserFilesRequests;->delete(Ljava/lang/String;)Lcom/dropbox/core/v2/files/Metadata;

    .line 8
    .line 9
    .line 10
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->clearAllMemory()V
    :try_end_0
    .catch Lcom/dropbox/core/DbxException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception p1

    .line 16
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    :goto_0
    return p1
.end method

.method public getExtraHeader(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "Authorization: Bearer "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->access_token:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "\r\n"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v0, "Dropbox-API-Arg: {\"path\":\""

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, "\"}"

    .line 42
    .line 43
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    return-object p1
.end method

.method public getStreamPath()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lcom/dropbox/core/DbxHost;->DEFAULT:Lcom/dropbox/core/DbxHost;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/dropbox/core/DbxHost;->getContent()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "2/files/download"

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/dropbox/core/DbxRequestUtil;->buildUri(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public loadAudioInfo(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQuery;)Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;
    .locals 19

    move-object/from16 v6, p0

    .line 1
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v7

    const/4 v1, 0x0

    if-nez v7, :cond_0

    .line 3
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;

    invoke-direct {v0, v1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 4
    :cond_0
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->isDirectory()Z

    move-result v8

    if-eqz v8, :cond_1

    .line 5
    iget-object v2, v6, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v2, v7}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;

    if-eqz v2, :cond_1

    return-object v2

    .line 6
    :cond_1
    const-string v2, "tag-n loadAudioInfo filelist size "

    const-string v3, "file_list"

    const-string v4, "no file list found for path : "

    const/4 v5, 0x0

    if-eqz v8, :cond_3

    .line 7
    iget-object v0, v6, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v0, v7}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    if-nez v0, :cond_2

    .line 8
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 9
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;

    invoke-direct {v0, v1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 10
    :cond_2
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    .line 11
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    .line 12
    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 13
    const-string v2, "dir_list"

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    .line 14
    invoke-direct {v6, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    move v9, v0

    move-object v10, v1

    move-object v11, v2

    move v12, v3

    goto/16 :goto_0

    .line 15
    :cond_3
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->parent()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    move-result-object v0

    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->path()Ljava/lang/String;

    move-result-object v0

    .line 16
    iget-object v9, v6, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mFileCache:Landroid/util/LruCache;

    invoke-virtual {v9, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map;

    if-nez v9, :cond_4

    .line 17
    sget-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 18
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;

    invoke-direct {v0, v1, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    return-object v0

    .line 19
    :cond_4
    invoke-interface {v9, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    .line 20
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 21
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 22
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/dropbox/core/v2/files/Metadata;

    .line 23
    invoke-virtual {v4}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    move-result-object v9

    .line 24
    invoke-virtual {v9, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_5

    .line 25
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 26
    invoke-interface {v1, v4}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 27
    :cond_6
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v0

    .line 28
    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 29
    invoke-direct {v6, v3}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    .line 30
    invoke-direct {v6, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->generateUriList(Ljava/util/List;)Ljava/util/List;

    move v12, v0

    move-object v11, v2

    move-object v10, v3

    const/4 v9, 0x0

    .line 31
    :goto_0
    new-instance v13, Landroid/util/SparseArray;

    invoke-direct {v13}, Landroid/util/SparseArray;-><init>()V

    .line 32
    new-instance v14, Landroid/util/SparseArray;

    invoke-direct {v14}, Landroid/util/SparseArray;-><init>()V

    const/4 v15, 0x0

    :goto_1
    if-ge v15, v12, :cond_10

    .line 33
    invoke-interface {v10, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/dropbox/core/v2/files/Metadata;

    .line 34
    invoke-interface {v11, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager$HttpData;

    .line 35
    invoke-virtual {v0}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    move-result-object v2

    const-string v3, "/"

    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/Util;->getFileNameNoExt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 36
    invoke-virtual {v0}, Lcom/dropbox/core/v2/files/Metadata;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/auraudio/music/smartplayer/utils/Util;->getExtension(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 37
    sget-object v4, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    move-object/from16 v16, v10

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v17, v11

    const-string v11, "tag-n name : "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v11, ", ext = "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 38
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v10

    const-string v11, "\nsize : "

    if-nez v10, :cond_a

    const-string v10, "m3u"

    invoke-virtual {v2, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_7

    const-string v10, "m3u8"

    invoke-virtual {v2, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_a

    .line 39
    :cond_7
    iget-object v1, v6, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v0}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_9

    .line 40
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "tag-n track cache match -> m3u : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 42
    invoke-virtual {v4, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 43
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v2, v5

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    add-int/lit8 v4, v2, 0x1

    .line 44
    invoke-virtual {v14, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v2, v4

    goto :goto_2

    :cond_8
    add-int v0, v9, v15

    .line 45
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v3, v5, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :goto_3
    move v5, v2

    goto/16 :goto_6

    .line 46
    :cond_9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    add-int v1, v9, v15

    .line 47
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v2, v5, v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_6

    .line 48
    :cond_a
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_c

    const-string v10, "iso"

    invoke-virtual {v2, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_c

    .line 49
    iget-object v1, v6, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v0}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_f

    .line 50
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "tag-n track cache match -> iso : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 52
    invoke-virtual {v4, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 53
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v2, v5

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    add-int/lit8 v4, v2, 0x1

    .line 54
    invoke-virtual {v14, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v2, v4

    goto :goto_4

    :cond_b
    add-int v0, v9, v15

    .line 55
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v3, v5, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_3

    .line 56
    :cond_c
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v10

    if-nez v10, :cond_e

    const-string v10, "cue"

    invoke-virtual {v2, v10}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_e

    .line 57
    iget-object v1, v6, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mTrackCache:Landroid/util/LruCache;

    invoke-virtual {v0}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_f

    .line 58
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "tag-n track cache match -> cue : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 60
    invoke-virtual {v4, v0}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 61
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v2, v5

    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    add-int/lit8 v4, v2, 0x1

    .line 62
    invoke-virtual {v14, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    move v2, v4

    goto :goto_5

    :cond_d
    add-int v0, v9, v15

    .line 63
    new-instance v3, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v3, v5, v1}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v0, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_3

    .line 64
    :cond_e
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 65
    invoke-virtual/range {p1 .. p1}, Lcom/auraudio/music/smartplayer/mediaprovider/query/Query;->belongto()Lcom/auraudio/music/smartplayer/mediaprovider/MediaProvider;

    move-result-object v2

    iget-object v4, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager$HttpData;->url:Ljava/lang/String;

    sget-object v11, Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;->AUDIO_FILE:Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;

    iget-object v1, v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager$HttpData;->extra:Ljava/lang/String;

    move-object/from16 v0, p0

    move-object/from16 v18, v1

    move-object v1, v2

    move-object v2, v4

    move-object v4, v11

    move v11, v5

    move-object/from16 v5, v18

    invoke-direct/range {v0 .. v5}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->generateAudio(Lcom/auraudio/music/smartplayer/mediaprovider/IMediaProvider;Ljava/lang/String;Ljava/lang/String;Lcom/auraudio/music/smartplayer/meta/playlist/IPlaylist$PlaylistItemInfo$FromWhere;Ljava/lang/String;)Lcom/auraudio/music/smartplayer/meta/playlist/v2/http/HttpAudioInfo;

    move-result-object v0

    .line 66
    invoke-interface {v10, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int v1, v9, v15

    .line 67
    new-instance v2, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;

    invoke-direct {v2, v11, v10}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo$FileToHttpAudioListInfo;-><init>(ILjava/util/List;)V

    invoke-virtual {v13, v1, v2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 68
    invoke-virtual {v14, v11, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v5, v11, 0x1

    :cond_f
    :goto_6
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v10, v16

    move-object/from16 v11, v17

    goto/16 :goto_1

    .line 69
    :cond_10
    new-instance v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;

    invoke-direct {v0, v13, v14}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFileHttpAudioInfo;-><init>(Landroid/util/SparseArray;Landroid/util/SparseArray;)V

    if-eqz v8, :cond_11

    .line 70
    iget-object v1, v6, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mAudioCache:Landroid/util/LruCache;

    invoke-virtual {v1, v7, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_11
    return-object v0
.end method

.method public loadFileList(Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQuery;)Ljava/util/Map;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQuery;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/dropbox/core/v2/files/Metadata;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQuery;->getPath()Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "meta_path"

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaPath;->meta(Ljava/lang/String;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ljava/lang/String;

    .line 17
    .line 18
    if-nez v1, :cond_0

    .line 19
    .line 20
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 21
    .line 22
    const-string v1, "tag-n loadFileList failed because path is null;"

    .line 23
    .line 24
    invoke-virtual {p1, v1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-object v0

    .line 28
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxQuery;->ignoreCache()Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 33
    .line 34
    monitor-enter v2

    .line 35
    if-nez p1, :cond_3

    .line 36
    .line 37
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mFileCache:Landroid/util/LruCache;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Ljava/util/Map;

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 48
    .line 49
    const-string v1, "tag-n cache hit before wait."

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    monitor-exit v2

    .line 55
    return-object v0

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto/16 :goto_a

    .line 58
    .line 59
    :cond_1
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 60
    .line 61
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    if-eqz v3, :cond_3

    .line 66
    .line 67
    :try_start_1
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 68
    .line 69
    const-string v3, "tag-n waiting for other loading task to complete..."

    .line 70
    .line 71
    invoke-virtual {v0, v3}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :catch_0
    move-exception v0

    .line 81
    :try_start_2
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    :goto_0
    sget-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 85
    .line 86
    const-string v3, "tag-n wake up..."

    .line 87
    .line 88
    invoke-virtual {v0, v3}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mFileCache:Landroid/util/LruCache;

    .line 92
    .line 93
    invoke-virtual {v3, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    check-cast v3, Ljava/util/Map;

    .line 98
    .line 99
    if-eqz v3, :cond_2

    .line 100
    .line 101
    const-string p1, "tag-n cache hit after wait."

    .line 102
    .line 103
    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->info(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    monitor-exit v2

    .line 107
    return-object v3

    .line 108
    :cond_2
    move-object v0, v3

    .line 109
    :cond_3
    sget-object v3, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 110
    .line 111
    new-instance v4, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v5, "tag-n cache miss or ignoreCache("

    .line 117
    .line 118
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    const-string p1, ")"

    .line 125
    .line 126
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    invoke-virtual {v3, p1}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 137
    .line 138
    invoke-interface {p1, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 142
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mDbxClient:Lcom/dropbox/core/v2/DbxClientV2;

    .line 143
    .line 144
    const/4 v2, 0x0

    .line 145
    if-eqz p1, :cond_7

    .line 146
    .line 147
    sget-object p1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mObject:Ljava/lang/Object;

    .line 148
    .line 149
    monitor-enter p1

    .line 150
    :try_start_3
    new-instance v3, Ljava/util/ArrayList;

    .line 151
    .line 152
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 153
    .line 154
    .line 155
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mDbxClient:Lcom/dropbox/core/v2/DbxClientV2;

    .line 156
    .line 157
    invoke-virtual {v4}, Lcom/dropbox/core/v2/DbxClientV2Base;->files()Lcom/dropbox/core/v2/files/DbxUserFilesRequests;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-virtual {v4, v1}, Lcom/dropbox/core/v2/files/DbxUserFilesRequests;->listFolder(Ljava/lang/String;)Lcom/dropbox/core/v2/files/ListFolderResult;

    .line 162
    .line 163
    .line 164
    move-result-object v4

    .line 165
    if-eqz v4, :cond_6

    .line 166
    .line 167
    :goto_1
    invoke-virtual {v4}, Lcom/dropbox/core/v2/files/ListFolderResult;->getEntries()Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object v5

    .line 175
    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v6

    .line 179
    if-eqz v6, :cond_4

    .line 180
    .line 181
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v6

    .line 185
    check-cast v6, Lcom/dropbox/core/v2/files/Metadata;

    .line 186
    .line 187
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 188
    .line 189
    invoke-virtual {v6}, Lcom/dropbox/core/v2/files/Metadata;->getPathLower()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v8

    .line 193
    invoke-virtual {v7, v8}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    goto :goto_2

    .line 200
    :catchall_1
    move-exception v0

    .line 201
    goto :goto_6

    .line 202
    :catch_1
    move-exception v3

    .line 203
    goto :goto_4

    .line 204
    :cond_4
    invoke-virtual {v4}, Lcom/dropbox/core/v2/files/ListFolderResult;->getHasMore()Z

    .line 205
    .line 206
    .line 207
    move-result v5

    .line 208
    if-nez v5, :cond_5

    .line 209
    .line 210
    goto :goto_3

    .line 211
    :cond_5
    iget-object v5, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mDbxClient:Lcom/dropbox/core/v2/DbxClientV2;

    .line 212
    .line 213
    invoke-virtual {v5}, Lcom/dropbox/core/v2/DbxClientV2Base;->files()Lcom/dropbox/core/v2/files/DbxUserFilesRequests;

    .line 214
    .line 215
    .line 216
    move-result-object v5

    .line 217
    invoke-virtual {v4}, Lcom/dropbox/core/v2/files/ListFolderResult;->getCursor()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v4

    .line 221
    invoke-virtual {v5, v4}, Lcom/dropbox/core/v2/files/DbxUserFilesRequests;->listFolderContinue(Ljava/lang/String;)Lcom/dropbox/core/v2/files/ListFolderResult;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    goto :goto_1

    .line 226
    :cond_6
    :goto_3
    invoke-direct {p0, v3, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->resolveFileList(Ljava/util/List;I)Ljava/util/Map;

    .line 227
    .line 228
    .line 229
    move-result-object v0
    :try_end_3
    .catch Lcom/dropbox/core/DbxException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 230
    const/4 v2, 0x1

    .line 231
    goto :goto_5

    .line 232
    :goto_4
    :try_start_4
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 233
    .line 234
    .line 235
    :goto_5
    monitor-exit p1

    .line 236
    goto :goto_7

    .line 237
    :goto_6
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 238
    throw v0

    .line 239
    :cond_7
    :goto_7
    if-eqz v2, :cond_8

    .line 240
    .line 241
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mFileCache:Landroid/util/LruCache;

    .line 242
    .line 243
    invoke-virtual {p1, v1, v0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 244
    .line 245
    .line 246
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 247
    .line 248
    monitor-enter p1

    .line 249
    :try_start_5
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 250
    .line 251
    invoke-interface {v2, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v2

    .line 255
    if-eqz v2, :cond_9

    .line 256
    .line 257
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 258
    .line 259
    invoke-interface {v2, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    sget-object v1, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->logger:Lorg/apache/log4j/Logger;

    .line 263
    .line 264
    const-string v2, "notify all waiter."

    .line 265
    .line 266
    invoke-virtual {v1, v2}, Lorg/apache/log4j/Category;->warn(Ljava/lang/Object;)V

    .line 267
    .line 268
    .line 269
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mLoadingPath:Ljava/util/List;

    .line 270
    .line 271
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 272
    .line 273
    .line 274
    goto :goto_8

    .line 275
    :catchall_2
    move-exception v0

    .line 276
    goto :goto_9

    .line 277
    :cond_9
    :goto_8
    monitor-exit p1

    .line 278
    return-object v0

    .line 279
    :goto_9
    monitor-exit p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 280
    throw v0

    .line 281
    :goto_a
    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 282
    throw p1
.end method

.method public logout()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 6
    .line 7
    const-string v2, "DROPBOX_OAUTH_TOKEN"

    .line 8
    .line 9
    const-string v3, ""

    .line 10
    .line 11
    invoke-virtual {v0, v2, v3, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "DROPBOX_OAUTH_SECRET"

    .line 15
    .line 16
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 17
    .line 18
    invoke-virtual {v0, v1, v3, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    const-string v1, "DROPBOX_UID"

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 24
    .line 25
    invoke-virtual {v0, v1, v3, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 26
    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    sput-object v0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->access_token:Ljava/lang/String;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mDbxClient:Lcom/dropbox/core/v2/DbxClientV2;

    .line 32
    .line 33
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->clearAllMemory()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public setLoginSuccess(Landroid/os/Bundle;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const-string v0, "oauth_token"

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    const-string v2, "oauth_token_secret"

    .line 11
    .line 12
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "uid"

    .line 17
    .line 18
    invoke-virtual {p1, v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const-string v1, ""

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-nez v3, :cond_0

    .line 31
    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    if-nez v3, :cond_0

    .line 39
    .line 40
    if-eqz p1, :cond_0

    .line 41
    .line 42
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_0

    .line 47
    .line 48
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const-string v3, "DROPBOX_OAUTH_TOKEN"

    .line 53
    .line 54
    iget-object v4, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 55
    .line 56
    invoke-virtual {v1, v3, v0, v4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 57
    .line 58
    .line 59
    const-string v0, "DROPBOX_OAUTH_SECRET"

    .line 60
    .line 61
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 62
    .line 63
    invoke-virtual {v1, v0, v2, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 64
    .line 65
    .line 66
    const-string v0, "DROPBOX_UID"

    .line 67
    .line 68
    iget-object v3, p0, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->mContext:Landroid/content/Context;

    .line 69
    .line 70
    invoke-virtual {v1, v0, p1, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setStringSharedPreference(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    .line 71
    .line 72
    .line 73
    sput-object v2, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->access_token:Ljava/lang/String;

    .line 74
    .line 75
    invoke-direct {p0, v2}, Lcom/auraudio/music/smartplayer/mediaprovider/dropbox/DropBoxManager;->initClient(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_0
    return-void
.end method
