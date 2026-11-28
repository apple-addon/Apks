.class public final synthetic Lcom/apple/android/music/songcredits2/c;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/p<",
        "Lib/b$c;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lib/b$c;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    const-string v1, "p0"

    .line 13
    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    move-object/from16 v1, p0

    .line 18
    .line 19
    iget-object v1, v1, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Lcom/apple/android/music/songcredits2/SongCreditsFragment;

    .line 22
    .line 23
    sget v2, Lcom/apple/android/music/songcredits2/SongCreditsFragment;->d:I

    .line 24
    .line 25
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v3, "requireContext(...)"

    .line 30
    .line 31
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Lcom/apple/android/music/connect/activity/b;

    .line 35
    .line 36
    const/4 v4, 0x1

    .line 37
    invoke-direct {v3, v1, v4}, Lcom/apple/android/music/connect/activity/b;-><init>(Ljava/lang/Object;I)V

    .line 38
    .line 39
    .line 40
    new-instance v5, Lcom/apple/android/music/ui/modal/Z;

    .line 41
    .line 42
    sget v13, Lcom/apple/android/music/ui/modal/H;->g:F

    .line 43
    .line 44
    const v4, 0x7f06010f

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2, v4}, Landroid/content/Context;->getColor(I)I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    invoke-static {v6}, LF3/m;->c(I)J

    .line 52
    .line 53
    .line 54
    move-result-wide v11

    .line 55
    new-instance v6, Lcom/apple/android/music/ui/modal/X;

    .line 56
    .line 57
    const v7, 0x7f0804d3

    .line 58
    .line 59
    .line 60
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    const/16 v19, 0x0

    .line 65
    .line 66
    const/16 v20, 0x0

    .line 67
    .line 68
    const/4 v8, 0x0

    .line 69
    const/4 v9, 0x0

    .line 70
    const/4 v10, 0x0

    .line 71
    const/4 v14, 0x0

    .line 72
    const/4 v15, 0x0

    .line 73
    const/16 v16, 0x0

    .line 74
    .line 75
    const/16 v17, 0x0

    .line 76
    .line 77
    const/16 v18, 0x0

    .line 78
    .line 79
    const v21, 0xfffce

    .line 80
    .line 81
    .line 82
    invoke-direct/range {v6 .. v21}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 83
    .line 84
    .line 85
    new-instance v7, Lcom/apple/android/music/ui/modal/c0;

    .line 86
    .line 87
    const v8, 0x7f140836

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v9

    .line 94
    invoke-virtual {v2, v4}, Landroid/content/Context;->getColor(I)I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    invoke-static {v8}, LF3/m;->c(I)J

    .line 99
    .line 100
    .line 101
    move-result-wide v10

    .line 102
    const/4 v12, 0x0

    .line 103
    const/4 v13, 0x0

    .line 104
    const/4 v8, 0x0

    .line 105
    const/16 v14, 0x79

    .line 106
    .line 107
    invoke-direct/range {v7 .. v14}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 108
    .line 109
    .line 110
    new-instance v9, Lcom/apple/android/music/collection2/fragment/b;

    .line 111
    .line 112
    const/4 v8, 0x2

    .line 113
    invoke-direct {v9, v3, v8, v0}, Lcom/apple/android/music/collection2/fragment/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 114
    .line 115
    .line 116
    const/4 v10, 0x0

    .line 117
    move-object v8, v7

    .line 118
    move-object v7, v6

    .line 119
    const-string v6, "report_concern"

    .line 120
    .line 121
    invoke-direct/range {v5 .. v10}, Lcom/apple/android/music/ui/modal/Z;-><init>(Ljava/lang/String;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 122
    .line 123
    .line 124
    new-instance v6, Lcom/apple/android/music/ui/modal/b1;

    .line 125
    .line 126
    sget-object v3, LO0/i$a;->a:LO0/i$a;

    .line 127
    .line 128
    sget-object v7, La0/h;->a:La0/g;

    .line 129
    .line 130
    invoke-static {v3, v7}, LKf/f;->f(LO0/i;LV0/f0;)LO0/i;

    .line 131
    .line 132
    .line 133
    move-result-object v12

    .line 134
    sget v15, Lcom/apple/android/music/ui/modal/H;->d:F

    .line 135
    .line 136
    new-instance v7, Lcom/apple/android/music/ui/modal/X;

    .line 137
    .line 138
    const/16 v21, 0x0

    .line 139
    .line 140
    const/16 v22, 0x0

    .line 141
    .line 142
    const/4 v9, 0x0

    .line 143
    iget-object v10, v0, Lib/b$c;->d:Ljava/lang/String;

    .line 144
    .line 145
    const/4 v11, 0x0

    .line 146
    const-wide/16 v13, 0x0

    .line 147
    .line 148
    const/16 v16, 0x0

    .line 149
    .line 150
    const/16 v17, 0x0

    .line 151
    .line 152
    const/16 v18, 0x0

    .line 153
    .line 154
    const/16 v19, 0x0

    .line 155
    .line 156
    const/16 v20, 0x0

    .line 157
    .line 158
    const v23, 0xfffd5

    .line 159
    .line 160
    .line 161
    move-object v8, v7

    .line 162
    invoke-direct/range {v8 .. v23}, Lcom/apple/android/music/ui/modal/X;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 163
    .line 164
    .line 165
    new-instance v8, Lcom/apple/android/music/ui/modal/c0;

    .line 166
    .line 167
    invoke-virtual {v2, v4}, Landroid/content/Context;->getColor(I)I

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    invoke-static {v2}, LF3/m;->c(I)J

    .line 172
    .line 173
    .line 174
    move-result-wide v11

    .line 175
    const/4 v13, 0x0

    .line 176
    const/4 v14, 0x0

    .line 177
    const/4 v9, 0x0

    .line 178
    iget-object v10, v0, Lib/b$c;->f:Ljava/lang/String;

    .line 179
    .line 180
    const/16 v15, 0x79

    .line 181
    .line 182
    invoke-direct/range {v8 .. v15}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 183
    .line 184
    .line 185
    const/4 v10, 0x0

    .line 186
    const/4 v11, 0x0

    .line 187
    const/16 v12, 0x1c

    .line 188
    .line 189
    invoke-direct/range {v6 .. v12}, Lcom/apple/android/music/ui/modal/b1;-><init>(Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Lcom/apple/android/music/ui/modal/X;Lcom/apple/android/music/ui/modal/c0;Loi/a;I)V

    .line 190
    .line 191
    .line 192
    new-instance v0, Lib/a;

    .line 193
    .line 194
    invoke-static {v5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v7

    .line 198
    const/4 v8, 0x0

    .line 199
    const/4 v11, 0x2

    .line 200
    move-object v9, v3

    .line 201
    move-object v10, v6

    .line 202
    move-object v6, v0

    .line 203
    invoke-direct/range {v6 .. v11}, Lcom/apple/android/music/ui/modal/O0;-><init>(Ljava/util/List;Lcom/apple/android/music/ui/modal/y0;LO0/i;Lcom/apple/android/music/ui/modal/b1;I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {v1, v6}, LYb/f;->showModalBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V

    .line 207
    .line 208
    .line 209
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 210
    .line 211
    return-object v0
.end method
