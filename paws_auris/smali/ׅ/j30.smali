.class public final Lׅ/j30;
.super Lׅ/y40;
.source "_"


# instance fields
.field public final C:Lׅ/qi0;

.field public final H:Lׅ/ti0;

.field public final K:Ljava/lang/String;

.field public final O:Lׅ/qi0;

.field public final P:Lׅ/ti0;

.field public final a:Lׅ/ti0;

.field public final b:Lׅ/ti0;

.field public final c:Lׅ/ti0;

.field public final d:Lׅ/ti0;

.field public final e:Lׅ/ti0;

.field public final f:Lׅ/ti0;

.field public final g:Lׅ/ti0;

.field public final h:Lׅ/qi0;

.field public final i:Lׅ/ti0;

.field public final j:Lׅ/qi0;

.field public final k:Lׅ/qi0;

.field public final l:Lׅ/qi0;

.field public final m:Lׅ/qi0;

.field public final n:Lׅ/qi0;

.field public final o:Lׅ/qi0;

.field public final p:Lׅ/qi0;

.field public final q:Lׅ/ti0;

.field public final r:Lׅ/qi0;

.field public final s:Lׅ/qi0;

.field public final t:Lׅ/qi0;

.field public final u:Lׅ/qi0;

.field public final v:Lׅ/qi0;

.field public final w:Lׅ/qi0;

.field public final z:Lׅ/ti0;

.field public final Н:Lׅ/ti0;

.field public final О:Lׅ/qi0;

.field public final Р:Lׅ/ti0;

.field public final С:Lׅ/qi0;

.field public final о:Lׅ/qi0;

.field public final р:Lׅ/ti0;

