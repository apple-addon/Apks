.class public final synthetic LQ9/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LQ9/f;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LQ9/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, LQ9/f;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LQ9/f;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Ll0/b1;

    .line 9
    .line 10
    invoke-static {v0}, LM/c;->a(Ln1/f;)LM/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;

    .line 16
    .line 17
    iget-object p0, v0, Lcom/apple/android/music/social/fragments/SocialEditProfileOptionsFragment;->f:LSb/s1;

    .line 18
    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, LSb/s1;->a:Landroidx/fragment/app/o;

    .line 22
    .line 23
    iget-object p0, p0, LSb/s1;->e:Lkotlin/jvm/internal/F;

    .line 24
    .line 25
    invoke-static {v0, p0}, LSb/q1;->b(Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_1
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 32
    .line 33
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 34
    .line 35
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    iget-object v4, v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->b:LO4/L;

    .line 40
    .line 41
    const/4 v5, 0x0

    .line 42
    const v2, 0x7f0a09c0

    .line 43
    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    const/16 v6, 0xa

    .line 47
    .line 48
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 55
    .line 56
    const/4 p0, 0x1

    .line 57
    const/high16 v1, 0x3f800000    # 1.0f

    .line 58
    .line 59
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 60
    .line 61
    invoke-virtual {v0, v1, p0, p0}, Lcom/apple/android/music/player/fragment/m;->M1(FII)V

    .line 62
    .line 63
    .line 64
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0

    .line 67
    :pswitch_3
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowFragment;

    .line 68
    .line 69
    invoke-static {v0}, Lcom/apple/android/music/listennow/ListenNowFragment;->v1(Lcom/apple/android/music/listennow/ListenNowFragment;)Lkotlin/Unit;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    return-object p0

    .line 74
    :pswitch_4
    check-cast v0, Lcom/apple/android/music/foothill/impl/a;

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    const-string v0, "-StoreApi"

    .line 85
    .line 86
    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    return-object p0

    .line 91
    :pswitch_5
    sget p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 92
    .line 93
    check-cast v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {p0}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->peekAutoPlay()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    check-cast p0, Lcom/apple/android/music/mediaapi/models/Album;

    .line 104
    .line 105
    return-object p0

    .line 106
    :pswitch_6
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 107
    .line 108
    const/4 p0, 0x0

    .line 109
    check-cast v0, Landroid/view/View;

    .line 110
    .line 111
    invoke-virtual {v0, p0}, Landroid/view/View;->setBackgroundColor(I)V

    .line 112
    .line 113
    .line 114
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object p0

    .line 117
    :pswitch_7
    move-object p0, v0

    .line 118
    new-instance v0, Lb7/i;

    .line 119
    .line 120
    check-cast p0, Lb7/b;

    .line 121
    .line 122
    iget-object v1, p0, Lb7/b;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 123
    .line 124
    iget-object v2, p0, Lb7/b;->e:Lai/t;

    .line 125
    .line 126
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    move-object v3, v2

    .line 131
    check-cast v3, Lw9/a;

    .line 132
    .line 133
    sget-object v4, Lb7/b;->g:Ljava/util/LinkedHashMap;

    .line 134
    .line 135
    sget-object v5, Lb7/b;->h:Ljava/util/LinkedHashMap;

    .line 136
    .line 137
    iget-object v2, p0, Lb7/b;->f:Lb7/H;

    .line 138
    .line 139
    invoke-direct/range {v0 .. v5}, Lb7/i;-><init>(Lcom/apple/android/music/player/MediaPlaybackService;Lb7/H;Lw9/a;Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)V

    .line 140
    .line 141
    .line 142
    return-object v0

    .line 143
    :pswitch_8
    move-object p0, v0

    .line 144
    move-object v0, p0

    .line 145
    check-cast v0, Loi/a;

    .line 146
    .line 147
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 151
    .line 152
    return-object p0

    .line 153
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
