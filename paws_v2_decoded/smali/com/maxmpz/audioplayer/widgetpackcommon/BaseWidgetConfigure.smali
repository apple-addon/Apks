.class public abstract Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;
.super Lׅ/f60;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;
.implements Landroid/widget/AdapterView$OnItemSelectedListener;
.implements Lׅ/z20;
.implements Lׅ/m81;
.implements Lcom/maxmpz/widget/PseudoAlertDialogAPI$AlertDialogBuilderAPIHost;


# annotations
.annotation build Landroid/annotation/SuppressLint;
    value = {
        "InflateParams"
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$А;,
        Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$B;,
        Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$В;
    }
.end annotation


# static fields
.field public static final synthetic m0:I


# instance fields
.field public D:I

.field public E:Landroidx/viewpager/widget/ViewPager;

.field public F:Lׅ/u92;

.field public G:Landroid/widget/Spinner;

.field public I:Lׅ/vf;

.field public J:Lׅ/bg;

.field public L:Lׅ/bg;

.field public M:Lׅ/bg;

.field public N:Lׅ/bg;

.field public Q:Lcom/maxmpz/widget/base/FastLayout;

.field public R:I

.field public S:Lׅ/h21;

.field public T:Landroid/widget/ShareActionProvider;

.field public U:Landroid/content/Intent;

.field public V:Z

.field public W:[I

.field public Y:[I

.field public Z:Landroidx/viewpager/widget/ViewPager;

.field public a0:Lcom/maxmpz/audioplayer/widgetpackcommon/B;

.field public b0:Ljava/lang/String;

.field public final c0:Ljava/lang/Object;

.field public d0:Landroid/content/res/Resources;

.field public e0:Lׅ/v81;

.field public final f0:Lׅ/tf;

.field public final g0:Lׅ/q6;

.field public final h0:Lׅ/wf;

.field public final i:Lׅ/l2;

.field public final i0:Lׅ/xf;

.field public j:Lcom/maxmpz/widget/app/B;

.field public final j0:Lׅ/wf;

.field public k:I

.field public final k0:Lׅ/xf;

.field public final l:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

.field public final l0:Lׅ/xf;

.field public m:Landroid/content/SharedPreferences;

.field public n:I

.field public final q:I

.field public r:I

.field public s:I

.field public t:I

.field public final u:Landroid/os/Handler;

.field public v:Landroid/widget/Button;

.field public w:Z

.field public z:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lׅ/f60;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/l2;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lׅ/l2;-><init>(Landroid/app/Activity;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->i:Lׅ/l2;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->х()Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->у()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->q:I

    .line 22
    .line 23
    const/4 v0, -0x1

    .line 24
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r:I

    .line 25
    .line 26
    iput v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->s:I

    .line 27
    .line 28
    new-instance v0, Landroid/os/Handler;

    .line 29
    .line 30
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 34
    .line 35
    new-instance v0, Ljava/lang/Object;

    .line 36
    .line 37
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->c0:Ljava/lang/Object;

    .line 41
    .line 42
    new-instance v0, Lׅ/tf;

    .line 43
    .line 44
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->f0:Lׅ/tf;

    .line 48
    .line 49
    new-instance v0, Lׅ/q6;

    .line 50
    .line 51
    const/4 v1, 0x2

    .line 52
    invoke-direct {v0, v1, p0}, Lׅ/q6;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->g0:Lׅ/q6;

    .line 56
    .line 57
    new-instance v0, Lׅ/wf;

    .line 58
    .line 59
    const/4 v1, 0x0

    .line 60
    invoke-direct {v0, p0, v1}, Lׅ/wf;-><init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;I)V

    .line 61
    .line 62
    .line 63
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h0:Lׅ/wf;

    .line 64
    .line 65
    new-instance v0, Lׅ/xf;

    .line 66
    .line 67
    invoke-direct {v0, p0, v1}, Lׅ/xf;-><init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;I)V

    .line 68
    .line 69
    .line 70
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->i0:Lׅ/xf;

    .line 71
    .line 72
    new-instance v0, Lׅ/wf;

    .line 73
    .line 74
    const/4 v1, 0x1

    .line 75
    invoke-direct {v0, p0, v1}, Lׅ/wf;-><init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;I)V

    .line 76
    .line 77
    .line 78
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->j0:Lׅ/wf;

    .line 79
    .line 80
    new-instance v0, Lׅ/xf;

    .line 81
    .line 82
    invoke-direct {v0, p0, v1}, Lׅ/xf;-><init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;I)V

    .line 83
    .line 84
    .line 85
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k0:Lׅ/xf;

    .line 86
    .line 87
    new-instance v0, Lׅ/xf;

    .line 88
    .line 89
    const/4 v1, 0x2

    .line 90
    invoke-direct {v0, p0, v1}, Lׅ/xf;-><init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;I)V

    .line 91
    .line 92
    .line 93
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l0:Lׅ/xf;

    .line 94
    .line 95
    return-void
.end method