.field public final с:Lׅ/ti0;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "foutp-"

    .line 2
    .line 3
    invoke-static {v0, p1}, Lׅ/fw1;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lׅ/y40;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lׅ/j30;->K:Ljava/lang/String;

    .line 11
    .line 12
    const-string p1, "buf_preset"

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Lׅ/j30;->Н:Lׅ/ti0;

    .line 20
    .line 21
    const-string p1, "buf_ms"

    .line 22
    .line 23
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iput-object p1, p0, Lׅ/j30;->H:Lׅ/ti0;

    .line 28
    .line 29
    const-string p1, "dsp_bufs"

    .line 30
    .line 31
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iput-object p1, p0, Lׅ/j30;->Р:Lׅ/ti0;

    .line 36
    .line 37
    const-string p1, "post_fade_blocks"

    .line 38
    .line 39
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iput-object p1, p0, Lׅ/j30;->P:Lׅ/ti0;

    .line 44
    .line 45
    const-string p1, "vis_latency_ms"

    .line 46
    .line 47
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lׅ/j30;->р:Lׅ/ti0;

    .line 52
    .line 53
    const-string p1, "no_dvc"

    .line 54
    .line 55
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, Lׅ/j30;->p:Lׅ/qi0;

    .line 60
    .line 61
    const-string p1, "no_headroom"

    .line 62
    .line 63
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iput-object p1, p0, Lׅ/j30;->О:Lׅ/qi0;

    .line 68
    .line 69
    const-string p1, "no_equ"

    .line 70
    .line 71
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    iput-object p1, p0, Lׅ/j30;->O:Lׅ/qi0;

    .line 76
    .line 77
    const-string p1, "no_duck"

    .line 78
    .line 79
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    iput-object p1, p0, Lׅ/j30;->о:Lׅ/qi0;

    .line 84
    .line 85
    const-string p1, "use_float"

    .line 86
    .line 87
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    iput-object p1, p0, Lׅ/j30;->o:Lׅ/qi0;

    .line 92
    .line 93
    const-string p1, "oem_variant"

    .line 94
    .line 95
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iput-object p1, p0, Lׅ/j30;->C:Lׅ/qi0;

    .line 100
    .line 101
    const-string p1, "no_af"

    .line 102
    .line 103
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    iput-object p1, p0, Lׅ/j30;->С:Lׅ/qi0;

    .line 108
    .line 109
    const-string p1, "sample_rate"

    .line 110
    .line 111
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    iput-object p1, p0, Lׅ/j30;->c:Lׅ/ti0;

    .line 116
    .line 117
    const/4 p1, -0x1

    .line 118
    const-string v1, "sample_fmt"

    .line 119
    .line 120
    invoke-virtual {p0, p1, v1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    iput-object v1, p0, Lׅ/j30;->с:Lׅ/ti0;

    .line 125
    .line 126
    const-string v1, "last_abs_vol_state"

    .line 127
    .line 128
    invoke-virtual {p0, p1, v1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    iput-object p1, p0, Lׅ/j30;->a:Lׅ/ti0;

    .line 133
    .line 134
    const-string p1, "_unused1"

    .line 135
    .line 136
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 137
    .line 138
    .line 139
    const-string p1, "reconfig_delay_ms"

    .line 140
    .line 141
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p0, Lׅ/j30;->b:Lׅ/ti0;

    .line 146
    .line 147
    const-string p1, "allowed_srs"

    .line 148
    .line 149
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    iput-object p1, p0, Lׅ/j30;->d:Lׅ/ti0;

    .line 154
    .line 155
    const-string p1, "pipeline64"

    .line 156
    .line 157
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    iput-object p1, p0, Lׅ/j30;->e:Lׅ/ti0;

    .line 162
    .line 163
    const-string p1, "dsd_remaster"

    .line 164
    .line 165
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    iput-object p1, p0, Lׅ/j30;->f:Lׅ/ti0;

    .line 170
    .line 171
    const-string p1, "perfect_bit_perfect"

    .line 172
    .line 173
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    iput-object p1, p0, Lׅ/j30;->g:Lׅ/ti0;

    .line 178
    .line 179
    const-string p1, "prefer_base_rate"

    .line 180
    .line 181
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    iput-object p1, p0, Lׅ/j30;->h:Lׅ/qi0;

    .line 186
    .line 187
    const-string p1, "dsd_remaster_sample_rate"

    .line 188
    .line 189
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 190
    .line 191
    .line 192
    move-result-object p1

    .line 193
    iput-object p1, p0, Lׅ/j30;->i:Lׅ/ti0;

    .line 194
    .line 195
    const-string p1, "allow_dsd_dop"

    .line 196
    .line 197
    const/4 v1, 0x1

    .line 198
    invoke-virtual {p0, p1, v1}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    iput-object p1, p0, Lׅ/j30;->j:Lׅ/qi0;

    .line 203
    .line 204
    const-string p1, "pause_usb_release"

    .line 205
    .line 206
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 207
    .line 208
    .line 209
    move-result-object p1

    .line 210
    iput-object p1, p0, Lׅ/j30;->k:Lׅ/qi0;

    .line 211
    .line 212
    const-string p1, "play_silence_in_background"

    .line 213
    .line 214
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 215
    .line 216
    .line 217
    move-result-object p1

    .line 218
    iput-object p1, p0, Lׅ/j30;->l:Lׅ/qi0;

    .line 219
    .line 220
    const-string p1, "prefer_dsd_raw"

    .line 221
    .line 222
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    iput-object p1, p0, Lׅ/j30;->m:Lׅ/qi0;

    .line 227
    .line 228
    const-string p1, "force_usb_full_speed"

    .line 229
    .line 230
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 231
    .line 232
    .line 233
    move-result-object p1

    .line 234
    iput-object p1, p0, Lׅ/j30;->n:Lׅ/qi0;

    .line 235
    .line 236
    const-string p1, "volume_type"

    .line 237
    .line 238
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 239
    .line 240
    .line 241
    move-result-object p1

    .line 242
    iput-object p1, p0, Lׅ/j30;->q:Lׅ/ti0;

    .line 243
    .line 244
    const-string p1, "dsd_remaster_allow_48k"

    .line 245
    .line 246
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 247
    .line 248
    .line 249
    move-result-object p1

    .line 250
    iput-object p1, p0, Lׅ/j30;->r:Lׅ/qi0;

    .line 251
    .line 252
    const-string p1, "warmup"

    .line 253
    .line 254
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    iput-object p1, p0, Lׅ/j30;->s:Lׅ/qi0;

    .line 259
    .line 260
    const-string p1, "sync_hw_volume"

    .line 261
    .line 262
    invoke-virtual {p0, p1, v1}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    iput-object p1, p0, Lׅ/j30;->t:Lׅ/qi0;

    .line 267
    .line 268
    const-string p1, "pcm_dsd_extra_warmup"

    .line 269
    .line 270
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    iput-object p1, p0, Lׅ/j30;->u:Lׅ/qi0;

    .line 275
    .line 276
    const-string p1, "target_alt_sr_quirk"

    .line 277
    .line 278
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 279
    .line 280
    .line 281
    move-result-object p1

    .line 282
    iput-object p1, p0, Lׅ/j30;->v:Lׅ/qi0;

    .line 283
    .line 284
    const-string p1, "set_codec_sr"

    .line 285
    .line 286
    invoke-virtual {p0, p1, v0}, Lׅ/y40;->X(Ljava/lang/String;Z)Lׅ/qi0;

    .line 287
    .line 288
    .line 289
    move-result-object p1

    .line 290
    iput-object p1, p0, Lׅ/j30;->w:Lׅ/qi0;

    .line 291
    .line 292
    const-string p1, "cdm_assoc_id"

    .line 293
    .line 294
    invoke-virtual {p0, v0, p1}, Lׅ/y40;->p(ILjava/lang/String;)Lׅ/ti0;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    iput-object p1, p0, Lׅ/j30;->z:Lׅ/ti0;

    .line 299
    .line 300
    invoke-virtual {p0}, Lׅ/y40;->O()V

    .line 301
    .line 302
    .line 303
    return-void
.end method


# virtual methods
.method public final d(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/j30;->О:Lׅ/qi0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/ih;->у(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final e(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/j30;->c:Lׅ/ti0;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lׅ/qg0;->у(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
