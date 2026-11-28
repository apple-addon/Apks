.class public final LSb/R3;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static a(LU/E;LO0/i;LO0/i;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;LRb/A;IFLoi/a;Loi/q;Loi/p;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v4, p4

    .line 6
    .line 7
    move-object/from16 v5, p5

    .line 8
    .line 9
    move/from16 v2, p12

    .line 10
    .line 11
    and-int/lit8 v3, v2, 0x1

    .line 12
    .line 13
    sget-object v6, LO0/i$a;->a:LO0/i$a;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    move-object v3, v6

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move-object/from16 v3, p1

    .line 20
    .line 21
    :goto_0
    and-int/lit8 v7, v2, 0x2

    .line 22
    .line 23
    if-eqz v7, :cond_1

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    move-object/from16 v6, p2

    .line 27
    .line 28
    :goto_1
    and-int/lit8 v7, v2, 0x40

    .line 29
    .line 30
    const/4 v8, 0x3

    .line 31
    const/4 v9, 0x0

    .line 32
    if-eqz v7, :cond_2

    .line 33
    .line 34
    new-instance v7, LRb/A;

    .line 35
    .line 36
    invoke-direct {v7, v9, v8}, LRb/A;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move-object/from16 v7, p6

    .line 41
    .line 42
    :goto_2
    and-int/lit16 v10, v2, 0x80

    .line 43
    .line 44
    const/4 v11, 0x1

    .line 45
    if-eqz v10, :cond_3

    .line 46
    .line 47
    move v10, v11

    .line 48
    goto :goto_3

    .line 49
    :cond_3
    move/from16 v10, p7

    .line 50
    .line 51
    :goto_3
    and-int/lit16 v12, v2, 0x100

    .line 52
    .line 53
    if-eqz v12, :cond_4

    .line 54
    .line 55
    const/4 v12, 0x0

    .line 56
    int-to-float v12, v12

    .line 57
    goto :goto_4

    .line 58
    :cond_4
    move/from16 v12, p8

    .line 59
    .line 60
    :goto_4
    and-int/lit16 v2, v2, 0x200

    .line 61
    .line 62
    if-eqz v2, :cond_5

    .line 63
    .line 64
    move-object v2, v9

    .line 65
    goto :goto_5

    .line 66
    :cond_5
    move-object/from16 v2, p9

    .line 67
    .line 68
    :goto_5
    const-string v13, "$this$stackedListShelf"

    .line 69
    .line 70
    invoke-static {v0, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const-string v13, "headerModifier"

    .line 74
    .line 75
    invoke-static {v3, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v13, "itemModifier"

    .line 79
    .line 80
    invoke-static {v6, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v13, "entities"

    .line 84
    .line 85
    invoke-static {v4, v13}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    if-eqz v1, :cond_6

    .line 89
    .line 90
    new-instance v13, LSb/M3;

    .line 91
    .line 92
    invoke-direct {v13, v3, v1, v2}, LSb/M3;-><init>(LO0/i;Ljava/lang/String;Loi/a;)V

    .line 93
    .line 94
    .line 95
    new-instance v1, LH0/h;

    .line 96
    .line 97
    const v2, 0x29f7e9cd

    .line 98
    .line 99
    .line 100
    invoke-direct {v1, v2, v13, v11}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 101
    .line 102
    .line 103
    invoke-static {v0, v9, v1, v8}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 104
    .line 105
    .line 106
    :cond_6
    const/4 v13, 0x4

    .line 107
    if-ne v10, v11, :cond_7

    .line 108
    .line 109
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    new-instance v9, LBa/g;

    .line 114
    .line 115
    const/4 v1, 0x1

    .line 116
    invoke-direct {v9, v5, v1, v4}, LBa/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    new-instance v1, LSb/O3;

    .line 120
    .line 121
    move-object v3, v6

    .line 122
    move-object v2, v7

    .line 123
    move-object/from16 v6, p10

    .line 124
    .line 125
    move-object/from16 v7, p11

    .line 126
    .line 127
    invoke-direct/range {v1 .. v7}, LSb/O3;-><init>(LRb/A;LO0/i;Ljava/util/List;Ljava/lang/String;Loi/q;Loi/p;)V

    .line 128
    .line 129
    .line 130
    new-instance v2, LH0/h;

    .line 131
    .line 132
    const v3, 0xf39f90d

    .line 133
    .line 134
    .line 135
    invoke-direct {v2, v3, v1, v11}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 136
    .line 137
    .line 138
    invoke-static {v0, v8, v9, v2, v13}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 139
    .line 140
    .line 141
    return-void

    .line 142
    :cond_7
    move-object v3, v6

    .line 143
    move-object v2, v7

    .line 144
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    add-int/2addr v1, v10

    .line 149
    sub-int/2addr v1, v11

    .line 150
    div-int v14, v1, v10

    .line 151
    .line 152
    new-instance v15, LSb/L3;

    .line 153
    .line 154
    invoke-direct {v15, v10, v5, v4}, LSb/L3;-><init>(ILjava/lang/String;Ljava/util/List;)V

    .line 155
    .line 156
    .line 157
    new-instance v1, LSb/Q3;

    .line 158
    .line 159
    move-object/from16 v8, p10

    .line 160
    .line 161
    move-object/from16 v9, p11

    .line 162
    .line 163
    move-object v6, v4

    .line 164
    move-object v7, v5

    .line 165
    move v5, v10

    .line 166
    move v4, v12

    .line 167
    invoke-direct/range {v1 .. v9}, LSb/Q3;-><init>(LRb/A;LO0/i;FILjava/util/List;Ljava/lang/String;Loi/q;Loi/p;)V

    .line 168
    .line 169
    .line 170
    new-instance v2, LH0/h;

    .line 171
    .line 172
    const v3, 0x217df956

    .line 173
    .line 174
    .line 175
    invoke-direct {v2, v3, v1, v11}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 176
    .line 177
    .line 178
    invoke-static {v0, v14, v15, v2, v13}, LU/E;->d(LU/E;ILoi/l;LH0/h;I)V

    .line 179
    .line 180
    .line 181
    return-void
.end method
