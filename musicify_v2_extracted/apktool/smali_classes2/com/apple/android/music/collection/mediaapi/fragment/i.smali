.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/i;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 9
    .line 10
    check-cast p1, Landroidx/paging/T;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->d(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Landroidx/paging/T;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;

    .line 17
    .line 18
    sget p0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->a0:I

    .line 19
    .line 20
    const-string p0, "it"

    .line 21
    .line 22
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;

    .line 26
    .line 27
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->l:Lcom/apple/android/music/common/views/Loader;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    const-string v2, "loaderView"

    .line 31
    .line 32
    if-eqz p0, :cond_8

    .line 33
    .line 34
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->isShown()Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->l:Lcom/apple/android/music/common/views/Loader;

    .line 41
    .line 42
    if-eqz p0, :cond_0

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw v1

    .line 52
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a()Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    if-nez p0, :cond_2

    .line 57
    .line 58
    const/4 p0, -0x1

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment$a;->a:[I

    .line 61
    .line 62
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    aget p0, v1, p0

    .line 67
    .line 68
    :goto_1
    const/4 v1, 0x1

    .line 69
    if-eq p0, v1, :cond_6

    .line 70
    .line 71
    const/4 v2, 0x2

    .line 72
    if-eq p0, v2, :cond_5

    .line 73
    .line 74
    const/4 v2, 0x3

    .line 75
    if-eq p0, v2, :cond_4

    .line 76
    .line 77
    const/4 v1, 0x4

    .line 78
    if-eq p0, v1, :cond_3

    .line 79
    .line 80
    iget-object p0, p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/i;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 81
    .line 82
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_3
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/AlbumFragment;->w1()Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AlbumViewModel;->getData()Lcom/apple/android/music/mediaapi/models/Album;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->showContextualUpsell(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 95
    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_4
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 99
    .line 100
    .line 101
    goto :goto_2

    .line 102
    :cond_5
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 107
    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_6
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    if-eqz p0, :cond_7

    .line 115
    .line 116
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    invoke-static {p0}, Lcom/apple/android/music/common/r;->u0(Landroid/app/Activity;)V

    .line 121
    .line 122
    .line 123
    :cond_7
    :goto_2
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_8
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    throw v1

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
