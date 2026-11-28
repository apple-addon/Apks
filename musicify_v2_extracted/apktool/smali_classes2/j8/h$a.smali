.class public final Lj8/h$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj8/h;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/time/LocalDateTime;


# direct methods
.method public constructor <init>(Ljava/time/LocalDateTime;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj8/h$a;->a:Ljava/time/LocalDateTime;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LO0/i;

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    check-cast v1, Lz0/n;

    .line 8
    .line 9
    move-object/from16 v2, p3

    .line 10
    .line 11
    check-cast v2, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const-string v3, "modifier"

    .line 18
    .line 19
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    and-int/lit8 v3, v2, 0x6

    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    const/4 v5, 0x4

    .line 26
    if-nez v3, :cond_1

    .line 27
    .line 28
    invoke-interface {v1, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    move v3, v5

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move v3, v4

    .line 37
    :goto_0
    or-int/2addr v2, v3

    .line 38
    :cond_1
    and-int/lit8 v3, v2, 0x13

    .line 39
    .line 40
    const/16 v6, 0x12

    .line 41
    .line 42
    if-ne v3, v6, :cond_3

    .line 43
    .line 44
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    if-nez v3, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v1}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_1
    const/16 v3, 0xe

    .line 56
    .line 57
    and-int/2addr v2, v3

    .line 58
    invoke-static {v0, v1, v2}, Lwa/H0;->a(LO0/i;Lz0/n;I)V

    .line 59
    .line 60
    .line 61
    sget v2, Lj8/a;->b:F

    .line 62
    .line 63
    invoke-static {v0, v2}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    new-instance v6, LSb/V$a;

    .line 68
    .line 69
    const/16 v2, 0x2e

    .line 70
    .line 71
    int-to-float v7, v2

    .line 72
    new-instance v8, Lg8/a;

    .line 73
    .line 74
    const/16 v2, 0xa

    .line 75
    .line 76
    invoke-static {v2}, LO1/q;->k(I)J

    .line 77
    .line 78
    .line 79
    move-result-wide v9

    .line 80
    invoke-static {v3}, LO1/q;->k(I)J

    .line 81
    .line 82
    .line 83
    move-result-wide v13

    .line 84
    const/16 v12, 0x14

    .line 85
    .line 86
    const v11, 0x7f090041

    .line 87
    .line 88
    .line 89
    invoke-direct/range {v8 .. v14}, Lg8/a;-><init>(JIIJ)V

    .line 90
    .line 91
    .line 92
    new-instance v9, Lg8/a;

    .line 93
    .line 94
    const/16 v2, 0x1c

    .line 95
    .line 96
    invoke-static {v2}, LO1/q;->k(I)J

    .line 97
    .line 98
    .line 99
    move-result-wide v10

    .line 100
    const/16 v2, 0x1a

    .line 101
    .line 102
    invoke-static {v2}, LO1/q;->k(I)J

    .line 103
    .line 104
    .line 105
    move-result-wide v14

    .line 106
    const/16 v13, 0x14

    .line 107
    .line 108
    const v12, 0x7f09001f

    .line 109
    .line 110
    .line 111
    invoke-direct/range {v9 .. v15}, Lg8/a;-><init>(JIIJ)V

    .line 112
    .line 113
    .line 114
    const/16 v2, 0x8

    .line 115
    .line 116
    int-to-float v10, v2

    .line 117
    int-to-float v11, v5

    .line 118
    int-to-float v12, v4

    .line 119
    invoke-direct/range {v6 .. v12}, LSb/V$a;-><init>(FLg8/a;Lg8/a;FFF)V

    .line 120
    .line 121
    .line 122
    move-object/from16 v2, p0

    .line 123
    .line 124
    iget-object v2, v2, Lj8/h$a;->a:Ljava/time/LocalDateTime;

    .line 125
    .line 126
    const/4 v3, 0x0

    .line 127
    invoke-static {v0, v6, v2, v1, v3}, LSb/U;->b(LO0/i;LSb/V$a;Ljava/time/LocalDateTime;Lz0/n;I)V

    .line 128
    .line 129
    .line 130
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 131
    .line 132
    return-object v0
.end method
