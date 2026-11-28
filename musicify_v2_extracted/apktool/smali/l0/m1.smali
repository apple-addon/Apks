.class public final Ll0/m1;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ll0/m1$a;,
        Ll0/m1$b;
    }
.end annotation


# instance fields
.field public final a:Lk0/e;

.field public b:Lb0/b1;

.field public final c:Ll0/o;

.field public final d:Lz0/M;

.field public final e:Lz0/C0;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Lk0/e;Lb0/b1;Ll0/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/m1;->a:Lk0/e;

    .line 5
    .line 6
    iput-object p2, p0, Ll0/m1;->b:Lb0/b1;

    .line 7
    .line 8
    iput-object p3, p0, Ll0/m1;->c:Ll0/o;

    .line 9
    .line 10
    if-eqz p3, :cond_0

    .line 11
    .line 12
    new-instance p1, LV/t;

    .line 13
    .line 14
    const/4 p2, 0x2

    .line 15
    invoke-direct {p1, p0, p2, p3}, LV/t;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    invoke-static {p1}, LC4/f;->f(Loi/a;)Lz0/M;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    iput-object p1, p0, Ll0/m1;->d:Lz0/M;

    .line 25
    .line 26
    new-instance p1, Ll0/G0;

    .line 27
    .line 28
    sget-object p2, Ll0/p1;->Start:Ll0/p1;

    .line 29
    .line 30
    invoke-direct {p1, p2, p2}, Ll0/G0;-><init>(Ll0/p1;Ll0/p1;)V

    .line 31
    .line 32
    .line 33
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Ll0/m1;->e:Lz0/C0;

    .line 38
    .line 39
    return-void
.end method

