.class public final Lcom/apple/android/music/browse/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/browse/o;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/browse/o;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/browse/o;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/apple/android/music/browse/o;->a:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    check-cast v1, Lz0/n;

    .line 11
    .line 12
    move-object/from16 v2, p2

    .line 13
    .line 14
    check-cast v2, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    and-int/lit8 v2, v2, 0x3

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    if-ne v2, v3, :cond_1

    .line 24
    .line 25
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    invoke-interface {v1}, Lz0/n;->I()V

    .line 33
    .line 34
    .line 35
    goto :goto_3

    .line 36
    :cond_1
    :goto_0
    iget-object v2, v0, Lcom/apple/android/music/browse/o;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 39
    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-virtual {v2, v1, v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->isEmptyState(Lz0/n;I)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    iget-object v0, v0, Lcom/apple/android/music/browse/o;->c:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v0, Landroid/content/Context;

    .line 48
    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    const v2, 0x7f1401bc

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_1
    move-object v2, v0

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const v2, 0x7f1401bf

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    goto :goto_1

    .line 68
    :goto_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sget-object v0, LRb/n;->e:Lz0/E1;

    .line 72
    .line 73
    invoke-interface {v1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Lbc/g;

    .line 78
    .line 79
    iget-object v0, v0, Lbc/g;->l:Lg8/a;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 82
    .line 83
    .line 84
    move-result-object v22

    .line 85
    sget-object v0, LRb/n;->d:Lz0/E1;

    .line 86
    .line 87
    invoke-interface {v1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    check-cast v0, Lbc/a;

    .line 92
    .line 93
    iget-wide v3, v0, Lbc/a;->l:J

    .line 94
    .line 95
    const v0, 0x3f333333    # 0.7f

    .line 96
    .line 97
    .line 98
    invoke-static {v3, v4, v0}, LV0/y;->b(JF)J

    .line 99
    .line 100
    .line 101
    move-result-wide v4

    .line 102
    const/16 v25, 0x0

    .line 103
    .line 104
    const v26, 0x1fffa

    .line 105
    .line 106
    .line 107
    const/4 v3, 0x0

    .line 108
    const-wide/16 v6, 0x0

    .line 109
    .line 110
    const/4 v8, 0x0

    .line 111
    const/4 v9, 0x0

    .line 112
    const/4 v10, 0x0

    .line 113
    const-wide/16 v11, 0x0

    .line 114
    .line 115
    const/4 v13, 0x0

    .line 116
    const/4 v14, 0x0

    .line 117
    const-wide/16 v15, 0x0

    .line 118
    .line 119
    const/16 v17, 0x0

    .line 120
    .line 121
    const/16 v18, 0x0

    .line 122
    .line 123
    const/16 v19, 0x0

    .line 124
    .line 125
    const/16 v20, 0x0

    .line 126
    .line 127
    const/16 v21, 0x0

    .line 128
    .line 129
    const/16 v24, 0x0

    .line 130
    .line 131
    move-object/from16 v23, v1

    .line 132
    .line 133
    invoke-static/range {v2 .. v26}, Lw0/S5;->b(Ljava/lang/String;LO0/i;JJLD1/n;LD1/p;LD1/f;JLK1/i;LK1/h;JIZIILoi/l;Lz1/X;Lz0/n;III)V

    .line 134
    .line 135
    .line 136
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 137
    .line 138
    return-object v0

    .line 139
    :pswitch_0
    move-object/from16 v1, p1

    .line 140
    .line 141
    check-cast v1, Lz0/n;

    .line 142
    .line 143
    move-object/from16 v2, p2

    .line 144
    .line 145
    check-cast v2, Ljava/lang/Number;

    .line 146
    .line 147
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 148
    .line 149
    .line 150
    move-result v2

    .line 151
    and-int/lit8 v2, v2, 0x3

    .line 152
    .line 153
    const/4 v3, 0x2

    .line 154
    if-ne v2, v3, :cond_4

    .line 155
    .line 156
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 157
    .line 158
    .line 159
    move-result v2

    .line 160
    if-nez v2, :cond_3

    .line 161
    .line 162
    goto :goto_4

    .line 163
    :cond_3
    invoke-interface {v1}, Lz0/n;->I()V

    .line 164
    .line 165
    .line 166
    goto :goto_5

    .line 167
    :cond_4
    :goto_4
    sget-object v2, LRb/n;->a:Lz0/E1;

    .line 168
    .line 169
    iget-object v3, v0, Lcom/apple/android/music/browse/o;->b:Ljava/lang/Object;

    .line 170
    .line 171
    check-cast v3, Leightbitlab/com/blurview/BlurTarget;

    .line 172
    .line 173
    invoke-virtual {v2, v3}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    sget-object v3, Lcom/apple/android/music/browse/b;->a:LH0/h;

    .line 178
    .line 179
    const/16 v4, 0x38

    .line 180
    .line 181
    invoke-static {v2, v3, v1, v4}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 182
    .line 183
    .line 184
    sget-object v2, Lcom/apple/android/music/browse/m;->a:Lcom/apple/android/music/browse/m;

    .line 185
    .line 186
    const v3, 0x5ef3e454

    .line 187
    .line 188
    .line 189
    invoke-interface {v1, v3}, Lz0/n;->P(I)V

    .line 190
    .line 191
    .line 192
    iget-object v0, v0, Lcom/apple/android/music/browse/o;->c:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v0, Lcom/apple/android/music/browse/TopChartsFragment;

    .line 195
    .line 196
    invoke-interface {v1, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    if-nez v3, :cond_5

    .line 205
    .line 206
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 207
    .line 208
    if-ne v4, v3, :cond_6

    .line 209
    .line 210
    :cond_5
    new-instance v4, LBa/X;

    .line 211
    .line 212
    const/4 v3, 0x3

    .line 213
    invoke-direct {v4, v0, v3}, LBa/X;-><init>(Ljava/lang/Object;I)V

    .line 214
    .line 215
    .line 216
    invoke-interface {v1, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_6
    check-cast v4, Loi/l;

    .line 220
    .line 221
    invoke-interface {v1}, Lz0/n;->J()V

    .line 222
    .line 223
    .line 224
    const/16 v0, 0x30

    .line 225
    .line 226
    invoke-virtual {v2, v4, v1, v0}, Lcom/apple/android/music/browse/m;->a(Loi/l;Lz0/n;I)V

    .line 227
    .line 228
    .line 229
    :goto_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 230
    .line 231
    return-object v0

    .line 232
    nop

    .line 233
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
