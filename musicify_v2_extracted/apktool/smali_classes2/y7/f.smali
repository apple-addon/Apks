.class public final Ly7/f;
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
.field public final synthetic a:LD7/n;

.field public final synthetic b:LSb/z5;

.field public final synthetic c:Z

.field public final synthetic d:LSb/B5$a;


# direct methods
.method public constructor <init>(LD7/n;LSb/z5;ZLSb/B5$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/f;->a:LD7/n;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/f;->b:LSb/z5;

    .line 7
    .line 8
    iput-boolean p3, p0, Ly7/f;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Ly7/f;->d:LSb/B5$a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v9, p1

    .line 4
    .line 5
    check-cast v9, Lz0/n;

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
    invoke-interface {v9}, Lz0/n;->j()Z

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
    invoke-interface {v9}, Lz0/n;->I()V

    .line 28
    .line 29
    .line 30
    goto :goto_3

    .line 31
    :cond_1
    :goto_0
    new-instance v2, LSb/X5;

    .line 32
    .line 33
    iget-object v1, v0, Ly7/f;->a:LD7/n;

    .line 34
    .line 35
    iget-object v3, v1, LD7/n;->c:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v8, v0, Ly7/f;->b:LSb/z5;

    .line 38
    .line 39
    iget-object v4, v8, LSb/z5;->a:Lbc/s;

    .line 40
    .line 41
    iget-boolean v10, v0, Ly7/f;->c:Z

    .line 42
    .line 43
    invoke-virtual {v4, v10}, Lbc/s;->a(Z)J

    .line 44
    .line 45
    .line 46
    move-result-wide v4

    .line 47
    iget-object v11, v0, Ly7/f;->d:LSb/B5$a;

    .line 48
    .line 49
    iget-object v6, v11, LSb/B5$a;->a:Lz1/X;

    .line 50
    .line 51
    const v7, 0x7fffffff

    .line 52
    .line 53
    .line 54
    invoke-direct/range {v2 .. v7}, LSb/X5;-><init>(Ljava/lang/String;JLz1/X;I)V

    .line 55
    .line 56
    .line 57
    iget-object v13, v1, LD7/n;->d:Ljava/lang/String;

    .line 58
    .line 59
    if-eqz v13, :cond_2

    .line 60
    .line 61
    new-instance v12, LSb/X5;

    .line 62
    .line 63
    iget-object v3, v8, LSb/z5;->b:Lbc/s;

    .line 64
    .line 65
    invoke-virtual {v3, v10}, Lbc/s;->a(Z)J

    .line 66
    .line 67
    .line 68
    move-result-wide v14

    .line 69
    iget-object v3, v11, LSb/B5$a;->b:Lz1/X;

    .line 70
    .line 71
    const v17, 0x7fffffff

    .line 72
    .line 73
    .line 74
    move-object/from16 v16, v3

    .line 75
    .line 76
    invoke-direct/range {v12 .. v17}, LSb/X5;-><init>(Ljava/lang/String;JLz1/X;I)V

    .line 77
    .line 78
    .line 79
    :goto_1
    move-object v4, v12

    .line 80
    goto :goto_2

    .line 81
    :cond_2
    const/4 v12, 0x0

    .line 82
    goto :goto_1

    .line 83
    :goto_2
    iget-object v3, v8, LSb/z5;->d:Lbc/s;

    .line 84
    .line 85
    invoke-virtual {v3, v10}, Lbc/s;->a(Z)J

    .line 86
    .line 87
    .line 88
    move-result-wide v6

    .line 89
    const/4 v10, 0x0

    .line 90
    const/16 v11, 0x23

    .line 91
    .line 92
    const/4 v3, 0x0

    .line 93
    const/4 v5, 0x0

    .line 94
    iget-object v0, v0, Ly7/f;->d:LSb/B5$a;

    .line 95
    .line 96
    move-object v8, v5

    .line 97
    iget-boolean v1, v1, LD7/n;->h:Z

    .line 98
    .line 99
    move-object/from16 v18, v2

    .line 100
    .line 101
    move-object v2, v0

    .line 102
    move-object v0, v3

    .line 103
    move-object/from16 v3, v18

    .line 104
    .line 105
    move-object/from16 v18, v8

    .line 106
    .line 107
    move v8, v1

    .line 108
    move-object/from16 v1, v18

    .line 109
    .line 110
    invoke-static/range {v0 .. v11}, LSb/W5;->e(LO0/i;LO0/i;LSb/B5;LSb/X5;LSb/X5;LSb/X5;JZLz0/n;II)V

    .line 111
    .line 112
    .line 113
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 114
    .line 115
    return-object v0
.end method
