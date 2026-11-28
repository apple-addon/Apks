.class public final Lcom/apple/android/music/common/actionsheet/u;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/actionsheet/C;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/common/actionsheet/C;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:[Lcom/apple/android/music/common/actionsheet/A;

.field public static final d:Lk7/e;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v1, v0, [Lcom/apple/android/music/common/actionsheet/C;

    .line 3
    .line 4
    sget-object v2, Lcom/apple/android/music/common/actionsheet/A;->LOVE:Lcom/apple/android/music/common/actionsheet/A;

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    aput-object v2, v1, v3

    .line 8
    .line 9
    sget-object v2, Lcom/apple/android/music/common/actionsheet/A;->DISLIKE:Lcom/apple/android/music/common/actionsheet/A;

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    aput-object v2, v1, v4

    .line 13
    .line 14
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    sput-object v1, Lcom/apple/android/music/common/actionsheet/u;->a:Ljava/util/List;

    .line 19
    .line 20
    new-array v0, v0, [Lcom/apple/android/music/common/actionsheet/C;

    .line 21
    .line 22
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->PLAY_MORE_LIKE_THIS:Lcom/apple/android/music/common/actionsheet/A;

    .line 23
    .line 24
    aput-object v1, v0, v3

    .line 25
    .line 26
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->PLAY_LESS_LIKE_THIS:Lcom/apple/android/music/common/actionsheet/A;

    .line 27
    .line 28
    aput-object v1, v0, v4

    .line 29
    .line 30
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lcom/apple/android/music/common/actionsheet/u;->b:Ljava/util/List;

    .line 35
    .line 36
    sget-object v0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_SONG:Lcom/apple/android/music/common/actionsheet/A;

    .line 37
    .line 38
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->SHARE_ALBUM:Lcom/apple/android/music/common/actionsheet/A;

    .line 39
    .line 40
    filled-new-array {v0, v1}, [Lcom/apple/android/music/common/actionsheet/A;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, Lcom/apple/android/music/common/actionsheet/u;->c:[Lcom/apple/android/music/common/actionsheet/A;

    .line 45
    .line 46
    new-instance v0, Lk7/e;

    .line 47
    .line 48
    invoke-direct {v0}, Lk7/e;-><init>()V

    .line 49
    .line 50
    .line 51
    sput-object v0, Lcom/apple/android/music/common/actionsheet/u;->d:Lk7/e;

    .line 52
    .line 53
    return-void
.end method

.method public static a(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    sget-object v0, LQb/a;->a:LQb/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, LQb/a;->h()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    const/4 v1, 0x1

    .line 20
    if-eq v0, v1, :cond_3

    .line 21
    .line 22
    const/4 v1, 0x2

    .line 23
    if-eq v0, v1, :cond_2

    .line 24
    .line 25
    const/4 v1, 0x3

    .line 26
    if-eq v0, v1, :cond_1

    .line 27
    .line 28
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getLikeState()I

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->UNDO_SUGGEST_LESS:Lcom/apple/android/music/common/actionsheet/A;

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->UNDO_FAVORITE_ITEM:Lcom/apple/android/music/common/actionsheet/A;

    .line 39
    .line 40
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_3
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->FAVORITE_ITEM:Lcom/apple/android/music/common/actionsheet/A;

    .line 45
    .line 46
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SUGGEST_LESS:Lcom/apple/android/music/common/actionsheet/A;

    .line 50
    .line 51
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    return-void
.end method

.method public static b(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/common/actionsheet/J;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/u;->j(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_7

    .line 6
    .line 7
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/u;->j(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    if-eqz p3, :cond_1

    .line 15
    .line 16
    iget-boolean p0, p3, Lcom/apple/android/music/common/actionsheet/J;->d:Z

    .line 17
    .line 18
    if-eqz p0, :cond_1

    .line 19
    .line 20
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REMOVE_FROM_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 21
    .line 22
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_1
    :goto_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_5

    .line 30
    .line 31
    invoke-static {p1}, Lcom/apple/android/music/common/actionsheet/u;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_3

    .line 36
    .line 37
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-nez p0, :cond_2

    .line 42
    .line 43
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->DOWNLOAD:Lcom/apple/android/music/common/actionsheet/A;

    .line 44
    .line 45
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REMOVE_DOWNLOAD:Lcom/apple/android/music/common/actionsheet/A;

    .line 50
    .line 51
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-nez p0, :cond_4

    .line 60
    .line 61
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->DOWNLOAD:Lcom/apple/android/music/common/actionsheet/A;

    .line 62
    .line 63
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->DELETE_FROM_LIBRARY:Lcom/apple/android/music/common/actionsheet/A;

    .line 67
    .line 68
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REMOVE:Lcom/apple/android/music/common/actionsheet/A;

    .line 73
    .line 74
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_5
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    if-eqz p0, :cond_6

    .line 83
    .line 84
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REMOVE_DOWNLOAD:Lcom/apple/android/music/common/actionsheet/A;

    .line 85
    .line 86
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    :cond_6
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->ADD_TO_LIBRARY:Lcom/apple/android/music/common/actionsheet/A;

    .line 90
    .line 91
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    :goto_1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    const/16 p3, 0x1b

    .line 99
    .line 100
    if-eq p0, p3, :cond_7

    .line 101
    .line 102
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    const/16 p1, 0x1e

    .line 107
    .line 108
    if-eq p0, p1, :cond_7

    .line 109
    .line 110
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->ADD_TO_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 111
    .line 112
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    :cond_7
    return-void
.end method

.method public static c(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x24

    .line 6
    .line 7
    if-eq v0, v1, :cond_4

    .line 8
    .line 9
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPinned()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-eqz p0, :cond_0

    .line 21
    .line 22
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_ARTIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 23
    .line 24
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->PIN_ARTIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 29
    .line 30
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :pswitch_1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPinned()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 41
    .line 42
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->PIN_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 47
    .line 48
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :pswitch_2
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPinned()Z

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_2

    .line 57
    .line 58
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_ALBUM:Lcom/apple/android/music/common/actionsheet/A;

    .line 59
    .line 60
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->PIN_ALBUM:Lcom/apple/android/music/common/actionsheet/A;

    .line 65
    .line 66
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :pswitch_3
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPinned()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_3

    .line 75
    .line 76
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_VIDEO:Lcom/apple/android/music/common/actionsheet/A;

    .line 77
    .line 78
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_3
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->PIN_VIDEO:Lcom/apple/android/music/common/actionsheet/A;

    .line 83
    .line 84
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    return-void

    .line 88
    :cond_4
    :pswitch_4
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->isPinned()Z

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_5

    .line 93
    .line 94
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->UNPIN_SONG:Lcom/apple/android/music/common/actionsheet/A;

    .line 95
    .line 96
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_5
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->PIN_SONG:Lcom/apple/android/music/common/actionsheet/A;

    .line 101
    .line 102
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    nop

    .line 107
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public static d(Ljava/util/ArrayList;)V
    .locals 2

    .line 1
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, LJ4/B;->g()Landroid/os/Bundle;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_PREPEND_TO_QUEUE"

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->PLAY_NEXT:Lcom/apple/android/music/common/actionsheet/A;

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    const-string v1, "com.apple.android.music.playback.playbackstate.EXTRA_CAN_ADD_TO_QUEUE_SECTION"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    sget-object v0, Lcom/apple/android/music/common/actionsheet/A;->ADD_TO_QUEUE:Lcom/apple/android/music/common/actionsheet/A;

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method

.method public static e(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_4

    .line 7
    .line 8
    const/4 v1, 0x4

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 p0, 0x6

    .line 12
    if-eq v0, p0, :cond_1

    .line 13
    .line 14
    const/16 p0, 0x25

    .line 15
    .line 16
    if-eq v0, p0, :cond_0

    .line 17
    .line 18
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REPORT_A_CONCERN:Lcom/apple/android/music/common/actionsheet/A;

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REPORT_CONCERN_PROFILE:Lcom/apple/android/music/common/actionsheet/A;

    .line 25
    .line 26
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_6

    .line 35
    .line 36
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REPORT_CONCERN_CREDIT_ARTISTS:Lcom/apple/android/music/common/actionsheet/A;

    .line 37
    .line 38
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_2
    instance-of p2, p0, Lcom/apple/android/music/model/PageModule;

    .line 43
    .line 44
    if-eqz p2, :cond_3

    .line 45
    .line 46
    move-object p2, p0

    .line 47
    check-cast p2, Lcom/apple/android/music/model/PageModule;

    .line 48
    .line 49
    invoke-virtual {p2}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    if-eqz p2, :cond_3

    .line 54
    .line 55
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-lez v0, :cond_3

    .line 60
    .line 61
    const/4 v0, 0x0

    .line 62
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    check-cast p2, Lcom/apple/android/music/model/CollectionItemView;

    .line 67
    .line 68
    instance-of v0, p2, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 69
    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    move-object p0, p2

    .line 73
    :cond_3
    instance-of p2, p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 74
    .line 75
    if-eqz p2, :cond_6

    .line 76
    .line 77
    check-cast p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 78
    .line 79
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getPlaylistCuratorType()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    if-eqz p2, :cond_6

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getPlaylistCuratorType()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    const-string p2, "user-shared"

    .line 90
    .line 91
    invoke-virtual {p0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    if-eqz p0, :cond_6

    .line 96
    .line 97
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REPORT_CONCERN_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 98
    .line 99
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_4
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    if-eqz p2, :cond_5

    .line 108
    .line 109
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REPORT_CONCERN_CREDITS:Lcom/apple/android/music/common/actionsheet/A;

    .line 110
    .line 111
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_5
    instance-of p2, p0, Lcom/apple/android/music/model/PlaybackItem;

    .line 116
    .line 117
    if-eqz p2, :cond_6

    .line 118
    .line 119
    check-cast p0, Lcom/apple/android/music/model/PlaybackItem;

    .line 120
    .line 121
    invoke-interface {p0}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    if-eqz p0, :cond_6

    .line 126
    .line 127
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->REPORT_CONCERN_LYRICS:Lcom/apple/android/music/common/actionsheet/A;

    .line 128
    .line 129
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    :cond_6
    return-void
.end method

.method public static f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xe

    .line 6
    .line 7
    if-eq v0, v1, :cond_e

    .line 8
    .line 9
    const/16 v1, 0x1e

    .line 10
    .line 11
    if-eq v0, v1, :cond_d

    .line 12
    .line 13
    const/16 v1, 0x21

    .line 14
    .line 15
    if-eq v0, v1, :cond_c

    .line 16
    .line 17
    const/16 v1, 0x25

    .line 18
    .line 19
    if-eq v0, v1, :cond_b

    .line 20
    .line 21
    const/16 v1, 0x2a

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    if-eq v0, v1, :cond_7

    .line 25
    .line 26
    const/16 p0, 0x2d

    .line 27
    .line 28
    if-eq v0, p0, :cond_6

    .line 29
    .line 30
    const/16 p0, 0x1a

    .line 31
    .line 32
    if-eq v0, p0, :cond_5

    .line 33
    .line 34
    const/16 p0, 0x1b

    .line 35
    .line 36
    if-eq v0, p0, :cond_4

    .line 37
    .line 38
    sget-object p0, Lcom/apple/android/music/common/actionsheet/u;->d:Lk7/e;

    .line 39
    .line 40
    packed-switch v0, :pswitch_data_0

    .line 41
    .line 42
    .line 43
    packed-switch v0, :pswitch_data_1

    .line 44
    .line 45
    .line 46
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_EDITOR:Lcom/apple/android/music/common/actionsheet/A;

    .line 51
    .line 52
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_CURATOR:Lcom/apple/android/music/common/actionsheet/A;

    .line 57
    .line 58
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_ACTIVITY:Lcom/apple/android/music/common/actionsheet/A;

    .line 63
    .line 64
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :pswitch_3
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_STATION:Lcom/apple/android/music/common/actionsheet/A;

    .line 69
    .line 70
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :pswitch_4
    sget-object p3, Lcom/apple/android/music/common/actionsheet/A;->SHARE_ARTIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 75
    .line 76
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lk7/e;->a()Z

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    if-eqz p0, :cond_a

    .line 84
    .line 85
    instance-of p0, p1, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 86
    .line 87
    if-eqz p0, :cond_a

    .line 88
    .line 89
    check-cast p1, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 90
    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getClassicalUrl()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    if-eqz p0, :cond_a

    .line 96
    .line 97
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->OPEN_IN_CLASSICAL_ROOM:Lcom/apple/android/music/common/actionsheet/A;

    .line 98
    .line 99
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :pswitch_5
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_ALBUM:Lcom/apple/android/music/common/actionsheet/A;

    .line 104
    .line 105
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :pswitch_6
    instance-of p0, p1, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 110
    .line 111
    if-eqz p0, :cond_1

    .line 112
    .line 113
    move-object p0, p1

    .line 114
    check-cast p0, Lcom/apple/android/music/model/PlaylistCollectionItem;

    .line 115
    .line 116
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isShareable()Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    if-nez p0, :cond_0

    .line 121
    .line 122
    invoke-static {p1}, Lcom/apple/android/music/common/actionsheet/u;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    if-eqz p0, :cond_a

    .line 127
    .line 128
    :cond_0
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 129
    .line 130
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :cond_1
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    .line 135
    .line 136
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    :pswitch_7
    sget-object p3, Lcom/apple/android/music/common/actionsheet/A;->SHARE_ALBUM:Lcom/apple/android/music/common/actionsheet/A;

    .line 141
    .line 142
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0}, Lk7/e;->a()Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-eqz p0, :cond_a

    .line 150
    .line 151
    instance-of p0, p1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 152
    .line 153
    if-eqz p0, :cond_a

    .line 154
    .line 155
    check-cast p1, Lcom/apple/android/music/model/AlbumCollectionItem;

    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/apple/android/music/model/AlbumCollectionItem;->getClassicalUrl()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    if-eqz p0, :cond_a

    .line 162
    .line 163
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->OPEN_IN_CLASSICAL_ROOM:Lcom/apple/android/music/common/actionsheet/A;

    .line 164
    .line 165
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :pswitch_8
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_SONG:Lcom/apple/android/music/common/actionsheet/A;

    .line 170
    .line 171
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    sget-object p0, LQb/a;->a:LQb/a;

    .line 175
    .line 176
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-static {}, LQb/a;->h()Z

    .line 180
    .line 181
    .line 182
    move-result p0

    .line 183
    if-eqz p0, :cond_a

    .line 184
    .line 185
    instance-of p0, p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 186
    .line 187
    if-eqz p0, :cond_a

    .line 188
    .line 189
    check-cast p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 190
    .line 191
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 192
    .line 193
    .line 194
    move-result p0

    .line 195
    if-eqz p0, :cond_a

    .line 196
    .line 197
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    if-eqz p0, :cond_2

    .line 202
    .line 203
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsShareSignaturePrefix()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    :cond_2
    if-eqz v2, :cond_a

    .line 208
    .line 209
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 210
    .line 211
    if-eq p3, p0, :cond_3

    .line 212
    .line 213
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->LOAD_AND_SHARE_LYRICS:Lcom/apple/android/music/common/actionsheet/A;

    .line 214
    .line 215
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    return-void

    .line 219
    :cond_3
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_LYRICS:Lcom/apple/android/music/common/actionsheet/A;

    .line 220
    .line 221
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    return-void

    .line 225
    :cond_4
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_EPISODE:Lcom/apple/android/music/common/actionsheet/A;

    .line 226
    .line 227
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :cond_5
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_SEASON:Lcom/apple/android/music/common/actionsheet/A;

    .line 232
    .line 233
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    return-void

    .line 237
    :cond_6
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_RECORDL_LABEL:Lcom/apple/android/music/common/actionsheet/A;

    .line 238
    .line 239
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 240
    .line 241
    .line 242
    return-void

    .line 243
    :cond_7
    sget-object v0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_SONG:Lcom/apple/android/music/common/actionsheet/A;

    .line 244
    .line 245
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    sget-object v0, LQb/a;->a:LQb/a;

    .line 249
    .line 250
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 251
    .line 252
    .line 253
    invoke-static {}, LQb/a;->h()Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_a

    .line 258
    .line 259
    instance-of v0, p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 260
    .line 261
    if-eqz v0, :cond_a

    .line 262
    .line 263
    check-cast p1, Lcom/apple/android/music/model/PlaybackItem;

    .line 264
    .line 265
    invoke-interface {p1}, Lcom/apple/android/music/model/PlaybackItem;->hasLyrics()Z

    .line 266
    .line 267
    .line 268
    move-result p1

    .line 269
    if-eqz p1, :cond_a

    .line 270
    .line 271
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    invoke-static {p0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 279
    .line 280
    .line 281
    move-result p0

    .line 282
    if-eqz p0, :cond_a

    .line 283
    .line 284
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    if-eqz p0, :cond_8

    .line 289
    .line 290
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/BagConfig;->getLyricsShareSignaturePrefix()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object v2

    .line 294
    :cond_8
    if-eqz v2, :cond_a

    .line 295
    .line 296
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    .line 297
    .line 298
    if-eq p3, p0, :cond_9

    .line 299
    .line 300
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->LOAD_AND_SHARE_LYRICS:Lcom/apple/android/music/common/actionsheet/A;

    .line 301
    .line 302
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    return-void

    .line 306
    :cond_9
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_LYRICS:Lcom/apple/android/music/common/actionsheet/A;

    .line 307
    .line 308
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    :cond_a
    return-void

    .line 312
    :cond_b
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_PROFILE:Lcom/apple/android/music/common/actionsheet/A;

    .line 313
    .line 314
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    return-void

    .line 318
    :cond_c
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_SHOW:Lcom/apple/android/music/common/actionsheet/A;

    .line 319
    .line 320
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    return-void

    .line 324
    :cond_d
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_MOVIE:Lcom/apple/android/music/common/actionsheet/A;

    .line 325
    .line 326
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    return-void

    .line 330
    :cond_e
    :pswitch_9
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->SHARE_VIDEO:Lcom/apple/android/music/common/actionsheet/A;

    .line 331
    .line 332
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    return-void

    .line 336
    nop

    .line 337
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_9
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    :pswitch_data_1
    .packed-switch 0x9
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static g(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    instance-of p0, p0, Lcom/apple/android/music/common/MainActivity;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LA/b;->g()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    sget-object p0, Lcom/apple/android/music/common/actionsheet/A;->CREATE_STATION:Lcom/apple/android/music/common/actionsheet/A;

    .line 18
    .line 19
    invoke-virtual {p2, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public static h(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;ZZLcom/apple/android/music/common/R0$a;Lcom/apple/android/music/common/actionsheet/J;Z)Lcom/apple/android/music/common/actionsheet/t;
    .locals 12

    move-object/from16 v1, p6

    const/4 v2, 0x0

    if-nez p1, :cond_0

    return-object v2

    .line 1
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v3

    const/16 v4, 0xe

    const/4 v5, 0x0

    const/4 v6, 0x3

    if-eq v3, v4, :cond_47

    const/16 v4, 0x1e

    const/4 v7, 0x2

    if-eq v3, v4, :cond_46

    const/16 v4, 0x21

    const/4 v8, 0x1

    if-eq v3, v4, :cond_45

    const/16 v4, 0x2a

    if-eq v3, v4, :cond_47

    const/16 v4, 0x2d

    if-eq v3, v4, :cond_44

    const/16 v4, 0x1a

    if-eq v3, v4, :cond_43

    const/16 v4, 0x1b

    const/4 v9, 0x5

    const/4 v10, 0x4

    if-eq v3, v4, :cond_40

    const/16 v4, 0x24

    if-eq v3, v4, :cond_26

    const/16 v4, 0x25

    if-eq v3, v4, :cond_1b

    const/4 v4, 0x6

    packed-switch v3, :pswitch_data_0

    packed-switch v3, :pswitch_data_1

    packed-switch v3, :pswitch_data_2

    .line 3
    new-instance v0, Lcom/apple/android/music/common/actionsheet/t;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(I)V

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v0, p0, p1, v1, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_17

    .line 4
    :pswitch_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    sget-object v3, Lcom/apple/android/music/common/actionsheet/A;->GET_TICKETS_CONCERT_TITLE:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    const-string v3, "parentItem"

    invoke-static {p2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    instance-of v3, p2, Lcom/apple/android/music/model/Concert;

    sget-object v4, Lbi/x;->a:Lbi/x;

    if-eqz v3, :cond_6

    .line 8
    move-object v3, p2

    check-cast v3, Lcom/apple/android/music/model/Concert;

    invoke-virtual {v3}, Lcom/apple/android/music/model/Concert;->getTickets()[Lcom/apple/android/music/model/Ticket;

    move-result-object v3

    if-eqz v3, :cond_6

    .line 9
    new-instance v4, Lui/f;

    .line 10
    array-length v3, v3

    sub-int/2addr v3, v8

    .line 11
    invoke-direct {v4, v5, v3, v8}, Lui/d;-><init>(III)V

    .line 12
    new-instance v3, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v4, v6}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v3, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 13
    invoke-virtual {v4}, Lui/d;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    move-object v6, v4

    check-cast v6, Lui/e;

    .line 14
    iget-boolean v6, v6, Lui/e;->c:Z

    if-eqz v6, :cond_1

    .line 15
    move-object v6, v4

    check-cast v6, Lbi/D;

    invoke-virtual {v6}, Lbi/D;->a()I

    move-result v6

    .line 16
    new-instance v7, Lcom/apple/android/music/common/actionsheet/D;

    invoke-direct {v7, v6, p2}, Lcom/apple/android/music/common/actionsheet/D;-><init>(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 17
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 18
    :cond_1
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 19
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Lcom/apple/android/music/common/actionsheet/D;

    .line 20
    iget-object v7, v6, Lcom/apple/android/music/common/actionsheet/D;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 21
    instance-of v8, v7, Lcom/apple/android/music/model/Concert;

    if-eqz v8, :cond_3

    check-cast v7, Lcom/apple/android/music/model/Concert;

    invoke-virtual {v7}, Lcom/apple/android/music/model/Concert;->getTickets()[Lcom/apple/android/music/model/Ticket;

    move-result-object v7

    if-eqz v7, :cond_3

    iget v6, v6, Lcom/apple/android/music/common/actionsheet/D;->b:I

    invoke-static {v6, v7}, Lbi/n;->W(I[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/apple/android/music/model/Ticket;

    goto :goto_2

    :cond_3
    move-object v6, v2

    :goto_2
    if-eqz v6, :cond_4

    .line 22
    invoke-virtual {v6}, Lcom/apple/android/music/model/Ticket;->getVendor()Ljava/lang/String;

    move-result-object v6

    goto :goto_3

    :cond_4
    move-object v6, v2

    :goto_3
    if-eqz v6, :cond_2

    .line 23
    invoke-static {v6}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_5

    goto :goto_1

    .line 24
    :cond_5
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 25
    :cond_6
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 26
    new-instance v0, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v0, p0, p1, v1, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_17

    .line 27
    :pswitch_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 28
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->SHARE_CONCERT:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    instance-of v1, p1, Lcom/apple/android/music/model/Concert;

    if-eqz v1, :cond_7

    move-object v2, p1

    check-cast v2, Lcom/apple/android/music/model/Concert;

    invoke-virtual {v2}, Lcom/apple/android/music/model/Concert;->getTickets()[Lcom/apple/android/music/model/Ticket;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-virtual {v2}, Lcom/apple/android/music/model/Concert;->getTickets()[Lcom/apple/android/music/model/Ticket;

    move-result-object v2

    array-length v2, v2

    if-lez v2, :cond_7

    .line 30
    sget-object v2, Lcom/apple/android/music/common/actionsheet/A;->GET_TICKETS_CONCERT:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 31
    :cond_7
    sget-object v2, Lcom/apple/android/music/common/actionsheet/A;->ADD_TO_CALENDAR_CONCERT:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v1, :cond_9

    .line 32
    move-object v1, p1

    check-cast v1, Lcom/apple/android/music/model/Concert;

    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/model/Concert;->getArtist()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object v2

    .line 34
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->getArtistId()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_8

    .line 35
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->PLAY_ARTIST_STATION_CONCERT:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_8
    if-eqz v2, :cond_9

    .line 36
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getUrl()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_9

    .line 37
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->GO_TO_ARTIST_CONCERT:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    :cond_9
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    :goto_4
    move-object v0, v1

    goto/16 :goto_17

    .line 39
    :pswitch_2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 40
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->EDIT_PINS:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 41
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->EDIT_CATEGORIES:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto :goto_4

    .line 43
    :pswitch_3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->QUERY_CONTEXT_REPORT_A_CONCERN:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 45
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto :goto_4

    .line 46
    :pswitch_4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 47
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 48
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto :goto_4

    .line 49
    :pswitch_5
    invoke-interface/range {p5 .. p5}, Lcom/apple/android/music/common/R0$a;->c()Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    move-result-object v0

    .line 50
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 51
    sget-object v3, Lcom/apple/android/music/common/actionsheet/A;->SHARE_STATION:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 52
    instance-of v3, p1, Lcom/apple/android/music/model/RadioStation;

    if-eqz v3, :cond_a

    move-object v3, p1

    check-cast v3, Lcom/apple/android/music/model/RadioStation;

    .line 53
    invoke-virtual {v3}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    move-result v3

    if-eqz v3, :cond_a

    if-eqz v1, :cond_a

    .line 54
    iget-object v1, v1, Lcom/apple/android/music/common/actionsheet/J;->h:Ljava/io/Serializable;

    if-eqz v1, :cond_a

    .line 55
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->LIVE_STATION_VIEW_SCHEDULE:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_a
    if-eqz v0, :cond_b

    .line 56
    invoke-static {}, LA/b;->g()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 57
    sget-object v0, Lcom/apple/android/music/common/actionsheet/A;->SLEEP_TIMER:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    :cond_b
    new-instance v0, Lcom/apple/android/music/common/actionsheet/t;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-direct {v0, p0, p1, v2, v1}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_17

    .line 59
    :pswitch_6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 60
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v1

    if-eqz v1, :cond_c

    instance-of v1, p1, Lcom/apple/android/music/model/ArtistCollectionItem;

    if-eqz v1, :cond_c

    .line 61
    move-object v1, p1

    check-cast v1, Lcom/apple/android/music/model/ArtistCollectionItem;

    invoke-virtual {v1}, Lcom/apple/android/music/model/ArtistCollectionItem;->getCloudId()Ljava/lang/String;

    move-result-object v1

    .line 62
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_c

    .line 63
    invoke-static {p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->c(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    :cond_c
    if-eqz p7, :cond_e

    .line 64
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    move-result-object v1

    .line 65
    invoke-static {v1}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_d

    .line 66
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->SHOW_ARTIST:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 67
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->g(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 68
    :cond_d
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v0, v1}, Lcom/apple/android/music/common/actionsheet/u;->e(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Ljava/lang/Boolean;)V

    goto :goto_5

    .line 69
    :cond_e
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->g(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 70
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 71
    :goto_5
    invoke-static {p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->a(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 72
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 73
    :pswitch_7
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    if-eqz p4, :cond_16

    .line 74
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/u;->j(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_16

    .line 75
    move-object v1, p1

    check-cast v1, Lcom/apple/android/music/model/Playlist;

    .line 76
    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmart()Z

    move-result v3

    if-nez v3, :cond_10

    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isSmartGenius()Z

    move-result v3

    if-eqz v3, :cond_f

    goto :goto_6

    :cond_f
    move v8, v5

    .line 77
    :cond_10
    :goto_6
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    move-result v3

    if-nez v3, :cond_11

    invoke-static {v1}, Lcom/apple/android/music/common/actionsheet/u;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    move-result v3

    if-eqz v3, :cond_12

    .line 78
    :cond_11
    sget-object v3, Lcom/apple/android/music/common/actionsheet/A;->SORT_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 79
    :cond_12
    invoke-static {}, Lcom/apple/android/music/utils/i;->t()Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-static {}, Lja/a1;->f()Z

    move-result v3

    if-nez v3, :cond_14

    .line 80
    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    move-result v3

    if-eqz v3, :cond_13

    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    move-result v3

    if-nez v3, :cond_13

    if-nez v8, :cond_13

    invoke-static {v1}, Lcom/apple/android/music/common/actionsheet/u;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    move-result v3

    if-nez v3, :cond_13

    .line 81
    sget-object v3, Lcom/apple/android/music/common/actionsheet/A;->START_COLLABORATION:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    .line 82
    :cond_13
    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isCollaborative()Z

    move-result v3

    if-eqz v3, :cond_14

    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->containerCollaboratorStatus()I

    move-result v3

    sget-object v4, LB6/a;->NotACollaborator:LB6/a;

    invoke-virtual {v4}, LB6/a;->a()I

    move-result v4

    if-le v3, v4, :cond_14

    .line 83
    sget-object v3, Lcom/apple/android/music/common/actionsheet/A;->MANAGE_COLLABORATION:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 84
    :cond_14
    :goto_7
    invoke-virtual {v1}, Lcom/apple/android/music/model/BaseContentItem;->isEditable()Z

    move-result v3

    if-nez v3, :cond_15

    invoke-virtual {v1}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    move-result v3

    if-eqz v3, :cond_16

    :cond_15
    invoke-static {v1}, Lcom/apple/android/music/common/actionsheet/u;->i(Lcom/apple/android/music/model/CollectionItemView;)Z

    move-result v1

    if-nez v1, :cond_16

    .line 85
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->EDIT_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 86
    :cond_16
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v1

    if-eqz v1, :cond_17

    .line 87
    invoke-static {p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->c(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 88
    :cond_17
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->b(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/common/actionsheet/J;)V

    .line 89
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/u;->d(Ljava/util/ArrayList;)V

    .line 90
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 91
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, v0, v1}, Lcom/apple/android/music/common/actionsheet/u;->e(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Ljava/lang/Boolean;)V

    .line 92
    invoke-static {p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->a(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 93
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 94
    :pswitch_8
    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 95
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v1

    if-eqz v1, :cond_18

    .line 96
    invoke-static {p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->c(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 97
    :cond_18
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->b(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/common/actionsheet/J;)V

    .line 98
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/u;->d(Ljava/util/ArrayList;)V

    .line 99
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->g(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 100
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 101
    invoke-static {p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->a(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 102
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 103
    :pswitch_9
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isArtistUploadedContent()Z

    move-result v0

    if-eqz v0, :cond_19

    .line 104
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 105
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/u;->d(Ljava/util/ArrayList;)V

    .line 106
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 107
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 108
    :cond_19
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 109
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v3

    if-eqz v3, :cond_1a

    .line 110
    invoke-static {p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->c(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 111
    :cond_1a
    invoke-static {p0, p1, v0, v1}, Lcom/apple/android/music/common/actionsheet/u;->b(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/common/actionsheet/J;)V

    .line 112
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/u;->d(Ljava/util/ArrayList;)V

    .line 113
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 114
    invoke-static {p1, v0}, Lcom/apple/android/music/common/actionsheet/u;->a(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 115
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 116
    :cond_1b
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    move-result-object v0

    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_SELF:Lcom/apple/android/music/model/SocialProfileStatus;

    if-ne v0, v1, :cond_1c

    .line 117
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 118
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->EDIT_PROFILE:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 119
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    goto/16 :goto_b

    .line 120
    :cond_1c
    instance-of v0, p1, Lcom/apple/android/music/model/SocialProfile;

    if-eqz v0, :cond_1d

    move-object v1, p1

    check-cast v1, Lcom/apple/android/music/model/SocialProfile;

    iget-boolean v1, v1, Lcom/apple/android/music/model/SocialProfile;->isLightProfile:Z

    if-nez v1, :cond_1d

    move v1, v8

    goto :goto_8

    :cond_1d
    move v1, v5

    .line 121
    :goto_8
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 122
    sget-object v4, Lcom/apple/android/music/common/actionsheet/u$a;->a:[I

    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    aget v4, v4, v9

    if-eq v4, v8, :cond_21

    if-eq v4, v7, :cond_20

    if-eq v4, v6, :cond_1f

    if-eq v4, v10, :cond_1e

    if-eqz v1, :cond_22

    .line 123
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->FOLLOW_PROFILE:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    .line 124
    :cond_1e
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->UNBLOCK:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_1f
    if-eqz v1, :cond_22

    .line 125
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->FOLLOW_PROFILE:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_20
    if-eqz v1, :cond_22

    .line 126
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->CANCEL_FOLLOW_REQUEST:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_21
    if-eqz v1, :cond_22

    .line 127
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->UNFOLLOW_PROFILE:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 128
    :cond_22
    :goto_9
    invoke-static {p0, p1, v3, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 129
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getSocialProfileFollowStatus()Lcom/apple/android/music/model/SocialProfileStatus;

    move-result-object v1

    sget-object v4, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_BLOCKED:Lcom/apple/android/music/model/SocialProfileStatus;

    if-eq v1, v4, :cond_25

    if-eqz v0, :cond_23

    .line 130
    move-object v0, p1

    check-cast v0, Lcom/apple/android/music/model/SocialProfile;

    invoke-virtual {v0}, Lcom/apple/android/music/model/SocialProfile;->getReverseFollowState()Lcom/apple/android/music/model/SocialProfileStatus;

    move-result-object v0

    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    if-ne v0, v1, :cond_23

    .line 131
    sget-object v0, Lcom/apple/android/music/common/actionsheet/A;->REMOVE_USER:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    .line 132
    :cond_23
    invoke-static {}, LXa/c;->c()Lcom/apple/android/music/storeapi/model/UserProfile;

    move-result-object v0

    if-eqz v0, :cond_24

    .line 133
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;->getSocialProfileId()Ljava/lang/String;

    move-result-object v2

    .line 134
    :cond_24
    move-object v0, p1

    check-cast v0, Lcom/apple/android/music/model/SocialProfile;

    iget-object v0, v0, Lcom/apple/android/music/model/SocialProfile;->socialProfileId:Ljava/lang/String;

    if-eqz v0, :cond_25

    .line 135
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_25

    .line 136
    sget-object v0, Lcom/apple/android/music/common/actionsheet/A;->BLOCK:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 137
    :cond_25
    :goto_a
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1, v3, v0}, Lcom/apple/android/music/common/actionsheet/u;->e(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Ljava/lang/Boolean;)V

    move-object v0, v3

    .line 138
    :goto_b
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 139
    :cond_26
    :pswitch_a
    invoke-interface/range {p5 .. p5}, Lcom/apple/android/music/common/R0$a;->c()Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    move-result-object v3

    .line 140
    new-instance v4, Ljava/util/ArrayList;

    const/16 v9, 0x8

    invoke-direct {v4, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 141
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v9

    if-eqz v9, :cond_27

    .line 142
    invoke-static {p1, v4}, Lcom/apple/android/music/common/actionsheet/u;->c(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 143
    :cond_27
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isPlayableContent()Z

    move-result v9

    if-eqz v9, :cond_28

    .line 144
    invoke-static {p0, p1, v4, v1}, Lcom/apple/android/music/common/actionsheet/u;->b(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/common/actionsheet/J;)V

    if-nez v3, :cond_2b

    .line 145
    invoke-static {v4}, Lcom/apple/android/music/common/actionsheet/u;->d(Ljava/util/ArrayList;)V

    goto :goto_d

    .line 146
    :cond_28
    invoke-static {p0}, Lcom/apple/android/music/common/actionsheet/u;->j(Landroid/content/Context;)Z

    move-result v9

    if-nez v9, :cond_29

    goto :goto_c

    :cond_29
    if-eqz v1, :cond_2a

    .line 147
    iget-boolean v1, v1, Lcom/apple/android/music/common/actionsheet/J;->d:Z

    if-eqz v1, :cond_2a

    .line 148
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->REMOVE_FROM_PLAYLIST:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    :cond_2a
    :goto_c
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    move-result v1

    if-eqz v1, :cond_2b

    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    move-result v1

    if-nez v1, :cond_2b

    .line 150
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->DELETE_FROM_LIBRARY:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 151
    :cond_2b
    :goto_d
    invoke-static {p0, p1, v4, v3}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    if-eqz p2, :cond_2c

    .line 152
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v1

    const/16 v9, 0x9

    if-ne v1, v9, :cond_2c

    .line 153
    invoke-static {p0, p2, v4, v3}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    :cond_2c
    if-nez p7, :cond_31

    .line 154
    instance-of v1, p1, Lcom/apple/android/music/model/PlaybackItem;

    if-eqz v1, :cond_30

    .line 155
    move-object v1, p1

    check-cast v1, Lcom/apple/android/music/model/PlaybackItem;

    .line 156
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->getPlaybackEndpointType()I

    move-result v9

    if-eq v9, v6, :cond_2f

    if-ne v9, v8, :cond_2d

    .line 157
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_2f

    :cond_2d
    if-ne v9, v7, :cond_2e

    .line 158
    invoke-interface {v1}, Lcom/apple/android/music/model/PlaybackItem;->getSubscriptionStoreId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2e

    goto :goto_e

    :cond_2e
    move v1, v5

    goto :goto_f

    :cond_2f
    :goto_e
    move v1, v8

    .line 159
    :goto_f
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    goto :goto_10

    .line 160
    :cond_30
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 161
    :goto_10
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_31

    .line 162
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->VIEW_SONG_CREDITS:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    :cond_31
    sget-object v1, Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;->LYRICS:Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;

    if-eq v3, v1, :cond_32

    if-eqz p7, :cond_33

    .line 164
    :cond_32
    invoke-static/range {p7 .. p7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    invoke-static {p1, v4, v9}, Lcom/apple/android/music/common/actionsheet/u;->e(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Ljava/lang/Boolean;)V

    .line 165
    :cond_33
    instance-of v9, p2, Lcom/apple/android/music/model/RadioStation;

    if-eqz v9, :cond_34

    move-object v9, p2

    check-cast v9, Lcom/apple/android/music/model/RadioStation;

    .line 166
    invoke-virtual {v9}, Lcom/apple/android/music/model/RadioStation;->isLiveRadio()Z

    move-result v9

    if-eqz v9, :cond_34

    goto :goto_11

    .line 167
    :cond_34
    instance-of v9, p1, Lcom/apple/android/music/model/Song;

    if-eqz v9, :cond_35

    move-object v9, p1

    check-cast v9, Lcom/apple/android/music/model/Song;

    invoke-virtual {v9}, Lcom/apple/android/music/model/BasePlaybackItem;->getPlaybackEndpointType()I

    move-result v9

    if-eq v9, v7, :cond_35

    .line 168
    invoke-static {p0, p1, v4}, Lcom/apple/android/music/common/actionsheet/u;->g(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    :cond_35
    :goto_11
    if-ne v3, v1, :cond_3c

    .line 169
    invoke-interface/range {p5 .. p5}, Lcom/apple/android/music/common/R0$a;->r()Z

    move-result v1

    if-eqz v1, :cond_3a

    .line 170
    sget-object v1, Lja/i0;->s:Ljava/lang/Boolean;

    if-eqz v1, :cond_36

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    goto :goto_12

    .line 171
    :cond_36
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 172
    sget-object v1, LXj/b;->b:LXj/b;

    .line 173
    new-instance v9, Lja/j0;

    .line 174
    invoke-direct {v9, v7, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 175
    invoke-static {v1, v9}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    .line 176
    sput-object v1, Lja/i0;->s:Ljava/lang/Boolean;

    move v1, v2

    :goto_12
    if-eqz v1, :cond_38

    .line 177
    invoke-static {}, Lja/i0;->c()Lcom/apple/android/music/player/O;

    move-result-object v1

    sget-object v2, Lcom/apple/android/music/player/O;->LYRICS:Lcom/apple/android/music/player/O;

    if-ne v1, v2, :cond_37

    .line 178
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->HIDE_PRONUNCIATION:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    .line 179
    :cond_37
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->HIDE_ORIGINAL:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    .line 180
    :cond_38
    invoke-static {}, Lja/i0;->c()Lcom/apple/android/music/player/O;

    move-result-object v1

    sget-object v2, Lcom/apple/android/music/player/O;->LYRICS:Lcom/apple/android/music/player/O;

    if-ne v1, v2, :cond_39

    .line 181
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->SHOW_PRONUNCIATION:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    .line 182
    :cond_39
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->SHOW_ORIGINAL:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 183
    :cond_3a
    :goto_13
    invoke-interface/range {p5 .. p5}, Lcom/apple/android/music/common/R0$a;->v()Z

    move-result v1

    if-eqz v1, :cond_3c

    .line 184
    invoke-static {}, Lja/i0;->g()Z

    move-result v1

    if-eqz v1, :cond_3b

    .line 185
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->HIDE_TRANSLATION:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_14

    .line 186
    :cond_3b
    sget-object v1, Lcom/apple/android/music/common/actionsheet/A;->SHOW_TRANSLATION:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 187
    :cond_3c
    :goto_14
    instance-of v1, p1, Lcom/apple/android/music/model/PlaybackItem;

    if-eqz v1, :cond_3f

    .line 188
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v1

    if-eq v1, v8, :cond_3e

    if-eqz p2, :cond_3d

    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v1

    if-eq v1, v6, :cond_3e

    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    move-result v0

    if-ne v0, v10, :cond_3d

    goto :goto_15

    :cond_3d
    move v8, v5

    :cond_3e
    :goto_15
    if-eqz v8, :cond_3f

    if-eqz v3, :cond_3f

    .line 189
    sget-object v0, LQb/a;->a:LQb/a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LQb/a;->h()Z

    move-result v0

    if-eqz v0, :cond_3f

    .line 190
    sget-object v0, Lcom/apple/android/music/common/actionsheet/A;->SLEEP_TIMER:Lcom/apple/android/music/common/actionsheet/A;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 191
    :cond_3f
    invoke-static {p1, v4}, Lcom/apple/android/music/common/actionsheet/u;->a(Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;)V

    .line 192
    new-instance v0, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v0, p0, p1, v4, v1}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_17

    .line 193
    :cond_40
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 194
    instance-of v1, p1, Lcom/apple/android/music/model/TvEpisode;

    if-eqz v1, :cond_42

    .line 195
    sget-object v1, Lcom/apple/android/music/common/actionsheet/u$a;->b:[I

    move-object v3, p1

    check-cast v3, Lcom/apple/android/music/model/TvEpisode;

    invoke-virtual {v3}, Lcom/apple/android/music/model/TvEpisode;->getVideoSubType()Lcom/apple/android/music/model/TvEpisode$VideoSubType;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v1, v1, v3

    if-eq v1, v7, :cond_41

    if-eq v1, v6, :cond_41

    if-eq v1, v10, :cond_41

    if-eq v1, v9, :cond_41

    goto :goto_16

    .line 196
    :cond_41
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->b(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/common/actionsheet/J;)V

    .line 197
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/u;->d(Ljava/util/ArrayList;)V

    .line 198
    :cond_42
    :goto_16
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 199
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 200
    :cond_43
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 201
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 202
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 203
    :cond_44
    :pswitch_b
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 204
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 205
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 206
    :cond_45
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 207
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 208
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 209
    :cond_46
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 210
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->b(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/common/actionsheet/J;)V

    .line 211
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/u;->d(Ljava/util/ArrayList;)V

    .line 212
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 213
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    .line 214
    :cond_47
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 215
    invoke-static {v0}, Lcom/apple/android/music/common/actionsheet/u;->d(Ljava/util/ArrayList;)V

    .line 216
    invoke-static {p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/u;->f(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/ArrayList;Lcom/apple/android/music/player/fragment/PlayerMainFragment$l;)V

    .line 217
    new-instance v1, Lcom/apple/android/music/common/actionsheet/t;

    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-direct {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/actionsheet/t;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/util/List;Ljava/util/List;)V

    goto/16 :goto_4

    :goto_17
    if-eqz p3, :cond_49

    .line 218
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isHiddenOnSocialProfile()Z

    move-result p0

    if-eqz p0, :cond_48

    .line 219
    iget-object p0, v0, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 220
    sget-object p1, Lcom/apple/android/music/common/actionsheet/A;->SHOW_CONTENT:Lcom/apple/android/music/common/actionsheet/A;

    invoke-interface {p0, v5, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    goto :goto_18

    .line 221
    :cond_48
    iget-object p0, v0, Lcom/apple/android/music/common/actionsheet/t;->c:Ljava/util/List;

    .line 222
    sget-object p1, Lcom/apple/android/music/common/actionsheet/A;->HIDE_CONTENT:Lcom/apple/android/music/common/actionsheet/A;

    invoke-interface {p0, v5, p1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 223
    :cond_49
    :goto_18
    sget-object p0, Lcom/apple/android/music/common/actionsheet/u;->c:[Lcom/apple/android/music/common/actionsheet/A;

    .line 224
    iput-object p0, v0, Lcom/apple/android/music/common/actionsheet/t;->e:[Lcom/apple/android/music/common/actionsheet/A;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_8
        :pswitch_6
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x9
        :pswitch_5
        :pswitch_4
        :pswitch_b
        :pswitch_b
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x37
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static i(Lcom/apple/android/music/model/CollectionItemView;)Z
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/Playlist;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/model/Playlist;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isFavoritesPlaylist()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public static j(Landroid/content/Context;)Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/medialibrary/library/a;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    move v0, v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    move v0, v1

    .line 24
    :goto_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v3}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-interface {v3}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->isLoggedIn()Z

    .line 36
    .line 37
    .line 38
    sget-object v3, LQb/a;->a:LQb/a;

    .line 39
    .line 40
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {}, LQb/a;->h()Z

    .line 44
    .line 45
    .line 46
    instance-of p0, p0, Lcom/apple/android/music/common/MainActivity;

    .line 47
    .line 48
    if-eqz p0, :cond_1

    .line 49
    .line 50
    invoke-static {}, LA/b;->g()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    invoke-static {}, LQb/a;->h()Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_1

    .line 61
    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    return v2

    .line 65
    :cond_1
    return v1
.end method
