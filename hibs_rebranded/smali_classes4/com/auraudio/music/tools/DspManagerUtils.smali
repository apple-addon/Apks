.class public Lcom/auraudio/music/tools/DspManagerUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ADVANCED_LIMITER:I = 0x0

.field public static final Advanced_Limiter:Ljava/lang/String; = "Advanced Limiter"

.field public static final BUTTON_ONE_STATE:I = 0x65

.field public static final BUTTON_TWO_STATE:I = 0x66

.field public static final CANCEL:Ljava/lang/String; = "cancel"

.field public static final CHANGE_VALUE:Ljava/lang/String; = "ChangeValue"

.field public static final CHECKBOX:I = 0x67

.field public static final CONVERT_MONO_TO_STEREO:I = 0x1

.field public static final CONVERT_STEREO_TO_4_CHANNELS:I = 0x2

.field public static final CROSSFADER:I = 0x3

.field public static final CROSSFADER_LAYOUT:Ljava/lang/String; = "Crossfader"

.field public static final Convert_mono_to_stereo:Ljava/lang/String; = "Convert mono to stereo"

.field public static final Convert_stereo_to_4_channels:Ljava/lang/String; = "Convert stereo to 4 channels"

.field public static final Crossfader:Ljava/lang/String; = "Crossfader"

.field public static final DOWNMIX_CHANNELS_TO_MONO:I = 0x4

.field public static final DOWNMIX_CHANNELS_TO_STEREO:I = 0x5

.field public static final Downmix_channels_to_mono:Ljava/lang/String; = "Downmix channels to mono"

.field public static final Downmix_channels_to_stereo:Ljava/lang/String; = "Downmic channels to stereo"

.field public static final EDITTEXT:I = 0x68

.field public static final ENABLEDSP:Ljava/lang/String; = "eanbleDsp"

.field public static final EQUALIZER:I = 0x6

.field public static final EQUALIZER_LAYOUT:Ljava/lang/String; = "Equalizer"

.field public static final Equalizer:Ljava/lang/String; = "Equalizer"

.field public static final FileSel:I = 0x70

.field public static final HARD_LIMITER:I = 0x7

.field public static final Hard_limiter:Ljava/lang/String; = "Hard -6dB limiter"

.field public static final LISTBOX:I = 0x6f

.field public static final MOVE_STEREO_TO_REAR_CHANNELS:I = 0x8

.field public static final Menu:I = 0x71

.field public static final Move_stereo_to_rear_channels:Ljava/lang/String; = "Move stereo to rear channels"

.field public static final OK:Ljava/lang/String; = "ok"

