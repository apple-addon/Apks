.class public final Ld1/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ld1/a;


# instance fields
.field public final synthetic a:I

.field public final b:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;I)V
    .locals 0

    .line 1
    iput p2, p0, Ld1/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Ld1/b;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Ld1/b;->b:Landroid/view/View;

    .line 6
    .line 7
    const/4 v5, 0x1

    .line 8
    const/16 v6, 0x15

    .line 9
    .line 10
    const/16 v7, 0x16

    .line 11
    .line 12
    const/16 v8, 0x9

    .line 13
    .line 14
    const/16 v9, 0x1a

    .line 15
    .line 16
    const/16 v10, 0x1b

    .line 17
    .line 18
    const/16 v11, 0x11

    .line 19
    .line 20
    const/4 v12, 0x3

    .line 21
    const/16 v13, 0x17

    .line 22
    .line 23
    const/16 v14, 0xd

    .line 24
    .line 25
    const/16 v15, 0x10

    .line 26
    .line 27
    const/4 v3, 0x6

    .line 28
    const/16 v16, 0x0

    .line 29
    .line 30
    const/4 v4, -0x1

    .line 31
    iget v0, v0, Ld1/b;->a:I

    .line 32
    .line 33
    packed-switch v0, :pswitch_data_0

    .line 34
    .line 35
    .line 36
    if-ne v1, v15, :cond_0

    .line 37
    .line 38
    move v5, v15

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    if-ne v1, v3, :cond_1

    .line 41
    .line 42
    move v5, v3

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    if-ne v1, v14, :cond_2

    .line 45
    .line 46
    move v5, v14

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    if-ne v1, v13, :cond_3

    .line 49
    .line 50
    move v5, v13

    .line 51
    goto :goto_0

    .line 52
    :cond_3
    if-ne v1, v12, :cond_4

    .line 53
    .line 54
    move v5, v12

    .line 55
    goto :goto_0

    .line 56
    :cond_4
    if-nez v1, :cond_5

    .line 57
    .line 58
    move/from16 v5, v16

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_5
    if-ne v1, v11, :cond_6

    .line 62
    .line 63
    move v5, v11

    .line 64
    goto :goto_0

    .line 65
    :cond_6
    if-ne v1, v10, :cond_7

    .line 66
    .line 67
    move v5, v10

    .line 68
    goto :goto_0

    .line 69
    :cond_7
    if-ne v1, v9, :cond_8

    .line 70
    .line 71
    move v5, v9

    .line 72
    goto :goto_0

    .line 73
    :cond_8
    if-ne v1, v8, :cond_9

    .line 74
    .line 75
    move v5, v8

    .line 76
    goto :goto_0

    .line 77
    :cond_9
    if-ne v1, v7, :cond_a

    .line 78
    .line 79
    move v5, v7

    .line 80
    goto :goto_0

    .line 81
    :cond_a
    if-ne v1, v6, :cond_b

    .line 82
    .line 83
    move v5, v6

    .line 84
    goto :goto_0

    .line 85
    :cond_b
    if-ne v1, v5, :cond_c

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_c
    move v5, v4

    .line 89
    :goto_0
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 90
    .line 91
    if-ne v5, v4, :cond_d

    .line 92
    .line 93
    move v3, v4

    .line 94
    goto :goto_2

    .line 95
    :cond_d
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 96
    .line 97
    const/16 v1, 0x22

    .line 98
    .line 99
    if-ge v0, v1, :cond_e

    .line 100
    .line 101
    packed-switch v5, :pswitch_data_1

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :pswitch_0
    move/from16 v3, v16

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :pswitch_1
    const/4 v3, 0x4

    .line 109
    goto :goto_2

    .line 110
    :cond_e
    :goto_1
    move v3, v5

    .line 111
    :goto_2
    :pswitch_2
    if-ne v3, v4, :cond_f

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_f
    invoke-virtual {v2, v3}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 115
    .line 116
    .line 117
    :goto_3
    return-void

    .line 118
    :pswitch_3
    if-ne v1, v15, :cond_10

    .line 119
    .line 120
    move v5, v15

    .line 121
    goto :goto_4

    .line 122
    :cond_10
    if-ne v1, v3, :cond_11

    .line 123
    .line 124
    move v5, v3

    .line 125
    goto :goto_4

    .line 126
    :cond_11
    if-ne v1, v14, :cond_12

    .line 127
    .line 128
    move v5, v14

    .line 129
    goto :goto_4

    .line 130
    :cond_12
    if-ne v1, v13, :cond_13

    .line 131
    .line 132
    move v5, v13

    .line 133
    goto :goto_4

    .line 134
    :cond_13
    if-ne v1, v12, :cond_14

    .line 135
    .line 136
    move v5, v12

    .line 137
    goto :goto_4

    .line 138
    :cond_14
    if-nez v1, :cond_15

    .line 139
    .line 140
    move/from16 v5, v16

    .line 141
    .line 142
    goto :goto_4

    .line 143
    :cond_15
    if-ne v1, v11, :cond_16

    .line 144
    .line 145
    move v5, v11

    .line 146
    goto :goto_4

    .line 147
    :cond_16
    if-ne v1, v10, :cond_17

    .line 148
    .line 149
    move v5, v10

    .line 150
    goto :goto_4

    .line 151
    :cond_17
    if-ne v1, v9, :cond_18

    .line 152
    .line 153
    move v5, v9

    .line 154
    goto :goto_4

    .line 155
    :cond_18
    if-ne v1, v8, :cond_19

    .line 156
    .line 157
    move v5, v8

    .line 158
    goto :goto_4

    .line 159
    :cond_19
    if-ne v1, v7, :cond_1a

    .line 160
    .line 161
    move v5, v7

    .line 162
    goto :goto_4

    .line 163
    :cond_1a
    if-ne v1, v6, :cond_1b

    .line 164
    .line 165
    move v5, v6

    .line 166
    goto :goto_4

    .line 167
    :cond_1b
    if-ne v1, v5, :cond_1c

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_1c
    move v5, v4

    .line 171
    :goto_4
    check-cast v2, Landroidx/compose/ui/platform/a;

    .line 172
    .line 173
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 174
    .line 175
    if-ne v5, v4, :cond_1d

    .line 176
    .line 177
    move v3, v4

    .line 178
    goto :goto_6

    .line 179
    :cond_1d
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 180
    .line 181
    const/16 v1, 0x22

    .line 182
    .line 183
    if-ge v0, v1, :cond_1e

    .line 184
    .line 185
    packed-switch v5, :pswitch_data_2

    .line 186
    .line 187
    .line 188
    goto :goto_5

    .line 189
    :pswitch_4
    move/from16 v3, v16

    .line 190
    .line 191
    goto :goto_6

    .line 192
    :pswitch_5
    const/4 v3, 0x4

    .line 193
    goto :goto_6

    .line 194
    :cond_1e
    :goto_5
    move v3, v5

    .line 195
    :goto_6
    :pswitch_6
    if-ne v3, v4, :cond_1f

    .line 196
    .line 197
    goto :goto_7

    .line 198
    :cond_1f
    invoke-virtual {v2, v3}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 199
    .line 200
    .line 201
    :goto_7
    return-void

    .line 202
    nop

    .line 203
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
    .end packed-switch

    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    :pswitch_data_1
    .packed-switch 0x15
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch

    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    :pswitch_data_2
    .packed-switch 0x15
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_6
        :pswitch_5
    .end packed-switch
.end method
