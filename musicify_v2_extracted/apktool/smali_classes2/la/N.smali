.class public final Lla/N;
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
.field public final synthetic a:LN8/d;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Lla/d;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lmh/w;


# direct methods
.method public constructor <init>(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lcom/apple/android/music/profiles2/ArtistViewModel;Ljava/lang/String;Lla/d;Ljava/lang/String;Loi/a;Lmh/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN8/d;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/apple/android/music/profiles2/ArtistViewModel;",
            "Ljava/lang/String;",
            "Lla/d;",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lmh/w;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/N;->a:LN8/d;

    .line 5
    .line 6
    iput-object p2, p0, Lla/N;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lla/N;->c:Ljava/util/Map;

    .line 9
    .line 10
    iput-object p4, p0, Lla/N;->d:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 11
    .line 12
    iput-object p5, p0, Lla/N;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lla/N;->f:Lla/d;

    .line 15
    .line 16
    iput-object p7, p0, Lla/N;->g:Ljava/lang/String;

    .line 17
    .line 18
    iput-object p8, p0, Lla/N;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lla/N;->j:Lmh/w;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/d;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "$this$item"

    .line 20
    .line 21
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v1, v3, 0x11

    .line 25
    .line 26
    const/16 v3, 0x10

    .line 27
    .line 28
    if-ne v1, v3, :cond_1

    .line 29
    .line 30
    invoke-interface {v2}, Lz0/n;->j()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v2}, Lz0/n;->I()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_1
    :goto_0
    iget-object v1, v0, Lla/N;->c:Ljava/util/Map;

    .line 43
    .line 44
    iget-object v3, v0, Lla/N;->a:LN8/d;

    .line 45
    .line 46
    iget-object v4, v0, Lla/N;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 47
    .line 48
    const/4 v5, 0x0

    .line 49
    invoke-static {v3, v4, v1, v2, v5}, Lla/I;->d(LN8/d;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;Lz0/n;I)V

    .line 50
    .line 51
    .line 52
    iget-object v1, v0, Lla/N;->d:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 53
    .line 54
    invoke-static {v1, v2}, Lla/I;->m(Lcom/apple/android/music/profiles2/ArtistViewModel;Lz0/n;)Lz0/t0;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v2}, LRb/I;->d(Lz0/n;)Z

    .line 59
    .line 60
    .line 61
    move-result v18

    .line 62
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v12

    .line 66
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    check-cast v1, Ljava/lang/Boolean;

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    .line 74
    .line 75
    move-result v16

    .line 76
    invoke-static {v4}, Lla/f0;->C(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 77
    .line 78
    .line 79
    move-result v17

    .line 80
    const v1, -0x2f43cd37

    .line 81
    .line 82
    .line 83
    invoke-interface {v2, v1}, Lz0/n;->P(I)V

    .line 84
    .line 85
    .line 86
    iget-object v1, v0, Lla/N;->f:Lla/d;

    .line 87
    .line 88
    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-interface {v2, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    or-int/2addr v3, v6

    .line 97
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v6

    .line 101
    sget-object v7, Lz0/n$a;->a:Lz0/n$a$a;

    .line 102
    .line 103
    if-nez v3, :cond_2

    .line 104
    .line 105
    if-ne v6, v7, :cond_3

    .line 106
    .line 107
    :cond_2
    new-instance v6, LSb/U1;

    .line 108
    .line 109
    const/4 v3, 0x1

    .line 110
    invoke-direct {v6, v1, v3, v4}, LSb/U1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {v2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    :cond_3
    move-object v13, v6

    .line 117
    check-cast v13, Loi/a;

    .line 118
    .line 119
    invoke-interface {v2}, Lz0/n;->J()V

    .line 120
    .line 121
    .line 122
    const v3, -0x2f43c497

    .line 123
    .line 124
    .line 125
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 126
    .line 127
    .line 128
    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    invoke-interface {v2, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    or-int/2addr v3, v6

    .line 137
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object v6

    .line 141
    if-nez v3, :cond_4

    .line 142
    .line 143
    if-ne v6, v7, :cond_5

    .line 144
    .line 145
    :cond_4
    new-instance v6, LV/t;

    .line 146
    .line 147
    const/4 v3, 0x3

    .line 148
    invoke-direct {v6, v1, v3, v4}, LV/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 149
    .line 150
    .line 151
    invoke-interface {v2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    :cond_5
    move-object v14, v6

    .line 155
    check-cast v14, Loi/a;

    .line 156
    .line 157
    invoke-interface {v2}, Lz0/n;->J()V

    .line 158
    .line 159
    .line 160
    const v3, -0x2f43bb73

    .line 161
    .line 162
    .line 163
    invoke-interface {v2, v3}, Lz0/n;->P(I)V

    .line 164
    .line 165
    .line 166
    invoke-interface {v2, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v3

    .line 170
    invoke-interface {v2, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    or-int/2addr v3, v6

    .line 175
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v6

    .line 179
    if-nez v3, :cond_6

    .line 180
    .line 181
    if-ne v6, v7, :cond_7

    .line 182
    .line 183
    :cond_6
    new-instance v6, LSb/X;

    .line 184
    .line 185
    const/4 v3, 0x2

    .line 186
    invoke-direct {v6, v1, v3, v4}, LSb/X;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    invoke-interface {v2, v6}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 190
    .line 191
    .line 192
    :cond_7
    move-object v15, v6

    .line 193
    check-cast v15, Loi/a;

    .line 194
    .line 195
    invoke-interface {v2}, Lz0/n;->J()V

    .line 196
    .line 197
    .line 198
    new-instance v6, Lla/v0;

    .line 199
    .line 200
    iget-object v1, v0, Lla/N;->g:Ljava/lang/String;

    .line 201
    .line 202
    iget-object v3, v0, Lla/N;->h:Loi/a;

    .line 203
    .line 204
    const/4 v7, 0x0

    .line 205
    const/4 v8, 0x0

    .line 206
    const/4 v9, 0x0

    .line 207
    const/4 v10, 0x0

    .line 208
    iget-object v11, v0, Lla/N;->e:Ljava/lang/String;

    .line 209
    .line 210
    const/16 v21, 0xf

    .line 211
    .line 212
    move-object/from16 v19, v1

    .line 213
    .line 214
    move-object/from16 v20, v3

    .line 215
    .line 216
    invoke-direct/range {v6 .. v21}, Lla/v0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loi/a;Loi/a;Loi/a;ZZZLjava/lang/String;Loi/a;I)V

    .line 217
    .line 218
    .line 219
    iget-object v0, v0, Lla/N;->j:Lmh/w;

    .line 220
    .line 221
    const/4 v1, 0x0

    .line 222
    invoke-static {v6, v0, v1, v2, v5}, Lla/C0;->d(Lla/v0;Lmh/w;LO0/i$a;Lz0/n;I)V

    .line 223
    .line 224
    .line 225
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 226
    .line 227
    return-object v0
.end method
