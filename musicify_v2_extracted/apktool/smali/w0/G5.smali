.class public final Lw0/G5;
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

.field public final synthetic c:Z

.field public final synthetic d:LA/c;

.field public final synthetic e:LQ/k;

.field public final synthetic f:Z

.field public final synthetic g:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic h:LV0/f0;

.field public final synthetic j:Lw0/u5;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZZLA/c;LQ/k;ZLoi/p;LV0/f0;Lw0/u5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/G5;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/G5;->b:Z

    .line 7
    .line 8
    iput-boolean p3, p0, Lw0/G5;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lw0/G5;->d:LA/c;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/G5;->e:LQ/k;

    .line 13
    .line 14
    iput-boolean p6, p0, Lw0/G5;->f:Z

    .line 15
    .line 16
    iput-object p7, p0, Lw0/G5;->g:Loi/p;

    .line 17
    .line 18
    iput-object p8, p0, Lw0/G5;->h:LV0/f0;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/G5;->j:Lw0/u5;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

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
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    and-int/lit8 v4, v3, 0x6

    .line 20
    .line 21
    if-nez v4, :cond_1

    .line 22
    .line 23
    invoke-interface {v1, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_0

    .line 28
    .line 29
    const/4 v4, 0x4

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v4, 0x2

    .line 32
    :goto_0
    or-int/2addr v3, v4

    .line 33
    :cond_1
    and-int/lit8 v4, v3, 0x13

    .line 34
    .line 35
    const/16 v5, 0x12

    .line 36
    .line 37
    if-eq v4, v5, :cond_2

    .line 38
    .line 39
    const/4 v4, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v4, 0x0

    .line 42
    :goto_1
    and-int/lit8 v5, v3, 0x1

    .line 43
    .line 44
    invoke-interface {v1, v5, v4}, Lz0/n;->s(IZ)Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_3

    .line 49
    .line 50
    sget-object v4, Lw0/B5;->a:Lw0/B5;

    .line 51
    .line 52
    shl-int/lit8 v3, v3, 0x3

    .line 53
    .line 54
    and-int/lit8 v18, v3, 0x70

    .line 55
    .line 56
    iget-object v14, v0, Lw0/G5;->j:Lw0/u5;

    .line 57
    .line 58
    const/high16 v19, 0x6000000

    .line 59
    .line 60
    const/high16 v20, 0x30000

    .line 61
    .line 62
    move-object/from16 v17, v1

    .line 63
    .line 64
    iget-object v1, v0, Lw0/G5;->a:Ljava/lang/String;

    .line 65
    .line 66
    iget-boolean v3, v0, Lw0/G5;->b:Z

    .line 67
    .line 68
    move-object v5, v4

    .line 69
    iget-boolean v4, v0, Lw0/G5;->c:Z

    .line 70
    .line 71
    move-object v6, v5

    .line 72
    iget-object v5, v0, Lw0/G5;->d:LA/c;

    .line 73
    .line 74
    move-object v7, v6

    .line 75
    iget-object v6, v0, Lw0/G5;->e:LQ/k;

    .line 76
    .line 77
    move-object v8, v7

    .line 78
    iget-boolean v7, v0, Lw0/G5;->f:Z

    .line 79
    .line 80
    move-object v9, v8

    .line 81
    const/4 v8, 0x0

    .line 82
    move-object v10, v9

    .line 83
    iget-object v9, v0, Lw0/G5;->g:Loi/p;

    .line 84
    .line 85
    move-object v11, v10

    .line 86
    const/4 v10, 0x0

    .line 87
    move-object v12, v11

    .line 88
    const/4 v11, 0x0

    .line 89
    move-object v13, v12

    .line 90
    const/4 v12, 0x0

    .line 91
    iget-object v0, v0, Lw0/G5;->h:LV0/f0;

    .line 92
    .line 93
    const/4 v15, 0x0

    .line 94
    const/16 v16, 0x0

    .line 95
    .line 96
    move-object/from16 v21, v13

    .line 97
    .line 98
    move-object v13, v0

    .line 99
    move-object/from16 v0, v21

    .line 100
    .line 101
    invoke-virtual/range {v0 .. v20}, Lw0/B5;->b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LV0/f0;Lw0/u5;LS/T0;LH0/h;Lz0/n;III)V

    .line 102
    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_3
    move-object/from16 v17, v1

    .line 106
    .line 107
    invoke-interface/range {v17 .. v17}, Lz0/n;->I()V

    .line 108
    .line 109
    .line 110
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object v0
.end method
