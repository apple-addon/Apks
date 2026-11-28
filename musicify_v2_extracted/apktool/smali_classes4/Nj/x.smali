.class public final synthetic LNj/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LNj/x;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v0, v0, LNj/x;->a:I

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v0, p1

    .line 9
    .line 10
    check-cast v0, LL0/w;

    .line 11
    .line 12
    move-object/from16 v1, p2

    .line 13
    .line 14
    check-cast v1, Lz1/L;

    .line 15
    .line 16
    iget-object v2, v1, Lz1/L;->a:LK1/k;

    .line 17
    .line 18
    invoke-interface {v2}, LK1/k;->a()J

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    new-instance v4, LV0/y;

    .line 23
    .line 24
    invoke-direct {v4, v2, v3}, LV0/y;-><init>(J)V

    .line 25
    .line 26
    .line 27
    sget-object v2, Lz1/H;->r:Lz1/I;

    .line 28
    .line 29
    invoke-static {v4, v2, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    new-instance v3, LO1/p;

    .line 34
    .line 35
    iget-wide v6, v1, Lz1/L;->b:J

    .line 36
    .line 37
    invoke-direct {v3, v6, v7}, LO1/p;-><init>(J)V

    .line 38
    .line 39
    .line 40
    sget-object v4, Lz1/H;->x:Lz1/I;

    .line 41
    .line 42
    invoke-static {v3, v4, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v6

    .line 46
    sget-object v3, LD1/p;->b:LD1/p;

    .line 47
    .line 48
    sget-object v3, Lz1/H;->n:LL0/u;

    .line 49
    .line 50
    iget-object v7, v1, Lz1/L;->c:LD1/p;

    .line 51
    .line 52
    invoke-static {v7, v3, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    sget-object v3, Lz1/H;->v:LL0/u;

    .line 57
    .line 58
    iget-object v8, v1, Lz1/L;->d:LD1/n;

    .line 59
    .line 60
    invoke-static {v8, v3, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    sget-object v3, Lz1/H;->w:LL0/u;

    .line 65
    .line 66
    iget-object v9, v1, Lz1/L;->e:LD1/o;

    .line 67
    .line 68
    invoke-static {v9, v3, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    const/4 v3, -0x1

    .line 73
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    new-instance v3, LO1/p;

    .line 78
    .line 79
    iget-wide v11, v1, Lz1/L;->h:J

    .line 80
    .line 81
    invoke-direct {v3, v11, v12}, LO1/p;-><init>(J)V

    .line 82
    .line 83
    .line 84
    invoke-static {v3, v4, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v12

    .line 88
    sget-object v3, Lz1/H;->o:LL0/u;

    .line 89
    .line 90
    iget-object v4, v1, Lz1/L;->i:LK1/a;

    .line 91
    .line 92
    invoke-static {v4, v3, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v13

    .line 96
    sget-object v3, Lz1/H;->l:LL0/u;

    .line 97
    .line 98
    iget-object v4, v1, Lz1/L;->j:LK1/l;

    .line 99
    .line 100
    invoke-static {v4, v3, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v14

    .line 104
    sget-object v3, LG1/c;->c:LG1/c;

    .line 105
    .line 106
    sget-object v3, Lz1/H;->A:LL0/u;

    .line 107
    .line 108
    iget-object v4, v1, Lz1/L;->k:LG1/c;

    .line 109
    .line 110
    invoke-static {v4, v3, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v15

    .line 114
    new-instance v3, LV0/y;

    .line 115
    .line 116
    move-object/from16 p0, v5

    .line 117
    .line 118
    iget-wide v4, v1, Lz1/L;->l:J

    .line 119
    .line 120
    invoke-direct {v3, v4, v5}, LV0/y;-><init>(J)V

    .line 121
    .line 122
    .line 123
    invoke-static {v3, v2, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object v16

    .line 127
    sget-object v2, Lz1/H;->k:LL0/u;

    .line 128
    .line 129
    iget-object v3, v1, Lz1/L;->m:LK1/i;

    .line 130
    .line 131
    invoke-static {v3, v2, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v17

    .line 135
    sget-object v2, LV0/e0;->d:LV0/e0;

    .line 136
    .line 137
    sget-object v2, Lz1/H;->q:LL0/u;

    .line 138
    .line 139
    iget-object v3, v1, Lz1/L;->n:LV0/e0;

    .line 140
    .line 141
    invoke-static {v3, v2, v0}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v18

    .line 145
    iget-object v11, v1, Lz1/L;->g:Ljava/lang/String;

    .line 146
    .line 147
    move-object/from16 v5, p0

    .line 148
    .line 149
    filled-new-array/range {v5 .. v18}, [Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-static {v0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    return-object v0

    .line 158
    :pswitch_0
    move-object/from16 v0, p1

    .line 159
    .line 160
    check-cast v0, Ljava/lang/Integer;

    .line 161
    .line 162
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 163
    .line 164
    .line 165
    move-object/from16 v0, p2

    .line 166
    .line 167
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 168
    .line 169
    sget v1, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 170
    .line 171
    const-string v1, "mediaEntity"

    .line 172
    .line 173
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    new-instance v2, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    const-string v3, "library-pin_item-key-type:"

    .line 187
    .line 188
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    const-string v1, "-pid:"

    .line 195
    .line 196
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    return-object v0

    .line 207
    :pswitch_1
    move-object/from16 v0, p1

    .line 208
    .line 209
    check-cast v0, LZ2/L;

    .line 210
    .line 211
    move-object/from16 v1, p2

    .line 212
    .line 213
    check-cast v1, Landroid/widget/RemoteViews;

    .line 214
    .line 215
    iput-object v1, v0, LZ2/L;->f:Landroid/widget/RemoteViews;

    .line 216
    .line 217
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 218
    .line 219
    return-object v0

    .line 220
    :pswitch_2
    move-object/from16 v0, p1

    .line 221
    .line 222
    check-cast v0, Ljava/lang/Boolean;

    .line 223
    .line 224
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    move-object/from16 v1, p2

    .line 229
    .line 230
    check-cast v1, Lei/e$a;

    .line 231
    .line 232
    if-nez v0, :cond_1

    .line 233
    .line 234
    instance-of v0, v1, LNj/w;

    .line 235
    .line 236
    if-eqz v0, :cond_0

    .line 237
    .line 238
    goto :goto_0

    .line 239
    :cond_0
    const/4 v0, 0x0

    .line 240
    goto :goto_1

    .line 241
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 242
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 243
    .line 244
    .line 245
    move-result-object v0

    .line 246
    return-object v0

    .line 247
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
