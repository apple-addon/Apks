.class public final Lcom/apple/android/music/collection/mediaapi/fragment/Y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic b:LNj/G;

.field public final synthetic c:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Lz0/t0;

.field public final synthetic g:Lz0/r0;

.field public final synthetic h:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lq7/l;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic k:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;LNj/G;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/r0;Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->f:Lz0/t0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->g:Lz0/r0;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->h:Lz0/t0;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->j:Lz0/t0;

    .line 21
    .line 22
    iput-object p10, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->k:Lz0/t0;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x5

    .line 5
    move-object/from16 v14, p1

    .line 6
    .line 7
    check-cast v14, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v3, p2

    .line 10
    .line 11
    check-cast v3, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    and-int/2addr v3, v1

    .line 18
    const/4 v4, 0x2

    .line 19
    if-ne v3, v4, :cond_1

    .line 20
    .line 21
    invoke-interface {v14}, Lz0/n;->j()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-interface {v14}, Lz0/n;->I()V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :cond_1
    :goto_0
    sget-object v3, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 34
    .line 35
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->c:Lz0/t0;

    .line 36
    .line 37
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Ljava/lang/Boolean;

    .line 42
    .line 43
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->d:Lz0/t0;

    .line 48
    .line 49
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    check-cast v5, Ljava/lang/Boolean;

    .line 54
    .line 55
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->e:Lz0/t0;

    .line 60
    .line 61
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    check-cast v5, Ljava/lang/Boolean;

    .line 66
    .line 67
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    iget-object v5, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->f:Lz0/t0;

    .line 72
    .line 73
    invoke-interface {v5}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    check-cast v5, Ljava/lang/Number;

    .line 78
    .line 79
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 80
    .line 81
    .line 82
    move-result v9

    .line 83
    const v5, 0x7d82d5c4

    .line 84
    .line 85
    .line 86
    invoke-interface {v14, v5}, Lz0/n;->P(I)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 94
    .line 95
    if-ne v5, v6, :cond_2

    .line 96
    .line 97
    new-instance v5, Lcom/apple/android/music/collection/mediaapi/fragment/X0;

    .line 98
    .line 99
    const/4 v10, 0x0

    .line 100
    invoke-direct {v5, v3, v10}, Lcom/apple/android/music/collection/mediaapi/fragment/X0;-><init>(Lz0/t0;I)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v14, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    :cond_2
    check-cast v5, Loi/l;

    .line 107
    .line 108
    const v3, 0x7d835ffb

    .line 109
    .line 110
    .line 111
    invoke-static {v14, v3}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    if-ne v3, v6, :cond_3

    .line 116
    .line 117
    new-instance v3, LSb/k0;

    .line 118
    .line 119
    iget-object v10, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->g:Lz0/r0;

    .line 120
    .line 121
    invoke-direct {v3, v10, v1}, LSb/k0;-><init>(Ljava/lang/Object;I)V

    .line 122
    .line 123
    .line 124
    invoke-interface {v14, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 125
    .line 126
    .line 127
    :cond_3
    move-object v10, v3

    .line 128
    check-cast v10, Loi/l;

    .line 129
    .line 130
    invoke-interface {v14}, Lz0/n;->J()V

    .line 131
    .line 132
    .line 133
    const v1, 0x7d82e373

    .line 134
    .line 135
    .line 136
    invoke-interface {v14, v1}, Lz0/n;->P(I)V

    .line 137
    .line 138
    .line 139
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 140
    .line 141
    invoke-interface {v14, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v11

    .line 149
    if-nez v3, :cond_4

    .line 150
    .line 151
    if-ne v11, v6, :cond_5

    .line 152
    .line 153
    :cond_4
    new-instance v11, LAa/h;

    .line 154
    .line 155
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->h:Lz0/t0;

    .line 156
    .line 157
    invoke-direct {v11, v1, v2, v3}, LAa/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 158
    .line 159
    .line 160
    invoke-interface {v14, v11}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 161
    .line 162
    .line 163
    :cond_5
    check-cast v11, Loi/l;

    .line 164
    .line 165
    const v3, 0x7d83ba94

    .line 166
    .line 167
    .line 168
    invoke-static {v14, v3}, LA/b;->c(Lz0/n;I)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3

    .line 172
    if-ne v3, v6, :cond_6

    .line 173
    .line 174
    new-instance v3, LR4/i;

    .line 175
    .line 176
    iget-object v12, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->j:Lz0/t0;

    .line 177
    .line 178
    invoke-direct {v3, v12, v2}, LR4/i;-><init>(Ljava/lang/Object;I)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v14, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_6
    move-object v12, v3

    .line 185
    check-cast v12, Loi/l;

    .line 186
    .line 187
    invoke-interface {v14}, Lz0/n;->J()V

    .line 188
    .line 189
    .line 190
    const v3, 0x7d8383af

    .line 191
    .line 192
    .line 193
    invoke-interface {v14, v3}, Lz0/n;->P(I)V

    .line 194
    .line 195
    .line 196
    invoke-interface {v14, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v13

    .line 204
    if-nez v3, :cond_7

    .line 205
    .line 206
    if-ne v13, v6, :cond_8

    .line 207
    .line 208
    :cond_7
    new-instance v13, LBa/F;

    .line 209
    .line 210
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->k:Lz0/t0;

    .line 211
    .line 212
    invoke-direct {v13, v1, v2, v3}, LBa/F;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    invoke-interface {v14, v13}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    :cond_8
    check-cast v13, Loi/a;

    .line 219
    .line 220
    invoke-interface {v14}, Lz0/n;->J()V

    .line 221
    .line 222
    .line 223
    iget-object v6, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->b:LNj/G;

    .line 224
    .line 225
    const v15, 0x30d80030

    .line 226
    .line 227
    .line 228
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/Y0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 229
    .line 230
    invoke-virtual/range {v3 .. v15}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->w1(ZLoi/l;LNj/G;ZZILoi/l;Loi/l;Loi/l;Loi/a;Lz0/n;I)V

    .line 231
    .line 232
    .line 233
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 234
    .line 235
    return-object v0
.end method
