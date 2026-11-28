.class public final Lo1/L$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/H0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo1/L;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public a:Z

.field public b:J

.field public c:J

.field public final synthetic d:Lo1/L;


# direct methods
.method public constructor <init>(Lo1/L;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/L$b;->d:Lo1/L;

    .line 5
    .line 6
    const-wide v0, 0x7fffffff7fffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    iput-wide v0, p0, Lo1/L$b;->b:J

    .line 12
    .line 13
    const-wide/16 v0, 0x0

    .line 14
    .line 15
    iput-wide v0, p0, Lo1/L$b;->c:J

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final C0(Lm1/F0;F)V
    .locals 5

    .line 1
    iget-object p0, p0, Lo1/L$b;->d:Lo1/L;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/L;->y:Lo1/F0;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lo1/F0;

    .line 8
    .line 9
    invoke-direct {v0}, Lo1/F0;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lo1/L;->y:Lo1/F0;

    .line 13
    .line 14
    :cond_0
    iget-object p0, v0, Lo1/F0;->b:[Lm1/F0;

    .line 15
    .line 16
    invoke-static {p0, p1}, Lbi/n;->Y([Ljava/lang/Object;Ljava/lang/Object;)I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-gez p0, :cond_2

    .line 22
    .line 23
    iget p0, v0, Lo1/F0;->a:I

    .line 24
    .line 25
    iget-object v2, v0, Lo1/F0;->b:[Lm1/F0;

    .line 26
    .line 27
    array-length v3, v2

    .line 28
    if-ne p0, v3, :cond_1

    .line 29
    .line 30
    mul-int/lit8 v3, p0, 0x2

    .line 31
    .line 32
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    const-string v4, "copyOf(...)"

    .line 37
    .line 38
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    check-cast v2, [Lm1/F0;

    .line 42
    .line 43
    iput-object v2, v0, Lo1/F0;->b:[Lm1/F0;

    .line 44
    .line 45
    iget-object v2, v0, Lo1/F0;->c:[F

    .line 46
    .line 47
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([FI)[F

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iput-object v2, v0, Lo1/F0;->c:[F

    .line 55
    .line 56
    iget-object v2, v0, Lo1/F0;->d:[B

    .line 57
    .line 58
    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iput-object v2, v0, Lo1/F0;->d:[B

    .line 66
    .line 67
    :cond_1
    iget-object v2, v0, Lo1/F0;->b:[Lm1/F0;

    .line 68
    .line 69
    aput-object p1, v2, p0

    .line 70
    .line 71
    iget-object p1, v0, Lo1/F0;->d:[B

    .line 72
    .line 73
    const/4 v2, 0x3

    .line 74
    aput-byte v2, p1, p0

    .line 75
    .line 76
    iget-object p1, v0, Lo1/F0;->c:[F

    .line 77
    .line 78
    aput p2, p1, p0

    .line 79
    .line 80
    iget p0, v0, Lo1/F0;->a:I

    .line 81
    .line 82
    add-int/2addr p0, v1

    .line 83
    iput p0, v0, Lo1/F0;->a:I

    .line 84
    .line 85
    return-void

    .line 86
    :cond_2
    iget-object p1, v0, Lo1/F0;->c:[F

    .line 87
    .line 88
    aget v2, p1, p0

    .line 89
    .line 90
    cmpg-float v2, v2, p2

    .line 91
    .line 92
    if-nez v2, :cond_4

    .line 93
    .line 94
    iget-object p1, v0, Lo1/F0;->d:[B

    .line 95
    .line 96
    aget-byte p2, p1, p0

    .line 97
    .line 98
    const/4 v0, 0x2

    .line 99
    if-ne p2, v0, :cond_3

    .line 100
    .line 101
    const/4 p2, 0x0

    .line 102
    aput-byte p2, p1, p0

    .line 103
    .line 104
    :cond_3
    return-void

    .line 105
    :cond_4
    aput p2, p1, p0

    .line 106
    .line 107
    iget-object p1, v0, Lo1/F0;->d:[B

    .line 108
    .line 109
    aput-byte v1, p1, p0

    .line 110
    .line 111
    return-void
.end method

.method public final e1()Lm1/A;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lo1/L$b;->a:Z

    .line 3
    .line 4
    iget-object v0, p0, Lo1/L$b;->d:Lo1/L;

    .line 5
    .line 6
    invoke-virtual {v0}, Lo1/L;->e1()Lm1/A;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    iget-wide v2, p0, Lo1/L$b;->b:J

    .line 11
    .line 12
    const-wide v4, 0x7fffffff7fffffffL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    invoke-static {v2, v3, v4, v5}, LO1/j;->b(JJ)Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    const-wide/16 v2, 0x0

    .line 24
    .line 25
    invoke-interface {v1, v2, v3}, Lm1/A;->y(J)J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    invoke-static {v2, v3}, LE1/M;->s(J)J

    .line 30
    .line 31
    .line 32
    move-result-wide v2

    .line 33
    iput-wide v2, p0, Lo1/L$b;->b:J

    .line 34
    .line 35
    invoke-interface {v1}, Lm1/A;->a()J

    .line 36
    .line 37
    .line 38
    move-result-wide v2

    .line 39
    iput-wide v2, p0, Lo1/L$b;->c:J

    .line 40
    .line 41
    :cond_0
    invoke-virtual {v0}, Lo1/L;->T1()Lo1/E;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    iget-object p0, p0, Lo1/E;->j0:Lo1/J;

    .line 46
    .line 47
    invoke-virtual {p0}, Lo1/J;->b()V

    .line 48
    .line 49
    .line 50
    return-object v1
.end method

.method public final getDensity()F
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/L$b;->d:Lo1/L;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->getDensity()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final y1()F
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/L$b;->d:Lo1/L;

    .line 2
    .line 3
    invoke-interface {p0}, LO1/c;->y1()F

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
