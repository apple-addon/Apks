.class public final Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lce/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J!\u0010\u000b\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider;",
        "Lce/g;",
        "<init>",
        "()V",
        "Landroid/content/Context;",
        "context",
        "Lce/c;",
        "getCastOptions",
        "(Landroid/content/Context;)Lce/c;",
        "",
        "Lce/l;",
        "getAdditionalSessionProviders",
        "(Landroid/content/Context;)Ljava/util/List;",
        "Companion",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;

.field private static final TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider;->Companion:Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;

    .line 8
    .line 9
    const-string v0, "CastOptionsProvider"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider;->TAG:Ljava/lang/String;

    .line 12
    .line 13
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


# virtual methods
.method public getAdditionalSessionProviders(Landroid/content/Context;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lce/l;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "context"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    return-object p0
.end method

.method public getCastOptions(Landroid/content/Context;)Lce/c;
    .locals 58

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const-string v1, "context"

    .line 4
    .line 5
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider;->Companion:Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;->access$getReceiverApplicationId(Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;Landroid/content/Context;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    sget-object v3, Lde/g;->k0:Lcom/google/android/gms/internal/cast/m1;

    .line 14
    .line 15
    sget-object v4, Lde/g;->l0:[I

    .line 16
    .line 17
    const-string v2, "smallIconDrawableResId"

    .line 18
    .line 19
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result v8

    .line 23
    const-string v2, "stopLiveStreamDrawableResId"

    .line 24
    .line 25
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 26
    .line 27
    .line 28
    move-result v9

    .line 29
    const-string v2, "pauseDrawableResId"

    .line 30
    .line 31
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 32
    .line 33
    .line 34
    move-result v10

    .line 35
    const-string v2, "playDrawableResId"

    .line 36
    .line 37
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v11

    .line 41
    const-string v2, "skipNextDrawableResId"

    .line 42
    .line 43
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 44
    .line 45
    .line 46
    move-result v12

    .line 47
    const-string v2, "skipPrevDrawableResId"

    .line 48
    .line 49
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 50
    .line 51
    .line 52
    move-result v13

    .line 53
    const-string v2, "forwardDrawableResId"

    .line 54
    .line 55
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v14

    .line 59
    const-string v2, "forward10DrawableResId"

    .line 60
    .line 61
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v15

    .line 65
    const-string v2, "forward30DrawableResId"

    .line 66
    .line 67
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 68
    .line 69
    .line 70
    move-result v16

    .line 71
    const-string v2, "rewindDrawableResId"

    .line 72
    .line 73
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v17

    .line 77
    const-string v2, "rewind10DrawableResId"

    .line 78
    .line 79
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result v18

    .line 83
    const-string v2, "rewind30DrawableResId"

    .line 84
    .line 85
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 86
    .line 87
    .line 88
    move-result v19

    .line 89
    const-string v2, "disconnectDrawableResId"

    .line 90
    .line 91
    invoke-static {v2}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 92
    .line 93
    .line 94
    move-result v20

    .line 95
    new-instance v2, Lde/g;

    .line 96
    .line 97
    const-string v5, "notificationImageSizeDimenResId"

    .line 98
    .line 99
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 100
    .line 101
    .line 102
    move-result v21

    .line 103
    const-string v5, "castingToDeviceStringResId"

    .line 104
    .line 105
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v22

    .line 109
    const-string v5, "stopLiveStreamStringResId"

    .line 110
    .line 111
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 112
    .line 113
    .line 114
    move-result v23

    .line 115
    const-string v5, "pauseStringResId"

    .line 116
    .line 117
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 118
    .line 119
    .line 120
    move-result v24

    .line 121
    const-string v5, "playStringResId"

    .line 122
    .line 123
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    move-result v25

    .line 127
    const-string v5, "skipNextStringResId"

    .line 128
    .line 129
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result v26

    .line 133
    const-string v5, "skipPrevStringResId"

    .line 134
    .line 135
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    move-result v27

    .line 139
    const-string v5, "forwardStringResId"

    .line 140
    .line 141
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 142
    .line 143
    .line 144
    move-result v28

    .line 145
    const-string v5, "forward10StringResId"

    .line 146
    .line 147
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 148
    .line 149
    .line 150
    move-result v29

    .line 151
    const-string v5, "forward30StringResId"

    .line 152
    .line 153
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 154
    .line 155
    .line 156
    move-result v30

    .line 157
    const-string v5, "rewindStringResId"

    .line 158
    .line 159
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 160
    .line 161
    .line 162
    move-result v31

    .line 163
    const-string v5, "rewind10StringResId"

    .line 164
    .line 165
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 166
    .line 167
    .line 168
    move-result v32

    .line 169
    const-string v5, "rewind30StringResId"

    .line 170
    .line 171
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 172
    .line 173
    .line 174
    move-result v33

    .line 175
    const-string v5, "disconnectStringResId"

    .line 176
    .line 177
    invoke-static {v5}, Lde/g$a;->a(Ljava/lang/String;)I

    .line 178
    .line 179
    .line 180
    move-result v34

    .line 181
    const/4 v7, 0x0

    .line 182
    const/16 v35, 0x0

    .line 183
    .line 184
    const-wide/16 v5, 0x2710

    .line 185
    .line 186
    const/16 v36, 0x0

    .line 187
    .line 188
    const/16 v37, 0x0

    .line 189
    .line 190
    invoke-direct/range {v2 .. v37}, Lde/g;-><init>(Ljava/util/List;[IJLjava/lang/String;IIIIIIIIIIIIIIIIIIIIIIIIIIILandroid/os/IBinder;ZZ)V

    .line 191
    .line 192
    .line 193
    new-instance v38, Lde/a;

    .line 194
    .line 195
    const/16 v43, 0x0

    .line 196
    .line 197
    const/16 v44, 0x0

    .line 198
    .line 199
    const-string v39, "com.google.android.gms.cast.framework.media.MediaIntentReceiver"

    .line 200
    .line 201
    const/16 v40, 0x0

    .line 202
    .line 203
    const/16 v41, 0x0

    .line 204
    .line 205
    const/16 v42, 0x0

    .line 206
    .line 207
    invoke-direct/range {v38 .. v44}, Lde/a;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/os/IBinder;Lde/g;ZZ)V

    .line 208
    .line 209
    .line 210
    new-instance v40, Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-direct/range {v40 .. v40}, Ljava/util/ArrayList;-><init>()V

    .line 213
    .line 214
    .line 215
    new-instance v42, Lbe/h;

    .line 216
    .line 217
    invoke-direct/range {v42 .. v42}, Lbe/h;-><init>()V

    .line 218
    .line 219
    .line 220
    new-instance v51, Ljava/util/ArrayList;

    .line 221
    .line 222
    invoke-direct/range {v51 .. v51}, Ljava/util/ArrayList;-><init>()V

    .line 223
    .line 224
    .line 225
    invoke-static {v1, v0}, Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;->access$getReceiverApplicationId(Lcom/apple/android/music/player/mediarouter/cast/CastOptionsProvider$Companion;Landroid/content/Context;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v39

    .line 229
    sget-object v0, Lce/c;->W:Lde/a;

    .line 230
    .line 231
    const-string v1, "use Optional.orNull() instead of Optional.or(null)"

    .line 232
    .line 233
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/cast/W0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    sget-object v0, Lce/c;->U:Lce/O;

    .line 237
    .line 238
    invoke-static {v0, v1}, Lcom/google/android/gms/internal/cast/W0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    sget-object v2, Lce/c;->V:Lce/Q;

    .line 242
    .line 243
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/cast/W0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    move-object/from16 v44, v38

    .line 247
    .line 248
    new-instance v38, Lce/c;

    .line 249
    .line 250
    const/16 v56, 0x0

    .line 251
    .line 252
    const/16 v57, 0x0

    .line 253
    .line 254
    const/16 v41, 0x0

    .line 255
    .line 256
    const/16 v43, 0x1

    .line 257
    .line 258
    const-wide v46, 0x3fa99999a0000000L    # 0.05000000074505806

    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    const/16 v48, 0x0

    .line 264
    .line 265
    const/16 v49, 0x0

    .line 266
    .line 267
    const/16 v50, 0x1

    .line 268
    .line 269
    const/16 v53, 0x0

    .line 270
    .line 271
    move/from16 v45, v43

    .line 272
    .line 273
    move/from16 v52, v43

    .line 274
    .line 275
    move-object/from16 v54, v0

    .line 276
    .line 277
    move-object/from16 v55, v2

    .line 278
    .line 279
    invoke-direct/range {v38 .. v57}, Lce/c;-><init>(Ljava/lang/String;Ljava/util/ArrayList;ZLbe/h;ZLde/a;ZDZZZLjava/util/ArrayList;ZZLce/O;Lce/Q;ZZ)V

    .line 280
    .line 281
    .line 282
    return-object v38
.end method
