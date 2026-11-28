.class public final Lw0/e3;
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z

.field public final synthetic c:LA/c;

.field public final synthetic d:LQ/k;

.field public final synthetic e:LH0/h;

.field public final synthetic f:Lw0/u5;

.field public final synthetic g:LV0/f0;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLA/c;LQ/k;LH0/h;Lw0/u5;LV0/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/e3;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/e3;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lw0/e3;->c:LA/c;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/e3;->d:LQ/k;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/e3;->e:LH0/h;

    .line 13
    .line 14
    iput-object p6, p0, Lw0/e3;->f:Lw0/u5;

    .line 15
    .line 16
    iput-object p7, p0, Lw0/e3;->g:LV0/f0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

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
    new-instance v4, Lw0/d3;

    .line 54
    .line 55
    iget-object v11, v0, Lw0/e3;->f:Lw0/u5;

    .line 56
    .line 57
    iget-object v6, v0, Lw0/e3;->g:LV0/f0;

    .line 58
    .line 59
    move-object v7, v3

    .line 60
    iget-boolean v3, v0, Lw0/e3;->b:Z

    .line 61
    .line 62
    iget-object v8, v0, Lw0/e3;->d:LQ/k;

    .line 63
    .line 64
    invoke-direct {v4, v3, v8, v11, v6}, Lw0/d3;-><init>(ZLQ/k;Lw0/u5;LV0/f0;)V

    .line 65
    .line 66
    .line 67
    const v6, -0x27281f48

    .line 68
    .line 69
    .line 70
    invoke-static {v6, v5, v4, v14}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 71
    .line 72
    .line 73
    move-result-object v13

    .line 74
    shl-int/lit8 v1, v1, 0x3

    .line 75
    .line 76
    and-int/lit8 v15, v1, 0x70

    .line 77
    .line 78
    move-object v6, v8

    .line 79
    const/4 v8, 0x0

    .line 80
    iget-object v9, v0, Lw0/e3;->e:LH0/h;

    .line 81
    .line 82
    iget-object v1, v0, Lw0/e3;->a:Ljava/lang/String;

    .line 83
    .line 84
    const/4 v4, 0x0

    .line 85
    iget-object v5, v0, Lw0/e3;->c:LA/c;

    .line 86
    .line 87
    move-object v0, v7

    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v10, 0x0

    .line 90
    const/4 v12, 0x0

    .line 91
    invoke-virtual/range {v0 .. v15}, Lw0/Y2;->b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;LH0/h;LH0/h;Lw0/u5;LS/T0;LH0/h;Lz0/n;I)V

    .line 92
    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_3
    invoke-interface {v14}, Lz0/n;->I()V

    .line 96
    .line 97
    .line 98
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object v0
.end method
