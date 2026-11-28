.class public final Lpc/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "Lb3/h;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Loi/q;

.field public final synthetic c:LO1/f;

.field public final synthetic d:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/q;LO1/f;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/a0;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lpc/a0;->b:Loi/q;

    .line 7
    .line 8
    iput-object p3, p0, Lpc/a0;->c:LO1/f;

    .line 9
    .line 10
    iput-object p4, p0, Lpc/a0;->d:Ljava/util/List;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lb3/h;

    .line 3
    .line 4
    move-object/from16 v1, p2

    .line 5
    .line 6
    check-cast v1, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result v6

    .line 12
    move-object/from16 v11, p3

    .line 13
    .line 14
    check-cast v11, Lz0/n;

    .line 15
    .line 16
    move-object/from16 v1, p4

    .line 17
    .line 18
    check-cast v1, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    and-int/lit8 v2, v1, 0x6

    .line 25
    .line 26
    if-nez v2, :cond_2

    .line 27
    .line 28
    and-int/lit8 v2, v1, 0x8

    .line 29
    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    invoke-interface {v11, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    invoke-interface {v11, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    :goto_0
    if-eqz v0, :cond_1

    .line 42
    .line 43
    const/4 v0, 0x4

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    const/4 v0, 0x2

    .line 46
    :goto_1
    or-int/2addr v0, v1

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move v0, v1

    .line 49
    :goto_2
    and-int/lit8 v1, v1, 0x30

    .line 50
    .line 51
    if-nez v1, :cond_4

    .line 52
    .line 53
    invoke-interface {v11, v6}, Lz0/n;->e(I)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_3

    .line 58
    .line 59
    const/16 v1, 0x20

    .line 60
    .line 61
    goto :goto_3

    .line 62
    :cond_3
    const/16 v1, 0x10

    .line 63
    .line 64
    :goto_3
    or-int/2addr v0, v1

    .line 65
    :cond_4
    and-int/lit16 v0, v0, 0x93

    .line 66
    .line 67
    const/16 v1, 0x92

    .line 68
    .line 69
    if-ne v0, v1, :cond_6

    .line 70
    .line 71
    invoke-interface {v11}, Lz0/n;->j()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-nez v0, :cond_5

    .line 76
    .line 77
    goto :goto_4

    .line 78
    :cond_5
    invoke-interface {v11}, Lz0/n;->I()V

    .line 79
    .line 80
    .line 81
    goto :goto_5

    .line 82
    :cond_6
    :goto_4
    iget-object v0, p0, Lpc/a0;->a:Ljava/util/List;

    .line 83
    .line 84
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    const v0, 0x6d539423

    .line 89
    .line 90
    .line 91
    invoke-interface {v11, v0}, Lz0/n;->P(I)V

    .line 92
    .line 93
    .line 94
    new-instance v2, Lpc/Z;

    .line 95
    .line 96
    iget-object v3, p0, Lpc/a0;->b:Loi/q;

    .line 97
    .line 98
    iget-object v5, p0, Lpc/a0;->c:LO1/f;

    .line 99
    .line 100
    iget-object v7, p0, Lpc/a0;->d:Ljava/util/List;

    .line 101
    .line 102
    invoke-direct/range {v2 .. v7}, Lpc/Z;-><init>(Loi/q;Ljava/lang/Object;LO1/f;ILjava/util/List;)V

    .line 103
    .line 104
    .line 105
    const p0, 0x3830db73

    .line 106
    .line 107
    .line 108
    const/4 v0, 0x1

    .line 109
    invoke-static {p0, v0, v2, v11}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 110
    .line 111
    .line 112
    move-result-object v10

    .line 113
    const/16 v12, 0xc00

    .line 114
    .line 115
    const/4 v13, 0x7

    .line 116
    const/4 v7, 0x0

    .line 117
    const/4 v8, 0x0

    .line 118
    const/4 v9, 0x0

    .line 119
    invoke-static/range {v7 .. v13}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 120
    .line 121
    .line 122
    invoke-interface {v11}, Lz0/n;->J()V

    .line 123
    .line 124
    .line 125
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0
.end method
