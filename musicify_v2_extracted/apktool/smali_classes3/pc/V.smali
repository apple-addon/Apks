.class public final Lpc/V;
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
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:F

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:I

.field public final synthetic e:LH0/h;

.field public final synthetic f:F


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;FLjava/util/ArrayList;ILH0/h;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/V;->a:Ljava/util/ArrayList;

    .line 5
    .line 6
    iput p2, p0, Lpc/V;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lpc/V;->c:Ljava/util/ArrayList;

    .line 9
    .line 10
    iput p4, p0, Lpc/V;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lpc/V;->e:LH0/h;

    .line 13
    .line 14
    iput p6, p0, Lpc/V;->f:F

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lb3/h;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    check-cast p3, Lz0/n;

    .line 10
    .line 11
    check-cast p4, Ljava/lang/Number;

    .line 12
    .line 13
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    and-int/lit8 p4, p2, 0x6

    .line 18
    .line 19
    if-nez p4, :cond_2

    .line 20
    .line 21
    and-int/lit8 p4, p2, 0x8

    .line 22
    .line 23
    if-nez p4, :cond_0

    .line 24
    .line 25
    invoke-interface {p3, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {p3, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    :goto_0
    if-eqz p1, :cond_1

    .line 35
    .line 36
    const/4 p1, 0x4

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/4 p1, 0x2

    .line 39
    :goto_1
    or-int/2addr p1, p2

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move p1, p2

    .line 42
    :goto_2
    and-int/lit8 p2, p2, 0x30

    .line 43
    .line 44
    if-nez p2, :cond_4

    .line 45
    .line 46
    invoke-interface {p3, v2}, Lz0/n;->e(I)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_3

    .line 51
    .line 52
    const/16 p2, 0x20

    .line 53
    .line 54
    goto :goto_3

    .line 55
    :cond_3
    const/16 p2, 0x10

    .line 56
    .line 57
    :goto_3
    or-int/2addr p1, p2

    .line 58
    :cond_4
    and-int/lit16 p1, p1, 0x93

    .line 59
    .line 60
    const/16 p2, 0x92

    .line 61
    .line 62
    if-ne p1, p2, :cond_6

    .line 63
    .line 64
    invoke-interface {p3}, Lz0/n;->j()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    if-nez p1, :cond_5

    .line 69
    .line 70
    goto :goto_4

    .line 71
    :cond_5
    invoke-interface {p3}, Lz0/n;->I()V

    .line 72
    .line 73
    .line 74
    goto :goto_5

    .line 75
    :cond_6
    :goto_4
    iget-object p1, p0, Lpc/V;->a:Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    move-object v4, p1

    .line 82
    check-cast v4, Ljava/util/List;

    .line 83
    .line 84
    const p1, -0x54b1d59e

    .line 85
    .line 86
    .line 87
    invoke-interface {p3, p1}, Lz0/n;->P(I)V

    .line 88
    .line 89
    .line 90
    new-instance v0, Lpc/U;

    .line 91
    .line 92
    iget-object v3, p0, Lpc/V;->c:Ljava/util/ArrayList;

    .line 93
    .line 94
    iget-object v6, p0, Lpc/V;->e:LH0/h;

    .line 95
    .line 96
    iget v7, p0, Lpc/V;->f:F

    .line 97
    .line 98
    iget v1, p0, Lpc/V;->b:F

    .line 99
    .line 100
    iget v5, p0, Lpc/V;->d:I

    .line 101
    .line 102
    invoke-direct/range {v0 .. v7}, Lpc/U;-><init>(FILjava/util/ArrayList;Ljava/util/List;ILH0/h;F)V

    .line 103
    .line 104
    .line 105
    const p0, -0x275d8dd0

    .line 106
    .line 107
    .line 108
    const/4 p1, 0x1

    .line 109
    invoke-static {p0, p1, v0, p3}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    const/16 v8, 0xc00

    .line 114
    .line 115
    const/4 v9, 0x7

    .line 116
    const/4 v3, 0x0

    .line 117
    const/4 v4, 0x0

    .line 118
    const/4 v5, 0x0

    .line 119
    move-object v7, p3

    .line 120
    invoke-static/range {v3 .. v9}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 121
    .line 122
    .line 123
    invoke-interface {v7}, Lz0/n;->J()V

    .line 124
    .line 125
    .line 126
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0
.end method
