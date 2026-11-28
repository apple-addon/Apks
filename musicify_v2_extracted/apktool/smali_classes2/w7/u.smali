.class public final synthetic Lw7/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic H:LH0/h;

.field public final synthetic a:LH0/h;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

.field public final synthetic d:Lq7/k;

.field public final synthetic e:Lz0/t0;

.field public final synthetic f:Lq7/j;

.field public final synthetic g:LCk/r0;

.field public final synthetic h:Loi/a;

.field public final synthetic j:Loi/a;

.field public final synthetic k:Ld1/a;

.field public final synthetic l:Lz0/t0;

.field public final synthetic x:Loi/l;

.field public final synthetic y:Lz0/q0;


# direct methods
.method public synthetic constructor <init>(LH0/h;Lz0/t0;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lq7/k;Lz0/t0;Lq7/j;LCk/r0;Loi/a;Loi/a;Ld1/a;Lz0/t0;Loi/l;Lz0/q0;LH0/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw7/u;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lw7/u;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lw7/u;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 9
    .line 10
    iput-object p4, p0, Lw7/u;->d:Lq7/k;

    .line 11
    .line 12
    iput-object p5, p0, Lw7/u;->e:Lz0/t0;

    .line 13
    .line 14
    iput-object p6, p0, Lw7/u;->f:Lq7/j;

    .line 15
    .line 16
    iput-object p7, p0, Lw7/u;->g:LCk/r0;

    .line 17
    .line 18
    iput-object p8, p0, Lw7/u;->h:Loi/a;

    .line 19
    .line 20
    iput-object p9, p0, Lw7/u;->j:Loi/a;

    .line 21
    .line 22
    iput-object p10, p0, Lw7/u;->k:Ld1/a;

    .line 23
    .line 24
    iput-object p11, p0, Lw7/u;->l:Lz0/t0;

    .line 25
    .line 26
    iput-object p12, p0, Lw7/u;->x:Loi/l;

    .line 27
    .line 28
    iput-object p13, p0, Lw7/u;->y:Lz0/q0;

    .line 29
    .line 30
    iput-object p14, p0, Lw7/u;->H:LH0/h;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LU/E;

    .line 6
    .line 7
    const-string v2, "$this$LazyColumn"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance v2, Lw7/v;

    .line 13
    .line 14
    iget-object v3, v0, Lw7/u;->a:LH0/h;

    .line 15
    .line 16
    invoke-direct {v2, v3}, Lw7/v;-><init>(LH0/h;)V

    .line 17
    .line 18
    .line 19
    new-instance v3, LH0/h;

    .line 20
    .line 21
    const v4, 0xb4a721b

    .line 22
    .line 23
    .line 24
    const/4 v5, 0x1

    .line 25
    invoke-direct {v3, v4, v2, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    const/4 v4, 0x3

    .line 30
    invoke-static {v1, v2, v3, v4}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 31
    .line 32
    .line 33
    iget-object v3, v0, Lw7/u;->b:Lz0/t0;

    .line 34
    .line 35
    invoke-interface {v3}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    move-object v7, v3

    .line 40
    check-cast v7, Ljava/util/List;

    .line 41
    .line 42
    new-instance v3, Lcb/A0;

    .line 43
    .line 44
    const/4 v6, 0x1

    .line 45
    const/4 v8, 0x0

    .line 46
    invoke-direct {v3, v6, v8}, Lcb/A0;-><init>(IB)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 50
    .line 51
    .line 52
    move-result v6

    .line 53
    new-instance v8, Lw7/z;

    .line 54
    .line 55
    invoke-direct {v8, v3, v7}, Lw7/z;-><init>(Lcb/A0;Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    new-instance v3, Lsj/r;

    .line 59
    .line 60
    const/4 v9, 0x1

    .line 61
    invoke-direct {v3, v7, v9}, Lsj/r;-><init>(Ljava/lang/Object;I)V

    .line 62
    .line 63
    .line 64
    move v9, v6

    .line 65
    new-instance v6, Lw7/A;

    .line 66
    .line 67
    move-object v10, v8

    .line 68
    iget-object v8, v0, Lw7/u;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 69
    .line 70
    move v11, v9

    .line 71
    iget-object v9, v0, Lw7/u;->d:Lq7/k;

    .line 72
    .line 73
    move-object v12, v10

    .line 74
    iget-object v10, v0, Lw7/u;->e:Lz0/t0;

    .line 75
    .line 76
    iget-object v13, v0, Lw7/u;->y:Lz0/q0;

    .line 77
    .line 78
    move v14, v11

    .line 79
    iget-object v11, v0, Lw7/u;->f:Lq7/j;

    .line 80
    .line 81
    move-object v15, v12

    .line 82
    iget-object v12, v0, Lw7/u;->g:LCk/r0;

    .line 83
    .line 84
    move-object/from16 v18, v13

    .line 85
    .line 86
    iget-object v13, v0, Lw7/u;->h:Loi/a;

    .line 87
    .line 88
    move/from16 v16, v14

    .line 89
    .line 90
    iget-object v14, v0, Lw7/u;->j:Loi/a;

    .line 91
    .line 92
    move-object/from16 v17, v15

    .line 93
    .line 94
    iget-object v15, v0, Lw7/u;->k:Ld1/a;

    .line 95
    .line 96
    iget-object v2, v0, Lw7/u;->l:Lz0/t0;

    .line 97
    .line 98
    iget-object v4, v0, Lw7/u;->x:Loi/l;

    .line 99
    .line 100
    move/from16 v19, v16

    .line 101
    .line 102
    move-object/from16 v16, v2

    .line 103
    .line 104
    move/from16 v2, v19

    .line 105
    .line 106
    move-object/from16 v19, v17

    .line 107
    .line 108
    move-object/from16 v17, v4

    .line 109
    .line 110
    move-object/from16 v4, v19

    .line 111
    .line 112
    invoke-direct/range {v6 .. v18}, Lw7/A;-><init>(Ljava/util/List;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lq7/k;Lz0/t0;Lq7/j;LCk/r0;Loi/a;Loi/a;Ld1/a;Lz0/t0;Loi/l;Lz0/q0;)V

    .line 113
    .line 114
    .line 115
    new-instance v7, LH0/h;

    .line 116
    .line 117
    const v8, 0x799532c4

    .line 118
    .line 119
    .line 120
    invoke-direct {v7, v8, v6, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v1, v2, v4, v3, v7}, LU/E;->b(ILoi/l;Loi/l;LH0/h;)V

    .line 124
    .line 125
    .line 126
    new-instance v2, Lw7/w;

    .line 127
    .line 128
    iget-object v0, v0, Lw7/u;->H:LH0/h;

    .line 129
    .line 130
    const/4 v3, 0x0

    .line 131
    invoke-direct {v2, v3, v0}, Lw7/w;-><init>(ILoi/p;)V

    .line 132
    .line 133
    .line 134
    new-instance v0, LH0/h;

    .line 135
    .line 136
    const v3, -0x2457fcbc

    .line 137
    .line 138
    .line 139
    invoke-direct {v0, v3, v2, v5}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 140
    .line 141
    .line 142
    const/4 v2, 0x0

    .line 143
    const/4 v3, 0x3

    .line 144
    invoke-static {v1, v2, v0, v3}, LU/E;->f(LU/E;Ljava/lang/String;Loi/q;I)V

    .line 145
    .line 146
    .line 147
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    .line 149
    return-object v0
.end method
