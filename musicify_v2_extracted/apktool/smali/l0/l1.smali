.class public final Ll0/l1;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ll0/i1;

.field public final b:Ll0/i1;

.field public final c:Lz0/C0;

.field public final d:Lz0/C0;

.field public final e:Lz0/C0;

.field public final f:Lz0/C0;

.field public final g:LY/d;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ll0/i1;

    .line 5
    .line 6
    invoke-direct {v0}, Ll0/i1;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Ll0/l1;->a:Ll0/i1;

    .line 10
    .line 11
    iput-object v0, p0, Ll0/l1;->b:Ll0/i1;

    .line 12
    .line 13
    sget-object v0, Lz0/v0;->a:Lz0/v0;

    .line 14
    .line 15
    new-instance v1, Lz0/C0;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-direct {v1, v2, v0}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 19
    .line 20
    .line 21
    iput-object v1, p0, Ll0/l1;->c:Lz0/C0;

    .line 22
    .line 23
    new-instance v1, Lz0/C0;

    .line 24
    .line 25
    invoke-direct {v1, v2, v0}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Ll0/l1;->d:Lz0/C0;

    .line 29
    .line 30
    new-instance v1, Lz0/C0;

    .line 31
    .line 32
    invoke-direct {v1, v2, v0}, Lz0/s1;-><init>(Ljava/lang/Object;Lz0/t1;)V

    .line 33
    .line 34
    .line 35
    iput-object v1, p0, Ll0/l1;->e:Lz0/C0;

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    int-to-float v0, v0

    .line 39
    new-instance v1, LO1/f;

    .line 40
    .line 41
    invoke-direct {v1, v0}, LO1/f;-><init>(F)V

    .line 42
    .line 43
    .line 44
    invoke-static {v1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Ll0/l1;->f:Lz0/C0;

    .line 49
    .line 50
    new-instance v0, LY/d;

    .line 51
    .line 52
    invoke-direct {v0}, LY/d;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Ll0/l1;->g:LY/d;

    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final a(J)J
    .locals 3

    .line 1
    invoke-virtual {p0}, Ll0/l1;->e()Lm1/A;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LU0/d;->e:LU0/d;

    .line 6
    .line 7
    if-eqz v0, :cond_3

    .line 8
    .line 9
    invoke-interface {v0}, Lm1/A;->b()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Ll0/l1;->b()Lm1/A;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-interface {p0, v0, v2}, Lm1/A;->N(Lm1/A;Z)LU0/d;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p0, 0x0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    move-object p0, v1

    .line 30
    :goto_0
    if-nez p0, :cond_2

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_2
    move-object v1, p0

    .line 34
    :cond_3
    :goto_1
    invoke-static {p1, p2, v1}, Lcom/apple/android/music/library3/N0;->e(JLU0/d;)J

    .line 35
    .line 36
    .line 37
    move-result-wide p0

    .line 38
    return-wide p0
.end method

.method public final b()Lm1/A;
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/l1;->e:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lm1/A;

    .line 8
    .line 9
    return-object p0
.end method

.method public final c()Lz1/Q;
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/l1;->b:Ll0/i1;

    .line 2
    .line 3
    invoke-virtual {p0}, Ll0/i1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lz1/Q;

    .line 8
    .line 9
    return-object p0
.end method

.method public final d(JZ)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Ll0/l1;->c()Lz1/Q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, -0x1

    .line 8
    return p0

    .line 9
    :cond_0
    if-eqz p3, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0, p1, p2}, Ll0/l1;->a(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide p1

    .line 15
    :cond_1
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library3/N0;->f(Ll0/l1;J)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    iget-object p2, v0, Lz1/Q;->b:Lz1/s;

    .line 20
    .line 21
    invoke-virtual {p2, p0, p1}, Lz1/s;->g(J)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method public final e()Lm1/A;
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/l1;->c:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lm1/A;

    .line 8
    .line 9
    return-object p0
.end method

.method public final f(J)Z
    .locals 3

    .line 1
    invoke-virtual {p0}, Ll0/l1;->c()Lz1/Q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Ll0/l1;->a(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide p1

    .line 12
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library3/N0;->f(Ll0/l1;J)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    const-wide v1, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr v1, p0

    .line 22
    long-to-int p2, v1

    .line 23
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    iget-object v1, v0, Lz1/Q;->b:Lz1/s;

    .line 28
    .line 29
    invoke-virtual {v1, p2}, Lz1/s;->e(F)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    const/16 v1, 0x20

    .line 34
    .line 35
    shr-long/2addr p0, v1

    .line 36
    long-to-int p0, p0

    .line 37
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    invoke-virtual {v0, p2}, Lz1/Q;->f(I)F

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    cmpl-float p1, p1, v1

    .line 46
    .line 47
    if-ltz p1, :cond_1

    .line 48
    .line 49
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    invoke-virtual {v0, p2}, Lz1/Q;->g(I)F

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    cmpg-float p0, p0, p1

    .line 58
    .line 59
    if-gtz p0, :cond_1

    .line 60
    .line 61
    const/4 p0, 0x1

    .line 62
    return p0

    .line 63
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 64
    return p0
.end method
