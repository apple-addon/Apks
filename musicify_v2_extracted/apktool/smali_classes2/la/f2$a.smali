.class public final Lla/f2$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lla/f2;->e(Lla/k2;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
.field public final synthetic a:Lla/l2;

.field public final synthetic b:F

.field public final synthetic c:LX/d;

.field public final synthetic d:Lla/f2$b;

.field public final synthetic e:F

.field public final synthetic f:LO/v1;

.field public final synthetic g:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic h:I

.field public final synthetic j:I

.field public final synthetic k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:LRb/A;

.field public final synthetic x:Lla/k2;


# direct methods
.method public constructor <init>(Lla/l2;FLX/d;Lla/f2$b;FLO/v1;Lcom/apple/android/music/mediaapi/models/internals/Relationship;IILjava/util/List;LRb/A;Lla/k2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/f2$a;->a:Lla/l2;

    .line 5
    .line 6
    iput p2, p0, Lla/f2$a;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lla/f2$a;->c:LX/d;

    .line 9
    .line 10
    iput-object p4, p0, Lla/f2$a;->d:Lla/f2$b;

    .line 11
    .line 12
    iput p5, p0, Lla/f2$a;->e:F

    .line 13
    .line 14
    iput-object p6, p0, Lla/f2$a;->f:LO/v1;

    .line 15
    .line 16
    iput-object p7, p0, Lla/f2$a;->g:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 17
    .line 18
    iput p8, p0, Lla/f2$a;->h:I

    .line 19
    .line 20
    iput p9, p0, Lla/f2$a;->j:I

    .line 21
    .line 22
    iput-object p10, p0, Lla/f2$a;->k:Ljava/util/List;

    .line 23
    .line 24
    iput-object p11, p0, Lla/f2$a;->l:LRb/A;

    .line 25
    .line 26
    iput-object p12, p0, Lla/f2$a;->x:Lla/k2;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v14, p1

    .line 4
    .line 5
    check-cast v14, Lz0/n;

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
    invoke-interface {v14}, Lz0/n;->j()Z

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
    invoke-interface {v14}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_1

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 33
    .line 34
    const v2, 0x5ce4f317

    .line 35
    .line 36
    .line 37
    invoke-interface {v14, v2}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    iget-object v2, v0, Lla/f2$a;->a:Lla/l2;

    .line 41
    .line 42
    invoke-interface {v14, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 51
    .line 52
    if-nez v3, :cond_2

    .line 53
    .line 54
    if-ne v4, v5, :cond_3

    .line 55
    .line 56
    :cond_2
    new-instance v4, Lla/c2;

    .line 57
    .line 58
    invoke-direct {v4, v2}, Lla/c2;-><init>(Lla/l2;)V

    .line 59
    .line 60
    .line 61
    invoke-interface {v14, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    :cond_3
    check-cast v4, Loi/q;

    .line 65
    .line 66
    invoke-interface {v14}, Lz0/n;->J()V

    .line 67
    .line 68
    .line 69
    invoke-static {v1, v4}, Lm1/O;->a(LO0/i;Loi/q;)LO0/i;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    sget-object v6, LO0/c$a;->j:LO0/e$b;

    .line 74
    .line 75
    iget v2, v0, Lla/f2$a;->b:F

    .line 76
    .line 77
    const/16 v3, 0xb

    .line 78
    .line 79
    const/4 v4, 0x0

    .line 80
    invoke-static {v4, v4, v2, v4, v3}, LS/O0;->b(FFFFI)LS/T0;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    const v3, 0x5ce55c54

    .line 85
    .line 86
    .line 87
    invoke-interface {v14, v3}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    iget-object v3, v0, Lla/f2$a;->g:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 91
    .line 92
    invoke-interface {v14, v3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    iget v7, v0, Lla/f2$a;->h:I

    .line 97
    .line 98
    invoke-interface {v14, v7}, Lz0/n;->e(I)Z

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    or-int/2addr v4, v8

    .line 103
    iget v8, v0, Lla/f2$a;->j:I

    .line 104
    .line 105
    invoke-interface {v14, v8}, Lz0/n;->e(I)Z

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    or-int/2addr v4, v9

    .line 110
    iget-object v9, v0, Lla/f2$a;->k:Ljava/util/List;

    .line 111
    .line 112
    invoke-interface {v14, v9}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v10

    .line 116
    or-int/2addr v4, v10

    .line 117
    invoke-interface {v14}, Lz0/n;->A()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    if-nez v4, :cond_4

    .line 122
    .line 123
    if-ne v10, v5, :cond_5

    .line 124
    .line 125
    :cond_4
    new-instance v10, Lla/d2;

    .line 126
    .line 127
    invoke-direct {v10, v3, v7, v8, v9}, Lla/d2;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;IILjava/util/List;)V

    .line 128
    .line 129
    .line 130
    invoke-interface {v14, v10}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    check-cast v10, Loi/l;

    .line 134
    .line 135
    invoke-interface {v14}, Lz0/n;->J()V

    .line 136
    .line 137
    .line 138
    new-instance v15, Lla/e2;

    .line 139
    .line 140
    iget v3, v0, Lla/f2$a;->h:I

    .line 141
    .line 142
    iget v4, v0, Lla/f2$a;->j:I

    .line 143
    .line 144
    iget-object v5, v0, Lla/f2$a;->g:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 145
    .line 146
    iget-object v7, v0, Lla/f2$a;->l:LRb/A;

    .line 147
    .line 148
    iget-object v8, v0, Lla/f2$a;->x:Lla/k2;

    .line 149
    .line 150
    move/from16 v20, v3

    .line 151
    .line 152
    move/from16 v21, v4

    .line 153
    .line 154
    move-object/from16 v16, v5

    .line 155
    .line 156
    move-object/from16 v17, v7

    .line 157
    .line 158
    move-object/from16 v18, v8

    .line 159
    .line 160
    move-object/from16 v19, v9

    .line 161
    .line 162
    invoke-direct/range {v15 .. v21}, Lla/e2;-><init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Lla/k2;Ljava/util/List;II)V

    .line 163
    .line 164
    .line 165
    const v3, -0xfb9d2dc

    .line 166
    .line 167
    .line 168
    const/4 v4, 0x1

    .line 169
    invoke-static {v3, v4, v15, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 170
    .line 171
    .line 172
    move-result-object v13

    .line 173
    const/4 v11, 0x0

    .line 174
    const/16 v16, 0x3b10

    .line 175
    .line 176
    iget-object v3, v0, Lla/f2$a;->c:LX/d;

    .line 177
    .line 178
    move-object v4, v3

    .line 179
    iget-object v3, v0, Lla/f2$a;->d:Lla/f2$b;

    .line 180
    .line 181
    move-object v5, v4

    .line 182
    const/4 v4, 0x0

    .line 183
    move-object v7, v5

    .line 184
    iget v5, v0, Lla/f2$a;->e:F

    .line 185
    .line 186
    iget-object v0, v0, Lla/f2$a;->f:LO/v1;

    .line 187
    .line 188
    const/4 v8, 0x0

    .line 189
    move-object v9, v10

    .line 190
    const/4 v10, 0x0

    .line 191
    const/4 v12, 0x0

    .line 192
    const/high16 v15, 0x180000

    .line 193
    .line 194
    move-object/from16 v22, v7

    .line 195
    .line 196
    move-object v7, v0

    .line 197
    move-object/from16 v0, v22

    .line 198
    .line 199
    invoke-static/range {v0 .. v16}, LX/A;->a(LX/d;LO0/i;LS/T0;LX/n;IFLO0/e$b;LO/v1;ZLoi/l;LX/a;LP/o$a;LK/X0;LH0/h;Lz0/n;II)V

    .line 200
    .line 201
    .line 202
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 203
    .line 204
    return-object v0
.end method
