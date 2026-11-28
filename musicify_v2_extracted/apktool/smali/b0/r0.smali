.class public final synthetic Lb0/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic H:Lp0/p0;

.field public final synthetic L:Z

.field public final synthetic M:Loi/l;

.field public final synthetic Q:LE1/B;

.field public final synthetic T:LO1/c;

.field public final synthetic a:LH0/h;

.field public final synthetic b:Lb0/U0;

.field public final synthetic c:Lz1/X;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Lb0/J1;

.field public final synthetic g:LE1/L;

.field public final synthetic h:LE1/Z;

.field public final synthetic j:LO0/i;

.field public final synthetic k:LO0/i;

.field public final synthetic l:LO0/i;

.field public final synthetic x:LO0/i;

.field public final synthetic y:LY/a;


# direct methods
.method public synthetic constructor <init>(LH0/h;Lb0/U0;Lz1/X;IILb0/J1;LE1/L;LE1/Z;LO0/i;LO0/i;LO0/i;LO0/i;LY/a;Lp0/p0;ZLoi/l;LE1/B;LO1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/r0;->a:LH0/h;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/r0;->b:Lb0/U0;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/r0;->c:Lz1/X;

    .line 9
    .line 10
    iput p4, p0, Lb0/r0;->d:I

    .line 11
    .line 12
    iput p5, p0, Lb0/r0;->e:I

    .line 13
    .line 14
    iput-object p6, p0, Lb0/r0;->f:Lb0/J1;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/r0;->g:LE1/L;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/r0;->h:LE1/Z;

    .line 19
    .line 20
    iput-object p9, p0, Lb0/r0;->j:LO0/i;

    .line 21
    .line 22
    iput-object p10, p0, Lb0/r0;->k:LO0/i;

    .line 23
    .line 24
    iput-object p11, p0, Lb0/r0;->l:LO0/i;

    .line 25
    .line 26
    iput-object p12, p0, Lb0/r0;->x:LO0/i;

    .line 27
    .line 28
    iput-object p13, p0, Lb0/r0;->y:LY/a;

    .line 29
    .line 30
    iput-object p14, p0, Lb0/r0;->H:Lp0/p0;

    .line 31
    .line 32
    iput-boolean p15, p0, Lb0/r0;->L:Z

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lb0/r0;->M:Loi/l;

    .line 37
    .line 38
    move-object/from16 p1, p17

    .line 39
    .line 40
    iput-object p1, p0, Lb0/r0;->Q:LE1/B;

    .line 41
    .line 42
    move-object/from16 p1, p18

    .line 43
    .line 44
    iput-object p1, p0, Lb0/r0;->T:LO1/c;

    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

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
    if-eqz v2, :cond_1

    .line 30
    .line 31
    new-instance v6, Lb0/k0;

    .line 32
    .line 33
    iget-object v7, v0, Lb0/r0;->b:Lb0/U0;

    .line 34
    .line 35
    iget-object v11, v0, Lb0/r0;->f:Lb0/J1;

    .line 36
    .line 37
    iget-object v2, v0, Lb0/r0;->H:Lp0/p0;

    .line 38
    .line 39
    iget-object v3, v0, Lb0/r0;->Q:LE1/B;

    .line 40
    .line 41
    iget-object v4, v0, Lb0/r0;->T:LO1/c;

    .line 42
    .line 43
    iget-object v8, v0, Lb0/r0;->c:Lz1/X;

    .line 44
    .line 45
    iget v9, v0, Lb0/r0;->d:I

    .line 46
    .line 47
    iget v10, v0, Lb0/r0;->e:I

    .line 48
    .line 49
    iget-object v12, v0, Lb0/r0;->g:LE1/L;

    .line 50
    .line 51
    iget-object v13, v0, Lb0/r0;->h:LE1/Z;

    .line 52
    .line 53
    iget-object v14, v0, Lb0/r0;->j:LO0/i;

    .line 54
    .line 55
    iget-object v15, v0, Lb0/r0;->k:LO0/i;

    .line 56
    .line 57
    iget-object v5, v0, Lb0/r0;->l:LO0/i;

    .line 58
    .line 59
    move-object/from16 v19, v2

    .line 60
    .line 61
    iget-object v2, v0, Lb0/r0;->x:LO0/i;

    .line 62
    .line 63
    move-object/from16 v17, v2

    .line 64
    .line 65
    iget-object v2, v0, Lb0/r0;->y:LY/a;

    .line 66
    .line 67
    move-object/from16 v18, v2

    .line 68
    .line 69
    iget-boolean v2, v0, Lb0/r0;->L:Z

    .line 70
    .line 71
    move/from16 v20, v2

    .line 72
    .line 73
    iget-object v2, v0, Lb0/r0;->M:Loi/l;

    .line 74
    .line 75
    move-object/from16 v21, v2

    .line 76
    .line 77
    move-object/from16 v22, v3

    .line 78
    .line 79
    move-object/from16 v23, v4

    .line 80
    .line 81
    move-object/from16 v16, v5

    .line 82
    .line 83
    invoke-direct/range {v6 .. v23}, Lb0/k0;-><init>(Lb0/U0;Lz1/X;IILb0/J1;LE1/L;LE1/Z;LO0/i;LO0/i;LO0/i;LO0/i;LY/a;Lp0/p0;ZLoi/l;LE1/B;LO1/c;)V

    .line 84
    .line 85
    .line 86
    const v2, -0x2a4ac0e

    .line 87
    .line 88
    .line 89
    const/4 v3, 0x1

    .line 90
    invoke-static {v2, v3, v6, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    const/4 v3, 0x6

    .line 95
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v3

    .line 99
    iget-object v0, v0, Lb0/r0;->a:LH0/h;

    .line 100
    .line 101
    invoke-virtual {v0, v2, v1, v3}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_1
    invoke-interface {v1}, Lz0/n;->I()V

    .line 106
    .line 107
    .line 108
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    .line 110
    return-object v0
.end method
