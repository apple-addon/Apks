.class public final Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "m"
.end annotation


# instance fields
.field public a:J

.field public b:Ljava/lang/String;

.field public c:I

.field public final synthetic d:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->d:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->a:J

    .line 9
    .line 10
    const-string p1, ""

    .line 11
    .line 12
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->b:Ljava/lang/String;

    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    iput p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->c:I

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final onEvents(Lz3/F;Lz3/F$b;)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x5

    .line 3
    filled-new-array {v0, v1}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p2, p2, Lz3/F$b;->a:Lz3/q;

    .line 8
    .line 9
    invoke-virtual {p2, v0}, Lz3/q;->a([I)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_2

    .line 14
    .line 15
    invoke-interface {p1}, Lz3/F;->getPlaybackState()I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    invoke-interface {p1}, Lz3/F;->getPlayWhenReady()Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-static {p2, p1}, Lcom/apple/android/music/player/f1;->b(IZ)I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iget p2, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->c:I

    .line 28
    .line 29
    if-eq p2, p1, :cond_2

    .line 30
    .line 31
    iput p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->c:I

    .line 32
    .line 33
    sget p2, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 34
    .line 35
    const/4 p2, 0x1

    .line 36
    if-eq p1, p2, :cond_1

    .line 37
    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p2, 0x0

    .line 42
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->d:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 43
    .line 44
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 45
    .line 46
    if-eqz p0, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0, p2}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItemState(Z)V

    .line 49
    .line 50
    .line 51
    :cond_2
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 5

    .line 1
    iget-object p1, p1, Lz3/y;->J:Landroid/os/Bundle;

    .line 2
    .line 3
    if-eqz p1, :cond_2

    .line 4
    .line 5
    const-string v0, "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "com.apple.android.music.playback.metadata.PERSISTENT_ID"

    .line 12
    .line 13
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v1

    .line 17
    sget p1, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->w0:I

    .line 18
    .line 19
    const-wide/16 v3, 0x0

    .line 20
    .line 21
    cmp-long p1, v1, v3

    .line 22
    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-wide v3, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->a:J

    .line 26
    .line 27
    cmp-long p1, v1, v3

    .line 28
    .line 29
    if-nez p1, :cond_1

    .line 30
    .line 31
    :cond_0
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->b:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_2

    .line 40
    .line 41
    :cond_1
    iput-wide v1, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->a:J

    .line 42
    .line 43
    iput-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->b:Ljava/lang/String;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$m;->d:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->e0:Lcom/apple/android/music/library/LibraryDetailsViewModel;

    .line 48
    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0, v1, v2, v0}, Lcom/apple/android/music/library/LibraryDetailsViewModel;->updateCurrentPlayingItem(JLjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :cond_2
    return-void
.end method
