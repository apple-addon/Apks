.class public final Lw0/h3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Loi/p<",
        "-",
        "Lz0/n;",
        "-",
        "Ljava/lang/Integer;",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LE1/L;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:LE1/Z;

.field public final synthetic e:LQ/k;

.field public final synthetic f:Z

.field public final synthetic g:LH0/h;

.field public final synthetic h:LH0/h;

.field public final synthetic j:LH0/h;

.field public final synthetic k:Lw0/u5;

.field public final synthetic l:LV0/f0;


# direct methods
.method public constructor <init>(LE1/L;ZZLE1/Z;LQ/k;ZLH0/h;LH0/h;LH0/h;Lw0/u5;LV0/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/h3;->a:LE1/L;

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/h3;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/h3;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lw0/h3;->d:LE1/Z;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/h3;->e:LQ/k;

    .line 13
    .line 14
    iput-boolean p6, p0, Lw0/h3;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lw0/h3;->g:LH0/h;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/h3;->h:LH0/h;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/h3;->j:LH0/h;

    .line 21
    .line 22
    iput-object p10, p0, Lw0/h3;->k:Lw0/u5;

    .line 23
    .line 24
    iput-object p11, p0, Lw0/h3;->l:LV0/f0;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, Loi/p;

    .line 6
    .line 7
    move-object/from16 v14, p2

    .line 8
    .line 9
    check-cast v14, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v1, p3

    .line 12
    .line 13
    check-cast v1, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    and-int/lit8 v3, v1, 0x6

    .line 20
    .line 21
    if-nez v3, :cond_1

    .line 22
    .line 23
    invoke-interface {v14, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    const/4 v3, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v3, 0x2

    .line 32
    :goto_0
    or-int/2addr v1, v3

    .line 33
    :cond_1
    and-int/lit8 v3, v1, 0x13

    .line 34
    .line 35
    const/16 v4, 0x12

    .line 36
    .line 37
    const/4 v5, 0x1

    .line 38
    if-eq v3, v4, :cond_2

    .line 39
    .line 40
    move v3, v5

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const/4 v3, 0x0

    .line 43
    :goto_1
    and-int/lit8 v4, v1, 0x1

    .line 44
    .line 45
    invoke-interface {v14, v4, v3}, Lz0/n;->s(IZ)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_3

    .line 50
    .line 51
    sget-object v3, Lw0/Y2;->a:Lw0/Y2;

    .line 52
    .line 53
    iget-object v4, v0, Lw0/h3;->a:LE1/L;

    .line 54
    .line 55
    iget-object v4, v4, LE1/L;->a:Lz1/c;

    .line 56
    .line 57
    iget-object v4, v4, Lz1/c;->b:Ljava/lang/String;

    .line 58
    .line 59
    new-instance v6, Lw0/g3;

    .line 60
    .line 61
    iget-object v10, v0, Lw0/h3;->k:Lw0/u5;

    .line 62
    .line 63
    iget-object v11, v0, Lw0/h3;->l:LV0/f0;

    .line 64
    .line 65
    iget-boolean v7, v0, Lw0/h3;->b:Z

    .line 66
    .line 67
    iget-boolean v8, v0, Lw0/h3;->f:Z

    .line 68
    .line 69
    iget-object v9, v0, Lw0/h3;->e:LQ/k;

    .line 70
    .line 71
    invoke-direct/range {v6 .. v11}, Lw0/g3;-><init>(ZZLQ/k;Lw0/u5;LV0/f0;)V

    .line 72
    .line 73
    .line 74
    const v11, 0x53ffaf45

    .line 75
    .line 76
    .line 77
    invoke-static {v11, v5, v6, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 78
    .line 79
    .line 80
    move-result-object v13

    .line 81
    shl-int/lit8 v1, v1, 0x3

    .line 82
    .line 83
    and-int/lit8 v15, v1, 0x70

    .line 84
    .line 85
    iget-object v5, v0, Lw0/h3;->d:LE1/Z;

    .line 86
    .line 87
    move-object v1, v3

    .line 88
    move v3, v7

    .line 89
    move v7, v8

    .line 90
    iget-object v8, v0, Lw0/h3;->g:LH0/h;

    .line 91
    .line 92
    move-object v6, v9

    .line 93
    iget-object v9, v0, Lw0/h3;->h:LH0/h;

    .line 94
    .line 95
    move-object v11, v1

    .line 96
    move-object v1, v4

    .line 97
    iget-boolean v4, v0, Lw0/h3;->c:Z

    .line 98
    .line 99
    iget-object v0, v0, Lw0/h3;->j:LH0/h;

    .line 100
    .line 101
    const/4 v12, 0x0

    .line 102
    move-object/from16 v16, v10

    .line 103
    .line 104
    move-object v10, v0

    .line 105
    move-object v0, v11

    .line 106
    move-object/from16 v11, v16

    .line 107
    .line 108
    invoke-virtual/range {v0 .. v15}, Lw0/Y2;->b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;LH0/h;LH0/h;Lw0/u5;LS/T0;LH0/h;Lz0/n;I)V

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_3
    invoke-interface {v14}, Lz0/n;->I()V

    .line 113
    .line 114
    .line 115
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object v0
.end method
