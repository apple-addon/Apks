.class public final LR1/b$a;
.super Lx2/U$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR1/b;-><init>(Landroid/content/Context;Lz0/x;ILh1/b;Landroid/view/View;Lo1/q0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic b:LR1/s;


# direct methods
.method public constructor <init>(LR1/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR1/b$a;->b:LR1/s;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lx2/U$b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final c(Lx2/V;Ljava/util/List;)Lx2/V;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx2/V;",
            "Ljava/util/List<",
            "Lx2/U;",
            ">;)",
            "Lx2/V;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LR1/b$a;->b:LR1/s;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LR1/b;->h(Lx2/V;)Lx2/V;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final d(Lx2/U;Lx2/U$a;)Lx2/U$a;
    .locals 12

    .line 1
    iget-object p0, p0, LR1/b$a;->b:LR1/s;

    .line 2
    .line 3
    iget-object p0, p0, LR1/b;->e0:Lo1/E;

    .line 4
    .line 5
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 6
    .line 7
    iget-object p0, p0, Lo1/b0;->c:Lo1/v;

    .line 8
    .line 9
    iget-object p1, p0, Lo1/v;->z0:Lo1/I0;

    .line 10
    .line 11
    iget-boolean p1, p1, LO0/i$c;->H:Z

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const-wide/16 v0, 0x0

    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Lo1/d0;->I(J)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-static {v0, v1}, LE1/M;->s(J)J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    const/16 p1, 0x20

    .line 27
    .line 28
    shr-long v2, v0, p1

    .line 29
    .line 30
    long-to-int v2, v2

    .line 31
    const/4 v3, 0x0

    .line 32
    if-gez v2, :cond_1

    .line 33
    .line 34
    move v2, v3

    .line 35
    :cond_1
    const-wide v4, 0xffffffffL

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    and-long/2addr v0, v4

    .line 41
    long-to-int v0, v0

    .line 42
    if-gez v0, :cond_2

    .line 43
    .line 44
    move v0, v3

    .line 45
    :cond_2
    invoke-static {p0}, LGj/a;->m(Lm1/A;)Lm1/A;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v1}, Lm1/A;->a()J

    .line 50
    .line 51
    .line 52
    move-result-wide v6

    .line 53
    shr-long v8, v6, p1

    .line 54
    .line 55
    long-to-int v1, v8

    .line 56
    and-long/2addr v6, v4

    .line 57
    long-to-int v6, v6

    .line 58
    iget-wide v7, p0, Lm1/y0;->c:J

    .line 59
    .line 60
    shr-long v9, v7, p1

    .line 61
    .line 62
    long-to-int v9, v9

    .line 63
    and-long/2addr v7, v4

    .line 64
    long-to-int v7, v7

    .line 65
    int-to-float v8, v9

    .line 66
    int-to-float v7, v7

    .line 67
    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    int-to-long v8, v8

    .line 72
    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    int-to-long v10, v7

    .line 77
    shl-long v7, v8, p1

    .line 78
    .line 79
    and-long v9, v10, v4

    .line 80
    .line 81
    or-long/2addr v7, v9

    .line 82
    invoke-virtual {p0, v7, v8}, Lo1/d0;->I(J)J

    .line 83
    .line 84
    .line 85
    move-result-wide v7

    .line 86
    invoke-static {v7, v8}, LE1/M;->s(J)J

    .line 87
    .line 88
    .line 89
    move-result-wide v7

    .line 90
    shr-long p0, v7, p1

    .line 91
    .line 92
    long-to-int p0, p0

    .line 93
    sub-int/2addr v1, p0

    .line 94
    if-gez v1, :cond_3

    .line 95
    .line 96
    move v1, v3

    .line 97
    :cond_3
    and-long p0, v7, v4

    .line 98
    .line 99
    long-to-int p0, p0

    .line 100
    sub-int/2addr v6, p0

    .line 101
    if-gez v6, :cond_4

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    move v3, v6

    .line 105
    :goto_0
    if-nez v2, :cond_5

    .line 106
    .line 107
    if-nez v0, :cond_5

    .line 108
    .line 109
    if-nez v1, :cond_5

    .line 110
    .line 111
    if-nez v3, :cond_5

    .line 112
    .line 113
    :goto_1
    return-object p2

    .line 114
    :cond_5
    new-instance p0, Lx2/U$a;

    .line 115
    .line 116
    iget-object p1, p2, Lx2/U$a;->a:Ln2/b;

    .line 117
    .line 118
    invoke-static {p1, v2, v0, v1, v3}, LR1/b;->d(Ln2/b;IIII)Ln2/b;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    iget-object p2, p2, Lx2/U$a;->b:Ln2/b;

    .line 123
    .line 124
    invoke-static {p2, v2, v0, v1, v3}, LR1/b;->d(Ln2/b;IIII)Ln2/b;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    invoke-direct {p0, p1, p2}, Lx2/U$a;-><init>(Ln2/b;Ln2/b;)V

    .line 129
    .line 130
    .line 131
    return-object p0
.end method
