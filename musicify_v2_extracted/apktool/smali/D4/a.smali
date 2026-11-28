.class public final LD4/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw4/n;


# instance fields
.field public final a:LC3/K;

.field public final b:Z

.field public final c:I

.field public final d:I

.field public final e:Ljava/lang/String;

.field public final f:F

.field public final g:I


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LC3/K;

    .line 5
    .line 6
    invoke-direct {v0}, LC3/K;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LD4/a;->a:LC3/K;

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const v1, 0x3f59999a    # 0.85f

    .line 16
    .line 17
    .line 18
    const-string v2, "sans-serif"

    .line 19
    .line 20
    const/4 v3, 0x0

    .line 21
    const/4 v4, 0x1

    .line 22
    if-ne v0, v4, :cond_4

    .line 23
    .line 24
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, [B

    .line 29
    .line 30
    array-length v0, v0

    .line 31
    const/16 v5, 0x30

    .line 32
    .line 33
    if-eq v0, v5, :cond_0

    .line 34
    .line 35
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, [B

    .line 40
    .line 41
    array-length v0, v0

    .line 42
    const/16 v5, 0x35

    .line 43
    .line 44
    if-ne v0, v5, :cond_4

    .line 45
    .line 46
    :cond_0
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, [B

    .line 51
    .line 52
    const/16 v0, 0x18

    .line 53
    .line 54
    aget-byte v5, p1, v0

    .line 55
    .line 56
    iput v5, p0, LD4/a;->c:I

    .line 57
    .line 58
    const/16 v5, 0x1a

    .line 59
    .line 60
    aget-byte v5, p1, v5

    .line 61
    .line 62
    and-int/lit16 v5, v5, 0xff

    .line 63
    .line 64
    shl-int/lit8 v0, v5, 0x18

    .line 65
    .line 66
    const/16 v5, 0x1b

    .line 67
    .line 68
    aget-byte v5, p1, v5

    .line 69
    .line 70
    and-int/lit16 v5, v5, 0xff

    .line 71
    .line 72
    shl-int/lit8 v5, v5, 0x10

    .line 73
    .line 74
    or-int/2addr v0, v5

    .line 75
    const/16 v5, 0x1c

    .line 76
    .line 77
    aget-byte v5, p1, v5

    .line 78
    .line 79
    and-int/lit16 v5, v5, 0xff

    .line 80
    .line 81
    shl-int/lit8 v5, v5, 0x8

    .line 82
    .line 83
    or-int/2addr v0, v5

    .line 84
    const/16 v5, 0x1d

    .line 85
    .line 86
    aget-byte v5, p1, v5

    .line 87
    .line 88
    and-int/lit16 v5, v5, 0xff

    .line 89
    .line 90
    or-int/2addr v0, v5

    .line 91
    iput v0, p0, LD4/a;->d:I

    .line 92
    .line 93
    array-length v0, p1

    .line 94
    const/16 v5, 0x2b

    .line 95
    .line 96
    sub-int/2addr v0, v5

    .line 97
    sget v6, LC3/d0;->a:I

    .line 98
    .line 99
    new-instance v6, Ljava/lang/String;

    .line 100
    .line 101
    sget-object v7, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 102
    .line 103
    invoke-direct {v6, p1, v5, v0, v7}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V

    .line 104
    .line 105
    .line 106
    const-string v0, "Serif"

    .line 107
    .line 108
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_1

    .line 113
    .line 114
    const-string v2, "serif"

    .line 115
    .line 116
    :cond_1
    iput-object v2, p0, LD4/a;->e:Ljava/lang/String;

    .line 117
    .line 118
    const/16 v0, 0x19

    .line 119
    .line 120
    aget-byte v0, p1, v0

    .line 121
    .line 122
    mul-int/lit8 v0, v0, 0x14

    .line 123
    .line 124
    iput v0, p0, LD4/a;->g:I

    .line 125
    .line 126
    aget-byte v2, p1, v3

    .line 127
    .line 128
    and-int/lit8 v2, v2, 0x20

    .line 129
    .line 130
    if-eqz v2, :cond_2

    .line 131
    .line 132
    move v3, v4

    .line 133
    :cond_2
    iput-boolean v3, p0, LD4/a;->b:Z

    .line 134
    .line 135
    if-eqz v3, :cond_3

    .line 136
    .line 137
    const/16 v1, 0xa

    .line 138
    .line 139
    aget-byte v1, p1, v1

    .line 140
    .line 141
    and-int/lit16 v1, v1, 0xff

    .line 142
    .line 143
    shl-int/lit8 v1, v1, 0x8

    .line 144
    .line 145
    const/16 v2, 0xb

    .line 146
    .line 147
    aget-byte p1, p1, v2

    .line 148
    .line 149
    and-int/lit16 p1, p1, 0xff

    .line 150
    .line 151
    or-int/2addr p1, v1

    .line 152
    int-to-float p1, p1

    .line 153
    int-to-float v0, v0

    .line 154
    div-float/2addr p1, v0

    .line 155
    const/4 v0, 0x0

    .line 156
    const v1, 0x3f733333    # 0.95f

    .line 157
    .line 158
    .line 159
    invoke-static {p1, v0, v1}, LC3/d0;->i(FFF)F

    .line 160
    .line 161
    .line 162
    move-result p1

    .line 163
    iput p1, p0, LD4/a;->f:F

    .line 164
    .line 165
    return-void

    .line 166
    :cond_3
    iput v1, p0, LD4/a;->f:F

    .line 167
    .line 168
    return-void

    .line 169
    :cond_4
    iput v3, p0, LD4/a;->c:I

    .line 170
    .line 171
    const/4 p1, -0x1

    .line 172
    iput p1, p0, LD4/a;->d:I

    .line 173
    .line 174
    iput-object v2, p0, LD4/a;->e:Ljava/lang/String;

    .line 175
    .line 176
    iput-boolean v3, p0, LD4/a;->b:Z

    .line 177
    .line 178
    iput v1, p0, LD4/a;->f:F

    .line 179
    .line 180
    iput p1, p0, LD4/a;->g:I

    .line 181
    .line 182
    return-void
.end method

.method public static c(Landroid/text/SpannableStringBuilder;IIIII)V
    .locals 0

    .line 1
    if-eq p1, p2, :cond_0

    .line 2
    .line 3
    and-int/lit16 p2, p1, 0xff

    .line 4
    .line 5
    shl-int/lit8 p2, p2, 0x18

    .line 6
    .line 7
    ushr-int/lit8 p1, p1, 0x8

    .line 8
    .line 9
    or-int/2addr p1, p2

    .line 10
    new-instance p2, Landroid/text/style/ForegroundColorSpan;

    .line 11
    .line 12
    invoke-direct {p2, p1}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    .line 13
    .line 14
    .line 15
    or-int/lit8 p1, p5, 0x21

    .line 16
    .line 17
    invoke-virtual {p0, p2, p3, p4, p1}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public static d(Landroid/text/SpannableStringBuilder;IIIII)V
    .locals 5

    .line 1
    if-eq p1, p2, :cond_7

    .line 2
    .line 3
    or-int/lit8 p2, p5, 0x21

    .line 4
    .line 5
    and-int/lit8 p5, p1, 0x1

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz p5, :cond_0

    .line 10
    .line 11
    move p5, v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move p5, v1

    .line 14
    :goto_0
    and-int/lit8 v2, p1, 0x2

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    move v2, v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move v2, v1

    .line 21
    :goto_1
    if-eqz p5, :cond_3

    .line 22
    .line 23
    if-eqz v2, :cond_2

    .line 24
    .line 25
    new-instance v3, Landroid/text/style/StyleSpan;

    .line 26
    .line 27
    const/4 v4, 0x3

    .line 28
    invoke-direct {v3, v4}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v3, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 32
    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_2
    new-instance v3, Landroid/text/style/StyleSpan;

    .line 36
    .line 37
    invoke-direct {v3, v0}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v3, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_3
    if-eqz v2, :cond_4

    .line 45
    .line 46
    new-instance v3, Landroid/text/style/StyleSpan;

    .line 47
    .line 48
    const/4 v4, 0x2

    .line 49
    invoke-direct {v3, v4}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, v3, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 53
    .line 54
    .line 55
    :cond_4
    :goto_2
    and-int/lit8 p1, p1, 0x4

    .line 56
    .line 57
    if-eqz p1, :cond_5

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_5
    move v0, v1

    .line 61
    :goto_3
    if-eqz v0, :cond_6

    .line 62
    .line 63
    new-instance p1, Landroid/text/style/UnderlineSpan;

    .line 64
    .line 65
    invoke-direct {p1}, Landroid/text/style/UnderlineSpan;-><init>()V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 69
    .line 70
    .line 71
    :cond_6
    if-nez v0, :cond_7

    .line 72
    .line 73
    if-nez p5, :cond_7

    .line 74
    .line 75
    if-nez v2, :cond_7

    .line 76
    .line 77
    new-instance p1, Landroid/text/style/StyleSpan;

    .line 78
    .line 79
    invoke-direct {p1, v1}, Landroid/text/style/StyleSpan;-><init>(I)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p0, p1, p3, p4, p2}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 83
    .line 84
    .line 85
    :cond_7
    return-void
.end method


# virtual methods
.method public final b([BIILw4/n$b;LC3/o;)V
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([BII",
            "Lw4/n$b;",
            "LC3/o<",
            "Lw4/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p5

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    add-int v4, v1, p3

    .line 9
    .line 10
    iget-object v5, v0, LD4/a;->a:LC3/K;

    .line 11
    .line 12
    move-object/from16 v6, p1

    .line 13
    .line 14
    invoke-virtual {v5, v6, v4}, LC3/K;->L([BI)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v5, v1}, LC3/K;->N(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v5}, LC3/K;->a()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v4, 0x2

    .line 25
    const/4 v6, 0x0

    .line 26
    if-lt v1, v4, :cond_0

    .line 27
    .line 28
    move v1, v3

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move v1, v6

    .line 31
    :goto_0
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v5}, LC3/K;->H()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_1

    .line 39
    .line 40
    const-string v1, ""

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_1
    iget v7, v5, LC3/K;->b:I

    .line 44
    .line 45
    invoke-virtual {v5}, LC3/K;->J()Ljava/nio/charset/Charset;

    .line 46
    .line 47
    .line 48
    move-result-object v8

    .line 49
    iget v9, v5, LC3/K;->b:I

    .line 50
    .line 51
    sub-int/2addr v9, v7

    .line 52
    sub-int/2addr v1, v9

    .line 53
    if-eqz v8, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    sget-object v8, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 57
    .line 58
    :goto_1
    invoke-virtual {v5, v1, v8}, LC3/K;->y(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :goto_2
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    if-eqz v7, :cond_3

    .line 67
    .line 68
    new-instance v8, Lw4/c;

    .line 69
    .line 70
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 71
    .line 72
    sget-object v9, LUf/l0;->e:LUf/l0;

    .line 73
    .line 74
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    invoke-direct/range {v8 .. v13}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 85
    .line 86
    .line 87
    invoke-interface {v2, v8}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_3
    new-instance v9, Landroid/text/SpannableStringBuilder;

    .line 92
    .line 93
    invoke-direct {v9, v1}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->length()I

    .line 97
    .line 98
    .line 99
    move-result v13

    .line 100
    const/4 v11, 0x0

    .line 101
    const/4 v12, 0x0

    .line 102
    iget v10, v0, LD4/a;->c:I

    .line 103
    .line 104
    const/high16 v14, 0xff0000

    .line 105
    .line 106
    invoke-static/range {v9 .. v14}, LD4/a;->d(Landroid/text/SpannableStringBuilder;IIIII)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->length()I

    .line 110
    .line 111
    .line 112
    move-result v13

    .line 113
    const/4 v11, -0x1

    .line 114
    iget v10, v0, LD4/a;->d:I

    .line 115
    .line 116
    invoke-static/range {v9 .. v14}, LD4/a;->c(Landroid/text/SpannableStringBuilder;IIIII)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->length()I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    const-string v7, "sans-serif"

    .line 124
    .line 125
    iget-object v8, v0, LD4/a;->e:Ljava/lang/String;

    .line 126
    .line 127
    if-eq v8, v7, :cond_4

    .line 128
    .line 129
    new-instance v7, Landroid/text/style/TypefaceSpan;

    .line 130
    .line 131
    invoke-direct {v7, v8}, Landroid/text/style/TypefaceSpan;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    const v8, 0xff0021

    .line 135
    .line 136
    .line 137
    invoke-virtual {v9, v7, v6, v1, v8}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 138
    .line 139
    .line 140
    :cond_4
    iget v1, v0, LD4/a;->f:F

    .line 141
    .line 142
    :goto_3
    invoke-virtual {v5}, LC3/K;->a()I

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    const/16 v8, 0x8

    .line 147
    .line 148
    if-lt v7, v8, :cond_d

    .line 149
    .line 150
    iget v7, v5, LC3/K;->b:I

    .line 151
    .line 152
    invoke-virtual {v5}, LC3/K;->m()I

    .line 153
    .line 154
    .line 155
    move-result v8

    .line 156
    invoke-virtual {v5}, LC3/K;->m()I

    .line 157
    .line 158
    .line 159
    move-result v10

    .line 160
    const v11, 0x7374796c

    .line 161
    .line 162
    .line 163
    if-ne v10, v11, :cond_a

    .line 164
    .line 165
    invoke-virtual {v5}, LC3/K;->a()I

    .line 166
    .line 167
    .line 168
    move-result v10

    .line 169
    if-lt v10, v4, :cond_5

    .line 170
    .line 171
    move v10, v3

    .line 172
    goto :goto_4

    .line 173
    :cond_5
    move v10, v6

    .line 174
    :goto_4
    invoke-static {v10}, LF3/m;->n(Z)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {v5}, LC3/K;->H()I

    .line 178
    .line 179
    .line 180
    move-result v15

    .line 181
    move v10, v6

    .line 182
    :goto_5
    if-ge v10, v15, :cond_9

    .line 183
    .line 184
    invoke-virtual {v5}, LC3/K;->a()I

    .line 185
    .line 186
    .line 187
    move-result v11

    .line 188
    const/16 v12, 0xc

    .line 189
    .line 190
    if-lt v11, v12, :cond_6

    .line 191
    .line 192
    move v11, v3

    .line 193
    goto :goto_6

    .line 194
    :cond_6
    move v11, v6

    .line 195
    :goto_6
    invoke-static {v11}, LF3/m;->n(Z)V

    .line 196
    .line 197
    .line 198
    invoke-virtual {v5}, LC3/K;->H()I

    .line 199
    .line 200
    .line 201
    move-result v12

    .line 202
    invoke-virtual {v5}, LC3/K;->H()I

    .line 203
    .line 204
    .line 205
    move-result v11

    .line 206
    invoke-virtual {v5, v4}, LC3/K;->O(I)V

    .line 207
    .line 208
    .line 209
    move v13, v10

    .line 210
    invoke-virtual {v5}, LC3/K;->A()I

    .line 211
    .line 212
    .line 213
    move-result v10

    .line 214
    invoke-virtual {v5, v3}, LC3/K;->O(I)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v5}, LC3/K;->m()I

    .line 218
    .line 219
    .line 220
    move-result v16

    .line 221
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->length()I

    .line 222
    .line 223
    .line 224
    move-result v14

    .line 225
    move/from16 p4, v3

    .line 226
    .line 227
    const-string v3, ")."

    .line 228
    .line 229
    if-le v11, v14, :cond_7

    .line 230
    .line 231
    const-string v14, "Truncating styl end ("

    .line 232
    .line 233
    const-string v6, ") to cueText.length() ("

    .line 234
    .line 235
    invoke-static {v11, v14, v6}, LJ3/e;->c(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 236
    .line 237
    .line 238
    move-result-object v6

    .line 239
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->length()I

    .line 240
    .line 241
    .line 242
    move-result v11

    .line 243
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 244
    .line 245
    .line 246
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-static {v6}, LC3/x;->g(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v9}, Landroid/text/SpannableStringBuilder;->length()I

    .line 257
    .line 258
    .line 259
    move-result v11

    .line 260
    :cond_7
    if-lt v12, v11, :cond_8

    .line 261
    .line 262
    new-instance v6, Ljava/lang/StringBuilder;

    .line 263
    .line 264
    const-string v10, "Ignoring styl with start ("

    .line 265
    .line 266
    invoke-direct {v6, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 270
    .line 271
    .line 272
    const-string v10, ") >= end ("

    .line 273
    .line 274
    invoke-virtual {v6, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 275
    .line 276
    .line 277
    invoke-virtual {v6, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v3

    .line 287
    invoke-static {v3}, LC3/x;->g(Ljava/lang/String;)V

    .line 288
    .line 289
    .line 290
    move v6, v13

    .line 291
    goto :goto_7

    .line 292
    :cond_8
    move v6, v13

    .line 293
    move v13, v11

    .line 294
    iget v11, v0, LD4/a;->c:I

    .line 295
    .line 296
    const/4 v14, 0x0

    .line 297
    invoke-static/range {v9 .. v14}, LD4/a;->d(Landroid/text/SpannableStringBuilder;IIIII)V

    .line 298
    .line 299
    .line 300
    iget v11, v0, LD4/a;->d:I

    .line 301
    .line 302
    move/from16 v10, v16

    .line 303
    .line 304
    invoke-static/range {v9 .. v14}, LD4/a;->c(Landroid/text/SpannableStringBuilder;IIIII)V

    .line 305
    .line 306
    .line 307
    :goto_7
    add-int/lit8 v10, v6, 0x1

    .line 308
    .line 309
    move/from16 v3, p4

    .line 310
    .line 311
    const/4 v6, 0x0

    .line 312
    goto/16 :goto_5

    .line 313
    .line 314
    :cond_9
    move/from16 p4, v3

    .line 315
    .line 316
    goto :goto_9

    .line 317
    :cond_a
    move/from16 p4, v3

    .line 318
    .line 319
    const v3, 0x74626f78

    .line 320
    .line 321
    .line 322
    if-ne v10, v3, :cond_c

    .line 323
    .line 324
    iget-boolean v3, v0, LD4/a;->b:Z

    .line 325
    .line 326
    if-eqz v3, :cond_c

    .line 327
    .line 328
    invoke-virtual {v5}, LC3/K;->a()I

    .line 329
    .line 330
    .line 331
    move-result v1

    .line 332
    if-lt v1, v4, :cond_b

    .line 333
    .line 334
    move/from16 v1, p4

    .line 335
    .line 336
    goto :goto_8

    .line 337
    :cond_b
    const/4 v1, 0x0

    .line 338
    :goto_8
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 339
    .line 340
    .line 341
    invoke-virtual {v5}, LC3/K;->H()I

    .line 342
    .line 343
    .line 344
    move-result v1

    .line 345
    int-to-float v1, v1

    .line 346
    iget v3, v0, LD4/a;->g:I

    .line 347
    .line 348
    int-to-float v3, v3

    .line 349
    div-float/2addr v1, v3

    .line 350
    const/4 v3, 0x0

    .line 351
    const v6, 0x3f733333    # 0.95f

    .line 352
    .line 353
    .line 354
    invoke-static {v1, v3, v6}, LC3/d0;->i(FFF)F

    .line 355
    .line 356
    .line 357
    move-result v1

    .line 358
    :cond_c
    :goto_9
    add-int/2addr v7, v8

    .line 359
    invoke-virtual {v5, v7}, LC3/K;->N(I)V

    .line 360
    .line 361
    .line 362
    move/from16 v3, p4

    .line 363
    .line 364
    const/4 v6, 0x0

    .line 365
    goto/16 :goto_3

    .line 366
    .line 367
    :cond_d
    new-instance v0, LB3/a$a;

    .line 368
    .line 369
    invoke-direct {v0}, LB3/a$a;-><init>()V

    .line 370
    .line 371
    .line 372
    iput-object v9, v0, LB3/a$a;->a:Ljava/lang/CharSequence;

    .line 373
    .line 374
    const/4 v3, 0x0

    .line 375
    iput-object v3, v0, LB3/a$a;->b:Landroid/graphics/Bitmap;

    .line 376
    .line 377
    iput v1, v0, LB3/a$a;->e:F

    .line 378
    .line 379
    const/4 v1, 0x0

    .line 380
    iput v1, v0, LB3/a$a;->f:I

    .line 381
    .line 382
    iput v1, v0, LB3/a$a;->g:I

    .line 383
    .line 384
    invoke-virtual {v0}, LB3/a$a;->a()LB3/a;

    .line 385
    .line 386
    .line 387
    move-result-object v0

    .line 388
    new-instance v3, Lw4/c;

    .line 389
    .line 390
    invoke-static {v0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 391
    .line 392
    .line 393
    move-result-object v4

    .line 394
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    invoke-direct/range {v3 .. v8}, Lw4/c;-><init>(Ljava/util/List;JJ)V

    .line 405
    .line 406
    .line 407
    invoke-interface {v2, v3}, LC3/o;->accept(Ljava/lang/Object;)V

    .line 408
    .line 409
    .line 410
    return-void
.end method
