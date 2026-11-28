.class public final Lcom/apple/android/music/player/fragment/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/views/VocalAttenuationControl$b;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/V;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->DRAGGING:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 2
    .line 3
    if-eq p1, v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/V;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->a2()V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final b(Lcom/apple/android/music/common/views/VocalAttenuationControl$d;Lcom/apple/android/music/common/views/VocalAttenuationControl$d;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/V;->a:Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/e;->O1()V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->ON:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 7
    .line 8
    if-ne p1, p0, :cond_4

    .line 9
    .line 10
    sget-object p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->OFF:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 11
    .line 12
    if-ne p2, p0, :cond_4

    .line 13
    .line 14
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 15
    .line 16
    sput-object p0, Lja/u0;->B:Ljava/lang/Boolean;

    .line 17
    .line 18
    sget-object p1, Lja/u0;->a:Lja/u0;

    .line 19
    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    sget-object v0, Lja/u0;->r:LO2/e$a;

    .line 28
    .line 29
    invoke-virtual {p2, v0, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 33
    .line 34
    const-string p0, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE"

    .line 35
    .line 36
    const/4 p2, 0x1

    .line 37
    invoke-static {p2, p0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance p2, LJ4/r4;

    .line 42
    .line 43
    const-string v0, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION"

    .line 44
    .line 45
    invoke-direct {p2, v0, p0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 49
    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {v0, p2, p0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :cond_0
    sget-object p0, Lja/u0;->C:Ljava/lang/Float;

    .line 60
    .line 61
    if-eqz p0, :cond_1

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    monitor-enter p1

    .line 69
    :try_start_0
    sget-object p0, Lja/u0;->C:Ljava/lang/Float;

    .line 70
    .line 71
    if-eqz p0, :cond_2

    .line 72
    .line 73
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 74
    .line 75
    .line 76
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    monitor-exit p1

    .line 78
    goto :goto_0

    .line 79
    :catchall_0
    move-exception p0

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    :try_start_1
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    sget-object p2, Lja/u0;->s:LO2/e$a;

    .line 86
    .line 87
    const v0, 0x3dcccccd    # 0.1f

    .line 88
    .line 89
    .line 90
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {p0, p2, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Ljava/lang/Number;

    .line 99
    .line 100
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 101
    .line 102
    .line 103
    move-result p0

    .line 104
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 105
    .line 106
    .line 107
    move-result-object p2

    .line 108
    sput-object p2, Lja/u0;->C:Ljava/lang/Float;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 109
    .line 110
    monitor-exit p1

    .line 111
    :goto_0
    const/high16 p1, 0x3f800000    # 1.0f

    .line 112
    .line 113
    invoke-static {p1, p0}, Ljava/lang/Math;->min(FF)F

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    const/4 p1, 0x0

    .line 118
    invoke-static {p1, p0}, Ljava/lang/Math;->max(FF)F

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    new-instance p1, Landroid/os/Bundle;

    .line 123
    .line 124
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 125
    .line 126
    .line 127
    const-string p2, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_LEVEL"

    .line 128
    .line 129
    invoke-virtual {p1, p2, p0}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 130
    .line 131
    .line 132
    new-instance p0, LJ4/r4;

    .line 133
    .line 134
    const-string p2, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_LEVEL"

    .line 135
    .line 136
    invoke-direct {p0, p2, p1}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 137
    .line 138
    .line 139
    sget-object p2, Lia/a;->f:LJ4/x;

    .line 140
    .line 141
    if-eqz p2, :cond_3

    .line 142
    .line 143
    invoke-virtual {p2, p0, p1}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    :cond_3
    sget-object p0, Lcom/apple/android/music/player/fragment/PlayerLyricsViewFragment;->o1:Ljava/lang/String;

    .line 151
    .line 152
    return-void

    .line 153
    :goto_1
    monitor-exit p1

    .line 154
    throw p0

    .line 155
    :cond_4
    sget-object p0, Lcom/apple/android/music/common/views/VocalAttenuationControl$d;->OFF:Lcom/apple/android/music/common/views/VocalAttenuationControl$d;

    .line 156
    .line 157
    if-ne p1, p0, :cond_5

    .line 158
    .line 159
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 160
    .line 161
    sput-object p0, Lja/u0;->B:Ljava/lang/Boolean;

    .line 162
    .line 163
    sget-object p1, Lja/u0;->a:Lja/u0;

    .line 164
    .line 165
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 166
    .line 167
    .line 168
    invoke-static {}, Lja/u0;->j()Lja/E0;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    sget-object p2, Lja/u0;->r:LO2/e$a;

    .line 173
    .line 174
    invoke-virtual {p1, p2, p0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    sget-object p0, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 178
    .line 179
    const-string p0, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION_ARG_MODE"

    .line 180
    .line 181
    const/4 p1, 0x0

    .line 182
    invoke-static {p1, p0}, LF9/f;->b(ILjava/lang/String;)Landroid/os/Bundle;

    .line 183
    .line 184
    .line 185
    move-result-object p0

    .line 186
    new-instance p1, LJ4/r4;

    .line 187
    .line 188
    const-string p2, "com.apple.android.music.playback.action.ACTION_ENABLE_VOCAL_ATTENUATION"

    .line 189
    .line 190
    invoke-direct {p1, p2, p0}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 191
    .line 192
    .line 193
    sget-object p2, Lia/a;->f:LJ4/x;

    .line 194
    .line 195
    if-eqz p2, :cond_5

    .line 196
    .line 197
    invoke-virtual {p2, p1, p0}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    :cond_5
    return-void
.end method
