.class public final LUa/A;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LX0/j;

.field public final b:LX0/j;

.field public final c:LX0/j;

.field public final d:LX0/j;

.field public final e:LX0/j;


# direct methods
.method public constructor <init>(Lkotlin/Pair;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Pair<",
            "LO1/f;",
            "LO1/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, LO1/f;

    .line 9
    .line 10
    iget v0, v0, LO1/f;->a:F

    .line 11
    .line 12
    const v1, 0x3d4ccccd    # 0.05f

    .line 13
    .line 14
    .line 15
    mul-float v5, v0, v1

    .line 16
    .line 17
    new-instance v2, LX0/j;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    const/4 v4, 0x0

    .line 21
    const/4 v6, 0x0

    .line 22
    const/16 v7, 0x1a

    .line 23
    .line 24
    invoke-direct/range {v2 .. v7}, LX0/j;-><init>(IIFFI)V

    .line 25
    .line 26
    .line 27
    iput-object v2, p0, LUa/A;->a:LX0/j;

    .line 28
    .line 29
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, LO1/f;

    .line 34
    .line 35
    iget v0, v0, LO1/f;->a:F

    .line 36
    .line 37
    mul-float v5, v0, v1

    .line 38
    .line 39
    new-instance v2, LX0/j;

    .line 40
    .line 41
    const/4 v3, 0x1

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    const/16 v7, 0x1a

    .line 45
    .line 46
    invoke-direct/range {v2 .. v7}, LX0/j;-><init>(IIFFI)V

    .line 47
    .line 48
    .line 49
    iput-object v2, p0, LUa/A;->b:LX0/j;

    .line 50
    .line 51
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, LO1/f;

    .line 56
    .line 57
    iget v0, v0, LO1/f;->a:F

    .line 58
    .line 59
    mul-float v5, v0, v1

    .line 60
    .line 61
    new-instance v2, LX0/j;

    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    const/4 v4, 0x0

    .line 65
    const/4 v6, 0x0

    .line 66
    const/16 v7, 0x1a

    .line 67
    .line 68
    invoke-direct/range {v2 .. v7}, LX0/j;-><init>(IIFFI)V

    .line 69
    .line 70
    .line 71
    iput-object v2, p0, LUa/A;->c:LX0/j;

    .line 72
    .line 73
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, LO1/f;

    .line 78
    .line 79
    iget v0, v0, LO1/f;->a:F

    .line 80
    .line 81
    const v1, 0x3d23d70a    # 0.04f

    .line 82
    .line 83
    .line 84
    mul-float v5, v0, v1

    .line 85
    .line 86
    new-instance v2, LX0/j;

    .line 87
    .line 88
    const/4 v3, 0x1

    .line 89
    const/4 v4, 0x0

    .line 90
    const/4 v6, 0x0

    .line 91
    const/16 v7, 0x1a

    .line 92
    .line 93
    invoke-direct/range {v2 .. v7}, LX0/j;-><init>(IIFFI)V

    .line 94
    .line 95
    .line 96
    iput-object v2, p0, LUa/A;->d:LX0/j;

    .line 97
    .line 98
    invoke-virtual {p1}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, LO1/f;

    .line 103
    .line 104
    iget p1, p1, LO1/f;->a:F

    .line 105
    .line 106
    const v0, 0x3d75c28f    # 0.06f

    .line 107
    .line 108
    .line 109
    mul-float v4, p1, v0

    .line 110
    .line 111
    new-instance v1, LX0/j;

    .line 112
    .line 113
    const/4 v2, 0x1

    .line 114
    const/4 v3, 0x0

    .line 115
    const/4 v5, 0x0

    .line 116
    const/16 v6, 0x1a

    .line 117
    .line 118
    invoke-direct/range {v1 .. v6}, LX0/j;-><init>(IIFFI)V

    .line 119
    .line 120
    .line 121
    iput-object v1, p0, LUa/A;->e:LX0/j;

    .line 122
    .line 123
    return-void
.end method
