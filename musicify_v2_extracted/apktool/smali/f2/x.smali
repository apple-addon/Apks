.class public final Lf2/x;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lf2/x$a;
    }
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:Z

.field public d:I

.field public e:I

.field public final f:Lf2/g;

.field public final g:Landroidx/constraintlayout/widget/c$a;

.field public h:I

.field public i:I

.field public j:I

.field public k:Ljava/lang/String;

.field public l:I

.field public m:Ljava/lang/String;

.field public n:I

.field public final o:Landroid/content/Context;

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:I

.field public u:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V
    .locals 9

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lf2/x;->b:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lf2/x;->c:Z

    .line 9
    .line 10
    iput v1, p0, Lf2/x;->d:I

    .line 11
    .line 12
    iput v0, p0, Lf2/x;->h:I

    .line 13
    .line 14
    iput v0, p0, Lf2/x;->i:I

    .line 15
    .line 16
    iput v1, p0, Lf2/x;->l:I

    .line 17
    .line 18
    const/4 v2, 0x0

    .line 19
    iput-object v2, p0, Lf2/x;->m:Ljava/lang/String;

    .line 20
    .line 21
    iput v0, p0, Lf2/x;->n:I

    .line 22
    .line 23
    iput v0, p0, Lf2/x;->p:I

    .line 24
    .line 25
    iput v0, p0, Lf2/x;->q:I

    .line 26
    .line 27
    iput v0, p0, Lf2/x;->r:I

    .line 28
    .line 29
    iput v0, p0, Lf2/x;->s:I

    .line 30
    .line 31
    iput v0, p0, Lf2/x;->t:I

    .line 32
    .line 33
    iput v0, p0, Lf2/x;->u:I

    .line 34
    .line 35
    iput-object p1, p0, Lf2/x;->o:Landroid/content/Context;

    .line 36
    .line 37
    :try_start_0
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getEventType()I

    .line 38
    .line 39
    .line 40
    move-result v2
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    :goto_0
    const/4 v3, 0x1

    .line 42
    if-eq v2, v3, :cond_8

    .line 43
    .line 44
    const-string v4, "ViewTransition"

    .line 45
    .line 46
    const/4 v5, 0x3

    .line 47
    const/4 v6, 0x2

    .line 48
    if-eq v2, v6, :cond_1

    .line 49
    .line 50
    if-eq v2, v5, :cond_0

    .line 51
    .line 52
    goto/16 :goto_3

    .line 53
    .line 54
    :cond_0
    :try_start_1
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_7

    .line 63
    .line 64
    goto/16 :goto_4

    .line 65
    .line 66
    :cond_1
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    const/4 v8, 0x4

    .line 75
    sparse-switch v7, :sswitch_data_0

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :sswitch_0
    const-string v4, "CustomAttribute"

    .line 80
    .line 81
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v2

    .line 85
    if-eqz v2, :cond_2

    .line 86
    .line 87
    move v2, v5

    .line 88
    goto :goto_2

    .line 89
    :sswitch_1
    const-string v4, "CustomMethod"

    .line 90
    .line 91
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_2

    .line 96
    .line 97
    move v2, v8

    .line 98
    goto :goto_2

    .line 99
    :sswitch_2
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_2

    .line 104
    .line 105
    move v2, v1

    .line 106
    goto :goto_2

    .line 107
    :sswitch_3
    const-string v4, "KeyFrameSet"

    .line 108
    .line 109
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-eqz v2, :cond_2

    .line 114
    .line 115
    move v2, v3

    .line 116
    goto :goto_2

    .line 117
    :sswitch_4
    const-string v4, "ConstraintOverride"

    .line 118
    .line 119
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    if-eqz v2, :cond_2

    .line 124
    .line 125
    move v2, v6

    .line 126
    goto :goto_2

    .line 127
    :cond_2
    :goto_1
    move v2, v0

    .line 128
    :goto_2
    if-eqz v2, :cond_6

    .line 129
    .line 130
    if-eq v2, v3, :cond_5

    .line 131
    .line 132
    if-eq v2, v6, :cond_4

    .line 133
    .line 134
    if-eq v2, v5, :cond_3

    .line 135
    .line 136
    if-eq v2, v8, :cond_3

    .line 137
    .line 138
    new-instance v2, Ljava/lang/Throwable;

    .line 139
    .line 140
    invoke-direct {v2}, Ljava/lang/Throwable;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v2}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    aget-object v2, v2, v3

    .line 148
    .line 149
    invoke-virtual {v2}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v2}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 153
    .line 154
    .line 155
    invoke-virtual {v2}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->getLineNumber()I

    .line 159
    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_3
    iget-object v2, p0, Lf2/x;->g:Landroidx/constraintlayout/widget/c$a;

    .line 163
    .line 164
    iget-object v2, v2, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 165
    .line 166
    invoke-static {p1, p2, v2}, Landroidx/constraintlayout/widget/a;->d(Landroid/content/Context;Landroid/content/res/XmlResourceParser;Ljava/util/HashMap;)V

    .line 167
    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_4
    invoke-static {p1, p2}, Landroidx/constraintlayout/widget/c;->d(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)Landroidx/constraintlayout/widget/c$a;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    iput-object v2, p0, Lf2/x;->g:Landroidx/constraintlayout/widget/c$a;

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_5
    new-instance v2, Lf2/g;

    .line 178
    .line 179
    invoke-direct {v2, p1, p2}, Lf2/g;-><init>(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    .line 180
    .line 181
    .line 182
    iput-object v2, p0, Lf2/x;->f:Lf2/g;

    .line 183
    .line 184
    goto :goto_3

    .line 185
    :cond_6
    invoke-virtual {p0, p1, p2}, Lf2/x;->d(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V

    .line 186
    .line 187
    .line 188
    :cond_7
    :goto_3
    invoke-interface {p2}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 189
    .line 190
    .line 191
    move-result v2
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 192
    goto/16 :goto_0

    .line 193
    .line 194
    :catch_0
    move-exception p0

    .line 195
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 196
    .line 197
    .line 198
    goto :goto_4

    .line 199
    :catch_1
    move-exception p0

    .line 200
    invoke-virtual {p0}, Lorg/xmlpull/v1/XmlPullParserException;->printStackTrace()V

    .line 201
    .line 202
    .line 203
    :cond_8
    :goto_4
    return-void

    .line 204
    nop

    .line 205
    :sswitch_data_0
    .sparse-switch
        -0x74f4db17 -> :sswitch_4
        -0x49df9cec -> :sswitch_3
        0x3b205fa -> :sswitch_2
        0x15d883d2 -> :sswitch_1
        0x6acd460b -> :sswitch_0
    .end sparse-switch
.end method


# virtual methods
.method public final varargs a(Lf2/y;Lf2/q;ILandroidx/constraintlayout/widget/c;[Landroid/view/View;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    iget-boolean v5, v0, Lf2/x;->c:Z

    .line 12
    .line 13
    if-eqz v5, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    iget v5, v0, Lf2/x;->e:I

    .line 17
    .line 18
    iget-object v6, v0, Lf2/x;->f:Lf2/g;

    .line 19
    .line 20
    const/4 v8, 0x1

    .line 21
    const/4 v9, 0x2

    .line 22
    const/4 v10, -0x1

    .line 23
    const/4 v11, 0x0

    .line 24
    if-ne v5, v9, :cond_a

    .line 25
    .line 26
    aget-object v2, v4, v11

    .line 27
    .line 28
    new-instance v13, Lf2/n;

    .line 29
    .line 30
    invoke-direct {v13, v2}, Lf2/n;-><init>(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    iget-object v3, v13, Lf2/n;->f:Lf2/r;

    .line 34
    .line 35
    const/4 v4, 0x0

    .line 36
    iput v4, v3, Lf2/r;->c:F

    .line 37
    .line 38
    iput v4, v3, Lf2/r;->d:F

    .line 39
    .line 40
    iput-boolean v8, v13, Lf2/n;->H:Z

    .line 41
    .line 42
    invoke-virtual {v2}, Landroid/view/View;->getX()F

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    invoke-virtual {v2}, Landroid/view/View;->getY()F

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 51
    .line 52
    .line 53
    move-result v11

    .line 54
    int-to-float v11, v11

    .line 55
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 56
    .line 57
    .line 58
    move-result v12

    .line 59
    int-to-float v12, v12

    .line 60
    invoke-virtual {v3, v4, v5, v11, v12}, Lf2/r;->n(FFFF)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Landroid/view/View;->getX()F

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    invoke-virtual {v2}, Landroid/view/View;->getY()F

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    int-to-float v5, v5

    .line 76
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 77
    .line 78
    .line 79
    move-result v11

    .line 80
    int-to-float v11, v11

    .line 81
    iget-object v12, v13, Lf2/n;->g:Lf2/r;

    .line 82
    .line 83
    invoke-virtual {v12, v3, v4, v5, v11}, Lf2/r;->n(FFFF)V

    .line 84
    .line 85
    .line 86
    iget-object v3, v13, Lf2/n;->h:Lf2/l;

    .line 87
    .line 88
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 89
    .line 90
    .line 91
    invoke-virtual {v2}, Landroid/view/View;->getX()F

    .line 92
    .line 93
    .line 94
    invoke-virtual {v2}, Landroid/view/View;->getY()F

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 98
    .line 99
    .line 100
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v2}, Lf2/l;->e(Landroid/view/View;)V

    .line 104
    .line 105
    .line 106
    iget-object v3, v13, Lf2/n;->i:Lf2/l;

    .line 107
    .line 108
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2}, Landroid/view/View;->getX()F

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2}, Landroid/view/View;->getY()F

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    .line 121
    .line 122
    .line 123
    invoke-virtual {v3, v2}, Lf2/l;->e(Landroid/view/View;)V

    .line 124
    .line 125
    .line 126
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 127
    .line 128
    .line 129
    move-result-object v2

    .line 130
    iget-object v3, v6, Lf2/g;->a:Ljava/util/HashMap;

    .line 131
    .line 132
    invoke-virtual {v3, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    check-cast v2, Ljava/util/ArrayList;

    .line 137
    .line 138
    if-eqz v2, :cond_1

    .line 139
    .line 140
    iget-object v3, v13, Lf2/n;->w:Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 143
    .line 144
    .line 145
    :cond_1
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 150
    .line 151
    .line 152
    move-result v3

    .line 153
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 154
    .line 155
    .line 156
    invoke-virtual {v13, v2, v3}, Lf2/n;->g(II)V

    .line 157
    .line 158
    .line 159
    new-instance v11, Lf2/x$a;

    .line 160
    .line 161
    iget v14, v0, Lf2/x;->h:I

    .line 162
    .line 163
    iget v15, v0, Lf2/x;->i:I

    .line 164
    .line 165
    iget v2, v0, Lf2/x;->b:I

    .line 166
    .line 167
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 168
    .line 169
    .line 170
    move-result-object v1

    .line 171
    iget v3, v0, Lf2/x;->l:I

    .line 172
    .line 173
    const/4 v4, -0x2

    .line 174
    if-eq v3, v4, :cond_9

    .line 175
    .line 176
    if-eq v3, v10, :cond_8

    .line 177
    .line 178
    if-eqz v3, :cond_7

    .line 179
    .line 180
    if-eq v3, v8, :cond_6

    .line 181
    .line 182
    if-eq v3, v9, :cond_5

    .line 183
    .line 184
    const/4 v1, 0x4

    .line 185
    if-eq v3, v1, :cond_4

    .line 186
    .line 187
    const/4 v1, 0x5

    .line 188
    if-eq v3, v1, :cond_3

    .line 189
    .line 190
    const/4 v1, 0x6

    .line 191
    if-eq v3, v1, :cond_2

    .line 192
    .line 193
    const/16 v17, 0x0

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_2
    new-instance v7, Landroid/view/animation/AnticipateInterpolator;

    .line 197
    .line 198
    invoke-direct {v7}, Landroid/view/animation/AnticipateInterpolator;-><init>()V

    .line 199
    .line 200
    .line 201
    :goto_0
    move-object/from16 v17, v7

    .line 202
    .line 203
    goto :goto_1

    .line 204
    :cond_3
    new-instance v7, Landroid/view/animation/OvershootInterpolator;

    .line 205
    .line 206
    invoke-direct {v7}, Landroid/view/animation/OvershootInterpolator;-><init>()V

    .line 207
    .line 208
    .line 209
    goto :goto_0

    .line 210
    :cond_4
    new-instance v7, Landroid/view/animation/BounceInterpolator;

    .line 211
    .line 212
    invoke-direct {v7}, Landroid/view/animation/BounceInterpolator;-><init>()V

    .line 213
    .line 214
    .line 215
    goto :goto_0

    .line 216
    :cond_5
    new-instance v7, Landroid/view/animation/DecelerateInterpolator;

    .line 217
    .line 218
    invoke-direct {v7}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 219
    .line 220
    .line 221
    goto :goto_0

    .line 222
    :cond_6
    new-instance v7, Landroid/view/animation/AccelerateInterpolator;

    .line 223
    .line 224
    invoke-direct {v7}, Landroid/view/animation/AccelerateInterpolator;-><init>()V

    .line 225
    .line 226
    .line 227
    goto :goto_0

    .line 228
    :cond_7
    new-instance v7, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 229
    .line 230
    invoke-direct {v7}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 231
    .line 232
    .line 233
    goto :goto_0

    .line 234
    :cond_8
    iget-object v1, v0, Lf2/x;->m:Ljava/lang/String;

    .line 235
    .line 236
    invoke-static {v1}, LX1/c;->c(Ljava/lang/String;)LX1/c;

    .line 237
    .line 238
    .line 239
    move-result-object v1

    .line 240
    new-instance v7, Lf2/w;

    .line 241
    .line 242
    invoke-direct {v7, v1}, Lf2/w;-><init>(LX1/c;)V

    .line 243
    .line 244
    .line 245
    goto :goto_0

    .line 246
    :cond_9
    iget v3, v0, Lf2/x;->n:I

    .line 247
    .line 248
    invoke-static {v1, v3}, Landroid/view/animation/AnimationUtils;->loadInterpolator(Landroid/content/Context;I)Landroid/view/animation/Interpolator;

    .line 249
    .line 250
    .line 251
    move-result-object v7

    .line 252
    goto :goto_0

    .line 253
    :goto_1
    iget v1, v0, Lf2/x;->p:I

    .line 254
    .line 255
    iget v0, v0, Lf2/x;->q:I

    .line 256
    .line 257
    move-object/from16 v12, p1

    .line 258
    .line 259
    move/from16 v19, v0

    .line 260
    .line 261
    move/from16 v18, v1

    .line 262
    .line 263
    move/from16 v16, v2

    .line 264
    .line 265
    invoke-direct/range {v11 .. v19}, Lf2/x$a;-><init>(Lf2/y;Lf2/n;IIILandroid/view/animation/Interpolator;II)V

    .line 266
    .line 267
    .line 268
    return-void

    .line 269
    :cond_a
    iget-object v9, v0, Lf2/x;->g:Landroidx/constraintlayout/widget/c$a;

    .line 270
    .line 271
    if-ne v5, v8, :cond_10

    .line 272
    .line 273
    invoke-virtual {v1}, Lf2/q;->getConstraintSetIds()[I

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    move v8, v11

    .line 278
    :goto_2
    array-length v12, v5

    .line 279
    if-ge v8, v12, :cond_10

    .line 280
    .line 281
    aget v12, v5, v8

    .line 282
    .line 283
    if-ne v12, v2, :cond_b

    .line 284
    .line 285
    goto :goto_5

    .line 286
    :cond_b
    iget-object v13, v1, Lf2/q;->U:Lf2/s;

    .line 287
    .line 288
    if-nez v13, :cond_c

    .line 289
    .line 290
    const/4 v12, 0x0

    .line 291
    goto :goto_3

    .line 292
    :cond_c
    invoke-virtual {v13, v12}, Lf2/s;->b(I)Landroidx/constraintlayout/widget/c;

    .line 293
    .line 294
    .line 295
    move-result-object v12

    .line 296
    :goto_3
    array-length v13, v4

    .line 297
    move v14, v11

    .line 298
    :goto_4
    if-ge v14, v13, :cond_f

    .line 299
    .line 300
    aget-object v15, v4, v14

    .line 301
    .line 302
    invoke-virtual {v15}, Landroid/view/View;->getId()I

    .line 303
    .line 304
    .line 305
    move-result v15

    .line 306
    invoke-virtual {v12, v15}, Landroidx/constraintlayout/widget/c;->j(I)Landroidx/constraintlayout/widget/c$a;

    .line 307
    .line 308
    .line 309
    move-result-object v15

    .line 310
    if-eqz v9, :cond_e

    .line 311
    .line 312
    iget-object v7, v9, Landroidx/constraintlayout/widget/c$a;->h:Landroidx/constraintlayout/widget/c$a$a;

    .line 313
    .line 314
    if-eqz v7, :cond_d

    .line 315
    .line 316
    invoke-virtual {v7, v15}, Landroidx/constraintlayout/widget/c$a$a;->e(Landroidx/constraintlayout/widget/c$a;)V

    .line 317
    .line 318
    .line 319
    :cond_d
    iget-object v7, v15, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 320
    .line 321
    iget-object v15, v9, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 322
    .line 323
    invoke-virtual {v7, v15}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 324
    .line 325
    .line 326
    :cond_e
    add-int/lit8 v14, v14, 0x1

    .line 327
    .line 328
    goto :goto_4

    .line 329
    :cond_f
    :goto_5
    add-int/lit8 v8, v8, 0x1

    .line 330
    .line 331
    goto :goto_2

    .line 332
    :cond_10
    new-instance v5, Landroidx/constraintlayout/widget/c;

    .line 333
    .line 334
    invoke-direct {v5}, Landroidx/constraintlayout/widget/c;-><init>()V

    .line 335
    .line 336
    .line 337
    iget-object v7, v5, Landroidx/constraintlayout/widget/c;->f:Ljava/util/HashMap;

    .line 338
    .line 339
    invoke-virtual {v7}, Ljava/util/HashMap;->clear()V

    .line 340
    .line 341
    .line 342
    iget-object v8, v3, Landroidx/constraintlayout/widget/c;->f:Ljava/util/HashMap;

    .line 343
    .line 344
    invoke-virtual {v8}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 345
    .line 346
    .line 347
    move-result-object v8

    .line 348
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 349
    .line 350
    .line 351
    move-result-object v8

    .line 352
    :goto_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 353
    .line 354
    .line 355
    move-result v12

    .line 356
    if-eqz v12, :cond_12

    .line 357
    .line 358
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v12

    .line 362
    check-cast v12, Ljava/lang/Integer;

    .line 363
    .line 364
    iget-object v13, v3, Landroidx/constraintlayout/widget/c;->f:Ljava/util/HashMap;

    .line 365
    .line 366
    invoke-virtual {v13, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v13

    .line 370
    check-cast v13, Landroidx/constraintlayout/widget/c$a;

    .line 371
    .line 372
    if-nez v13, :cond_11

    .line 373
    .line 374
    goto :goto_6

    .line 375
    :cond_11
    invoke-virtual {v13}, Landroidx/constraintlayout/widget/c$a;->b()Landroidx/constraintlayout/widget/c$a;

    .line 376
    .line 377
    .line 378
    move-result-object v13

    .line 379
    invoke-virtual {v7, v12, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 380
    .line 381
    .line 382
    goto :goto_6

    .line 383
    :cond_12
    array-length v7, v4

    .line 384
    move v8, v11

    .line 385
    :goto_7
    if-ge v8, v7, :cond_15

    .line 386
    .line 387
    aget-object v12, v4, v8

    .line 388
    .line 389
    invoke-virtual {v12}, Landroid/view/View;->getId()I

    .line 390
    .line 391
    .line 392
    move-result v12

    .line 393
    invoke-virtual {v5, v12}, Landroidx/constraintlayout/widget/c;->j(I)Landroidx/constraintlayout/widget/c$a;

    .line 394
    .line 395
    .line 396
    move-result-object v12

    .line 397
    if-eqz v9, :cond_14

    .line 398
    .line 399
    iget-object v13, v9, Landroidx/constraintlayout/widget/c$a;->h:Landroidx/constraintlayout/widget/c$a$a;

    .line 400
    .line 401
    if-eqz v13, :cond_13

    .line 402
    .line 403
    invoke-virtual {v13, v12}, Landroidx/constraintlayout/widget/c$a$a;->e(Landroidx/constraintlayout/widget/c$a;)V

    .line 404
    .line 405
    .line 406
    :cond_13
    iget-object v12, v12, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 407
    .line 408
    iget-object v13, v9, Landroidx/constraintlayout/widget/c$a;->g:Ljava/util/HashMap;

    .line 409
    .line 410
    invoke-virtual {v12, v13}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 411
    .line 412
    .line 413
    :cond_14
    add-int/lit8 v8, v8, 0x1

    .line 414
    .line 415
    goto :goto_7

    .line 416
    :cond_15
    invoke-virtual {v1, v2, v5}, Lf2/q;->H(ILandroidx/constraintlayout/widget/c;)V

    .line 417
    .line 418
    .line 419
    const v5, 0x7f0a0b5d

    .line 420
    .line 421
    .line 422
    invoke-virtual {v1, v5, v3}, Lf2/q;->H(ILandroidx/constraintlayout/widget/c;)V

    .line 423
    .line 424
    .line 425
    invoke-virtual {v1, v5}, Lf2/q;->D(I)V

    .line 426
    .line 427
    .line 428
    new-instance v3, Lf2/s$b;

    .line 429
    .line 430
    iget-object v5, v1, Lf2/q;->U:Lf2/s;

    .line 431
    .line 432
    invoke-direct {v3, v5, v2}, Lf2/s$b;-><init>(Lf2/s;I)V

    .line 433
    .line 434
    .line 435
    array-length v2, v4

    .line 436
    :goto_8
    if-ge v11, v2, :cond_19

    .line 437
    .line 438
    aget-object v5, v4, v11

    .line 439
    .line 440
    iget v7, v0, Lf2/x;->h:I

    .line 441
    .line 442
    if-eq v7, v10, :cond_16

    .line 443
    .line 444
    const/16 v8, 0x8

    .line 445
    .line 446
    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    .line 447
    .line 448
    .line 449
    move-result v7

    .line 450
    iput v7, v3, Lf2/s$b;->h:I

    .line 451
    .line 452
    :cond_16
    iget v7, v0, Lf2/x;->d:I

    .line 453
    .line 454
    iput v7, v3, Lf2/s$b;->p:I

    .line 455
    .line 456
    iget v7, v0, Lf2/x;->l:I

    .line 457
    .line 458
    iget-object v8, v0, Lf2/x;->m:Ljava/lang/String;

    .line 459
    .line 460
    iget v9, v0, Lf2/x;->n:I

    .line 461
    .line 462
    iput v7, v3, Lf2/s$b;->e:I

    .line 463
    .line 464
    iput-object v8, v3, Lf2/s$b;->f:Ljava/lang/String;

    .line 465
    .line 466
    iput v9, v3, Lf2/s$b;->g:I

    .line 467
    .line 468
    invoke-virtual {v5}, Landroid/view/View;->getId()I

    .line 469
    .line 470
    .line 471
    move-result v5

    .line 472
    if-eqz v6, :cond_18

    .line 473
    .line 474
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 475
    .line 476
    .line 477
    move-result-object v7

    .line 478
    iget-object v8, v6, Lf2/g;->a:Ljava/util/HashMap;

    .line 479
    .line 480
    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v7

    .line 484
    check-cast v7, Ljava/util/ArrayList;

    .line 485
    .line 486
    new-instance v8, Lf2/g;

    .line 487
    .line 488
    invoke-direct {v8}, Lf2/g;-><init>()V

    .line 489
    .line 490
    .line 491
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 492
    .line 493
    .line 494
    move-result-object v7

    .line 495
    :goto_9
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 496
    .line 497
    .line 498
    move-result v9

    .line 499
    if-eqz v9, :cond_17

    .line 500
    .line 501
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    move-result-object v9

    .line 505
    check-cast v9, Lf2/d;

    .line 506
    .line 507
    invoke-virtual {v9}, Lf2/d;->b()Lf2/d;

    .line 508
    .line 509
    .line 510
    move-result-object v9

    .line 511
    iput v5, v9, Lf2/d;->b:I

    .line 512
    .line 513
    invoke-virtual {v8, v9}, Lf2/g;->b(Lf2/d;)V

    .line 514
    .line 515
    .line 516
    goto :goto_9

    .line 517
    :cond_17
    iget-object v5, v3, Lf2/s$b;->k:Ljava/util/ArrayList;

    .line 518
    .line 519
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 520
    .line 521
    .line 522
    :cond_18
    add-int/lit8 v11, v11, 0x1

    .line 523
    .line 524
    goto :goto_8

    .line 525
    :cond_19
    invoke-virtual {v1, v3}, Lf2/q;->setTransition(Lf2/s$b;)V

    .line 526
    .line 527
    .line 528
    new-instance v2, LA3/i;

    .line 529
    .line 530
    const/4 v3, 0x2

    .line 531
    invoke-direct {v2, v0, v3, v4}, LA3/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    const/high16 v0, 0x3f800000    # 1.0f

    .line 535
    .line 536
    invoke-virtual {v1, v0}, Lf2/q;->r(F)V

    .line 537
    .line 538
    .line 539
    iput-object v2, v1, Lf2/q;->Y0:LA3/i;

    .line 540
    .line 541
    return-void
.end method

.method public final b(Landroid/view/View;)Z
    .locals 4

    .line 1
    iget v0, p0, Lf2/x;->r:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, -0x1

    .line 6
    if-ne v0, v3, :cond_0

    .line 7
    .line 8
    :goto_0
    move v0, v2

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    move v0, v1

    .line 18
    :goto_1
    iget p0, p0, Lf2/x;->s:I

    .line 19
    .line 20
    if-ne p0, v3, :cond_2

    .line 21
    .line 22
    :goto_2
    move p0, v2

    .line 23
    goto :goto_3

    .line 24
    :cond_2
    invoke-virtual {p1, p0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-nez p0, :cond_3

    .line 29
    .line 30
    goto :goto_2

    .line 31
    :cond_3
    move p0, v1

    .line 32
    :goto_3
    if-eqz v0, :cond_4

    .line 33
    .line 34
    if-eqz p0, :cond_4

    .line 35
    .line 36
    return v2

    .line 37
    :cond_4
    return v1
.end method

.method public final c(Landroid/view/View;)Z
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    iget v1, p0, Lf2/x;->j:I

    .line 6
    .line 7
    const/4 v2, -0x1

    .line 8
    if-ne v1, v2, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, Lf2/x;->k:Ljava/lang/String;

    .line 11
    .line 12
    if-nez v1, :cond_1

    .line 13
    .line 14
    return v0

    .line 15
    :cond_1
    invoke-virtual {p0, p1}, Lf2/x;->b(Landroid/view/View;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    return v0

    .line 22
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    iget v2, p0, Lf2/x;->j:I

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    if-ne v1, v2, :cond_3

    .line 30
    .line 31
    return v3

    .line 32
    :cond_3
    iget-object v1, p0, Lf2/x;->k:Ljava/lang/String;

    .line 33
    .line 34
    if-nez v1, :cond_4

    .line 35
    .line 36
    return v0

    .line 37
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    instance-of v1, v1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 42
    .line 43
    if-eqz v1, :cond_5

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout$b;

    .line 50
    .line 51
    iget-object p1, p1, Landroidx/constraintlayout/widget/ConstraintLayout$b;->Y:Ljava/lang/String;

    .line 52
    .line 53
    if-eqz p1, :cond_5

    .line 54
    .line 55
    iget-object p0, p0, Lf2/x;->k:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {p1, p0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-eqz p0, :cond_5

    .line 62
    .line 63
    return v3

    .line 64
    :cond_5
    return v0
.end method

.method public final d(Landroid/content/Context;Landroid/content/res/XmlResourceParser;)V
    .locals 7

    .line 1
    invoke-static {p2}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Lg2/d;->y:[I

    .line 6
    .line 7
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->getIndexCount()I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    const/4 v0, 0x0

    .line 16
    :goto_0
    if-ge v0, p2, :cond_14

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->getIndex(I)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 23
    .line 24
    iget v2, p0, Lf2/x;->a:I

    .line 25
    .line 26
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iput v1, p0, Lf2/x;->a:I

    .line 31
    .line 32
    goto/16 :goto_1

    .line 33
    .line 34
    :cond_0
    const/16 v2, 0x8

    .line 35
    .line 36
    const/4 v3, 0x3

    .line 37
    const/4 v4, -0x1

    .line 38
    if-ne v1, v2, :cond_3

    .line 39
    .line 40
    sget-boolean v2, Lf2/q;->i1:Z

    .line 41
    .line 42
    if-eqz v2, :cond_1

    .line 43
    .line 44
    iget v2, p0, Lf2/x;->j:I

    .line 45
    .line 46
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    iput v2, p0, Lf2/x;->j:I

    .line 51
    .line 52
    if-ne v2, v4, :cond_13

    .line 53
    .line 54
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    iput-object v1, p0, Lf2/x;->k:Ljava/lang/String;

    .line 59
    .line 60
    goto/16 :goto_1

    .line 61
    .line 62
    :cond_1
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget v2, v2, Landroid/util/TypedValue;->type:I

    .line 67
    .line 68
    if-ne v2, v3, :cond_2

    .line 69
    .line 70
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    iput-object v1, p0, Lf2/x;->k:Ljava/lang/String;

    .line 75
    .line 76
    goto/16 :goto_1

    .line 77
    .line 78
    :cond_2
    iget v2, p0, Lf2/x;->j:I

    .line 79
    .line 80
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    iput v1, p0, Lf2/x;->j:I

    .line 85
    .line 86
    goto/16 :goto_1

    .line 87
    .line 88
    :cond_3
    const/16 v2, 0x9

    .line 89
    .line 90
    if-ne v1, v2, :cond_4

    .line 91
    .line 92
    iget v2, p0, Lf2/x;->b:I

    .line 93
    .line 94
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    iput v1, p0, Lf2/x;->b:I

    .line 99
    .line 100
    goto/16 :goto_1

    .line 101
    .line 102
    :cond_4
    const/16 v2, 0xc

    .line 103
    .line 104
    if-ne v1, v2, :cond_5

    .line 105
    .line 106
    iget-boolean v2, p0, Lf2/x;->c:Z

    .line 107
    .line 108
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    iput-boolean v1, p0, Lf2/x;->c:Z

    .line 113
    .line 114
    goto/16 :goto_1

    .line 115
    .line 116
    :cond_5
    const/16 v2, 0xa

    .line 117
    .line 118
    if-ne v1, v2, :cond_6

    .line 119
    .line 120
    iget v2, p0, Lf2/x;->d:I

    .line 121
    .line 122
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 123
    .line 124
    .line 125
    move-result v1

    .line 126
    iput v1, p0, Lf2/x;->d:I

    .line 127
    .line 128
    goto/16 :goto_1

    .line 129
    .line 130
    :cond_6
    const/4 v2, 0x4

    .line 131
    if-ne v1, v2, :cond_7

    .line 132
    .line 133
    iget v2, p0, Lf2/x;->h:I

    .line 134
    .line 135
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 136
    .line 137
    .line 138
    move-result v1

    .line 139
    iput v1, p0, Lf2/x;->h:I

    .line 140
    .line 141
    goto/16 :goto_1

    .line 142
    .line 143
    :cond_7
    const/16 v2, 0xd

    .line 144
    .line 145
    if-ne v1, v2, :cond_8

    .line 146
    .line 147
    iget v2, p0, Lf2/x;->i:I

    .line 148
    .line 149
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    iput v1, p0, Lf2/x;->i:I

    .line 154
    .line 155
    goto/16 :goto_1

    .line 156
    .line 157
    :cond_8
    const/16 v2, 0xe

    .line 158
    .line 159
    if-ne v1, v2, :cond_9

    .line 160
    .line 161
    iget v2, p0, Lf2/x;->e:I

    .line 162
    .line 163
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    iput v1, p0, Lf2/x;->e:I

    .line 168
    .line 169
    goto/16 :goto_1

    .line 170
    .line 171
    :cond_9
    const/4 v2, 0x7

    .line 172
    const/4 v5, 0x1

    .line 173
    if-ne v1, v2, :cond_d

    .line 174
    .line 175
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->peekValue(I)Landroid/util/TypedValue;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    iget v2, v2, Landroid/util/TypedValue;->type:I

    .line 180
    .line 181
    const/4 v6, -0x2

    .line 182
    if-ne v2, v5, :cond_a

    .line 183
    .line 184
    invoke-virtual {p1, v1, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    iput v1, p0, Lf2/x;->n:I

    .line 189
    .line 190
    if-eq v1, v4, :cond_13

    .line 191
    .line 192
    iput v6, p0, Lf2/x;->l:I

    .line 193
    .line 194
    goto/16 :goto_1

    .line 195
    .line 196
    :cond_a
    if-ne v2, v3, :cond_c

    .line 197
    .line 198
    invoke-virtual {p1, v1}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    iput-object v2, p0, Lf2/x;->m:Ljava/lang/String;

    .line 203
    .line 204
    if-eqz v2, :cond_b

    .line 205
    .line 206
    const-string v3, "/"

    .line 207
    .line 208
    invoke-virtual {v2, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    if-lez v2, :cond_b

    .line 213
    .line 214
    invoke-virtual {p1, v1, v4}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    iput v1, p0, Lf2/x;->n:I

    .line 219
    .line 220
    iput v6, p0, Lf2/x;->l:I

    .line 221
    .line 222
    goto :goto_1

    .line 223
    :cond_b
    iput v4, p0, Lf2/x;->l:I

    .line 224
    .line 225
    goto :goto_1

    .line 226
    :cond_c
    iget v2, p0, Lf2/x;->l:I

    .line 227
    .line 228
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    iput v1, p0, Lf2/x;->l:I

    .line 233
    .line 234
    goto :goto_1

    .line 235
    :cond_d
    const/16 v2, 0xb

    .line 236
    .line 237
    if-ne v1, v2, :cond_e

    .line 238
    .line 239
    iget v2, p0, Lf2/x;->p:I

    .line 240
    .line 241
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 242
    .line 243
    .line 244
    move-result v1

    .line 245
    iput v1, p0, Lf2/x;->p:I

    .line 246
    .line 247
    goto :goto_1

    .line 248
    :cond_e
    if-ne v1, v3, :cond_f

    .line 249
    .line 250
    iget v2, p0, Lf2/x;->q:I

    .line 251
    .line 252
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 253
    .line 254
    .line 255
    move-result v1

    .line 256
    iput v1, p0, Lf2/x;->q:I

    .line 257
    .line 258
    goto :goto_1

    .line 259
    :cond_f
    const/4 v2, 0x6

    .line 260
    if-ne v1, v2, :cond_10

    .line 261
    .line 262
    iget v2, p0, Lf2/x;->r:I

    .line 263
    .line 264
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 265
    .line 266
    .line 267
    move-result v1

    .line 268
    iput v1, p0, Lf2/x;->r:I

    .line 269
    .line 270
    goto :goto_1

    .line 271
    :cond_10
    const/4 v2, 0x5

    .line 272
    if-ne v1, v2, :cond_11

    .line 273
    .line 274
    iget v2, p0, Lf2/x;->s:I

    .line 275
    .line 276
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 277
    .line 278
    .line 279
    move-result v1

    .line 280
    iput v1, p0, Lf2/x;->s:I

    .line 281
    .line 282
    goto :goto_1

    .line 283
    :cond_11
    const/4 v2, 0x2

    .line 284
    if-ne v1, v2, :cond_12

    .line 285
    .line 286
    iget v2, p0, Lf2/x;->u:I

    .line 287
    .line 288
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 289
    .line 290
    .line 291
    move-result v1

    .line 292
    iput v1, p0, Lf2/x;->u:I

    .line 293
    .line 294
    goto :goto_1

    .line 295
    :cond_12
    if-ne v1, v5, :cond_13

    .line 296
    .line 297
    iget v2, p0, Lf2/x;->t:I

    .line 298
    .line 299
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    iput v1, p0, Lf2/x;->t:I

    .line 304
    .line 305
    :cond_13
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 306
    .line 307
    goto/16 :goto_0

    .line 308
    .line 309
    :cond_14
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 310
    .line 311
    .line 312
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ViewTransition("

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lf2/x;->o:Landroid/content/Context;

    .line 9
    .line 10
    iget p0, p0, Lf2/x;->a:I

    .line 11
    .line 12
    invoke-static {v1, p0}, Lf2/a;->b(Landroid/content/Context;I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string p0, ")"

    .line 20
    .line 21
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
