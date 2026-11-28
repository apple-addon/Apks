.class public final Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->w1(LB7/e;LA7/a$a;Ljava/util/List;Lt7/e;LU/L;FLmh/w;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LRb/d;

.field public final synthetic b:Lv7/F;

.field public final synthetic c:LA7/a$a;

.field public final synthetic d:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;


# direct methods
.method public constructor <init>(LRb/d;Lv7/F;LA7/a$a;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;->a:LRb/d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;->b:Lv7/F;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;->c:LA7/a$a;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;->d:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 p2, 0x3

    .line 11
    and-int/2addr p1, p2

    .line 12
    const/4 v0, 0x2

    .line 13
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    invoke-interface {v6}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v6}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_8

    .line 26
    .line 27
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;->a:LRb/d;

    .line 28
    .line 29
    iget-object p1, p1, LRb/b;->d:Lm7/d$a;

    .line 30
    .line 31
    iget v0, p1, Lm7/d$a;->b:I

    .line 32
    .line 33
    invoke-static {v0}, LF3/m;->c(I)J

    .line 34
    .line 35
    .line 36
    move-result-wide v0

    .line 37
    sget-object v2, LRb/n;->e:Lz0/E1;

    .line 38
    .line 39
    invoke-interface {v6, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lbc/g;

    .line 44
    .line 45
    iget-object v2, v2, Lbc/g;->t:Lg8/a;

    .line 46
    .line 47
    invoke-virtual {v2, v6}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 52
    .line 53
    const/high16 v4, 0x3f800000    # 1.0f

    .line 54
    .line 55
    invoke-static {v3, v4}, LS/f1;->e(LO0/i;F)LO0/i;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    const/4 v4, 0x0

    .line 60
    invoke-static {v3, v4, p2}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    iget-object v3, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;->b:Lv7/F;

    .line 65
    .line 66
    sget v5, Lu7/e;->b:F

    .line 67
    .line 68
    sget v7, Lu7/e;->c:F

    .line 69
    .line 70
    iget v3, v3, Lv7/F;->e:F

    .line 71
    .line 72
    invoke-static {p2, v3, v5, v3, v7}, LS/O0;->i(LO0/i;FFFF)LO0/i;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    const v3, 0x3758186a

    .line 77
    .line 78
    .line 79
    invoke-interface {v6, v3}, Lz0/n;->P(I)V

    .line 80
    .line 81
    .line 82
    iget-object v3, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;->c:LA7/a$a;

    .line 83
    .line 84
    iget-boolean v5, v3, LA7/a$a;->c:Z

    .line 85
    .line 86
    const/4 v7, 0x1

    .line 87
    if-eqz v5, :cond_2

    .line 88
    .line 89
    new-instance v5, Lcom/apple/android/music/collection2/fragment/s;

    .line 90
    .line 91
    invoke-direct {v5, p1}, Lcom/apple/android/music/collection2/fragment/s;-><init>(Lm7/d$a;)V

    .line 92
    .line 93
    .line 94
    const v8, 0x628b7b0f

    .line 95
    .line 96
    .line 97
    invoke-static {v8, v7, v5, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    goto :goto_1

    .line 102
    :cond_2
    move-object v5, v4

    .line 103
    :goto_1
    invoke-interface {v6}, Lz0/n;->J()V

    .line 104
    .line 105
    .line 106
    iget-object v8, v3, LA7/a$a;->f:Ljava/util/ArrayList;

    .line 107
    .line 108
    if-eqz v8, :cond_3

    .line 109
    .line 110
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 111
    .line 112
    .line 113
    move-result v9

    .line 114
    if-nez v9, :cond_3

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_3
    move-object v8, v4

    .line 118
    :goto_2
    const v9, 0x375843aa

    .line 119
    .line 120
    .line 121
    invoke-interface {v6, v9}, Lz0/n;->P(I)V

    .line 122
    .line 123
    .line 124
    if-nez v8, :cond_4

    .line 125
    .line 126
    move-object p1, v4

    .line 127
    goto :goto_3

    .line 128
    :cond_4
    new-instance v9, Lcom/apple/android/music/collection2/fragment/t;

    .line 129
    .line 130
    iget-object v10, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;->d:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 131
    .line 132
    invoke-direct {v9, v8, p1, v10}, Lcom/apple/android/music/collection2/fragment/t;-><init>(Ljava/util/List;Lm7/d$a;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V

    .line 133
    .line 134
    .line 135
    const p1, -0x3c313383

    .line 136
    .line 137
    .line 138
    invoke-static {p1, v7, v9, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    :goto_3
    invoke-interface {v6}, Lz0/n;->J()V

    .line 143
    .line 144
    .line 145
    iget-object v8, v3, LA7/a$a;->d:Ljava/lang/String;

    .line 146
    .line 147
    if-eqz v8, :cond_5

    .line 148
    .line 149
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 150
    .line 151
    .line 152
    move-result v9

    .line 153
    if-lez v9, :cond_5

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_5
    move-object v8, v4

    .line 157
    :goto_4
    const v9, 0x3758c40e

    .line 158
    .line 159
    .line 160
    invoke-interface {v6, v9}, Lz0/n;->P(I)V

    .line 161
    .line 162
    .line 163
    if-nez v8, :cond_6

    .line 164
    .line 165
    move-object v8, v4

    .line 166
    goto :goto_5

    .line 167
    :cond_6
    new-instance v9, Lcom/apple/android/music/collection2/fragment/u;

    .line 168
    .line 169
    invoke-direct {v9, v8, v0, v1, v2}, Lcom/apple/android/music/collection2/fragment/u;-><init>(Ljava/lang/String;JLz1/X;)V

    .line 170
    .line 171
    .line 172
    const v8, 0x7416f2b

    .line 173
    .line 174
    .line 175
    invoke-static {v8, v7, v9, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 176
    .line 177
    .line 178
    move-result-object v8

    .line 179
    :goto_5
    invoke-interface {v6}, Lz0/n;->J()V

    .line 180
    .line 181
    .line 182
    iget-object v3, v3, LA7/a$a;->e:Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v3, :cond_7

    .line 185
    .line 186
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 187
    .line 188
    .line 189
    move-result v9

    .line 190
    if-lez v9, :cond_7

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_7
    move-object v3, v4

    .line 194
    :goto_6
    const v9, 0x3758e76a

    .line 195
    .line 196
    .line 197
    invoke-interface {v6, v9}, Lz0/n;->P(I)V

    .line 198
    .line 199
    .line 200
    if-nez v3, :cond_8

    .line 201
    .line 202
    goto :goto_7

    .line 203
    :cond_8
    new-instance v4, Lcom/apple/android/music/collection2/fragment/v;

    .line 204
    .line 205
    invoke-direct {v4, v3, v0, v1, v2}, Lcom/apple/android/music/collection2/fragment/v;-><init>(Ljava/lang/String;JLz1/X;)V

    .line 206
    .line 207
    .line 208
    const v0, -0x1bd8fe54

    .line 209
    .line 210
    .line 211
    invoke-static {v0, v7, v4, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 212
    .line 213
    .line 214
    move-result-object v4

    .line 215
    :goto_7
    invoke-interface {v6}, Lz0/n;->J()V

    .line 216
    .line 217
    .line 218
    iget-object v1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$c;->c:LA7/a$a;

    .line 219
    .line 220
    const/4 v7, 0x0

    .line 221
    move-object v3, p1

    .line 222
    move-object v0, p2

    .line 223
    move-object v2, v5

    .line 224
    move-object v5, v4

    .line 225
    move-object v4, v8

    .line 226
    invoke-static/range {v0 .. v7}, Lu7/d;->a(LO0/i;LA7/a;LH0/h;LH0/h;LH0/h;LH0/h;Lz0/n;I)V

    .line 227
    .line 228
    .line 229
    :goto_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 230
    .line 231
    return-object p0
.end method
