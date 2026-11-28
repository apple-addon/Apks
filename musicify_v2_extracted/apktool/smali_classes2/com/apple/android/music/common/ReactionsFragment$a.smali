.class public final Lcom/apple/android/music/common/ReactionsFragment$a;
.super Landroid/support/v4/media/session/MediaControllerCompat$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/common/ReactionsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic d:Lcom/apple/android/music/common/ReactionsFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/ReactionsFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/ReactionsFragment$a;->d:Lcom/apple/android/music/common/ReactionsFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/support/v4/media/session/MediaControllerCompat$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/support/v4/media/MediaMetadataCompat;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p1, Landroid/support/v4/media/MediaMetadataCompat;->a:Landroid/os/Bundle;

    .line 4
    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    const-string v2, "com.apple.android.music.playback.metadata.PLAYLIST_ITEM_PERSISTENT_ID"

    .line 8
    .line 9
    invoke-virtual {p1, v2, v0, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/common/ReactionsFragment$a;->d:Lcom/apple/android/music/common/ReactionsFragment;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getTrackPlaylistItemPid()J

    .line 28
    .line 29
    .line 30
    move-result-wide v0

    .line 31
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 32
    .line 33
    .line 34
    move-result-wide v2

    .line 35
    cmp-long p1, v2, v0

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getTrackPlaylistItemPid()J

    .line 44
    .line 45
    .line 46
    const/4 p1, 0x0

    .line 47
    iput-boolean p1, p0, Lcom/apple/android/music/common/ReactionsFragment;->f:Z

    .line 48
    .line 49
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method
