.class public Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lcom/maxmpz/widget/MsgBusSubscriber;


# instance fields
.field public final A:Lׅ/bx;

.field public final B:Lׅ/lc0;

.field public final C:Landroid/content/res/ColorStateList;

.field public final H:Landroid/widget/TextView;

.field public K:Lcom/maxmpz/widget/StateBus;

.field public final O:I

.field public final P:I

.field public X:Lcom/maxmpz/widget/MsgBus;

.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public f:Z

.field public final g:Landroid/content/Context;

.field public final h:Landroid/content/res/Resources;

.field public final i:Lcom/maxmpz/widget/base/DialogBehavior;

.field public final j:I

.field public final k:Ljava/lang/String;

.field public final l:Ljava/lang/String;

.field public final m:I

.field public n:I

.field public o:I

.field public final p:I

.field public q:Landroid/view/ViewTreeObserver;

.field public r:Lׅ/xo;

.field public x:Lcom/maxmpz/widget/MsgBus;

.field public y:Lcom/maxmpz/widget/StateBus;

.field public final О:I

.field public Р:Z

.field public final С:I

.field public о:Lׅ/qq;

.field public final р:I

.field public final с:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/widget/TextView;)V
    .locals 7
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ResourceType"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/bx;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    const-class v2, Lׅ/rq;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, v3, v1, v2}, Lׅ/bx;-><init>(ZILjava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A:Lׅ/bx;

    .line 15
    .line 16
    sget-object v0, Lcom/maxmpz/widget/MsgBus;->В:Lׅ/qw0;

    .line 17
    .line 18
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X:Lcom/maxmpz/widget/MsgBus;

    .line 19
    .line 20
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x:Lcom/maxmpz/widget/MsgBus;

    .line 21
    .line 22
    sget-object v0, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    .line 25
    .line 26
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    .line 27
    .line 28
    const/high16 v0, -0x80000000

    .line 29
    .line 30
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->n:I

    .line 31
    .line 32
    iput-object p3, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 33
    .line 34
    new-instance v0, Lׅ/lc0;

    .line 35
    .line 36
    new-instance v1, Lׅ/О;

    .line 37
    .line 38
    const/16 v2, 0x8

    .line 39
    .line 40
    invoke-direct {v1, v2, p0}, Lׅ/О;-><init>(ILjava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v0, v1}, Lׅ/lc0;-><init>(Lׅ/О;)V

    .line 44
    .line 45
    .line 46
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->B:Lׅ/lc0;

    .line 47
    .line 48
    sget-object v0, Lׅ/m91;->С:[I

    .line 49
    .line 50
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    const/4 v0, 0x3

    .line 55
    const v1, 0x7f0e0167

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v0, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->P:I

    .line 63
    .line 64
    const v0, 0x7f0e0166

    .line 65
    .line 66
    .line 67
    const/4 v1, 0x2

    .line 68
    invoke-virtual {p2, v1, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->р:I

    .line 73
    .line 74
    const v0, 0x7f0e0164

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, v3, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->p:I

    .line 82
    .line 83
    const v0, 0x7f0e0165

    .line 84
    .line 85
    .line 86
    const/4 v4, 0x1

    .line 87
    invoke-virtual {p2, v4, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->О:I

    .line 92
    .line 93
    const/4 v0, 0x4

    .line 94
    const v5, 0x7f0e0168

    .line 95
    .line 96
    .line 97
    invoke-virtual {p2, v0, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->O:I

    .line 102
    .line 103
    const/16 v0, 0xd

    .line 104
    .line 105
    const/4 v5, -0x1

    .line 106
    invoke-virtual {p2, v0, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    iput v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->o:I

    .line 111
    .line 112
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 113
    .line 114
    const/16 v5, 0x17

    .line 115
    .line 116
    const/4 v6, 0x5

    .line 117
    if-lt v0, v5, :cond_0

    .line 118
    .line 119
    invoke-virtual {p2, v6}, Landroid/content/res/TypedArray;->getColorStateList(I)Landroid/content/res/ColorStateList;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    goto :goto_0

    .line 124
    :cond_0
    invoke-static {v6, p1, p2}, Lׅ/iy1;->X(ILandroid/content/Context;Landroid/content/res/TypedArray;)Landroid/content/res/ColorStateList;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    :goto_0
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->C:Landroid/content/res/ColorStateList;

    .line 129
    .line 130
    const/4 p1, 0x6

    .line 131
    const/16 v0, 0x20

    .line 132
    .line 133
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->С:I

    .line 138
    .line 139
    const/4 p1, 0x7

    .line 140
    invoke-virtual {p2, p1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->c:I

    .line 145
    .line 146
    invoke-virtual {p2, v2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->с:I

    .line 151
    .line 152
    const/16 p1, 0xa

    .line 153
    .line 154
    invoke-virtual {p2, p1, v2}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->a:I

    .line 159
    .line 160
    const/16 p1, 0x9

    .line 161
    .line 162
    invoke-virtual {p2, p1, v1}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->b:I

    .line 167
    .line 168
    const/16 p1, 0xb

    .line 169
    .line 170
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 171
    .line 172
    .line 173
    move-result p1

    .line 174
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->d:I

    .line 175
    .line 176
    const/16 p1, 0xc

    .line 177
    .line 178
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 179
    .line 180
    .line 181
    move-result p1

    .line 182
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->e:I

    .line 183
    .line 184
    const/16 p1, 0xf

    .line 185
    .line 186
    invoke-virtual {p2, p1, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 187
    .line 188
    .line 189
    move-result p1

    .line 190
    iput p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->j:I

    .line 191
    .line 192
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 196
    .line 197
    .line 198
    move-result-object p1

    .line 199
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 200
    .line 201
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    iput-object p2, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    .line 206
    .line 207
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 208
    .line 209
    .line 210
    move-result-object p3

    .line 211
    iget p3, p3, Landroid/util/DisplayMetrics;->density:F

    .line 212
    .line 213
    const/high16 v0, 0x3f000000    # 0.5f

    .line 214
    .line 215
    mul-float p3, p3, v0

    .line 216
    .line 217
    add-float/2addr p3, v0

    .line 218
    float-to-int p3, p3

    .line 219
    iput p3, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->m:I

    .line 220
    .line 221
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 222
    .line 223
    .line 224
    invoke-static {p1}, Lcom/maxmpz/widget/base/DialogBehavior;->K(Landroid/content/Context;)Lcom/maxmpz/widget/base/DialogBehavior;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->i:Lcom/maxmpz/widget/base/DialogBehavior;

    .line 229
    .line 230
    if-eqz p1, :cond_1

    .line 231
    .line 232
    iput-boolean v4, p1, Lcom/maxmpz/widget/base/DialogBehavior;->h:Z

    .line 233
    .line 234
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 235
    .line 236
    const-string p3, " "

    .line 237
    .line 238
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    const v0, 0x7f080361

    .line 242
    .line 243
    .line 244
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->k:Ljava/lang/String;

    .line 256
    .line 257
    new-instance p1, Ljava/lang/StringBuilder;

    .line 258
    .line 259
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 260
    .line 261
    .line 262
    const p3, 0x7f080400

    .line 263
    .line 264
    .line 265
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object p2

    .line 269
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->l:Ljava/lang/String;

    .line 277
    .line 278
    return-void
.end method

.method public static H(Lׅ/m31;)Z
    .locals 2

    .line 1
    invoke-static {}, Lׅ/mr;->m()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lׅ/m31;->Н:Lׅ/pz0;

    .line 8
    .line 9
    iget v0, p0, Lׅ/pz0;->B:I

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    iget-boolean v0, p0, Lׅ/pz0;->х:Z

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lׅ/pz0;->В()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    iget-object p0, p0, Lׅ/x10;->F:Lׅ/zh0;

    .line 27
    .line 28
    iget-boolean p0, p0, Lׅ/hh;->А:Z

    .line 29
    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_0
    const/4 p0, 0x0

    .line 35
    return p0
.end method

.method public static x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p1, ""

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p0, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/16 v1, 0x21

    .line 18
    .line 19
    invoke-virtual {p0, p2, v0, p1, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 20
    .line 21
    .line 22
    if-eqz p3, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/text/SpannableStringBuilder;->length()I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    new-instance p2, Lׅ/m02;

    .line 29
    .line 30
    invoke-direct {p2, p3}, Lׅ/m02;-><init>(Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, p2, v0, p1, v1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 34
    .line 35
    .line 36
    :cond_1
    return-void
.end method

.method public static y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;
    .locals 1

    .line 1
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {p0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    const-string v0, "uniqName"

    .line 18
    .line 19
    invoke-virtual {p0, v0, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string p1, "device"

    .line 23
    .line 24
    invoke-virtual {p0, p1, p2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const-string p1, "profileName"

    .line 28
    .line 29
    invoke-virtual {p0, p1, p3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    return-object p0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return-object p0
.end method

.method public static К(Ljava/lang/String;)Landroid/os/Bundle;
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "open_path"

    .line 7
    .line 8
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "no_backstack"

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-virtual {v0, p0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public static у(Ljava/lang/String;Lׅ/m31;)Landroid/os/Bundle;
    .locals 2

    .line 1
    iget-object p1, p1, Lׅ/m31;->Н:Lׅ/pz0;

    .line 2
    .line 3
    iget-object v0, p1, Lׅ/pz0;->В:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 6
    .line 7
    iget v1, p1, Lׅ/pz0;->B:I

    .line 8
    .line 9
    invoke-static {v1}, Lׅ/cz0;->x(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object p1, p1, Lׅ/pz0;->А:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {p0, v0, v1, p1}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method


# virtual methods
.method public final A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 8
    .line 9
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->p:I

    .line 10
    .line 11
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {p1, p2, v0, p3}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 16
    .line 17
    .line 18
    const-string p2, "\n"

    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    const/4 p3, 0x0

    .line 17
    invoke-virtual {p0, p1, p2, p3}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final K()V
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x8

    .line 8
    .line 9
    if-ne v1, v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_2

    .line 12
    .line 13
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->о:Lׅ/qq;

    .line 18
    .line 19
    if-eqz v2, :cond_6

    .line 20
    .line 21
    iget-object v3, v2, Lׅ/qq;->B:Lׅ/bx;

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/widget/TextView;->getLayout()Landroid/text/Layout;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_6

    .line 28
    .line 29
    invoke-virtual {v3}, Lׅ/bx;->clear()V

    .line 30
    .line 31
    .line 32
    const/4 v4, 0x1

    .line 33
    iput-boolean v4, v2, Lׅ/qq;->A:Z

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    :goto_0
    iget-object v7, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A:Lׅ/bx;

    .line 38
    .line 39
    iget v8, v7, Lׅ/bx;->A:I

    .line 40
    .line 41
    if-ge v6, v8, :cond_5

    .line 42
    .line 43
    iget-object v7, v7, Lׅ/bx;->B:[Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v7, [Lׅ/rq;

    .line 46
    .line 47
    aget-object v7, v7, v6

    .line 48
    .line 49
    iget v8, v7, Lׅ/rq;->A:I

    .line 50
    .line 51
    iget-object v9, v7, Lׅ/pq;->В:Lׅ/f40;

    .line 52
    .line 53
    iget-object v10, v7, Lׅ/pq;->B:Landroid/graphics/Rect;

    .line 54
    .line 55
    invoke-virtual {v0, v8}, Landroid/text/Layout;->getLineForOffset(I)I

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    if-gez v8, :cond_1

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {v0, v8, v10}, Landroid/text/Layout;->getLineBounds(ILandroid/graphics/Rect;)I

    .line 63
    .line 64
    .line 65
    move-result v11

    .line 66
    invoke-virtual {v0, v8}, Landroid/text/Layout;->getLineAscent(I)I

    .line 67
    .line 68
    .line 69
    move-result v12

    .line 70
    invoke-virtual {v0, v8}, Landroid/text/Layout;->getLineDescent(I)I

    .line 71
    .line 72
    .line 73
    move-result v13

    .line 74
    add-int/2addr v12, v11

    .line 75
    iput v12, v10, Landroid/graphics/Rect;->top:I

    .line 76
    .line 77
    add-int/2addr v11, v13

    .line 78
    iput v11, v10, Landroid/graphics/Rect;->bottom:I

    .line 79
    .line 80
    if-nez v8, :cond_2

    .line 81
    .line 82
    invoke-virtual {v0}, Landroid/text/Layout;->getTopPadding()I

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    sub-int/2addr v12, v11

    .line 87
    iput v12, v10, Landroid/graphics/Rect;->top:I

    .line 88
    .line 89
    :cond_2
    invoke-virtual {v0}, Landroid/text/Layout;->getLineCount()I

    .line 90
    .line 91
    .line 92
    move-result v11

    .line 93
    sub-int/2addr v11, v4

    .line 94
    if-ne v8, v11, :cond_3

    .line 95
    .line 96
    iget v8, v10, Landroid/graphics/Rect;->bottom:I

    .line 97
    .line 98
    invoke-virtual {v0}, Landroid/text/Layout;->getBottomPadding()I

    .line 99
    .line 100
    .line 101
    move-result v11

    .line 102
    sub-int/2addr v8, v11

    .line 103
    iput v8, v10, Landroid/graphics/Rect;->bottom:I

    .line 104
    .line 105
    :cond_3
    iget v8, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->m:I

    .line 106
    .line 107
    add-int/2addr v8, v1

    .line 108
    invoke-virtual {v10, v5, v8}, Landroid/graphics/Rect;->offset(II)V

    .line 109
    .line 110
    .line 111
    iget-boolean v8, v7, Lׅ/rq;->х:Z

    .line 112
    .line 113
    invoke-virtual {v9}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v9, v2}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 117
    .line 118
    .line 119
    if-nez v8, :cond_4

    .line 120
    .line 121
    iget-object v8, v2, Lׅ/qq;->X:Landroid/content/res/ColorStateList;

    .line 122
    .line 123
    invoke-virtual {v9, v8}, Lׅ/dw;->setTintList(Landroid/content/res/ColorStateList;)V

    .line 124
    .line 125
    .line 126
    :cond_4
    invoke-virtual {v3, v7}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 127
    .line 128
    .line 129
    iput-boolean v4, v2, Lׅ/qq;->A:Z

    .line 130
    .line 131
    add-int/lit8 v6, v6, 0x1

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_5
    :goto_1
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 135
    .line 136
    .line 137
    iput-boolean v5, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->f:Z

    .line 138
    .line 139
    :cond_6
    :goto_2
    return-void
.end method

.method public final O(Z)V
    .locals 12

    .line 1
    const/16 v0, 0x15e

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x15e

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->B:Lׅ/lc0;

    .line 10
    .line 11
    iget-object v2, v1, Lׅ/lc0;->A:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast v2, Lׅ/pi1;

    .line 14
    .line 15
    iget-object v3, v1, Lׅ/lc0;->B:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v3, Landroid/os/Handler;

    .line 18
    .line 19
    iget-wide v4, v1, Lׅ/lc0;->А:J

    .line 20
    .line 21
    const-wide/16 v6, 0x0

    .line 22
    .line 23
    cmp-long v8, v4, v6

    .line 24
    .line 25
    if-nez v8, :cond_1

    .line 26
    .line 27
    move-wide v4, v6

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v4

    .line 33
    iget-wide v8, v1, Lׅ/lc0;->А:J

    .line 34
    .line 35
    sub-long v8, v4, v8

    .line 36
    .line 37
    sub-long v4, v6, v4

    .line 38
    .line 39
    cmp-long v10, v4, v6

    .line 40
    .line 41
    if-gez v10, :cond_2

    .line 42
    .line 43
    move-wide v4, v6

    .line 44
    :cond_2
    int-to-long v10, v0

    .line 45
    sub-long/2addr v10, v8

    .line 46
    cmp-long v0, v10, v6

    .line 47
    .line 48
    if-gez v0, :cond_3

    .line 49
    .line 50
    move-wide v10, v6

    .line 51
    :cond_3
    invoke-static {v4, v5, v10, v11}, Ljava/lang/Math;->max(JJ)J

    .line 52
    .line 53
    .line 54
    move-result-wide v4

    .line 55
    :goto_1
    int-to-long v8, p1

    .line 56
    cmp-long p1, v4, v8

    .line 57
    .line 58
    if-gez p1, :cond_4

    .line 59
    .line 60
    move-wide v4, v8

    .line 61
    :cond_4
    cmp-long p1, v4, v6

    .line 62
    .line 63
    if-gtz p1, :cond_5

    .line 64
    .line 65
    iget-object p1, v1, Lׅ/lc0;->A:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p1, Lׅ/pi1;

    .line 68
    .line 69
    invoke-virtual {v3, p1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    iput-wide v2, v1, Lׅ/lc0;->А:J

    .line 77
    .line 78
    iget-object p1, v1, Lׅ/lc0;->В:Ljava/lang/Object;

    .line 79
    .line 80
    check-cast p1, Lׅ/О;

    .line 81
    .line 82
    invoke-virtual {p1}, Lׅ/О;->invoke()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_5
    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v3, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 90
    .line 91
    .line 92
    return-void
.end method

.method public final P(Landroid/text/SpannableStringBuilder;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLׅ/m31;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    move-object/from16 v3, p5

    move-object/from16 v4, p9

    move-object/from16 v5, p12

    move-object/from16 v6, p13

    .line 1
    iget v7, v4, Lׅ/m31;->y:I

    invoke-virtual {v1}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v8

    .line 2
    const-string v9, "audio_outputs2"

    invoke-static {v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v9

    const v10, 0x7f080570

    invoke-virtual {v0, v1, v10, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 3
    iget-object v9, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v10, 0x7f0d00b5

    invoke-interface {v9, v10}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v9

    .line 4
    iget-object v10, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v11, 0x7f0d00b6

    invoke-interface {v10, v11}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v10

    .line 5
    const-string v13, "?"

    const-string v14, "profileName"

    const-string v15, "device"

    const/16 v16, 0x1

    const/16 v17, 0x0

    iget-object v12, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    const-string v11, "\n"

    move/from16 v18, v7

    if-eqz v9, :cond_3

    move-object/from16 v7, p2

    invoke-virtual {v7, v10}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    move-result-object v7

    if-eqz v7, :cond_3

    .line 6
    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_0

    .line 7
    const-string v10, "audio_output_device_opts"

    invoke-static {v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v10

    .line 8
    invoke-virtual {v10, v15, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-virtual {v10, v14, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 v10, 0x0

    .line 10
    :goto_0
    invoke-virtual {v0, v1, v9, v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 11
    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v9

    if-nez v9, :cond_1

    .line 12
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const v9, 0x7f0804b9

    .line 13
    invoke-virtual {v12, v9}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v9

    move-object/from16 p2, v9

    const/4 v10, 0x2

    .line 14
    new-array v9, v10, [Ljava/lang/Object;

    aput-object p2, v9, v17

    aput-object v3, v9, v16

    invoke-static {v6, v9}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 15
    :cond_1
    instance-of v9, v7, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    if-eqz v9, :cond_2

    .line 16
    move-object v9, v7

    check-cast v9, Lcom/maxmpz/audioplayer/output/cc/CcPluginService;

    .line 17
    const-string v9, "Direct PCM Streaming"

    invoke-static {v9}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_2

    .line 18
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 19
    invoke-virtual {v1, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 20
    :cond_2
    invoke-virtual {v7}, Lׅ/jg0;->А()I

    move-result v9

    invoke-virtual {v7}, Lׅ/jg0;->х()Z

    move-result v7

    invoke-virtual {v0, v8, v9, v7}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    goto :goto_1

    :cond_3
    const/4 v7, 0x0

    .line 21
    invoke-virtual {v0, v8, v7, v7}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    .line 22
    invoke-virtual {v1, v13}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 23
    :goto_1
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 24
    iget-object v7, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v8, 0x7f0d00b7

    invoke-interface {v7, v8}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    if-eqz v7, :cond_4

    .line 25
    invoke-virtual {v0, v1, v7, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 26
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_4
    move/from16 v7, p10

    .line 27
    invoke-virtual {v0, v7}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v1, v7, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 28
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    packed-switch v18, :pswitch_data_0

    .line 29
    iget v7, v4, Lׅ/m31;->X:I

    invoke-static {v7}, Lׅ/yn1;->К(I)I

    move-result v7

    .line 30
    invoke-static/range {v18 .. v18}, Lׅ/yn1;->К(I)I

    move-result v8

    .line 31
    invoke-static {v7, v8}, Lׅ/vp0;->Z(II)Z

    move-result v9

    if-eqz v9, :cond_5

    if-nez p8, :cond_5

    .line 32
    invoke-virtual {v0, v1, v5, v7}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V

    .line 33
    const-string v9, " \u2794 "

    invoke-virtual {v1, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 34
    :cond_5
    invoke-virtual {v0, v1, v5, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V

    .line 35
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    if-le v7, v8, :cond_6

    .line 36
    iget-object v5, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    const v7, 0x7f0d0127

    invoke-interface {v5, v7}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v5

    if-lez v5, :cond_6

    .line 37
    iget-object v7, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    const v8, 0x7f0f0041

    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v7

    .line 38
    array-length v8, v7

    if-ge v5, v8, :cond_6

    const v8, 0x7f08059f

    .line 39
    invoke-virtual {v12, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 40
    invoke-virtual {v1, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-result-object v8

    const-string v9, ": "

    invoke-virtual {v8, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 41
    aget-object v5, v7, v5

    const-string v7, "audio_resampler#dither"

    invoke-static {v7}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    invoke-virtual {v0, v1, v5, v7}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 42
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_2

    .line 43
    :pswitch_0
    invoke-static/range {v18 .. v18}, Lׅ/yn1;->К(I)I

    move-result v7

    invoke-virtual {v0, v1, v5, v7}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V

    .line 44
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 45
    const-string v5, "-"

    move-object/from16 v7, p11

    move/from16 v8, v18

    invoke-static {v8, v5, v7, v13}, Lׅ/yn1;->p(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    invoke-virtual {v0, v1, v5, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 46
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_6
    :goto_2
    const-wide/32 v7, 0x1000000

    and-long v7, p6, v7

    const-wide/16 v9, 0x0

    cmp-long v5, v7, v9

    if-eqz v5, :cond_7

    const v7, 0x7f080959

    .line 47
    invoke-virtual {v12, v7}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v7

    .line 48
    const-string v8, "audio_output_device_opts#set_codec_sr"

    invoke-static {v8, v4}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;Lׅ/m31;)Landroid/os/Bundle;

    move-result-object v4

    invoke-virtual {v0, v1, v7, v4}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 49
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_7
    const v4, 0x7f080286

    .line 50
    invoke-virtual {v12, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 51
    invoke-virtual {v0, v1, v4}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 52
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-wide/16 v7, 0x10

    and-long v7, p6, v7

    cmp-long v13, v7, v9

    if-eqz v13, :cond_8

    .line 53
    const-string v7, "ALWAYS_UNITY_GAIN"

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    goto :goto_3

    :cond_8
    const/4 v7, 0x0

    :goto_3
    const-wide/32 v18, 0x800000

    and-long v18, p6, v18

    .line 54
    const-string v8, " "

    cmp-long v13, v18, v9

    if-eqz v13, :cond_a

    if-eqz v7, :cond_9

    .line 55
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    :cond_9
    const-string v7, "FOLLOW_SR"

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_a
    if-eqz v5, :cond_c

    if-eqz v7, :cond_b

    .line 57
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    :cond_b
    const-string v5, "SET_CODEC_SR"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_c
    const-wide/16 v18, 0x20

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_e

    if-eqz v7, :cond_d

    .line 59
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    :cond_d
    const-string v5, "NO_HEADROOM_GAIN"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_e
    const-wide/16 v18, 0x40

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_10

    if-eqz v7, :cond_f

    .line 61
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    :cond_f
    const-string v5, "NO_EQU"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_10
    const-wide/16 v18, 0x80

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_12

    if-eqz v7, :cond_11

    .line 63
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    :cond_11
    const-string v5, "FLT_EXTENDED_DYN_RANGE"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_12
    const-wide/16 v18, 0x100

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_14

    if-eqz v7, :cond_13

    .line 65
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    :cond_13
    const-string v5, "PAUSE_FAST_VOLUME"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_14
    const-wide/16 v18, 0x200

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_16

    if-eqz v7, :cond_15

    .line 67
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    :cond_15
    const-string v5, "SEEK_FAST_VOLUME"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_16
    const-wide/16 v18, 0x400

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_18

    if-eqz v7, :cond_17

    .line 69
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    :cond_17
    const-string v5, "TRACK_CHANGE_FAST_VOLUME"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_18
    const-wide/16 v18, 0x8

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_1a

    if-eqz v7, :cond_19

    .line 71
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    :cond_19
    const-string v5, "RAW"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_1a
    const-wide/16 v18, 0x4

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_1c

    if-eqz v7, :cond_1b

    .line 73
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    :cond_1b
    const-string v5, "PREFER_NO_FLUSH"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_1c
    const-wide/16 v18, 0x800

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_1e

    if-eqz v7, :cond_1d

    .line 75
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    :cond_1d
    const-string v5, "NEEDS_VOLUME_PROVIDER"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_1e
    const-wide/16 v18, 0x4000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_20

    if-eqz v7, :cond_1f

    .line 77
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    :cond_1f
    const-string v5, "TRACK_PLAYBACK"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_20
    const-wide/32 v18, 0x200000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_22

    if-eqz v7, :cond_21

    .line 79
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    :cond_21
    const-string v5, "USE_STREAM3"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_22
    const-wide/32 v18, 0x100000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_24

    if-eqz v7, :cond_23

    .line 81
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    :cond_23
    const-string v5, "NO_AUDIO_FOCUS"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_24
    const-wide/32 v18, 0x8000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_26

    if-eqz v7, :cond_25

    .line 83
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    :cond_25
    const-string v5, "NEEDS_VOL_UI"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_26
    const-wide/32 v18, 0x2000000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_28

    if-eqz v7, :cond_27

    .line 85
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    :cond_27
    const-string v5, "PIPELINE64"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_28
    const-wide/32 v18, 0x8000000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_2a

    if-eqz v7, :cond_29

    .line 87
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    :cond_29
    const-string v5, "PERFECTBITPERFECT"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_2a
    const-wide/32 v18, 0x4000000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_2c

    if-eqz v7, :cond_2b

    .line 89
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    :cond_2b
    const-string v5, "DSD_REMASTER"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_2c
    const-wide/32 v18, 0x20000000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_2e

    if-eqz v7, :cond_2d

    .line 91
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    :cond_2d
    const-string v5, "PREFER_BASE_RATE"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_2e
    const-wide/32 v18, 0x10000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_30

    if-eqz v7, :cond_2f

    .line 93
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    :cond_2f
    const-string v5, "ALLOW_DSD_DOP"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_30
    const-wide/32 v18, 0x20000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_32

    if-eqz v7, :cond_31

    .line 95
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    :cond_31
    const-string v5, "PREFER_DSD_RAW"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_32
    const-wide/16 v18, 0x2

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_34

    if-eqz v7, :cond_33

    .line 97
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    :cond_33
    const-string v5, "WARMUP"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_34
    const-wide/32 v18, 0x40000000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_36

    if-eqz v7, :cond_35

    .line 99
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    :cond_35
    const-string v5, "PCM_DSD_EXTRA_WARMUP"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 v7, 0x1

    :cond_36
    const-wide/32 v18, 0x10000000

    and-long v18, p6, v18

    cmp-long v5, v18, v9

    if-eqz v5, :cond_38

    if-eqz v7, :cond_37

    .line 101
    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    :cond_37
    const-string v5, "TARGET_ALT_SR_QUIRK"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    :cond_38
    invoke-virtual {v0, v1, v4}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)V

    .line 104
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const v4, 0x7f080370

    .line 105
    invoke-virtual {v12, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v4

    .line 106
    invoke-virtual {v0, v1, v4}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 107
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v5, 0x7f0d00ba

    invoke-interface {v4, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v4

    const v5, 0x7f0801ec

    if-lez v4, :cond_39

    .line 108
    invoke-virtual {v12, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v7

    .line 109
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v4, v7}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x0

    invoke-virtual {v0, v1, v4, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_4

    :cond_39
    const/4 v8, 0x0

    .line 110
    const-string v4, "~"

    invoke-virtual {v1, v4}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 111
    :goto_4
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 112
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v7, 0x7f0d06d2

    invoke-interface {v4, v7}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v4

    if-lez v4, :cond_3b

    .line 113
    invoke-static/range {p3 .. p3}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_3a

    invoke-static {v2}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_3a

    .line 114
    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    .line 115
    const-string v8, "open_path"

    const-string v9, "audio_output_device_opts#vis_latency_ms"

    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    const-string v8, "no_backstack"

    const/4 v9, 0x1

    invoke-virtual {v7, v8, v9}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 117
    const-string v8, "uniqName"

    move-object/from16 v9, p3

    invoke-virtual {v7, v8, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    invoke-virtual {v7, v15, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 119
    invoke-virtual {v7, v14, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    :cond_3a
    move-object v7, v8

    :goto_5
    const v2, 0x7f080829

    .line 120
    invoke-virtual {v12, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    .line 121
    invoke-virtual {v12, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 122
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v4, v3}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v10, 0x2

    new-array v4, v10, [Ljava/lang/Object;

    const/16 v17, 0x0

    aput-object v2, v4, v17

    const/16 v16, 0x1

    aput-object v3, v4, v16

    .line 123
    invoke-static {v6, v4}, Lcom/maxmpz/utils/AUtils;->С(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 124
    invoke-virtual {v0, v1, v2, v7}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 125
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 126
    :cond_3b
    invoke-virtual {v1, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    return-void

    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/text/style/AbsoluteSizeSpan;

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->j:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Landroid/text/style/AbsoluteSizeSpan;-><init>(IZ)V

    .line 7
    .line 8
    .line 9
    const-string v1, "\n"

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {p1, v1, v0, v2}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 16
    .line 17
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->О:I

    .line 18
    .line 19
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {p1, p2, v0, v2}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 24
    .line 25
    .line 26
    const/16 p2, 0xa

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    const p1, 0x7f0d0092

    .line 2
    .line 3
    .line 4
    const p3, 0x7f0d0096

    .line 5
    .line 6
    .line 7
    if-eq p2, p1, :cond_1

    .line 8
    .line 9
    const p1, 0x7f0d008e

    .line 10
    .line 11
    .line 12
    if-eq p2, p1, :cond_1

    .line 13
    .line 14
    if-eq p2, p3, :cond_1

    .line 15
    .line 16
    const p1, 0x7f0d02c8

    .line 17
    .line 18
    .line 19
    if-eq p2, p1, :cond_1

    .line 20
    .line 21
    const p1, 0x7f0d04f1

    .line 22
    .line 23
    .line 24
    if-eq p2, p1, :cond_1

    .line 25
    .line 26
    const p1, 0x7f0d00f1

    .line 27
    .line 28
    .line 29
    if-ne p2, p1, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void

    .line 33
    :cond_1
    :goto_0
    if-ne p2, p3, :cond_2

    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    goto :goto_1

    .line 37
    :cond_2
    const/4 p1, 0x0

    .line 38
    :goto_1
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->O(Z)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final p()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->r:Lׅ/xo;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->q:Landroid/view/ViewTreeObserver;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->q:Landroid/view/ViewTreeObserver;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->r:Lׅ/xo;

    .line 23
    .line 24
    return-void
.end method

.method public final А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->P:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, p2, v0, p3}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final В(IIZ)Lׅ/rq;
    .locals 2

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    const p2, 0x7f02030b

    .line 4
    .line 5
    .line 6
    const/4 p3, 0x0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 18
    .line 19
    const/high16 v1, 0x41c00000    # 24.0f

    .line 20
    .line 21
    mul-float v0, v0, v1

    .line 22
    .line 23
    const/high16 v1, 0x3f000000    # 0.5f

    .line 24
    .line 25
    add-float/2addr v0, v1

    .line 26
    float-to-int v0, v0

    .line 27
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 28
    .line 29
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-static {v1, p2}, Lׅ/h0;->у(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    if-nez p2, :cond_1

    .line 38
    .line 39
    const/4 p1, 0x0

    .line 40
    return-object p1

    .line 41
    :cond_1
    if-nez p3, :cond_2

    .line 42
    .line 43
    invoke-virtual {p2}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    :cond_2
    new-instance v1, Lׅ/f40;

    .line 48
    .line 49
    invoke-direct {v1, p2, v0, v0}, Lׅ/f40;-><init>(Landroid/graphics/drawable/Drawable;II)V

    .line 50
    .line 51
    .line 52
    new-instance p2, Lׅ/rq;

    .line 53
    .line 54
    invoke-direct {p2, v1, p1, p3}, Lׅ/rq;-><init>(Lׅ/f40;IZ)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A:Lׅ/bx;

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lׅ/bx;->B(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    return-object p2
.end method

.method public final Н(I)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v4, 0x1

    .line 2
    iget-object v5, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->l:Ljava/lang/String;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->k:Ljava/lang/String;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    const-string v3, "-"

    .line 8
    .line 9
    move v0, p1

    .line 10
    invoke-static/range {v0 .. v5}, Lׅ/pl2;->О(ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final О()Landroid/text/SpannableStringBuilder;
    .locals 58

    move-object/from16 v1, p0

    .line 1
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "__NativePluginManager"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;

    .line 2
    iget-object v2, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A:Lׅ/bx;

    invoke-virtual {v2}, Lׅ/bx;->clear()V

    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    .line 4
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 5
    new-instance v2, Landroid/text/SpannableStringBuilder;

    invoke-direct {v2}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 6
    iget-object v4, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->h:Landroid/content/res/Resources;

    const v5, 0x7f0803b6

    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v14

    .line 7
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v6, 0x7f0d00a0

    invoke-interface {v5, v6}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    move-result v5

    if-eqz v5, :cond_71

    .line 8
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v6, 0x7f0d038a

    invoke-interface {v5, v6}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lׅ/m31;

    if-nez v5, :cond_0

    .line 9
    sget-object v5, Lׅ/m31;->О:Lׅ/m31;

    :cond_0
    move-object v10, v5

    .line 10
    iget-object v5, v10, Lׅ/m31;->Н:Lׅ/pz0;

    iget-boolean v6, v5, Lׅ/pz0;->х:Z

    const-string v7, "\n"

    const/4 v8, 0x0

    const/4 v9, 0x0

    if-eqz v6, :cond_2

    .line 11
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    const v11, 0x7f02028c

    invoke-virtual {v1, v6, v11, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    move-result-object v6

    if-eqz v6, :cond_1

    .line 12
    iput-boolean v9, v6, Lׅ/pq;->А:Z

    :cond_1
    const v6, 0x7f08050b

    .line 13
    invoke-virtual {v1, v2, v6, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    const v6, 0x7f080a68

    .line 14
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 15
    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 16
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 17
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 18
    :cond_2
    iget-object v6, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v11, 0x7f0d00a2

    invoke-interface {v6, v11}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lׅ/m22;

    const v11, 0x7f080126

    .line 19
    invoke-virtual {v4, v11}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v12

    .line 20
    const-string v11, " "

    invoke-static {v11, v12}, Lׅ/hw1;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    .line 21
    iget-object v8, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v9, 0x7f0d00ae

    invoke-interface {v8, v9}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v8

    .line 22
    iget-object v9, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    move-object/from16 v18, v0

    const v0, 0x7f0d00b2

    invoke-interface {v9, v0}, Lcom/maxmpz/widget/StateBus;->getLongState(I)J

    move-result-wide v19

    .line 23
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v9, 0x7f0d00bb

    invoke-interface {v0, v9}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v0

    .line 24
    const-string v9, ""

    if-eqz v0, :cond_3

    :goto_0
    move-object/from16 v21, v14

    goto :goto_1

    :cond_3
    move-object v0, v9

    goto :goto_0

    .line 25
    :goto_1
    iget-object v14, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    move-object/from16 v22, v5

    const v5, 0x7f0d00bb

    invoke-interface {v14, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v14

    .line 26
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    move/from16 v23, v14

    const v14, 0x7f0d00b6

    invoke-interface {v5, v14}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_4

    goto :goto_2

    :cond_4
    move-object v5, v9

    .line 27
    :goto_2
    iget-object v14, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    move-object/from16 v24, v15

    const v15, 0x7f0d0784

    invoke-interface {v14, v15}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v14

    .line 28
    iget-object v15, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    move-object/from16 v25, v9

    const v9, 0x7f0d0796

    invoke-interface {v15, v9}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v9

    .line 29
    iget-object v15, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    move/from16 v26, v9

    const v9, 0x7f0d04ff

    invoke-interface {v15, v9}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v15

    .line 30
    iget-object v9, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    move/from16 v27, v15

    const v15, 0x7f0d04fe

    invoke-interface {v9, v15}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v9

    const-wide/32 v28, 0x4000000

    and-long v28, v19, v28

    const-wide/16 v30, 0x0

    cmp-long v32, v28, v30

    if-eqz v32, :cond_5

    const/16 v28, 0x1

    goto :goto_3

    :cond_5
    const/16 v28, 0x0

    .line 31
    :goto_3
    iget-object v15, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    move/from16 v32, v9

    if-nez v6, :cond_6

    goto :goto_4

    :cond_6
    iget-object v9, v6, Lׅ/m22;->Y:Lׅ/rg1;

    move-object/from16 v34, v9

    .line 32
    invoke-interface/range {v34 .. v34}, Lׅ/ae1;->r()I

    move-result v9

    invoke-static {v15, v9}, Lcom/maxmpz/utils/AUtils;->E(Landroid/content/Context;I)I

    move-result v9

    if-nez v9, :cond_7

    :goto_4
    move-object/from16 v36, v0

    move/from16 v35, v8

    goto :goto_7

    :cond_7
    move/from16 v35, v8

    .line 33
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v8

    .line 34
    invoke-virtual {v6}, Lׅ/m22;->P()Z

    move-result v36

    if-eqz v36, :cond_9

    move-object/from16 v36, v0

    const/4 v0, 0x0

    .line 35
    invoke-virtual {v1, v8, v9, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    const v0, 0x7f080380

    const/4 v8, 0x0

    .line 36
    invoke-virtual {v1, v2, v0, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 37
    invoke-interface/range {v34 .. v34}, Lׅ/ae1;->E0()I

    move-result v0

    .line 38
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 39
    invoke-virtual {v1, v2, v0, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 40
    const-string v0, " - "

    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 41
    invoke-virtual {v6}, Lׅ/m22;->Х()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_8
    :goto_5
    const/16 v0, 0xa

    goto :goto_6

    :cond_9
    move-object/from16 v36, v0

    const/4 v0, 0x0

    .line 42
    invoke-virtual {v6}, Lׅ/m22;->p()Z

    move-result v16

    if-eqz v16, :cond_8

    const/4 v0, 0x0

    .line 43
    invoke-virtual {v1, v8, v9, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    const v0, 0x7f08085a

    const/4 v8, 0x0

    .line 44
    invoke-virtual {v1, v2, v0, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 45
    iget-object v0, v6, Lׅ/m22;->у:Ljava/lang/String;

    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_5

    .line 46
    :goto_6
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 47
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 48
    :goto_7
    const-string v8, "no_backstack"

    const-string v9, "open_path"

    if-nez v6, :cond_a

    move-object/from16 v38, v5

    move-object/from16 v42, v10

    move-object/from16 v41, v12

    move-object/from16 v40, v14

    move-object/from16 v39, v15

    goto/16 :goto_18

    :cond_a
    iget v0, v6, Lׅ/m22;->e:I

    move/from16 v37, v0

    .line 49
    iget v0, v6, Lׅ/m22;->I:I

    move-object/from16 v38, v5

    const/4 v5, -0x1

    if-ne v0, v5, :cond_b

    move/from16 v0, v37

    .line 50
    :cond_b
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    .line 51
    sget-object v39, Lׅ/z30;->Р:Lׅ/es2;

    invoke-virtual/range {v39 .. v39}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v39, v0

    invoke-static/range {v39 .. v39}, Lׅ/es2;->X(I)Lׅ/z30;

    move-result-object v0

    if-eqz v0, :cond_c

    .line 52
    iget v0, v0, Lׅ/z30;->A:I

    :goto_8
    move-object/from16 v40, v14

    goto :goto_9

    :cond_c
    const/4 v0, 0x0

    goto :goto_8

    .line 53
    :goto_9
    invoke-static/range {v39 .. v39}, Lׅ/es2;->X(I)Lׅ/z30;

    move-result-object v14

    if-eqz v14, :cond_d

    .line 54
    iget-boolean v14, v14, Lׅ/z30;->X:Z

    goto :goto_a

    :cond_d
    const/4 v14, 0x0

    .line 55
    :goto_a
    invoke-virtual {v1, v5, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    const v0, 0x7f080a3e

    .line 56
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 57
    iget v5, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->p:I

    invoke-static {v15, v5}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    move-result-object v5

    const/4 v14, 0x0

    invoke-static {v2, v0, v5, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    const/16 v0, 0xa

    .line 58
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 59
    invoke-static/range {v37 .. v37}, Lׅ/ww0;->k(I)Z

    move-result v0

    if-nez v0, :cond_f

    .line 60
    invoke-virtual {v6}, Lׅ/m22;->О()Z

    move-result v0

    if-nez v0, :cond_f

    iget-object v0, v6, Lׅ/m22;->у:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_f

    .line 61
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 62
    const-string v14, "__analysis"

    const/4 v5, 0x1

    invoke-virtual {v0, v14, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const v14, 0x7f020228

    .line 63
    invoke-static {v15, v14}, Lׅ/h0;->у(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    move-result-object v14

    if-eqz v14, :cond_e

    move-object/from16 v39, v14

    const v5, 0x1010036

    .line 64
    invoke-static {v15, v5}, Lcom/maxmpz/utils/AUtils;->u(Landroid/content/Context;I)I

    move-result v14

    .line 65
    invoke-virtual/range {v39 .. v39}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v5

    .line 66
    invoke-virtual {v5, v14}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 67
    new-instance v14, Landroid/text/style/ImageSpan;

    move-object/from16 v39, v15

    const/4 v15, 0x1

    invoke-direct {v14, v5, v15}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 68
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v15

    move-object/from16 v41, v12

    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v12

    move-object/from16 v42, v10

    const/4 v10, 0x0

    invoke-virtual {v5, v10, v10, v15, v12}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 69
    invoke-static {v2, v11, v14, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    const/16 v5, 0x20

    .line 70
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    goto :goto_b

    :cond_e
    move-object/from16 v42, v10

    move-object/from16 v41, v12

    move-object/from16 v39, v15

    :goto_b
    const v5, 0x7f0800b7

    .line 71
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 72
    invoke-virtual {v1, v2, v5, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    :goto_c
    const/16 v0, 0xa

    goto :goto_d

    :cond_f
    move-object/from16 v42, v10

    move-object/from16 v41, v12

    move-object/from16 v39, v15

    goto :goto_c

    .line 73
    :goto_d
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 74
    iget-object v0, v6, Lׅ/m22;->G:Ljava/lang/String;

    if-eqz v0, :cond_16

    const/4 v5, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    .line 75
    :goto_e
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v14

    if-ge v5, v14, :cond_15

    if-nez v10, :cond_11

    .line 76
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    move-result v10

    invoke-static {v10}, Ljava/lang/Character;->isUpperCase(C)Z

    move-result v10

    if-eqz v10, :cond_10

    goto :goto_f

    :cond_10
    const/4 v10, 0x0

    goto :goto_10

    :cond_11
    :goto_f
    const/4 v10, 0x1

    :goto_10
    if-nez v12, :cond_13

    .line 77
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    move-result v12

    invoke-static {v12}, Ljava/lang/Character;->isLowerCase(C)Z

    move-result v12

    if-eqz v12, :cond_12

    goto :goto_11

    :cond_12
    const/4 v12, 0x0

    goto :goto_12

    :cond_13
    :goto_11
    const/4 v12, 0x1

    :goto_12
    if-eqz v10, :cond_14

    if-eqz v12, :cond_14

    :goto_13
    const/4 v14, 0x0

    goto :goto_14

    :cond_14
    add-int/lit8 v5, v5, 0x1

    goto :goto_e

    .line 78
    :cond_15
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->В(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_13

    .line 79
    :goto_14
    invoke-virtual {v1, v2, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/16 v5, 0x20

    .line 80
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    goto :goto_15

    :cond_16
    const/16 v5, 0x20

    const/4 v14, 0x0

    :goto_15
    const v0, 0x7f0801e9

    .line 81
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 82
    iget v10, v6, Lׅ/m22;->w:I

    .line 83
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v10, v0}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 84
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 85
    invoke-virtual {v6}, Lׅ/m22;->K()I

    move-result v0

    if-lez v0, :cond_17

    add-int/lit16 v0, v0, 0x1f4

    .line 86
    div-int/lit16 v0, v0, 0x3e8

    :cond_17
    if-lez v0, :cond_19

    .line 87
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v0, 0x7f08035e

    .line 88
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 89
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v14, 0x0

    invoke-virtual {v1, v2, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_18
    :goto_16
    const/16 v0, 0xa

    goto :goto_17

    :cond_19
    const/4 v14, 0x0

    if-gez v0, :cond_18

    const v0, 0x7f080a6d

    .line 90
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 91
    invoke-virtual {v1, v2, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_16

    .line 92
    :goto_17
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 93
    iget v5, v6, Lׅ/m22;->t:I

    .line 94
    invoke-virtual {v1, v5}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v2, v5, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 95
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 96
    iget v5, v6, Lׅ/m22;->v:I

    if-lez v5, :cond_1a

    .line 97
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v2, v5, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 98
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 99
    :cond_1a
    iget-boolean v0, v6, Lׅ/m22;->L:Z

    if-eqz v0, :cond_1b

    .line 100
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 101
    const-string v5, "fade"

    invoke-virtual {v0, v9, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v15, 0x1

    .line 102
    invoke-virtual {v0, v8, v15}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const v5, 0x7f0802b6

    .line 103
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 104
    invoke-virtual {v1, v2, v5, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 105
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 106
    :cond_1b
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 107
    :goto_18
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v0

    const v5, 0x7f0801f3

    const/4 v14, 0x0

    .line 108
    invoke-virtual {v1, v2, v5, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 109
    const-string v5, "?"

    if-eqz v6, :cond_1d

    .line 110
    iget-object v10, v6, Lׅ/m22;->E:Ljava/lang/String;

    if-eqz v10, :cond_1c

    .line 111
    invoke-virtual {v1, v2, v10, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 112
    iget-object v10, v6, Lׅ/m22;->F:Ljava/lang/String;

    .line 113
    invoke-virtual {v3, v10}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    move-result-object v10

    goto :goto_1a

    .line 114
    :cond_1c
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_19

    .line 115
    :cond_1d
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :goto_19
    const/4 v10, 0x0

    :goto_1a
    if-eqz v10, :cond_1e

    .line 116
    invoke-virtual {v10}, Lׅ/jg0;->А()I

    move-result v12

    goto :goto_1b

    :cond_1e
    const/4 v12, 0x0

    :goto_1b
    if-eqz v10, :cond_1f

    .line 117
    invoke-virtual {v10}, Lׅ/jg0;->х()Z

    move-result v10

    if-eqz v10, :cond_1f

    const/4 v10, 0x1

    goto :goto_1c

    :cond_1f
    const/4 v10, 0x0

    .line 118
    :goto_1c
    invoke-virtual {v1, v0, v12, v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    .line 119
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 120
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 121
    const-string v0, "\n\n"

    const-string v12, "-"

    const-wide/32 v43, 0x8000000

    const-string v15, " \u2794 "

    if-eqz v6, :cond_27

    move-object/from16 v14, v42

    .line 122
    iget v10, v14, Lׅ/m31;->Х:I

    move-object/from16 v42, v11

    iget v11, v14, Lׅ/m31;->X:I

    move-object/from16 v45, v14

    .line 123
    iget v14, v6, Lׅ/m22;->t:I

    if-eqz v14, :cond_26

    if-eq v14, v10, :cond_26

    move/from16 v46, v14

    .line 124
    invoke-static {v10}, Ljava/lang/Math;->abs(I)I

    move-result v14

    move-object/from16 v47, v0

    .line 125
    invoke-static/range {v46 .. v46}, Ljava/lang/Math;->abs(I)I

    move-result v0

    move-object/from16 v46, v5

    .line 126
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    move/from16 v48, v11

    .line 127
    new-instance v11, Landroid/os/Bundle;

    invoke-direct {v11}, Landroid/os/Bundle;-><init>()V

    move-object/from16 v49, v12

    .line 128
    const-string v12, "audio_resampler"

    invoke-virtual {v11, v9, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v12, 0x1

    .line 129
    invoke-virtual {v11, v8, v12}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    if-le v14, v0, :cond_21

    .line 130
    rem-int/2addr v14, v0

    if-nez v14, :cond_20

    const v0, 0x7f080a25

    goto :goto_1d

    :cond_20
    const v0, 0x7f080a5c

    goto :goto_1d

    :cond_21
    const v0, 0x7f0806ba

    .line 131
    :goto_1d
    invoke-virtual {v1, v2, v0, v11}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 132
    const-string v0, "com.maxmpz.audioplayer/plugin.resampler3"

    invoke-virtual {v3, v0}, Lcom/maxmpz/audioplayer/plugin/NativePluginManager;->B(Ljava/lang/String;)Lׅ/jg0;

    move-result-object v0

    check-cast v0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;

    .line 133
    iget v11, v0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->x:I

    .line 134
    invoke-virtual/range {v18 .. v18}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    const v14, 0x7f0f006b

    invoke-virtual {v12, v14}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v12

    if-ltz v11, :cond_23

    .line 135
    array-length v14, v12

    if-ge v11, v14, :cond_23

    .line 136
    aget-object v11, v12, v11

    if-eqz v11, :cond_22

    :goto_1e
    const/4 v14, 0x0

    goto :goto_1f

    :cond_22
    move-object/from16 v11, v25

    goto :goto_1e

    :goto_1f
    invoke-virtual {v1, v2, v11, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 137
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 138
    iget v11, v0, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->K:I

    const v12, 0x7f0801e7

    .line 139
    invoke-virtual {v4, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v12

    const/16 v33, 0xa

    .line 140
    div-int/lit8 v11, v11, 0xa

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v11, v12}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v1, v2, v11, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 141
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 142
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/plugin/resampler3/Resampler3PluginService;->А()I

    move-result v0

    const/4 v11, 0x0

    invoke-virtual {v1, v5, v0, v11}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    goto :goto_20

    :cond_23
    const/4 v0, 0x0

    .line 143
    invoke-virtual {v1, v5, v0, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    .line 144
    :goto_20
    iget v0, v6, Lׅ/m22;->t:I

    .line 145
    invoke-virtual {v1, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v0

    const/4 v14, 0x0

    invoke-virtual {v1, v2, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 146
    invoke-virtual {v2, v15}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 147
    invoke-virtual {v1, v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 148
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 149
    iget v0, v6, Lׅ/m22;->v:I

    if-lez v0, :cond_24

    .line 150
    invoke-static/range {v48 .. v48}, Lׅ/yn1;->К(I)I

    move-result v5

    if-eq v0, v5, :cond_24

    .line 151
    invoke-virtual {v1, v2, v13, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->B(Landroid/text/SpannableStringBuilder;Ljava/lang/String;I)V

    .line 152
    invoke-virtual {v2, v15}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v12, v41

    move-object/from16 v10, v46

    move/from16 v0, v48

    move-object/from16 v5, v49

    .line 153
    invoke-static {v0, v5, v12, v10}, Lׅ/yn1;->p(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 154
    invoke-virtual {v1, v2, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 155
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_21

    :cond_24
    move-object/from16 v12, v41

    move-object/from16 v10, v46

    move-object/from16 v5, v49

    .line 156
    :goto_21
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_25
    move-object/from16 v0, v47

    goto :goto_22

    :cond_26
    move-object/from16 v47, v0

    move-object v10, v5

    move-object v5, v12

    move-object/from16 v12, v41

    and-long v48, v19, v43

    cmp-long v0, v48, v30

    if-nez v0, :cond_25

    const v0, 0x7f08048b

    .line 157
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v11

    .line 158
    invoke-virtual {v2, v11}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v0, v47

    .line 159
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_22

    :cond_27
    move-object v10, v5

    move-object v5, v12

    move-object/from16 v12, v41

    move-object/from16 v45, v42

    move-object/from16 v42, v11

    :goto_22
    and-long v43, v19, v43

    cmp-long v11, v43, v30

    if-nez v11, :cond_28

    move-object/from16 v18, v3

    move/from16 v41, v11

    move-object/from16 v11, v36

    move-object/from16 v14, v38

    move-object/from16 v43, v40

    move-object/from16 v40, v6

    move-object/from16 v36, v13

    move-object/from16 v38, v15

    move/from16 v15, v35

    move-object/from16 v13, v45

    goto/16 :goto_27

    .line 160
    :cond_28
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v14

    move-object/from16 v18, v3

    const v3, 0x7f020226

    move/from16 v41, v11

    const/4 v11, 0x0

    invoke-virtual {v1, v14, v3, v11}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    .line 161
    const-string v3, "audio_output_device_opts#perfect_bit_perfect"

    move-object/from16 v11, v36

    move-object/from16 v14, v38

    move-object/from16 v36, v13

    move-object/from16 v13, v40

    .line 162
    invoke-static {v3, v14, v11, v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v3

    move-object/from16 v38, v15

    const v15, 0x7f0804fa

    .line 163
    invoke-virtual {v1, v2, v15, v3}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    if-nez v28, :cond_2c

    if-eqz v6, :cond_2b

    .line 164
    iget v3, v6, Lׅ/m22;->t:I

    move/from16 v15, v35

    if-eq v3, v15, :cond_2a

    const v3, 0x7f080873

    .line 165
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 166
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const/16 v3, 0xa

    .line 167
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 168
    invoke-virtual/range {v22 .. v22}, Lׅ/pz0;->В()Ljava/lang/String;

    move-result-object v33

    invoke-static/range {v33 .. v33}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    move-result-object v3

    .line 169
    iget-object v3, v3, Lׅ/x10;->e:Lׅ/ci0;

    .line 170
    iget v3, v3, Lׅ/zf0;->А:I

    if-eqz v3, :cond_29

    const v3, 0x7f08005c

    .line 171
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v40, v6

    .line 172
    const-string v6, "audio_output_device_opts#allowed_srs"

    move-object/from16 v43, v13

    move-object/from16 v13, v45

    .line 173
    invoke-static {v6, v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;Lׅ/m31;)Landroid/os/Bundle;

    move-result-object v6

    .line 174
    invoke-virtual {v1, v2, v3, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/16 v3, 0xa

    .line 175
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    goto :goto_26

    :cond_29
    move-object/from16 v40, v6

    move-object/from16 v43, v13

    goto :goto_25

    :cond_2a
    :goto_23
    move-object/from16 v40, v6

    move-object/from16 v43, v13

    move-object/from16 v13, v45

    const v3, 0x7f08048b

    goto :goto_24

    :cond_2b
    move/from16 v15, v35

    goto :goto_23

    .line 176
    :goto_24
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 177
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 178
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_26

    :cond_2c
    move-object/from16 v40, v6

    move-object/from16 v43, v13

    move/from16 v15, v35

    :goto_25
    move-object/from16 v13, v45

    :goto_26
    const v3, 0x7f08047a

    .line 179
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 180
    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 181
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 182
    :goto_27
    const-string v0, "%)"

    const-string v3, "%.2f"

    const-string v6, ", Q: "

    move-object/from16 v35, v11

    const-string v11, "profileName"

    move-object/from16 v37, v11

    const-string v11, "device"

    move-object/from16 v44, v11

    const-string v11, "uniqName"

    move-object/from16 v45, v11

    const-string v11, ", "

    move-object/from16 v46, v14

    const-string v14, " ("

    if-eqz v41, :cond_2d

    move-object/from16 v49, v8

    move-object/from16 v48, v11

    move-object/from16 v34, v12

    move v11, v15

    move/from16 v25, v26

    move-object/from16 v3, v35

    move-object/from16 v0, v37

    move-object/from16 v15, v39

    move-object/from16 v10, v43

    move-object/from16 v6, v45

    move-object/from16 v12, v46

    move-object/from16 v35, v14

    move-object/from16 v37, v24

    move-object/from16 v14, v44

    goto/16 :goto_37

    :cond_2d
    move-object/from16 v48, v11

    .line 183
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v11

    move-object/from16 v49, v8

    const v8, 0x7f020273

    move-object/from16 v50, v9

    const/4 v9, 0x0

    invoke-virtual {v1, v11, v8, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    const v8, 0x7f08022b

    const/4 v9, 0x0

    .line 184
    invoke-virtual {v1, v2, v8, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 185
    invoke-virtual {v1, v15}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v2, v8, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 186
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const-wide/32 v8, 0x800000

    and-long v8, v19, v8

    cmp-long v11, v8, v30

    if-eqz v11, :cond_2e

    const v8, 0x7f08028e

    .line 187
    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 188
    const-string v9, "audio_output_device_opts#follow_sr"

    invoke-static {v9, v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;Lׅ/m31;)Landroid/os/Bundle;

    move-result-object v9

    invoke-virtual {v1, v2, v8, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 189
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 190
    :cond_2e
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v8

    const/4 v9, 0x3

    move/from16 v11, v26

    if-ne v11, v9, :cond_2f

    .line 191
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v26, v15

    const/4 v15, 0x4

    move-object/from16 v51, v0

    move-object/from16 v0, v25

    invoke-static {v15, v5, v0, v10}, Lׅ/yn1;->p(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v15, "/"

    .line 192
    invoke-static {v9, v0, v15}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v9, 0x0

    .line 193
    invoke-virtual {v1, v2, v0, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_28

    :cond_2f
    move-object/from16 v51, v0

    move/from16 v26, v15

    const/4 v9, 0x0

    .line 194
    :goto_28
    invoke-static {v11, v5, v12, v10}, Lׅ/yn1;->p(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 195
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v0

    const-string v5, "audio_output_device_opts#pipeline64"

    invoke-static {v5, v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;Lׅ/m31;)Landroid/os/Bundle;

    move-result-object v5

    .line 196
    new-instance v9, Lׅ/m02;

    invoke-direct {v9, v5}, Lׅ/m02;-><init>(Landroid/os/Bundle;)V

    const/16 v5, 0x21

    .line 197
    invoke-virtual {v2, v9, v8, v0, v5}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    const/16 v0, 0xa

    .line 198
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    const v0, 0x7f080254

    .line 199
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 200
    invoke-virtual {v1, v2, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 201
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    sget-object v5, Lcom/maxmpz/widget/StateBus;->А:Lׅ/rw0;

    if-eq v0, v5, :cond_39

    const v5, 0x7f0d047b

    .line 202
    invoke-interface {v0, v5}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    move-result v0

    if-eqz v0, :cond_30

    const v5, 0x7f0804e2

    goto :goto_29

    :cond_30
    const v5, 0x7f0802c6

    .line 203
    :goto_29
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    const v8, 0x7f0805c3

    .line 204
    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 205
    invoke-virtual {v2, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-result-object v8

    const-string v9, ": "

    invoke-virtual {v8, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    if-eqz v0, :cond_31

    const v8, 0x7f010989

    :goto_2a
    const v9, 0x1010036

    goto :goto_2b

    :cond_31
    const v8, 0x7f010988

    goto :goto_2a

    .line 206
    :goto_2b
    filled-new-array {v9, v8}, [I

    move-result-object v8

    move-object/from16 v15, v39

    invoke-virtual {v15, v8}, Landroid/content/Context;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v8

    const/high16 v9, -0x1000000

    const/4 v10, 0x0

    .line 207
    invoke-virtual {v8, v10, v9}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result v9

    const/4 v10, 0x1

    .line 208
    invoke-virtual {v8, v10}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v25

    .line 209
    invoke-virtual {v8}, Landroid/content/res/TypedArray;->recycle()V

    if-nez v25, :cond_32

    move/from16 v25, v0

    move-object/from16 v34, v12

    move-object/from16 v0, v42

    goto :goto_2c

    .line 210
    :cond_32
    invoke-virtual/range {v25 .. v25}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v8

    .line 211
    invoke-virtual {v8, v9}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 212
    new-instance v9, Landroid/text/style/ImageSpan;

    const/4 v10, 0x0

    invoke-direct {v9, v8, v10}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;I)V

    move/from16 v25, v0

    .line 213
    invoke-virtual {v8}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v0

    move-object/from16 v34, v12

    invoke-virtual {v8}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v12

    invoke-virtual {v8, v10, v10, v0, v12}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    move-object/from16 v0, v42

    const/4 v8, 0x0

    .line 214
    invoke-static {v2, v0, v9, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 215
    :goto_2c
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    const-string v8, "audio_equ#equ_type"

    invoke-static {v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v8

    invoke-virtual {v1, v2, v5, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 216
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    const v8, 0x7f0d0128

    invoke-interface {v5, v8}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v5

    if-nez v25, :cond_33

    .line 217
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_2d

    .line 218
    :cond_33
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :goto_2d
    if-eqz v5, :cond_36

    const/16 v8, 0xa

    .line 219
    invoke-virtual {v5, v8}, Ljava/lang/String;->indexOf(I)I

    move-result v9

    if-lez v9, :cond_35

    const/4 v10, 0x0

    .line 220
    invoke-virtual {v5, v10, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    if-eqz v25, :cond_34

    const/4 v10, 0x0

    goto :goto_2e

    :cond_34
    const-string v10, "peq_equ_bands"

    invoke-static {v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v10

    :goto_2e
    invoke-virtual {v1, v2, v8, v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 221
    invoke-virtual {v5, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    invoke-virtual {v1, v2, v5, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_2f

    :cond_35
    const/4 v8, 0x0

    .line 222
    invoke-virtual {v1, v2, v5, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 223
    :goto_2f
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_36
    const v5, 0x7f080a36

    .line 224
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 225
    invoke-virtual {v1, v2, v5}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 226
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    const v8, 0x7f0d0484

    invoke-interface {v5, v8}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Lcom/maxmpz/dsp/data/Band;

    if-eqz v5, :cond_37

    .line 227
    array-length v8, v5

    const/4 v9, 0x2

    if-lt v8, v9, :cond_37

    const/16 v17, 0x0

    aget-object v8, v5, v17

    .line 228
    iget-boolean v8, v8, Lcom/maxmpz/dsp/data/Band;->y:Z

    if-eqz v8, :cond_37

    .line 229
    new-instance v8, Ljava/util/Formatter;

    new-instance v10, Ljava/lang/StringBuilder;

    const/16 v12, 0x80

    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-direct {v8, v10}, Ljava/util/Formatter;-><init>(Ljava/lang/Appendable;)V

    .line 230
    :try_start_0
    aget-object v10, v5, v17

    const v12, 0x7f08011d

    .line 231
    invoke-virtual {v4, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v12

    .line 232
    const-string v25, "peq_equ_tone#_bassFreq"

    invoke-static/range {v25 .. v25}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v9

    invoke-virtual {v1, v2, v12, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 233
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 234
    sget-object v9, Lcom/maxmpz/dsp/data/Band;->H:Lׅ/gq;

    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v12

    move-object/from16 v25, v5

    invoke-virtual {v10}, Lcom/maxmpz/dsp/data/Band;->B()I

    move-result v5

    move-object/from16 v42, v0

    int-to-double v0, v5

    invoke-virtual {v9, v12, v0, v1}, Lׅ/gq;->H(Landroid/content/res/Resources;D)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 235
    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-result-object v0

    invoke-virtual {v10}, Lcom/maxmpz/dsp/data/Band;->А()F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const/4 v5, 0x1

    new-array v12, v5, [Ljava/lang/Object;

    const/16 v17, 0x0

    aput-object v1, v12, v17

    invoke-virtual {v8, v3, v12}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 236
    invoke-virtual {v8}, Ljava/util/Formatter;->out()Ljava/lang/Appendable;

    move-result-object v0

    check-cast v0, Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 237
    invoke-virtual {v2, v14}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 238
    iget v0, v10, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 239
    invoke-static {v0}, Lcom/maxmpz/utils/Utils;->А(F)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v0, v51

    .line 240
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 241
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const/16 v29, 0x1

    .line 242
    aget-object v1, v25, v29

    const v5, 0x7f080a42

    .line 243
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 244
    const-string v10, "peq_equ_tone#_trebleFreq"

    invoke-static {v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v10

    move-object/from16 v12, p0

    invoke-virtual {v12, v2, v5, v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    move-object/from16 v5, v42

    .line 245
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 246
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v10

    move/from16 v25, v11

    invoke-virtual {v1}, Lcom/maxmpz/dsp/data/Band;->B()I

    move-result v11

    int-to-double v11, v11

    invoke-virtual {v9, v10, v11, v12}, Lׅ/gq;->H(Landroid/content/res/Resources;D)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2, v9}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 247
    invoke-virtual {v2, v6}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-result-object v6

    invoke-virtual {v1}, Lcom/maxmpz/dsp/data/Band;->А()F

    move-result v9

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    const/4 v10, 0x1

    new-array v11, v10, [Ljava/lang/Object;

    const/16 v17, 0x0

    aput-object v9, v11, v17

    invoke-virtual {v8, v3, v11}, Ljava/util/Formatter;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/Formatter;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/Formatter;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 248
    invoke-virtual {v8}, Ljava/util/Formatter;->out()Ljava/lang/Appendable;

    move-result-object v3

    check-cast v3, Ljava/lang/StringBuilder;

    const/4 v10, 0x0

    invoke-virtual {v3, v10}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 249
    invoke-virtual {v2, v14}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 250
    iget v1, v1, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 251
    invoke-static {v1}, Lcom/maxmpz/utils/Utils;->А(F)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 252
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 253
    invoke-virtual {v8}, Ljava/util/Formatter;->close()V

    goto :goto_31

    :catchall_0
    move-exception v0

    move-object v1, v0

    .line 254
    :try_start_1
    invoke-virtual {v8}, Ljava/util/Formatter;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_30

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_30
    throw v1

    :cond_37
    move-object v5, v0

    move/from16 v25, v11

    const v0, 0x7f080a3a

    .line 255
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 256
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 257
    :goto_31
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v1, p0

    .line 258
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    const v3, 0x7f0d0118

    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v0

    .line 259
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_3a

    const v3, 0x7f080846

    .line 260
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 261
    invoke-virtual {v1, v2, v3}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    const/4 v8, 0x0

    .line 262
    invoke-virtual {v1, v2, v0, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 263
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    const v3, 0x7f0d0429

    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v0

    const/16 v6, 0xff

    if-eq v0, v6, :cond_38

    .line 264
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 265
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v0

    invoke-static {v15, v0}, Lׅ/f11;->у(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    .line 266
    invoke-virtual {v1, v2, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)V

    .line 267
    iget-object v0, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    const v3, 0x7f0d042a

    invoke-interface {v0, v3}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v0

    .line 268
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_38

    .line 269
    invoke-virtual {v1, v2, v5}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)V

    .line 270
    invoke-virtual {v1, v2, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)V

    .line 271
    :cond_38
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_32

    :cond_39
    move/from16 v25, v11

    move-object/from16 v34, v12

    move-object/from16 v15, v39

    :cond_3a
    :goto_32
    const v0, 0x7f080593

    .line 272
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 273
    invoke-virtual {v1, v2, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    move-object/from16 v0, v24

    const/4 v10, 0x0

    .line 274
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 275
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f0f0036

    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v3

    .line 276
    sget-object v5, Lׅ/p20;->P:Lׅ/pt1;

    .line 277
    iget v5, v5, Lׅ/zf0;->А:I

    if-ltz v5, :cond_3b

    .line 278
    array-length v6, v3

    if-ge v5, v6, :cond_3b

    .line 279
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 280
    const-string v8, "fade#crossfade_auto_advance"

    move-object/from16 v9, v50

    invoke-virtual {v6, v9, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v8, v49

    const/4 v10, 0x1

    .line 281
    invoke-virtual {v6, v8, v10}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 282
    aget-object v3, v3, v5

    invoke-virtual {v1, v2, v3, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_33

    :cond_3b
    move-object/from16 v8, v49

    move-object/from16 v9, v50

    .line 283
    :goto_33
    const-string v3, " / "

    invoke-virtual {v2, v3}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const/4 v10, 0x0

    .line 284
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 285
    invoke-virtual {v15}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    const v5, 0x7f0f0044

    invoke-virtual {v3, v5}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    move-result-object v3

    .line 286
    sget-object v5, Lׅ/p20;->p:Lׅ/pt1;

    .line 287
    iget v5, v5, Lׅ/zf0;->А:I

    if-ltz v5, :cond_3c

    .line 288
    array-length v6, v3

    if-ge v5, v6, :cond_3c

    .line 289
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 290
    const-string v10, "fade#fade_manual_advance"

    invoke-virtual {v6, v9, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v10, 0x1

    .line 291
    invoke-virtual {v6, v8, v10}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 292
    aget-object v3, v3, v5

    invoke-virtual {v1, v2, v3, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 293
    :cond_3c
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 294
    iget-object v3, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v5, 0x7f0d00af

    invoke-interface {v3, v5}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v3

    const v5, 0x7f080137

    .line 295
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 296
    invoke-virtual {v1, v2, v5}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 297
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v6, 0x7f0d00b0

    invoke-interface {v5, v6}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v5

    .line 298
    iget-object v6, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v10, 0x7f0d00b1

    invoke-interface {v6, v10}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v6

    int-to-float v10, v5

    move/from16 v11, v26

    int-to-float v12, v11

    div-float/2addr v10, v12

    const/high16 v12, 0x447a0000    # 1000.0f

    mul-float v10, v10, v12

    const/high16 v12, 0x3f000000    # 0.5f

    add-float/2addr v10, v12

    float-to-int v10, v10

    const/4 v12, 0x0

    .line 299
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 300
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "x ("

    .line 301
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v6, 0x7f0801ec

    .line 302
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v12

    .line 303
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v10, v12}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v10, v48

    .line 304
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v12, 0x7f0801e8

    .line 305
    invoke-virtual {v4, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v12

    .line 306
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5, v12}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, ")"

    .line 307
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 308
    invoke-static/range {v46 .. v46}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3d

    invoke-static/range {v35 .. v35}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_3d

    .line 309
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 310
    const-string v12, "audio_output_device_opts#buffer_size"

    invoke-virtual {v5, v9, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v12, 0x1

    .line 311
    invoke-virtual {v5, v8, v12}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    move-object/from16 v6, v45

    move-object/from16 v12, v46

    .line 312
    invoke-virtual {v5, v6, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move/from16 v26, v3

    move-object/from16 v3, v35

    move-object/from16 v35, v14

    move-object/from16 v14, v44

    .line 313
    invoke-virtual {v5, v14, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v48, v37

    move-object/from16 v37, v0

    move-object/from16 v0, v48

    move-object/from16 v48, v10

    move-object/from16 v10, v43

    .line 314
    invoke-virtual {v5, v0, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :goto_34
    move-object/from16 v49, v8

    goto :goto_35

    :cond_3d
    move-object/from16 v6, v37

    move-object/from16 v37, v0

    move-object v0, v6

    move/from16 v26, v3

    move-object/from16 v48, v10

    move-object/from16 v3, v35

    move-object/from16 v10, v43

    move-object/from16 v6, v45

    move-object/from16 v12, v46

    move-object/from16 v35, v14

    move-object/from16 v14, v44

    const/4 v5, 0x0

    goto :goto_34

    .line 315
    :goto_35
    invoke-virtual/range {v37 .. v37}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v1, v2, v8, v5}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/16 v8, 0xa

    .line 316
    invoke-virtual {v2, v8}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    const v5, 0x7f080370

    .line 317
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 318
    invoke-virtual {v1, v2, v5}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    if-lez v26, :cond_3e

    const v5, 0x7f0801ec

    .line 319
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 320
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v8, v5}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    invoke-virtual {v1, v2, v5, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_36

    .line 321
    :cond_3e
    const-string v5, "~"

    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 322
    :goto_36
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 323
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :goto_37
    if-eqz v28, :cond_43

    const/high16 v24, 0x42c80000    # 100.0f

    .line 324
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    .line 325
    const-string v8, "audio_output_device_opts#dsd_remaster"

    invoke-static {v8, v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;Lׅ/m31;)Landroid/os/Bundle;

    move-result-object v8

    move-object/from16 v50, v9

    const v9, 0x7f080223

    invoke-virtual {v1, v2, v9, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    const v8, 0x7f0202d6

    const/4 v9, 0x0

    .line 326
    invoke-virtual {v1, v5, v8, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    packed-switch v25, :pswitch_data_0

    packed-switch v32, :pswitch_data_1

    goto :goto_38

    :pswitch_0
    const/4 v5, 0x1

    goto :goto_39

    :goto_38
    :pswitch_1
    const/4 v5, 0x0

    :goto_39
    if-eqz v5, :cond_3f

    move/from16 v8, v25

    .line 327
    invoke-static {v15, v8}, Lׅ/vp0;->r(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    .line 328
    invoke-virtual {v1, v2, v8, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    move-object/from16 v8, v38

    .line 329
    invoke-virtual {v2, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move/from16 v25, v5

    move/from16 v5, v32

    .line 330
    invoke-static {v15, v5}, Lׅ/vp0;->r(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v5

    .line 331
    invoke-virtual {v1, v2, v5, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 332
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 333
    invoke-virtual {v1, v11}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v2, v5, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 334
    invoke-virtual {v2, v8}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :goto_3a
    move/from16 v5, v27

    goto :goto_3b

    :cond_3f
    move/from16 v25, v5

    move-object/from16 v8, v38

    goto :goto_3a

    .line 335
    :goto_3b
    invoke-virtual {v1, v5}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v9

    const-string v11, "audio_output_device_opts#dsd_remaster_sample_rate"

    .line 336
    invoke-static {v11, v12, v3, v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v11

    .line 337
    invoke-virtual {v1, v2, v9, v11}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 338
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    if-eqz v25, :cond_40

    .line 339
    invoke-virtual/range {v22 .. v22}, Lׅ/pz0;->В()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lׅ/z10;->e(Ljava/lang/String;)Lׅ/x10;

    move-result-object v9

    .line 340
    iget-object v9, v9, Lׅ/x10;->G:Lׅ/ci0;

    .line 341
    iget v9, v9, Lׅ/zf0;->А:I

    goto :goto_3c

    :cond_40
    const/4 v9, 0x0

    :goto_3c
    if-eqz v9, :cond_41

    const v11, 0x7f080225

    .line 342
    invoke-virtual {v4, v11}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v11

    .line 343
    invoke-virtual {v1, v2, v11}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    move/from16 v27, v5

    const v11, 0x7f0801ea

    .line 344
    invoke-virtual {v4, v11}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    int-to-float v9, v9

    div-float v9, v9, v24

    .line 345
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v9

    invoke-static {v9, v5}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v9, "audio_output_device_opts#dsd_remaster_gain_mb"

    .line 346
    invoke-static {v9, v12, v3, v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v9

    .line 347
    invoke-virtual {v1, v2, v5, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 348
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_3d

    :cond_41
    move/from16 v27, v5

    :goto_3d
    if-nez v25, :cond_42

    const v5, 0x7f08048a

    .line 349
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    .line 350
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 351
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 352
    :cond_42
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_3e

    :cond_43
    move-object/from16 v50, v9

    move-object/from16 v8, v38

    const/high16 v24, 0x42c80000    # 100.0f

    .line 353
    :goto_3e
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v9, 0x7f0d079c

    invoke-interface {v5, v9}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v11

    .line 354
    invoke-static {v12}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_44

    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_44

    .line 355
    const-string v5, "audio_output_device_opts"

    invoke-static {v5}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v5

    .line 356
    invoke-virtual {v5, v6, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 357
    invoke-virtual {v5, v14, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 358
    invoke-virtual {v5, v0, v10}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object v0, v5

    goto :goto_3f

    :cond_44
    const/4 v0, 0x0

    .line 359
    :goto_3f
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    move-object/from16 v38, v8

    .line 360
    iget-wide v8, v13, Lׅ/m31;->р:J

    iget-object v6, v13, Lׅ/m31;->Р:Lׅ/w82;

    const-wide/32 v42, 0x40000

    and-long v8, v8, v42

    cmp-long v14, v8, v30

    if-eqz v14, :cond_45

    .line 361
    const-string v8, "audio_output_device_opts#volume_type"

    invoke-static {v8, v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;Lׅ/m31;)Landroid/os/Bundle;

    move-result-object v8

    goto :goto_40

    :cond_45
    const/4 v8, 0x0

    :goto_40
    const v9, 0x7f080a7d

    .line 362
    invoke-virtual {v1, v2, v9, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    const v8, 0x7f020190

    const/4 v9, 0x0

    .line 363
    invoke-virtual {v1, v5, v8, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    .line 364
    iget v5, v6, Lׅ/w82;->X:I

    .line 365
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    .line 366
    invoke-virtual {v1, v2, v5, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 367
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 368
    sget-object v5, Lׅ/w82;->О:Lׅ/w82;

    if-ne v6, v5, :cond_46

    .line 369
    iget-object v5, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    const v6, 0x7f0d012a

    invoke-interface {v5, v6}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v5

    if-lez v5, :cond_46

    .line 370
    new-instance v6, Landroid/os/Bundle;

    invoke-direct {v6}, Landroid/os/Bundle;-><init>()V

    .line 371
    const-string v8, "audio_tweaks"

    move-object/from16 v9, v50

    invoke-virtual {v6, v9, v8}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v8, v49

    const/4 v14, 0x1

    .line 372
    invoke-virtual {v6, v8, v14}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    const/16 v29, 0x1

    const v14, 0x7f0807fb

    .line 373
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v14

    add-int/lit8 v5, v5, -0x1

    .line 374
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v5, v14}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 375
    invoke-virtual {v1, v2, v5, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 376
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_41

    :cond_46
    move-object/from16 v8, v49

    move-object/from16 v9, v50

    :goto_41
    if-nez v41, :cond_5b

    move-object/from16 v5, v37

    const/4 v6, 0x0

    .line 377
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 378
    const-string v6, "audio_dvc#dvc_enabled"

    invoke-static {v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v6

    const-wide/16 v41, 0x80

    and-long v41, v19, v41

    const-wide/16 v43, 0x10

    cmp-long v14, v41, v30

    if-eqz v14, :cond_47

    .line 379
    const-string v14, "Float32 DVC"

    invoke-virtual {v1, v2, v14, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    move-object/from16 v49, v8

    goto/16 :goto_42

    :cond_47
    and-long v41, v19, v43

    .line 380
    const-string v14, "audio_output_device_opts#shizuku_absvol"

    cmp-long v25, v41, v30

    if-eqz v25, :cond_49

    move-object/from16 v49, v8

    .line 381
    const-string v8, "DVC"

    invoke-virtual {v1, v2, v8, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 382
    iget-object v6, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    const v8, 0x7f0d058e

    invoke-interface {v6, v8}, Lcom/maxmpz/widget/StateBus;->getBooleanState(I)Z

    move-result v6

    if-eqz v6, :cond_48

    .line 383
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const v6, 0x7f08058d

    .line 384
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 385
    const-string v8, "audio_dvc#compensate_dvc_vol"

    invoke-static {v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v8

    invoke-virtual {v1, v2, v6, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 386
    :cond_48
    invoke-static {v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H(Lׅ/m31;)Z

    move-result v6

    if-eqz v6, :cond_4c

    .line 387
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const v6, 0x7f080964

    .line 388
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 389
    invoke-static {v14, v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;Lׅ/m31;)Landroid/os/Bundle;

    move-result-object v8

    .line 390
    invoke-virtual {v1, v2, v6, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_42

    :cond_49
    move-object/from16 v49, v8

    move-object/from16 v8, v22

    .line 391
    iget v8, v8, Lׅ/pz0;->y:I

    const/16 v29, 0x1

    and-int/lit8 v8, v8, 0x1

    if-eqz v8, :cond_4a

    const v6, 0x7f080645

    .line 392
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 393
    const-string v8, "audio_dvc#no_dvc_bt_absvol"

    invoke-static {v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v8

    invoke-virtual {v1, v2, v6, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 394
    invoke-static {v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H(Lׅ/m31;)Z

    move-result v6

    if-eqz v6, :cond_4c

    .line 395
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 396
    invoke-static {v15}, Lׅ/th;->h(Landroid/content/Context;)I

    move-result v6

    invoke-static {v15, v6}, Lׅ/th;->i(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v6

    .line 397
    invoke-static {v14, v13}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->у(Ljava/lang/String;Lׅ/m31;)Landroid/os/Bundle;

    move-result-object v8

    .line 398
    invoke-virtual {v1, v2, v6, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_42

    .line 399
    :cond_4a
    sget-object v8, Lׅ/p20;->H:Lׅ/mt1;

    .line 400
    iget-boolean v8, v8, Lׅ/hh;->А:Z

    if-eqz v8, :cond_4b

    .line 401
    const-string v6, "audio_output_device_opts#no_dvc"

    invoke-static {v6, v12, v3, v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v6

    :cond_4b
    const v8, 0x7f080665

    .line 402
    invoke-virtual {v4, v8}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 403
    invoke-virtual {v1, v2, v8, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 404
    :cond_4c
    :goto_42
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    const-wide/16 v41, 0x20

    and-long v41, v19, v41

    cmp-long v6, v41, v30

    if-nez v6, :cond_4d

    and-long v41, v19, v43

    cmp-long v6, v41, v30

    if-nez v6, :cond_4d

    const v6, 0x7f0805e1

    .line 405
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 406
    invoke-virtual {v1, v2, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    const v6, 0x7f0801ea

    .line 407
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 408
    sget-object v6, Lׅ/p20;->с:Lׅ/pt1;

    .line 409
    iget v6, v6, Lׅ/zf0;->А:I

    int-to-float v6, v6

    div-float v6, v6, v24

    .line 410
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-static {v6, v8}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v8, "audio_dvc#no_dvc_gain_mb"

    .line 411
    invoke-static {v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v8

    .line 412
    invoke-virtual {v1, v2, v6, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 413
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_4d
    const v6, 0x7f080533

    .line 414
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 415
    invoke-virtual {v1, v2, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    const v6, 0x7f0801ea

    .line 416
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 417
    iget-object v6, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->y:Lcom/maxmpz/widget/StateBus;

    const v14, 0x7f0d0426

    invoke-interface {v6, v14}, Lcom/maxmpz/widget/StateBus;->getFloatState(I)F

    move-result v6

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-static {v6, v8}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v8, 0x0

    invoke-virtual {v1, v2, v6, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 418
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    if-eqz v40, :cond_5a

    move-object/from16 v6, v40

    .line 419
    iget v8, v6, Lׅ/m22;->t:I

    if-eqz v8, :cond_5a

    .line 420
    sget-object v8, Lcom/maxmpz/audioplayer/processing/Pipeline2;->k:Lcom/maxmpz/audioplayer/processing/Pipeline2$Companion;

    invoke-virtual {v8, v6}, Lcom/maxmpz/audioplayer/processing/Pipeline2$Companion;->В(Lׅ/m22;)I

    move-result v6

    ushr-int/lit8 v8, v6, 0x10

    and-int/lit8 v14, v8, 0x1

    if-nez v14, :cond_4e

    goto/16 :goto_47

    :cond_4e
    move-object/from16 v22, v3

    const v14, 0x7f0801ea

    .line 421
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    shl-int/lit8 v6, v6, 0x10

    shr-int/lit8 v6, v6, 0x10

    int-to-float v6, v6

    div-float v6, v6, v24

    .line 422
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    invoke-static {v6, v3}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const v6, 0x7f0806b6

    .line 423
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 424
    invoke-virtual {v1, v2, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 425
    const-string v6, "rg"

    invoke-static {v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v6

    invoke-virtual {v1, v2, v3, v6}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/4 v6, 0x0

    .line 426
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->setLength(I)V

    and-int/lit8 v6, v8, 0x2

    if-eqz v6, :cond_4f

    const v6, 0x7f0806d6

    .line 427
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 428
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_43

    :cond_4f
    and-int/lit8 v6, v8, 0x8

    if-eqz v6, :cond_50

    const v6, 0x7f0808ab

    .line 429
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 430
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_43

    :cond_50
    and-int/lit8 v6, v8, 0x4

    if-eqz v6, :cond_51

    const v6, 0x7f0806d7

    .line 431
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 432
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_43

    :cond_51
    and-int/lit8 v6, v8, 0x10

    if-eqz v6, :cond_52

    const v6, 0x7f0808ac

    .line 433
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 434
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_43

    :cond_52
    and-int/lit8 v6, v8, 0x20

    if-eqz v6, :cond_53

    const v6, 0x7f0808ad

    .line 435
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 436
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_53
    :goto_43
    and-int/lit8 v6, v8, 0x40

    if-eqz v6, :cond_55

    .line 437
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->length()I

    move-result v6

    if-lez v6, :cond_54

    move-object/from16 v6, v48

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_44

    :cond_54
    move-object/from16 v6, v48

    :goto_44
    const v14, 0x7f0808ae

    .line 438
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v14

    .line 439
    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_45

    :cond_55
    move-object/from16 v6, v48

    :goto_45
    and-int/lit16 v14, v8, 0x80

    if-eqz v14, :cond_57

    .line 440
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->length()I

    move-result v14

    if-lez v14, :cond_56

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_56
    const v6, 0x7f0808aa

    .line 441
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v6

    .line 442
    invoke-static {v3, v6}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 443
    :cond_57
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->length()I

    move-result v3

    if-lez v3, :cond_58

    move-object/from16 v3, v35

    const/4 v6, 0x0

    .line 444
    invoke-virtual {v5, v6, v3}, Ljava/lang/StringBuilder;->insert(ILjava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const/16 v14, 0x29

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 445
    invoke-virtual {v1, v2, v5}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Х(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)V

    goto :goto_46

    :cond_58
    const/4 v6, 0x0

    .line 446
    :goto_46
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    and-int/lit8 v3, v8, 0x6

    if-eqz v3, :cond_59

    const v3, 0x7f0806d5

    .line 447
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 448
    invoke-virtual {v1, v2, v3}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    const v14, 0x7f0801ea

    .line 449
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 450
    sget-object v4, Lׅ/p20;->s:Lׅ/pt1;

    .line 451
    iget v4, v4, Lׅ/zf0;->А:I

    int-to-float v4, v4

    div-float v4, v4, v24

    .line 452
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v4, v3}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "rg#rg_preamp_mb"

    .line 453
    invoke-static {v4}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v4

    .line 454
    invoke-virtual {v1, v2, v3, v4}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 455
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_49

    :cond_59
    and-int/lit8 v3, v8, 0x10

    if-eqz v3, :cond_5c

    const v3, 0x7f0806d4

    .line 456
    invoke-virtual {v4, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 457
    invoke-virtual {v1, v2, v3}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    const v14, 0x7f0801ea

    .line 458
    invoke-virtual {v4, v14}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 459
    sget-object v4, Lׅ/p20;->r:Lׅ/pt1;

    .line 460
    iget v4, v4, Lׅ/zf0;->А:I

    int-to-float v4, v4

    div-float v4, v4, v24

    .line 461
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v4, v3}, Lcom/maxmpz/utils/AUtils;->C(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "rg#rg_default_mb"

    .line 462
    invoke-static {v4}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->К(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v4

    .line 463
    invoke-virtual {v1, v2, v3, v4}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 464
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_49

    :cond_5a
    :goto_47
    move-object/from16 v22, v3

    :goto_48
    const/4 v6, 0x0

    goto :goto_49

    :cond_5b
    move-object/from16 v22, v3

    move-object/from16 v49, v8

    move-object/from16 v5, v37

    goto :goto_48

    :cond_5c
    :goto_49
    const-wide/16 v3, 0x800

    and-long v3, v19, v3

    cmp-long v8, v3, v30

    if-eqz v8, :cond_5d

    .line 465
    const-string v3, "Volume Provider"

    const/4 v8, 0x0

    invoke-virtual {v1, v2, v3, v8}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 466
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_4a

    :cond_5d
    const/4 v8, 0x0

    .line 467
    :goto_4a
    invoke-virtual {v2, v7}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    move-object/from16 v52, v5

    move-object/from16 v57, v7

    move-object/from16 v56, v9

    move-object v6, v10

    move-object v4, v12

    move-object v10, v13

    move-object/from16 v3, v18

    move-wide/from16 v7, v19

    move-object/from16 v14, v21

    move-object/from16 v5, v22

    move/from16 v53, v27

    move/from16 v9, v28

    move-object/from16 v12, v34

    move-object/from16 v13, v36

    move-object/from16 v54, v38

    move-object/from16 v55, v49

    .line 468
    invoke-virtual/range {v1 .. v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->P(Landroid/text/SpannableStringBuilder;Lcom/maxmpz/audioplayer/plugin/NativePluginManager;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLׅ/m31;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v46, v4

    move-object v3, v5

    .line 469
    iget-wide v4, v10, Lׅ/m31;->р:J

    .line 470
    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    const v7, 0x7f0804b2

    .line 471
    invoke-virtual {v1, v2, v7, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->A(Landroid/text/SpannableStringBuilder;ILandroid/os/Bundle;)V

    .line 472
    invoke-static/range {v23 .. v23}, Lׅ/cz0;->y(I)Z

    move-result v0

    if-eqz v0, :cond_5e

    move/from16 v0, v23

    .line 473
    invoke-static {v15, v0}, Lׅ/f11;->у(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    goto :goto_4b

    :cond_5e
    move-object v0, v3

    .line 474
    :goto_4b
    iget-object v7, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v8, 0x7f0d00bd

    invoke-interface {v7, v8}, Lcom/maxmpz/widget/StateBus;->getStringState(I)Ljava/lang/String;

    move-result-object v7

    .line 475
    iget-object v8, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v9, 0x7f0d00bb

    invoke-interface {v8, v9}, Lcom/maxmpz/widget/StateBus;->getIntState(I)I

    move-result v8

    .line 476
    invoke-static {v7}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v9

    if-eqz v9, :cond_61

    const/4 v9, 0x2

    if-eq v8, v9, :cond_60

    if-nez v8, :cond_5f

    goto :goto_4c

    :cond_5f
    const/4 v10, 0x1

    goto :goto_4d

    .line 477
    :cond_60
    :goto_4c
    invoke-static/range {v46 .. v46}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_5f

    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_5f

    .line 478
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    move-object/from16 v3, v55

    const/4 v10, 0x1

    .line 479
    invoke-virtual {v0, v3, v10}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    .line 480
    const-string v3, "headset"

    move-object/from16 v9, v56

    invoke-virtual {v0, v9, v3}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_4e

    :goto_4d
    const/4 v0, 0x0

    .line 481
    :goto_4e
    invoke-virtual {v1, v2, v7, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    const/4 v14, 0x0

    :goto_4f
    move-object/from16 v0, v57

    goto :goto_50

    :cond_61
    const/4 v10, 0x1

    const/4 v14, 0x0

    .line 482
    invoke-virtual {v1, v2, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_4f

    .line 483
    :goto_50
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 484
    iget-object v3, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    const v7, 0x7f0d02d9

    invoke-interface {v3, v7}, Lcom/maxmpz/widget/StateBus;->getObjectState(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lׅ/mz0;

    if-eqz v3, :cond_62

    .line 485
    iget v9, v3, Lׅ/mz0;->Х:I

    :goto_51
    move/from16 v7, v53

    goto :goto_52

    :cond_62
    const/4 v9, 0x0

    goto :goto_51

    :goto_52
    if-eqz v7, :cond_64

    if-ne v7, v11, :cond_63

    if-eq v7, v9, :cond_64

    :cond_63
    const/4 v12, 0x1

    goto :goto_53

    :cond_64
    const/4 v12, 0x0

    :goto_53
    const-wide/high16 v16, 0x2000000000000000L

    and-long v4, v4, v16

    cmp-long v16, v4, v30

    if-eqz v16, :cond_65

    const/4 v4, 0x1

    :goto_54
    move-object/from16 v5, v52

    const/4 v10, 0x0

    goto :goto_55

    :cond_65
    const/4 v4, 0x0

    goto :goto_54

    .line 486
    :goto_55
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 487
    iget-object v10, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->K:Lcom/maxmpz/widget/StateBus;

    invoke-static {v5, v10, v12, v13, v4}, Lׅ/vp0;->i(Ljava/lang/StringBuilder;Lcom/maxmpz/widget/StateBus;ZLjava/lang/String;Z)Z

    move-result v10

    if-eqz v10, :cond_66

    const/4 v12, 0x1

    :cond_66
    if-eqz v12, :cond_6e

    if-eq v11, v7, :cond_67

    if-nez v7, :cond_68

    :cond_67
    if-eqz v9, :cond_69

    if-eq v11, v9, :cond_69

    .line 488
    :cond_68
    invoke-virtual {v1, v11}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v1, v2, v10, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    move-object/from16 v10, v54

    .line 489
    invoke-virtual {v2, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    if-eqz v4, :cond_6a

    .line 490
    const-string v4, "Android"

    invoke-virtual {v2, v4}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 491
    invoke-virtual {v2, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    goto :goto_56

    :cond_69
    move-object/from16 v10, v54

    :cond_6a
    :goto_56
    if-eqz v7, :cond_6b

    .line 492
    invoke-virtual {v1, v7}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2, v4, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_6b
    if-eqz v9, :cond_6d

    if-eq v7, v9, :cond_6d

    if-eqz v7, :cond_6c

    .line 493
    invoke-virtual {v2, v10}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 494
    :cond_6c
    invoke-virtual {v1, v9}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->Н(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2, v4, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 495
    :cond_6d
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 496
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v2, v4, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->А(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V

    .line 497
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_6e
    if-eqz v3, :cond_70

    .line 498
    iget-object v0, v3, Lׅ/mz0;->А:Ljava/lang/String;

    iget-object v3, v3, Lׅ/mz0;->A:Ljava/lang/String;

    invoke-static {v3}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_70

    .line 499
    invoke-static {v0}, Lcom/maxmpz/utils/TUtils;->X(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_6f

    .line 500
    invoke-virtual {v1, v2, v0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->X(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)V

    .line 501
    :cond_6f
    iget v0, v1, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->О:I

    invoke-static {v15, v0}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v2, v3, v0, v14}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    const/16 v0, 0xa

    .line 502
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 503
    :cond_70
    invoke-static {v8}, Lׅ/f11;->K(I)I

    move-result v0

    const/4 v10, 0x0

    invoke-virtual {v1, v6, v0, v10}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->В(IIZ)Lׅ/rq;

    return-object v2

    :cond_71
    const v0, 0x7f0800f2

    .line 504
    invoke-virtual {v4, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    .line 505
    invoke-virtual {v2, v0}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    return-object v2

    :pswitch_data_0
    .packed-switch 0x16
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x16
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method

.method public final Р()Lcom/maxmpz/widget/base/FastLayout;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    return-object v0

    .line 21
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 22
    return-object v0
.end method

.method public final Х(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->O:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p1, p2, v0, v1}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final р()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->H:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->r:Lׅ/xo;

    .line 8
    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->q:Landroid/view/ViewTreeObserver;

    .line 12
    .line 13
    if-ne v1, v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->p()V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_2

    .line 30
    .line 31
    :goto_0
    return-void

    .line 32
    :cond_2
    new-instance v1, Lׅ/xo;

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-direct {v1, v2, p0}, Lׅ/xo;-><init>(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->r:Lׅ/xo;

    .line 39
    .line 40
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->q:Landroid/view/ViewTreeObserver;

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final х(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->g:Landroid/content/Context;

    .line 2
    .line 3
    iget v1, p0, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->р:I

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/maxmpz/utils/AUtils;->safeNewTextAppearanceSpan(Landroid/content/Context;I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p1, p2, v0, p3}, Lcom/maxmpz/audioplayer/widget/DSPInfoHelper;->x(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;Ljava/lang/Object;Landroid/os/Bundle;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
