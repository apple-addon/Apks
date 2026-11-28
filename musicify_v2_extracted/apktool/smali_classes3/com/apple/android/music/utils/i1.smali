.class public final Lcom/apple/android/music/utils/i1;
.super Lcom/apple/android/music/utils/f1;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/utils/i1$a;
    }
.end annotation


# static fields
.field public static final b:Lcom/apple/android/music/utils/i1;

.field public static final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/apple/android/music/utils/i1$a;",
            "Landroid/graphics/Typeface;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Ljava/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Integer;",
            "Landroid/graphics/fonts/Font;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LSb/d3;

.field public static final f:Lai/t;

.field public static final g:Lai/t;

.field public static final h:Lai/t;

.field public static final i:Lai/t;

.field public static final j:Lai/t;

.field public static final k:Lai/t;

.field public static final l:[Landroid/graphics/fonts/FontStyle;

.field public static final m:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lcom/apple/android/music/utils/i1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 7
    .line 8
    new-instance v0, Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Collections;->synchronizedMap(Ljava/util/Map;)Ljava/util/Map;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/apple/android/music/utils/i1;->c:Ljava/util/Map;

    .line 18
    .line 19
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 22
    .line 23
    .line 24
    sput-object v0, Lcom/apple/android/music/utils/i1;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 25
    .line 26
    new-instance v0, LSb/d3;

    .line 27
    .line 28
    const/4 v1, 0x2

    .line 29
    invoke-direct {v0, v1}, LSb/d3;-><init>(I)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lcom/apple/android/music/utils/i1;->e:LSb/d3;

    .line 33
    .line 34
    new-instance v0, LQa/a;

    .line 35
    .line 36
    const/4 v1, 0x3

    .line 37
    invoke-direct {v0, v1}, LQa/a;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    sput-object v0, Lcom/apple/android/music/utils/i1;->f:Lai/t;

    .line 45
    .line 46
    new-instance v0, LQa/b;

    .line 47
    .line 48
    const/4 v1, 0x4

    .line 49
    invoke-direct {v0, v1}, LQa/b;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    sput-object v0, Lcom/apple/android/music/utils/i1;->g:Lai/t;

    .line 57
    .line 58
    new-instance v0, LN5/U;

    .line 59
    .line 60
    const/4 v1, 0x5

    .line 61
    invoke-direct {v0, v1}, LN5/U;-><init>(I)V

    .line 62
    .line 63
    .line 64
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    sput-object v0, Lcom/apple/android/music/utils/i1;->h:Lai/t;

    .line 69
    .line 70
    new-instance v0, LSa/A;

    .line 71
    .line 72
    const/4 v1, 0x2

    .line 73
    invoke-direct {v0, v1}, LSa/A;-><init>(I)V

    .line 74
    .line 75
    .line 76
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sput-object v0, Lcom/apple/android/music/utils/i1;->i:Lai/t;

    .line 81
    .line 82
    new-instance v0, LSa/B;

    .line 83
    .line 84
    const/4 v1, 0x3

    .line 85
    invoke-direct {v0, v1}, LSa/B;-><init>(I)V

    .line 86
    .line 87
    .line 88
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    sput-object v0, Lcom/apple/android/music/utils/i1;->j:Lai/t;

    .line 93
    .line 94
    new-instance v0, LF7/a;

    .line 95
    .line 96
    const/4 v1, 0x3

    .line 97
    invoke-direct {v0, v1}, LF7/a;-><init>(I)V

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, Lai/l;->b(Loi/a;)Lai/t;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    sput-object v0, Lcom/apple/android/music/utils/i1;->k:Lai/t;

    .line 105
    .line 106
    new-instance v0, Landroid/graphics/fonts/FontStyle;

    .line 107
    .line 108
    const/16 v1, 0x190

    .line 109
    .line 110
    const/4 v2, 0x0

    .line 111
    invoke-direct {v0, v1, v2}, Landroid/graphics/fonts/FontStyle;-><init>(II)V

    .line 112
    .line 113
    .line 114
    filled-new-array {v0}, [Landroid/graphics/fonts/FontStyle;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    sput-object v0, Lcom/apple/android/music/utils/i1;->l:[Landroid/graphics/fonts/FontStyle;

    .line 119
    .line 120
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    aget-object v0, v0, v2

    .line 125
    .line 126
    new-instance v3, Lkotlin/Pair;

    .line 127
    .line 128
    invoke-direct {v3, v1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    const/16 v0, 0x1fe

    .line 132
    .line 133
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    new-instance v1, Landroid/graphics/fonts/FontStyle;

    .line 138
    .line 139
    const/16 v4, 0x1f4

    .line 140
    .line 141
    invoke-direct {v1, v4, v2}, Landroid/graphics/fonts/FontStyle;-><init>(II)V

    .line 142
    .line 143
    .line 144
    new-instance v4, Lkotlin/Pair;

    .line 145
    .line 146
    invoke-direct {v4, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    const/16 v0, 0x24e

    .line 150
    .line 151
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    new-instance v1, Landroid/graphics/fonts/FontStyle;

    .line 156
    .line 157
    const/16 v5, 0x258

    .line 158
    .line 159
    invoke-direct {v1, v5, v2}, Landroid/graphics/fonts/FontStyle;-><init>(II)V

    .line 160
    .line 161
    .line 162
    new-instance v5, Lkotlin/Pair;

    .line 163
    .line 164
    invoke-direct {v5, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    const/16 v0, 0x2bc

    .line 168
    .line 169
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    new-instance v6, Landroid/graphics/fonts/FontStyle;

    .line 174
    .line 175
    invoke-direct {v6, v0, v2}, Landroid/graphics/fonts/FontStyle;-><init>(II)V

    .line 176
    .line 177
    .line 178
    new-instance v0, Lkotlin/Pair;

    .line 179
    .line 180
    invoke-direct {v0, v1, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 181
    .line 182
    .line 183
    const/16 v1, 0x3e8

    .line 184
    .line 185
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    new-instance v6, Landroid/graphics/fonts/FontStyle;

    .line 190
    .line 191
    const/16 v7, 0x384

    .line 192
    .line 193
    invoke-direct {v6, v7, v2}, Landroid/graphics/fonts/FontStyle;-><init>(II)V

    .line 194
    .line 195
    .line 196
    new-instance v2, Lkotlin/Pair;

    .line 197
    .line 198
    invoke-direct {v2, v1, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    filled-new-array {v3, v4, v5, v0, v2}, [Lkotlin/Pair;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-static {v0}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    sput-object v0, Lcom/apple/android/music/utils/i1;->m:Ljava/lang/Object;

    .line 210
    .line 211
    return-void
.end method

.method public static final A(Landroid/content/Context;Landroid/util/AttributeSet;Lg8/a;Ljava/lang/Float;Z)F
    .locals 8
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceType"
        }
    .end annotation

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p4, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object p4

    .line 14
    const v0, 0x7f0b001b

    .line 15
    .line 16
    .line 17
    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 18
    .line 19
    .line 20
    move-result p4

    .line 21
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const v1, 0x7f0b001c

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    const v2, 0x7f0b001a

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    const v3, 0x7f0b0019

    .line 48
    .line 49
    .line 50
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getInteger(I)I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const/4 v3, 0x0

    .line 55
    const/4 v4, 0x0

    .line 56
    if-nez p1, :cond_2

    .line 57
    .line 58
    if-eqz p2, :cond_1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    move p4, v3

    .line 62
    goto :goto_3

    .line 63
    :cond_2
    :goto_0
    if-eqz p1, :cond_3

    .line 64
    .line 65
    invoke-interface {p1}, Landroid/util/AttributeSet;->getStyleAttribute()I

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    :cond_3
    const v5, 0x7f0404b9

    .line 74
    .line 75
    .line 76
    const v6, 0x7f040294

    .line 77
    .line 78
    .line 79
    const v7, 0x101053f

    .line 80
    .line 81
    .line 82
    filled-new-array {v6, v7, v5}, [I

    .line 83
    .line 84
    .line 85
    move-result-object v5

    .line 86
    if-eqz v4, :cond_4

    .line 87
    .line 88
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_4

    .line 93
    .line 94
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    invoke-virtual {p0, v4, v5}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    goto :goto_1

    .line 103
    :cond_4
    invoke-virtual {p0, p1, v5}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    :goto_1
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 108
    .line 109
    .line 110
    const/4 v5, -0x1

    .line 111
    invoke-virtual {v4, v3, v5}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 112
    .line 113
    .line 114
    move-result v6

    .line 115
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v7

    .line 119
    if-ne v6, v5, :cond_5

    .line 120
    .line 121
    const/4 v5, 0x1

    .line 122
    invoke-virtual {v4, v5, p4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 123
    .line 124
    .line 125
    move-result p4

    .line 126
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    :cond_5
    const/4 p4, 0x2

    .line 131
    invoke-virtual {v4, p4, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 132
    .line 133
    .line 134
    move-result p4

    .line 135
    invoke-virtual {v4}, Landroid/content/res/TypedArray;->recycle()V

    .line 136
    .line 137
    .line 138
    if-eqz p2, :cond_6

    .line 139
    .line 140
    iget v4, p2, Lg8/a;->f:I

    .line 141
    .line 142
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    goto :goto_2

    .line 147
    :cond_6
    move-object v4, v7

    .line 148
    :goto_2
    if-eqz p2, :cond_7

    .line 149
    .line 150
    iget-boolean p4, p2, Lg8/a;->c:Z

    .line 151
    .line 152
    :cond_7
    :goto_3
    if-eqz p2, :cond_8

    .line 153
    .line 154
    iget-wide p0, p2, Lg8/a;->b:J

    .line 155
    .line 156
    invoke-static {p0, p1}, LO1/p;->c(J)F

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    goto :goto_5

    .line 161
    :cond_8
    sget-object p2, Lj/a;->y:[I

    .line 162
    .line 163
    invoke-virtual {p0, p1, p2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    const-string p2, "obtainStyledAttributes(...)"

    .line 168
    .line 169
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    if-eqz p3, :cond_9

    .line 173
    .line 174
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 175
    .line 176
    .line 177
    move-result p2

    .line 178
    goto :goto_4

    .line 179
    :cond_9
    new-instance p2, Landroid/widget/TextView;

    .line 180
    .line 181
    invoke-direct {p2, p0}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {p2}, Landroid/widget/TextView;->getTextSize()F

    .line 185
    .line 186
    .line 187
    move-result p2

    .line 188
    :goto_4
    invoke-virtual {p1, v3, p2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 189
    .line 190
    .line 191
    move-result p2

    .line 192
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 193
    .line 194
    .line 195
    invoke-static {p2, p0}, Lcom/apple/android/music/utils/f1;->c(FLandroid/content/Context;)F

    .line 196
    .line 197
    .line 198
    move-result p0

    .line 199
    :goto_5
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 200
    .line 201
    .line 202
    move-result p0

    .line 203
    sget-object p1, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 204
    .line 205
    if-nez v4, :cond_a

    .line 206
    .line 207
    goto :goto_6

    .line 208
    :cond_a
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 209
    .line 210
    .line 211
    move-result p2

    .line 212
    if-ne p2, v0, :cond_c

    .line 213
    .line 214
    if-eqz p4, :cond_b

    .line 215
    .line 216
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 217
    .line 218
    .line 219
    sget-object p1, Lcom/apple/android/music/utils/i1;->j:Lai/t;

    .line 220
    .line 221
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    check-cast p1, Ljava/util/NavigableMap;

    .line 226
    .line 227
    goto/16 :goto_9

    .line 228
    .line 229
    :cond_b
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 230
    .line 231
    .line 232
    sget-object p1, Lcom/apple/android/music/utils/i1;->g:Lai/t;

    .line 233
    .line 234
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    check-cast p1, Ljava/util/NavigableMap;

    .line 239
    .line 240
    goto :goto_9

    .line 241
    :cond_c
    :goto_6
    sget-object p2, Lcom/apple/android/music/utils/i1;->i:Lai/t;

    .line 242
    .line 243
    if-nez v4, :cond_d

    .line 244
    .line 245
    goto :goto_7

    .line 246
    :cond_d
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 247
    .line 248
    .line 249
    move-result p3

    .line 250
    if-ne p3, v1, :cond_f

    .line 251
    .line 252
    if-eqz p4, :cond_e

    .line 253
    .line 254
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 255
    .line 256
    .line 257
    invoke-virtual {p2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    check-cast p1, Ljava/util/NavigableMap;

    .line 262
    .line 263
    goto :goto_9

    .line 264
    :cond_e
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 265
    .line 266
    .line 267
    sget-object p1, Lcom/apple/android/music/utils/i1;->h:Lai/t;

    .line 268
    .line 269
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object p1

    .line 273
    check-cast p1, Ljava/util/NavigableMap;

    .line 274
    .line 275
    goto :goto_9

    .line 276
    :cond_f
    :goto_7
    sget-object p3, Lcom/apple/android/music/utils/i1;->f:Lai/t;

    .line 277
    .line 278
    if-nez v4, :cond_10

    .line 279
    .line 280
    goto :goto_8

    .line 281
    :cond_10
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-ne v0, v2, :cond_12

    .line 286
    .line 287
    if-eqz p4, :cond_11

    .line 288
    .line 289
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 290
    .line 291
    .line 292
    sget-object p1, Lcom/apple/android/music/utils/i1;->k:Lai/t;

    .line 293
    .line 294
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    check-cast p1, Ljava/util/NavigableMap;

    .line 299
    .line 300
    goto :goto_9

    .line 301
    :cond_11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 302
    .line 303
    .line 304
    invoke-virtual {p3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    check-cast p1, Ljava/util/NavigableMap;

    .line 309
    .line 310
    goto :goto_9

    .line 311
    :cond_12
    :goto_8
    if-eqz p4, :cond_13

    .line 312
    .line 313
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 314
    .line 315
    .line 316
    invoke-virtual {p2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object p1

    .line 320
    check-cast p1, Ljava/util/NavigableMap;

    .line 321
    .line 322
    goto :goto_9

    .line 323
    :cond_13
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 324
    .line 325
    .line 326
    invoke-virtual {p3}, Lai/t;->getValue()Ljava/lang/Object;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    check-cast p1, Ljava/util/NavigableMap;

    .line 331
    .line 332
    :goto_9
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 333
    .line 334
    .line 335
    move-result-object p2

    .line 336
    invoke-interface {p1, p2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 337
    .line 338
    .line 339
    move-result p2

    .line 340
    if-eqz p2, :cond_14

    .line 341
    .line 342
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 343
    .line 344
    .line 345
    move-result-object p2

    .line 346
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    .line 348
    .line 349
    move-result-object p2

    .line 350
    check-cast p2, Ljava/lang/Float;

    .line 351
    .line 352
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 353
    .line 354
    .line 355
    move-result-object p0

    .line 356
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object p0

    .line 360
    check-cast p0, Ljava/lang/Float;

    .line 361
    .line 362
    goto/16 :goto_a

    .line 363
    .line 364
    :cond_14
    invoke-interface {p1}, Ljava/util/SortedMap;->firstKey()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object p2

    .line 368
    check-cast p2, Ljava/lang/Number;

    .line 369
    .line 370
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 371
    .line 372
    .line 373
    move-result p2

    .line 374
    if-le p2, p0, :cond_15

    .line 375
    .line 376
    invoke-interface {p1}, Ljava/util/SortedMap;->firstKey()Ljava/lang/Object;

    .line 377
    .line 378
    .line 379
    move-result-object p0

    .line 380
    invoke-interface {p1}, Ljava/util/SortedMap;->firstKey()Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object p2

    .line 384
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object p2

    .line 388
    check-cast p2, Ljava/lang/Float;

    .line 389
    .line 390
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    invoke-interface {p1}, Ljava/util/SortedMap;->firstKey()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object p0

    .line 397
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 398
    .line 399
    .line 400
    move-result-object p0

    .line 401
    check-cast p0, Ljava/lang/Float;

    .line 402
    .line 403
    goto/16 :goto_a

    .line 404
    .line 405
    :cond_15
    invoke-interface {p1}, Ljava/util/SortedMap;->lastKey()Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    move-result-object p2

    .line 409
    check-cast p2, Ljava/lang/Number;

    .line 410
    .line 411
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 412
    .line 413
    .line 414
    move-result p2

    .line 415
    if-ge p2, p0, :cond_16

    .line 416
    .line 417
    invoke-interface {p1}, Ljava/util/SortedMap;->lastKey()Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object p0

    .line 421
    invoke-interface {p1}, Ljava/util/SortedMap;->lastKey()Ljava/lang/Object;

    .line 422
    .line 423
    .line 424
    move-result-object p2

    .line 425
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object p2

    .line 429
    check-cast p2, Ljava/lang/Float;

    .line 430
    .line 431
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 432
    .line 433
    .line 434
    invoke-interface {p1}, Ljava/util/SortedMap;->lastKey()Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object p0

    .line 438
    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object p0

    .line 442
    check-cast p0, Ljava/lang/Float;

    .line 443
    .line 444
    goto :goto_a

    .line 445
    :cond_16
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 446
    .line 447
    .line 448
    move-result-object p2

    .line 449
    invoke-interface {p1, p2}, Ljava/util/NavigableMap;->floorKey(Ljava/lang/Object;)Ljava/lang/Object;

    .line 450
    .line 451
    .line 452
    move-result-object p2

    .line 453
    check-cast p2, Ljava/lang/Integer;

    .line 454
    .line 455
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 456
    .line 457
    .line 458
    move-result-object p3

    .line 459
    invoke-interface {p1, p3}, Ljava/util/NavigableMap;->ceilingKey(Ljava/lang/Object;)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object p3

    .line 463
    check-cast p3, Ljava/lang/Integer;

    .line 464
    .line 465
    if-eqz p2, :cond_19

    .line 466
    .line 467
    if-eqz p3, :cond_19

    .line 468
    .line 469
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object p4

    .line 473
    check-cast p4, Ljava/lang/Float;

    .line 474
    .line 475
    invoke-interface {p1, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 476
    .line 477
    .line 478
    move-result-object p1

    .line 479
    check-cast p1, Ljava/lang/Float;

    .line 480
    .line 481
    if-eqz p4, :cond_18

    .line 482
    .line 483
    if-eqz p1, :cond_18

    .line 484
    .line 485
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 486
    .line 487
    .line 488
    move-result p1

    .line 489
    invoke-virtual {p4}, Ljava/lang/Float;->floatValue()F

    .line 490
    .line 491
    .line 492
    move-result v0

    .line 493
    sub-float/2addr p1, v0

    .line 494
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 495
    .line 496
    .line 497
    move-result p3

    .line 498
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    sub-int/2addr p3, v0

    .line 503
    int-to-float p3, p3

    .line 504
    div-float/2addr p1, p3

    .line 505
    invoke-virtual {p4}, Ljava/lang/Float;->floatValue()F

    .line 506
    .line 507
    .line 508
    move-result p3

    .line 509
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 510
    .line 511
    .line 512
    move-result p2

    .line 513
    int-to-float p2, p2

    .line 514
    mul-float/2addr p2, p1

    .line 515
    sub-float/2addr p3, p2

    .line 516
    int-to-float p0, p0

    .line 517
    mul-float/2addr p1, p0

    .line 518
    add-float/2addr p1, p3

    .line 519
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 520
    .line 521
    .line 522
    move-result-object p0

    .line 523
    :goto_a
    if-eqz p0, :cond_17

    .line 524
    .line 525
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 526
    .line 527
    .line 528
    move-result p0

    .line 529
    return p0

    .line 530
    :cond_17
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 531
    .line 532
    const-string p1, "getSfLetterSpacing(): calculated letter spacing is null. This should never happen!"

    .line 533
    .line 534
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 535
    .line 536
    .line 537
    throw p0

    .line 538
    :cond_18
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 539
    .line 540
    new-instance v0, Ljava/lang/StringBuilder;

    .line 541
    .line 542
    const-string v1, "getSfLetterSpacing(): unable to find values within sLetterSpacingMap: "

    .line 543
    .line 544
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 545
    .line 546
    .line 547
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 548
    .line 549
    .line 550
    const-string p2, " -> "

    .line 551
    .line 552
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 553
    .line 554
    .line 555
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 556
    .line 557
    .line 558
    const-string p4, "    "

    .line 559
    .line 560
    invoke-virtual {v0, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 561
    .line 562
    .line 563
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 564
    .line 565
    .line 566
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 567
    .line 568
    .line 569
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 570
    .line 571
    .line 572
    const-string p1, ". This should never happen!"

    .line 573
    .line 574
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 575
    .line 576
    .line 577
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    move-result-object p1

    .line 581
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 582
    .line 583
    .line 584
    move-result-object p1

    .line 585
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 586
    .line 587
    .line 588
    throw p0

    .line 589
    :cond_19
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 590
    .line 591
    new-instance p4, Ljava/lang/StringBuilder;

    .line 592
    .line 593
    const-string v0, "getSfLetterSpacing(): textSize ("

    .line 594
    .line 595
    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 596
    .line 597
    .line 598
    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 599
    .line 600
    .line 601
    const-string p0, ") is not within a defined range: ["

    .line 602
    .line 603
    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 604
    .line 605
    .line 606
    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 607
    .line 608
    .line 609
    const-string p0, " .. "

    .line 610
    .line 611
    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 612
    .line 613
    .line 614
    invoke-virtual {p4, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 615
    .line 616
    .line 617
    const-string p0, "]. This should never happen!"

    .line 618
    .line 619
    invoke-virtual {p4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 620
    .line 621
    .line 622
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object p0

    .line 626
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 627
    .line 628
    .line 629
    move-result-object p0

    .line 630
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 631
    .line 632
    .line 633
    throw p1
.end method

.method public static B(Landroid/content/Context;Landroid/util/AttributeSet;Lg8/a;Loi/a;)Landroid/graphics/Typeface;
    .locals 25
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceType"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    const-string v3, "build(...)"

    .line 8
    .line 9
    const-string v4, "context"

    .line 10
    .line 11
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 19
    .line 20
    .line 21
    move-result-object v6

    .line 22
    iget v7, v2, Lg8/a;->a:I

    .line 23
    .line 24
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getFont(I)Landroid/graphics/Typeface;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    iget-boolean v2, v2, Lg8/a;->c:Z

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_0
    if-eqz v1, :cond_3

    .line 32
    .line 33
    invoke-interface {v1}, Landroid/util/AttributeSet;->getStyleAttribute()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const v6, 0x7f0404b9

    .line 38
    .line 39
    .line 40
    const v7, 0x7f04028b

    .line 41
    .line 42
    .line 43
    const v8, 0x10103ac

    .line 44
    .line 45
    .line 46
    filled-new-array {v7, v8, v6}, [I

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    if-eqz v2, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0, v2, v6}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {v0, v1, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    :goto_0
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, v5}, Landroid/content/res/TypedArray;->getFont(I)Landroid/graphics/Typeface;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    if-nez v6, :cond_2

    .line 69
    .line 70
    const/4 v6, 0x1

    .line 71
    invoke-virtual {v2, v6}, Landroid/content/res/TypedArray;->getFont(I)Landroid/graphics/Typeface;

    .line 72
    .line 73
    .line 74
    move-result-object v6

    .line 75
    :cond_2
    const/4 v7, 0x2

    .line 76
    invoke-virtual {v2, v7, v5}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 81
    .line 82
    .line 83
    move v2, v7

    .line 84
    goto :goto_1

    .line 85
    :cond_3
    move-object v6, v4

    .line 86
    move v2, v5

    .line 87
    :goto_1
    if-eqz v6, :cond_4

    .line 88
    .line 89
    invoke-virtual {v6}, Landroid/graphics/Typeface;->getWeight()I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    goto :goto_2

    .line 94
    :cond_4
    const v7, 0x10100d0

    .line 95
    .line 96
    .line 97
    filled-new-array {v7}, [I

    .line 98
    .line 99
    .line 100
    move-result-object v7

    .line 101
    invoke-virtual {v0, v1, v7}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    const-string v7, "obtainStyledAttributes(...)"

    .line 106
    .line 107
    invoke-static {v1, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    const/4 v7, -0x1

    .line 111
    invoke-virtual {v1, v5, v7}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 112
    .line 113
    .line 114
    move-result v8

    .line 115
    invoke-virtual {v1}, Landroid/content/res/TypedArray;->recycle()V

    .line 116
    .line 117
    .line 118
    if-eq v8, v7, :cond_5

    .line 119
    .line 120
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1, v8}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    :cond_5
    const/16 v1, 0x190

    .line 128
    .line 129
    :goto_2
    invoke-interface/range {p3 .. p3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    check-cast v7, Ljava/lang/Number;

    .line 134
    .line 135
    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    .line 136
    .line 137
    .line 138
    move-result v7

    .line 139
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 140
    .line 141
    .line 142
    move-result-object v8

    .line 143
    const v9, 0x7f050013

    .line 144
    .line 145
    .line 146
    invoke-virtual {v8, v9}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 147
    .line 148
    .line 149
    move-result v8

    .line 150
    new-instance v9, Lcom/apple/android/music/utils/i1$a;

    .line 151
    .line 152
    invoke-direct {v9, v1, v7, v2, v8}, Lcom/apple/android/music/utils/i1$a;-><init>(IIZZ)V

    .line 153
    .line 154
    .line 155
    sget-object v10, Lcom/apple/android/music/utils/i1;->c:Ljava/util/Map;

    .line 156
    .line 157
    invoke-interface {v10, v9}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    if-eqz v11, :cond_6

    .line 162
    .line 163
    invoke-interface {v10, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, Landroid/graphics/Typeface;

    .line 168
    .line 169
    return-object v0

    .line 170
    :cond_6
    new-instance v11, Landroid/graphics/fonts/FontVariationAxis;

    .line 171
    .line 172
    const-string v12, "wght"

    .line 173
    .line 174
    int-to-float v13, v1

    .line 175
    invoke-direct {v11, v12, v13}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    .line 176
    .line 177
    .line 178
    new-instance v12, Landroid/graphics/fonts/FontVariationAxis;

    .line 179
    .line 180
    const-string v13, "opsz"

    .line 181
    .line 182
    int-to-float v7, v7

    .line 183
    invoke-direct {v12, v13, v7}, Landroid/graphics/fonts/FontVariationAxis;-><init>(Ljava/lang/String;F)V

    .line 184
    .line 185
    .line 186
    filled-new-array {v11, v12}, [Landroid/graphics/fonts/FontVariationAxis;

    .line 187
    .line 188
    .line 189
    move-result-object v7

    .line 190
    if-eqz v2, :cond_7

    .line 191
    .line 192
    const v11, 0x7f090060

    .line 193
    .line 194
    .line 195
    goto :goto_3

    .line 196
    :cond_7
    const v11, 0x7f09005f

    .line 197
    .line 198
    .line 199
    :goto_3
    :try_start_0
    invoke-static {v0, v11, v7, v1}, Lcom/apple/android/music/utils/i1;->t(Landroid/content/Context;I[Landroid/graphics/fonts/FontVariationAxis;I)Landroid/graphics/fonts/Font;

    .line 200
    .line 201
    .line 202
    move-result-object v11

    .line 203
    new-instance v12, Landroid/graphics/fonts/FontFamily$Builder;

    .line 204
    .line 205
    invoke-direct {v12, v11}, Landroid/graphics/fonts/FontFamily$Builder;-><init>(Landroid/graphics/fonts/Font;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v12}, Landroid/graphics/fonts/FontFamily$Builder;->build()Landroid/graphics/fonts/FontFamily;

    .line 209
    .line 210
    .line 211
    move-result-object v11

    .line 212
    invoke-static {v11, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    if-eqz v2, :cond_8

    .line 216
    .line 217
    const v12, 0x7f090053

    .line 218
    .line 219
    .line 220
    goto :goto_4

    .line 221
    :cond_8
    const v12, 0x7f090052

    .line 222
    .line 223
    .line 224
    :goto_4
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 225
    .line 226
    .line 227
    move-result-object v13

    .line 228
    if-eqz v2, :cond_9

    .line 229
    .line 230
    const v12, 0x7f090057

    .line 231
    .line 232
    .line 233
    goto :goto_5

    .line 234
    :cond_9
    const v12, 0x7f090056

    .line 235
    .line 236
    .line 237
    :goto_5
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 238
    .line 239
    .line 240
    move-result-object v14

    .line 241
    if-eqz v2, :cond_a

    .line 242
    .line 243
    const v12, 0x7f09005b

    .line 244
    .line 245
    .line 246
    goto :goto_6

    .line 247
    :cond_a
    const v12, 0x7f09005a

    .line 248
    .line 249
    .line 250
    :goto_6
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 251
    .line 252
    .line 253
    move-result-object v15

    .line 254
    const v12, 0x7f090054

    .line 255
    .line 256
    .line 257
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 258
    .line 259
    .line 260
    move-result-object v16

    .line 261
    const v12, 0x7f090055

    .line 262
    .line 263
    .line 264
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 265
    .line 266
    .line 267
    move-result-object v17

    .line 268
    const v12, 0x7f090058

    .line 269
    .line 270
    .line 271
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 272
    .line 273
    .line 274
    move-result-object v18

    .line 275
    const v12, 0x7f090059

    .line 276
    .line 277
    .line 278
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    .line 280
    .line 281
    move-result-object v19

    .line 282
    const v12, 0x7f09005c

    .line 283
    .line 284
    .line 285
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 286
    .line 287
    .line 288
    move-result-object v20

    .line 289
    const v12, 0x7f09005d

    .line 290
    .line 291
    .line 292
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 293
    .line 294
    .line 295
    move-result-object v21

    .line 296
    const v12, 0x7f09005e

    .line 297
    .line 298
    .line 299
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 300
    .line 301
    .line 302
    move-result-object v22

    .line 303
    const v12, 0x7f090061

    .line 304
    .line 305
    .line 306
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 307
    .line 308
    .line 309
    move-result-object v23

    .line 310
    const v12, 0x7f090062

    .line 311
    .line 312
    .line 313
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 314
    .line 315
    .line 316
    move-result-object v24

    .line 317
    filled-new-array/range {v13 .. v24}, [Ljava/lang/Integer;

    .line 318
    .line 319
    .line 320
    move-result-object v12

    .line 321
    invoke-static {v12}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 322
    .line 323
    .line 324
    move-result-object v12

    .line 325
    if-nez v8, :cond_c

    .line 326
    .line 327
    if-eqz v2, :cond_b

    .line 328
    .line 329
    const v2, 0x7f090051

    .line 330
    .line 331
    .line 332
    goto :goto_7

    .line 333
    :cond_b
    const v2, 0x7f090050

    .line 334
    .line 335
    .line 336
    :goto_7
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 337
    .line 338
    .line 339
    move-result-object v2

    .line 340
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    :cond_c
    new-instance v2, Ljava/util/ArrayList;

    .line 344
    .line 345
    const/16 v13, 0xa

    .line 346
    .line 347
    invoke-static {v12, v13}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 348
    .line 349
    .line 350
    move-result v13

    .line 351
    invoke-direct {v2, v13}, Ljava/util/ArrayList;-><init>(I)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 355
    .line 356
    .line 357
    move-result-object v12

    .line 358
    :goto_8
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    .line 359
    .line 360
    .line 361
    move-result v13

    .line 362
    if-eqz v13, :cond_d

    .line 363
    .line 364
    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v13

    .line 368
    check-cast v13, Ljava/lang/Number;

    .line 369
    .line 370
    invoke-virtual {v13}, Ljava/lang/Number;->intValue()I

    .line 371
    .line 372
    .line 373
    move-result v13

    .line 374
    sget-object v14, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 375
    .line 376
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 377
    .line 378
    .line 379
    invoke-static {v0, v13, v7, v1}, Lcom/apple/android/music/utils/i1;->t(Landroid/content/Context;I[Landroid/graphics/fonts/FontVariationAxis;I)Landroid/graphics/fonts/Font;

    .line 380
    .line 381
    .line 382
    move-result-object v13

    .line 383
    new-instance v14, Landroid/graphics/fonts/FontFamily$Builder;

    .line 384
    .line 385
    invoke-direct {v14, v13}, Landroid/graphics/fonts/FontFamily$Builder;-><init>(Landroid/graphics/fonts/Font;)V

    .line 386
    .line 387
    .line 388
    invoke-virtual {v14}, Landroid/graphics/fonts/FontFamily$Builder;->build()Landroid/graphics/fonts/FontFamily;

    .line 389
    .line 390
    .line 391
    move-result-object v13

    .line 392
    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    goto :goto_8

    .line 396
    :cond_d
    if-eqz v8, :cond_f

    .line 397
    .line 398
    const/16 v4, 0x2bc

    .line 399
    .line 400
    if-ne v1, v4, :cond_e

    .line 401
    .line 402
    const v4, 0x7f09002f

    .line 403
    .line 404
    .line 405
    goto :goto_9

    .line 406
    :cond_e
    const v4, 0x7f09002e

    .line 407
    .line 408
    .line 409
    :goto_9
    sget-object v7, Lcom/apple/android/music/utils/i1;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 410
    .line 411
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 412
    .line 413
    .line 414
    move-result-object v8

    .line 415
    new-instance v12, Lcom/apple/android/music/utils/h1;

    .line 416
    .line 417
    invoke-direct {v12, v0, v4}, Lcom/apple/android/music/utils/h1;-><init>(Landroid/content/Context;I)V

    .line 418
    .line 419
    .line 420
    new-instance v0, Lcom/apple/android/music/utils/g1;

    .line 421
    .line 422
    invoke-direct {v0, v12}, Lcom/apple/android/music/utils/g1;-><init>(Lcom/apple/android/music/utils/h1;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v7, v8, v0}, Ljava/util/concurrent/ConcurrentHashMap;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v0

    .line 429
    const-string v4, "computeIfAbsent(...)"

    .line 430
    .line 431
    invoke-static {v0, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 432
    .line 433
    .line 434
    check-cast v0, Landroid/graphics/fonts/Font;

    .line 435
    .line 436
    new-instance v4, Landroid/graphics/fonts/FontFamily$Builder;

    .line 437
    .line 438
    invoke-direct {v4, v0}, Landroid/graphics/fonts/FontFamily$Builder;-><init>(Landroid/graphics/fonts/Font;)V

    .line 439
    .line 440
    .line 441
    invoke-virtual {v4}, Landroid/graphics/fonts/FontFamily$Builder;->build()Landroid/graphics/fonts/FontFamily;

    .line 442
    .line 443
    .line 444
    move-result-object v4

    .line 445
    :cond_f
    new-instance v0, Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 446
    .line 447
    invoke-direct {v0, v11}, Landroid/graphics/Typeface$CustomFallbackBuilder;-><init>(Landroid/graphics/fonts/FontFamily;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 455
    .line 456
    .line 457
    move-result v7

    .line 458
    if-eqz v7, :cond_10

    .line 459
    .line 460
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 461
    .line 462
    .line 463
    move-result-object v7

    .line 464
    const-string v8, "next(...)"

    .line 465
    .line 466
    invoke-static {v7, v8}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 467
    .line 468
    .line 469
    check-cast v7, Landroid/graphics/fonts/FontFamily;

    .line 470
    .line 471
    invoke-virtual {v0, v7}, Landroid/graphics/Typeface$CustomFallbackBuilder;->addCustomFallback(Landroid/graphics/fonts/FontFamily;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    goto :goto_a

    .line 476
    :cond_10
    if-eqz v4, :cond_11

    .line 477
    .line 478
    invoke-virtual {v0, v4}, Landroid/graphics/Typeface$CustomFallbackBuilder;->addCustomFallback(Landroid/graphics/fonts/FontFamily;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 479
    .line 480
    .line 481
    move-result-object v0

    .line 482
    :cond_11
    sget-object v2, Lcom/apple/android/music/utils/i1;->m:Ljava/lang/Object;

    .line 483
    .line 484
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 485
    .line 486
    .line 487
    move-result-object v1

    .line 488
    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    check-cast v1, Landroid/graphics/fonts/FontStyle;

    .line 493
    .line 494
    if-nez v1, :cond_12

    .line 495
    .line 496
    sget-object v1, Lcom/apple/android/music/utils/i1;->l:[Landroid/graphics/fonts/FontStyle;

    .line 497
    .line 498
    aget-object v1, v1, v5

    .line 499
    .line 500
    :cond_12
    invoke-virtual {v0, v1}, Landroid/graphics/Typeface$CustomFallbackBuilder;->setStyle(Landroid/graphics/fonts/FontStyle;)Landroid/graphics/Typeface$CustomFallbackBuilder;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    invoke-virtual {v0}, Landroid/graphics/Typeface$CustomFallbackBuilder;->build()Landroid/graphics/Typeface;

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    .line 509
    .line 510
    .line 511
    :try_start_1
    invoke-interface {v10, v9, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 515
    .line 516
    return-object v0

    .line 517
    :catch_0
    move-object v6, v0

    .line 518
    :catch_1
    return-object v6
.end method

.method public static final C(Landroid/view/View;I)Landroid/graphics/drawable/Drawable;
    .locals 4

    .line 1
    new-instance v0, Landroid/util/TypedValue;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const v2, 0x101030e

    .line 15
    .line 16
    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget v0, v0, Landroid/util/TypedValue;->resourceId:I

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    instance-of v0, p0, Landroid/graphics/drawable/RippleDrawable;

    .line 32
    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    move-object v0, p0

    .line 36
    check-cast v0, Landroid/graphics/drawable/RippleDrawable;

    .line 37
    .line 38
    invoke-static {p1}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/RippleDrawable;->setColor(Landroid/content/res/ColorStateList;)V

    .line 43
    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_0
    if-eqz p0, :cond_1

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 55
    .line 56
    .line 57
    :cond_1
    return-object p0
.end method

.method public static final p(Landroid/widget/TextView;Landroid/util/AttributeSet;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    const/16 v2, 0xc

    .line 4
    .line 5
    invoke-static {p0, p1, v0, v1, v2}, Lcom/apple/android/music/utils/i1;->q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static q(Landroid/widget/TextView;Landroid/util/AttributeSet;Lg8/a;ZI)V
    .locals 2

    .line 1
    and-int/lit8 v0, p4, 0x2

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object p1, v1

    .line 7
    :cond_0
    and-int/lit8 v0, p4, 0x4

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    move-object p2, v1

    .line 12
    :cond_1
    and-int/lit8 p4, p4, 0x8

    .line 13
    .line 14
    if-eqz p4, :cond_2

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object p3

    .line 24
    const p4, 0x7f05001d

    .line 25
    .line 26
    .line 27
    invoke-virtual {p3, p4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 28
    .line 29
    .line 30
    move-result p3

    .line 31
    :cond_2
    const-string p4, "v"

    .line 32
    .line 33
    invoke-static {p0, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 37
    .line 38
    .line 39
    move-result-object p4

    .line 40
    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const v1, 0x7f05000e

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    invoke-virtual {p0, v0}, Landroid/widget/TextView;->setElegantTextHeight(Z)V

    .line 52
    .line 53
    .line 54
    new-instance v0, LK/k0;

    .line 55
    .line 56
    const/4 v1, 0x2

    .line 57
    invoke-direct {v0, p0, v1, p4}, LK/k0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    sget-object v1, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 61
    .line 62
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    .line 64
    .line 65
    invoke-static {p4, p1, p2, v0}, Lcom/apple/android/music/utils/i1;->B(Landroid/content/Context;Landroid/util/AttributeSet;Lg8/a;Loi/a;)Landroid/graphics/Typeface;

    .line 66
    .line 67
    .line 68
    move-result-object p4

    .line 69
    invoke-virtual {p0, p4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object p4

    .line 76
    const-string v0, "getContext(...)"

    .line 77
    .line 78
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0}, Landroid/widget/TextView;->getTextSize()F

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-static {p4, p1, p2, v0, p3}, Lcom/apple/android/music/utils/i1;->A(Landroid/content/Context;Landroid/util/AttributeSet;Lg8/a;Ljava/lang/Float;Z)F

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setLetterSpacing(F)V

    .line 94
    .line 95
    .line 96
    return-void
.end method

.method public static final r(Landroid/view/TextureView;FF)V
    .locals 4

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/View;->isLaidOut()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->isLayoutRequested()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    new-instance v0, Landroid/graphics/Matrix;

    .line 19
    .line 20
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 21
    .line 22
    .line 23
    cmpl-float v1, p1, p2

    .line 24
    .line 25
    const/high16 v2, 0x3f800000    # 1.0f

    .line 26
    .line 27
    const/high16 v3, 0x40000000    # 2.0f

    .line 28
    .line 29
    if-lez v1, :cond_0

    .line 30
    .line 31
    div-float/2addr p1, p2

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    int-to-float p2, p2

    .line 37
    div-float/2addr p2, v3

    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    int-to-float v1, v1

    .line 43
    div-float/2addr v1, v3

    .line 44
    invoke-virtual {v0, p1, v2, p2, v1}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    cmpg-float v1, p1, p2

    .line 49
    .line 50
    if-gez v1, :cond_1

    .line 51
    .line 52
    div-float/2addr p2, p1

    .line 53
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    int-to-float p1, p1

    .line 58
    div-float/2addr p1, v3

    .line 59
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    int-to-float v1, v1

    .line 64
    div-float/2addr v1, v3

    .line 65
    invoke-virtual {v0, v2, p2, p1, v1}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    int-to-float p1, p1

    .line 74
    div-float/2addr p1, v3

    .line 75
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    int-to-float p2, p2

    .line 80
    div-float/2addr p2, v3

    .line 81
    invoke-virtual {v0, v2, v2, p1, p2}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 82
    .line 83
    .line 84
    :goto_0
    invoke-virtual {p0, v0}, Landroid/view/TextureView;->setTransform(Landroid/graphics/Matrix;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :cond_2
    new-instance v0, Lcom/apple/android/music/utils/i1$b;

    .line 98
    .line 99
    invoke-direct {v0, p0, p1, p2}, Lcom/apple/android/music/utils/i1$b;-><init>(Landroid/view/TextureView;FF)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 103
    .line 104
    .line 105
    return-void
.end method

.method public static s(Lcom/apple/android/music/common/views/CustomTextView;Ljava/lang/String;Z)V
    .locals 2

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 7
    .line 8
    .line 9
    if-eqz p1, :cond_2

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/views/CustomTextView;->setExplicitBadgeColor(Ljava/lang/Integer;)V

    .line 13
    .line 14
    .line 15
    iput-boolean p2, p0, Lcom/apple/android/music/common/views/CustomTextView;->j:Z

    .line 16
    .line 17
    iput-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/CustomTextView;->i()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance v0, LSb/w;

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-direct {v0, p0, v1}, LSb/w;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    new-instance v1, LVe/p;

    .line 36
    .line 37
    invoke-direct {v1, v0, p0}, LVe/p;-><init>(Loi/l;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 38
    .line 39
    .line 40
    invoke-static {p0, v1}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 41
    .line 42
    .line 43
    :goto_0
    const/4 v0, 0x0

    .line 44
    iput-boolean v0, p0, Lcom/apple/android/music/common/views/CustomTextView;->L:Z

    .line 45
    .line 46
    iput-object p1, p0, Lcom/apple/android/music/common/views/CustomTextView;->g:Ljava/lang/CharSequence;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/CustomTextView;->i()V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_1
    new-instance v0, LI/E0;

    .line 59
    .line 60
    const/4 v1, 0x4

    .line 61
    invoke-direct {v0, p0, v1}, LI/E0;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    new-instance v1, LVe/p;

    .line 65
    .line 66
    invoke-direct {v1, v0, p0}, LVe/p;-><init>(Loi/l;Lcom/apple/android/music/common/views/CustomTextView;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p0, v1}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 70
    .line 71
    .line 72
    :goto_1
    if-eqz p2, :cond_2

    .line 73
    .line 74
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    const v0, 0x7f140523

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    new-instance v0, Ljava/lang/StringBuilder;

    .line 86
    .line 87
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string p1, " "

    .line 94
    .line 95
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p0, p1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 106
    .line 107
    .line 108
    :cond_2
    return-void
.end method

.method public static t(Landroid/content/Context;I[Landroid/graphics/fonts/FontVariationAxis;I)Landroid/graphics/fonts/Font;
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/i1;->d:Ljava/util/concurrent/ConcurrentHashMap;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, Lcom/apple/android/music/utils/h1;

    .line 8
    .line 9
    invoke-direct {v2, p0, p1}, Lcom/apple/android/music/utils/h1;-><init>(Landroid/content/Context;I)V

    .line 10
    .line 11
    .line 12
    new-instance p0, Lcom/apple/android/music/utils/g1;

    .line 13
    .line 14
    invoke-direct {p0, v2}, Lcom/apple/android/music/utils/g1;-><init>(Lcom/apple/android/music/utils/h1;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string p1, "computeIfAbsent(...)"

    .line 22
    .line 23
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast p0, Landroid/graphics/fonts/Font;

    .line 27
    .line 28
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 29
    .line 30
    const/16 v0, 0x1f

    .line 31
    .line 32
    if-lt p1, v0, :cond_0

    .line 33
    .line 34
    invoke-static {p0}, LJ3/n0;->b(Landroid/graphics/fonts/Font;)Landroid/graphics/fonts/Font$Builder;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance p1, Landroid/graphics/fonts/Font$Builder;

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/graphics/fonts/Font;->getBuffer()Ljava/nio/ByteBuffer;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-direct {p1, p0}, Landroid/graphics/fonts/Font$Builder;-><init>(Ljava/nio/ByteBuffer;)V

    .line 46
    .line 47
    .line 48
    move-object p0, p1

    .line 49
    :goto_0
    invoke-virtual {p0, p2}, Landroid/graphics/fonts/Font$Builder;->setFontVariationSettings([Landroid/graphics/fonts/FontVariationAxis;)Landroid/graphics/fonts/Font$Builder;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0, p3}, Landroid/graphics/fonts/Font$Builder;->setWeight(I)Landroid/graphics/fonts/Font$Builder;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    invoke-virtual {p0}, Landroid/graphics/fonts/Font$Builder;->build()Landroid/graphics/fonts/Font;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-string p1, "build(...)"

    .line 62
    .line 63
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-object p0
.end method

.method public static final u(IILjava/lang/String;)Landroid/graphics/Bitmap;
    .locals 5

    .line 1
    const-string v0, "data"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    if-lez v0, :cond_3

    .line 12
    .line 13
    new-instance v0, Ljava/util/EnumMap;

    .line 14
    .line 15
    const-class v2, Leh/b;

    .line 16
    .line 17
    invoke-direct {v0, v2}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    .line 18
    .line 19
    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    sget-object v2, Leh/b;->MARGIN:Leh/b;

    .line 25
    .line 26
    invoke-virtual {v0, v2, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    :try_start_0
    sget-object p1, Leh/a;->QR_CODE:Leh/a;

    .line 30
    .line 31
    invoke-static {p2, p1, p0, p0, v0}, Lhh/a;->a(Ljava/lang/String;Leh/a;IILjava/util/EnumMap;)Lfh/b;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    sget-object p2, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 36
    .line 37
    invoke-static {p0, p0, p2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const/4 p2, 0x0

    .line 42
    move v0, p2

    .line 43
    :goto_0
    if-ge v0, p0, :cond_3

    .line 44
    .line 45
    move v2, p2

    .line 46
    :goto_1
    if-ge v2, p0, :cond_2

    .line 47
    .line 48
    iget v3, p1, Lfh/b;->c:I

    .line 49
    .line 50
    mul-int/2addr v3, v2

    .line 51
    div-int/lit8 v4, v0, 0x20

    .line 52
    .line 53
    add-int/2addr v4, v3

    .line 54
    iget-object v3, p1, Lfh/b;->d:[I

    .line 55
    .line 56
    aget v3, v3, v4

    .line 57
    .line 58
    and-int/lit8 v4, v0, 0x1f

    .line 59
    .line 60
    ushr-int/2addr v3, v4

    .line 61
    const/4 v4, 0x1

    .line 62
    and-int/2addr v3, v4

    .line 63
    if-eqz v3, :cond_0

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_0
    move v4, p2

    .line 67
    :goto_2
    if-eqz v4, :cond_1

    .line 68
    .line 69
    const/high16 v3, -0x1000000

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_1
    const/4 v3, -0x1

    .line 73
    :goto_3
    invoke-virtual {v1, v0, v2, v3}, Landroid/graphics/Bitmap;->setPixel(III)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    .line 76
    add-int/lit8 v2, v2, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :catch_0
    :cond_3
    return-object v1
.end method

.method public static v(Landroid/view/View;II)Landroid/graphics/Bitmap;
    .locals 4

    .line 1
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 2
    .line 3
    invoke-static {p1, p2, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string p2, "createBitmap(...)"

    .line 8
    .line 9
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance p2, Landroid/graphics/Canvas;

    .line 13
    .line 14
    invoke-direct {p2, p1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getRight()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getBottom()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-virtual {p0, v0, v1, v2, v3}, Landroid/view/View;->layout(IIII)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 37
    .line 38
    .line 39
    return-object p1
.end method

.method public static final w(FFI)Landroid/util/Pair;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFI)",
            "Landroid/util/Pair<",
            "Landroid/util/Pair<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;",
            "Landroid/util/Pair<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;>;"
        }
    .end annotation

    .line 1
    float-to-double v0, p0

    .line 2
    const/4 v2, 0x2

    .line 3
    int-to-double v3, v2

    .line 4
    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    double-to-float v0, v0

    .line 9
    float-to-double v5, p1

    .line 10
    invoke-static {v5, v6, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 11
    .line 12
    .line 13
    move-result-wide v3

    .line 14
    double-to-float v1, v3

    .line 15
    add-float/2addr v0, v1

    .line 16
    float-to-double v0, v0

    .line 17
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    double-to-float v0, v0

    .line 22
    int-to-double v3, p2

    .line 23
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 24
    .line 25
    .line 26
    move-result-wide v3

    .line 27
    double-to-float v1, v3

    .line 28
    div-float v3, p0, v0

    .line 29
    .line 30
    float-to-double v3, v3

    .line 31
    invoke-static {v3, v4}, Ljava/lang/Math;->acos(D)D

    .line 32
    .line 33
    .line 34
    move-result-wide v3

    .line 35
    double-to-float v3, v3

    .line 36
    const/16 v4, 0x5a

    .line 37
    .line 38
    if-le p2, v4, :cond_0

    .line 39
    .line 40
    const/16 v4, 0xb4

    .line 41
    .line 42
    if-lt p2, v4, :cond_1

    .line 43
    .line 44
    :cond_0
    const/16 v4, 0x10e

    .line 45
    .line 46
    if-le p2, v4, :cond_2

    .line 47
    .line 48
    const/16 v4, 0x168

    .line 49
    .line 50
    if-ge p2, v4, :cond_2

    .line 51
    .line 52
    :cond_1
    const p2, 0x40490fdb    # (float)Math.PI

    .line 53
    .line 54
    .line 55
    sub-float/2addr p2, v1

    .line 56
    sub-float/2addr p2, v3

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    sub-float p2, v1, v3

    .line 59
    .line 60
    :goto_0
    float-to-double v3, p2

    .line 61
    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    .line 62
    .line 63
    .line 64
    move-result-wide v3

    .line 65
    double-to-float p2, v3

    .line 66
    mul-float/2addr p2, v0

    .line 67
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    int-to-float v0, v2

    .line 72
    div-float/2addr p2, v0

    .line 73
    float-to-double v1, v1

    .line 74
    invoke-static {v1, v2}, Ljava/lang/Math;->cos(D)D

    .line 75
    .line 76
    .line 77
    move-result-wide v3

    .line 78
    double-to-float v3, v3

    .line 79
    mul-float/2addr v3, p2

    .line 80
    invoke-static {v1, v2}, Ljava/lang/Math;->sin(D)D

    .line 81
    .line 82
    .line 83
    move-result-wide v1

    .line 84
    double-to-float v1, v1

    .line 85
    mul-float/2addr p2, v1

    .line 86
    new-instance v1, Landroid/util/Pair;

    .line 87
    .line 88
    div-float/2addr p0, v0

    .line 89
    add-float v2, p0, v3

    .line 90
    .line 91
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    div-float/2addr p1, v0

    .line 96
    neg-float v0, p2

    .line 97
    add-float/2addr v0, p1

    .line 98
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-direct {v1, v2, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    new-instance v0, Landroid/util/Pair;

    .line 106
    .line 107
    neg-float v2, v3

    .line 108
    add-float/2addr p0, v2

    .line 109
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    add-float/2addr p1, p2

    .line 114
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    invoke-direct {v0, p0, p1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    new-instance p0, Landroid/util/Pair;

    .line 122
    .line 123
    invoke-direct {p0, v1, v0}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    return-object p0
.end method

.method public static x()Lcom/apple/android/music/utils/K;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "android.hardware.sensor.hinge_angle"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/music/utils/K;->FOLDABLE:Lcom/apple/android/music/utils/K;

    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    invoke-static {}, Lcom/apple/android/music/utils/i1;->y()Ljava/lang/Integer;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    const/16 v1, 0x258

    .line 33
    .line 34
    if-lt v0, v1, :cond_1

    .line 35
    .line 36
    sget-object v0, Lcom/apple/android/music/utils/K;->TABLET:Lcom/apple/android/music/utils/K;

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_1
    sget-object v0, Lcom/apple/android/music/utils/K;->PHONE:Lcom/apple/android/music/utils/K;

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    sget-object v0, Lcom/apple/android/music/utils/K;->TABLET:Lcom/apple/android/music/utils/K;

    .line 43
    .line 44
    return-object v0
.end method

.method public static y()Ljava/lang/Integer;
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "display"

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    instance-of v2, v1, Landroid/hardware/display/DisplayManager;

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    check-cast v1, Landroid/hardware/display/DisplayManager;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v1, v3

    .line 22
    :goto_0
    if-eqz v1, :cond_1

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v1, v2}, Landroid/hardware/display/DisplayManager;->getDisplay(I)Landroid/view/Display;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    move-object v1, v3

    .line 31
    :goto_1
    if-eqz v1, :cond_2

    .line 32
    .line 33
    new-instance v2, Landroid/graphics/Point;

    .line 34
    .line 35
    invoke-direct {v2}, Landroid/graphics/Point;-><init>()V

    .line 36
    .line 37
    .line 38
    new-instance v3, Landroid/graphics/Point;

    .line 39
    .line 40
    invoke-direct {v3}, Landroid/graphics/Point;-><init>()V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1, v2, v3}, Landroid/view/Display;->getCurrentSizeRange(Landroid/graphics/Point;Landroid/graphics/Point;)V

    .line 44
    .line 45
    .line 46
    iget v1, v2, Landroid/graphics/Point;->x:I

    .line 47
    .line 48
    int-to-float v1, v1

    .line 49
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 58
    .line 59
    div-float/2addr v1, v0

    .line 60
    invoke-static {v1}, Lqi/a;->b(F)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    return-object v0

    .line 69
    :cond_2
    return-object v3
.end method

.method public static final z(Lcom/apple/android/music/common/views/CustomTextView;Lcom/google/android/flexbox/FlexboxLayout;)Lkotlin/Pair;
    .locals 4

    .line 1
    const-string v0, "ancestor"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v0, v0, [I

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    aget v1, v0, p0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    aget v3, v0, v2

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 19
    .line 20
    .line 21
    aget p0, v0, p0

    .line 22
    .line 23
    aget p1, v0, v2

    .line 24
    .line 25
    new-instance v0, Lkotlin/Pair;

    .line 26
    .line 27
    sub-int/2addr v1, p0

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sub-int/2addr v3, p1

    .line 33
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v0, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    return-object v0
.end method
