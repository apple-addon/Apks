.class public final LDi/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:LRi/n;

.field public final b:LEi/e;


# direct methods
.method public constructor <init>(LRi/n;LEi/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LDi/p;->a:LRi/n;

    .line 5
    .line 6
    iput-object p2, p0, LDi/p;->b:LEi/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LDi/p;->a:LRi/n;

    .line 4
    .line 5
    new-instance v2, LRi/n;

    .line 6
    .line 7
    iget-object v3, v1, LRi/n;->k:LQi/i;

    .line 8
    .line 9
    iget-object v4, v3, LQi/i;->a:LQi/c;

    .line 10
    .line 11
    new-instance v5, LQi/c;

    .line 12
    .line 13
    iget-object v6, v4, LQi/c;->a:Ltj/c;

    .line 14
    .line 15
    iget-object v7, v4, LQi/c;->v:LNi/w;

    .line 16
    .line 17
    iget-object v8, v4, LQi/c;->w:LRe/M;

    .line 18
    .line 19
    move-object/from16 v26, v7

    .line 20
    .line 21
    iget-object v7, v4, LQi/c;->b:LJi/d;

    .line 22
    .line 23
    move-object/from16 v27, v8

    .line 24
    .line 25
    iget-object v8, v4, LQi/c;->c:LJi/g;

    .line 26
    .line 27
    iget-object v9, v4, LQi/c;->d:LWi/m;

    .line 28
    .line 29
    iget-object v10, v4, LQi/c;->e:LOi/n$a;

    .line 30
    .line 31
    iget-object v11, v4, LQi/c;->f:LJi/i;

    .line 32
    .line 33
    iget-object v12, v4, LQi/c;->h:LOi/i;

    .line 34
    .line 35
    iget-object v13, v4, LQi/c;->i:LW/K;

    .line 36
    .line 37
    iget-object v14, v4, LQi/c;->j:LJi/k;

    .line 38
    .line 39
    iget-object v15, v4, LQi/c;->k:Lsa/d;

    .line 40
    .line 41
    move-object/from16 v16, v5

    .line 42
    .line 43
    iget-object v5, v4, LQi/c;->l:LWi/z;

    .line 44
    .line 45
    move-object/from16 v17, v5

    .line 46
    .line 47
    iget-object v5, v4, LQi/c;->m:LEi/e0$a;

    .line 48
    .line 49
    move-object/from16 v18, v5

    .line 50
    .line 51
    iget-object v5, v4, LQi/c;->n:LMi/b;

    .line 52
    .line 53
    move-object/from16 v19, v5

    .line 54
    .line 55
    iget-object v5, v4, LQi/c;->o:LHi/N;

    .line 56
    .line 57
    move-object/from16 v20, v5

    .line 58
    .line 59
    iget-object v5, v4, LQi/c;->p:LBi/r;

    .line 60
    .line 61
    move-object/from16 v21, v5

    .line 62
    .line 63
    iget-object v5, v4, LQi/c;->q:LNi/c;

    .line 64
    .line 65
    move-object/from16 v22, v5

    .line 66
    .line 67
    iget-object v5, v4, LQi/c;->r:LVi/Y;

    .line 68
    .line 69
    move-object/from16 v23, v5

    .line 70
    .line 71
    iget-object v5, v4, LQi/c;->s:LNi/p;

    .line 72
    .line 73
    move-object/from16 v24, v5

    .line 74
    .line 75
    iget-object v5, v4, LQi/c;->t:LQi/d;

    .line 76
    .line 77
    iget-object v4, v4, LQi/c;->u:Lvj/o;

    .line 78
    .line 79
    move-object/from16 v25, v24

    .line 80
    .line 81
    move-object/from16 v24, v5

    .line 82
    .line 83
    move-object/from16 v5, v16

    .line 84
    .line 85
    move-object/from16 v16, v17

    .line 86
    .line 87
    move-object/from16 v17, v18

    .line 88
    .line 89
    move-object/from16 v18, v19

    .line 90
    .line 91
    move-object/from16 v19, v20

    .line 92
    .line 93
    move-object/from16 v20, v21

    .line 94
    .line 95
    move-object/from16 v21, v22

    .line 96
    .line 97
    move-object/from16 v22, v23

    .line 98
    .line 99
    move-object/from16 v23, v25

    .line 100
    .line 101
    move-object/from16 v25, v4

    .line 102
    .line 103
    invoke-direct/range {v5 .. v27}, LQi/c;-><init>(Ltj/c;LJi/d;LJi/g;LWi/m;LOi/n$a;LJi/i;LOi/i;LW/K;LJi/k;Lsa/d;LWi/z;LEi/e0$a;LMi/b;LHi/N;LBi/r;LNi/c;LVi/Y;LNi/p;LQi/d;Lvj/o;LNi/w;LRe/M;)V

    .line 104
    .line 105
    .line 106
    new-instance v4, LQi/i;

    .line 107
    .line 108
    iget-object v6, v3, LQi/i;->c:Ljava/lang/Object;

    .line 109
    .line 110
    iget-object v3, v3, LQi/i;->b:LQi/k;

    .line 111
    .line 112
    invoke-direct {v4, v5, v3, v6}, LQi/i;-><init>(LQi/c;LQi/k;Lai/k;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v1}, LHi/p;->d()LEi/k;

    .line 116
    .line 117
    .line 118
    move-result-object v3

    .line 119
    const-string v5, "getContainingDeclaration(...)"

    .line 120
    .line 121
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    iget-object v0, v0, LDi/p;->b:LEi/e;

    .line 125
    .line 126
    iget-object v1, v1, LRi/n;->h:LUi/g;

    .line 127
    .line 128
    invoke-direct {v2, v4, v3, v1, v0}, LRi/n;-><init>(LQi/i;LEi/k;LUi/g;LEi/e;)V

    .line 129
    .line 130
    .line 131
    return-object v2
.end method