.field public static RESAMPLER:[Ljava/lang/String; = null

.field public static final RESAMPLER_DBPOWERAMP_SSRC:I = 0x9

.field public static final RESAMPLER_DBPOWERAMP_SSRC_LAYOUT:Ljava/lang/String; = "ResamplerdBpowerampSSRC"

.field public static final RESAMPLER_PPHS:I = 0xa

.field public static final RESAMPLER_PPHS_LAYOUT:Ljava/lang/String; = "ResamplerPPHS"

.field public static final RESAMPLER_PPHS_ULTRA_MODE_LAYOUT:Ljava/lang/String; = "ResamplerPPHS_Ultra_mode"

.field public static final REVERSE_STEREO_CHANNELS:I = 0xb

.field public static final Resampler_PPHS:Ljava/lang/String; = "Resampler (PPHS)"

.field public static final Resampler_dBpoweramp_SSRC:Ljava/lang/String; = "Resampler (dBpoweramp/SSRC)"

.field public static final Reverse_stereo_channels:Ljava/lang/String; = "Reverse stereo channels"

.field public static final RiadioButtonList:I = 0x72

.field public static final SEEKBAR_HORIZONTAL:I = 0x69

.field public static final SEEKBAR_LAYOUT:I = 0x6b

.field public static final SEEKBAR_VERTICAL:I = 0x6a

.field public static final SELF:I = 0x6e

.field public static final SKIP_SILENCE:I = 0xc

.field public static final SKIP_SILENCE_LAYOUT_DURATION_THRESHOLD:Ljava/lang/String; = "silence_duration_threshold"

.field public static final SKIP_SILENCE_LAYOUT_INITIAL:Ljava/lang/String; = "initial_period_intact"

.field public static final SKIP_SILENCE_LAYOUT_MIN_DURATION:Ljava/lang/String; = "Minimum_silence_duration"

.field public static final SPINNER:I = 0x6c

.field public static final Skip_Silence:Ljava/lang/String; = "Skip Silence"

.field private static final TAG:Ljava/lang/String; = "DspManagerUtils"

.field private static final TEMPLATE_H:I = 0x320

.field private static final TEMPLATE_W:I = 0x1e0

.field public static final TEXT:Ljava/lang/String; = "text"

.field public static final TEXTVIEW:I = 0x6d

.field public static links:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 11

    .line 1
    const-string v9, "88200"

    .line 2
    .line 3
    const-string v10, "96000"

    .line 4
    .line 5
    const-string v0, "8000"

    .line 6
    .line 7
    const-string v1, "11025"

    .line 8
    .line 9
    const-string v2, "16000"

    .line 10
    .line 11
    const-string v3, "22050"

    .line 12
    .line 13
    const-string v4, "24000"

    .line 14
    .line 15
    const-string v5, "32000"

    .line 16
    .line 17
    const-string v6, "44100"

    .line 18
    .line 19
    const-string v7, "48000"

    .line 20
    .line 21
    const-string v8, "64000"

    .line 22
    .line 23
    filled-new-array/range {v0 .. v10}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lcom/auraudio/music/tools/DspManagerUtils;->RESAMPLER:[Ljava/lang/String;

    .line 28
    .line 29
    new-instance v0, Ljava/util/HashMap;

    .line 30
    .line 31
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lcom/auraudio/music/tools/DspManagerUtils;->links:Ljava/util/Map;

    .line 35
    .line 36
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static checkIsDownloaded(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, " "

    .line 10
    .line 11
    const-string v2, "_"

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "lib"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, ".so"

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const-string v2, "ound"

    .line 63
    .line 64
    invoke-virtual {p0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    const/4 v2, 0x1

    .line 69
    if-eqz p0, :cond_1

    .line 70
    .line 71
    new-instance p0, Ljava/io/File;

    .line 72
    .line 73
    new-instance v3, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    sget-object v4, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v4, "libsound_filed.so"

    .line 84
    .line 85
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    if-nez p0, :cond_0

    .line 100
    .line 101
    new-instance p0, Ljava/io/File;

    .line 102
    .line 103
    new-instance v3, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    sget-object v5, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    if-nez p0, :cond_0

    .line 128
    .line 129
    new-instance p0, Ljava/io/File;

    .line 130
    .line 131
    new-instance v3, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    sget-object v4, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v4, "libsound_field.so"

    .line 142
    .line 143
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-nez p0, :cond_0

    .line 158
    .line 159
    new-instance p0, Ljava/io/File;

    .line 160
    .line 161
    new-instance v3, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    sget-object v5, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 182
    .line 183
    .line 184
    move-result p0

    .line 185
    if-nez p0, :cond_0

    .line 186
    .line 187
    new-instance p0, Ljava/io/File;

    .line 188
    .line 189
    new-instance v3, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 192
    .line 193
    .line 194
    sget-object v4, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string v4, "Sound Field.so"

    .line 200
    .line 201
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 212
    .line 213
    .line 214
    move-result p0

    .line 215
    if-nez p0, :cond_0

    .line 216
    .line 217
    new-instance p0, Ljava/io/File;

    .line 218
    .line 219
    new-instance v3, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 222
    .line 223
    .line 224
    sget-object v5, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 240
    .line 241
    .line 242
    move-result p0

    .line 243
    if-eqz p0, :cond_1

    .line 244
    .line 245
    :cond_0
    return v2

    .line 246
    :cond_1
    new-instance p0, Ljava/io/File;

    .line 247
    .line 248
    new-instance v3, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 251
    .line 252
    .line 253
    sget-object v4, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 254
    .line 255
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 269
    .line 270
    .line 271
    move-result p0

    .line 272
    if-nez p0, :cond_3

    .line 273
    .line 274
    new-instance p0, Ljava/io/File;

    .line 275
    .line 276
    new-instance v3, Ljava/lang/StringBuilder;

    .line 277
    .line 278
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 279
    .line 280
    .line 281
    sget-object v4, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 282
    .line 283
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 284
    .line 285
    .line 286
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-direct {p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 294
    .line 295
    .line 296
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 297
    .line 298
    .line 299
    move-result p0

    .line 300
    if-nez p0, :cond_3

    .line 301
    .line 302
    new-instance p0, Ljava/io/File;

    .line 303
    .line 304
    new-instance v0, Ljava/lang/StringBuilder;

    .line 305
    .line 306
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 307
    .line 308
    .line 309
    sget-object v3, Lcom/auraudio/music/Activity/DspPluginListActivity;->l:Ljava/lang/String;

    .line 310
    .line 311
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 312
    .line 313
    .line 314
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 315
    .line 316
    .line 317
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v0

    .line 321
    invoke-direct {p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 325
    .line 326
    .line 327
    move-result p0

    .line 328
    if-nez p0, :cond_3

    .line 329
    .line 330
    new-instance p0, Ljava/io/File;

    .line 331
    .line 332
    new-instance v0, Ljava/lang/StringBuilder;

    .line 333
    .line 334
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 335
    .line 336
    .line 337
    sget-object v3, Lcom/auraudio/music/Activity/DspPluginListActivity;->m:Ljava/lang/String;

    .line 338
    .line 339
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 343
    .line 344
    .line 345
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    invoke-direct {p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 353
    .line 354
    .line 355
    move-result p0

    .line 356
    if-eqz p0, :cond_2

    .line 357
    .line 358
    goto :goto_0

    .line 359
    :cond_2
    const/4 p0, 0x0

    .line 360
    return p0

    .line 361
    :cond_3
    :goto_0
    return v2
.end method

.method public static checkIsDownloadedNew(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, " "

    .line 10
    .line 11
    const-string v2, "_"

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "lib"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, ".so"

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    new-instance v0, Ljava/io/File;

    .line 59
    .line 60
    new-instance v2, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    sget-object v3, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 81
    .line 82
    .line 83
    move-result p0

    .line 84
    if-nez p0, :cond_1

    .line 85
    .line 86
    new-instance p0, Ljava/io/File;

    .line 87
    .line 88
    new-instance v0, Ljava/lang/StringBuilder;

    .line 89
    .line 90
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 91
    .line 92
    .line 93
    sget-object v2, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-direct {p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-eqz p0, :cond_0

    .line 113
    .line 114
    goto :goto_0

    .line 115
    :cond_0
    const/4 p0, 0x0

    .line 116
    return p0

    .line 117
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 118
    return p0
.end method

.method public static checkIsDownloaded_new(Lcom/auraudio/music/tools/DspPluginItemInfo;)Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, " "

    .line 10
    .line 11
    const-string v2, "_"

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v2, "lib"

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, ".so"

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    new-instance v2, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v3

    .line 48
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const-string v2, "ound"

    .line 63
    .line 64
    invoke-virtual {p0, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 65
    .line 66
    .line 67
    move-result p0

    .line 68
    const/4 v2, 0x1

    .line 69
    if-eqz p0, :cond_1

    .line 70
    .line 71
    new-instance p0, Ljava/io/File;

    .line 72
    .line 73
    new-instance v3, Ljava/lang/StringBuilder;

    .line 74
    .line 75
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 76
    .line 77
    .line 78
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 79
    .line 80
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v4, "libsound_filed.so"

    .line 84
    .line 85
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    if-nez p0, :cond_0

    .line 100
    .line 101
    new-instance p0, Ljava/io/File;

    .line 102
    .line 103
    new-instance v3, Ljava/lang/StringBuilder;

    .line 104
    .line 105
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 106
    .line 107
    .line 108
    sget-object v5, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 124
    .line 125
    .line 126
    move-result p0

    .line 127
    if-nez p0, :cond_0

    .line 128
    .line 129
    new-instance p0, Ljava/io/File;

    .line 130
    .line 131
    new-instance v3, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 134
    .line 135
    .line 136
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 137
    .line 138
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    const-string v4, "libsound_field.so"

    .line 142
    .line 143
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 154
    .line 155
    .line 156
    move-result p0

    .line 157
    if-nez p0, :cond_0

    .line 158
    .line 159
    new-instance p0, Ljava/io/File;

    .line 160
    .line 161
    new-instance v3, Ljava/lang/StringBuilder;

    .line 162
    .line 163
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 164
    .line 165
    .line 166
    sget-object v5, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v3

    .line 178
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 182
    .line 183
    .line 184
    move-result p0

    .line 185
    if-nez p0, :cond_0

    .line 186
    .line 187
    new-instance p0, Ljava/io/File;

    .line 188
    .line 189
    new-instance v3, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 192
    .line 193
    .line 194
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 195
    .line 196
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    const-string v4, "Sound Field.so"

    .line 200
    .line 201
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v3

    .line 208
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 212
    .line 213
    .line 214
    move-result p0

    .line 215
    if-nez p0, :cond_0

    .line 216
    .line 217
    new-instance p0, Ljava/io/File;

    .line 218
    .line 219
    new-instance v3, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 222
    .line 223
    .line 224
    sget-object v5, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 225
    .line 226
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 240
    .line 241
    .line 242
    move-result p0

    .line 243
    if-eqz p0, :cond_1

    .line 244
    .line 245
    :cond_0
    return v2

    .line 246
    :cond_1
    new-instance p0, Ljava/io/File;

    .line 247
    .line 248
    new-instance v3, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 251
    .line 252
    .line 253
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 254
    .line 255
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v3

    .line 265
    invoke-direct {p0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    new-instance v3, Ljava/io/File;

    .line 269
    .line 270
    new-instance v4, Ljava/lang/StringBuilder;

    .line 271
    .line 272
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 273
    .line 274
    .line 275
    sget-object v5, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 276
    .line 277
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v0

    .line 287
    invoke-direct {v3, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 291
    .line 292
    .line 293
    move-result v0

    .line 294
    if-eqz v0, :cond_2

    .line 295
    .line 296
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-nez v0, :cond_2

    .line 301
    .line 302
    invoke-static {p0}, LG4/a;->X(Ljava/io/File;)V

    .line 303
    .line 304
    .line 305
    :cond_2
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 306
    .line 307
    .line 308
    move-result p0

    .line 309
    if-nez p0, :cond_4

    .line 310
    .line 311
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 312
    .line 313
    .line 314
    move-result p0

    .line 315
    if-nez p0, :cond_4

    .line 316
    .line 317
    new-instance p0, Ljava/io/File;

    .line 318
    .line 319
    new-instance v0, Ljava/lang/StringBuilder;

    .line 320
    .line 321
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 322
    .line 323
    .line 324
    sget-object v3, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 325
    .line 326
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 327
    .line 328
    .line 329
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 333
    .line 334
    .line 335
    move-result-object v0

    .line 336
    invoke-direct {p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 340
    .line 341
    .line 342
    move-result p0

    .line 343
    if-nez p0, :cond_4

    .line 344
    .line 345
    new-instance p0, Ljava/io/File;

    .line 346
    .line 347
    new-instance v0, Ljava/lang/StringBuilder;

    .line 348
    .line 349
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 350
    .line 351
    .line 352
    sget-object v3, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 353
    .line 354
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 355
    .line 356
    .line 357
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    invoke-direct {p0, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 368
    .line 369
    .line 370
    move-result p0

    .line 371
    if-eqz p0, :cond_3

    .line 372
    .line 373
    goto :goto_0

    .line 374
    :cond_3
    const/4 p0, 0x0

    .line 375
    return p0

    .line 376
    :cond_4
    :goto_0
    return v2
.end method

.method public static checkIsHaveNewVersion(Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)Z
    .locals 4

    .line 1
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/DspManagerUtils;->checkMd5ValueIsChange(Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_2

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getVersionNumber()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    new-instance v3, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const-string p1, "Version"

    .line 29
    .line 30
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const-string v3, ""

    .line 38
    .line 39
    invoke-virtual {v2, p1, p0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getStringShareprefence(Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    const/4 v2, 0x1

    .line 48
    if-eqz p1, :cond_0

    .line 49
    .line 50
    return v2

    .line 51
    :cond_0
    :try_start_0
    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 56
    .line 57
    .line 58
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    cmpl-float p0, p1, p0

    .line 60
    .line 61
    if-lez p0, :cond_1

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    :cond_1
    return v1

    .line 65
    :catch_0
    move-exception p0

    .line 66
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    return v1
.end method

.method private static checkMd5ValueIsChange(Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)Z
    .locals 5

    .line 1
    const-string p0, ".so"

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    invoke-virtual {v1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    const-string v3, "lib"

    .line 18
    .line 19
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getPlugin_name()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    return v0

    .line 62
    :cond_0
    new-instance v2, Ljava/io/File;

    .line 63
    .line 64
    new-instance v3, Ljava/lang/StringBuilder;

    .line 65
    .line 66
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 67
    .line 68
    .line 69
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 70
    .line 71
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_1

    .line 89
    .line 90
    new-instance p0, Ljava/io/FileInputStream;

    .line 91
    .line 92
    invoke-direct {p0, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 93
    .line 94
    .line 95
    invoke-static {p0}, Lcom/auraudio/music/tools/DspManagerUtils;->getMd5String(Ljava/io/InputStream;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result p0

    .line 107
    xor-int/lit8 p0, p0, 0x1

    .line 108
    .line 109
    return p0

    .line 110
    :catch_0
    move-exception p0

    .line 111
    goto/16 :goto_0

    .line 112
    .line 113
    :catch_1
    move-exception p0

    .line 114
    goto/16 :goto_1

    .line 115
    .line 116
    :cond_1
    new-instance v2, Ljava/io/File;

    .line 117
    .line 118
    new-instance v3, Ljava/lang/StringBuilder;

    .line 119
    .line 120
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 121
    .line 122
    .line 123
    sget-object v4, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p0

    .line 135
    invoke-direct {v2, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-eqz p0, :cond_2

    .line 143
    .line 144
    new-instance p0, Ljava/io/FileInputStream;

    .line 145
    .line 146
    invoke-direct {p0, v2}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 147
    .line 148
    .line 149
    invoke-static {p0}, Lcom/auraudio/music/tools/DspManagerUtils;->getMd5String(Ljava/io/InputStream;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result p0

    .line 161
    xor-int/lit8 p0, p0, 0x1

    .line 162
    .line 163
    return p0

    .line 164
    :cond_2
    new-instance p0, Ljava/io/File;

    .line 165
    .line 166
    new-instance v2, Ljava/lang/StringBuilder;

    .line 167
    .line 168
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 169
    .line 170
    .line 171
    sget-object v3, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->j:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v2

    .line 183
    invoke-direct {p0, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 187
    .line 188
    .line 189
    move-result v2

    .line 190
    if-eqz v2, :cond_3

    .line 191
    .line 192
    new-instance v1, Ljava/io/FileInputStream;

    .line 193
    .line 194
    invoke-direct {v1, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 195
    .line 196
    .line 197
    invoke-static {v1}, Lcom/auraudio/music/tools/DspManagerUtils;->getMd5String(Ljava/io/InputStream;)Ljava/lang/String;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    xor-int/lit8 p0, p0, 0x1

    .line 210
    .line 211
    return p0

    .line 212
    :cond_3
    new-instance p0, Ljava/io/File;

    .line 213
    .line 214
    new-instance v2, Ljava/lang/StringBuilder;

    .line 215
    .line 216
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 217
    .line 218
    .line 219
    sget-object v3, Lcom/auraudio/music/Activity/Activity3/PluginManagerActivity;->i:Ljava/lang/String;

    .line 220
    .line 221
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    invoke-direct {p0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    if-eqz v1, :cond_4

    .line 239
    .line 240
    new-instance v1, Ljava/io/FileInputStream;

    .line 241
    .line 242
    invoke-direct {v1, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 243
    .line 244
    .line 245
    invoke-static {v1}, Lcom/auraudio/music/tools/DspManagerUtils;->getMd5String(Ljava/io/InputStream;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object p0

    .line 249
    invoke-virtual {p1}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getMd5_code()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object p1

    .line 253
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 257
    xor-int/lit8 p0, p0, 0x1

    .line 258
    .line 259
    return p0

    .line 260
    :cond_4
    return v0

    .line 261
    :goto_0
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 262
    .line 263
    .line 264
    return v0

    .line 265
    :goto_1
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 266
    .line 267
    .line 268
    return v0
.end method

.method public static getCurrentXSize(Landroid/content/Context;I)I
    .locals 1

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/WindowManager;

    .line 8
    .line 9
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/Display;->getWidth()I

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/DspManagerUtils;->pxToDp(Landroid/content/Context;I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static getCurrentYSize(Landroid/content/Context;I)I
    .locals 1

    .line 1
    const-string v0, "window"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/WindowManager;

    .line 8
    .line 9
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/view/Display;->getHeight()I

    .line 14
    .line 15
    .line 16
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/DspManagerUtils;->pxToDp(Landroid/content/Context;I)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static getDspViewLaytout(Ljava/lang/String;ZLjava/lang/String;)LE4/b;
    .locals 29

    .line 1
    new-instance v1, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 7
    .line 8
    move-object/from16 v2, p0

    .line 9
    .line 10
    invoke-direct {v0, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v2, "item"

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 16
    .line 17
    .line 18
    move-result-object v2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    .line 19
    sget-object v0, Lcom/auraudio/music/tools/DspManagerUtils;->links:Ljava/util/Map;

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 22
    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    :goto_0
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-ge v4, v0, :cond_f

    .line 31
    .line 32
    :try_start_1
    invoke-virtual {v2, v4}, Lorg/json/JSONArray;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 37
    .line 38
    if-eqz v0, :cond_e

    .line 39
    .line 40
    const-string v5, "type"

    .line 41
    .line 42
    invoke-static {v0, v5}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v13

    .line 46
    const-string v5, "name"

    .line 47
    .line 48
    invoke-static {v0, v5}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    const-string v6, "height"

    .line 53
    .line 54
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v16

    .line 58
    const-string v6, "width"

    .line 59
    .line 60
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 61
    .line 62
    .line 63
    move-result v17

    .line 64
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    const-string v7, "title"

    .line 69
    .line 70
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-virtual {v6, v7}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v15

    .line 78
    const-string v6, "Self"

    .line 79
    .line 80
    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-eqz v6, :cond_0

    .line 85
    .line 86
    new-instance v0, LE4/a;

    .line 87
    .line 88
    move-object v6, v0

    .line 89
    move-object v7, v15

    .line 90
    move/from16 v8, v16

    .line 91
    .line 92
    move/from16 v9, v17

    .line 93
    .line 94
    move-object v10, v5

    .line 95
    move-object v11, v13

    .line 96
    move/from16 v12, p1

    .line 97
    .line 98
    move-object/from16 v13, p2

    .line 99
    .line 100
    invoke-direct/range {v6 .. v13}, LE4/a;-><init>(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    goto/16 :goto_6

    .line 107
    .line 108
    :cond_0
    const-string v6, "top"

    .line 109
    .line 110
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 111
    .line 112
    .line 113
    move-result v24

    .line 114
    const-string v6, "left"

    .line 115
    .line 116
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getIntOfJson(Lorg/json/JSONObject;Ljava/lang/String;)I

    .line 117
    .line 118
    .line 119
    move-result v25

    .line 120
    const-string v6, "Static"

    .line 121
    .line 122
    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-nez v6, :cond_d

    .line 127
    .line 128
    const-string v6, "Button"

    .line 129
    .line 130
    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-nez v6, :cond_d

    .line 135
    .line 136
    const-string v6, "TextEdit"

    .line 137
    .line 138
    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_1

    .line 143
    .line 144
    goto/16 :goto_5

    .line 145
    .line 146
    :cond_1
    const-string v6, "data_type"

    .line 147
    .line 148
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v14

    .line 152
    const-string v6, "link"

    .line 153
    .line 154
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v12

    .line 158
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 159
    .line 160
    .line 161
    move-result-object v6

    .line 162
    const-string v7, "value"

    .line 163
    .line 164
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v7

    .line 168
    invoke-virtual {v6, v7}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v11

    .line 172
    new-instance v6, Ljava/lang/StringBuilder;

    .line 173
    .line 174
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 175
    .line 176
    .line 177
    const-string v7, "getDspViewLaytout: value:"

    .line 178
    .line 179
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    .line 184
    .line 185
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v6

    .line 189
    const-string v7, "DspManagerUtils"

    .line 190
    .line 191
    invoke-static {v7, v6}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 192
    .line 193
    .line 194
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 195
    .line 196
    .line 197
    move-result v6

    .line 198
    if-nez v6, :cond_2

    .line 199
    .line 200
    sget-object v6, Lcom/auraudio/music/tools/DspManagerUtils;->links:Ljava/util/Map;

    .line 201
    .line 202
    new-instance v7, Ljava/lang/StringBuilder;

    .line 203
    .line 204
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    const-string v8, ","

    .line 211
    .line 212
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 219
    .line 220
    .line 221
    move-result-object v7

    .line 222
    invoke-interface {v6, v12, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    :cond_2
    const-string v6, "Scroll"

    .line 226
    .line 227
    invoke-virtual {v13, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    if-eqz v6, :cond_5

    .line 232
    .line 233
    const-string v6, "step"

    .line 234
    .line 235
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getFloatOfJson(Lorg/json/JSONObject;Ljava/lang/String;)F

    .line 236
    .line 237
    .line 238
    move-result v18

    .line 239
    const-string v6, "max"

    .line 240
    .line 241
    if-eqz p1, :cond_4

    .line 242
    .line 243
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 244
    .line 245
    .line 246
    move-result-object v7

    .line 247
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v6

    .line 251
    invoke-virtual {v7, v6}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v6

    .line 255
    invoke-static {v6}, Lcom/auraudio/music/tools/Util;->textIsDigitsOnly(Ljava/lang/String;)Z

    .line 256
    .line 257
    .line 258
    move-result v7

    .line 259
    if-eqz v7, :cond_3

    .line 260
    .line 261
    invoke-static {v6}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 262
    .line 263
    .line 264
    move-result v6

    .line 265
    goto :goto_1

    .line 266
    :cond_3
    const/4 v6, 0x0

    .line 267
    :goto_1
    move/from16 v19, v6

    .line 268
    .line 269
    goto :goto_2

    .line 270
    :cond_4
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getFloatOfJson(Lorg/json/JSONObject;Ljava/lang/String;)F

    .line 271
    .line 272
    .line 273
    move-result v6

    .line 274
    goto :goto_1

    .line 275
    :goto_2
    const-string v6, "min"

    .line 276
    .line 277
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getFloatOfJson(Lorg/json/JSONObject;Ljava/lang/String;)F

    .line 278
    .line 279
    .line 280
    move-result v0

    .line 281
    new-instance v10, LE4/j;

    .line 282
    .line 283
    move-object v6, v10

    .line 284
    move-object v7, v15

    .line 285
    move/from16 v8, v16

    .line 286
    .line 287
    move/from16 v9, v17

    .line 288
    .line 289
    move-object v15, v10

    .line 290
    move-object v10, v5

    .line 291
    move-object/from16 v26, v11

    .line 292
    .line 293
    move-object v11, v14

    .line 294
    move/from16 v14, v24

    .line 295
    .line 296
    move-object v5, v15

    .line 297
    move/from16 v15, v25

    .line 298
    .line 299
    move/from16 v16, v18

    .line 300
    .line 301
    move/from16 v17, v19

    .line 302
    .line 303
    move/from16 v18, v0

    .line 304
    .line 305
    move-object/from16 v19, v26

    .line 306
    .line 307
    move/from16 v20, p1

    .line 308
    .line 309
    move-object/from16 v21, p2

    .line 310
    .line 311
    invoke-direct/range {v6 .. v21}, LE4/j;-><init>(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIFFFLjava/lang/String;ZLjava/lang/String;)V

    .line 312
    .line 313
    .line 314
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    goto/16 :goto_6

    .line 318
    .line 319
    :cond_5
    move-object/from16 v26, v11

    .line 320
    .line 321
    const-string v6, "ListBox"

    .line 322
    .line 323
    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v6

    .line 327
    const-string v7, "data"

    .line 328
    .line 329
    const-string v8, "flags"

    .line 330
    .line 331
    if-nez v6, :cond_6

    .line 332
    .line 333
    const-string v6, "Spinner"

    .line 334
    .line 335
    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v6

    .line 339
    if-eqz v6, :cond_7

    .line 340
    .line 341
    :cond_6
    move-object/from16 v21, v12

    .line 342
    .line 343
    move-object/from16 v22, v14

    .line 344
    .line 345
    goto/16 :goto_4

    .line 346
    .line 347
    :cond_7
    const-string v6, "FileSelBox"

    .line 348
    .line 349
    invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v6

    .line 353
    if-eqz v6, :cond_a

    .line 354
    .line 355
    const-string v6, "file_type"

    .line 356
    .line 357
    invoke-static {v0, v6}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v6

    .line 361
    const-string v7, "size_limit"

    .line 362
    .line 363
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getLongOfJson(Lorg/json/JSONObject;Ljava/lang/String;)J

    .line 364
    .line 365
    .line 366
    move-result-wide v18

    .line 367
    new-instance v0, Ljava/util/ArrayList;

    .line 368
    .line 369
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 370
    .line 371
    .line 372
    const-string v7, "\\|"

    .line 373
    .line 374
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 375
    .line 376
    .line 377
    move-result-object v6

    .line 378
    const/4 v7, 0x0

    .line 379
    :goto_3
    array-length v8, v6

    .line 380
    if-ge v7, v8, :cond_9

    .line 381
    .line 382
    aget-object v8, v6, v7

    .line 383
    .line 384
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 385
    .line 386
    .line 387
    move-result v9

    .line 388
    if-nez v9, :cond_8

    .line 389
    .line 390
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    :cond_8
    add-int/lit8 v7, v7, 0x1

    .line 394
    .line 395
    goto :goto_3

    .line 396
    :cond_9
    new-instance v11, LE4/c;

    .line 397
    .line 398
    move-object v6, v11

    .line 399
    move-object v7, v15

    .line 400
    move/from16 v8, v16

    .line 401
    .line 402
    move/from16 v9, v17

    .line 403
    .line 404
    move-object v10, v5

    .line 405
    move-object v5, v11

    .line 406
    move/from16 v11, v24

    .line 407
    .line 408
    move-object/from16 v21, v12

    .line 409
    .line 410
    move/from16 v12, v25

    .line 411
    .line 412
    move-object/from16 v22, v14

    .line 413
    .line 414
    move-object/from16 v14, v21

    .line 415
    .line 416
    move-object v15, v0

    .line 417
    move-object/from16 v16, v22

    .line 418
    .line 419
    move-wide/from16 v17, v18

    .line 420
    .line 421
    move/from16 v19, p1

    .line 422
    .line 423
    move-object/from16 v20, p2

    .line 424
    .line 425
    invoke-direct/range {v6 .. v20}, LE4/c;-><init>(Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/lang/String;JZLjava/lang/String;)V

    .line 426
    .line 427
    .line 428
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 429
    .line 430
    .line 431
    goto/16 :goto_6

    .line 432
    .line 433
    :cond_a
    move-object/from16 v21, v12

    .line 434
    .line 435
    move-object/from16 v22, v14

    .line 436
    .line 437
    const-string v6, "Menu"

    .line 438
    .line 439
    invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 440
    .line 441
    .line 442
    move-result v6

    .line 443
    if-eqz v6, :cond_b

    .line 444
    .line 445
    invoke-static {v0, v8}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 446
    .line 447
    .line 448
    move-result-object v18

    .line 449
    invoke-static {v0, v7}, Lcom/auraudio/music/tools/DspManagerUtils;->getMenuList(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/List;

    .line 450
    .line 451
    .line 452
    move-result-object v0

    .line 453
    new-instance v14, LE4/d;

    .line 454
    .line 455
    move-object v6, v14

    .line 456
    move-object v7, v15

    .line 457
    move/from16 v8, v16

    .line 458
    .line 459
    move/from16 v9, v17

    .line 460
    .line 461
    move-object v10, v5

    .line 462
    move-object/from16 v11, v22

    .line 463
    .line 464
    move-object/from16 v12, v21

    .line 465
    .line 466
    move-object v5, v14

    .line 467
    move/from16 v14, v24

    .line 468
    .line 469
    move/from16 v15, v25

    .line 470
    .line 471
    move-object/from16 v16, v0

    .line 472
    .line 473
    move-object/from16 v17, v18

    .line 474
    .line 475
    move-object/from16 v18, v26

    .line 476
    .line 477
    move/from16 v19, p1

    .line 478
    .line 479
    move-object/from16 v20, p2

    .line 480
    .line 481
    invoke-direct/range {v6 .. v20}, LE4/d;-><init>(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    .line 482
    .line 483
    .line 484
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 485
    .line 486
    .line 487
    goto/16 :goto_6

    .line 488
    .line 489
    :cond_b
    const-string v6, "Radiobutton_list"

    .line 490
    .line 491
    invoke-virtual {v6, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result v6

    .line 495
    if-eqz v6, :cond_c

    .line 496
    .line 497
    invoke-static {v0, v8}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 498
    .line 499
    .line 500
    move-result-object v18

    .line 501
    invoke-static {v0, v7}, Lcom/auraudio/music/tools/DspManagerUtils;->getRiadiaoButtonInfoList(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/List;

    .line 502
    .line 503
    .line 504
    move-result-object v0

    .line 505
    new-instance v14, LE4/i;

    .line 506
    .line 507
    move-object v6, v14

    .line 508
    move-object v7, v15

    .line 509
    move/from16 v8, v16

    .line 510
    .line 511
    move/from16 v9, v17

    .line 512
    .line 513
    move-object v10, v5

    .line 514
    move-object/from16 v11, v22

    .line 515
    .line 516
    move-object/from16 v12, v21

    .line 517
    .line 518
    move-object v5, v14

    .line 519
    move/from16 v14, v24

    .line 520
    .line 521
    move/from16 v15, v25

    .line 522
    .line 523
    move-object/from16 v16, v0

    .line 524
    .line 525
    move-object/from16 v17, v18

    .line 526
    .line 527
    move-object/from16 v18, v26

    .line 528
    .line 529
    move/from16 v19, p1

    .line 530
    .line 531
    move-object/from16 v20, p2

    .line 532
    .line 533
    invoke-direct/range {v6 .. v20}, LE4/i;-><init>(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    .line 534
    .line 535
    .line 536
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 537
    .line 538
    .line 539
    goto/16 :goto_6

    .line 540
    .line 541
    :cond_c
    new-instance v0, LE4/e;

    .line 542
    .line 543
    move-object v6, v0

    .line 544
    move-object v7, v15

    .line 545
    move/from16 v8, v16

    .line 546
    .line 547
    move/from16 v9, v17

    .line 548
    .line 549
    move-object v10, v5

    .line 550
    move-object/from16 v11, v22

    .line 551
    .line 552
    move-object/from16 v12, v21

    .line 553
    .line 554
    move/from16 v14, v24

    .line 555
    .line 556
    move/from16 v15, v25

    .line 557
    .line 558
    move-object/from16 v16, v26

    .line 559
    .line 560
    move/from16 v17, p1

    .line 561
    .line 562
    move-object/from16 v18, p2

    .line 563
    .line 564
    invoke-direct/range {v6 .. v18}, LE4/e;-><init>(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/lang/String;)V

    .line 565
    .line 566
    .line 567
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 568
    .line 569
    .line 570
    goto :goto_6

    .line 571
    :goto_4
    invoke-static {v0, v8}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 572
    .line 573
    .line 574
    move-result-object v20

    .line 575
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 576
    .line 577
    .line 578
    move-result-object v6

    .line 579
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getArrayList(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/List;

    .line 580
    .line 581
    .line 582
    move-result-object v0

    .line 583
    invoke-virtual {v6, v0}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformStringList(Ljava/util/List;)Ljava/util/List;

    .line 584
    .line 585
    .line 586
    move-result-object v19

    .line 587
    new-instance v0, LE4/f;

    .line 588
    .line 589
    const-string v23, "Spinner"

    .line 590
    .line 591
    move-object v14, v0

    .line 592
    move-object/from16 v18, v5

    .line 593
    .line 594
    move/from16 v27, p1

    .line 595
    .line 596
    move-object/from16 v28, p2

    .line 597
    .line 598
    invoke-direct/range {v14 .. v28}, LE4/f;-><init>(Ljava/lang/String;IILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;ZLjava/lang/String;)V

    .line 599
    .line 600
    .line 601
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 602
    .line 603
    .line 604
    goto :goto_6

    .line 605
    :cond_d
    :goto_5
    new-instance v0, LE4/k;

    .line 606
    .line 607
    move-object v6, v0

    .line 608
    move-object v7, v15

    .line 609
    move/from16 v8, v16

    .line 610
    .line 611
    move/from16 v9, v17

    .line 612
    .line 613
    move-object v10, v5

    .line 614
    move/from16 v11, v24

    .line 615
    .line 616
    move/from16 v12, v25

    .line 617
    .line 618
    move/from16 v14, p1

    .line 619
    .line 620
    move-object/from16 v15, p2

    .line 621
    .line 622
    invoke-direct/range {v6 .. v15}, LE4/k;-><init>(Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;ZLjava/lang/String;)V

    .line 623
    .line 624
    .line 625
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 626
    .line 627
    .line 628
    goto :goto_6

    .line 629
    :catch_0
    move-exception v0

    .line 630
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 631
    .line 632
    .line 633
    :cond_e
    :goto_6
    add-int/lit8 v4, v4, 0x1

    .line 634
    .line 635
    goto/16 :goto_0

    .line 636
    .line 637
    :cond_f
    new-instance v0, LE4/b;

    .line 638
    .line 639
    invoke-direct {v0, v1}, LE4/b;-><init>(Ljava/util/List;)V

    .line 640
    .line 641
    .line 642
    return-object v0

    .line 643
    :catch_1
    move-exception v0

    .line 644
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 645
    .line 646
    .line 647
    const/4 v0, 0x0

    .line 648
    return-object v0
.end method

.method private static getMd5String(Ljava/io/InputStream;)Ljava/lang/String;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_1

    .line 3
    .line 4
    :try_start_0
    const-string v1, "MD5"

    .line 5
    .line 6
    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const/16 v2, 0x800

    .line 11
    .line 12
    new-array v3, v2, [B

    .line 13
    .line 14
    :goto_0
    const/4 v4, 0x0

    .line 15
    invoke-virtual {p0, v3, v4, v2}, Ljava/io/InputStream;->read([BII)I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    const/4 v6, -0x1

    .line 20
    if-eq v5, v6, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, v3, v4, v5}, Ljava/security/MessageDigest;->update([BII)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception p0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    new-instance v2, Ljava/math/BigInteger;

    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/security/MessageDigest;->digest()[B

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const/4 v3, 0x1

    .line 35
    invoke-direct {v2, v3, v1}, Ljava/math/BigInteger;-><init>(I[B)V

    .line 36
    .line 37
    .line 38
    const/16 v1, 0x10

    .line 39
    .line 40
    invoke-virtual {v2, v1}, Ljava/math/BigInteger;->toString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {p0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    .line 46
    .line 47
    move-object v0, v1

    .line 48
    goto :goto_2

    .line 49
    :goto_1
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    :goto_2
    return-object v0
.end method

.method public static getMenuList(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/List;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LE4/g;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v1, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual/range {p0 .. p1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 7
    .line 8
    .line 9
    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    move-object v3, v0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    move-object v3, v0

    .line 14
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    if-eqz v3, :cond_5

    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    :goto_1
    invoke-virtual {v3}, Lorg/json/JSONArray;->length()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-ge v5, v0, :cond_5

    .line 27
    .line 28
    :try_start_1
    invoke-virtual {v3, v5}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    move-result-object v0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 32
    goto :goto_2

    .line 33
    :catch_1
    move-exception v0

    .line 34
    move-object v6, v0

    .line 35
    invoke-static {v6}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 36
    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    :goto_2
    if-eqz v0, :cond_4

    .line 40
    .line 41
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    const-string v7, "title"

    .line 46
    .line 47
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    invoke-virtual {v6, v7}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 56
    .line 57
    .line 58
    move-result-object v6

    .line 59
    const-string v7, "value"

    .line 60
    .line 61
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v7

    .line 65
    invoke-virtual {v6, v7}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v11

    .line 69
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 70
    .line 71
    .line 72
    move-result-object v6

    .line 73
    const-string v7, "enable"

    .line 74
    .line 75
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v7

    .line 79
    invoke-virtual {v6, v7}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v6

    .line 83
    const-string v7, "link"

    .line 84
    .line 85
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v10

    .line 89
    const-string v7, "other"

    .line 90
    .line 91
    invoke-static {v0, v7}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v12

    .line 95
    new-instance v0, Ljava/lang/StringBuilder;

    .line 96
    .line 97
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    .line 99
    .line 100
    const-string v7, "getMenuList: other: "

    .line 101
    .line 102
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const-string v7, "DspManagerUtils"

    .line 113
    .line 114
    invoke-static {v7, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 115
    .line 116
    .line 117
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    const/4 v8, 0x1

    .line 122
    if-nez v0, :cond_1

    .line 123
    .line 124
    invoke-static {v6}, Landroid/text/TextUtils;->isDigitsOnly(Ljava/lang/CharSequence;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_0

    .line 129
    .line 130
    const-string v0, "1"

    .line 131
    .line 132
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v0

    .line 136
    if-eqz v0, :cond_0

    .line 137
    .line 138
    const/4 v0, 0x1

    .line 139
    goto :goto_3

    .line 140
    :cond_0
    const/4 v0, 0x0

    .line 141
    :goto_3
    move v13, v0

    .line 142
    goto :goto_4

    .line 143
    :cond_1
    const/4 v13, 0x1

    .line 144
    :goto_4
    invoke-static {v12}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-nez v0, :cond_2

    .line 149
    .line 150
    new-instance v0, Ljava/util/HashMap;

    .line 151
    .line 152
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 153
    .line 154
    .line 155
    const-string v6, "#&#"

    .line 156
    .line 157
    invoke-virtual {v12, v6}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    aget-object v14, v6, v4

    .line 162
    .line 163
    const-string v15, "state_change_show"

    .line 164
    .line 165
    invoke-virtual {v15, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v14

    .line 169
    if-eqz v14, :cond_3

    .line 170
    .line 171
    array-length v14, v6

    .line 172
    if-le v14, v8, :cond_3

    .line 173
    .line 174
    const/4 v14, 0x0

    .line 175
    :goto_5
    array-length v15, v6

    .line 176
    if-ge v14, v15, :cond_3

    .line 177
    .line 178
    aget-object v15, v6, v14

    .line 179
    .line 180
    const-string v2, "#="

    .line 181
    .line 182
    invoke-virtual {v15, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    array-length v15, v2

    .line 187
    sub-int/2addr v15, v8

    .line 188
    aget-object v15, v2, v15

    .line 189
    .line 190
    aget-object v2, v2, v4

    .line 191
    .line 192
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    invoke-virtual {v4, v15}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object v4

    .line 200
    invoke-virtual {v0, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    new-instance v4, Ljava/lang/StringBuilder;

    .line 204
    .line 205
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 206
    .line 207
    .line 208
    const-string v8, "getMenuList: othervalue: "

    .line 209
    .line 210
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 214
    .line 215
    .line 216
    move-result-object v8

    .line 217
    invoke-virtual {v8, v15}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v8

    .line 221
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    const-string v8, ",key: "

    .line 225
    .line 226
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 227
    .line 228
    .line 229
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v2

    .line 236
    invoke-static {v7, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 237
    .line 238
    .line 239
    add-int/lit8 v14, v14, 0x1

    .line 240
    .line 241
    const/4 v4, 0x0

    .line 242
    const/4 v8, 0x1

    .line 243
    goto :goto_5

    .line 244
    :cond_2
    const/4 v0, 0x0

    .line 245
    :cond_3
    new-instance v2, LE4/g;

    .line 246
    .line 247
    move-object v8, v2

    .line 248
    invoke-direct/range {v8 .. v13}, LE4/g;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v2, v0}, LE4/g;->i(Ljava/util/HashMap;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 258
    .line 259
    const/4 v4, 0x0

    .line 260
    goto/16 :goto_1

    .line 261
    .line 262
    :cond_5
    return-object v1
.end method

.method public static getObjOfFile(Ljava/io/File;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/io/File;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class;",
            ")TT;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/io/InputStreamReader;

    .line 3
    .line 4
    new-instance v2, Ljava/io/FileInputStream;

    .line 5
    .line 6
    invoke-direct {v2, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 7
    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    .line 11
    .line 12
    const/16 p0, 0x400

    .line 13
    .line 14
    :try_start_1
    new-array p0, p0, [C

    .line 15
    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    :goto_0
    invoke-virtual {v1, p0}, Ljava/io/Reader;->read([C)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v4, -0x1

    .line 26
    if-eq v3, v4, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append([C)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p0

    .line 33
    move-object v0, v1

    .line 34
    goto :goto_4

    .line 35
    :catch_0
    move-exception p0

    .line 36
    goto :goto_2

    .line 37
    :cond_0
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    if-nez v2, :cond_1

    .line 46
    .line 47
    invoke-static {p0, p1, p2}, Lcom/auraudio/music/tools/DspManagerUtils;->jsonToDspsManager(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStreamReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 52
    .line 53
    .line 54
    goto :goto_1

    .line 55
    :catch_1
    move-exception p1

    .line 56
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    :goto_1
    return-object p0

    .line 60
    :cond_1
    :try_start_3
    invoke-virtual {v1}, Ljava/io/InputStreamReader;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 61
    .line 62
    .line 63
    goto :goto_3

    .line 64
    :catch_2
    move-exception p0

    .line 65
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    goto :goto_3

    .line 69
    :catchall_1
    move-exception p0

    .line 70
    goto :goto_4

    .line 71
    :catch_3
    move-exception p0

    .line 72
    move-object v1, v0

    .line 73
    :goto_2
    :try_start_4
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 74
    .line 75
    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    :try_start_5
    invoke-virtual {v1}, Ljava/io/InputStreamReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2

    .line 79
    .line 80
    .line 81
    :cond_2
    :goto_3
    return-object v0

    .line 82
    :goto_4
    if-eqz v0, :cond_3

    .line 83
    .line 84
    :try_start_6
    invoke-virtual {v0}, Ljava/io/InputStreamReader;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    .line 85
    .line 86
    .line 87
    goto :goto_5

    .line 88
    :catch_4
    move-exception p1

    .line 89
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    :cond_3
    :goto_5
    throw p0
.end method

.method public static getPosition(I)I
    .locals 6

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    .line 3
    :goto_0
    sget-object v3, Lcom/auraudio/music/tools/DspManagerUtils;->RESAMPLER:[Ljava/lang/String;

    array-length v4, v3

    if-ge v1, v4, :cond_3

    .line 4
    aget-object v3, v3, v1

    .line 5
    :try_start_0
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v3

    .line 6
    invoke-static {v3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    const/4 v3, 0x0

    :goto_1
    if-ne p0, v3, :cond_0

    return v1

    :cond_0
    if-ge p0, v3, :cond_2

    .line 7
    sget-object v0, Lcom/auraudio/music/tools/DspManagerUtils;->RESAMPLER:[Ljava/lang/String;

    aget-object v0, v0, v2

    .line 8
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    sub-int/2addr v3, p0

    sub-int/2addr p0, v0

    if-le v3, p0, :cond_1

    add-int/lit8 v1, v1, -0x1

    :cond_1
    return v1

    :cond_2
    add-int/lit8 v2, v1, 0x1

    move v5, v2

    move v2, v1

    move v1, v5

    goto :goto_0

    :cond_3
    return v0
.end method

.method public static getPosition(IIII)I
    .locals 4

    sub-int/2addr p2, p1

    add-int/lit8 v0, p3, -0x1

    .line 1
    div-int/2addr p2, v0

    sub-int v1, p0, p1

    .line 2
    div-int/2addr v1, p2

    if-ltz v1, :cond_2

    if-ge v1, p3, :cond_2

    add-int/lit8 v2, v1, 0x1

    mul-int v3, p2, v2

    add-int/2addr v3, p1

    sub-int/2addr v3, p0

    mul-int p2, p2, v1

    add-int/2addr p2, p1

    sub-int/2addr p0, p2

    if-le v3, p0, :cond_0

    return v1

    :cond_0
    if-lt v2, p3, :cond_1

    goto :goto_0

    :cond_1
    move v0, v2

    :goto_0
    return v0

    :cond_2
    if-lt v1, p3, :cond_3

    return v0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method

.method public static getRiadiaoButtonInfoList(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "LE4/h;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 7
    .line 8
    .line 9
    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception p0

    .line 12
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    :goto_0
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    :goto_1
    invoke-virtual {p0}, Lorg/json/JSONArray;->length()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-ge p1, v1, :cond_0

    .line 24
    .line 25
    :try_start_1
    invoke-virtual {p0, p1}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    const-string v3, "title"

    .line 34
    .line 35
    invoke-static {v1, v3}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-virtual {v2, v3}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    invoke-static {}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->getInstance()Lcom/auraudio/music/tools/DspLanguageTransformUtlis;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    const-string v4, "value"

    .line 48
    .line 49
    invoke-static {v1, v4}, Lcom/auraudio/music/smartplayer/utils/JsonUtils;->getStringOfJson(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v3, v1}, Lcom/auraudio/music/tools/DspLanguageTransformUtlis;->transformString(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    new-instance v3, LE4/h;

    .line 58
    .line 59
    invoke-direct {v3, v2, v1}, LE4/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 63
    .line 64
    .line 65
    goto :goto_2

    .line 66
    :catch_1
    move-exception v1

    .line 67
    invoke-static {v1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    return-object v0
.end method

.method public static jsonToDspsManager(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class;",
            ")TT;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getObjectMapper()Lcom/google/gson/Gson;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2, p0, p1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static pxToDp(Landroid/content/Context;I)I
    .locals 1

    .line 1
    int-to-float p1, p1

    .line 2
    const/high16 v0, 0x3fc00000    # 1.5f

    .line 3
    .line 4
    div-float/2addr p1, v0

    .line 5
    const/high16 v0, 0x3f000000    # 0.5f

    .line 6
    .line 7
    add-float/2addr p1, v0

    .line 8
    invoke-static {p0, p1}, Lcom/auraudio/music/tools/Util;->dip2px(Landroid/content/Context;F)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static saveCurrentDspData(Landroid/content/Context;Z)V
    .locals 0

    .line 1
    if-nez p1, :cond_1

    .line 2
    .line 3
    new-instance p1, Ljava/io/File;

    .line 4
    .line 5
    invoke-static {p0}, Lcom/hiby/music/sdk/util/DspUtil;->getSavePath(Landroid/content/Context;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {p1, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    if-nez p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    .line 23
    .line 24
    .line 25
    :try_start_0
    invoke-virtual {p1}, Ljava/io/File;->createNewFile()Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception p0

    .line 30
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    :goto_0
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p0, p1}, Lcom/hiby/music/sdk/util/DspUtil;->OnDspChainSave(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_1
    return-void
.end method

.method public static saveToFile(Ljava/io/File;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/io/File;->mkdirs()Z

    .line 12
    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->createNewFile()Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception v0

    .line 19
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    :goto_0
    const/4 v0, 0x0

    .line 23
    :try_start_1
    new-instance v1, Ljava/io/OutputStreamWriter;

    .line 24
    .line 25
    new-instance v2, Ljava/io/FileOutputStream;

    .line 26
    .line 27
    invoke-direct {v2, p0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {v1, v2}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 31
    .line 32
    .line 33
    :try_start_2
    invoke-virtual {v1, p1}, Ljava/io/Writer;->write(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 34
    .line 35
    .line 36
    :try_start_3
    invoke-virtual {v1}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :catch_1
    move-exception p0

    .line 41
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :catchall_0
    move-exception p0

    .line 46
    move-object v0, v1

    .line 47
    goto :goto_3

    .line 48
    :catch_2
    move-exception p0

    .line 49
    move-object v0, v1

    .line 50
    goto :goto_1

    .line 51
    :catchall_1
    move-exception p0

    .line 52
    goto :goto_3

    .line 53
    :catch_3
    move-exception p0

    .line 54
    :goto_1
    :try_start_4
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 55
    .line 56
    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    :try_start_5
    invoke-virtual {v0}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1

    .line 60
    .line 61
    .line 62
    :cond_1
    :goto_2
    return-void

    .line 63
    :goto_3
    if-eqz v0, :cond_2

    .line 64
    .line 65
    :try_start_6
    invoke-virtual {v0}, Ljava/io/OutputStreamWriter;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4

    .line 66
    .line 67
    .line 68
    goto :goto_4

    .line 69
    :catch_4
    move-exception p1

    .line 70
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 71
    .line 72
    .line 73
    :cond_2
    :goto_4
    throw p0
.end method

.method public static serializableDspManager(Ljava/lang/Object;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getObjectMapper()Lcom/google/gson/Gson;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :try_start_0
    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    .line 15
    new-instance v1, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v2, "resultString  : "

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    .line 35
    return-object p0

    .line 36
    :catch_0
    move-exception p0

    .line 37
    invoke-static {p0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method

.method public static splitValue(III)[Ljava/lang/String;
    .locals 7

    .line 1
    sub-int v0, p1, p0

    .line 2
    .line 3
    add-int/lit8 v1, p2, -0x1

    .line 4
    .line 5
    div-int/2addr v0, v1

    .line 6
    new-array v2, p2, [Ljava/lang/String;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    :goto_0
    if-ge v3, p2, :cond_2

    .line 10
    .line 11
    const-string v4, ""

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    new-instance v5, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    aput-object v4, v2, v3

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_0
    if-ne v3, v1, :cond_1

    .line 34
    .line 35
    new-instance v5, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    aput-object v4, v2, v3

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    mul-int v6, v0, v3

    .line 59
    .line 60
    add-int/2addr v6, p0

    .line 61
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    aput-object v4, v2, v3

    .line 72
    .line 73
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_2
    return-object v2
.end method
