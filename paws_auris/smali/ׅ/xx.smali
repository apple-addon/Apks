.class public final Lׅ/xx;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/Comparator;


# static fields
.field public static final B:Lׅ/xx;

.field public static final А:Lׅ/xx;


# instance fields
.field public final synthetic В:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/xx;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lׅ/xx;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/xx;->B:Lׅ/xx;

    .line 8
    .line 9
    new-instance v0, Lׅ/xx;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Lׅ/xx;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lׅ/xx;->А:Lׅ/xx;

    .line 16
    .line 17
    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/xx;->В:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 6

    .line 1
    iget v0, p0, Lׅ/xx;->В:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, -0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    packed-switch v0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, Lcom/google/android/gms/location/ActivityTransition;

    .line 10
    .line 11
    check-cast p2, Lcom/google/android/gms/location/ActivityTransition;

    .line 12
    .line 13
    invoke-static {p1}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p2}, Lׅ/uh;->Н(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget v0, p1, Lcom/google/android/gms/location/ActivityTransition;->B:I

    .line 20
    .line 21
    iget v4, p2, Lcom/google/android/gms/location/ActivityTransition;->B:I

    .line 22
    .line 23
    if-eq v0, v4, :cond_0

    .line 24
    .line 25
    if-lt v0, v4, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget p1, p1, Lcom/google/android/gms/location/ActivityTransition;->A:I

    .line 29
    .line 30
    iget p2, p2, Lcom/google/android/gms/location/ActivityTransition;->A:I

    .line 31
    .line 32
    if-ne p1, p2, :cond_1

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    if-ge p1, p2, :cond_3

    .line 37
    .line 38
    :cond_2
    const/4 v1, -0x1

    .line 39
    :cond_3
    :goto_0
    return v1

    .line 40
    :pswitch_0
    check-cast p1, Lׅ/vb2;

    .line 41
    .line 42
    iget-object p1, p1, Lׅ/vb2;->В:Lokio/Path;

    .line 43
    .line 44
    check-cast p2, Lׅ/vb2;

    .line 45
    .line 46
    iget-object p2, p2, Lׅ/vb2;->В:Lokio/Path;

    .line 47
    .line 48
    invoke-static {p1, p2}, Lkotlin/comparisons/ComparisonsKt;->В(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    return p1

    .line 53
    :pswitch_1
    check-cast p1, Lׅ/k82;

    .line 54
    .line 55
    check-cast p2, Lׅ/k82;

    .line 56
    .line 57
    iget p1, p1, Lׅ/k82;->B:I

    .line 58
    .line 59
    iget p2, p2, Lׅ/k82;->B:I

    .line 60
    .line 61
    sub-int/2addr p1, p2

    .line 62
    return p1

    .line 63
    :pswitch_2
    check-cast p1, Lׅ/e61;

    .line 64
    .line 65
    iget-object p1, p1, Lׅ/e61;->X:Ljava/lang/String;

    .line 66
    .line 67
    check-cast p2, Lׅ/e61;

    .line 68
    .line 69
    iget-object p2, p2, Lׅ/e61;->X:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {p1, p2}, Lkotlin/comparisons/ComparisonsKt;->В(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    return p1

    .line 76
    :pswitch_3
    check-cast p1, Lׅ/gw1;

    .line 77
    .line 78
    check-cast p2, Lׅ/gw1;

    .line 79
    .line 80
    iget p1, p1, Lׅ/gw1;->B:I

    .line 81
    .line 82
    iget p2, p2, Lׅ/gw1;->B:I

    .line 83
    .line 84
    sub-int/2addr p1, p2

    .line 85
    return p1

    .line 86
    :pswitch_4
    check-cast p1, Lׅ/bp0;

    .line 87
    .line 88
    iget p1, p1, Lׅ/bp0;->В:I

    .line 89
    .line 90
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p2, Lׅ/bp0;

    .line 95
    .line 96
    iget p2, p2, Lׅ/bp0;->В:I

    .line 97
    .line 98
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object p2

    .line 102
    invoke-static {p1, p2}, Lkotlin/comparisons/ComparisonsKt;->В(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    return p1

    .line 107
    :pswitch_5
    check-cast p1, Lׅ/bp0;

    .line 108
    .line 109
    iget p1, p1, Lׅ/bp0;->В:I

    .line 110
    .line 111
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p2, Lׅ/bp0;

    .line 116
    .line 117
    iget p2, p2, Lׅ/bp0;->В:I

    .line 118
    .line 119
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    invoke-static {p1, p2}, Lkotlin/comparisons/ComparisonsKt;->В(Ljava/lang/Comparable;Ljava/lang/Comparable;)I

    .line 124
    .line 125
    .line 126
    move-result p1

    .line 127
    return p1

    .line 128
    :pswitch_6
    check-cast p1, Lׅ/l90;

    .line 129
    .line 130
    check-cast p2, Lׅ/l90;

    .line 131
    .line 132
    iget-object v0, p1, Lׅ/l90;->A:Landroidx/recyclerview/widget/RecyclerView;

    .line 133
    .line 134
    if-nez v0, :cond_4

    .line 135
    .line 136
    const/4 v4, 0x1

    .line 137
    goto :goto_1

    .line 138
    :cond_4
    const/4 v4, 0x0

    .line 139
    :goto_1
    iget-object v5, p2, Lׅ/l90;->A:Landroidx/recyclerview/widget/RecyclerView;

    .line 140
    .line 141
    if-nez v5, :cond_5

    .line 142
    .line 143
    const/4 v5, 0x1

    .line 144
    goto :goto_2

    .line 145
    :cond_5
    const/4 v5, 0x0

    .line 146
    :goto_2
    if-eq v4, v5, :cond_6

    .line 147
    .line 148
    if-nez v0, :cond_7

    .line 149
    .line 150
    goto :goto_3

    .line 151
    :cond_6
    iget-boolean v0, p1, Lׅ/l90;->В:Z

    .line 152
    .line 153
    iget-boolean v4, p2, Lׅ/l90;->В:Z

    .line 154
    .line 155
    if-eq v0, v4, :cond_8

    .line 156
    .line 157
    if-eqz v0, :cond_b

    .line 158
    .line 159
    :cond_7
    const/4 v1, -0x1

    .line 160
    goto :goto_3

    .line 161
    :cond_8
    iget v0, p2, Lׅ/l90;->B:I

    .line 162
    .line 163
    iget v1, p1, Lׅ/l90;->B:I

    .line 164
    .line 165
    sub-int v1, v0, v1

    .line 166
    .line 167
    if-eqz v1, :cond_9

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_9
    iget p1, p1, Lׅ/l90;->А:I

    .line 171
    .line 172
    iget p2, p2, Lׅ/l90;->А:I

    .line 173
    .line 174
    sub-int v1, p1, p2

    .line 175
    .line 176
    if-eqz v1, :cond_a

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_a
    const/4 v1, 0x0

    .line 180
    :cond_b
    :goto_3
    return v1

    .line 181
    :pswitch_7
    check-cast p1, Lׅ/dv;

    .line 182
    .line 183
    check-cast p2, Lׅ/dv;

    .line 184
    .line 185
    iget p1, p1, Lׅ/dv;->В:I

    .line 186
    .line 187
    iget p2, p2, Lׅ/dv;->В:I

    .line 188
    .line 189
    sub-int/2addr p1, p2

    .line 190
    return p1

    .line 191
    :pswitch_8
    check-cast p1, Landroid/view/View;

    .line 192
    .line 193
    check-cast p2, Landroid/view/View;

    .line 194
    .line 195
    sget-object v0, Lׅ/t72;->В:Ljava/lang/reflect/Method;

    .line 196
    .line 197
    invoke-static {p1}, Lׅ/k72;->X(Landroid/view/View;)F

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    invoke-static {p2}, Lׅ/k72;->X(Landroid/view/View;)F

    .line 202
    .line 203
    .line 204
    move-result p2

    .line 205
    cmpl-float v0, p1, p2

    .line 206
    .line 207
    if-lez v0, :cond_c

    .line 208
    .line 209
    const/4 v1, -0x1

    .line 210
    goto :goto_4

    .line 211
    :cond_c
    cmpg-float p1, p1, p2

    .line 212
    .line 213
    if-gez p1, :cond_d

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_d
    const/4 v1, 0x0

    .line 217
    :goto_4
    return v1

    .line 218
    :pswitch_9
    check-cast p1, Lׅ/cn;

    .line 219
    .line 220
    check-cast p2, Lׅ/cn;

    .line 221
    .line 222
    invoke-virtual {p2}, Lׅ/cn;->B()I

    .line 223
    .line 224
    .line 225
    move-result p2

    .line 226
    invoke-virtual {p1}, Lׅ/cn;->B()I

    .line 227
    .line 228
    .line 229
    move-result p1

    .line 230
    sub-int/2addr p2, p1

    .line 231
    return p2

    .line 232
    :pswitch_a
    check-cast p1, Lׅ/g4;

    .line 233
    .line 234
    check-cast p2, Lׅ/g4;

    .line 235
    .line 236
    iget-object p1, p1, Lׅ/g4;->X:Ljava/lang/String;

    .line 237
    .line 238
    iget-object p2, p2, Lׅ/g4;->X:Ljava/lang/String;

    .line 239
    .line 240
    invoke-virtual {p1, p2}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    .line 241
    .line 242
    .line 243
    move-result p1

    .line 244
    neg-int p1, p1

    .line 245
    return p1

    .line 246
    :pswitch_b
    check-cast p1, Lׅ/ns0;

    .line 247
    .line 248
    check-cast p2, Lׅ/ns0;

    .line 249
    .line 250
    iget-object p1, p1, Lׅ/ns0;->A:Ljava/lang/String;

    .line 251
    .line 252
    iget-object p2, p2, Lׅ/ns0;->A:Ljava/lang/String;

    .line 253
    .line 254
    invoke-virtual {p1, p2}, Ljava/lang/String;->compareToIgnoreCase(Ljava/lang/String;)I

    .line 255
    .line 256
    .line 257
    move-result p1

    .line 258
    return p1

    .line 259
    :pswitch_c
    check-cast p1, Lׅ/dy;

    .line 260
    .line 261
    check-cast p2, Lׅ/dy;

    .line 262
    .line 263
    const-string v0, "record"

    .line 264
    .line 265
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    const-string v0, "withRecord"

    .line 269
    .line 270
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 271
    .line 272
    .line 273
    iget-object v0, p2, Lׅ/dy;->В:Ljava/lang/String;

    .line 274
    .line 275
    iget-object p2, p2, Lׅ/dy;->B:Ljava/lang/String;

    .line 276
    .line 277
    iget-object v1, p1, Lׅ/dy;->В:Ljava/lang/String;

    .line 278
    .line 279
    invoke-virtual {v1, v0}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 280
    .line 281
    .line 282
    move-result v0

    .line 283
    if-eqz v0, :cond_e

    .line 284
    .line 285
    move v3, v0

    .line 286
    goto :goto_5

    .line 287
    :cond_e
    iget-object p1, p1, Lׅ/dy;->B:Ljava/lang/String;

    .line 288
    .line 289
    invoke-virtual {p1, p2}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 290
    .line 291
    .line 292
    move-result p1

    .line 293
    if-eqz p1, :cond_f

    .line 294
    .line 295
    move v3, p1

    .line 296
    :cond_f
    :goto_5
    return v3

    .line 297
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