.method public static E(Landroid/util/JsonWriter;Lׅ/s92;Z)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/util/JsonWriter;->beginObject()Landroid/util/JsonWriter;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    const-string v0, "type"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lׅ/s92;->A()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 18
    .line 19
    .line 20
    const-string v0, "label"

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p1, Lׅ/s92;->B:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 29
    .line 30
    .line 31
    const-string v0, "flags"

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    new-instance v1, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    const-string v2, "0x"

    .line 40
    .line 41
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget v3, p1, Lׅ/s92;->A:I

    .line 45
    .line 46
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 58
    .line 59
    .line 60
    const-string v0, "style"

    .line 61
    .line 62
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget v1, p1, Lׅ/s92;->X:I

    .line 67
    .line 68
    int-to-long v3, v1

    .line 69
    invoke-virtual {v0, v3, v4}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 70
    .line 71
    .line 72
    iget v0, p1, Lׅ/s92;->x:I

    .line 73
    .line 74
    iget v1, p1, Lׅ/s92;->y:I

    .line 75
    .line 76
    const-string v3, "bg_color"

    .line 77
    .line 78
    invoke-static {p0, v3, v0, v1}, Lׅ/s92;->у(Landroid/util/JsonWriter;Ljava/lang/String;II)V

    .line 79
    .line 80
    .line 81
    iget v0, p1, Lׅ/s92;->K:I

    .line 82
    .line 83
    iget v1, p1, Lׅ/s92;->H:I

    .line 84
    .line 85
    const-string v3, "text_color"

    .line 86
    .line 87
    invoke-static {p0, v3, v0, v1}, Lׅ/s92;->у(Landroid/util/JsonWriter;Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    iget v0, p1, Lׅ/s92;->Р:I

    .line 91
    .line 92
    iget v1, p1, Lׅ/s92;->P:I

    .line 93
    .line 94
    const-string v3, "icons_color"

    .line 95
    .line 96
    invoke-static {p0, v3, v0, v1}, Lׅ/s92;->у(Landroid/util/JsonWriter;Ljava/lang/String;II)V

    .line 97
    .line 98
    .line 99
    const-string v0, "shadow_alpha"

    .line 100
    .line 101
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    new-instance v1, Ljava/lang/StringBuilder;

    .line 106
    .line 107
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    iget v3, p1, Lׅ/s92;->р:I

    .line 111
    .line 112
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v1

    .line 123
    invoke-virtual {v0, v1}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 124
    .line 125
    .line 126
    const-string v0, "corner_radius"

    .line 127
    .line 128
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iget v1, p1, Lׅ/s92;->o:I

    .line 133
    .line 134
    int-to-long v3, v1

    .line 135
    invoke-virtual {v0, v3, v4}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 136
    .line 137
    .line 138
    const-string v0, "aa_alpha"

    .line 139
    .line 140
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    new-instance v1, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    iget v2, p1, Lׅ/s92;->p:I

    .line 150
    .line 151
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v1

    .line 162
    invoke-virtual {v0, v1}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 163
    .line 164
    .line 165
    const-string v0, "font_family"

    .line 166
    .line 167
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    iget v1, p1, Lׅ/s92;->О:I

    .line 172
    .line 173
    int-to-long v1, v1

    .line 174
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 175
    .line 176
    .line 177
    const-string v0, "font_size"

    .line 178
    .line 179
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    iget v1, p1, Lׅ/s92;->O:I

    .line 184
    .line 185
    int-to-long v1, v1

    .line 186
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 187
    .line 188
    .line 189
    const-string v0, "title_font_size"

    .line 190
    .line 191
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    iget v1, p1, Lׅ/s92;->о:I

    .line 196
    .line 197
    int-to-long v1, v1

    .line 198
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 199
    .line 200
    .line 201
    const-string v0, "aa_corner_radius"

    .line 202
    .line 203
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    iget v1, p1, Lׅ/s92;->C:I

    .line 208
    .line 209
    int-to-long v1, v1

    .line 210
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 211
    .line 212
    .line 213
    const-string v0, "padding_hor"

    .line 214
    .line 215
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    iget v1, p1, Lׅ/s92;->С:F

    .line 220
    .line 221
    float-to-double v1, v1

    .line 222
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(D)Landroid/util/JsonWriter;

    .line 223
    .line 224
    .line 225
    const-string v0, "padding_ver"

    .line 226
    .line 227
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 228
    .line 229
    .line 230
    move-result-object v0

    .line 231
    iget v1, p1, Lׅ/s92;->c:F

    .line 232
    .line 233
    float-to-double v1, v1

    .line 234
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(D)Landroid/util/JsonWriter;

    .line 235
    .line 236
    .line 237
    const-string v0, "padding_ver2"

    .line 238
    .line 239
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 240
    .line 241
    .line 242
    move-result-object v0

    .line 243
    iget v1, p1, Lׅ/s92;->с:F

    .line 244
    .line 245
    float-to-double v1, v1

    .line 246
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(D)Landroid/util/JsonWriter;

    .line 247
    .line 248
    .line 249
    const-string v0, "text_align"

    .line 250
    .line 251
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    iget v1, p1, Lׅ/s92;->a:I

    .line 256
    .line 257
    int-to-long v1, v1

    .line 258
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 259
    .line 260
    .line 261
    const-string v0, "theme"

    .line 262
    .line 263
    invoke-virtual {p0, v0}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    iget v1, p1, Lׅ/s92;->b:I

    .line 268
    .line 269
    int-to-long v1, v1

    .line 270
    invoke-virtual {v0, v1, v2}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 271
    .line 272
    .line 273
    iget v0, p1, Lׅ/s92;->d:I

    .line 274
    .line 275
    iget v1, p1, Lׅ/s92;->e:I

    .line 276
    .line 277
    const-string v2, "button_color"

    .line 278
    .line 279
    invoke-static {p0, v2, v0, v1}, Lׅ/s92;->у(Landroid/util/JsonWriter;Ljava/lang/String;II)V

    .line 280
    .line 281
    .line 282
    if-eqz p2, :cond_0

    .line 283
    .line 284
    const-string p2, "path"

    .line 285
    .line 286
    invoke-virtual {p0, p2}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 287
    .line 288
    .line 289
    move-result-object p2

    .line 290
    iget-object v0, p1, Lׅ/s92;->f:Ljava/lang/String;

    .line 291
    .line 292
    invoke-virtual {p2, v0}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 293
    .line 294
    .line 295
    const-string p2, "isModified"

    .line 296
    .line 297
    invoke-virtual {p0, p2}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 298
    .line 299
    .line 300
    move-result-object p2

    .line 301
    iget-boolean p1, p1, Lׅ/s92;->g:Z

    .line 302
    .line 303
    invoke-virtual {p2, p1}, Landroid/util/JsonWriter;->value(Z)Landroid/util/JsonWriter;

    .line 304
    .line 305
    .line 306
    :cond_0
    invoke-virtual {p0}, Landroid/util/JsonWriter;->endObject()Landroid/util/JsonWriter;

    .line 307
    .line 308
    .line 309
    return-void
.end method

.method public static e(F)I
    .locals 1

    .line 1
    const/high16 v0, 0x3f000000    # 0.5f

    .line 2
    .line 3
    div-float/2addr p0, v0

    .line 4
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
.end method

.method public static i(Ljava/io/Writer;Lׅ/s92;Z)V
    .locals 1

    .line 1
    new-instance v0, Landroid/util/JsonWriter;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/util/JsonWriter;-><init>(Ljava/io/Writer;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    :try_start_0
    invoke-virtual {v0, p0}, Landroid/util/JsonWriter;->setLenient(Z)V

    .line 8
    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    const-string p0, "\t"

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Landroid/util/JsonWriter;->setIndent(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception p0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    const/4 p0, 0x0

    .line 21
    invoke-static {v0, p1, p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E(Landroid/util/JsonWriter;Lׅ/s92;Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Landroid/util/JsonWriter;->close()V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :goto_1
    :try_start_1
    invoke-virtual {v0}, Landroid/util/JsonWriter;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 29
    .line 30
    .line 31
    goto :goto_2

    .line 32
    :catchall_1
    move-exception p1

    .line 33
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 34
    .line 35
    .line 36
    :goto_2
    throw p0
.end method

.method public static sanitizeFilename(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    const/4 v1, -0x1

    .line 8
    invoke-static {v0, p0, v1}, Lׅ/vp0;->W(Ljava/lang/StringBuilder;II)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static u(ILandroid/view/ViewGroup;Z)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    instance-of p1, p0, Landroid/widget/Checkable;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    move-object p1, p0

    .line 12
    check-cast p1, Landroid/widget/Checkable;

    .line 13
    .line 14
    invoke-interface {p1, p2}, Landroid/widget/Checkable;->setChecked(Z)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public static v(ILׅ/bg;)V
    .locals 2

    .line 1
    const v0, 0xffffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p0, v0

    .line 5
    const/high16 v0, -0x1000000

    .line 6
    .line 7
    or-int/2addr p0, v0

    .line 8
    iget-object v0, p1, Lׅ/bg;->B:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Landroid/graphics/Paint;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eq v1, p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroid/graphics/Paint;->setColor(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public static w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z
    .locals 0

    .line 1
    iget p0, p0, Lׅ/s92;->A:I

    .line 2
    .line 3
    and-int/2addr p0, p3

    .line 4
    if-ne p0, p3, :cond_0

    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    if-eqz p4, :cond_1

    .line 10
    .line 11
    xor-int/lit8 p0, p0, 0x1

    .line 12
    .line 13
    :cond_1
    invoke-static {p2, p1, p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u(ILandroid/view/ViewGroup;Z)V

    .line 14
    .line 15
    .line 16
    return p0
.end method

.method public static О(Lׅ/s92;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :try_start_0
    invoke-static {v0, p0, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->i(Ljava/io/Writer;Lׅ/s92;Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/io/StringWriter;->getBuffer()Ljava/lang/StringBuffer;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    return-object p0

    .line 19
    :catch_0
    move-exception p0

    .line 20
    const-string v0, "BaseWidgetConfigure"

    .line 21
    .line 22
    const-string v1, ""

    .line 23
    .line 24
    invoke-static {v0, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 25
    .line 26
    .line 27
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public static о(Landroid/util/DisplayMetrics;)Lׅ/bg;
    .locals 2

    .line 1
    new-instance v0, Lׅ/bg;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lׅ/bg;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const/high16 v1, 0x41a00000    # 20.0f

    .line 8
    .line 9
    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    mul-float p0, p0, v1

    .line 12
    .line 13
    const/high16 v1, 0x3f000000    # 0.5f

    .line 14
    .line 15
    add-float/2addr p0, v1

    .line 16
    float-to-int p0, p0

    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1, v1, p0, p0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method


# virtual methods
.method public final A(Lׅ/s92;Ljava/lang/String;)Lׅ/g7;
    .locals 6

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->sanitizeFilename(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x2

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    const-string p2, "Style "

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-string v0, " "

    .line 20
    .line 21
    invoke-static {p2, v0}, Lׅ/hw1;->Н(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v2, "\\s(\\d+)\\s*$"

    .line 26
    .line 27
    invoke-static {v2}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v2, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/util/regex/Matcher;->find()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    const/4 v3, 0x1

    .line 42
    :try_start_0
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v4

    .line 46
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    invoke-virtual {v2, v3}, Ljava/util/regex/Matcher;->start(I)I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    const/4 v3, 0x0

    .line 55
    invoke-virtual {p2, v3, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    goto :goto_0

    .line 60
    :catch_0
    move-exception p2

    .line 61
    const-string v2, "BaseWidgetConfigure"

    .line 62
    .line 63
    const-string v3, ""

    .line 64
    .line 65
    invoke-static {v2, v3, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 66
    .line 67
    .line 68
    :cond_1
    move-object p2, v0

    .line 69
    :goto_0
    const/4 v0, 0x0

    .line 70
    move-object v3, v0

    .line 71
    move-object v4, v3

    .line 72
    move v2, v1

    .line 73
    :goto_1
    add-int/lit8 v5, v1, 0x64

    .line 74
    .line 75
    if-gt v2, v5, :cond_4

    .line 76
    .line 77
    new-instance v3, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {p0, p1, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->p(Lׅ/s92;Ljava/lang/String;)Ljava/io/File;

    .line 93
    .line 94
    .line 95
    move-result-object v3

    .line 96
    if-nez v3, :cond_2

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_2
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-nez v5, :cond_3

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    :goto_2
    if-eqz v3, :cond_5

    .line 110
    .line 111
    if-eqz v4, :cond_5

    .line 112
    .line 113
    new-instance p1, Lׅ/g7;

    .line 114
    .line 115
    const/16 p2, 0xb

    .line 116
    .line 117
    invoke-direct {p1, v4, p2, v3}, Lׅ/g7;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 118
    .line 119
    .line 120
    return-object p1

    .line 121
    :cond_5
    :goto_3
    return-object v0
.end method

.method public C(Landroid/view/ViewGroup;)V
    .locals 3

    .line 1
    const v0, 0x7f0d0353

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/SeekBar;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 11
    .line 12
    .line 13
    const v0, 0x7f0d0356

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/widget/CompoundButton;

    .line 21
    .line 22
    invoke-virtual {v0, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 23
    .line 24
    .line 25
    const v0, 0x7f0d036a

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Landroid/widget/CheckBox;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 35
    .line 36
    .line 37
    const v0, 0x7f0d039a

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/CheckBox;

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 47
    .line 48
    .line 49
    const v0, 0x7f0d01d3

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, Landroid/widget/SeekBar;

    .line 57
    .line 58
    if-eqz v0, :cond_1

    .line 59
    .line 60
    sget-boolean v1, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 61
    .line 62
    if-nez v1, :cond_0

    .line 63
    .line 64
    const v1, 0x7f0d01d4

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    const/16 v2, 0x8

    .line 72
    .line 73
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->y()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, p0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 88
    .line 89
    .line 90
    :cond_1
    :goto_0
    const v0, 0x7f0d0367

    .line 91
    .line 92
    .line 93
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroid/widget/CompoundButton;

    .line 98
    .line 99
    invoke-virtual {v0, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 100
    .line 101
    .line 102
    const v0, 0x7f0d0587

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    const/4 v0, 0x4

    .line 110
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public final D(ILׅ/s92;)V
    .locals 12

    .line 1
    if-ltz p1, :cond_14

    .line 2
    .line 3
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->a0:Lcom/maxmpz/audioplayer/widgetpackcommon/B;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/B;->X:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 6
    .line 7
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->W:[I

    .line 8
    .line 9
    array-length v0, v0

    .line 10
    if-ge p1, v0, :cond_14

    .line 11
    .line 12
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-ge p1, v0, :cond_14

    .line 19
    .line 20
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->a0:Lcom/maxmpz/audioplayer/widgetpackcommon/B;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 23
    .line 24
    invoke-virtual {v0, v1, p1}, Lׅ/w60;->Х(Landroid/view/ViewGroup;I)Landroidx/fragment/app/B;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$А;

    .line 29
    .line 30
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$А;->w1:Landroid/view/ViewGroup;

    .line 31
    .line 32
    if-eqz v0, :cond_14

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    const/4 v2, 0x1

    .line 36
    if-eqz p1, :cond_b

    .line 37
    .line 38
    const/4 v3, 0x3

    .line 39
    const/4 v4, 0x2

    .line 40
    if-eq p1, v2, :cond_3

    .line 41
    .line 42
    if-eq p1, v4, :cond_1

    .line 43
    .line 44
    if-eq p1, v3, :cond_0

    .line 45
    .line 46
    goto/16 :goto_5

    .line 47
    .line 48
    :cond_0
    invoke-virtual {p0, p2, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z(Lׅ/s92;Landroid/view/ViewGroup;)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_1
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 53
    .line 54
    .line 55
    iget p1, p2, Lׅ/s92;->Р:I

    .line 56
    .line 57
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->M:Lׅ/bg;

    .line 58
    .line 59
    invoke-static {p1, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 60
    .line 61
    .line 62
    const p1, 0x7f0d0350

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Landroid/widget/SeekBar;

    .line 70
    .line 71
    iget v3, p2, Lׅ/s92;->Р:I

    .line 72
    .line 73
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-virtual {p1, v3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 78
    .line 79
    .line 80
    const p1, 0x7f0d048e

    .line 81
    .line 82
    .line 83
    const/4 v3, 0x4

    .line 84
    invoke-static {p2, v0, p1, v3, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 85
    .line 86
    .line 87
    const p1, 0x7f0d0526

    .line 88
    .line 89
    .line 90
    invoke-static {p2, v0, p1, v4, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 91
    .line 92
    .line 93
    const p1, 0x7f0d01d3

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Landroid/widget/SeekBar;

    .line 101
    .line 102
    if-eqz p1, :cond_2

    .line 103
    .line 104
    iget v3, p2, Lׅ/s92;->C:I

    .line 105
    .line 106
    invoke-virtual {p1, v3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 107
    .line 108
    .line 109
    :cond_2
    const p1, 0x7f0d0354

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Landroid/widget/Spinner;

    .line 117
    .line 118
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    sub-int/2addr v0, v2

    .line 123
    iget v2, p2, Lׅ/s92;->b:I

    .line 124
    .line 125
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Landroid/widget/Spinner;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->d(Lׅ/s92;)V

    .line 133
    .line 134
    .line 135
    iget p1, p2, Lׅ/s92;->d:I

    .line 136
    .line 137
    iget-object p2, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->N:Lׅ/bg;

    .line 138
    .line 139
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_3
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 147
    .line 148
    .line 149
    iget p1, p2, Lׅ/s92;->K:I

    .line 150
    .line 151
    iget-object v5, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->L:Lׅ/bg;

    .line 152
    .line 153
    invoke-static {p1, v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 154
    .line 155
    .line 156
    const p1, 0x7f0d05d2

    .line 157
    .line 158
    .line 159
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    check-cast v5, Landroid/widget/SeekBar;

    .line 164
    .line 165
    if-eqz v5, :cond_4

    .line 166
    .line 167
    iget v6, p2, Lׅ/s92;->о:I

    .line 168
    .line 169
    invoke-virtual {v5, v6}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 170
    .line 171
    .line 172
    :cond_4
    const v5, 0x7f0d05d3

    .line 173
    .line 174
    .line 175
    invoke-virtual {v0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    check-cast v6, Landroid/widget/SeekBar;

    .line 180
    .line 181
    if-eqz v6, :cond_5

    .line 182
    .line 183
    iget v7, p2, Lׅ/s92;->O:I

    .line 184
    .line 185
    invoke-virtual {v6, v7}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 186
    .line 187
    .line 188
    :cond_5
    const v6, 0x7f0d036c

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 192
    .line 193
    .line 194
    move-result-object v6

    .line 195
    check-cast v6, Landroid/widget/Spinner;

    .line 196
    .line 197
    if-eqz v6, :cond_7

    .line 198
    .line 199
    iget v7, p2, Lׅ/s92;->О:I

    .line 200
    .line 201
    invoke-virtual {v6}, Landroid/widget/AbsSpinner;->getAdapter()Landroid/widget/SpinnerAdapter;

    .line 202
    .line 203
    .line 204
    move-result-object v8

    .line 205
    invoke-interface {v8}, Landroid/widget/Adapter;->getCount()I

    .line 206
    .line 207
    .line 208
    move-result v8

    .line 209
    if-ge v7, v8, :cond_6

    .line 210
    .line 211
    iget v7, p2, Lׅ/s92;->О:I

    .line 212
    .line 213
    invoke-virtual {p0, v6, v7}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Landroid/widget/Spinner;I)V

    .line 214
    .line 215
    .line 216
    goto :goto_0

    .line 217
    :cond_6
    invoke-virtual {p0, v6, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Landroid/widget/Spinner;I)V

    .line 218
    .line 219
    .line 220
    :cond_7
    :goto_0
    const/16 v6, 0x20

    .line 221
    .line 222
    const v7, 0x7f0d0370

    .line 223
    .line 224
    .line 225
    invoke-static {p2, v0, v7, v6, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 226
    .line 227
    .line 228
    const/16 v6, 0x80

    .line 229
    .line 230
    const v8, 0x7f0d036d

    .line 231
    .line 232
    .line 233
    invoke-static {p2, v0, v8, v6, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 234
    .line 235
    .line 236
    const/16 v6, 0x40

    .line 237
    .line 238
    const v9, 0x7f0d0371

    .line 239
    .line 240
    .line 241
    invoke-static {p2, v0, v9, v6, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 242
    .line 243
    .line 244
    const/16 v6, 0x100

    .line 245
    .line 246
    const v10, 0x7f0d036e

    .line 247
    .line 248
    .line 249
    invoke-static {p2, v0, v10, v6, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 250
    .line 251
    .line 252
    iget v6, p2, Lׅ/s92;->a:I

    .line 253
    .line 254
    if-ne v6, v2, :cond_8

    .line 255
    .line 256
    const/4 v6, 0x1

    .line 257
    goto :goto_1

    .line 258
    :cond_8
    const/4 v6, 0x0

    .line 259
    :goto_1
    const v11, 0x7f0d07e1

    .line 260
    .line 261
    .line 262
    invoke-static {v11, v0, v6}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u(ILandroid/view/ViewGroup;Z)V

    .line 263
    .line 264
    .line 265
    iget v6, p2, Lׅ/s92;->a:I

    .line 266
    .line 267
    if-ne v6, v4, :cond_9

    .line 268
    .line 269
    const/4 v4, 0x1

    .line 270
    goto :goto_2

    .line 271
    :cond_9
    const/4 v4, 0x0

    .line 272
    :goto_2
    const v6, 0x7f0d07e0

    .line 273
    .line 274
    .line 275
    invoke-static {v6, v0, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u(ILandroid/view/ViewGroup;Z)V

    .line 276
    .line 277
    .line 278
    iget v4, p2, Lׅ/s92;->a:I

    .line 279
    .line 280
    if-ne v4, v3, :cond_a

    .line 281
    .line 282
    const/4 v3, 0x1

    .line 283
    goto :goto_3

    .line 284
    :cond_a
    const/4 v3, 0x0

    .line 285
    :goto_3
    const v4, 0x7f0d07e2

    .line 286
    .line 287
    .line 288
    invoke-static {v4, v0, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u(ILandroid/view/ViewGroup;Z)V

    .line 289
    .line 290
    .line 291
    const v3, 0x7f0d001d

    .line 292
    .line 293
    .line 294
    const/16 v4, 0x400

    .line 295
    .line 296
    invoke-static {p2, v0, v3, v4, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 297
    .line 298
    .line 299
    move-result v3

    .line 300
    invoke-virtual {p0, v8, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 301
    .line 302
    .line 303
    invoke-virtual {p0, v10, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 304
    .line 305
    .line 306
    invoke-virtual {p0, p1, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 307
    .line 308
    .line 309
    const p1, 0x7f0d0491

    .line 310
    .line 311
    .line 312
    const/16 v3, 0x800

    .line 313
    .line 314
    invoke-static {p2, v0, p1, v3, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 315
    .line 316
    .line 317
    move-result p1

    .line 318
    invoke-virtual {p0, v7, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {p0, v9, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 322
    .line 323
    .line 324
    invoke-virtual {p0, v5, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 328
    .line 329
    .line 330
    return-void

    .line 331
    :cond_b
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 332
    .line 333
    .line 334
    const p1, 0x7f0d0365

    .line 335
    .line 336
    .line 337
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 338
    .line 339
    .line 340
    move-result-object p1

    .line 341
    check-cast p1, Landroid/widget/SeekBar;

    .line 342
    .line 343
    iget v3, p2, Lׅ/s92;->x:I

    .line 344
    .line 345
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    .line 346
    .line 347
    .line 348
    move-result v3

    .line 349
    invoke-virtual {p1, v3}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 350
    .line 351
    .line 352
    sget-boolean p1, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 353
    .line 354
    if-nez p1, :cond_c

    .line 355
    .line 356
    const v3, 0x7f0d0366

    .line 357
    .line 358
    .line 359
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 360
    .line 361
    .line 362
    move-result-object v3

    .line 363
    check-cast v3, Landroid/widget/SeekBar;

    .line 364
    .line 365
    iget v4, p2, Lׅ/s92;->р:I

    .line 366
    .line 367
    invoke-virtual {v3, v4}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 368
    .line 369
    .line 370
    :cond_c
    const v3, 0x7f0d06c4

    .line 371
    .line 372
    .line 373
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    check-cast v3, Landroid/widget/SeekBar;

    .line 378
    .line 379
    if-eqz v3, :cond_d

    .line 380
    .line 381
    iget v4, p2, Lׅ/s92;->o:I

    .line 382
    .line 383
    invoke-virtual {v3, v4}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 384
    .line 385
    .line 386
    :cond_d
    iget v3, p2, Lׅ/s92;->x:I

    .line 387
    .line 388
    iget-object v4, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->J:Lׅ/bg;

    .line 389
    .line 390
    invoke-static {v3, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 391
    .line 392
    .line 393
    if-eqz p1, :cond_f

    .line 394
    .line 395
    iget p1, p2, Lׅ/s92;->р:I

    .line 396
    .line 397
    if-lez p1, :cond_e

    .line 398
    .line 399
    goto :goto_4

    .line 400
    :cond_e
    const/4 v2, 0x0

    .line 401
    :goto_4
    const p1, 0x7f0d04b7

    .line 402
    .line 403
    .line 404
    invoke-static {p1, v0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u(ILandroid/view/ViewGroup;Z)V

    .line 405
    .line 406
    .line 407
    :cond_f
    const p1, 0x7f0d0362

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 411
    .line 412
    .line 413
    move-result-object p1

    .line 414
    check-cast p1, Landroid/widget/Spinner;

    .line 415
    .line 416
    if-eqz p1, :cond_10

    .line 417
    .line 418
    iget v2, p2, Lׅ/s92;->X:I

    .line 419
    .line 420
    invoke-virtual {p0, p1, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Landroid/widget/Spinner;I)V

    .line 421
    .line 422
    .line 423
    iget p1, p2, Lׅ/s92;->X:I

    .line 424
    .line 425
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->b(ILׅ/s92;)V

    .line 426
    .line 427
    .line 428
    :cond_10
    const p1, 0x7f0d0697

    .line 429
    .line 430
    .line 431
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 432
    .line 433
    .line 434
    move-result-object p1

    .line 435
    check-cast p1, Landroid/widget/SeekBar;

    .line 436
    .line 437
    if-eqz p1, :cond_11

    .line 438
    .line 439
    iget v2, p2, Lׅ/s92;->С:F

    .line 440
    .line 441
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->K()I

    .line 442
    .line 443
    .line 444
    move-result v3

    .line 445
    int-to-float v3, v3

    .line 446
    sub-float/2addr v2, v3

    .line 447
    invoke-static {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->e(F)I

    .line 448
    .line 449
    .line 450
    move-result v2

    .line 451
    invoke-virtual {p1, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 452
    .line 453
    .line 454
    :cond_11
    const p1, 0x7f0d069c

    .line 455
    .line 456
    .line 457
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 458
    .line 459
    .line 460
    move-result-object p1

    .line 461
    check-cast p1, Landroid/widget/SeekBar;

    .line 462
    .line 463
    if-eqz p1, :cond_12

    .line 464
    .line 465
    iget v2, p2, Lׅ/s92;->c:F

    .line 466
    .line 467
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->P()I

    .line 468
    .line 469
    .line 470
    move-result v3

    .line 471
    int-to-float v3, v3

    .line 472
    sub-float/2addr v2, v3

    .line 473
    invoke-static {v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->e(F)I

    .line 474
    .line 475
    .line 476
    move-result v2

    .line 477
    invoke-virtual {p1, v2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 478
    .line 479
    .line 480
    :cond_12
    const p1, 0x7f0d069d

    .line 481
    .line 482
    .line 483
    invoke-virtual {v0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 484
    .line 485
    .line 486
    move-result-object p1

    .line 487
    check-cast p1, Landroid/widget/SeekBar;

    .line 488
    .line 489
    if-eqz p1, :cond_13

    .line 490
    .line 491
    iget p2, p2, Lׅ/s92;->с:F

    .line 492
    .line 493
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->H()I

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    int-to-float v0, v0

    .line 498
    sub-float/2addr p2, v0

    .line 499
    invoke-static {p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->e(F)I

    .line 500
    .line 501
    .line 502
    move-result p2

    .line 503
    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 504
    .line 505
    .line 506
    :cond_13
    invoke-virtual {p0, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 507
    .line 508
    .line 509
    :cond_14
    :goto_5
    return-void
.end method

.method public H()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public abstract K()I
.end method

.method public final O(IZ)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->R:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 7
    .line 8
    .line 9
    const v0, 0x7f0d0356

    .line 10
    .line 11
    .line 12
    if-ne p1, v0, :cond_1

    .line 13
    .line 14
    const/16 p1, 0x10

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_1
    const v0, 0x7f0d0370

    .line 21
    .line 22
    .line 23
    if-ne p1, v0, :cond_2

    .line 24
    .line 25
    const/16 p1, 0x20

    .line 26
    .line 27
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    const v1, 0x7f0d0371

    .line 32
    .line 33
    .line 34
    if-ne p1, v1, :cond_3

    .line 35
    .line 36
    const/16 p1, 0x40

    .line 37
    .line 38
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_3
    const v2, 0x7f0d036d

    .line 43
    .line 44
    .line 45
    if-ne p1, v2, :cond_4

    .line 46
    .line 47
    const/16 p1, 0x80

    .line 48
    .line 49
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_4
    const v3, 0x7f0d036e

    .line 54
    .line 55
    .line 56
    if-ne p1, v3, :cond_5

    .line 57
    .line 58
    const/16 p1, 0x100

    .line 59
    .line 60
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_5
    const v4, 0x7f0d07e1

    .line 65
    .line 66
    .line 67
    const/4 v5, 0x1

    .line 68
    if-ne p1, v4, :cond_6

    .line 69
    .line 70
    invoke-virtual {p0, v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->n(I)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_6
    const v4, 0x7f0d07e0

    .line 75
    .line 76
    .line 77
    const/4 v6, 0x2

    .line 78
    if-ne p1, v4, :cond_7

    .line 79
    .line 80
    invoke-virtual {p0, v6}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->n(I)V

    .line 81
    .line 82
    .line 83
    return-void

    .line 84
    :cond_7
    const v4, 0x7f0d07e2

    .line 85
    .line 86
    .line 87
    if-ne p1, v4, :cond_8

    .line 88
    .line 89
    const/4 p1, 0x3

    .line 90
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->n(I)V

    .line 91
    .line 92
    .line 93
    return-void

    .line 94
    :cond_8
    const v4, 0x7f0d0367

    .line 95
    .line 96
    .line 97
    if-ne p1, v4, :cond_9

    .line 98
    .line 99
    const/16 p1, 0x200

    .line 100
    .line 101
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 102
    .line 103
    .line 104
    return-void

    .line 105
    :cond_9
    const v4, 0x7f0d001d

    .line 106
    .line 107
    .line 108
    if-ne p1, v4, :cond_a

    .line 109
    .line 110
    xor-int/lit8 p1, p2, 0x1

    .line 111
    .line 112
    const/16 v0, 0x400

    .line 113
    .line 114
    invoke-virtual {p0, v0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v2, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v3, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 121
    .line 122
    .line 123
    const p1, 0x7f0d05d2

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :cond_a
    const v2, 0x7f0d0491

    .line 131
    .line 132
    .line 133
    if-ne p1, v2, :cond_b

    .line 134
    .line 135
    xor-int/lit8 p1, p2, 0x1

    .line 136
    .line 137
    const/16 v2, 0x800

    .line 138
    .line 139
    invoke-virtual {p0, v2, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p0, v0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 146
    .line 147
    .line 148
    const p1, 0x7f0d05d3

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 152
    .line 153
    .line 154
    return-void

    .line 155
    :cond_b
    const v0, 0x7f0d048e

    .line 156
    .line 157
    .line 158
    if-ne p1, v0, :cond_c

    .line 159
    .line 160
    const/4 p1, 0x4

    .line 161
    xor-int/2addr p2, v5

    .line 162
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_c
    const v0, 0x7f0d0526

    .line 167
    .line 168
    .line 169
    if-ne p1, v0, :cond_d

    .line 170
    .line 171
    xor-int/lit8 p1, p2, 0x1

    .line 172
    .line 173
    invoke-virtual {p0, v6, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 174
    .line 175
    .line 176
    return-void

    .line 177
    :cond_d
    const v0, 0x7f0d036a

    .line 178
    .line 179
    .line 180
    if-ne p1, v0, :cond_e

    .line 181
    .line 182
    const/16 p1, 0x2000

    .line 183
    .line 184
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k(IZ)V

    .line 185
    .line 186
    .line 187
    const p1, 0x7f0d0353

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    check-cast p1, Landroid/widget/SeekBar;

    .line 195
    .line 196
    if-eqz p1, :cond_11

    .line 197
    .line 198
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getMax()I

    .line 199
    .line 200
    .line 201
    move-result p2

    .line 202
    invoke-virtual {p1, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getMax()I

    .line 206
    .line 207
    .line 208
    move-result p1

    .line 209
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 210
    .line 211
    .line 212
    move-result-object p2

    .line 213
    if-eqz p2, :cond_11

    .line 214
    .line 215
    iput p1, p2, Lׅ/s92;->p:I

    .line 216
    .line 217
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 218
    .line 219
    .line 220
    return-void

    .line 221
    :cond_e
    const v0, 0x7f0d04b7

    .line 222
    .line 223
    .line 224
    if-ne p1, v0, :cond_10

    .line 225
    .line 226
    if-eqz p2, :cond_f

    .line 227
    .line 228
    const/16 p1, 0xff

    .line 229
    .line 230
    goto :goto_0

    .line 231
    :cond_f
    const/4 p1, 0x0

    .line 232
    :goto_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 233
    .line 234
    .line 235
    move-result-object p2

    .line 236
    if-eqz p2, :cond_11

    .line 237
    .line 238
    iput p1, p2, Lׅ/s92;->р:I

    .line 239
    .line 240
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 241
    .line 242
    .line 243
    return-void

    .line 244
    :cond_10
    const v0, 0x7f0d039a

    .line 245
    .line 246
    .line 247
    if-ne p1, v0, :cond_11

    .line 248
    .line 249
    sget-object p1, Lׅ/q20;->n0:Lׅ/mt1;

    .line 250
    .line 251
    invoke-virtual {p1, p2}, Lׅ/hh;->у(Z)V

    .line 252
    .line 253
    .line 254
    :cond_11
    return-void
.end method

.method public abstract P()I
.end method

.method public final X(IIZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0, p2}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
.end method

.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/u92;

    .line 2
    .line 3
    invoke-virtual {v0}, Lׅ/w60;->X()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->S:Lׅ/h21;

    .line 7
    .line 8
    invoke-interface {v0}, Lׅ/h21;->B()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->I:Lׅ/vf;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/widget/ArrayAdapter;->clear()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->I:Lׅ/vf;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/ArrayAdapter;->addAll(Ljava/util/Collection;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final attachBaseContext(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->attachBaseContext(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->d0:Landroid/content/res/Resources;

    .line 13
    .line 14
    return-void
.end method

.method public b(ILׅ/s92;)V
    .locals 4

    .line 1
    iget p1, p2, Lׅ/s92;->X:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    const v2, 0x7f0d0365

    .line 11
    .line 12
    .line 13
    const v3, 0x7f0d04b6

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v2, v3, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->X(IIZ)V

    .line 17
    .line 18
    .line 19
    const v2, 0x7f0d0366

    .line 20
    .line 21
    .line 22
    const v3, 0x7f0d06f3

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v2, v3, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->X(IIZ)V

    .line 26
    .line 27
    .line 28
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    sget-boolean v2, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 34
    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    iget v2, p2, Lׅ/s92;->X:I

    .line 38
    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    :cond_1
    const v1, 0x7f0d04b7

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v1, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->x(IZ)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->А(Lׅ/s92;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    const p2, 0x7f0d06c4

    .line 53
    .line 54
    .line 55
    const v0, 0x7f0d054a

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, p2, v0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->X(IIZ)V

    .line 59
    .line 60
    .line 61
    return-void
.end method

.method public final c(Ljava/io/File;)Lׅ/s92;
    .locals 7

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "BaseWidgetConfigure"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    new-instance v3, Landroid/util/JsonReader;

    .line 7
    .line 8
    new-instance v4, Ljava/io/InputStreamReader;

    .line 9
    .line 10
    new-instance v5, Ljava/io/FileInputStream;

    .line 11
    .line 12
    invoke-direct {v5, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    .line 13
    .line 14
    .line 15
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 16
    .line 17
    invoke-direct {v4, v5, v6}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 18
    .line 19
    .line 20
    invoke-direct {v3, v4}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 21
    .line 22
    .line 23
    const/4 v4, 0x1

    .line 24
    :try_start_1
    invoke-virtual {v3, v4}, Landroid/util/JsonReader;->setLenient(Z)V

    .line 25
    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-virtual {p0, v3, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->f(Landroid/util/JsonReader;Z)Lׅ/s92;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iput-object p1, v4, Lׅ/s92;->f:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :catchall_0
    move-exception p1

    .line 42
    move-object v2, v3

    .line 43
    goto :goto_3

    .line 44
    :catch_0
    move-exception p1

    .line 45
    goto :goto_1

    .line 46
    :cond_0
    :goto_0
    :try_start_2
    invoke-virtual {v3}, Landroid/util/JsonReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 47
    .line 48
    .line 49
    return-object v4

    .line 50
    :catch_1
    move-exception p1

    .line 51
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    return-object v4

    .line 55
    :catchall_1
    move-exception p1

    .line 56
    goto :goto_3

    .line 57
    :catch_2
    move-exception p1

    .line 58
    move-object v3, v2

    .line 59
    :goto_1
    :try_start_3
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 60
    .line 61
    .line 62
    if-eqz v3, :cond_1

    .line 63
    .line 64
    :try_start_4
    invoke-virtual {v3}, Landroid/util/JsonReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :catch_3
    move-exception p1

    .line 69
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 70
    .line 71
    .line 72
    :cond_1
    :goto_2
    return-object v2

    .line 73
    :goto_3
    if-eqz v2, :cond_2

    .line 74
    .line 75
    :try_start_5
    invoke-virtual {v2}, Landroid/util/JsonReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 76
    .line 77
    .line 78
    goto :goto_4

    .line 79
    :catch_4
    move-exception v2

    .line 80
    invoke-static {v1, v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 81
    .line 82
    .line 83
    :cond_2
    :goto_4
    throw p1
.end method

.method public final d(Lׅ/s92;)V
    .locals 3

    .line 1
    const v0, 0x7f0d0507

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_2

    .line 9
    .line 10
    iget p1, p1, Lׅ/s92;->b:I

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq p1, v1, :cond_1

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    if-eq p1, v2, :cond_1

    .line 17
    .line 18
    const/4 v2, 0x2

    .line 19
    if-eq p1, v2, :cond_1

    .line 20
    .line 21
    const/4 v2, 0x4

    .line 22
    if-ne p1, v2, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :cond_1
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 27
    .line 28
    .line 29
    :cond_2
    return-void
.end method

.method public f(Landroid/util/JsonReader;Z)Lׅ/s92;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getResources()Landroid/content/res/Resources;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    iget-object v3, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 10
    .line 11
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->с()Lׅ/s92;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v1}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    sget-object v5, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    if-eq v4, v5, :cond_0

    .line 23
    .line 24
    return-object v6

    .line 25
    :cond_0
    invoke-virtual {v1}, Landroid/util/JsonReader;->beginObject()V

    .line 26
    .line 27
    .line 28
    iget-object v4, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->b0:Ljava/lang/String;

    .line 29
    .line 30
    const/4 v5, 0x1

    .line 31
    new-array v7, v5, [I

    .line 32
    .line 33
    const/4 v8, 0x0

    .line 34
    const/4 v9, 0x0

    .line 35
    const/4 v10, 0x0

    .line 36
    const/4 v11, 0x0

    .line 37
    :cond_1
    :goto_0
    invoke-virtual {v1}, Landroid/util/JsonReader;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v12

    .line 41
    const/high16 v13, -0x1000000

    .line 42
    .line 43
    if-eqz v12, :cond_20

    .line 44
    .line 45
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v12

    .line 49
    const-string v14, "label"

    .line 50
    .line 51
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v14

    .line 55
    if-eqz v14, :cond_3

    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v12

    .line 61
    const-string v13, "@"

    .line 62
    .line 63
    invoke-virtual {v12, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v13

    .line 67
    if-eqz v13, :cond_2

    .line 68
    .line 69
    const-string v13, "string"

    .line 70
    .line 71
    invoke-virtual {v2, v12, v13, v4}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 72
    .line 73
    .line 74
    move-result v13

    .line 75
    if-eqz v13, :cond_2

    .line 76
    .line 77
    invoke-virtual {v2, v13}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v12

    .line 81
    :cond_2
    iput-object v12, v3, Lׅ/s92;->B:Ljava/lang/String;

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    const-string v14, "flags"

    .line 85
    .line 86
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v14

    .line 90
    if-eqz v14, :cond_4

    .line 91
    .line 92
    const-string v12, "FLAG_"

    .line 93
    .line 94
    invoke-static {v1, v3, v12}, Lׅ/yy1;->P(Landroid/util/JsonReader;Lׅ/s92;Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v12

    .line 98
    iput v12, v3, Lׅ/s92;->A:I

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_4
    const-string v14, "style"

    .line 102
    .line 103
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v14

    .line 107
    if-eqz v14, :cond_5

    .line 108
    .line 109
    invoke-static {v1, v6, v6}, Lׅ/yy1;->P(Landroid/util/JsonReader;Lׅ/s92;Ljava/lang/String;)I

    .line 110
    .line 111
    .line 112
    move-result v12

    .line 113
    iput v12, v3, Lׅ/s92;->X:I

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_5
    const-string v14, "bg_color"

    .line 117
    .line 118
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 119
    .line 120
    .line 121
    move-result v14

    .line 122
    if-eqz v14, :cond_6

    .line 123
    .line 124
    invoke-static {v1, v2, v4, v7}, Lׅ/yy1;->Р(Landroid/util/JsonReader;Landroid/content/res/Resources;Ljava/lang/String;[I)I

    .line 125
    .line 126
    .line 127
    move-result v9

    .line 128
    iput v9, v3, Lׅ/s92;->x:I

    .line 129
    .line 130
    aget v9, v7, v8

    .line 131
    .line 132
    iput v9, v3, Lׅ/s92;->y:I

    .line 133
    .line 134
    const/4 v9, 0x1

    .line 135
    goto :goto_0

    .line 136
    :cond_6
    const-string v14, "bg_color_res"

    .line 137
    .line 138
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v14

    .line 142
    const v15, 0xffffff

    .line 143
    .line 144
    .line 145
    if-eqz v14, :cond_8

    .line 146
    .line 147
    invoke-static {v1, v2, v4, v7}, Lׅ/yy1;->Р(Landroid/util/JsonReader;Landroid/content/res/Resources;Ljava/lang/String;[I)I

    .line 148
    .line 149
    .line 150
    move-result v12

    .line 151
    iget v14, v3, Lׅ/s92;->x:I

    .line 152
    .line 153
    if-eqz v9, :cond_7

    .line 154
    .line 155
    and-int/2addr v12, v15

    .line 156
    and-int/2addr v13, v14

    .line 157
    or-int/2addr v12, v13

    .line 158
    :cond_7
    iput v12, v3, Lׅ/s92;->x:I

    .line 159
    .line 160
    aget v12, v7, v8

    .line 161
    .line 162
    iput v12, v3, Lׅ/s92;->y:I

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_8
    const-string v14, "text_color"

    .line 166
    .line 167
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v14

    .line 171
    if-eqz v14, :cond_9

    .line 172
    .line 173
    invoke-static {v1, v2, v4, v7}, Lׅ/yy1;->Р(Landroid/util/JsonReader;Landroid/content/res/Resources;Ljava/lang/String;[I)I

    .line 174
    .line 175
    .line 176
    move-result v12

    .line 177
    iput v12, v3, Lׅ/s92;->K:I

    .line 178
    .line 179
    aget v12, v7, v8

    .line 180
    .line 181
    iput v12, v3, Lׅ/s92;->H:I

    .line 182
    .line 183
    goto/16 :goto_0

    .line 184
    .line 185
    :cond_9
    const-string v14, "text_color_res"

    .line 186
    .line 187
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v14

    .line 191
    if-eqz v14, :cond_a

    .line 192
    .line 193
    invoke-static {v1, v2, v4, v7}, Lׅ/yy1;->Р(Landroid/util/JsonReader;Landroid/content/res/Resources;Ljava/lang/String;[I)I

    .line 194
    .line 195
    .line 196
    move-result v12

    .line 197
    iput v12, v3, Lׅ/s92;->K:I

    .line 198
    .line 199
    aget v12, v7, v8

    .line 200
    .line 201
    iput v12, v3, Lׅ/s92;->H:I

    .line 202
    .line 203
    goto/16 :goto_0

    .line 204
    .line 205
    :cond_a
    const-string v14, "icons_color"

    .line 206
    .line 207
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v14

    .line 211
    if-eqz v14, :cond_b

    .line 212
    .line 213
    invoke-static {v1, v2, v4, v7}, Lׅ/yy1;->Р(Landroid/util/JsonReader;Landroid/content/res/Resources;Ljava/lang/String;[I)I

    .line 214
    .line 215
    .line 216
    move-result v10

    .line 217
    iput v10, v3, Lׅ/s92;->Р:I

    .line 218
    .line 219
    aget v10, v7, v8

    .line 220
    .line 221
    iput v10, v3, Lׅ/s92;->P:I

    .line 222
    .line 223
    const/4 v10, 0x1

    .line 224
    goto/16 :goto_0

    .line 225
    .line 226
    :cond_b
    const-string v14, "icons_color_res"

    .line 227
    .line 228
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v14

    .line 232
    if-eqz v14, :cond_d

    .line 233
    .line 234
    invoke-static {v1, v2, v4, v7}, Lׅ/yy1;->Р(Landroid/util/JsonReader;Landroid/content/res/Resources;Ljava/lang/String;[I)I

    .line 235
    .line 236
    .line 237
    move-result v12

    .line 238
    iget v14, v3, Lׅ/s92;->Р:I

    .line 239
    .line 240
    if-eqz v10, :cond_c

    .line 241
    .line 242
    and-int/2addr v12, v15

    .line 243
    and-int/2addr v13, v14

    .line 244
    or-int/2addr v12, v13

    .line 245
    :cond_c
    iput v12, v3, Lׅ/s92;->Р:I

    .line 246
    .line 247
    aget v12, v7, v8

    .line 248
    .line 249
    iput v12, v3, Lׅ/s92;->P:I

    .line 250
    .line 251
    goto/16 :goto_0

    .line 252
    .line 253
    :cond_d
    const-string v14, "font_size"

    .line 254
    .line 255
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v14

    .line 259
    if-eqz v14, :cond_e

    .line 260
    .line 261
    invoke-static {v1, v6, v6}, Lׅ/yy1;->P(Landroid/util/JsonReader;Lׅ/s92;Ljava/lang/String;)I

    .line 262
    .line 263
    .line 264
    move-result v12

    .line 265
    iput v12, v3, Lׅ/s92;->O:I

    .line 266
    .line 267
    goto/16 :goto_0

    .line 268
    .line 269
    :cond_e
    const-string v14, "font_family"

    .line 270
    .line 271
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    move-result v14

    .line 275
    if-eqz v14, :cond_f

    .line 276
    .line 277
    invoke-static {v1, v6, v6}, Lׅ/yy1;->P(Landroid/util/JsonReader;Lׅ/s92;Ljava/lang/String;)I

    .line 278
    .line 279
    .line 280
    move-result v12

    .line 281
    iput v12, v3, Lׅ/s92;->О:I

    .line 282
    .line 283
    goto/16 :goto_0

    .line 284
    .line 285
    :cond_f
    const-string v14, "title_font_size"

    .line 286
    .line 287
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v14

    .line 291
    if-eqz v14, :cond_10

    .line 292
    .line 293
    invoke-static {v1, v6, v6}, Lׅ/yy1;->P(Landroid/util/JsonReader;Lׅ/s92;Ljava/lang/String;)I

    .line 294
    .line 295
    .line 296
    move-result v12

    .line 297
    iput v12, v3, Lׅ/s92;->о:I

    .line 298
    .line 299
    goto/16 :goto_0

    .line 300
    .line 301
    :cond_10
    const-string v14, "shadow_alpha"

    .line 302
    .line 303
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v14

    .line 307
    if-eqz v14, :cond_11

    .line 308
    .line 309
    invoke-static {v1}, Lׅ/yy1;->р(Landroid/util/JsonReader;)I

    .line 310
    .line 311
    .line 312
    move-result v12

    .line 313
    and-int/lit16 v12, v12, 0xff

    .line 314
    .line 315
    iput v12, v3, Lׅ/s92;->р:I

    .line 316
    .line 317
    goto/16 :goto_0

    .line 318
    .line 319
    :cond_11
    const-string v14, "corner_radius"

    .line 320
    .line 321
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v14

    .line 325
    if-eqz v14, :cond_12

    .line 326
    .line 327
    invoke-static {v1}, Lׅ/yy1;->р(Landroid/util/JsonReader;)I

    .line 328
    .line 329
    .line 330
    move-result v12

    .line 331
    and-int/lit16 v12, v12, 0xff

    .line 332
    .line 333
    iput v12, v3, Lׅ/s92;->o:I

    .line 334
    .line 335
    goto/16 :goto_0

    .line 336
    .line 337
    :cond_12
    const-string v14, "aa_alpha"

    .line 338
    .line 339
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 340
    .line 341
    .line 342
    move-result v14

    .line 343
    if-eqz v14, :cond_13

    .line 344
    .line 345
    invoke-static {v1}, Lׅ/yy1;->р(Landroid/util/JsonReader;)I

    .line 346
    .line 347
    .line 348
    move-result v12

    .line 349
    and-int/lit16 v12, v12, 0xff

    .line 350
    .line 351
    iput v12, v3, Lׅ/s92;->p:I

    .line 352
    .line 353
    goto/16 :goto_0

    .line 354
    .line 355
    :cond_13
    const-string v14, "aa_corner_radius"

    .line 356
    .line 357
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    move-result v14

    .line 361
    if-eqz v14, :cond_14

    .line 362
    .line 363
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextInt()I

    .line 364
    .line 365
    .line 366
    move-result v12

    .line 367
    iput v12, v3, Lׅ/s92;->C:I

    .line 368
    .line 369
    goto/16 :goto_0

    .line 370
    .line 371
    :cond_14
    const-string v14, "padding_hor"

    .line 372
    .line 373
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 374
    .line 375
    .line 376
    move-result v14

    .line 377
    if-eqz v14, :cond_15

    .line 378
    .line 379
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextDouble()D

    .line 380
    .line 381
    .line 382
    move-result-wide v12

    .line 383
    double-to-float v12, v12

    .line 384
    iput v12, v3, Lׅ/s92;->С:F

    .line 385
    .line 386
    goto/16 :goto_0

    .line 387
    .line 388
    :cond_15
    const-string v14, "padding_ver"

    .line 389
    .line 390
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 391
    .line 392
    .line 393
    move-result v14

    .line 394
    if-eqz v14, :cond_16

    .line 395
    .line 396
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextDouble()D

    .line 397
    .line 398
    .line 399
    move-result-wide v12

    .line 400
    double-to-float v12, v12

    .line 401
    iput v12, v3, Lׅ/s92;->c:F

    .line 402
    .line 403
    goto/16 :goto_0

    .line 404
    .line 405
    :cond_16
    const-string v14, "padding_ver2"

    .line 406
    .line 407
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 408
    .line 409
    .line 410
    move-result v14

    .line 411
    if-eqz v14, :cond_17

    .line 412
    .line 413
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextDouble()D

    .line 414
    .line 415
    .line 416
    move-result-wide v12

    .line 417
    double-to-float v12, v12

    .line 418
    iput v12, v3, Lׅ/s92;->с:F

    .line 419
    .line 420
    goto/16 :goto_0

    .line 421
    .line 422
    :cond_17
    const-string v14, "text_align"

    .line 423
    .line 424
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 425
    .line 426
    .line 427
    move-result v14

    .line 428
    if-eqz v14, :cond_18

    .line 429
    .line 430
    invoke-static {v1}, Lׅ/yy1;->р(Landroid/util/JsonReader;)I

    .line 431
    .line 432
    .line 433
    move-result v12

    .line 434
    and-int/lit8 v12, v12, 0x3

    .line 435
    .line 436
    iput v12, v3, Lׅ/s92;->a:I

    .line 437
    .line 438
    goto/16 :goto_0

    .line 439
    .line 440
    :cond_18
    const-string v14, "theme"

    .line 441
    .line 442
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 443
    .line 444
    .line 445
    move-result v14

    .line 446
    if-eqz v14, :cond_19

    .line 447
    .line 448
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextInt()I

    .line 449
    .line 450
    .line 451
    move-result v12

    .line 452
    iput v12, v3, Lׅ/s92;->b:I

    .line 453
    .line 454
    goto/16 :goto_0

    .line 455
    .line 456
    :cond_19
    const-string v14, "button_color"

    .line 457
    .line 458
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 459
    .line 460
    .line 461
    move-result v14

    .line 462
    if-eqz v14, :cond_1a

    .line 463
    .line 464
    invoke-static {v1, v2, v4, v7}, Lׅ/yy1;->Р(Landroid/util/JsonReader;Landroid/content/res/Resources;Ljava/lang/String;[I)I

    .line 465
    .line 466
    .line 467
    move-result v11

    .line 468
    iput v11, v3, Lׅ/s92;->d:I

    .line 469
    .line 470
    aget v11, v7, v8

    .line 471
    .line 472
    iput v11, v3, Lׅ/s92;->e:I

    .line 473
    .line 474
    const/4 v11, 0x1

    .line 475
    goto/16 :goto_0

    .line 476
    .line 477
    :cond_1a
    const-string v14, "button_color_res"

    .line 478
    .line 479
    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 480
    .line 481
    .line 482
    move-result v14

    .line 483
    if-eqz v14, :cond_1c

    .line 484
    .line 485
    invoke-static {v1, v2, v4, v7}, Lׅ/yy1;->Р(Landroid/util/JsonReader;Landroid/content/res/Resources;Ljava/lang/String;[I)I

    .line 486
    .line 487
    .line 488
    move-result v12

    .line 489
    iget v14, v3, Lׅ/s92;->d:I

    .line 490
    .line 491
    if-eqz v11, :cond_1b

    .line 492
    .line 493
    and-int/2addr v12, v15

    .line 494
    and-int/2addr v13, v14

    .line 495
    or-int/2addr v12, v13

    .line 496
    :cond_1b
    iput v12, v3, Lׅ/s92;->d:I

    .line 497
    .line 498
    aget v12, v7, v8

    .line 499
    .line 500
    iput v12, v3, Lׅ/s92;->e:I

    .line 501
    .line 502
    goto/16 :goto_0

    .line 503
    .line 504
    :cond_1c
    if-eqz p2, :cond_1d

    .line 505
    .line 506
    const-string v13, "isModified"

    .line 507
    .line 508
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 509
    .line 510
    .line 511
    move-result v13

    .line 512
    if-eqz v13, :cond_1d

    .line 513
    .line 514
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 515
    .line 516
    .line 517
    move-result v12

    .line 518
    iput-boolean v12, v3, Lׅ/s92;->g:Z

    .line 519
    .line 520
    goto/16 :goto_0

    .line 521
    .line 522
    :cond_1d
    if-eqz p2, :cond_1f

    .line 523
    .line 524
    const-string v13, "path"

    .line 525
    .line 526
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 527
    .line 528
    .line 529
    move-result v12

    .line 530
    if-eqz v12, :cond_1f

    .line 531
    .line 532
    invoke-virtual {v1}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 533
    .line 534
    .line 535
    move-result-object v12

    .line 536
    sget-object v13, Landroid/util/JsonToken;->STRING:Landroid/util/JsonToken;

    .line 537
    .line 538
    if-ne v12, v13, :cond_1e

    .line 539
    .line 540
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v12

    .line 544
    iput-object v12, v3, Lׅ/s92;->f:Ljava/lang/String;

    .line 545
    .line 546
    goto/16 :goto_0

    .line 547
    .line 548
    :cond_1e
    sget-object v13, Landroid/util/JsonToken;->NULL:Landroid/util/JsonToken;

    .line 549
    .line 550
    if-ne v12, v13, :cond_1

    .line 551
    .line 552
    iput-object v6, v3, Lׅ/s92;->f:Ljava/lang/String;

    .line 553
    .line 554
    invoke-virtual {v1}, Landroid/util/JsonReader;->nextNull()V

    .line 555
    .line 556
    .line 557
    goto/16 :goto_0

    .line 558
    .line 559
    :cond_1f
    invoke-virtual {v1}, Landroid/util/JsonReader;->skipValue()V

    .line 560
    .line 561
    .line 562
    goto/16 :goto_0

    .line 563
    .line 564
    :cond_20
    iget v2, v3, Lׅ/s92;->d:I

    .line 565
    .line 566
    if-nez v2, :cond_22

    .line 567
    .line 568
    iget v2, v3, Lׅ/s92;->e:I

    .line 569
    .line 570
    if-nez v2, :cond_22

    .line 571
    .line 572
    iget v2, v3, Lׅ/s92;->b:I

    .line 573
    .line 574
    const/4 v4, 0x2

    .line 575
    if-ne v2, v4, :cond_21

    .line 576
    .line 577
    const/4 v13, -0x1

    .line 578
    :cond_21
    iput v13, v3, Lׅ/s92;->d:I

    .line 579
    .line 580
    :cond_22
    invoke-virtual {v1}, Landroid/util/JsonReader;->endObject()V

    .line 581
    .line 582
    .line 583
    return-object v3
.end method

.method public final g(Lׅ/s92;Ljava/lang/String;Ljava/io/File;Z)V
    .locals 8

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "BaseWidgetConfigure"

    .line 4
    .line 5
    const-string v2, "\n"

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/io/File;->exists()Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    iput-boolean v4, p1, Lׅ/s92;->g:Z

    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p1}, Lׅ/s92;->В()Lׅ/s92;

    .line 15
    .line 16
    .line 17
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_1

    .line 18
    iput-object p2, p1, Lׅ/s92;->B:Ljava/lang/String;

    .line 19
    .line 20
    const/4 p2, 0x1

    .line 21
    :try_start_1
    new-instance v5, Ljava/io/OutputStreamWriter;

    .line 22
    .line 23
    new-instance v6, Ljava/io/FileOutputStream;

    .line 24
    .line 25
    invoke-direct {v6, p3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 26
    .line 27
    .line 28
    sget-object v7, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 29
    .line 30
    invoke-direct {v5, v6, v7}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    .line 31
    .line 32
    .line 33
    invoke-static {v5, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->i(Ljava/io/Writer;Lׅ/s92;Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->c(Ljava/io/File;)Lׅ/s92;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    if-eqz v3, :cond_1

    .line 43
    .line 44
    :goto_0
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-ge v4, v3, :cond_1

    .line 51
    .line 52
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    check-cast v3, Lׅ/s92;

    .line 59
    .line 60
    iget-object v3, v3, Lׅ/s92;->f:Ljava/lang/String;

    .line 61
    .line 62
    if-eqz v3, :cond_0

    .line 63
    .line 64
    iget-object v5, p1, Lׅ/s92;->f:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    if-eqz v3, :cond_0

    .line 71
    .line 72
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-virtual {v3, v4, p1}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->a()V

    .line 78
    .line 79
    .line 80
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->G:Landroid/widget/Spinner;

    .line 81
    .line 82
    invoke-virtual {p1, v4}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :catch_0
    move-exception p1

    .line 87
    goto :goto_2

    .line 88
    :cond_0
    add-int/lit8 v4, v4, 0x1

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_1
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->А(Lׅ/s92;)V

    .line 92
    .line 93
    .line 94
    :cond_2
    :goto_1
    if-eqz p4, :cond_3

    .line 95
    .line 96
    new-instance p1, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 99
    .line 100
    .line 101
    const p4, 0x7f0809eb

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object p4

    .line 108
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {p3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p3

    .line 118
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 130
    .line 131
    .line 132
    :cond_3
    return-void

    .line 133
    :goto_2
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 134
    .line 135
    .line 136
    new-instance p3, Ljava/lang/StringBuilder;

    .line 137
    .line 138
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 139
    .line 140
    .line 141
    const p4, 0x7f080277

    .line 142
    .line 143
    .line 144
    invoke-virtual {p0, p4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p4

    .line 148
    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {p3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 159
    .line 160
    .line 161
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    invoke-static {p0, p1, p2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 170
    .line 171
    .line 172
    return-void

    .line 173
    :catch_1
    move-exception p1

    .line 174
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 175
    .line 176
    .line 177
    return-void
.end method

.method public getActivityForAlertDialogSupport()Landroid/app/Activity;
    .locals 0

    .line 1
    return-object p0
.end method

.method public getActivityHelper()Lׅ/l2;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->i:Lׅ/l2;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAlertDialogBuilder()Lcom/maxmpz/widget/PseudoAlertDialogAPI$BuilderAPI;
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public getAlertDialogSupport()Lׅ/l81;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->j:Lcom/maxmpz/widget/app/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/maxmpz/widget/app/B;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/maxmpz/widget/app/B;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->j:Lcom/maxmpz/widget/app/B;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->j:Lcom/maxmpz/widget/app/B;

    .line 13
    .line 14
    return-object v0
.end method

.method public getCurrentStyle()Lׅ/s92;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget v0, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lׅ/s92;

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    return-object v0
.end method

.method public getLayoutInflater()Landroid/view/LayoutInflater;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->e0:Lׅ/v81;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/v81;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/v81;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->e0:Lׅ/v81;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->e0:Lׅ/v81;

    .line 13
    .line 14
    return-object v0
.end method

.method public getResources()Landroid/content/res/Resources;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->d0:Landroid/content/res/Resources;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public getSystemService(Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    .line 1
    const-string v0, "layout_inflater"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-super {p0, p1}, Landroid/app/Activity;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public getWidgetStyle(I)Lׅ/s92;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lׅ/s92;

    .line 8
    .line 9
    return-object p1
.end method

.method public final h(Lׅ/s92;)V
    .locals 3

    .line 1
    iget-boolean v0, p1, Lׅ/s92;->g:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p1, Lׅ/s92;->g:Z

    .line 7
    .line 8
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->I:Lׅ/vf;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/widget/ArrayAdapter;->notifyDataSetChanged()V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l0:Lׅ/xf;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k0:Lׅ/xf;

    .line 21
    .line 22
    invoke-virtual {p1, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    int-to-long v1, v1

    .line 27
    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final j(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ge p1, v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lׅ/s92;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 25
    .line 26
    .line 27
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    iput-boolean v2, v1, Landroidx/viewpager/widget/ViewPager;->c:Z

    .line 31
    .line 32
    invoke-virtual {v1, p1, v2, v0, v2}, Landroidx/viewpager/widget/ViewPager;->b(IIZZ)V

    .line 33
    .line 34
    .line 35
    new-instance p1, Lׅ/Н;

    .line 36
    .line 37
    const/16 v0, 0xc

    .line 38
    .line 39
    invoke-direct {p1, v0, p0}, Lׅ/Н;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    const-wide/16 v0, 0xc8

    .line 43
    .line 44
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 45
    .line 46
    invoke-virtual {v3, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void
.end method

.method public final k(IZ)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget p2, v0, Lׅ/s92;->A:I

    .line 10
    .line 11
    or-int/2addr p1, p2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget p2, v0, Lׅ/s92;->A:I

    .line 14
    .line 15
    not-int p1, p1

    .line 16
    and-int/2addr p1, p2

    .line 17
    :goto_0
    iput p1, v0, Lׅ/s92;->A:I

    .line 18
    .line 19
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final l(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->R:I

    .line 4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->R:I

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->R:I

    .line 11
    .line 12
    add-int/lit8 p1, p1, -0x1

    .line 13
    .line 14
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->R:I

    .line 15
    .line 16
    if-gez p1, :cond_1

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->R:I

    .line 20
    .line 21
    :cond_1
    return-void
.end method

.method public final m(Landroid/widget/Spinner;I)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getSelectedItemPosition()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eq v0, p2, :cond_0

    .line 6
    .line 7
    if-ltz p2, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/widget/AdapterView;->getCount()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-ge p2, v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->c0:Ljava/lang/Object;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p2}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
.end method

.method public final n(I)V
    .locals 1

    .line 1
    and-int/lit8 p1, p1, 0x3

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput p1, v0, Lׅ/s92;->a:I

    .line 10
    .line 11
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 12
    .line 13
    iget p1, p1, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 14
    .line 15
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D(ILׅ/s92;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public o(Landroid/view/ViewGroup;)V
    .locals 8

    .line 1
    const v0, 0x7f0d034f

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->M:Lׅ/bg;

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v1, Landroid/widget/Button;

    .line 14
    .line 15
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v3, v3, v2, v3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const v1, 0x7f0d0350

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Landroid/widget/SeekBar;

    .line 29
    .line 30
    invoke-virtual {v1, p0}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    .line 31
    .line 32
    .line 33
    const v1, 0x7f0d048e

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Landroid/widget/CompoundButton;

    .line 41
    .line 42
    invoke-virtual {v1, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 43
    .line 44
    .line 45
    const v1, 0x7f0d0526

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Landroid/widget/CompoundButton;

    .line 53
    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    invoke-virtual {v1, p0}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 57
    .line 58
    .line 59
    :cond_1
    sget-boolean v1, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->O:Z

    .line 60
    .line 61
    const v2, 0x7f0d0507

    .line 62
    .line 63
    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->N:Lׅ/bg;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    check-cast v0, Landroid/widget/Button;

    .line 75
    .line 76
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v3, v3, v1, v3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 80
    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    if-eqz v0, :cond_3

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lׅ/f30;

    .line 94
    .line 95
    const/high16 v1, 0x3f000000    # 0.5f

    .line 96
    .line 97
    iput v1, v0, Lׅ/f30;->Н:F

    .line 98
    .line 99
    :cond_3
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    const/16 v1, 0x8

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 106
    .line 107
    .line 108
    :cond_4
    :goto_0
    const/4 v6, 0x0

    .line 109
    const/4 v7, 0x0

    .line 110
    const v4, 0x7f0d0354

    .line 111
    .line 112
    .line 113
    const v5, 0x7f0f0093

    .line 114
    .line 115
    .line 116
    move-object v2, p0

    .line 117
    move-object v3, p1

    .line 118
    invoke-virtual/range {v2 .. v7}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->С(Landroid/view/ViewGroup;IIILjava/lang/String;)V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public onBackPressed()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Х()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Lׅ/jn;->onBackPressed()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onCheckedChanged(Landroid/view/View;ZZ)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    .line 2
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->O(IZ)V

    return-void
.end method

.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 0

    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->O(IZ)V

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getId()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    const v3, 0x7f0d0507

    .line 9
    .line 10
    .line 11
    const v4, 0x7f0d034f

    .line 12
    .line 13
    .line 14
    const v5, 0x7f0d036b

    .line 15
    .line 16
    .line 17
    const v6, 0x7f0d0361

    .line 18
    .line 19
    .line 20
    if-eq v1, v6, :cond_3

    .line 21
    .line 22
    if-eq v1, v5, :cond_3

    .line 23
    .line 24
    if-eq v1, v4, :cond_3

    .line 25
    .line 26
    if-ne v1, v3, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const v3, 0x7f0d035e

    .line 30
    .line 31
    .line 32
    if-ne v1, v3, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Х()V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_1
    const v3, 0x7f0d035d

    .line 39
    .line 40
    .line 41
    if-ne v1, v3, :cond_8

    .line 42
    .line 43
    iget-boolean v1, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w:Z

    .line 44
    .line 45
    if-eqz v1, :cond_2

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->t(Z)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_2
    invoke-virtual {v0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->s(Z)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    :goto_0
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    const v8, 0x7f040044

    .line 60
    .line 61
    .line 62
    const/4 v9, 0x0

    .line 63
    invoke-virtual {v7, v8, v9}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    move-object v15, v7

    .line 68
    check-cast v15, Lcom/maxmpz/widget/base/FastLayout;

    .line 69
    .line 70
    invoke-virtual {v15}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    const v7, 0x7f0d0351

    .line 75
    .line 76
    .line 77
    invoke-virtual {v15, v7}, Lcom/maxmpz/widget/base/FastLayout;->l1(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    check-cast v7, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;

    .line 82
    .line 83
    new-instance v8, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 84
    .line 85
    invoke-direct {v8, v0}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;-><init>(Lׅ/m81;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v8, v9}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    new-instance v10, Lׅ/pf;

    .line 93
    .line 94
    invoke-direct {v10, v0, v1, v7}, Lׅ/pf;-><init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;ILcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;)V

    .line 95
    .line 96
    .line 97
    const v12, 0x7f080001

    .line 98
    .line 99
    .line 100
    invoke-virtual {v8, v12, v10}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPositiveButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    new-instance v10, Lׅ/qf;

    .line 105
    .line 106
    const/4 v12, 0x0

    .line 107
    invoke-direct {v10, v12}, Lׅ/qf;-><init>(I)V

    .line 108
    .line 109
    .line 110
    const v13, 0x7f080169

    .line 111
    .line 112
    .line 113
    invoke-virtual {v8, v13, v10}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setNegativeButton(ILandroid/content/DialogInterface$OnClickListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 114
    .line 115
    .line 116
    move-result-object v8

    .line 117
    invoke-virtual {v8, v2}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setCustomNoPadding(Z)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 118
    .line 119
    .line 120
    move-result-object v8

    .line 121
    const/16 v10, 0x10

    .line 122
    .line 123
    invoke-virtual {v8, v10}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setPreferGravity(I)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 124
    .line 125
    .line 126
    move-result-object v8

    .line 127
    invoke-virtual {v8, v15}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setView(Landroid/view/View;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    new-instance v10, Lׅ/ja;

    .line 132
    .line 133
    const/4 v13, 0x2

    .line 134
    invoke-direct {v10, v13, v0}, Lׅ/ja;-><init>(ILjava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v8, v10}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    new-instance v10, Lcom/maxmpz/widget/base/ScrollingBehavior;

    .line 142
    .line 143
    const/4 v14, 0x2

    .line 144
    const/4 v13, 0x0

    .line 145
    const/16 v16, 0x2

    .line 146
    .line 147
    const/4 v14, 0x0

    .line 148
    const/16 v17, 0x0

    .line 149
    .line 150
    const/4 v12, 0x0

    .line 151
    const/4 v9, 0x2

    .line 152
    invoke-direct/range {v10 .. v15}, Lcom/maxmpz/widget/base/ScrollingBehavior;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILandroid/view/View;)V

    .line 153
    .line 154
    .line 155
    iput-boolean v2, v10, Lׅ/gn1;->C:Z

    .line 156
    .line 157
    new-instance v10, Lׅ/f30;

    .line 158
    .line 159
    const/4 v11, -0x1

    .line 160
    const/4 v12, -0x2

    .line 161
    invoke-direct {v10, v11, v12}, Lׅ/f30;-><init>(II)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v15, v10}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog$Builder;->create()Lcom/maxmpz/widget/app/PseudoAlertDialog;

    .line 168
    .line 169
    .line 170
    move-result-object v8

    .line 171
    invoke-virtual {v8}, Lcom/maxmpz/widget/app/PseudoAlertDialog;->show()V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 175
    .line 176
    .line 177
    move-result-object v8

    .line 178
    if-eqz v8, :cond_8

    .line 179
    .line 180
    if-ne v1, v6, :cond_4

    .line 181
    .line 182
    iget v1, v8, Lׅ/s92;->x:I

    .line 183
    .line 184
    iget v3, v8, Lׅ/s92;->y:I

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_4
    if-ne v1, v5, :cond_5

    .line 188
    .line 189
    iget v1, v8, Lׅ/s92;->K:I

    .line 190
    .line 191
    iget v3, v8, Lׅ/s92;->H:I

    .line 192
    .line 193
    goto :goto_1

    .line 194
    :cond_5
    if-ne v1, v4, :cond_6

    .line 195
    .line 196
    iget v1, v8, Lׅ/s92;->Р:I

    .line 197
    .line 198
    iget v3, v8, Lׅ/s92;->P:I

    .line 199
    .line 200
    goto :goto_1

    .line 201
    :cond_6
    if-ne v1, v3, :cond_7

    .line 202
    .line 203
    iget v1, v8, Lׅ/s92;->d:I

    .line 204
    .line 205
    iget v3, v8, Lׅ/s92;->e:I

    .line 206
    .line 207
    :goto_1
    filled-new-array {v1, v3}, [I

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    goto :goto_2

    .line 212
    :cond_7
    const/4 v1, 0x0

    .line 213
    :goto_2
    if-eqz v1, :cond_8

    .line 214
    .line 215
    array-length v3, v1

    .line 216
    if-ne v3, v9, :cond_8

    .line 217
    .line 218
    aget v3, v1, v17

    .line 219
    .line 220
    aget v1, v1, v2

    .line 221
    .line 222
    const/16 v2, 0xc

    .line 223
    .line 224
    invoke-static {v7, v3, v1, v2}, Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;->x1(Lcom/maxmpz/audioplayer/widget/AmbilwarnaLayout;III)V

    .line 225
    .line 226
    .line 227
    :cond_8
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "appWidgetId"

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    iput v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 13
    .line 14
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v4, 0x1d

    .line 17
    .line 18
    const/4 v5, -0x1

    .line 19
    const/4 v6, 0x1

    .line 20
    if-ge v3, v4, :cond_0

    .line 21
    .line 22
    const-string v4, "redirect"

    .line 23
    .line 24
    invoke-virtual {v0, v4, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v7

    .line 28
    if-nez v7, :cond_0

    .line 29
    .line 30
    invoke-super {p0, p1}, Lׅ/f60;->onCreate(Landroid/os/Bundle;)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Landroid/content/Intent;

    .line 34
    .line 35
    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    .line 36
    .line 37
    .line 38
    iget v2, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 39
    .line 40
    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v5, p1}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v4, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 50
    .line 51
    .line 52
    new-instance p1, Lׅ/ka;

    .line 53
    .line 54
    invoke-direct {p1, p0, v6, v0}, Lׅ/ka;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    const-wide/16 v0, 0x2ee

    .line 58
    .line 59
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 60
    .line 61
    invoke-virtual {v2, p1, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    const v4, 0x7f0d0353

    .line 70
    .line 71
    .line 72
    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getResourcePackageName(I)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->b0:Ljava/lang/String;

    .line 77
    .line 78
    const v0, 0x7f040249

    .line 79
    .line 80
    .line 81
    const v4, 0x7f04024a

    .line 82
    .line 83
    .line 84
    const v7, 0x7f040248

    .line 85
    .line 86
    .line 87
    const v8, 0x7f04024b

    .line 88
    .line 89
    .line 90
    filled-new-array {v7, v8, v0, v4}, [I

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Y:[I

    .line 95
    .line 96
    const v0, 0x7f08013f

    .line 97
    .line 98
    .line 99
    const v4, 0x7f0804ad

    .line 100
    .line 101
    .line 102
    const v7, 0x7f080105

    .line 103
    .line 104
    .line 105
    const v8, 0x7f080a2f

    .line 106
    .line 107
    .line 108
    filled-new-array {v7, v8, v0, v4}, [I

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->W:[I

    .line 113
    .line 114
    invoke-virtual {p0, v6}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getResources()Landroid/content/res/Resources;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 126
    .line 127
    .line 128
    move-result-object v7

    .line 129
    invoke-virtual {v4}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 130
    .line 131
    .line 132
    move-result-object v8

    .line 133
    iget v9, v8, Landroid/content/res/Configuration;->screenLayout:I

    .line 134
    .line 135
    and-int/lit8 v9, v9, 0xf

    .line 136
    .line 137
    if-eq v9, v6, :cond_1

    .line 138
    .line 139
    iget v9, v8, Landroid/content/res/Configuration;->orientation:I

    .line 140
    .line 141
    const/4 v10, 0x2

    .line 142
    if-ne v9, v10, :cond_2

    .line 143
    .line 144
    iget v8, v8, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 145
    .line 146
    const/16 v9, 0x190

    .line 147
    .line 148
    if-ge v8, v9, :cond_2

    .line 149
    .line 150
    :cond_1
    const/16 v8, 0x400

    .line 151
    .line 152
    invoke-virtual {v0, v8}, Landroid/view/Window;->addFlags(I)V

    .line 153
    .line 154
    .line 155
    :cond_2
    const/16 v8, 0x23

    .line 156
    .line 157
    if-lt v3, v8, :cond_3

    .line 158
    .line 159
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 160
    .line 161
    .line 162
    move-result-object v9

    .line 163
    const/4 v10, 0x3

    .line 164
    invoke-static {v9, v10}, Lׅ/l;->A(Landroid/view/WindowManager$LayoutParams;I)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v0, v6}, Landroid/view/Window;->setNavigationBarContrastEnforced(Z)V

    .line 168
    .line 169
    .line 170
    :cond_3
    invoke-static {p0}, Lׅ/x92;->B(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 175
    .line 176
    const v0, 0x7f0801db

    .line 177
    .line 178
    .line 179
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setTitle(I)V

    .line 180
    .line 181
    .line 182
    iget v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 183
    .line 184
    const-string v9, "BaseWidgetConfigure"

    .line 185
    .line 186
    if-nez v0, :cond_4

    .line 187
    .line 188
    new-instance v0, Ljava/lang/Exception;

    .line 189
    .line 190
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    .line 191
    .line 192
    .line 193
    const-string v10, "AppWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID"

    .line 194
    .line 195
    invoke-static {v9, v10, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 196
    .line 197
    .line 198
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 199
    .line 200
    .line 201
    :cond_4
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->q()V

    .line 202
    .line 203
    .line 204
    invoke-super {p0, p1}, Lׅ/f60;->onCreate(Landroid/os/Bundle;)V

    .line 205
    .line 206
    .line 207
    new-instance v0, Landroid/content/Intent;

    .line 208
    .line 209
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 210
    .line 211
    .line 212
    iget v10, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 213
    .line 214
    invoke-virtual {v0, v1, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 215
    .line 216
    .line 217
    invoke-virtual {p0, v5, v0}, Landroid/app/Activity;->setResult(ILandroid/content/Intent;)V

    .line 218
    .line 219
    .line 220
    const v0, 0x7f040247

    .line 221
    .line 222
    .line 223
    invoke-virtual {p0, v0}, Lׅ/jn;->setContentView(I)V

    .line 224
    .line 225
    .line 226
    const v0, 0x7f0d021d

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0, v0}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 230
    .line 231
    .line 232
    move-result-object v0

    .line 233
    check-cast v0, Lcom/maxmpz/widget/base/FastLayout;

    .line 234
    .line 235
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Q:Lcom/maxmpz/widget/base/FastLayout;

    .line 236
    .line 237
    const v1, 0x7f0d035a

    .line 238
    .line 239
    .line 240
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    check-cast v1, Landroid/view/ViewGroup;

    .line 245
    .line 246
    if-lt v3, v8, :cond_5

    .line 247
    .line 248
    new-instance v3, Landroid/graphics/Rect;

    .line 249
    .line 250
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 255
    .line 256
    .line 257
    move-result v8

    .line 258
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 259
    .line 260
    .line 261
    move-result v10

    .line 262
    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    .line 263
    .line 264
    .line 265
    move-result v11

    .line 266
    invoke-direct {v3, v5, v8, v10, v11}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 267
    .line 268
    .line 269
    new-instance v5, Lׅ/uf;

    .line 270
    .line 271
    invoke-direct {v5, v0, v1, v3}, Lׅ/uf;-><init>(Lcom/maxmpz/widget/base/FastLayout;Landroid/view/ViewGroup;Landroid/graphics/Rect;)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnApplyWindowInsetsListener(Landroid/view/View$OnApplyWindowInsetsListener;)V

    .line 275
    .line 276
    .line 277
    :cond_5
    const v1, 0x7f0d035e

    .line 278
    .line 279
    .line 280
    invoke-virtual {p0, v1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 285
    .line 286
    .line 287
    invoke-static {v7}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->о(Landroid/util/DisplayMetrics;)Lׅ/bg;

    .line 288
    .line 289
    .line 290
    move-result-object v1

    .line 291
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->J:Lׅ/bg;

    .line 292
    .line 293
    invoke-static {v7}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->о(Landroid/util/DisplayMetrics;)Lׅ/bg;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->L:Lׅ/bg;

    .line 298
    .line 299
    invoke-static {v7}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->о(Landroid/util/DisplayMetrics;)Lׅ/bg;

    .line 300
    .line 301
    .line 302
    move-result-object v1

    .line 303
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->M:Lׅ/bg;

    .line 304
    .line 305
    invoke-static {v7}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->о(Landroid/util/DisplayMetrics;)Lׅ/bg;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->N:Lׅ/bg;

    .line 310
    .line 311
    invoke-virtual {p0}, Lׅ/jn;->getLastCustomNonConfigurationInstance()Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    instance-of v3, v1, Ljava/util/ArrayList;

    .line 316
    .line 317
    if-eqz v3, :cond_6

    .line 318
    .line 319
    check-cast v1, Ljava/util/ArrayList;

    .line 320
    .line 321
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 322
    .line 323
    goto :goto_0

    .line 324
    :cond_6
    if-eqz p1, :cond_7

    .line 325
    .line 326
    const-string v1, "widgetStylesJson"

    .line 327
    .line 328
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 333
    .line 334
    .line 335
    move-result v3

    .line 336
    if-nez v3, :cond_7

    .line 337
    .line 338
    new-instance v3, Ljava/io/StringReader;

    .line 339
    .line 340
    invoke-direct {v3, v1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p0, v3, v6}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->с(Ljava/io/Reader;Z)Ljava/util/ArrayList;

    .line 344
    .line 345
    .line 346
    move-result-object v1

    .line 347
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 348
    .line 349
    :cond_7
    :goto_0
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 350
    .line 351
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 352
    .line 353
    if-nez v1, :cond_9

    .line 354
    .line 355
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 356
    .line 357
    new-instance v5, Ljava/lang/StringBuilder;

    .line 358
    .line 359
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 360
    .line 361
    .line 362
    iget v8, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 363
    .line 364
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 365
    .line 366
    .line 367
    const-string v8, "flags"

    .line 368
    .line 369
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 370
    .line 371
    .line 372
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v5

    .line 376
    invoke-interface {v1, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 377
    .line 378
    .line 379
    move-result v1

    .line 380
    if-nez v1, :cond_8

    .line 381
    .line 382
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 383
    .line 384
    new-instance v5, Ljava/lang/StringBuilder;

    .line 385
    .line 386
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 387
    .line 388
    .line 389
    iget v8, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 390
    .line 391
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    const-string v8, "shadow"

    .line 395
    .line 396
    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 397
    .line 398
    .line 399
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    invoke-interface {v1, v5}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 404
    .line 405
    .line 406
    move-result v1

    .line 407
    if-eqz v1, :cond_9

    .line 408
    .line 409
    :cond_8
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 410
    .line 411
    iget v5, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 412
    .line 413
    invoke-virtual {v3, p0, v1, v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->c(Landroid/content/Context;Landroid/content/SharedPreferences;I)Lׅ/s92;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    const v5, 0x7f080861

    .line 418
    .line 419
    .line 420
    invoke-virtual {p0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v5

    .line 424
    iput-object v5, v1, Lׅ/s92;->B:Ljava/lang/String;

    .line 425
    .line 426
    iput-boolean v6, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->V:Z

    .line 427
    .line 428
    goto :goto_1

    .line 429
    :cond_9
    const/4 v1, 0x0

    .line 430
    :goto_1
    invoke-virtual {p0}, Landroid/app/Activity;->getActionBar()Landroid/app/ActionBar;

    .line 431
    .line 432
    .line 433
    move-result-object v5

    .line 434
    const v6, 0x7f040251

    .line 435
    .line 436
    .line 437
    invoke-virtual {v5, v6}, Landroid/app/ActionBar;->setCustomView(I)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v5}, Landroid/app/ActionBar;->getCustomView()Landroid/view/View;

    .line 441
    .line 442
    .line 443
    move-result-object v6

    .line 444
    check-cast v6, Landroid/widget/Spinner;

    .line 445
    .line 446
    iput-object v6, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->G:Landroid/widget/Spinner;

    .line 447
    .line 448
    const/16 v6, 0x10

    .line 449
    .line 450
    invoke-virtual {v5, v6}, Landroid/app/ActionBar;->setDisplayOptions(I)V

    .line 451
    .line 452
    .line 453
    iget-object v5, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->G:Landroid/widget/Spinner;

    .line 454
    .line 455
    new-instance v6, Ljava/lang/Object;

    .line 456
    .line 457
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v5, v6}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 461
    .line 462
    .line 463
    iget v5, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D:I

    .line 464
    .line 465
    if-eqz v5, :cond_c

    .line 466
    .line 467
    iget-object v5, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 468
    .line 469
    if-nez v5, :cond_c

    .line 470
    .line 471
    :try_start_0
    new-instance v5, Ljava/io/InputStreamReader;

    .line 472
    .line 473
    iget v6, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D:I

    .line 474
    .line 475
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 476
    .line 477
    .line 478
    move-result-object v4

    .line 479
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 480
    .line 481
    invoke-direct {v5, v4, v6}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    .line 482
    .line 483
    .line 484
    invoke-virtual {p0, v5, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->с(Ljava/io/Reader;Z)Ljava/util/ArrayList;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    iput-object v4, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 489
    .line 490
    goto :goto_2

    .line 491
    :catch_0
    move-exception v4

    .line 492
    new-instance v5, Ljava/lang/StringBuilder;

    .line 493
    .line 494
    const-string v6, "mWidgetStyleJsonResId="

    .line 495
    .line 496
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    iget v6, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D:I

    .line 500
    .line 501
    invoke-static {p0, v6}, Lcom/maxmpz/utils/AUtils;->h(Landroid/content/Context;I)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v6

    .line 505
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 506
    .line 507
    .line 508
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 509
    .line 510
    .line 511
    move-result-object v5

    .line 512
    invoke-static {v9, v5, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 513
    .line 514
    .line 515
    :goto_2
    iget-object v4, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 516
    .line 517
    if-nez v4, :cond_a

    .line 518
    .line 519
    new-instance v4, Ljava/util/ArrayList;

    .line 520
    .line 521
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 522
    .line 523
    .line 524
    iput-object v4, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 525
    .line 526
    :cond_a
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->р()Ljava/io/File;

    .line 527
    .line 528
    .line 529
    move-result-object v4

    .line 530
    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    .line 531
    .line 532
    .line 533
    move-result v5

    .line 534
    if-eqz v5, :cond_c

    .line 535
    .line 536
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->с()Lׅ/s92;

    .line 537
    .line 538
    .line 539
    move-result-object v5

    .line 540
    invoke-virtual {v5}, Lׅ/s92;->A()Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v5

    .line 544
    new-instance v6, Lׅ/sf;

    .line 545
    .line 546
    invoke-direct {v6, v5}, Lׅ/sf;-><init>(Ljava/lang/String;)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v4, v6}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    .line 550
    .line 551
    .line 552
    move-result-object v4

    .line 553
    if-eqz v4, :cond_c

    .line 554
    .line 555
    array-length v5, v4

    .line 556
    const/4 v6, 0x0

    .line 557
    :goto_3
    if-ge v6, v5, :cond_c

    .line 558
    .line 559
    aget-object v8, v4, v6

    .line 560
    .line 561
    invoke-virtual {p0, v8}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->c(Ljava/io/File;)Lׅ/s92;

    .line 562
    .line 563
    .line 564
    move-result-object v8

    .line 565
    if-eqz v8, :cond_b

    .line 566
    .line 567
    iget-object v10, v8, Lׅ/s92;->B:Ljava/lang/String;

    .line 568
    .line 569
    invoke-static {v10}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 570
    .line 571
    .line 572
    move-result v10

    .line 573
    if-nez v10, :cond_b

    .line 574
    .line 575
    iget-object v10, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 576
    .line 577
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 578
    .line 579
    .line 580
    :cond_b
    add-int/lit8 v6, v6, 0x1

    .line 581
    .line 582
    goto :goto_3

    .line 583
    :cond_c
    iget-object v4, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 584
    .line 585
    if-nez v4, :cond_d

    .line 586
    .line 587
    new-instance v4, Ljava/util/ArrayList;

    .line 588
    .line 589
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 590
    .line 591
    .line 592
    iput-object v4, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 593
    .line 594
    :cond_d
    iget-object v4, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 595
    .line 596
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 597
    .line 598
    .line 599
    move-result v4

    .line 600
    if-nez v4, :cond_e

    .line 601
    .line 602
    new-instance v4, Ljava/lang/StringBuilder;

    .line 603
    .line 604
    const-string v5, "Failed to get styles for "

    .line 605
    .line 606
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 607
    .line 608
    .line 609
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 610
    .line 611
    .line 612
    const-string v5, ", using empty style"

    .line 613
    .line 614
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 615
    .line 616
    .line 617
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 618
    .line 619
    .line 620
    move-result-object v4

    .line 621
    invoke-static {v9, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 622
    .line 623
    .line 624
    iget-object v4, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 625
    .line 626
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->с()Lׅ/s92;

    .line 627
    .line 628
    .line 629
    move-result-object v3

    .line 630
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 631
    .line 632
    .line 633
    :cond_e
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 634
    .line 635
    if-eqz v3, :cond_10

    .line 636
    .line 637
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 638
    .line 639
    .line 640
    move-result v3

    .line 641
    if-lez v3, :cond_10

    .line 642
    .line 643
    if-eqz v1, :cond_f

    .line 644
    .line 645
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 646
    .line 647
    invoke-virtual {v3, v2, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 648
    .line 649
    .line 650
    :cond_f
    const/high16 v1, 0x41000000    # 8.0f

    .line 651
    .line 652
    iget v3, v7, Landroid/util/DisplayMetrics;->density:F

    .line 653
    .line 654
    mul-float v3, v3, v1

    .line 655
    .line 656
    const/high16 v1, 0x3f000000    # 0.5f

    .line 657
    .line 658
    add-float/2addr v3, v1

    .line 659
    float-to-int v1, v3

    .line 660
    new-instance v3, Lׅ/vf;

    .line 661
    .line 662
    new-instance v4, Ljava/util/ArrayList;

    .line 663
    .line 664
    iget-object v5, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 665
    .line 666
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 667
    .line 668
    .line 669
    invoke-direct {v3, p0, v4, v1}, Lׅ/vf;-><init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;Ljava/util/ArrayList;I)V

    .line 670
    .line 671
    .line 672
    iput-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->I:Lׅ/vf;

    .line 673
    .line 674
    const v1, 0x7f040250

    .line 675
    .line 676
    .line 677
    invoke-virtual {v3, v1}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 678
    .line 679
    .line 680
    :cond_10
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 681
    .line 682
    .line 683
    const v1, 0x7f0d0801

    .line 684
    .line 685
    .line 686
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 687
    .line 688
    .line 689
    move-result-object v1

    .line 690
    check-cast v1, Landroidx/viewpager/widget/ViewPager;

    .line 691
    .line 692
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 693
    .line 694
    new-instance v1, Lׅ/u92;

    .line 695
    .line 696
    invoke-virtual {p0}, Lׅ/f60;->getSupportFragmentManager()Landroidx/fragment/app/A;

    .line 697
    .line 698
    .line 699
    move-result-object v3

    .line 700
    iget-object v4, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 701
    .line 702
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 703
    .line 704
    .line 705
    move-result v4

    .line 706
    invoke-direct {v1, v3, v4}, Lׅ/u92;-><init>(Landroidx/fragment/app/A;I)V

    .line 707
    .line 708
    .line 709
    iput-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/u92;

    .line 710
    .line 711
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 712
    .line 713
    invoke-virtual {v3, v1}, Landroidx/viewpager/widget/ViewPager;->с(Lׅ/w60;)V

    .line 714
    .line 715
    .line 716
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h0:Lׅ/wf;

    .line 717
    .line 718
    if-eqz p1, :cond_11

    .line 719
    .line 720
    const-string v3, "currentStyleIndex"

    .line 721
    .line 722
    invoke-virtual {p1, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 723
    .line 724
    .line 725
    move-result p1

    .line 726
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->j(I)V

    .line 727
    .line 728
    .line 729
    goto :goto_4

    .line 730
    :cond_11
    invoke-virtual {v1, v2}, Lׅ/wf;->А(I)V

    .line 731
    .line 732
    .line 733
    const/4 p1, 0x0

    .line 734
    :goto_4
    const v3, 0x7f0d0358

    .line 735
    .line 736
    .line 737
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 738
    .line 739
    .line 740
    move-result-object v0

    .line 741
    check-cast v0, Lׅ/h21;

    .line 742
    .line 743
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->S:Lׅ/h21;

    .line 744
    .line 745
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 746
    .line 747
    invoke-interface {v0, v3, p1}, Lׅ/h21;->X(Landroidx/viewpager/widget/ViewPager;I)V

    .line 748
    .line 749
    .line 750
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->S:Lׅ/h21;

    .line 751
    .line 752
    invoke-interface {p1, v1}, Lׅ/h21;->Х(Lׅ/wf;)V

    .line 753
    .line 754
    .line 755
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->G:Landroid/widget/Spinner;

    .line 756
    .line 757
    if-eqz p1, :cond_12

    .line 758
    .line 759
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->I:Lׅ/vf;

    .line 760
    .line 761
    if-eqz v0, :cond_12

    .line 762
    .line 763
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 764
    .line 765
    if-eqz v1, :cond_12

    .line 766
    .line 767
    invoke-virtual {p1, v0}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 768
    .line 769
    .line 770
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->G:Landroid/widget/Spinner;

    .line 771
    .line 772
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 773
    .line 774
    iget v0, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 775
    .line 776
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Landroid/widget/Spinner;I)V

    .line 777
    .line 778
    .line 779
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->G:Landroid/widget/Spinner;

    .line 780
    .line 781
    invoke-virtual {p1, p0}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 782
    .line 783
    .line 784
    :cond_12
    const p1, 0x7f0d035c

    .line 785
    .line 786
    .line 787
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 788
    .line 789
    .line 790
    move-result-object p1

    .line 791
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 792
    .line 793
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 794
    .line 795
    iget v0, p1, Landroidx/viewpager/widget/ViewPager;->с:I

    .line 796
    .line 797
    const/16 v1, 0xa

    .line 798
    .line 799
    if-eq v1, v0, :cond_13

    .line 800
    .line 801
    iput v1, p1, Landroidx/viewpager/widget/ViewPager;->с:I

    .line 802
    .line 803
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->o()V

    .line 804
    .line 805
    .line 806
    :cond_13
    new-instance p1, Lcom/maxmpz/audioplayer/widgetpackcommon/B;

    .line 807
    .line 808
    invoke-virtual {p0}, Lׅ/f60;->getSupportFragmentManager()Landroidx/fragment/app/A;

    .line 809
    .line 810
    .line 811
    move-result-object v0

    .line 812
    invoke-direct {p1, p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/B;-><init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;Landroidx/fragment/app/A;)V

    .line 813
    .line 814
    .line 815
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->a0:Lcom/maxmpz/audioplayer/widgetpackcommon/B;

    .line 816
    .line 817
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 818
    .line 819
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->с(Lׅ/w60;)V

    .line 820
    .line 821
    .line 822
    const p1, 0x7f0d035b

    .line 823
    .line 824
    .line 825
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 826
    .line 827
    .line 828
    move-result-object p1

    .line 829
    check-cast p1, Lׅ/h21;

    .line 830
    .line 831
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 832
    .line 833
    invoke-interface {p1, v0}, Lׅ/h21;->A(Landroidx/viewpager/widget/ViewPager;)V

    .line 834
    .line 835
    .line 836
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 837
    .line 838
    const-string v1, "pane"

    .line 839
    .line 840
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 841
    .line 842
    .line 843
    move-result v0

    .line 844
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 845
    .line 846
    invoke-virtual {v1, v0}, Landroidx/viewpager/widget/ViewPager;->a(I)V

    .line 847
    .line 848
    .line 849
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->j0:Lׅ/wf;

    .line 850
    .line 851
    invoke-interface {p1, v0}, Lׅ/h21;->Х(Lׅ/wf;)V

    .line 852
    .line 853
    .line 854
    const p1, 0x7f0d035d

    .line 855
    .line 856
    .line 857
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 858
    .line 859
    .line 860
    move-result-object p1

    .line 861
    check-cast p1, Landroid/widget/Button;

    .line 862
    .line 863
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v:Landroid/widget/Button;

    .line 864
    .line 865
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 866
    .line 867
    .line 868
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 869
    .line 870
    const-string v0, "advanced"

    .line 871
    .line 872
    invoke-interface {p1, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 873
    .line 874
    .line 875
    move-result p1

    .line 876
    if-eqz p1, :cond_14

    .line 877
    .line 878
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->s(Z)V

    .line 879
    .line 880
    .line 881
    goto :goto_5

    .line 882
    :cond_14
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->t(Z)V

    .line 883
    .line 884
    .line 885
    :goto_5
    return-void
.end method

.method public onCreateOptionsMenu(Landroid/view/Menu;)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getMenuInflater()Landroid/view/MenuInflater;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/high16 v1, 0x7f110000

    .line 6
    .line 7
    invoke-virtual {v0, v1, p1}, Landroid/view/MenuInflater;->inflate(ILandroid/view/Menu;)V

    .line 8
    .line 9
    .line 10
    const v0, 0x7f0d0377

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, v0}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Landroid/view/MenuItem;->getActionProvider()Landroid/view/ActionProvider;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Landroid/widget/ShareActionProvider;

    .line 22
    .line 23
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->T:Landroid/widget/ShareActionProvider;

    .line 24
    .line 25
    new-instance v0, Landroid/content/Intent;

    .line 26
    .line 27
    const-string v1, "android.intent.action.SEND"

    .line 28
    .line 29
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->U:Landroid/content/Intent;

    .line 33
    .line 34
    const-string v1, "application/json"

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->U:Landroid/content/Intent;

    .line 40
    .line 41
    const-string v1, "android.intent.extra.TEXT"

    .line 42
    .line 43
    const-string v2, ""

    .line 44
    .line 45
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->T:Landroid/widget/ShareActionProvider;

    .line 49
    .line 50
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->U:Landroid/content/Intent;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Landroid/widget/ShareActionProvider;->setShareIntent(Landroid/content/Intent;)V

    .line 53
    .line 54
    .line 55
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreateOptionsMenu(Landroid/view/Menu;)Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    return p1
.end method

.method public onEditNameDialogOk(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "dialog_name"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    invoke-static {p2}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-static {p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->sanitizeFilename(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    invoke-virtual {p0, p1, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->p(Lׅ/s92;Ljava/lang/String;)Ljava/io/File;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-virtual {p0, p1, p2, v0, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->g(Lׅ/s92;Ljava/lang/String;Ljava/io/File;Z)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 17
    .line 18
    .line 19
    move-result p4

    .line 20
    const p5, 0x7f0d0362

    .line 21
    .line 22
    .line 23
    if-ne p4, p5, :cond_1

    .line 24
    .line 25
    if-eqz p2, :cond_4

    .line 26
    .line 27
    iget p1, p2, Lׅ/s92;->X:I

    .line 28
    .line 29
    if-eq p1, p3, :cond_4

    .line 30
    .line 31
    iput p3, p2, Lׅ/s92;->X:I

    .line 32
    .line 33
    invoke-virtual {p0, p3, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->b(ILׅ/s92;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    const p5, 0x7f0d0373

    .line 41
    .line 42
    .line 43
    if-ne p4, p5, :cond_2

    .line 44
    .line 45
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 46
    .line 47
    if-eqz p1, :cond_4

    .line 48
    .line 49
    iget p1, p1, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 50
    .line 51
    if-eq p1, p3, :cond_4

    .line 52
    .line 53
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->j(I)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_2
    const p5, 0x7f0d036c

    .line 58
    .line 59
    .line 60
    if-ne p4, p5, :cond_3

    .line 61
    .line 62
    if-eqz p2, :cond_4

    .line 63
    .line 64
    iget p1, p2, Lׅ/s92;->О:I

    .line 65
    .line 66
    if-eq p1, p3, :cond_4

    .line 67
    .line 68
    iput p3, p2, Lׅ/s92;->О:I

    .line 69
    .line 70
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    const p4, 0x7f0d0354

    .line 79
    .line 80
    .line 81
    if-ne p1, p4, :cond_4

    .line 82
    .line 83
    if-eqz p2, :cond_4

    .line 84
    .line 85
    iput p3, p2, Lׅ/s92;->b:I

    .line 86
    .line 87
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->d(Lׅ/s92;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 91
    .line 92
    .line 93
    :cond_4
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 8

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0d0376

    .line 6
    .line 7
    .line 8
    const-string v2, "name"

    .line 9
    .line 10
    const-string v3, "Style"

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    if-ne v0, v1, :cond_3

    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_9

    .line 20
    .line 21
    iget-object v0, p1, Lׅ/s92;->B:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v1, p1, Lׅ/s92;->f:Ljava/lang/String;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_0
    const v1, 0x7f080861

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v3, v0

    .line 43
    :goto_0
    invoke-virtual {p0, p1, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->A(Lׅ/s92;Ljava/lang/String;)Lׅ/g7;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-nez p1, :cond_2

    .line 48
    .line 49
    goto/16 :goto_7

    .line 50
    .line 51
    :cond_2
    iget-object p1, p1, Lׅ/g7;->A:Ljava/lang/Object;

    .line 52
    .line 53
    move-object v0, p1

    .line 54
    check-cast v0, Ljava/lang/String;

    .line 55
    .line 56
    :goto_1
    invoke-virtual {p0}, Lׅ/f60;->getSupportFragmentManager()Landroidx/fragment/app/A;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    new-instance v1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$B;

    .line 61
    .line 62
    invoke-direct {v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$B;-><init>()V

    .line 63
    .line 64
    .line 65
    new-instance v3, Landroid/os/Bundle;

    .line 66
    .line 67
    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v3, v2, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v3}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 74
    .line 75
    .line 76
    const-string v0, "dialog_name"

    .line 77
    .line 78
    invoke-virtual {v1, p1, v0}, Lׅ/mt;->show(Landroidx/fragment/app/A;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    return v4

    .line 82
    :cond_3
    const v1, 0x7f0d0378

    .line 83
    .line 84
    .line 85
    const-string v5, "clipboard"

    .line 86
    .line 87
    if-ne v0, v1, :cond_4

    .line 88
    .line 89
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    if-eqz p1, :cond_9

    .line 94
    .line 95
    invoke-static {p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->О(Lׅ/s92;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-static {p1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    if-nez v0, :cond_9

    .line 104
    .line 105
    invoke-virtual {p0, v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Landroid/text/ClipboardManager;

    .line 110
    .line 111
    invoke-virtual {v0, p1}, Landroid/text/ClipboardManager;->setText(Ljava/lang/CharSequence;)V

    .line 112
    .line 113
    .line 114
    const p1, 0x7f0809e9

    .line 115
    .line 116
    .line 117
    invoke-static {p0, p1, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 122
    .line 123
    .line 124
    return v4

    .line 125
    :cond_4
    const v1, 0x7f0d0379

    .line 126
    .line 127
    .line 128
    if-ne v0, v1, :cond_8

    .line 129
    .line 130
    const-string p1, ""

    .line 131
    .line 132
    const-string v0, "BaseWidgetConfigure"

    .line 133
    .line 134
    invoke-virtual {p0, v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Landroid/text/ClipboardManager;

    .line 139
    .line 140
    invoke-virtual {v1}, Landroid/text/ClipboardManager;->getText()Ljava/lang/CharSequence;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-static {v1}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 145
    .line 146
    .line 147
    move-result v2

    .line 148
    if-nez v2, :cond_9

    .line 149
    .line 150
    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    const/16 v2, 0x7b

    .line 155
    .line 156
    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(I)I

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    const/16 v5, 0x7d

    .line 161
    .line 162
    invoke-virtual {v1, v5}, Ljava/lang/String;->lastIndexOf(I)I

    .line 163
    .line 164
    .line 165
    move-result v5

    .line 166
    const/4 v6, -0x1

    .line 167
    if-eq v2, v6, :cond_9

    .line 168
    .line 169
    if-eq v5, v6, :cond_9

    .line 170
    .line 171
    if-ge v2, v5, :cond_9

    .line 172
    .line 173
    add-int/2addr v5, v4

    .line 174
    invoke-virtual {v1, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    const/4 v2, 0x0

    .line 179
    :try_start_0
    new-instance v5, Landroid/util/JsonReader;

    .line 180
    .line 181
    new-instance v6, Ljava/io/StringReader;

    .line 182
    .line 183
    invoke-direct {v6, v1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-direct {v5, v6}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 187
    .line 188
    .line 189
    :try_start_1
    invoke-virtual {v5, v4}, Landroid/util/JsonReader;->setLenient(Z)V

    .line 190
    .line 191
    .line 192
    const/4 v1, 0x0

    .line 193
    invoke-virtual {p0, v5, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->f(Landroid/util/JsonReader;Z)Lׅ/s92;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    if-eqz v2, :cond_6

    .line 198
    .line 199
    iget-object v6, v2, Lׅ/s92;->B:Ljava/lang/String;

    .line 200
    .line 201
    invoke-static {v6}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 202
    .line 203
    .line 204
    move-result v7

    .line 205
    if-eqz v7, :cond_5

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_5
    move-object v3, v6

    .line 209
    :goto_2
    invoke-virtual {p0, v2, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->A(Lׅ/s92;Ljava/lang/String;)Lׅ/g7;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    if-eqz v3, :cond_6

    .line 214
    .line 215
    iget-object v6, v3, Lׅ/g7;->X:Ljava/lang/Object;

    .line 216
    .line 217
    check-cast v6, Ljava/io/File;

    .line 218
    .line 219
    iget-object v3, v3, Lׅ/g7;->A:Ljava/lang/Object;

    .line 220
    .line 221
    check-cast v3, Ljava/lang/String;

    .line 222
    .line 223
    iput-object v3, v2, Lׅ/s92;->B:Ljava/lang/String;

    .line 224
    .line 225
    invoke-virtual {v6}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object v3

    .line 229
    iput-object v3, v2, Lׅ/s92;->f:Ljava/lang/String;

    .line 230
    .line 231
    new-instance v3, Ljava/io/OutputStreamWriter;

    .line 232
    .line 233
    new-instance v7, Ljava/io/FileOutputStream;

    .line 234
    .line 235
    invoke-direct {v7, v6}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 236
    .line 237
    .line 238
    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 239
    .line 240
    invoke-direct {v3, v7, v6}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    .line 241
    .line 242
    .line 243
    invoke-static {v3, v2, v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->i(Ljava/io/Writer;Lׅ/s92;Z)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->А(Lׅ/s92;)V

    .line 247
    .line 248
    .line 249
    iget-object v2, v2, Lׅ/s92;->B:Ljava/lang/String;

    .line 250
    .line 251
    new-array v3, v4, [Ljava/lang/Object;

    .line 252
    .line 253
    aput-object v2, v3, v1

    .line 254
    .line 255
    const v1, 0x7f0809ea

    .line 256
    .line 257
    .line 258
    invoke-virtual {p0, v1, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v1

    .line 262
    invoke-static {p0, v1, v4}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 263
    .line 264
    .line 265
    move-result-object v1

    .line 266
    invoke-virtual {v1}, Landroid/widget/Toast;->show()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 267
    .line 268
    .line 269
    goto :goto_3

    .line 270
    :catchall_0
    move-exception v1

    .line 271
    move-object v2, v5

    .line 272
    goto :goto_5

    .line 273
    :catch_0
    move-exception v1

    .line 274
    move-object v2, v5

    .line 275
    goto :goto_4

    .line 276
    :cond_6
    :goto_3
    :try_start_2
    invoke-virtual {v5}, Landroid/util/JsonReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 277
    .line 278
    .line 279
    goto :goto_7

    .line 280
    :catch_1
    move-exception v1

    .line 281
    invoke-static {v0, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 282
    .line 283
    .line 284
    goto :goto_7

    .line 285
    :catchall_1
    move-exception v1

    .line 286
    goto :goto_5

    .line 287
    :catch_2
    move-exception v1

    .line 288
    :goto_4
    :try_start_3
    invoke-static {v0, p1, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 289
    .line 290
    .line 291
    if-eqz v2, :cond_9

    .line 292
    .line 293
    :try_start_4
    invoke-virtual {v2}, Landroid/util/JsonReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    .line 294
    .line 295
    .line 296
    goto :goto_7

    .line 297
    :goto_5
    if-eqz v2, :cond_7

    .line 298
    .line 299
    :try_start_5
    invoke-virtual {v2}, Landroid/util/JsonReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    .line 300
    .line 301
    .line 302
    goto :goto_6

    .line 303
    :catch_3
    move-exception v2

    .line 304
    invoke-static {v0, p1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 305
    .line 306
    .line 307
    :cond_7
    :goto_6
    throw v1

    .line 308
    :cond_8
    const v1, 0x7f0d037a

    .line 309
    .line 310
    .line 311
    if-ne v0, v1, :cond_a

    .line 312
    .line 313
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    if-eqz p1, :cond_9

    .line 318
    .line 319
    iget-object v0, p1, Lׅ/s92;->f:Ljava/lang/String;

    .line 320
    .line 321
    if-eqz v0, :cond_9

    .line 322
    .line 323
    new-instance v0, Ljava/io/File;

    .line 324
    .line 325
    iget-object v1, p1, Lׅ/s92;->f:Ljava/lang/String;

    .line 326
    .line 327
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 331
    .line 332
    .line 333
    move-result v1

    .line 334
    if-eqz v1, :cond_9

    .line 335
    .line 336
    invoke-virtual {p0}, Lׅ/f60;->getSupportFragmentManager()Landroidx/fragment/app/A;

    .line 337
    .line 338
    .line 339
    move-result-object v1

    .line 340
    new-instance v3, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$В;

    .line 341
    .line 342
    invoke-direct {v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$В;-><init>()V

    .line 343
    .line 344
    .line 345
    new-instance v5, Landroid/os/Bundle;

    .line 346
    .line 347
    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    .line 348
    .line 349
    .line 350
    iget-object p1, p1, Lׅ/s92;->B:Ljava/lang/String;

    .line 351
    .line 352
    invoke-virtual {v5, v2, p1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 353
    .line 354
    .line 355
    const-string p1, "path"

    .line 356
    .line 357
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 358
    .line 359
    .line 360
    move-result-object v0

    .line 361
    invoke-virtual {v5, p1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v3, v5}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 365
    .line 366
    .line 367
    const-string p1, "dialog_delete_confirm"

    .line 368
    .line 369
    invoke-virtual {v3, v1, p1}, Lׅ/mt;->show(Landroidx/fragment/app/A;Ljava/lang/String;)V

    .line 370
    .line 371
    .line 372
    :cond_9
    :goto_7
    return v4

    .line 373
    :cond_a
    const v1, 0x7f0d0377

    .line 374
    .line 375
    .line 376
    if-ne v0, v1, :cond_c

    .line 377
    .line 378
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->T:Landroid/widget/ShareActionProvider;

    .line 379
    .line 380
    if-eqz v0, :cond_b

    .line 381
    .line 382
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->U:Landroid/content/Intent;

    .line 383
    .line 384
    if-eqz v0, :cond_b

    .line 385
    .line 386
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 387
    .line 388
    .line 389
    move-result-object v0

    .line 390
    if-eqz v0, :cond_b

    .line 391
    .line 392
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->U:Landroid/content/Intent;

    .line 393
    .line 394
    const-string v2, "android.intent.extra.SUBJECT"

    .line 395
    .line 396
    iget-object v3, v0, Lׅ/s92;->B:Ljava/lang/String;

    .line 397
    .line 398
    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 399
    .line 400
    .line 401
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->U:Landroid/content/Intent;

    .line 402
    .line 403
    const-string v2, "android.intent.extra.TEXT"

    .line 404
    .line 405
    invoke-static {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->О(Lׅ/s92;)Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 410
    .line 411
    .line 412
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->T:Landroid/widget/ShareActionProvider;

    .line 413
    .line 414
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->U:Landroid/content/Intent;

    .line 415
    .line 416
    invoke-virtual {v0, v1}, Landroid/widget/ShareActionProvider;->setShareIntent(Landroid/content/Intent;)V

    .line 417
    .line 418
    .line 419
    :cond_b
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 420
    .line 421
    .line 422
    move-result p1

    .line 423
    return p1

    .line 424
    :cond_c
    invoke-super {p0, p1}, Landroid/app/Activity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 425
    .line 426
    .line 427
    move-result p1

    .line 428
    return p1
.end method

.method public final onPause()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->g0:Lׅ/q6;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    .line 5
    .line 6
    :catch_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 7
    .line 8
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 13
    .line 14
    iget v1, v1, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 15
    .line 16
    const-string v2, "pane"

    .line 17
    .line 18
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 23
    .line 24
    .line 25
    invoke-super {p0}, Lׅ/f60;->onPause()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public onPrepareOptionsMenu(Landroid/view/Menu;)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f0d037a

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x1

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    iget-object v4, v0, Lׅ/s92;->f:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    const/4 v4, 0x1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v4, 0x0

    .line 23
    :goto_0
    invoke-interface {v1, v4}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 24
    .line 25
    .line 26
    const v1, 0x7f0d0376

    .line 27
    .line 28
    .line 29
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    const/4 v4, 0x1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    const/4 v4, 0x0

    .line 38
    :goto_1
    invoke-interface {v1, v4}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 39
    .line 40
    .line 41
    const v1, 0x7f0d0378

    .line 42
    .line 43
    .line 44
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    :cond_2
    invoke-interface {v1, v2}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 52
    .line 53
    .line 54
    const-string v0, "clipboard"

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, Landroid/text/ClipboardManager;

    .line 61
    .line 62
    const v1, 0x7f0d0379

    .line 63
    .line 64
    .line 65
    invoke-interface {p1, v1}, Landroid/view/Menu;->findItem(I)Landroid/view/MenuItem;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0}, Landroid/text/ClipboardManager;->hasText()Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    invoke-interface {v1, v0}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 74
    .line 75
    .line 76
    invoke-super {p0, p1}, Landroid/app/Activity;->onPrepareOptionsMenu(Landroid/view/Menu;)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    return p1
.end method

.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 2

    .line 1
    if-eqz p3, :cond_a

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    const v0, 0x7f0d0365

    .line 12
    .line 13
    .line 14
    if-ne p1, v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_a

    .line 21
    .line 22
    iget p3, p1, Lׅ/s92;->x:I

    .line 23
    .line 24
    invoke-static {p3}, Landroid/graphics/Color;->red(I)I

    .line 25
    .line 26
    .line 27
    move-result p3

    .line 28
    iget v0, p1, Lׅ/s92;->x:I

    .line 29
    .line 30
    invoke-static {v0}, Landroid/graphics/Color;->green(I)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget v1, p1, Lׅ/s92;->x:I

    .line 35
    .line 36
    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-static {p2, p3, v0, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    iget p1, p1, Lׅ/s92;->y:I

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    if-eqz p3, :cond_a

    .line 51
    .line 52
    iput p2, p3, Lׅ/s92;->x:I

    .line 53
    .line 54
    iput p1, p3, Lׅ/s92;->y:I

    .line 55
    .line 56
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->J:Lׅ/bg;

    .line 57
    .line 58
    invoke-static {p2, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_0
    const v0, 0x7f0d0350

    .line 66
    .line 67
    .line 68
    if-ne p1, v0, :cond_1

    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_a

    .line 75
    .line 76
    iget p3, p1, Lׅ/s92;->Р:I

    .line 77
    .line 78
    invoke-static {p3}, Landroid/graphics/Color;->red(I)I

    .line 79
    .line 80
    .line 81
    move-result p3

    .line 82
    iget v0, p1, Lׅ/s92;->Р:I

    .line 83
    .line 84
    invoke-static {v0}, Landroid/graphics/Color;->green(I)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    iget v1, p1, Lׅ/s92;->Р:I

    .line 89
    .line 90
    invoke-static {v1}, Landroid/graphics/Color;->blue(I)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-static {p2, p3, v0, v1}, Landroid/graphics/Color;->argb(IIII)I

    .line 95
    .line 96
    .line 97
    move-result p2

    .line 98
    iget p1, p1, Lׅ/s92;->P:I

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 101
    .line 102
    .line 103
    move-result-object p3

    .line 104
    if-eqz p3, :cond_a

    .line 105
    .line 106
    iput p2, p3, Lׅ/s92;->Р:I

    .line 107
    .line 108
    iput p1, p3, Lׅ/s92;->P:I

    .line 109
    .line 110
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->M:Lׅ/bg;

    .line 111
    .line 112
    invoke-static {p2, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v(ILׅ/bg;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_1
    const v0, 0x7f0d0366

    .line 120
    .line 121
    .line 122
    if-ne p1, v0, :cond_2

    .line 123
    .line 124
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-eqz p1, :cond_a

    .line 129
    .line 130
    iput p2, p1, Lׅ/s92;->р:I

    .line 131
    .line 132
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    :cond_2
    const v0, 0x7f0d0353

    .line 137
    .line 138
    .line 139
    if-ne p1, v0, :cond_3

    .line 140
    .line 141
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    if-eqz p1, :cond_a

    .line 146
    .line 147
    iput p2, p1, Lׅ/s92;->p:I

    .line 148
    .line 149
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 150
    .line 151
    .line 152
    return-void

    .line 153
    :cond_3
    const v0, 0x7f0d06c4

    .line 154
    .line 155
    .line 156
    if-ne p1, v0, :cond_4

    .line 157
    .line 158
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    if-eqz p1, :cond_a

    .line 163
    .line 164
    iget p3, p1, Lׅ/s92;->o:I

    .line 165
    .line 166
    if-eq p3, p2, :cond_a

    .line 167
    .line 168
    iput p2, p1, Lׅ/s92;->o:I

    .line 169
    .line 170
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 171
    .line 172
    .line 173
    return-void

    .line 174
    :cond_4
    const v0, 0x7f0d05d2

    .line 175
    .line 176
    .line 177
    if-ne p1, v0, :cond_5

    .line 178
    .line 179
    if-eqz p3, :cond_a

    .line 180
    .line 181
    iget p1, p3, Lׅ/s92;->о:I

    .line 182
    .line 183
    if-eq p1, p2, :cond_a

    .line 184
    .line 185
    iput p2, p3, Lׅ/s92;->о:I

    .line 186
    .line 187
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 188
    .line 189
    .line 190
    return-void

    .line 191
    :cond_5
    const v0, 0x7f0d05d3

    .line 192
    .line 193
    .line 194
    if-ne p1, v0, :cond_6

    .line 195
    .line 196
    if-eqz p3, :cond_a

    .line 197
    .line 198
    iget p1, p3, Lׅ/s92;->O:I

    .line 199
    .line 200
    if-eq p1, p2, :cond_a

    .line 201
    .line 202
    iput p2, p3, Lׅ/s92;->O:I

    .line 203
    .line 204
    invoke-virtual {p0, p3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :cond_6
    const p3, 0x7f0d01d3

    .line 209
    .line 210
    .line 211
    if-ne p1, p3, :cond_7

    .line 212
    .line 213
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    if-eqz p1, :cond_a

    .line 218
    .line 219
    iget p3, p1, Lׅ/s92;->C:I

    .line 220
    .line 221
    if-eq p3, p2, :cond_a

    .line 222
    .line 223
    iput p2, p1, Lׅ/s92;->C:I

    .line 224
    .line 225
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 226
    .line 227
    .line 228
    return-void

    .line 229
    :cond_7
    const p3, 0x7f0d0697

    .line 230
    .line 231
    .line 232
    const/high16 v0, 0x3f000000    # 0.5f

    .line 233
    .line 234
    if-ne p1, p3, :cond_8

    .line 235
    .line 236
    int-to-float p1, p2

    .line 237
    mul-float p1, p1, v0

    .line 238
    .line 239
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    int-to-float p1, p1

    .line 244
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->K()I

    .line 245
    .line 246
    .line 247
    move-result p2

    .line 248
    int-to-float p2, p2

    .line 249
    add-float/2addr p1, p2

    .line 250
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 251
    .line 252
    .line 253
    move-result-object p2

    .line 254
    if-eqz p2, :cond_a

    .line 255
    .line 256
    iget p3, p2, Lׅ/s92;->С:F

    .line 257
    .line 258
    cmpl-float p3, p3, p1

    .line 259
    .line 260
    if-eqz p3, :cond_a

    .line 261
    .line 262
    iput p1, p2, Lׅ/s92;->С:F

    .line 263
    .line 264
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :cond_8
    const p3, 0x7f0d069c

    .line 269
    .line 270
    .line 271
    if-ne p1, p3, :cond_9

    .line 272
    .line 273
    int-to-float p1, p2

    .line 274
    mul-float p1, p1, v0

    .line 275
    .line 276
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 277
    .line 278
    .line 279
    move-result p1

    .line 280
    int-to-float p1, p1

    .line 281
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->P()I

    .line 282
    .line 283
    .line 284
    move-result p2

    .line 285
    int-to-float p2, p2

    .line 286
    add-float/2addr p1, p2

    .line 287
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 288
    .line 289
    .line 290
    move-result-object p2

    .line 291
    if-eqz p2, :cond_a

    .line 292
    .line 293
    iget p3, p2, Lׅ/s92;->c:F

    .line 294
    .line 295
    cmpl-float p3, p3, p1

    .line 296
    .line 297
    if-eqz p3, :cond_a

    .line 298
    .line 299
    iput p1, p2, Lׅ/s92;->c:F

    .line 300
    .line 301
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 302
    .line 303
    .line 304
    return-void

    .line 305
    :cond_9
    const p3, 0x7f0d069d

    .line 306
    .line 307
    .line 308
    if-ne p1, p3, :cond_a

    .line 309
    .line 310
    int-to-float p1, p2

    .line 311
    mul-float p1, p1, v0

    .line 312
    .line 313
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 314
    .line 315
    .line 316
    move-result p1

    .line 317
    int-to-float p1, p1

    .line 318
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->H()I

    .line 319
    .line 320
    .line 321
    move-result p2

    .line 322
    int-to-float p2, p2

    .line 323
    add-float/2addr p1, p2

    .line 324
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 325
    .line 326
    .line 327
    move-result-object p2

    .line 328
    if-eqz p2, :cond_a

    .line 329
    .line 330
    iget p3, p2, Lׅ/s92;->с:F

    .line 331
    .line 332
    cmpl-float p3, p3, p1

    .line 333
    .line 334
    if-eqz p3, :cond_a

    .line 335
    .line 336
    iput p1, p2, Lׅ/s92;->с:F

    .line 337
    .line 338
    invoke-virtual {p0, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->h(Lׅ/s92;)V

    .line 339
    .line 340
    .line 341
    :cond_a
    return-void
.end method

.method public final onRestoreInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/app/Activity;->onRestoreInstanceState(Landroid/os/Bundle;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onResume()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0}, Lׅ/f60;->onResume()V

    .line 6
    .line 7
    .line 8
    new-instance v0, Landroid/content/IntentFilter;

    .line 9
    .line 10
    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    .line 11
    .line 12
    .line 13
    const-string v1, "com.maxmpz.audioplayer.STATUS_CHANGED"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const-string v1, "com.maxmpz.audioplayer.PLAYING_MODE_CHANGED"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    const-string v1, "android.intent.action.MEDIA_REMOVED"

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->g0:Lׅ/q6;

    .line 29
    .line 30
    invoke-static {p0, v1, v0}, Lׅ/t8;->K(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public onRetainCustomNonConfigurationInstance()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object v0
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 9

    .line 1
    invoke-super {p0, p1}, Lׅ/jn;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 5
    .line 6
    iget v0, v0, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 7
    .line 8
    const-string v1, "currentStyleIndex"

    .line 9
    .line 10
    invoke-virtual {p1, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    const-string v0, "BaseWidgetConfigure"

    .line 14
    .line 15
    const-string v1, ""

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    :try_start_0
    new-instance v3, Ljava/io/StringWriter;

    .line 19
    .line 20
    invoke-direct {v3}, Ljava/io/StringWriter;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v4, Landroid/util/JsonWriter;

    .line 24
    .line 25
    invoke-direct {v4, v3}, Landroid/util/JsonWriter;-><init>(Ljava/io/Writer;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    :try_start_1
    invoke-virtual {v4, v2}, Landroid/util/JsonWriter;->setLenient(Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v4}, Landroid/util/JsonWriter;->beginArray()Landroid/util/JsonWriter;

    .line 33
    .line 34
    .line 35
    iget-object v5, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 36
    .line 37
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    const/4 v7, 0x0

    .line 42
    :goto_0
    if-ge v7, v6, :cond_0

    .line 43
    .line 44
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    add-int/lit8 v7, v7, 0x1

    .line 49
    .line 50
    check-cast v8, Lׅ/s92;

    .line 51
    .line 52
    invoke-static {v4, v8, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E(Landroid/util/JsonWriter;Lׅ/s92;Z)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    move-object v2, v4

    .line 58
    goto :goto_4

    .line 59
    :catch_0
    move-exception v2

    .line 60
    goto :goto_2

    .line 61
    :cond_0
    invoke-virtual {v4}, Landroid/util/JsonWriter;->endArray()Landroid/util/JsonWriter;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/io/StringWriter;->getBuffer()Ljava/lang/StringBuffer;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v2}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    :try_start_2
    invoke-virtual {v4}, Landroid/util/JsonWriter;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 73
    .line 74
    .line 75
    :goto_1
    move-object v1, v2

    .line 76
    goto :goto_3

    .line 77
    :catch_1
    move-exception v3

    .line 78
    invoke-static {v0, v1, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :catchall_1
    move-exception p1

    .line 83
    goto :goto_4

    .line 84
    :catch_2
    move-exception v3

    .line 85
    move-object v4, v2

    .line 86
    move-object v2, v3

    .line 87
    :goto_2
    :try_start_3
    invoke-static {v0, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 88
    .line 89
    .line 90
    if-eqz v4, :cond_1

    .line 91
    .line 92
    :try_start_4
    invoke-virtual {v4}, Landroid/util/JsonWriter;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 93
    .line 94
    .line 95
    goto :goto_3

    .line 96
    :catch_3
    move-exception v2

    .line 97
    invoke-static {v0, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 98
    .line 99
    .line 100
    :cond_1
    :goto_3
    const-string v0, "widgetStylesJson"

    .line 101
    .line 102
    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :goto_4
    if-eqz v2, :cond_2

    .line 107
    .line 108
    :try_start_5
    invoke-virtual {v2}, Landroid/util/JsonWriter;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 109
    .line 110
    .line 111
    goto :goto_5

    .line 112
    :catch_4
    move-exception v2

    .line 113
    invoke-static {v0, v1, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 114
    .line 115
    .line 116
    :cond_2
    :goto_5
    throw p1
.end method

.method public final onStart()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 3
    .line 4
    .line 5
    new-instance v0, Landroid/content/Intent;

    .line 6
    .line 7
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroid/content/ComponentName;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const-string v3, "com.maxmpz.audioplayer.player.PlayerService"

    .line 17
    .line 18
    invoke-direct {v1, v2, v3}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->f0:Lׅ/tf;

    .line 26
    .line 27
    const/16 v2, 0x41

    .line 28
    .line 29
    invoke-virtual {p0, v0, v1, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 30
    .line 31
    .line 32
    :try_start_0
    invoke-virtual {p0, v0}, Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :catchall_0
    move-exception v0

    .line 37
    const-string v1, "BaseWidgetConfigure"

    .line 38
    .line 39
    const-string v2, ""

    .line 40
    .line 41
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 42
    .line 43
    .line 44
    :goto_0
    invoke-super {p0}, Lׅ/f60;->onStart()V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onStop()V
    .locals 3

    .line 1
    sget-object v0, Lׅ/q20;->INSTANCE:Lׅ/q20;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Lׅ/m30;->c(Z)V

    .line 5
    .line 6
    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->f0:Lׅ/tf;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catch_0
    move-exception v0

    .line 14
    const-string v1, "BaseWidgetConfigure"

    .line 15
    .line 16
    const-string v2, ""

    .line 17
    .line 18
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 19
    .line 20
    .line 21
    :goto_0
    invoke-super {p0}, Lׅ/f60;->onStop()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final p(Lׅ/s92;Ljava/lang/String;)Ljava/io/File;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->р()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Ljava/io/File;

    .line 12
    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1}, Lׅ/s92;->A()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string p1, " "

    .line 26
    .line 27
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-static {p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->sanitizeFilename(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string p1, ".json"

    .line 38
    .line 39
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-direct {v1, v0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    return-object v1

    .line 50
    :cond_0
    const/4 p1, 0x0

    .line 51
    return-object p1
.end method

.method public abstract q()V
.end method

.method public final r(II)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    invoke-static {p0}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 16
    .line 17
    invoke-virtual {v2, v3}, Landroid/appwidget/AppWidgetManager;->getAppWidgetOptions(I)Landroid/os/Bundle;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    iget-object v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->С()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    const-string v4, "appWidgetMaxHeight"

    .line 28
    .line 29
    const-string v5, "appWidgetMaxWidth"

    .line 30
    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v6

    .line 41
    if-lez v3, :cond_0

    .line 42
    .line 43
    if-lez v6, :cond_0

    .line 44
    .line 45
    iput v6, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->t:I

    .line 46
    .line 47
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 52
    .line 53
    int-to-float p1, p1

    .line 54
    int-to-float p2, v3

    .line 55
    div-float/2addr p1, p2

    .line 56
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    iget v0, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 61
    .line 62
    int-to-float v0, v0

    .line 63
    int-to-float v2, v6

    .line 64
    div-float/2addr v0, v2

    .line 65
    invoke-static {p1, v0}, Ljava/lang/Math;->min(FF)F

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    invoke-static {v1, p1}, Ljava/lang/Math;->min(FF)F

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    mul-float p2, p2, p1

    .line 74
    .line 75
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 76
    .line 77
    .line 78
    move-result p2

    .line 79
    iput p2, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->s:I

    .line 80
    .line 81
    mul-float v2, v2, p1

    .line 82
    .line 83
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r:I

    .line 88
    .line 89
    return-void

    .line 90
    :cond_0
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    iget v3, v3, Landroid/content/res/Configuration;->orientation:I

    .line 95
    .line 96
    const/4 v6, 0x1

    .line 97
    if-ne v3, v6, :cond_1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_1
    const/4 v6, 0x0

    .line 101
    :goto_0
    if-eqz v6, :cond_2

    .line 102
    .line 103
    const-string v5, "appWidgetMinWidth"

    .line 104
    .line 105
    :cond_2
    invoke-virtual {v2, v5}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 106
    .line 107
    .line 108
    move-result v3

    .line 109
    const/high16 v5, 0x3f000000    # 0.5f

    .line 110
    .line 111
    if-lez v3, :cond_3

    .line 112
    .line 113
    int-to-float p1, v3

    .line 114
    mul-float p1, p1, v1

    .line 115
    .line 116
    add-float/2addr p1, v5

    .line 117
    float-to-int p1, p1

    .line 118
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->s:I

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 122
    .line 123
    .line 124
    move-result p1

    .line 125
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->s:I

    .line 126
    .line 127
    :goto_1
    iget p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->s:I

    .line 128
    .line 129
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    iget v3, v3, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 134
    .line 135
    if-le p1, v3, :cond_4

    .line 136
    .line 137
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    iget p1, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 142
    .line 143
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->s:I

    .line 144
    .line 145
    :cond_4
    if-eqz v6, :cond_5

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_5
    const-string v4, "appWidgetMinHeight"

    .line 149
    .line 150
    :goto_2
    invoke-virtual {v2, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->t:I

    .line 155
    .line 156
    if-eqz p1, :cond_6

    .line 157
    .line 158
    int-to-float p1, p1

    .line 159
    mul-float v1, v1, p1

    .line 160
    .line 161
    add-float/2addr v1, v5

    .line 162
    float-to-int p1, v1

    .line 163
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r:I

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :cond_6
    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 167
    .line 168
    .line 169
    move-result p1

    .line 170
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r:I

    .line 171
    .line 172
    :goto_3
    iget p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r:I

    .line 173
    .line 174
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    iget p2, p2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 179
    .line 180
    if-le p1, p2, :cond_7

    .line 181
    .line 182
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 187
    .line 188
    iput p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r:I

    .line 189
    .line 190
    :cond_7
    return-void
.end method

.method public final s(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v:Landroid/widget/Button;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f0205f3

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2, v2, v1, v2}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Q:Lcom/maxmpz/widget/base/FastLayout;

    .line 19
    .line 20
    instance-of v1, v0, Lׅ/dm1;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    check-cast v0, Lׅ/dm1;

    .line 25
    .line 26
    check-cast v0, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 27
    .line 28
    iget-object v0, v0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 29
    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const/high16 p1, 0x3e800000    # 0.25f

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    const/4 p1, 0x0

    .line 36
    :goto_0
    const/4 v1, 0x0

    .line 37
    invoke-virtual {v0, v1, p1, v1, v2}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 41
    .line 42
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    const-string v0, "advanced"

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 54
    .line 55
    .line 56
    iput-boolean v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w:Z

    .line 57
    .line 58
    return-void
.end method

.method public startIntentSender(Landroid/content/IntentSender;Landroid/content/Intent;IIILandroid/os/Bundle;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final t(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->v:Landroid/widget/Button;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getResources()Landroid/content/res/Resources;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const v2, 0x7f0205f4

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2, v2, v1, v2}, Landroid/widget/TextView;->setCompoundDrawablesWithIntrinsicBounds(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Q:Lcom/maxmpz/widget/base/FastLayout;

    .line 19
    .line 20
    instance-of v1, v0, Lׅ/dm1;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    check-cast v0, Lׅ/dm1;

    .line 26
    .line 27
    check-cast v0, Lcom/maxmpz/widget/base/SceneFastLayout;

    .line 28
    .line 29
    iget-object v0, v0, Lcom/maxmpz/widget/base/SceneFastLayout;->u:Lׅ/rm1;

    .line 30
    .line 31
    if-eqz p1, :cond_0

    .line 32
    .line 33
    const/high16 p1, 0x3e800000    # 0.25f

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 p1, 0x0

    .line 37
    :goto_0
    const v1, 0x7f0d06d6

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v1, p1, v3, v2}, Lׅ/rm1;->X(IFZLׅ/gm1;)Z

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 44
    .line 45
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v0, "advanced"

    .line 50
    .line 51
    invoke-interface {p1, v0, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 56
    .line 57
    .line 58
    iput-boolean v3, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w:Z

    .line 59
    .line 60
    return-void
.end method

.method public updateWidgetInFragment(ILׅ/t92;Z)V
    .locals 4

    .line 1
    iget-object p2, p2, Lׅ/t92;->x1:Landroid/view/ViewGroup;

    .line 2
    .line 3
    const v0, 0x7f0d0800

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    check-cast p2, Landroid/view/ViewGroup;

    .line 11
    .line 12
    invoke-virtual {p2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 17
    .line 18
    iget v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->r:I

    .line 19
    .line 20
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 21
    .line 22
    iget v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->s:I

    .line 23
    .line 24
    iput v1, v0, Landroid/view/ViewGroup$MarginLayoutParams;->width:I

    .line 25
    .line 26
    invoke-virtual {p2, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 27
    .line 28
    .line 29
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 30
    .line 31
    const/16 v1, 0x1a

    .line 32
    .line 33
    if-ge v0, v1, :cond_0

    .line 34
    .line 35
    const-string v0, "mounted"

    .line 36
    .line 37
    invoke-static {}, Landroid/os/Environment;->getExternalStorageState()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    :cond_0
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->B(Landroid/content/Context;)Lׅ/x92;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v1, p0}, Lׅ/x92;->В(Landroid/content/Context;)Lׅ/v92;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 56
    .line 57
    .line 58
    move-result-wide v2

    .line 59
    iput-wide v2, v1, Lׅ/v92;->К:J

    .line 60
    .line 61
    const/4 v2, 0x1

    .line 62
    iput-boolean v2, v1, Lׅ/v92;->р:Z

    .line 63
    .line 64
    new-instance v2, Lׅ/cg;

    .line 65
    .line 66
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getWidgetStyle(I)Lׅ/s92;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    invoke-virtual {v0, p0, v1, p1, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->m(Landroid/content/Context;Lׅ/v92;Lׅ/s92;Lׅ/cg;)Landroid/widget/RemoteViews;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-eqz p3, :cond_1

    .line 78
    .line 79
    invoke-virtual {p2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 80
    .line 81
    .line 82
    :cond_1
    :try_start_0
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 83
    .line 84
    .line 85
    move-result p3

    .line 86
    if-nez p3, :cond_3

    .line 87
    .line 88
    invoke-virtual {p1, p0, p2}, Landroid/widget/RemoteViews;->apply(Landroid/content/Context;Landroid/view/ViewGroup;)Landroid/view/View;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->С()Z

    .line 93
    .line 94
    .line 95
    move-result p3

    .line 96
    if-eqz p3, :cond_2

    .line 97
    .line 98
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 99
    .line 100
    .line 101
    move-result-object p3

    .line 102
    instance-of p3, p3, Landroid/widget/FrameLayout$LayoutParams;

    .line 103
    .line 104
    if-eqz p3, :cond_2

    .line 105
    .line 106
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 107
    .line 108
    .line 109
    move-result-object p3

    .line 110
    check-cast p3, Landroid/widget/FrameLayout$LayoutParams;

    .line 111
    .line 112
    const/16 v0, 0x11

    .line 113
    .line 114
    iput v0, p3, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :catch_0
    move-exception p1

    .line 118
    goto :goto_2

    .line 119
    :cond_2
    :goto_0
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_3
    const/4 p3, 0x0

    .line 124
    invoke-virtual {p2, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 125
    .line 126
    .line 127
    move-result-object p3

    .line 128
    invoke-virtual {p1, p0, p3}, Landroid/widget/RemoteViews;->reapply(Landroid/content/Context;Landroid/view/View;)V

    .line 129
    .line 130
    .line 131
    :goto_1
    const p1, 0x7f0d0347

    .line 132
    .line 133
    .line 134
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    if-eqz p1, :cond_4

    .line 139
    .line 140
    const/16 p2, 0x8

    .line 141
    .line 142
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 143
    .line 144
    .line 145
    :cond_4
    return-void

    .line 146
    :goto_2
    const-string p2, "BaseWidgetConfigure"

    .line 147
    .line 148
    const-string p3, ""

    .line 149
    .line 150
    invoke-static {p2, p3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 151
    .line 152
    .line 153
    return-void
.end method

.method public final x(IZ)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/view/View;->setEnabled(Z)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public abstract y()I
.end method

.method public z(Lׅ/s92;Landroid/view/ViewGroup;)V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 3
    .line 4
    .line 5
    const v0, 0x7f0d0353

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/widget/SeekBar;

    .line 13
    .line 14
    iget v1, p1, Lׅ/s92;->p:I

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 17
    .line 18
    .line 19
    const v0, 0x7f0d0356

    .line 20
    .line 21
    .line 22
    const/16 v1, 0x10

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {p1, p2, v0, v1, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 26
    .line 27
    .line 28
    const v0, 0x7f0d0367

    .line 29
    .line 30
    .line 31
    const/16 v1, 0x200

    .line 32
    .line 33
    invoke-static {p1, p2, v0, v1, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 34
    .line 35
    .line 36
    const v0, 0x7f0d036a

    .line 37
    .line 38
    .line 39
    const/16 v1, 0x2000

    .line 40
    .line 41
    invoke-static {p1, p2, v0, v1, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->w(Lׅ/s92;Landroid/view/ViewGroup;IIZ)Z

    .line 42
    .line 43
    .line 44
    sget-object v0, Lׅ/q20;->n0:Lׅ/mt1;

    .line 45
    .line 46
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 47
    .line 48
    const v1, 0x7f0d039a

    .line 49
    .line 50
    .line 51
    invoke-static {v1, p2, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u(ILandroid/view/ViewGroup;Z)V

    .line 52
    .line 53
    .line 54
    const v0, 0x7f0d01d3

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    check-cast p2, Landroid/widget/SeekBar;

    .line 62
    .line 63
    if-eqz p2, :cond_0

    .line 64
    .line 65
    iget p1, p1, Lׅ/s92;->C:I

    .line 66
    .line 67
    invoke-virtual {p2, p1}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 68
    .line 69
    .line 70
    :cond_0
    invoke-virtual {p0, v2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 71
    .line 72
    .line 73
    return-void
.end method

.method public final А(Lׅ/s92;)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/u92;

    .line 11
    .line 12
    iget v1, p1, Lׅ/u92;->X:I

    .line 13
    .line 14
    add-int/2addr v1, v0

    .line 15
    iput v1, p1, Lׅ/u92;->X:I

    .line 16
    .line 17
    invoke-virtual {p1}, Lׅ/w60;->X()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->a()V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l(Z)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->G:Landroid/widget/Spinner;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    sub-int/2addr v1, v0

    .line 36
    invoke-virtual {p1, v1}, Landroid/widget/AdapterView;->setSelection(I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public abstract К()I
.end method

.method public abstract Н()I
.end method

.method public abstract Р()I
.end method

.method public final С(Landroid/view/ViewGroup;IIILjava/lang/String;)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p3}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p4, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1, p4}, Landroid/content/res/Resources;->getTextArray(I)[Ljava/lang/CharSequence;

    .line 17
    .line 18
    .line 19
    move-result-object p4

    .line 20
    if-eqz p4, :cond_1

    .line 21
    .line 22
    array-length v1, p4

    .line 23
    if-lez v1, :cond_1

    .line 24
    .line 25
    invoke-static {p5}, Lcom/maxmpz/utils/TUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    :goto_0
    array-length v2, p4

    .line 33
    if-ge v1, v2, :cond_0

    .line 34
    .line 35
    new-instance v2, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 38
    .line 39
    .line 40
    aget-object v3, p4, v1

    .line 41
    .line 42
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    aput-object v2, p4, v1

    .line 53
    .line 54
    add-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    array-length p5, p3

    .line 58
    array-length v1, p4

    .line 59
    add-int/2addr p5, v1

    .line 60
    new-array p5, p5, [Ljava/lang/CharSequence;

    .line 61
    .line 62
    array-length v1, p3

    .line 63
    invoke-static {p3, v0, p5, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 64
    .line 65
    .line 66
    array-length p3, p3

    .line 67
    array-length v1, p4

    .line 68
    invoke-static {p4, v0, p5, p3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 69
    .line 70
    .line 71
    move-object p3, p5

    .line 72
    :cond_1
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Landroid/widget/Spinner;

    .line 77
    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    new-instance p2, Landroid/widget/ArrayAdapter;

    .line 81
    .line 82
    const p4, 0x7f040250

    .line 83
    .line 84
    .line 85
    invoke-direct {p2, p0, p4, v0, p3}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;II[Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    const p3, 0x7f04024f

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, p3}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p1, p2}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p0, p1, v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m(Landroid/widget/Spinner;I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, p0}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    return-void
.end method

.method public final Х()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k0:Lׅ/xf;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->u:Landroid/os/Handler;

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    iget-object v3, v2, Lׅ/s92;->f:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    iget-object v3, v2, Lׅ/s92;->B:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->sanitizeFilename(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    new-instance v4, Ljava/io/File;

    .line 22
    .line 23
    iget-object v5, v2, Lׅ/s92;->f:Ljava/lang/String;

    .line 24
    .line 25
    invoke-direct {v4, v5}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    invoke-virtual {p0, v2, v3, v4, v5}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->g(Lׅ/s92;Ljava/lang/String;Ljava/io/File;Z)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catch_0
    move-exception v2

    .line 34
    const-string v3, "BaseWidgetConfigure"

    .line 35
    .line 36
    const-string v4, ""

    .line 37
    .line 38
    invoke-static {v3, v4, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 39
    .line 40
    .line 41
    :cond_0
    :goto_0
    iget-boolean v2, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->V:Z

    .line 42
    .line 43
    xor-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    const v3, 0x7f080a93

    .line 46
    .line 47
    .line 48
    invoke-static {p0, v3, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Landroid/widget/Toast;->show()V

    .line 53
    .line 54
    .line 55
    iget-object v2, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l0:Lׅ/xf;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0}, Lׅ/xf;->run()V

    .line 64
    .line 65
    .line 66
    sget-object v0, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->C:Lׅ/xf0;

    .line 67
    .line 68
    monitor-enter v0

    .line 69
    :try_start_1
    invoke-virtual {v0}, Lׅ/xf0;->clear()V

    .line 70
    .line 71
    .line 72
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 73
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 74
    .line 75
    const/16 v1, 0x1a

    .line 76
    .line 77
    if-ge v0, v1, :cond_1

    .line 78
    .line 79
    const-string v0, "mounted"

    .line 80
    .line 81
    invoke-static {}, Landroid/os/Environment;->getExternalStorageState()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    :cond_1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->l:Lcom/maxmpz/audioplayer/widgetpackcommon/В;

    .line 90
    .line 91
    iget-object v1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 92
    .line 93
    iget v2, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 94
    .line 95
    invoke-virtual {v0, p0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->B(Landroid/content/Context;)Lׅ/x92;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    invoke-virtual {v3, p0}, Lׅ/x92;->В(Landroid/content/Context;)Lׅ/v92;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->e()V

    .line 104
    .line 105
    .line 106
    filled-new-array {v2}, [I

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    invoke-virtual {v0, p0, v1, v2, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->b(Landroid/content/Context;Landroid/content/SharedPreferences;[ILׅ/v92;)Lׅ/v92;

    .line 111
    .line 112
    .line 113
    invoke-static {}, Lcom/maxmpz/audioplayer/widgetpackcommon/В;->y()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 117
    .line 118
    .line 119
    return-void

    .line 120
    :catchall_0
    move-exception v1

    .line 121
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 122
    throw v1
.end method

.method public final р()Ljava/io/File;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v2, 0x1d

    .line 8
    .line 9
    if-ge v1, v2, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Landroid/os/Environment;->getExternalStorageDirectory()Ljava/io/File;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v3, "/Android/data/"

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    const-string v1, "_"

    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    const-string v1, ""

    .line 41
    .line 42
    :goto_1
    const-string v3, "/widget_styles/"

    .line 43
    .line 44
    invoke-static {v2, v1, v0, v3}, Lׅ/hw1;->О(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    new-instance v1, Ljava/io/File;

    .line 49
    .line 50
    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 54
    .line 55
    .line 56
    return-object v1
.end method

.method public final с(Ljava/io/Reader;Z)Ljava/util/ArrayList;
    .locals 5

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "BaseWidgetConfigure"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    new-instance v3, Landroid/util/JsonReader;

    .line 7
    .line 8
    invoke-direct {v3, p1}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    :try_start_1
    invoke-virtual {v3, p1}, Landroid/util/JsonReader;->setLenient(Z)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v3}, Landroid/util/JsonReader;->beginArray()V

    .line 21
    .line 22
    .line 23
    :goto_0
    invoke-virtual {v3}, Landroid/util/JsonReader;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    invoke-virtual {p0, v3, p2}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->f(Landroid/util/JsonReader;Z)Lׅ/s92;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    if-eqz v4, :cond_1

    .line 34
    .line 35
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    invoke-virtual {v3}, Landroid/util/JsonReader;->endArray()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    .line 41
    .line 42
    :cond_1
    :try_start_2
    invoke-virtual {v3}, Landroid/util/JsonReader;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    .line 43
    .line 44
    .line 45
    return-object p1

    .line 46
    :catch_0
    move-exception p2

    .line 47
    invoke-static {v1, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 48
    .line 49
    .line 50
    return-object p1

    .line 51
    :goto_1
    move-object v2, v3

    .line 52
    goto :goto_4

    .line 53
    :catchall_0
    move-exception p1

    .line 54
    goto :goto_1

    .line 55
    :catch_1
    move-exception p1

    .line 56
    goto :goto_2

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    goto :goto_4

    .line 59
    :catch_2
    move-exception p1

    .line 60
    move-object v3, v2

    .line 61
    :goto_2
    :try_start_3
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 62
    .line 63
    .line 64
    if-eqz v3, :cond_2

    .line 65
    .line 66
    :try_start_4
    invoke-virtual {v3}, Landroid/util/JsonReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3

    .line 67
    .line 68
    .line 69
    goto :goto_3

    .line 70
    :catch_3
    move-exception p1

    .line 71
    invoke-static {v1, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_3
    return-object v2

    .line 75
    :goto_4
    if-eqz v2, :cond_3

    .line 76
    .line 77
    :try_start_5
    invoke-virtual {v2}, Landroid/util/JsonReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 78
    .line 79
    .line 80
    goto :goto_5

    .line 81
    :catch_4
    move-exception p2

    .line 82
    invoke-static {v1, v0, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 83
    .line 84
    .line 85
    :cond_3
    :goto_5
    throw p1
.end method

.method public abstract у()I
.end method

.method public abstract х()Lcom/maxmpz/audioplayer/widgetpackcommon/В;
.end method
