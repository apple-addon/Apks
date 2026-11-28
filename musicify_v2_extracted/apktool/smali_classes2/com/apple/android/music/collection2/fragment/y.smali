.class public final Lcom/apple/android/music/collection2/fragment/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO1/f;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic c:LB7/e;

.field public final synthetic d:Lt7/e;

.field public final synthetic e:LU/L;

.field public final synthetic f:Lmh/w;

.field public final synthetic g:Lz0/t0;

.field public final synthetic h:Lz0/t0;


# direct methods
.method public constructor <init>(ZLcom/apple/android/music/collection2/fragment/AlbumPageFragment;LB7/e;Lt7/e;LU/L;Lmh/w;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/collection2/fragment/y;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/y;->b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/y;->c:LB7/e;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/y;->d:Lt7/e;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection2/fragment/y;->e:LU/L;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection2/fragment/y;->f:Lmh/w;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/collection2/fragment/y;->g:Lz0/t0;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/collection2/fragment/y;->h:Lz0/t0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x2

    .line 2
    check-cast p1, LO1/f;

    .line 3
    .line 4
    iget v7, p1, LO1/f;->a:F

    .line 5
    .line 6
    move-object v4, p2

    .line 7
    check-cast v4, Lz0/n;

    .line 8
    .line 9
    check-cast p3, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    and-int/lit8 p2, p1, 0x6

    .line 16
    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    invoke-interface {v4, v7}, Lz0/n;->d(F)Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    const/4 p2, 0x4

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move p2, v0

    .line 28
    :goto_0
    or-int/2addr p1, p2

    .line 29
    :cond_1
    and-int/lit8 p2, p1, 0x13

    .line 30
    .line 31
    const/16 p3, 0x12

    .line 32
    .line 33
    if-ne p2, p3, :cond_3

    .line 34
    .line 35
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    if-nez p2, :cond_2

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    invoke-interface {v4}, Lz0/n;->I()V

    .line 43
    .line 44
    .line 45
    goto/16 :goto_2

    .line 46
    .line 47
    :cond_3
    :goto_1
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/y;->b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 48
    .line 49
    iget-boolean p2, p0, Lcom/apple/android/music/collection2/fragment/y;->a:Z

    .line 50
    .line 51
    const/4 p3, 0x0

    .line 52
    if-eqz p2, :cond_5

    .line 53
    .line 54
    const p2, 0x17f2f610

    .line 55
    .line 56
    .line 57
    invoke-interface {v4, p2}, Lz0/n;->P(I)V

    .line 58
    .line 59
    .line 60
    sget p2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 61
    .line 62
    iget-object p2, p0, Lcom/apple/android/music/collection2/fragment/y;->g:Lz0/t0;

    .line 63
    .line 64
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    check-cast p2, LA7/a;

    .line 69
    .line 70
    instance-of v0, p2, LA7/a$a;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    move-object p3, p2

    .line 75
    check-cast p3, LA7/a$a;

    .line 76
    .line 77
    :cond_4
    move-object v3, p3

    .line 78
    iget-object p2, p0, Lcom/apple/android/music/collection2/fragment/y;->h:Lz0/t0;

    .line 79
    .line 80
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    check-cast p2, Ljava/util/List;

    .line 85
    .line 86
    shl-int/lit8 p1, p1, 0xf

    .line 87
    .line 88
    const/high16 p3, 0x70000

    .line 89
    .line 90
    and-int v10, p1, p3

    .line 91
    .line 92
    iget-object v6, p0, Lcom/apple/android/music/collection2/fragment/y;->e:LU/L;

    .line 93
    .line 94
    iget-object v8, p0, Lcom/apple/android/music/collection2/fragment/y;->f:Lmh/w;

    .line 95
    .line 96
    iget-object v2, p0, Lcom/apple/android/music/collection2/fragment/y;->c:LB7/e;

    .line 97
    .line 98
    iget-object v5, p0, Lcom/apple/android/music/collection2/fragment/y;->d:Lt7/e;

    .line 99
    .line 100
    move-object v9, v4

    .line 101
    move-object v4, p2

    .line 102
    invoke-virtual/range {v1 .. v10}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->w1(LB7/e;LA7/a$a;Ljava/util/List;Lt7/e;LU/L;FLmh/w;Lz0/n;I)V

    .line 103
    .line 104
    .line 105
    move-object v4, v9

    .line 106
    invoke-interface {v4}, Lz0/n;->J()V

    .line 107
    .line 108
    .line 109
    goto/16 :goto_2

    .line 110
    .line 111
    :cond_5
    iget-object p0, v1, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->h:Lz0/C0;

    .line 112
    .line 113
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 118
    .line 119
    sget-object p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;->CONTENT_NOT_AVAILABLE:Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 120
    .line 121
    if-ne p1, p2, :cond_6

    .line 122
    .line 123
    const p0, 0x17fce4ca

    .line 124
    .line 125
    .line 126
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 127
    .line 128
    .line 129
    const p0, 0x7f140ad6

    .line 130
    .line 131
    .line 132
    invoke-static {v4, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    const p0, 0x7f140ad8

    .line 137
    .line 138
    .line 139
    invoke-static {v4, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    const/4 v3, 0x0

    .line 144
    const/4 v5, 0x0

    .line 145
    const/4 v6, 0x4

    .line 146
    invoke-static/range {v1 .. v6}, LSb/f1;->c(Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;II)V

    .line 147
    .line 148
    .line 149
    invoke-interface {v4}, Lz0/n;->J()V

    .line 150
    .line 151
    .line 152
    goto :goto_2

    .line 153
    :cond_6
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object p0

    .line 157
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 158
    .line 159
    if-eqz p0, :cond_9

    .line 160
    .line 161
    const p0, 0x1802c59f

    .line 162
    .line 163
    .line 164
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 165
    .line 166
    .line 167
    const p0, 0x7f140783

    .line 168
    .line 169
    .line 170
    invoke-static {v4, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    const p1, 0x7f140781

    .line 175
    .line 176
    .line 177
    invoke-static {v4, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    const p1, -0x5a104850

    .line 182
    .line 183
    .line 184
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 185
    .line 186
    .line 187
    invoke-interface {v4, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result p1

    .line 191
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    if-nez p1, :cond_7

    .line 196
    .line 197
    sget-object p1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 198
    .line 199
    if-ne p2, p1, :cond_8

    .line 200
    .line 201
    :cond_7
    new-instance p2, LN5/S;

    .line 202
    .line 203
    invoke-direct {p2, v1, v0}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 204
    .line 205
    .line 206
    invoke-interface {v4, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 207
    .line 208
    .line 209
    :cond_8
    move-object v3, p2

    .line 210
    check-cast v3, Loi/a;

    .line 211
    .line 212
    invoke-interface {v4}, Lz0/n;->J()V

    .line 213
    .line 214
    .line 215
    const/4 v5, 0x0

    .line 216
    const/4 v6, 0x0

    .line 217
    move-object v1, p0

    .line 218
    invoke-static/range {v1 .. v6}, LSb/f1;->c(Ljava/lang/String;Ljava/lang/String;Loi/a;Lz0/n;II)V

    .line 219
    .line 220
    .line 221
    invoke-interface {v4}, Lz0/n;->J()V

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_9
    const p0, 0x180b37fe

    .line 226
    .line 227
    .line 228
    invoke-interface {v4, p0}, Lz0/n;->P(I)V

    .line 229
    .line 230
    .line 231
    const/4 p0, 0x0

    .line 232
    const/4 p1, 0x1

    .line 233
    invoke-static {p3, v4, p0, p1}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 234
    .line 235
    .line 236
    invoke-interface {v4}, Lz0/n;->J()V

    .line 237
    .line 238
    .line 239
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 240
    .line 241
    return-object p0
.end method
