.class public final Lcom/apple/android/music/collection/mediaapi/fragment/r1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->e:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->e:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v4, v0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->d:Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x2

    .line 13
    const/4 v7, 0x1

    .line 14
    iget v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/r1;->a:I

    .line 15
    .line 16
    packed-switch v0, :pswitch_data_0

    .line 17
    .line 18
    .line 19
    move-object/from16 v14, p1

    .line 20
    .line 21
    check-cast v14, Lz0/n;

    .line 22
    .line 23
    move-object/from16 v0, p2

    .line 24
    .line 25
    check-cast v0, Ljava/lang/Number;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    and-int/lit8 v8, v0, 0x3

    .line 32
    .line 33
    if-eq v8, v6, :cond_0

    .line 34
    .line 35
    move v5, v7

    .line 36
    :cond_0
    and-int/2addr v0, v7

    .line 37
    invoke-interface {v14, v0, v5}, Lz0/n;->s(IZ)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    new-instance v0, Lcom/apple/android/music/ui/modal/l1;

    .line 44
    .line 45
    check-cast v4, Lb1/d;

    .line 46
    .line 47
    check-cast v3, Ljava/lang/String;

    .line 48
    .line 49
    invoke-direct {v0, v4, v7, v3}, Lcom/apple/android/music/ui/modal/l1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    const v3, -0x4d8cfcf8

    .line 53
    .line 54
    .line 55
    invoke-static {v3, v7, v0, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 56
    .line 57
    .line 58
    move-result-object v13

    .line 59
    const/high16 v15, 0x180000

    .line 60
    .line 61
    const/16 v16, 0x38

    .line 62
    .line 63
    move-object v8, v2

    .line 64
    check-cast v8, Loi/a;

    .line 65
    .line 66
    move-object v9, v1

    .line 67
    check-cast v9, LO0/i;

    .line 68
    .line 69
    const/4 v10, 0x1

    .line 70
    const/4 v11, 0x0

    .line 71
    const/4 v12, 0x0

    .line 72
    invoke-static/range {v8 .. v16}, Lw0/N1;->b(Loi/a;LO0/i;ZLw0/H1;LV0/f0;LH0/h;Lz0/n;II)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    invoke-interface {v14}, Lz0/n;->I()V

    .line 77
    .line 78
    .line 79
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    .line 81
    return-object v0

    .line 82
    :pswitch_0
    move-object/from16 v0, p1

    .line 83
    .line 84
    check-cast v0, Lz0/n;

    .line 85
    .line 86
    move-object/from16 v8, p2

    .line 87
    .line 88
    check-cast v8, Ljava/lang/Number;

    .line 89
    .line 90
    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    and-int/lit8 v8, v8, 0x3

    .line 95
    .line 96
    if-ne v8, v6, :cond_3

    .line 97
    .line 98
    invoke-interface {v0}, Lz0/n;->j()Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    if-nez v6, :cond_2

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_2
    invoke-interface {v0}, Lz0/n;->I()V

    .line 106
    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_3
    :goto_1
    sget-object v6, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 110
    .line 111
    move-object v10, v2

    .line 112
    check-cast v10, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 113
    .line 114
    invoke-virtual {v10}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getTitleToShow()LQj/x0;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v2

    .line 126
    check-cast v2, Ljava/lang/CharSequence;

    .line 127
    .line 128
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    if-lez v2, :cond_4

    .line 133
    .line 134
    goto :goto_2

    .line 135
    :cond_4
    move v7, v5

    .line 136
    :goto_2
    const v2, -0x3fd1685e

    .line 137
    .line 138
    .line 139
    invoke-interface {v0, v2}, Lz0/n;->P(I)V

    .line 140
    .line 141
    .line 142
    move-object v9, v1

    .line 143
    check-cast v9, Lp1/a1;

    .line 144
    .line 145
    invoke-interface {v0, v9}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    invoke-interface {v0, v10}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v2

    .line 153
    or-int/2addr v1, v2

    .line 154
    move-object v11, v4

    .line 155
    check-cast v11, LNj/G;

    .line 156
    .line 157
    invoke-interface {v0, v11}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v2

    .line 161
    or-int/2addr v1, v2

    .line 162
    move-object v12, v3

    .line 163
    check-cast v12, Loi/l;

    .line 164
    .line 165
    invoke-interface {v0, v12}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v2

    .line 169
    or-int/2addr v1, v2

    .line 170
    invoke-interface {v0}, Lz0/n;->A()Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    if-nez v1, :cond_5

    .line 175
    .line 176
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 177
    .line 178
    if-ne v2, v1, :cond_6

    .line 179
    .line 180
    :cond_5
    new-instance v8, Lcom/apple/android/music/collection/mediaapi/fragment/q1;

    .line 181
    .line 182
    const/4 v13, 0x0

    .line 183
    invoke-direct/range {v8 .. v13}, Lcom/apple/android/music/collection/mediaapi/fragment/q1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 184
    .line 185
    .line 186
    invoke-interface {v0, v8}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    move-object v2, v8

    .line 190
    :cond_6
    check-cast v2, Loi/a;

    .line 191
    .line 192
    invoke-interface {v0}, Lz0/n;->J()V

    .line 193
    .line 194
    .line 195
    invoke-static {v7, v2, v0, v5}, Lw7/I;->c(ZLoi/a;Lz0/n;I)V

    .line 196
    .line 197
    .line 198
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 199
    .line 200
    return-object v0

    .line 201
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
