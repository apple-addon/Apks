.class public final synthetic LSb/h5;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LSb/h5;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSb/h5;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LSb/h5;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LSb/h5;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/google/android/exoplayer2/source/ads/AdsLoader;

    .line 9
    .line 10
    invoke-interface {v0}, Lcom/google/android/exoplayer2/source/ads/AdsLoader;->stop()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/utils/y;

    .line 15
    .line 16
    iget-object p0, v0, Lcom/apple/android/music/utils/y;->q:Ljava/lang/String;

    .line 17
    .line 18
    :try_start_0
    new-instance p0, Lorg/json/JSONObject;

    .line 19
    .line 20
    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v1, "responseCode"

    .line 24
    .line 25
    iget v2, v0, Lcom/apple/android/music/utils/y;->p:I

    .line 26
    .line 27
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 32
    .line 33
    .line 34
    const-string v1, "responseMessage"

    .line 35
    .line 36
    iget-object v2, v0, Lcom/apple/android/music/utils/y;->q:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 39
    .line 40
    .line 41
    const-string v1, "sessionId"

    .line 42
    .line 43
    iget-object v2, v0, Lcom/apple/android/music/utils/y;->h:Ljava/lang/String;

    .line 44
    .line 45
    invoke-virtual {p0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 46
    .line 47
    .line 48
    const-string v1, "guid"

    .line 49
    .line 50
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 51
    .line 52
    .line 53
    move-result-object v2

    .line 54
    invoke-virtual {v2}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {p0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 63
    .line 64
    .line 65
    iget-boolean v1, v0, Lcom/apple/android/music/utils/y;->g:Z

    .line 66
    .line 67
    if-eqz v1, :cond_0

    .line 68
    .line 69
    const-string v1, "deepLink"

    .line 70
    .line 71
    const-string v2, "true"

    .line 72
    .line 73
    invoke-virtual {p0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 74
    .line 75
    .line 76
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    const-string v1, "toString(...)"

    .line 84
    .line 85
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    new-instance v1, LH7/c;

    .line 89
    .line 90
    invoke-direct {v1, p0}, LH7/c;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance p0, LMh/a;

    .line 94
    .line 95
    invoke-direct {p0, v1}, LMh/a;-><init>(Lzh/p;)V

    .line 96
    .line 97
    .line 98
    new-instance v1, Lcom/apple/android/music/utils/y$h;

    .line 99
    .line 100
    invoke-direct {v1, v0}, Lcom/apple/android/music/utils/y$h;-><init>(Lcom/apple/android/music/utils/y;)V

    .line 101
    .line 102
    .line 103
    new-instance v2, Lcom/apple/android/music/common/D0;

    .line 104
    .line 105
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 106
    .line 107
    .line 108
    new-instance v3, LI6/t;

    .line 109
    .line 110
    const/4 v4, 0x5

    .line 111
    invoke-direct {v3, v0, v4}, LI6/t;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    iput-object v3, v2, Lcom/apple/android/music/common/D0;->a:LDh/e;

    .line 115
    .line 116
    invoke-virtual {v2}, Lcom/apple/android/music/common/D0;->a()Lcom/apple/android/music/common/D0$a;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {p0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 121
    .line 122
    .line 123
    goto :goto_0

    .line 124
    :catch_0
    sget-object p0, Lcom/apple/android/music/utils/y$c;->STATUS_UNKNOWN:Lcom/apple/android/music/utils/y$c;

    .line 125
    .line 126
    invoke-virtual {v0, p0}, Lcom/apple/android/music/utils/y;->d(Lcom/apple/android/music/utils/y$c;)V

    .line 127
    .line 128
    .line 129
    :goto_0
    return-void

    .line 130
    :pswitch_1
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 131
    .line 132
    check-cast v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 133
    .line 134
    invoke-virtual {v0}, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->O1()V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;->g0:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment$a;

    .line 139
    .line 140
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistFragment;

    .line 141
    .line 142
    invoke-virtual {v0}, Landroidx/fragment/app/o;->isVisible()Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    if-eqz p0, :cond_1

    .line 147
    .line 148
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-eqz p0, :cond_1

    .line 153
    .line 154
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 155
    .line 156
    .line 157
    move-result p0

    .line 158
    const/4 v1, 0x1

    .line 159
    if-ne p0, v1, :cond_1

    .line 160
    .line 161
    invoke-virtual {v0}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 162
    .line 163
    .line 164
    :cond_1
    return-void

    .line 165
    :pswitch_3
    check-cast v0, Loi/a;

    .line 166
    .line 167
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    return-void

    .line 171
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
