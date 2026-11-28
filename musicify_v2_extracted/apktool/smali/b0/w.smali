.class public final synthetic Lb0/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Lp0/s;

.field public final synthetic L:Z

.field public final synthetic M:Lb0/T0;

.field public final synthetic a:Lw0/A5;

.field public final synthetic b:Lk0/d;

.field public final synthetic c:Ll0/l1;

.field public final synthetic d:Lz1/X;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Ll0/m1;

.field public final synthetic h:Lm0/q;

.field public final synthetic j:LV0/i0;

.field public final synthetic k:Z

.field public final synthetic l:LK/p1;

.field public final synthetic x:LO/D0;

.field public final synthetic y:Lh0/q;


# direct methods
.method public synthetic constructor <init>(Lw0/A5;Lk0/d;Ll0/l1;Lz1/X;ZZLl0/m1;Lm0/q;LV0/i0;ZLK/p1;LO/D0;Lh0/q;Lp0/s;ZLb0/T0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/w;->a:Lw0/A5;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/w;->b:Lk0/d;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/w;->c:Ll0/l1;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/w;->d:Lz1/X;

    .line 11
    .line 12
    iput-boolean p5, p0, Lb0/w;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, Lb0/w;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lb0/w;->g:Ll0/m1;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/w;->h:Lm0/q;

    .line 19
    .line 20
    iput-object p9, p0, Lb0/w;->j:LV0/i0;

    .line 21
    .line 22
    iput-boolean p10, p0, Lb0/w;->k:Z

    .line 23
    .line 24
    iput-object p11, p0, Lb0/w;->l:LK/p1;

    .line 25
    .line 26
    iput-object p12, p0, Lb0/w;->x:LO/D0;

    .line 27
    .line 28
    iput-object p13, p0, Lb0/w;->y:Lh0/q;

    .line 29
    .line 30
    iput-object p14, p0, Lb0/w;->H:Lp0/s;

    .line 31
    .line 32
    iput-boolean p15, p0, Lb0/w;->L:Z

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lb0/w;->M:Lb0/T0;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v2, p2

    .line 8
    .line 9
    check-cast v2, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    and-int/lit8 v3, v2, 0x3

    .line 16
    .line 17
    const/4 v4, 0x2

    .line 18
    const/4 v5, 0x1

    .line 19
    if-eq v3, v4, :cond_0

    .line 20
    .line 21
    move v3, v5

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v3, 0x0

    .line 24
    :goto_0
    and-int/2addr v2, v5

    .line 25
    invoke-interface {v1, v2, v3}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    iget-object v2, v0, Lb0/w;->a:Lw0/A5;

    .line 32
    .line 33
    if-nez v2, :cond_1

    .line 34
    .line 35
    sget-object v2, Lb0/J$a;->a:Lb0/J$a;

    .line 36
    .line 37
    :cond_1
    new-instance v6, Lb0/y;

    .line 38
    .line 39
    iget-object v3, v0, Lb0/w;->M:Lb0/T0;

    .line 40
    .line 41
    iget-object v7, v0, Lb0/w;->b:Lk0/d;

    .line 42
    .line 43
    iget-object v8, v0, Lb0/w;->c:Ll0/l1;

    .line 44
    .line 45
    iget-object v9, v0, Lb0/w;->d:Lz1/X;

    .line 46
    .line 47
    iget-boolean v10, v0, Lb0/w;->e:Z

    .line 48
    .line 49
    iget-boolean v11, v0, Lb0/w;->f:Z

    .line 50
    .line 51
    iget-object v12, v0, Lb0/w;->g:Ll0/m1;

    .line 52
    .line 53
    iget-object v13, v0, Lb0/w;->h:Lm0/q;

    .line 54
    .line 55
    iget-object v14, v0, Lb0/w;->j:LV0/i0;

    .line 56
    .line 57
    iget-boolean v15, v0, Lb0/w;->k:Z

    .line 58
    .line 59
    iget-object v4, v0, Lb0/w;->l:LK/p1;

    .line 60
    .line 61
    iget-object v5, v0, Lb0/w;->x:LO/D0;

    .line 62
    .line 63
    move-object/from16 v21, v3

    .line 64
    .line 65
    iget-object v3, v0, Lb0/w;->y:Lh0/q;

    .line 66
    .line 67
    move-object/from16 v18, v3

    .line 68
    .line 69
    iget-object v3, v0, Lb0/w;->H:Lp0/s;

    .line 70
    .line 71
    iget-boolean v0, v0, Lb0/w;->L:Z

    .line 72
    .line 73
    move/from16 v20, v0

    .line 74
    .line 75
    move-object/from16 v19, v3

    .line 76
    .line 77
    move-object/from16 v16, v4

    .line 78
    .line 79
    move-object/from16 v17, v5

    .line 80
    .line 81
    invoke-direct/range {v6 .. v21}, Lb0/y;-><init>(Lk0/d;Ll0/l1;Lz1/X;ZZLl0/m1;Lm0/q;LV0/i0;ZLK/p1;LO/D0;Lh0/q;Lp0/s;ZLb0/T0;)V

    .line 82
    .line 83
    .line 84
    const v0, 0x755f253e

    .line 85
    .line 86
    .line 87
    const/4 v3, 0x1

    .line 88
    invoke-static {v0, v3, v6, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    const/4 v3, 0x6

    .line 93
    invoke-interface {v2, v0, v1, v3}, Lk0/c;->a(LH0/h;Lz0/n;I)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-interface {v1}, Lz0/n;->I()V

    .line 98
    .line 99
    .line 100
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    .line 102
    return-object v0
.end method
