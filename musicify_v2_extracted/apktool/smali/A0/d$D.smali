.class public final LA0/d$D;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "D"
.end annotation


# static fields
.field public static final c:LA0/d$D;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LA0/d$D;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x2

    .line 5
    const/4 v3, 0x1

    .line 6
    invoke-direct {v0, v3, v1, v2}, LA0/d;-><init>(III)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LA0/d$D;->c:LA0/d$D;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LA0/h$a;Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
    .locals 3

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p1, p0}, LA0/h$a;->a(I)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget p2, p3, Lz0/o1;->v:I

    .line 7
    .line 8
    iget-object p5, p3, Lz0/o1;->b:[I

    .line 9
    .line 10
    invoke-virtual {p3, p2}, Lz0/o1;->r(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p3, v0, p5}, Lz0/o1;->P(I[I)I

    .line 15
    .line 16
    .line 17
    move-result p5

    .line 18
    iget-object v0, p3, Lz0/o1;->b:[I

    .line 19
    .line 20
    const/4 v1, 0x1

    .line 21
    add-int/2addr p2, v1

    .line 22
    invoke-virtual {p3, p2}, Lz0/o1;->r(I)I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    invoke-virtual {p3, p2, v0}, Lz0/o1;->g(I[I)I

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    sub-int v0, p2, p1

    .line 31
    .line 32
    invoke-static {p5, v0}, Ljava/lang/Math;->max(II)I

    .line 33
    .line 34
    .line 35
    move-result p5

    .line 36
    :goto_0
    if-ge p5, p2, :cond_2

    .line 37
    .line 38
    iget-object v0, p3, Lz0/o1;->c:[Ljava/lang/Object;

    .line 39
    .line 40
    invoke-virtual {p3, p5}, Lz0/o1;->h(I)I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    aget-object v0, v0, v2

    .line 45
    .line 46
    instance-of v2, v0, Lz0/d1;

    .line 47
    .line 48
    if-eqz v2, :cond_0

    .line 49
    .line 50
    check-cast v0, Lz0/d1;

    .line 51
    .line 52
    invoke-virtual {p4, v0}, LH0/o;->e(Lz0/d1;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_0
    instance-of v2, v0, Lz0/S0;

    .line 57
    .line 58
    if-eqz v2, :cond_1

    .line 59
    .line 60
    check-cast v0, Lz0/S0;

    .line 61
    .line 62
    invoke-virtual {v0}, Lz0/S0;->d()V

    .line 63
    .line 64
    .line 65
    :cond_1
    :goto_1
    add-int/lit8 p5, p5, 0x1

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    if-lez p1, :cond_3

    .line 69
    .line 70
    move p0, v1

    .line 71
    :cond_3
    const-string p2, "Check failed"

    .line 72
    .line 73
    if-nez p0, :cond_4

    .line 74
    .line 75
    invoke-static {p2}, Lz0/v;->a(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    iget p0, p3, Lz0/o1;->v:I

    .line 79
    .line 80
    iget-object p4, p3, Lz0/o1;->b:[I

    .line 81
    .line 82
    invoke-virtual {p3, p0}, Lz0/o1;->r(I)I

    .line 83
    .line 84
    .line 85
    move-result p5

    .line 86
    invoke-virtual {p3, p5, p4}, Lz0/o1;->P(I[I)I

    .line 87
    .line 88
    .line 89
    move-result p4

    .line 90
    iget-object p5, p3, Lz0/o1;->b:[I

    .line 91
    .line 92
    add-int/lit8 v0, p0, 0x1

    .line 93
    .line 94
    invoke-virtual {p3, v0}, Lz0/o1;->r(I)I

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    invoke-virtual {p3, v0, p5}, Lz0/o1;->g(I[I)I

    .line 99
    .line 100
    .line 101
    move-result p5

    .line 102
    sub-int/2addr p5, p1

    .line 103
    if-lt p5, p4, :cond_5

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_5
    invoke-static {p2}, Lz0/v;->a(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    :goto_2
    invoke-virtual {p3, p5, p1, p0}, Lz0/o1;->L(III)V

    .line 110
    .line 111
    .line 112
    iget p0, p3, Lz0/o1;->i:I

    .line 113
    .line 114
    if-lt p0, p4, :cond_6

    .line 115
    .line 116
    sub-int/2addr p0, p1

    .line 117
    iput p0, p3, Lz0/o1;->i:I

    .line 118
    .line 119
    :cond_6
    return-void
.end method
