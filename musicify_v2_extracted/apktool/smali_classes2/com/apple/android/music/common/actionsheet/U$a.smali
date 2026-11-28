.class public final Lcom/apple/android/music/common/actionsheet/U$a;
.super Landroid/support/v4/media/session/MediaControllerCompat$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/actionsheet/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final d:Lcom/apple/android/music/common/actionsheet/U;

.field public final e:Lcom/apple/android/music/model/CollectionItemView;

.field public f:J


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/common/actionsheet/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/support/v4/media/session/MediaControllerCompat$a;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/U$a;->d:Lcom/apple/android/music/common/actionsheet/U;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/U$a;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    const-wide/16 p1, -0x1

    .line 9
    .line 10
    iput-wide p1, p0, Lcom/apple/android/music/common/actionsheet/U$a;->f:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroid/support/v4/media/MediaMetadataCompat;)V
    .locals 9

    .line 1
    const-string v0, "metadata"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, Landroid/support/v4/media/MediaMetadataCompat;->a:Landroid/os/Bundle;

    .line 7
    .line 8
    const-string v0, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 9
    .line 10
    const-wide/16 v1, 0x0

    .line 11
    .line 12
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 13
    .line 14
    .line 15
    move-result-wide v3

    .line 16
    iget-wide v5, p0, Lcom/apple/android/music/common/actionsheet/U$a;->f:J

    .line 17
    .line 18
    const/4 p1, -0x1

    .line 19
    int-to-long v7, p1

    .line 20
    invoke-static {v5, v6, v7, v8}, Lkotlin/jvm/internal/l;->i(JJ)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-nez p1, :cond_0

    .line 25
    .line 26
    iput-wide v3, p0, Lcom/apple/android/music/common/actionsheet/U$a;->f:J

    .line 27
    .line 28
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/U$a;->e:Lcom/apple/android/music/model/CollectionItemView;

    .line 29
    .line 30
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 31
    .line 32
    .line 33
    cmp-long v0, v3, v1

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 38
    .line 39
    .line 40
    move-result-wide v5

    .line 41
    cmp-long v0, v5, v1

    .line 42
    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    iget-wide v0, p0, Lcom/apple/android/music/common/actionsheet/U$a;->f:J

    .line 46
    .line 47
    cmp-long v0, v0, v3

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    cmp-long p1, v3, v0

    .line 56
    .line 57
    if-nez p1, :cond_1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/U$a;->d:Lcom/apple/android/music/common/actionsheet/U;

    .line 61
    .line 62
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    :goto_0
    return-void
.end method

.method public final b(Landroid/support/v4/media/session/PlaybackStateCompat;)V
    .locals 0

    .line 1
    return-void
.end method
