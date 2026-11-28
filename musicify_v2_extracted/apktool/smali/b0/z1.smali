.class public final synthetic Lb0/z1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Lb0/U0;

.field public final synthetic b:Lp0/p0;

.field public final synthetic c:LE1/L;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:LE1/B;

.field public final synthetic g:Lb0/Z1;

.field public final synthetic h:LU5/V;

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lb0/U0;Lp0/p0;LE1/L;ZZLE1/B;Lb0/Z1;LU5/V;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/z1;->a:Lb0/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/z1;->b:Lp0/p0;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/z1;->c:LE1/L;

    .line 9
    .line 10
    iput-boolean p4, p0, Lb0/z1;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lb0/z1;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lb0/z1;->f:LE1/B;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/z1;->g:Lb0/Z1;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/z1;->h:LU5/V;

    .line 19
    .line 20
    iput p9, p0, Lb0/z1;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LO0/i;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Integer;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const v2, 0x32c59664

    .line 19
    .line 20
    .line 21
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 29
    .line 30
    if-ne v2, v3, :cond_0

    .line 31
    .line 32
    new-instance v2, Lp0/z0;

    .line 33
    .line 34
    invoke-direct {v2}, Lp0/z0;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-interface {v1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    move-object v10, v2

    .line 41
    check-cast v10, Lp0/z0;

    .line 42
    .line 43
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    if-ne v2, v3, :cond_1

    .line 48
    .line 49
    new-instance v2, Lb0/D0;

    .line 50
    .line 51
    invoke-direct {v2}, Lb0/D0;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-interface {v1, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    move-object v13, v2

    .line 58
    check-cast v13, Lb0/D0;

    .line 59
    .line 60
    new-instance v16, Lb0/y1;

    .line 61
    .line 62
    iget-object v5, v0, Lb0/z1;->a:Lb0/U0;

    .line 63
    .line 64
    iget-object v6, v0, Lb0/z1;->b:Lp0/p0;

    .line 65
    .line 66
    iget-object v12, v0, Lb0/z1;->g:Lb0/Z1;

    .line 67
    .line 68
    iget-object v14, v0, Lb0/z1;->h:LU5/V;

    .line 69
    .line 70
    iget v15, v0, Lb0/z1;->j:I

    .line 71
    .line 72
    iget-object v7, v0, Lb0/z1;->c:LE1/L;

    .line 73
    .line 74
    iget-boolean v8, v0, Lb0/z1;->d:Z

    .line 75
    .line 76
    iget-boolean v9, v0, Lb0/z1;->e:Z

    .line 77
    .line 78
    iget-object v11, v0, Lb0/z1;->f:LE1/B;

    .line 79
    .line 80
    move-object/from16 v4, v16

    .line 81
    .line 82
    invoke-direct/range {v4 .. v15}, Lb0/y1;-><init>(Lb0/U0;Lp0/p0;LE1/L;ZZLp0/z0;LE1/B;Lb0/Z1;Lb0/D0;LU5/V;I)V

    .line 83
    .line 84
    .line 85
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 86
    .line 87
    invoke-interface {v1, v4}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    invoke-interface {v1}, Lz0/n;->A()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    if-nez v2, :cond_2

    .line 96
    .line 97
    if-ne v5, v3, :cond_3

    .line 98
    .line 99
    :cond_2
    new-instance v14, Lb0/A1;

    .line 100
    .line 101
    const-string v19, "process-ZmokQxo(Landroid/view/KeyEvent;)Z"

    .line 102
    .line 103
    const/16 v20, 0x0

    .line 104
    .line 105
    const/4 v15, 0x1

    .line 106
    const-class v17, Lb0/y1;

    .line 107
    .line 108
    const-string v18, "process"

    .line 109
    .line 110
    move-object/from16 v16, v4

    .line 111
    .line 112
    invoke-direct/range {v14 .. v20}, Lb0/A1;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v1, v14}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    move-object v5, v14

    .line 119
    :cond_3
    check-cast v5, Lvi/g;

    .line 120
    .line 121
    check-cast v5, Loi/l;

    .line 122
    .line 123
    invoke-static {v0, v5}, Lg1/e;->a(LO0/i;Loi/l;)LO0/i;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-interface {v1}, Lz0/n;->J()V

    .line 128
    .line 129
    .line 130
    return-object v0
.end method
