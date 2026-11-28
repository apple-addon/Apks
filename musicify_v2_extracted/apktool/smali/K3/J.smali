.class public final LK3/J;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_0

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    :goto_0
    iput-object p1, p0, LK3/J;->a:Landroid/content/Context;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a(Lz3/r;Lz3/f;)LK3/g;
    .locals 6

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    iget v2, p1, Lz3/r;->H:I

    .line 11
    .line 12
    if-ne v2, v1, :cond_0

    .line 13
    .line 14
    sget-object p0, LK3/g;->d:LK3/g;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    iget-object v1, p0, LK3/J;->b:Ljava/lang/Boolean;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    goto :goto_2

    .line 28
    :cond_1
    iget-object v1, p0, LK3/J;->a:Landroid/content/Context;

    .line 29
    .line 30
    if-eqz v1, :cond_3

    .line 31
    .line 32
    invoke-static {v1}, LA3/j;->a(Landroid/content/Context;)Landroid/media/AudioManager;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const-string v5, "offloadVariableRateSupported"

    .line 37
    .line 38
    invoke-virtual {v1, v5}, Landroid/media/AudioManager;->getParameters(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    const-string v5, "offloadVariableRateSupported=1"

    .line 45
    .line 46
    invoke-virtual {v1, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    move v1, v3

    .line 53
    goto :goto_0

    .line 54
    :cond_2
    move v1, v4

    .line 55
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p0, LK3/J;->b:Ljava/lang/Boolean;

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 63
    .line 64
    iput-object v1, p0, LK3/J;->b:Ljava/lang/Boolean;

    .line 65
    .line 66
    :goto_1
    iget-object p0, p0, LK3/J;->b:Ljava/lang/Boolean;

    .line 67
    .line 68
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 69
    .line 70
    .line 71
    move-result p0

    .line 72
    :goto_2
    iget-object v1, p1, Lz3/r;->o:Ljava/lang/String;

    .line 73
    .line 74
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    iget-object v5, p1, Lz3/r;->k:Ljava/lang/String;

    .line 78
    .line 79
    invoke-static {v1, v5}, Lz3/A;->c(Ljava/lang/String;Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_d

    .line 84
    .line 85
    invoke-static {v1}, LC3/d0;->q(I)I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-ge v0, v5, :cond_4

    .line 90
    .line 91
    goto/16 :goto_3

    .line 92
    .line 93
    :cond_4
    iget p1, p1, Lz3/r;->G:I

    .line 94
    .line 95
    invoke-static {p1}, LC3/d0;->r(I)I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_5

    .line 100
    .line 101
    sget-object p0, LK3/g;->d:LK3/g;

    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_5
    :try_start_0
    new-instance v5, Landroid/media/AudioFormat$Builder;

    .line 105
    .line 106
    invoke-direct {v5}, Landroid/media/AudioFormat$Builder;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v5, v2}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    invoke-virtual {v2, p1}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1, v1}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    .line 122
    .line 123
    .line 124
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 125
    const/16 v1, 0x21

    .line 126
    .line 127
    if-lt v0, v1, :cond_8

    .line 128
    .line 129
    invoke-virtual {p2}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 130
    .line 131
    .line 132
    move-result-object p2

    .line 133
    invoke-static {p1, p2}, LK3/H;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    and-int/lit8 p2, p1, 0x1

    .line 138
    .line 139
    if-nez p2, :cond_6

    .line 140
    .line 141
    sget-object p0, LK3/g;->d:LK3/g;

    .line 142
    .line 143
    return-object p0

    .line 144
    :cond_6
    const/4 p2, 0x3

    .line 145
    and-int/2addr p1, p2

    .line 146
    if-ne p1, p2, :cond_7

    .line 147
    .line 148
    move v4, v3

    .line 149
    :cond_7
    new-instance p1, LK3/g$a;

    .line 150
    .line 151
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 152
    .line 153
    .line 154
    iput-boolean v3, p1, LK3/g$a;->a:Z

    .line 155
    .line 156
    iput-boolean v4, p1, LK3/g$a;->b:Z

    .line 157
    .line 158
    iput-boolean p0, p1, LK3/g$a;->c:Z

    .line 159
    .line 160
    invoke-virtual {p1}, LK3/g$a;->a()LK3/g;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    return-object p0

    .line 165
    :cond_8
    const/16 v1, 0x1f

    .line 166
    .line 167
    if-lt v0, v1, :cond_b

    .line 168
    .line 169
    invoke-virtual {p2}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    invoke-static {p1, p2}, LK3/I;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)I

    .line 174
    .line 175
    .line 176
    move-result p1

    .line 177
    if-nez p1, :cond_9

    .line 178
    .line 179
    sget-object p0, LK3/g;->d:LK3/g;

    .line 180
    .line 181
    return-object p0

    .line 182
    :cond_9
    new-instance p2, LK3/g$a;

    .line 183
    .line 184
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 185
    .line 186
    .line 187
    const/16 v1, 0x20

    .line 188
    .line 189
    if-le v0, v1, :cond_a

    .line 190
    .line 191
    const/4 v0, 0x2

    .line 192
    if-ne p1, v0, :cond_a

    .line 193
    .line 194
    move v4, v3

    .line 195
    :cond_a
    iput-boolean v3, p2, LK3/g$a;->a:Z

    .line 196
    .line 197
    iput-boolean v4, p2, LK3/g$a;->b:Z

    .line 198
    .line 199
    iput-boolean p0, p2, LK3/g$a;->c:Z

    .line 200
    .line 201
    invoke-virtual {p2}, LK3/g$a;->a()LK3/g;

    .line 202
    .line 203
    .line 204
    move-result-object p0

    .line 205
    return-object p0

    .line 206
    :cond_b
    invoke-virtual {p2}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 207
    .line 208
    .line 209
    move-result-object p2

    .line 210
    invoke-static {p1, p2}, Landroid/media/AudioManager;->isOffloadedPlaybackSupported(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-nez p1, :cond_c

    .line 215
    .line 216
    sget-object p0, LK3/g;->d:LK3/g;

    .line 217
    .line 218
    return-object p0

    .line 219
    :cond_c
    new-instance p1, LK3/g$a;

    .line 220
    .line 221
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 222
    .line 223
    .line 224
    iput-boolean v3, p1, LK3/g$a;->a:Z

    .line 225
    .line 226
    iput-boolean p0, p1, LK3/g$a;->c:Z

    .line 227
    .line 228
    invoke-virtual {p1}, LK3/g$a;->a()LK3/g;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    return-object p0

    .line 233
    :catch_0
    sget-object p0, LK3/g;->d:LK3/g;

    .line 234
    .line 235
    return-object p0

    .line 236
    :cond_d
    :goto_3
    sget-object p0, LK3/g;->d:LK3/g;

    .line 237
    .line 238
    return-object p0
.end method
