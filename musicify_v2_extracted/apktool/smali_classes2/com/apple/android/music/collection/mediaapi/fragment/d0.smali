.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/io/Serializable;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d0;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d0;->c:Ljava/io/Serializable;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d0;->d:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d0;->c:Ljava/io/Serializable;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d0;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d0;->d:Ljava/lang/Object;

    .line 7
    .line 8
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/d0;->a:I

    .line 9
    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast p1, Ljava/io/Serializable;

    .line 14
    .line 15
    const-string p0, "it"

    .line 16
    .line 17
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    instance-of p0, p1, Ljava/lang/String;

    .line 21
    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    check-cast p1, Ljava/lang/String;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p1, 0x0

    .line 28
    :goto_0
    if-nez p1, :cond_1

    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    goto/16 :goto_2

    .line 33
    .line 34
    :cond_1
    check-cast v3, [Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v3, p1}, Lbi/n;->Y([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    sget v3, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 41
    .line 42
    check-cast v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    sget-object v3, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment$e;->b:[I

    .line 48
    .line 49
    check-cast v1, LSa/w;

    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    aget v1, v3, v1

    .line 56
    .line 57
    const/4 v3, 0x1

    .line 58
    if-eq v1, v3, :cond_6

    .line 59
    .line 60
    if-eq v1, v0, :cond_5

    .line 61
    .line 62
    const/4 p0, 0x3

    .line 63
    if-eq v1, p0, :cond_4

    .line 64
    .line 65
    const/4 p0, 0x4

    .line 66
    if-eq v1, p0, :cond_3

    .line 67
    .line 68
    const/4 p0, 0x5

    .line 69
    if-ne v1, p0, :cond_2

    .line 70
    .line 71
    sget-object p0, Lja/B;->a:Lja/B;

    .line 72
    .line 73
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    sget-object v0, Lja/B;->f:LO2/e$a;

    .line 78
    .line 79
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    new-instance p0, Lai/n;

    .line 84
    .line 85
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 86
    .line 87
    .line 88
    throw p0

    .line 89
    :cond_3
    sget-object p0, Lja/B;->a:Lja/B;

    .line 90
    .line 91
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    sget-object v0, Lja/B;->u:LO2/e$a;

    .line 96
    .line 97
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    sget-object p0, Lja/B;->a:Lja/B;

    .line 102
    .line 103
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    sget-object v0, Lja/B;->s:LO2/e$a;

    .line 108
    .line 109
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    goto :goto_1

    .line 113
    :cond_5
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;->values()[Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    if-ltz p0, :cond_7

    .line 118
    .line 119
    add-int/2addr p0, v3

    .line 120
    array-length v0, p1

    .line 121
    if-ge p0, v0, :cond_7

    .line 122
    .line 123
    aget-object p0, p1, p0

    .line 124
    .line 125
    invoke-static {}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->u1()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1, p0}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->settFlavorModeSelected(Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences$FlavorSelection;)V

    .line 130
    .line 131
    .line 132
    iget-object p1, v2, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->b:Lz0/C0;

    .line 133
    .line 134
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_6
    sget-object p0, Lja/B;->a:Lja/B;

    .line 139
    .line 140
    invoke-static {}, Lja/B;->b()Lja/E0;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    sget-object v0, Lja/B;->d:LO2/e$a;

    .line 145
    .line 146
    invoke-virtual {p0, v0, p1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    :cond_7
    :goto_1
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->v1()Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-virtual {p0}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->dismissSelectionDialog()V

    .line 154
    .line 155
    .line 156
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    .line 158
    :goto_2
    return-object p0

    .line 159
    :pswitch_0
    check-cast p1, Lm1/A;

    .line 160
    .line 161
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 162
    .line 163
    const-string p0, "coordinates"

    .line 164
    .line 165
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-interface {p1}, Lm1/A;->a()J

    .line 169
    .line 170
    .line 171
    move-result-wide p0

    .line 172
    const/16 v4, 0x20

    .line 173
    .line 174
    shr-long/2addr p0, v4

    .line 175
    long-to-int p0, p0

    .line 176
    check-cast v2, LO1/c;

    .line 177
    .line 178
    invoke-interface {v2, p0}, LO1/c;->q1(I)F

    .line 179
    .line 180
    .line 181
    move-result p0

    .line 182
    const/4 p1, 0x0

    .line 183
    int-to-float p1, p1

    .line 184
    invoke-static {p0, p1}, LO1/f;->a(FF)I

    .line 185
    .line 186
    .line 187
    move-result p1

    .line 188
    if-lez p1, :cond_8

    .line 189
    .line 190
    check-cast v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 191
    .line 192
    iget p1, v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->c:F

    .line 193
    .line 194
    sub-float/2addr p0, p1

    .line 195
    int-to-float p1, v0

    .line 196
    div-float/2addr p0, p1

    .line 197
    check-cast v1, Lkotlin/jvm/internal/C;

    .line 198
    .line 199
    iput p0, v1, Lkotlin/jvm/internal/C;->a:F

    .line 200
    .line 201
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 202
    .line 203
    return-object p0

    .line 204
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
