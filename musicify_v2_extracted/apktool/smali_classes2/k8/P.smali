.class public final Lk8/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LN8/d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;Loi/l;LN8/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/l<",
            "-",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Lkotlin/Unit;",
            ">;",
            "LN8/d;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/P;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/P;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/P;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/P;->d:LN8/d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LU/d;

    .line 2
    .line 3
    move-object v5, p2

    .line 4
    check-cast v5, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$item"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v5}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v5}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_2

    .line 34
    .line 35
    :cond_1
    :goto_0
    iget-object p1, p0, Lk8/P;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getArtworkBGColor()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    const/4 p3, 0x0

    .line 42
    if-eqz p2, :cond_2

    .line 43
    .line 44
    invoke-static {p2}, Lcom/apple/android/music/utils/F;->o(Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    invoke-static {p2}, LF3/m;->c(I)J

    .line 49
    .line 50
    .line 51
    move-result-wide v0

    .line 52
    new-instance p2, LV0/y;

    .line 53
    .line 54
    invoke-direct {p2, v0, v1}, LV0/y;-><init>(J)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_2
    move-object p2, p3

    .line 59
    :goto_1
    const v0, 0x7f140913

    .line 60
    .line 61
    .line 62
    invoke-static {v5, v0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    const/16 v6, 0x6000

    .line 67
    .line 68
    const/16 v7, 0x2d

    .line 69
    .line 70
    const/4 v0, 0x0

    .line 71
    const/4 v2, 0x0

    .line 72
    const/4 v3, 0x0

    .line 73
    const/4 v4, 0x0

    .line 74
    invoke-static/range {v0 .. v7}, LSb/Z3;->a(LO0/i;Ljava/lang/String;LSb/U3;ZLoi/a;Lz0/n;II)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-static {p1}, Lcom/apple/android/music/utils/q0;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;)I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    move-object v8, v5

    .line 90
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getSubtitle()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    const v0, 0x2f9ae450

    .line 95
    .line 96
    .line 97
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 98
    .line 99
    .line 100
    iget-object v0, p0, Lk8/P;->b:Loi/l;

    .line 101
    .line 102
    invoke-interface {v8, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    invoke-interface {v8, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    or-int/2addr v2, v6

    .line 111
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v6

    .line 115
    sget-object v10, Lz0/n$a;->a:Lz0/n$a$a;

    .line 116
    .line 117
    if-nez v2, :cond_3

    .line 118
    .line 119
    if-ne v6, v10, :cond_4

    .line 120
    .line 121
    :cond_3
    new-instance v6, Lb0/D;

    .line 122
    .line 123
    const/4 v2, 0x1

    .line 124
    invoke-direct {v6, v0, v2, p1}, Lb0/D;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    invoke-interface {v8, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    :cond_4
    check-cast v6, Loi/a;

    .line 131
    .line 132
    invoke-interface {v8}, Lz0/n;->J()V

    .line 133
    .line 134
    .line 135
    const v0, 0x2f9af8f3

    .line 136
    .line 137
    .line 138
    invoke-interface {v8, v0}, Lz0/n;->P(I)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lk8/P;->c:Loi/l;

    .line 142
    .line 143
    invoke-interface {v8, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    invoke-interface {v8, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    or-int/2addr v2, v7

    .line 152
    invoke-interface {v8}, Lz0/n;->A()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    if-nez v2, :cond_5

    .line 157
    .line 158
    if-ne v7, v10, :cond_6

    .line 159
    .line 160
    :cond_5
    new-instance v7, Lk8/N;

    .line 161
    .line 162
    invoke-direct {v7, p1, v0}, Lk8/N;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Loi/l;)V

    .line 163
    .line 164
    .line 165
    invoke-interface {v8, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 166
    .line 167
    .line 168
    :cond_6
    check-cast v7, Loi/a;

    .line 169
    .line 170
    invoke-interface {v8}, Lz0/n;->J()V

    .line 171
    .line 172
    .line 173
    const/4 v0, 0x0

    .line 174
    const/4 v9, 0x0

    .line 175
    move-object v2, p2

    .line 176
    invoke-static/range {v0 .. v9}, Lk8/c2;->a(LO0/i;Ljava/lang/String;LV0/y;ILjava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Lz0/n;I)V

    .line 177
    .line 178
    .line 179
    move-object v5, v8

    .line 180
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 181
    .line 182
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 183
    .line 184
    invoke-interface {v5, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    check-cast v0, Lbc/l;

    .line 189
    .line 190
    iget v0, v0, Lbc/l;->h:F

    .line 191
    .line 192
    invoke-static {p2, v0}, LS/f1;->f(LO0/i;F)LO0/i;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    invoke-static {p2, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 197
    .line 198
    .line 199
    iget-object p0, p0, Lk8/P;->d:LN8/d;

    .line 200
    .line 201
    if-eqz p0, :cond_9

    .line 202
    .line 203
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object p2

    .line 207
    const v0, 0x2f9b2ad2

    .line 208
    .line 209
    .line 210
    invoke-interface {v5, v0}, Lz0/n;->P(I)V

    .line 211
    .line 212
    .line 213
    invoke-interface {v5, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    invoke-interface {v5, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    or-int/2addr v0, v1

    .line 222
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    if-nez v0, :cond_7

    .line 227
    .line 228
    if-ne v1, v10, :cond_8

    .line 229
    .line 230
    :cond_7
    new-instance v1, Lk8/O;

    .line 231
    .line 232
    invoke-direct {v1, p1, p0, p3}, Lk8/O;-><init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;LN8/d;Lkotlin/coroutines/Continuation;)V

    .line 233
    .line 234
    .line 235
    invoke-interface {v5, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 236
    .line 237
    .line 238
    :cond_8
    check-cast v1, Loi/p;

    .line 239
    .line 240
    invoke-interface {v5}, Lz0/n;->J()V

    .line 241
    .line 242
    .line 243
    invoke-static {p2, v1, v5}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 244
    .line 245
    .line 246
    :cond_9
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 247
    .line 248
    return-object p0
.end method
