.class public LS9/k$d;
.super LS9/k$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS9/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public g:I

.field public h:I

.field public i:J

.field public j:I

.field public k:J

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:I


# direct methods
.method public constructor <init>(LX9/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0
    .param p3    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1}, LS9/k$c;-><init>(LX9/i;)V

    .line 3
    invoke-virtual {p1, p2}, LX9/i;->y(Ljava/lang/CharSequence;)I

    move-result p2

    iput p2, p0, LS9/k$d;->c:I

    const/4 p2, 0x0

    if-eqz p3, :cond_0

    .line 4
    invoke-virtual {p1, p3}, LX9/i;->y(Ljava/lang/CharSequence;)I

    move-result p3

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    iput p3, p0, LS9/k$d;->d:I

    if-eqz p4, :cond_1

    .line 5
    invoke-virtual {p1, p4}, LX9/i;->y(Ljava/lang/CharSequence;)I

    move-result p2

    :cond_1
    iput p2, p0, LS9/k$d;->e:I

    .line 6
    iput p5, p0, LS9/k$d;->f:I

    return-void
.end method

.method public synthetic constructor <init>(LX9/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILS9/k$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, LS9/k$d;-><init>(LX9/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public b(LX9/i;)I
    .locals 4

    .line 1
    invoke-static {p1}, Laa/i;->f0(LX9/i;)V

    .line 2
    .line 3
    .line 4
    iget v0, p0, LS9/k$d;->c:I

    .line 5
    .line 6
    invoke-static {p1, v0}, Laa/i;->F(LX9/i;I)V

    .line 7
    .line 8
    .line 9
    iget v0, p0, LS9/k$d;->d:I

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-static {p1, v0}, Laa/i;->H(LX9/i;I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget v0, p0, LS9/k$d;->e:I

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {p1, v0}, Laa/i;->J(LX9/i;I)V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget v0, p0, LS9/k$d;->f:I

    .line 24
    .line 25
    invoke-static {p1, v0}, Laa/i;->I(LX9/i;I)V

    .line 26
    .line 27
    .line 28
    iget v0, p0, LS9/k$d;->g:I

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    invoke-static {p1, v0}, Laa/i;->G(LX9/i;I)V

    .line 33
    .line 34
    .line 35
    :cond_2
    iget v0, p0, LS9/k$d;->h:I

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    int-to-long v0, v0

    .line 40
    iget-wide v2, p0, LS9/k$d;->i:J

    .line 41
    .line 42
    invoke-static {p1, v0, v1, v2, v3}, Laa/f;->e(LX9/i;JJ)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    invoke-static {p1, v0}, Laa/i;->C(LX9/i;I)V

    .line 47
    .line 48
    .line 49
    :cond_3
    iget v0, p0, LS9/k$d;->j:I

    .line 50
    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    int-to-long v0, v0

    .line 54
    iget-wide v2, p0, LS9/k$d;->k:J

    .line 55
    .line 56
    invoke-static {p1, v0, v1, v2, v3}, Laa/f;->e(LX9/i;JJ)I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-static {p1, v0}, Laa/i;->D(LX9/i;I)V

    .line 61
    .line 62
    .line 63
    :cond_4
    iget v0, p0, LS9/k$d;->l:I

    .line 64
    .line 65
    if-lez v0, :cond_5

    .line 66
    .line 67
    int-to-long v0, v0

    .line 68
    invoke-static {p1, v0, v1}, Laa/i;->E(LX9/i;J)V

    .line 69
    .line 70
    .line 71
    :cond_5
    iget v0, p0, LS9/k$d;->m:I

    .line 72
    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    invoke-static {p1, v0}, Laa/i;->y(LX9/i;I)V

    .line 76
    .line 77
    .line 78
    :cond_6
    iget v0, p0, LS9/k$d;->n:I

    .line 79
    .line 80
    if-eqz v0, :cond_7

    .line 81
    .line 82
    invoke-static {p1, v0}, Laa/i;->z(LX9/i;I)V

    .line 83
    .line 84
    .line 85
    :cond_7
    iget v0, p0, LS9/k$d;->o:I

    .line 86
    .line 87
    if-eqz v0, :cond_8

    .line 88
    .line 89
    invoke-static {p1, v0}, Laa/i;->B(LX9/i;I)V

    .line 90
    .line 91
    .line 92
    :cond_8
    iget v0, p0, LS9/k$d;->p:I

    .line 93
    .line 94
    if-eqz v0, :cond_9

    .line 95
    .line 96
    int-to-long v0, v0

    .line 97
    invoke-static {p1, v0, v1}, Laa/i;->A(LX9/i;J)V

    .line 98
    .line 99
    .line 100
    :cond_9
    invoke-static {p1}, Laa/i;->K(LX9/i;)I

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    return p1
.end method

.method public e(Ljava/lang/String;)LS9/k$d;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LS9/k$c;->d()LX9/i;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, LS9/k$d;->m:I

    .line 13
    .line 14
    return-object p0
.end method

.method public f(I)LS9/k$d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LS9/k$d;->n:I

    .line 5
    .line 6
    return-object p0
.end method

.method public g(I)LS9/k$d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LS9/k$d;->p:I

    .line 5
    .line 6
    return-object p0
.end method

.method public h(JLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Short;Ljava/lang/Float;Ljava/lang/Long;)LS9/k$d;
    .locals 1
    .param p3    # Ljava/lang/Long;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Long;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/Integer;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p6    # Ljava/lang/Short;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p7    # Ljava/lang/Float;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/Long;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LS9/k$c;->d()LX9/i;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, Laa/e;->P(LX9/i;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, p1, p2}, Laa/e;->y(LX9/i;J)V

    .line 12
    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    .line 17
    .line 18
    .line 19
    move-result-wide p1

    .line 20
    invoke-static {v0, p1, p2}, Laa/e;->C(LX9/i;J)V

    .line 21
    .line 22
    .line 23
    :cond_0
    if-eqz p4, :cond_1

    .line 24
    .line 25
    invoke-virtual {p4}, Ljava/lang/Long;->longValue()J

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    invoke-static {v0, p1, p2}, Laa/e;->B(LX9/i;J)V

    .line 30
    .line 31
    .line 32
    :cond_1
    if-eqz p5, :cond_2

    .line 33
    .line 34
    invoke-virtual {p5}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    int-to-long p1, p1

    .line 39
    invoke-static {v0, p1, p2}, Laa/e;->A(LX9/i;J)V

    .line 40
    .line 41
    .line 42
    :cond_2
    if-eqz p6, :cond_3

    .line 43
    .line 44
    invoke-virtual {p6}, Ljava/lang/Short;->shortValue()S

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    invoke-static {v0, p1}, Laa/e;->z(LX9/i;I)V

    .line 49
    .line 50
    .line 51
    :cond_3
    if-eqz p7, :cond_4

    .line 52
    .line 53
    invoke-virtual {p7}, Ljava/lang/Float;->floatValue()F

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-static {v0, p1}, Laa/e;->D(LX9/i;F)V

    .line 58
    .line 59
    .line 60
    :cond_4
    if-eqz p8, :cond_5

    .line 61
    .line 62
    invoke-virtual {p8}, Ljava/lang/Long;->longValue()J

    .line 63
    .line 64
    .line 65
    move-result-wide p1

    .line 66
    invoke-static {v0, p1, p2}, Laa/e;->E(LX9/i;J)V

    .line 67
    .line 68
    .line 69
    :cond_5
    invoke-static {v0}, Laa/e;->I(LX9/i;)I

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iput p1, p0, LS9/k$d;->o:I

    .line 74
    .line 75
    return-object p0
.end method

.method public i(IJ)LS9/k$d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LS9/k$d;->h:I

    .line 5
    .line 6
    iput-wide p2, p0, LS9/k$d;->i:J

    .line 7
    .line 8
    return-object p0
.end method

.method public j(IJ)LS9/k$d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LS9/k$d;->j:I

    .line 5
    .line 6
    iput-wide p2, p0, LS9/k$d;->k:J

    .line 7
    .line 8
    return-object p0
.end method

.method public k(I)LS9/k$d;
    .locals 0

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LS9/k$d;->l:I

    .line 5
    .line 6
    return-object p0
.end method

.method public l(Ljava/lang/String;)LS9/k$d;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS9/k$c;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LS9/k$c;->d()LX9/i;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, LX9/i;->y(Ljava/lang/CharSequence;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, LS9/k$d;->g:I

    .line 13
    .line 14
    return-object p0
.end method
