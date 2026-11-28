.class public final synthetic LA6/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;
.implements LC3/w$a;
.implements LTf/e;
.implements Lcom/google/android/material/tabs/c$b;
.implements Lcom/google/android/exoplayer2/drm/DefaultDrmSession$ReleaseCallback;
.implements Lcom/airbnb/epoxy/e0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LJ3/b$a;Ljava/lang/Object;J)V
    .locals 0

    .line 1
    const/4 p1, 0x2

    iput p1, p0, LA6/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LA6/g;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, LA6/g;->a:I

    iput-object p1, p0, LA6/g;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, LA6/g;->a:I

    .line 2
    .line 3
    sparse-switch v0, :sswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LA6/g;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 9
    .line 10
    check-cast p1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->a(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;Ljava/lang/Boolean;)Lzh/j;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :sswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 18
    .line 19
    const-string v0, "Failed fetching recent media item at boot time."

    .line 20
    .line 21
    invoke-static {v0, p1}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 22
    .line 23
    .line 24
    new-instance v1, LJ4/u;

    .line 25
    .line 26
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 27
    .line 28
    .line 29
    move-result-wide v3

    .line 30
    new-instance v6, LJ4/t4;

    .line 31
    .line 32
    const-string p1, "no error message provided"

    .line 33
    .line 34
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 35
    .line 36
    const/4 v2, -0x1

    .line 37
    invoke-direct {v6, p1, v2, v0}, LJ4/t4;-><init>(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 38
    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v8, 0x4

    .line 42
    iget-object p0, p0, LA6/g;->b:Ljava/lang/Object;

    .line 43
    .line 44
    move-object v5, p0

    .line 45
    check-cast v5, LJ4/A1$a;

    .line 46
    .line 47
    invoke-direct/range {v1 .. v8}, LJ4/u;-><init>(IJLJ4/A1$a;LJ4/t4;Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    return-object v1

    .line 51
    :sswitch_1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 52
    .line 53
    iget-object p0, p0, LA6/g;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 65
    .line 66
    if-ne v0, v1, :cond_0

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->k0()Lzh/m;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    new-instance v1, LA6/c;

    .line 77
    .line 78
    invoke-direct {v1, p0}, LA6/c;-><init>(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    invoke-static {v0, p1, v1}, Lzh/m;->m(Lzh/m;Lzh/m;LDh/c;)Lzh/m;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    goto :goto_0

    .line 86
    :cond_0
    invoke-static {p1}, Lzh/m;->g(Ljava/lang/Object;)LMh/k;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    :goto_0
    return-object p0

    .line 91
    :sswitch_data_0
    .sparse-switch
        0x0 -> :sswitch_1
        0x4 -> :sswitch_0
    .end sparse-switch
.end method

.method public b(Lcom/google/android/material/tabs/TabLayout$g;I)V
    .locals 2

    .line 1
    iget-object p0, p0, LA6/g;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const p2, 0x7f080508

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-virtual {p1, p0}, Lcom/google/android/material/tabs/TabLayout$g;->a(Landroid/graphics/drawable/Drawable;)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/EmojiKeyboard;->d1()Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojiGroups()Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    add-int/lit8 p2, p2, -0x1

    .line 37
    .line 38
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    move-object p2, v1

    .line 46
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    if-eqz p2, :cond_2

    .line 54
    .line 55
    invoke-virtual {p2}, Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;->getIconDrawableID()I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    :cond_2
    invoke-static {v1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    invoke-virtual {p0, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-virtual {p1, p0}, Lcom/google/android/material/tabs/TabLayout$g;->a(Landroid/graphics/drawable/Drawable;)V

    .line 75
    .line 76
    .line 77
    return-void
.end method

.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/D0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LA6/g;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->S(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/D0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LA6/g;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz3/F$c;

    .line 7
    .line 8
    iget-object p0, p0, LA6/g;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/o1$c;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 13
    .line 14
    iget p0, p0, LJ4/m4;->p:I

    .line 15
    .line 16
    invoke-interface {p1, p0}, Lz3/F$c;->onAudioSessionIdChanged(I)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    check-cast p1, LJ3/b;

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_1
    check-cast p1, Lz3/F$c;

    .line 27
    .line 28
    iget-object p0, p0, LA6/g;->b:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p0, LI3/s0;

    .line 31
    .line 32
    iget p0, p0, LI3/s0;->n:I

    .line 33
    .line 34
    invoke-interface {p1, p0}, Lz3/F$c;->onPlaybackSuppressionReasonChanged(I)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onSessionReleased(Lcom/google/android/exoplayer2/drm/DefaultDrmSession;)V
    .locals 0

    .line 1
    iget-object p0, p0, LA6/g;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/google/android/exoplayer2/drm/DefaultDrmSessionManager;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/google/android/exoplayer2/drm/DefaultDrmSessionManager;->a(Lcom/google/android/exoplayer2/drm/DefaultDrmSessionManager;Lcom/google/android/exoplayer2/drm/DefaultDrmSession;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