.method public static h(Ll0/m1;Ljava/lang/CharSequence;Ln0/c;ZI)V
    .locals 6

    .line 1
    and-int/lit8 v0, p4, 0x2

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move v0, v1

    .line 9
    :goto_0
    and-int/lit8 v2, p4, 0x4

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    sget-object p2, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 14
    .line 15
    :cond_1
    and-int/lit8 p4, p4, 0x8

    .line 16
    .line 17
    if-eqz p4, :cond_2

    .line 18
    .line 19
    move p3, v1

    .line 20
    :cond_2
    iget-object p4, p0, Ll0/m1;->b:Lb0/b1;

    .line 21
    .line 22
    iget-object v1, p0, Ll0/m1;->a:Lk0/e;

    .line 23
    .line 24
    iget-object v2, v1, Lk0/e;->b:Lk0/a;

    .line 25
    .line 26
    invoke-virtual {v2}, Lk0/a;->a()Ll0/n;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-virtual {v2}, Ll0/n;->b()V

    .line 31
    .line 32
    .line 33
    iget-object v2, v1, Lk0/e;->b:Lk0/a;

    .line 34
    .line 35
    if-eqz v0, :cond_3

    .line 36
    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-virtual {v2, v0}, Lk0/a;->e(Lz1/W;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    iget-wide v3, v2, Lk0/a;->d:J

    .line 42
    .line 43
    invoke-static {v3, v4}, Lz1/W;->g(J)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-static {v3, v4}, Lz1/W;->f(J)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    invoke-virtual {v2, v0, v5, p1}, Lk0/a;->c(IILjava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    invoke-static {v3, v4}, Lz1/W;->g(J)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    add-int/2addr p1, v0

    .line 63
    invoke-static {v2, p1, p1}, LRe/M;->g(Lk0/a;II)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0, v2}, Ll0/m1;->l(Lk0/a;)V

    .line 67
    .line 68
    .line 69
    invoke-static {v1, p4, p3, p2}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public static i(Ll0/m1;Ljava/lang/String;JZI)V
    .locals 5

    .line 1
    sget-object v0, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 2
    .line 3
    and-int/lit8 p5, p5, 0x8

    .line 4
    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    const/4 p4, 0x1

    .line 8
    :cond_0
    iget-object p5, p0, Ll0/m1;->b:Lb0/b1;

    .line 9
    .line 10
    iget-object v1, p0, Ll0/m1;->a:Lk0/e;

    .line 11
    .line 12
    iget-object v2, v1, Lk0/e;->b:Lk0/a;

    .line 13
    .line 14
    invoke-virtual {v2}, Lk0/a;->a()Ll0/n;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v2}, Ll0/n;->b()V

    .line 19
    .line 20
    .line 21
    iget-object v2, v1, Lk0/e;->b:Lk0/a;

    .line 22
    .line 23
    invoke-virtual {p0, p2, p3}, Ll0/m1;->e(J)J

    .line 24
    .line 25
    .line 26
    move-result-wide p2

    .line 27
    invoke-static {p2, p3}, Lz1/W;->g(J)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-static {p2, p3}, Lz1/W;->f(J)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-virtual {v2, v3, v4, p1}, Lk0/a;->c(IILjava/lang/CharSequence;)V

    .line 36
    .line 37
    .line 38
    invoke-static {p2, p3}, Lz1/W;->g(J)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    add-int/2addr p1, p2

    .line 47
    invoke-static {v2, p1, p1}, LRe/M;->g(Lk0/a;II)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v2}, Ll0/m1;->l(Lk0/a;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v1, p5, p4, v0}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, Ll0/m1;->b:Lb0/b1;

    .line 2
    .line 3
    sget-object v1, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 4
    .line 5
    iget-object p0, p0, Ll0/m1;->a:Lk0/e;

    .line 6
    .line 7
    iget-object v2, p0, Lk0/e;->b:Lk0/a;

    .line 8
    .line 9
    invoke-virtual {v2}, Lk0/a;->a()Ll0/n;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Ll0/n;->b()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lk0/e;->b:Lk0/a;

    .line 17
    .line 18
    iget-wide v3, v2, Lk0/a;->d:J

    .line 19
    .line 20
    invoke-static {v3, v4}, Lz1/W;->f(J)I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    invoke-static {v2, v3, v3}, LRe/M;->g(Lk0/a;II)V

    .line 25
    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-static {p0, v0, v2, v1}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final b(Ll0/h;Lgi/c;)Lfi/a;
    .locals 4

    .line 1
    instance-of v0, p2, Ll0/n1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Ll0/n1;

    .line 7
    .line 8
    iget v1, v0, Ll0/n1;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Ll0/n1;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ll0/n1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Ll0/n1;-><init>(Ll0/m1;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Ll0/n1;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Ll0/n1;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-eq v2, v3, :cond_1

    .line 35
    .line 36
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw p0

    .line 44
    :cond_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object p1, v0, Ll0/n1;->a:Lk0/e$a;

    .line 52
    .line 53
    iput v3, v0, Ll0/n1;->d:I

    .line 54
    .line 55
    new-instance p2, LNj/l;

    .line 56
    .line 57
    invoke-static {v0}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-direct {p2, v3, v0}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2}, LNj/l;->s()V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Ll0/m1;->a:Lk0/e;

    .line 68
    .line 69
    iget-object v0, v0, Lk0/e;->f:LB0/c;

    .line 70
    .line 71
    invoke-virtual {v0, p1}, LB0/c;->e(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    new-instance v0, Ll0/o1;

    .line 75
    .line 76
    invoke-direct {v0, p0, p1}, Ll0/o1;-><init>(Ll0/m1;Ll0/h;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, v0}, LNj/l;->u(Loi/l;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, LNj/l;->r()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-ne p0, v1, :cond_3

    .line 87
    .line 88
    return-object v1

    .line 89
    :cond_3
    :goto_1
    new-instance p0, Lai/h;

    .line 90
    .line 91
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 92
    .line 93
    .line 94
    throw p0
.end method

.method public final c()V
    .locals 7

    .line 1
    iget-object v0, p0, Ll0/m1;->b:Lb0/b1;

    .line 2
    .line 3
    sget-object v1, Ln0/c;->NeverMerge:Ln0/c;

    .line 4
    .line 5
    iget-object v2, p0, Ll0/m1;->a:Lk0/e;

    .line 6
    .line 7
    iget-object v3, v2, Lk0/e;->b:Lk0/a;

    .line 8
    .line 9
    invoke-virtual {v3}, Lk0/a;->a()Ll0/n;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Ll0/n;->b()V

    .line 14
    .line 15
    .line 16
    iget-object v3, v2, Lk0/e;->b:Lk0/a;

    .line 17
    .line 18
    iget-wide v4, v3, Lk0/a;->d:J

    .line 19
    .line 20
    invoke-static {v4, v5}, Lz1/W;->g(J)I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    iget-wide v5, v3, Lk0/a;->d:J

    .line 25
    .line 26
    invoke-static {v5, v6}, Lz1/W;->f(J)I

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    const-string v6, ""

    .line 31
    .line 32
    invoke-virtual {v3, v4, v5, v6}, Lk0/a;->c(IILjava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    iget-wide v4, v3, Lk0/a;->d:J

    .line 36
    .line 37
    invoke-static {v4, v5}, Lz1/W;->g(J)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-static {v3, v4, v4}, LRe/M;->g(Lk0/a;II)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v3}, Ll0/m1;->l(Lk0/a;)V

    .line 45
    .line 46
    .line 47
    const/4 p0, 0x1

    .line 48
    invoke-static {v2, v0, p0, v1}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final d()Lk0/b;
    .locals 1

    .line 1
    iget-object v0, p0, Ll0/m1;->d:Lz0/M;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ll0/m1$b;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p0, v0, Ll0/m1$b;->a:Lk0/b;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    iget-object p0, p0, Ll0/m1;->a:Lk0/e;

    .line 17
    .line 18
    invoke-virtual {p0}, Lk0/e;->b()Lk0/b;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method

.method public final e(J)J
    .locals 6

    .line 1
    iget-object p0, p0, Ll0/m1;->d:Lz0/M;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ll0/m1$b;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Ll0/m1$b;->b:Ll0/D0;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    :goto_0
    if-eqz p0, :cond_3

    .line 18
    .line 19
    sget v0, Lz1/W;->c:I

    .line 20
    .line 21
    const/16 v0, 0x20

    .line 22
    .line 23
    shr-long v0, p1, v0

    .line 24
    .line 25
    long-to-int v0, v0

    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {p0, v0, v1}, Ll0/D0;->a(IZ)J

    .line 28
    .line 29
    .line 30
    move-result-wide v2

    .line 31
    invoke-static {p1, p2}, Lz1/W;->d(J)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    move-wide v0, v2

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const-wide v4, 0xffffffffL

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    and-long/2addr v4, p1

    .line 45
    long-to-int v0, v4

    .line 46
    invoke-virtual {p0, v0, v1}, Ll0/D0;->a(IZ)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    :goto_1
    invoke-static {v2, v3}, Lz1/W;->g(J)I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    invoke-static {p0, v4}, Ljava/lang/Math;->min(II)I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    invoke-static {v2, v3}, Lz1/W;->f(J)I

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    invoke-static {v0, v1}, Lz1/W;->f(J)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    invoke-static {p1, p2}, Lz1/W;->h(J)Z

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    if-eqz p1, :cond_2

    .line 79
    .line 80
    invoke-static {v0, p0}, LNj/u0;->d(II)J

    .line 81
    .line 82
    .line 83
    move-result-wide p0

    .line 84
    return-wide p0

    .line 85
    :cond_2
    invoke-static {p0, v0}, LNj/u0;->d(II)J

    .line 86
    .line 87
    .line 88
    move-result-wide p0

    .line 89
    return-wide p0

    .line 90
    :cond_3
    return-wide p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Ll0/m1;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Ll0/m1;

    .line 12
    .line 13
    iget-object v1, p1, Ll0/m1;->a:Lk0/e;

    .line 14
    .line 15
    iget-object v3, p0, Ll0/m1;->a:Lk0/e;

    .line 16
    .line 17
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object p0, p0, Ll0/m1;->c:Ll0/o;

    .line 25
    .line 26
    iget-object v1, p1, Ll0/m1;->c:Ll0/o;

    .line 27
    .line 28
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    return v0
.end method

.method public final f(J)J
    .locals 1

    .line 1
    iget-object v0, p0, Ll0/m1;->d:Lz0/M;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lz0/M;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Ll0/m1$b;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, v0, Ll0/m1$b;->b:Ll0/D0;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, Ll0/m1;->e:Lz0/C0;

    .line 20
    .line 21
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Ll0/G0;

    .line 26
    .line 27
    invoke-static {p1, p2, v0, p0}, Ll0/m1$a;->a(JLl0/D0;Ll0/G0;)J

    .line 28
    .line 29
    .line 30
    move-result-wide p0

    .line 31
    return-wide p0

    .line 32
    :cond_1
    return-wide p1
.end method

.method public final g(Ljava/lang/CharSequence;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ll0/m1;->b:Lb0/b1;

    .line 2
    .line 3
    sget-object v1, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 4
    .line 5
    iget-object v2, p0, Ll0/m1;->a:Lk0/e;

    .line 6
    .line 7
    iget-object v3, v2, Lk0/e;->b:Lk0/a;

    .line 8
    .line 9
    invoke-virtual {v3}, Lk0/a;->a()Ll0/n;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v3}, Ll0/n;->b()V

    .line 14
    .line 15
    .line 16
    iget-object v3, v2, Lk0/e;->b:Lk0/a;

    .line 17
    .line 18
    iget-object v4, v3, Lk0/a;->b:Ll0/E0;

    .line 19
    .line 20
    invoke-virtual {v4}, Ll0/E0;->length()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    const-string v5, ""

    .line 25
    .line 26
    const/4 v6, 0x0

    .line 27
    invoke-virtual {v3, v6, v4, v5}, Lk0/a;->c(IILjava/lang/CharSequence;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {v3, p1}, Lk0/a;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v3}, Ll0/m1;->l(Lk0/a;)V

    .line 38
    .line 39
    .line 40
    const/4 p0, 0x1

    .line 41
    invoke-static {v2, v0, p0, v1}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Ll0/m1;->a:Lk0/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, Ll0/m1;->c:Ll0/o;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    :goto_0
    add-int/2addr v0, p0

    .line 20
    mul-int/lit8 v0, v0, 0x1f

    .line 21
    .line 22
    return v0
.end method

.method public final j(J)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ll0/m1;->e(J)J

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Ll0/m1;->k(J)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final k(J)V
    .locals 6

    .line 1
    iget-object v0, p0, Ll0/m1;->b:Lb0/b1;

    .line 2
    .line 3
    sget-object v1, Ln0/c;->MergeIfPossible:Ln0/c;

    .line 4
    .line 5
    iget-object p0, p0, Ll0/m1;->a:Lk0/e;

    .line 6
    .line 7
    iget-object v2, p0, Lk0/e;->b:Lk0/a;

    .line 8
    .line 9
    invoke-virtual {v2}, Lk0/a;->a()Ll0/n;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v2}, Ll0/n;->b()V

    .line 14
    .line 15
    .line 16
    iget-object v2, p0, Lk0/e;->b:Lk0/a;

    .line 17
    .line 18
    sget v3, Lz1/W;->c:I

    .line 19
    .line 20
    const/16 v3, 0x20

    .line 21
    .line 22
    shr-long v3, p1, v3

    .line 23
    .line 24
    long-to-int v3, v3

    .line 25
    const-wide v4, 0xffffffffL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    and-long/2addr p1, v4

    .line 31
    long-to-int p1, p1

    .line 32
    invoke-static {v2, v3, p1}, LRe/M;->g(Lk0/a;II)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x1

    .line 36
    invoke-static {p0, v0, p1, v1}, Lk0/e;->a(Lk0/e;Lb0/b1;ZLn0/c;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final l(Lk0/a;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Lk0/a;->a()Ll0/n;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v0, v0, Ll0/n;->a:LB0/c;

    .line 6
    .line 7
    iget v0, v0, LB0/c;->c:I

    .line 8
    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    iget-wide v0, p1, Lk0/a;->d:J

    .line 12
    .line 13
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    new-instance p1, Ll0/G0;

    .line 20
    .line 21
    sget-object v0, Ll0/p1;->Start:Ll0/p1;

    .line 22
    .line 23
    invoke-direct {p1, v0, v0}, Ll0/G0;-><init>(Ll0/p1;Ll0/p1;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Ll0/m1;->e:Lz0/C0;

    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "TransformedTextFieldState(textFieldState="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Ll0/m1;->a:Lk0/e;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v2, ", outputTransformation=null, outputTransformedText=null, codepointTransformation="

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Ll0/m1;->c:Ll0/o;

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v2, ", codepointTransformedText="

    .line 24
    .line 25
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v2, p0, Ll0/m1;->d:Lz0/M;

    .line 29
    .line 30
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v2, ", outputText=\""

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1}, Lk0/e;->b()Lk0/b;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v1, "\", visualText=\""

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string p0, "\")"

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    return-object p0
.end method
