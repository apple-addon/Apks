.class public final Lqc/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
.field public final synthetic a:F

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Lmc/O$c;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmc/O$c;ZZZZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lqc/l;->a:F

    .line 5
    .line 6
    iput-boolean p6, p0, Lqc/l;->b:Z

    .line 7
    .line 8
    iput-object p2, p0, Lqc/l;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p3, p0, Lqc/l;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-object p4, p0, Lqc/l;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-boolean p7, p0, Lqc/l;->f:Z

    .line 15
    .line 16
    iput-boolean p8, p0, Lqc/l;->g:Z

    .line 17
    .line 18
    iput-object p5, p0, Lqc/l;->h:Lmc/O$c;

    .line 19
    .line 20
    iput-boolean p9, p0, Lqc/l;->j:Z

    .line 21
    .line 22
    iput-boolean p10, p0, Lqc/l;->k:Z

    .line 23
    .line 24
    iput-boolean p11, p0, Lqc/l;->l:Z

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    check-cast v4, Lz0/n;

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
    invoke-interface {v4}, Lz0/n;->j()Z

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
    invoke-interface {v4}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_1
    :goto_0
    sget v6, Lqc/s;->b:F

    .line 32
    .line 33
    int-to-float v1, v2

    .line 34
    mul-float/2addr v1, v6

    .line 35
    iget v2, v0, Lqc/l;->a:F

    .line 36
    .line 37
    sub-float/2addr v2, v1

    .line 38
    sget-object v1, LX2/s$a;->a:LX2/s$a;

    .line 39
    .line 40
    invoke-static {v1}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 41
    .line 42
    .line 43
    move-result-object v5

    .line 44
    const/4 v1, 0x0

    .line 45
    iget-boolean v3, v0, Lqc/l;->b:Z

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    int-to-float v7, v1

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    move v7, v6

    .line 52
    :goto_1
    if-eqz v3, :cond_3

    .line 53
    .line 54
    int-to-float v1, v1

    .line 55
    move v9, v1

    .line 56
    goto :goto_2

    .line 57
    :cond_3
    move v9, v6

    .line 58
    :goto_2
    const/4 v8, 0x0

    .line 59
    const/4 v10, 0x4

    .line 60
    invoke-static/range {v5 .. v10}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    new-instance v7, Lqc/k;

    .line 65
    .line 66
    iget-object v9, v0, Lqc/l;->c:Ljava/lang/String;

    .line 67
    .line 68
    iget-object v10, v0, Lqc/l;->d:Ljava/lang/String;

    .line 69
    .line 70
    iget-boolean v3, v0, Lqc/l;->k:Z

    .line 71
    .line 72
    iget-boolean v5, v0, Lqc/l;->l:Z

    .line 73
    .line 74
    iget-boolean v13, v0, Lqc/l;->b:Z

    .line 75
    .line 76
    iget-object v11, v0, Lqc/l;->e:Ljava/lang/String;

    .line 77
    .line 78
    iget-boolean v14, v0, Lqc/l;->f:Z

    .line 79
    .line 80
    iget-boolean v15, v0, Lqc/l;->g:Z

    .line 81
    .line 82
    iget-object v12, v0, Lqc/l;->h:Lmc/O$c;

    .line 83
    .line 84
    iget-boolean v0, v0, Lqc/l;->j:Z

    .line 85
    .line 86
    move/from16 v16, v0

    .line 87
    .line 88
    move v8, v2

    .line 89
    move/from16 v17, v3

    .line 90
    .line 91
    move/from16 v18, v5

    .line 92
    .line 93
    invoke-direct/range {v7 .. v18}, Lqc/k;-><init>(FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmc/O$c;ZZZZZZ)V

    .line 94
    .line 95
    .line 96
    const v0, -0x4ed78fc

    .line 97
    .line 98
    .line 99
    const/4 v2, 0x1

    .line 100
    invoke-static {v0, v2, v7, v4}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    const/16 v5, 0xc00

    .line 105
    .line 106
    const/4 v6, 0x2

    .line 107
    move-object v0, v1

    .line 108
    const/4 v1, 0x0

    .line 109
    invoke-static/range {v0 .. v6}, Lg3/y;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 110
    .line 111
    .line 112
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object v0
.end method
