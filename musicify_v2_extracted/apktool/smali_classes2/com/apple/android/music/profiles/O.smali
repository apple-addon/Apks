.class public final Lcom/apple/android/music/profiles/O;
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
.field public final synthetic a:Lcom/apple/android/music/profiles/o0;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/profiles/D;

.field public final synthetic d:Lcom/apple/android/music/profiles/W$d;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles/o0;Ljava/lang/String;Lcom/apple/android/music/profiles/D;Lcom/apple/android/music/profiles/W$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/O;->a:Lcom/apple/android/music/profiles/o0;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/O;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/O;->c:Lcom/apple/android/music/profiles/D;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/O;->d:Lcom/apple/android/music/profiles/W$d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v15, p1

    .line 4
    .line 5
    check-cast v15, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-interface {v15}, Lz0/n;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-interface {v15}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v1, v0, Lcom/apple/android/music/profiles/O;->a:Lcom/apple/android/music/profiles/o0;

    .line 33
    .line 34
    const v2, 0x591310fd

    .line 35
    .line 36
    .line 37
    invoke-interface {v15, v2}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    iget-object v2, v0, Lcom/apple/android/music/profiles/O;->c:Lcom/apple/android/music/profiles/D;

    .line 41
    .line 42
    invoke-interface {v15, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    iget-object v4, v0, Lcom/apple/android/music/profiles/O;->d:Lcom/apple/android/music/profiles/W$d;

    .line 47
    .line 48
    invoke-interface {v15, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    or-int/2addr v3, v5

    .line 53
    invoke-interface {v15, v1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    or-int/2addr v3, v5

    .line 58
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 63
    .line 64
    if-nez v3, :cond_2

    .line 65
    .line 66
    if-ne v5, v6, :cond_3

    .line 67
    .line 68
    :cond_2
    new-instance v5, Lcom/apple/android/music/profiles/L;

    .line 69
    .line 70
    invoke-direct {v5, v2, v4, v1}, Lcom/apple/android/music/profiles/L;-><init>(Lcom/apple/android/music/profiles/D;Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/o0;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v15, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    move-object v11, v5

    .line 77
    check-cast v11, Loi/a;

    .line 78
    .line 79
    invoke-interface {v15}, Lz0/n;->J()V

    .line 80
    .line 81
    .line 82
    const v3, 0x5913224d

    .line 83
    .line 84
    .line 85
    invoke-interface {v15, v3}, Lz0/n;->P(I)V

    .line 86
    .line 87
    .line 88
    invoke-interface {v15, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v3

    .line 92
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    if-nez v3, :cond_4

    .line 97
    .line 98
    if-ne v4, v6, :cond_5

    .line 99
    .line 100
    :cond_4
    new-instance v4, Lcom/apple/android/music/profiles/M;

    .line 101
    .line 102
    invoke-direct {v4, v2}, Lcom/apple/android/music/profiles/M;-><init>(Lcom/apple/android/music/profiles/D;)V

    .line 103
    .line 104
    .line 105
    invoke-interface {v15, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_5
    move-object v12, v4

    .line 109
    check-cast v12, Loi/q;

    .line 110
    .line 111
    invoke-interface {v15}, Lz0/n;->J()V

    .line 112
    .line 113
    .line 114
    const v3, 0x591339d9

    .line 115
    .line 116
    .line 117
    invoke-interface {v15, v3}, Lz0/n;->P(I)V

    .line 118
    .line 119
    .line 120
    invoke-interface {v15, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    invoke-interface {v15}, Lz0/n;->A()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    if-nez v3, :cond_6

    .line 129
    .line 130
    if-ne v4, v6, :cond_7

    .line 131
    .line 132
    :cond_6
    new-instance v4, Lcom/apple/android/music/profiles/N;

    .line 133
    .line 134
    invoke-direct {v4, v2}, Lcom/apple/android/music/profiles/N;-><init>(Lcom/apple/android/music/profiles/D;)V

    .line 135
    .line 136
    .line 137
    invoke-interface {v15, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    :cond_7
    move-object v13, v4

    .line 141
    check-cast v13, Loi/p;

    .line 142
    .line 143
    invoke-interface {v15}, Lz0/n;->J()V

    .line 144
    .line 145
    .line 146
    const/16 v17, 0x0

    .line 147
    .line 148
    const/16 v18, 0x90d

    .line 149
    .line 150
    const/4 v2, 0x0

    .line 151
    iget-object v0, v0, Lcom/apple/android/music/profiles/O;->b:Ljava/lang/String;

    .line 152
    .line 153
    move-object v3, v0

    .line 154
    move-object v0, v2

    .line 155
    move-object v4, v3

    .line 156
    iget-object v3, v1, Lcom/apple/android/music/profiles/o0;->c:Ljava/util/List;

    .line 157
    .line 158
    move-object v5, v4

    .line 159
    iget-object v4, v1, Lcom/apple/android/music/profiles/o0;->d:LW8/c;

    .line 160
    .line 161
    move-object v6, v5

    .line 162
    iget v5, v1, Lcom/apple/android/music/profiles/o0;->e:I

    .line 163
    .line 164
    move-object v7, v6

    .line 165
    iget-boolean v6, v1, Lcom/apple/android/music/profiles/o0;->k:Z

    .line 166
    .line 167
    move-object v8, v7

    .line 168
    const/4 v7, 0x0

    .line 169
    move-object v9, v8

    .line 170
    iget-boolean v8, v1, Lcom/apple/android/music/profiles/o0;->m:Z

    .line 171
    .line 172
    move-object v10, v9

    .line 173
    iget-object v9, v1, Lcom/apple/android/music/profiles/o0;->a:Ljava/lang/String;

    .line 174
    .line 175
    move-object v14, v10

    .line 176
    const/4 v10, 0x0

    .line 177
    iget-boolean v1, v1, Lcom/apple/android/music/profiles/o0;->l:Z

    .line 178
    .line 179
    const/16 v16, 0x0

    .line 180
    .line 181
    move-object/from16 v19, v14

    .line 182
    .line 183
    move v14, v1

    .line 184
    move-object/from16 v1, v19

    .line 185
    .line 186
    invoke-static/range {v0 .. v18}, LSb/I4;->a(LO0/i;Ljava/lang/String;LSb/U3;Ljava/util/List;LW8/c;IZZZLjava/lang/String;LRb/A;Loi/a;Loi/q;Loi/p;ZLz0/n;III)V

    .line 187
    .line 188
    .line 189
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 190
    .line 191
    return-object v0
.end method
