.class public final Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->w1(LB7/e;LA7/a$a;Ljava/util/List;Lt7/e;LU/L;FLmh/w;Lz0/n;I)V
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
.field public final synthetic H:LB7/d;

.field public final synthetic L:LRb/d;

.field public final synthetic M:Z

.field public final synthetic a:LB7/e;

.field public final synthetic b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

.field public final synthetic c:LN8/q;

.field public final synthetic d:Lv7/F;

.field public final synthetic e:Z

.field public final synthetic f:Lt7/e;

.field public final synthetic g:LH0/h;

.field public final synthetic h:Lmh/w;

.field public final synthetic j:J

.field public final synthetic k:LB7/c;

.field public final synthetic l:LB7/f;

.field public final synthetic x:LH0/h;

.field public final synthetic y:Lz0/t0;


# direct methods
.method public constructor <init>(LB7/e;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LN8/q;Lv7/F;ZLt7/e;LH0/h;Lmh/w;JLB7/c;LB7/f;LH0/h;Lz0/t0;LB7/d;LRb/d;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->a:LB7/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->c:LN8/q;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->d:Lv7/F;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->f:Lt7/e;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->h:Lmh/w;

    .line 19
    .line 20
    iput-wide p9, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->j:J

    .line 21
    .line 22
    iput-object p11, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->k:LB7/c;

    .line 23
    .line 24
    iput-object p12, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->l:LB7/f;

    .line 25
    .line 26
    iput-object p13, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->x:LH0/h;

    .line 27
    .line 28
    iput-object p14, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->y:Lz0/t0;

    .line 29
    .line 30
    iput-object p15, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->H:LB7/d;

    .line 31
    .line 32
    move-object/from16 p1, p16

    .line 33
    .line 34
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->L:LRb/d;

    .line 35
    .line 36
    move/from16 p1, p17

    .line 37
    .line 38
    iput-boolean p1, p0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->M:Z

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    check-cast v9, Lz0/n;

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
    invoke-interface {v9}, Lz0/n;->j()Z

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
    invoke-interface {v9}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_3

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object v11, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->a:LB7/e;

    .line 33
    .line 34
    iget-object v1, v11, LB7/e;->a:Lz0/C0;

    .line 35
    .line 36
    invoke-virtual {v1}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, LB7/d;

    .line 41
    .line 42
    if-eqz v1, :cond_3

    .line 43
    .line 44
    iget-object v1, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->c:LN8/q;

    .line 45
    .line 46
    invoke-interface {v1}, LN8/q;->getMetricImpressionLogger()LN8/d;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    sget v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 51
    .line 52
    iget-object v2, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 53
    .line 54
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lcom/apple/android/music/mediaapi/models/Album;

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    invoke-virtual {v2, v1, v3, v9, v4}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->t1(LN8/d;Lcom/apple/android/music/mediaapi/models/Album;Lz0/n;I)V

    .line 66
    .line 67
    .line 68
    sget-object v12, LO0/i$a;->a:LO0/i$a;

    .line 69
    .line 70
    iget-object v1, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->d:Lv7/F;

    .line 71
    .line 72
    iget-object v2, v1, Lv7/F;->h:Lv7/H;

    .line 73
    .line 74
    const/4 v13, 0x0

    .line 75
    const/16 v17, 0xd

    .line 76
    .line 77
    iget v14, v2, Lv7/H;->a:F

    .line 78
    .line 79
    const/4 v15, 0x0

    .line 80
    const/16 v16, 0x0

    .line 81
    .line 82
    invoke-static/range {v12 .. v17}, LS/O0;->j(LO0/i;FFFFI)LO0/i;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    const v3, -0xdaeb4e3

    .line 87
    .line 88
    .line 89
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 90
    .line 91
    .line 92
    iget-object v14, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->h:Lmh/w;

    .line 93
    .line 94
    iget-boolean v3, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->e:Z

    .line 95
    .line 96
    const/4 v4, 0x1

    .line 97
    if-eqz v3, :cond_2

    .line 98
    .line 99
    new-instance v3, Lcom/apple/android/music/collection2/fragment/o;

    .line 100
    .line 101
    iget-wide v5, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->j:J

    .line 102
    .line 103
    invoke-direct {v3, v14, v5, v6}, Lcom/apple/android/music/collection2/fragment/o;-><init>(Lmh/w;J)V

    .line 104
    .line 105
    .line 106
    const v5, -0x3ba2ede6

    .line 107
    .line 108
    .line 109
    invoke-static {v5, v4, v3, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 110
    .line 111
    .line 112
    move-result-object v3

    .line 113
    :goto_1
    move-object v6, v3

    .line 114
    goto :goto_2

    .line 115
    :cond_2
    const/4 v3, 0x0

    .line 116
    goto :goto_1

    .line 117
    :goto_2
    invoke-interface {v9}, Lz0/n;->J()V

    .line 118
    .line 119
    .line 120
    iget-object v3, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->f:Lt7/e;

    .line 121
    .line 122
    iget-object v8, v3, Lt7/e;->a:LSa/o;

    .line 123
    .line 124
    new-instance v3, Lcom/apple/android/music/collection2/fragment/p;

    .line 125
    .line 126
    iget-object v5, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->x:LH0/h;

    .line 127
    .line 128
    iget-object v7, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->k:LB7/c;

    .line 129
    .line 130
    iget-object v10, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->l:LB7/f;

    .line 131
    .line 132
    invoke-direct {v3, v1, v7, v10, v5}, Lcom/apple/android/music/collection2/fragment/p;-><init>(Lv7/F;LB7/c;LB7/f;LH0/h;)V

    .line 133
    .line 134
    .line 135
    const v5, 0x2a1e84a5

    .line 136
    .line 137
    .line 138
    invoke-static {v5, v4, v3, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 139
    .line 140
    .line 141
    move-result-object v3

    .line 142
    new-instance v5, Lcom/apple/android/music/collection2/fragment/q;

    .line 143
    .line 144
    iget-object v10, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->y:Lz0/t0;

    .line 145
    .line 146
    invoke-direct {v5, v1, v7, v14, v10}, Lcom/apple/android/music/collection2/fragment/q;-><init>(Lv7/F;LB7/c;Lmh/w;Lz0/t0;)V

    .line 147
    .line 148
    .line 149
    const v7, 0x1af25e96

    .line 150
    .line 151
    .line 152
    invoke-static {v7, v4, v5, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    new-instance v10, Lcom/apple/android/music/collection2/fragment/r;

    .line 157
    .line 158
    iget-object v15, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->L:LRb/d;

    .line 159
    .line 160
    iget-boolean v7, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->M:Z

    .line 161
    .line 162
    iget-object v12, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->b:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 163
    .line 164
    iget-object v13, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->H:LB7/d;

    .line 165
    .line 166
    move-object/from16 v16, v1

    .line 167
    .line 168
    move/from16 v17, v7

    .line 169
    .line 170
    invoke-direct/range {v10 .. v17}, Lcom/apple/android/music/collection2/fragment/r;-><init>(LB7/e;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;LB7/d;Lmh/w;LRb/d;Lv7/F;Z)V

    .line 171
    .line 172
    .line 173
    const v1, -0x4ea8b28

    .line 174
    .line 175
    .line 176
    invoke-static {v1, v4, v10, v9}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    iget-object v7, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->g:LH0/h;

    .line 181
    .line 182
    const v10, 0x36c00

    .line 183
    .line 184
    .line 185
    iget-boolean v0, v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment$b;->e:Z

    .line 186
    .line 187
    move-object v4, v2

    .line 188
    move v2, v0

    .line 189
    move-object v0, v4

    .line 190
    move-object v4, v5

    .line 191
    move-object v5, v1

    .line 192
    move-object/from16 v1, v16

    .line 193
    .line 194
    invoke-static/range {v0 .. v10}, Lv7/E;->a(LO0/i;Lv7/F;ZLH0/h;LH0/h;LH0/h;LH0/h;LH0/h;Loi/a;Lz0/n;I)V

    .line 195
    .line 196
    .line 197
    :cond_3
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 198
    .line 199
    return-object v0
.end method
