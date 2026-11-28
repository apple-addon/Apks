.class public final synthetic Lb0/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lb0/f1;

.field public final synthetic c:Lk0/e;

.field public final synthetic d:LO0/i;

.field public final synthetic e:Z

.field public final synthetic f:Lz1/X;

.field public final synthetic g:Lb0/T0;

.field public final synthetic h:LQ/k;

.field public final synthetic j:LV0/i0;

.field public final synthetic k:Ll0/o;

.field public final synthetic l:Lw0/A5;

.field public final synthetic x:LK/p1;


# direct methods
.method public synthetic constructor <init>(ZLb0/f1;Lk0/e;LO0/i;ZLz1/X;Lb0/T0;LQ/k;LV0/i0;Ll0/o;Lw0/A5;LK/p1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lb0/l;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lb0/l;->b:Lb0/f1;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/l;->c:Lk0/e;

    .line 9
    .line 10
    iput-object p4, p0, Lb0/l;->d:LO0/i;

    .line 11
    .line 12
    iput-boolean p5, p0, Lb0/l;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lb0/l;->f:Lz1/X;

    .line 15
    .line 16
    iput-object p7, p0, Lb0/l;->g:Lb0/T0;

    .line 17
    .line 18
    iput-object p8, p0, Lb0/l;->h:LQ/k;

    .line 19
    .line 20
    iput-object p9, p0, Lb0/l;->j:LV0/i0;

    .line 21
    .line 22
    iput-object p10, p0, Lb0/l;->k:Ll0/o;

    .line 23
    .line 24
    iput-object p11, p0, Lb0/l;->l:Lw0/A5;

    .line 25
    .line 26
    iput-object p12, p0, Lb0/l;->x:LK/p1;

    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v13, p1

    .line 4
    .line 5
    check-cast v13, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v2, v1, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eq v2, v3, :cond_0

    .line 20
    .line 21
    move v2, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    and-int/2addr v1, v4

    .line 25
    invoke-interface {v13, v1, v2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_2

    .line 30
    .line 31
    iget-boolean v1, v0, Lb0/l;->a:Z

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    iget-object v1, v0, Lb0/l;->b:Lb0/f1;

    .line 36
    .line 37
    iget-object v1, v1, Lb0/f1;->b:Lb0/b1;

    .line 38
    .line 39
    :goto_1
    move-object v3, v1

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    const/4 v1, 0x0

    .line 42
    goto :goto_1

    .line 43
    :goto_2
    sget-object v6, Lk0/d$c;->b:Lk0/d$c;

    .line 44
    .line 45
    iget-object v8, v0, Lb0/l;->j:LV0/i0;

    .line 46
    .line 47
    const/4 v12, 0x1

    .line 48
    const/high16 v14, 0x6000000

    .line 49
    .line 50
    iget-object v1, v0, Lb0/l;->c:Lk0/e;

    .line 51
    .line 52
    move-object v2, v1

    .line 53
    iget-object v1, v0, Lb0/l;->d:LO0/i;

    .line 54
    .line 55
    move-object v4, v2

    .line 56
    iget-boolean v2, v0, Lb0/l;->e:Z

    .line 57
    .line 58
    move-object v5, v4

    .line 59
    iget-object v4, v0, Lb0/l;->f:Lz1/X;

    .line 60
    .line 61
    move-object v7, v5

    .line 62
    iget-object v5, v0, Lb0/l;->g:Lb0/T0;

    .line 63
    .line 64
    move-object v9, v7

    .line 65
    iget-object v7, v0, Lb0/l;->h:LQ/k;

    .line 66
    .line 67
    move-object v10, v9

    .line 68
    iget-object v9, v0, Lb0/l;->k:Ll0/o;

    .line 69
    .line 70
    move-object v11, v10

    .line 71
    iget-object v10, v0, Lb0/l;->l:Lw0/A5;

    .line 72
    .line 73
    iget-object v0, v0, Lb0/l;->x:LK/p1;

    .line 74
    .line 75
    const/high16 v15, 0x180000

    .line 76
    .line 77
    const/16 v16, 0x2000

    .line 78
    .line 79
    move-object/from16 v17, v11

    .line 80
    .line 81
    move-object v11, v0

    .line 82
    move-object/from16 v0, v17

    .line 83
    .line 84
    invoke-static/range {v0 .. v16}, Lb0/J;->c(Lk0/e;LO0/i;ZLb0/b1;Lz1/X;Lb0/T0;Lk0/d;LQ/k;LV0/i0;Ll0/o;Lw0/A5;LK/p1;ZLz0/n;III)V

    .line 85
    .line 86
    .line 87
    goto :goto_3

    .line 88
    :cond_2
    invoke-interface {v13}, Lz0/n;->I()V

    .line 89
    .line 90
    .line 91
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    .line 93
    return-object v0
.end method
