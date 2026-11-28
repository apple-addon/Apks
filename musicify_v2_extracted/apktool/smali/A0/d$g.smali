.class public final LA0/d$g;
.super LA0/d;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation


# static fields
.field public static final c:LA0/d$g;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LA0/d$g;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, v3, v1, v2}, LA0/d;-><init>(III)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LA0/d$g;->c:LA0/d$g;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(LA0/h$a;Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
    .locals 5

    .line 1
    const/4 p0, 0x0

    .line 2
    invoke-virtual {p1, p0}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 3
    .line 4
    .line 5
    move-result-object p4

    .line 6
    check-cast p4, LH0/j;

    .line 7
    .line 8
    const/4 p5, 0x1

    .line 9
    invoke-virtual {p1, p5}, LA0/h$a;->b(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lz0/a;

    .line 14
    .line 15
    invoke-virtual {p3, p1}, Lz0/o1;->c(Lz0/a;)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iget v0, p3, Lz0/o1;->t:I

    .line 20
    .line 21
    if-ge v0, p1, :cond_0

    .line 22
    .line 23
    move v0, p5

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v0, p0

    .line 26
    :goto_0
    const-string v1, "Check failed"

    .line 27
    .line 28
    if-nez v0, :cond_1

    .line 29
    .line 30
    invoke-static {v1}, Lz0/v;->a(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-static {p3, p2, p1}, Lk8/V;->c(Lz0/o1;Lz0/c;I)V

    .line 34
    .line 35
    .line 36
    iget v0, p3, Lz0/o1;->t:I

    .line 37
    .line 38
    iget v2, p3, Lz0/o1;->v:I

    .line 39
    .line 40
    :goto_1
    if-ltz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {p3, v2}, Lz0/o1;->y(I)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_2

    .line 47
    .line 48
    iget-object v3, p3, Lz0/o1;->b:[I

    .line 49
    .line 50
    invoke-virtual {p3, v2, v3}, Lz0/o1;->G(I[I)I

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    goto :goto_1

    .line 55
    :cond_2
    add-int/2addr v2, p5

    .line 56
    move v3, p0

    .line 57
    :goto_2
    if-ge v2, v0, :cond_6

    .line 58
    .line 59
    invoke-virtual {p3, v0, v2}, Lz0/o1;->v(II)Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-eqz v4, :cond_4

    .line 64
    .line 65
    invoke-virtual {p3, v2}, Lz0/o1;->y(I)Z

    .line 66
    .line 67
    .line 68
    move-result v4

    .line 69
    if-eqz v4, :cond_3

    .line 70
    .line 71
    move v3, p0

    .line 72
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_4
    invoke-virtual {p3, v2}, Lz0/o1;->y(I)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    if-eqz v4, :cond_5

    .line 80
    .line 81
    move v4, p5

    .line 82
    goto :goto_3

    .line 83
    :cond_5
    invoke-virtual {p3, v2}, Lz0/o1;->F(I)I

    .line 84
    .line 85
    .line 86
    move-result v4

    .line 87
    :goto_3
    add-int/2addr v3, v4

    .line 88
    invoke-virtual {p3, v2}, Lz0/o1;->u(I)I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    add-int/2addr v2, v4

    .line 93
    goto :goto_2

    .line 94
    :cond_6
    :goto_4
    iget v0, p3, Lz0/o1;->t:I

    .line 95
    .line 96
    if-ge v0, p1, :cond_9

    .line 97
    .line 98
    invoke-virtual {p3, p1, v0}, Lz0/o1;->v(II)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-eqz v0, :cond_8

    .line 103
    .line 104
    iget v0, p3, Lz0/o1;->t:I

    .line 105
    .line 106
    iget v2, p3, Lz0/o1;->u:I

    .line 107
    .line 108
    if-ge v0, v2, :cond_7

    .line 109
    .line 110
    iget-object v2, p3, Lz0/o1;->b:[I

    .line 111
    .line 112
    invoke-virtual {p3, v0}, Lz0/o1;->r(I)I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    mul-int/lit8 v0, v0, 0x5

    .line 117
    .line 118
    add-int/2addr v0, p5

    .line 119
    aget v0, v2, v0

    .line 120
    .line 121
    const/high16 v2, 0x40000000    # 2.0f

    .line 122
    .line 123
    and-int/2addr v0, v2

    .line 124
    if-eqz v0, :cond_7

    .line 125
    .line 126
    iget v0, p3, Lz0/o1;->t:I

    .line 127
    .line 128
    invoke-virtual {p3, v0}, Lz0/o1;->E(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-interface {p2, v0}, Lz0/c;->j(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    move v3, p0

    .line 136
    :cond_7
    invoke-virtual {p3}, Lz0/o1;->R()V

    .line 137
    .line 138
    .line 139
    goto :goto_4

    .line 140
    :cond_8
    invoke-virtual {p3}, Lz0/o1;->N()I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    add-int/2addr v3, v0

    .line 145
    goto :goto_4

    .line 146
    :cond_9
    if-ne v0, p1, :cond_a

    .line 147
    .line 148
    goto :goto_5

    .line 149
    :cond_a
    invoke-static {v1}, Lz0/v;->a(Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    :goto_5
    iput v3, p4, LH0/j;->a:I

    .line 153
    .line 154
    return-void
.end method
