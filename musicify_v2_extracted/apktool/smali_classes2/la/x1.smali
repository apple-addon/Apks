.class public final Lla/x1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lh1/a;


# instance fields
.field public a:F

.field public final synthetic b:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LNj/G;

.field public final synthetic d:LU/L;

.field public final synthetic e:F


# direct methods
.method public constructor <init>(LI/c;LNj/G;LU/L;F)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;",
            "LNj/G;",
            "LU/L;",
            "F)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/x1;->b:LI/c;

    .line 5
    .line 6
    iput-object p2, p0, Lla/x1;->c:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, Lla/x1;->d:LU/L;

    .line 9
    .line 10
    iput p4, p0, Lla/x1;->e:F

    .line 11
    .line 12
    invoke-virtual {p1}, LI/c;->d()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Ljava/lang/Number;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    iput p1, p0, Lla/x1;->a:F

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final F1(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO1/s;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p1, p3, Lla/x1$d;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p3

    .line 6
    check-cast p1, Lla/x1$d;

    .line 7
    .line 8
    iget p2, p1, Lla/x1$d;->c:I

    .line 9
    .line 10
    const/high16 v0, -0x80000000

    .line 11
    .line 12
    and-int v1, p2, v0

    .line 13
    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    sub-int/2addr p2, v0

    .line 17
    iput p2, p1, Lla/x1$d;->c:I

    .line 18
    .line 19
    :goto_0
    move-object v4, p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance p1, Lla/x1$d;

    .line 22
    .line 23
    check-cast p3, Lgi/c;

    .line 24
    .line 25
    invoke-direct {p1, p0, p3}, Lla/x1$d;-><init>(Lla/x1;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object p1, v4, Lla/x1$d;->a:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget p3, v4, Lla/x1$d;->c:I

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    if-eqz p3, :cond_2

    .line 37
    .line 38
    if-ne p3, v0, :cond_1

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget p1, p0, Lla/x1;->a:F

    .line 56
    .line 57
    const/4 p3, 0x0

    .line 58
    cmpl-float p1, p1, p3

    .line 59
    .line 60
    if-lez p1, :cond_3

    .line 61
    .line 62
    iput p3, p0, Lla/x1;->a:F

    .line 63
    .line 64
    new-instance v1, Ljava/lang/Float;

    .line 65
    .line 66
    invoke-direct {v1, p3}, Ljava/lang/Float;-><init>(F)V

    .line 67
    .line 68
    .line 69
    const/4 p1, 0x5

    .line 70
    const/4 v2, 0x0

    .line 71
    const v3, 0x44bb8000    # 1500.0f

    .line 72
    .line 73
    .line 74
    invoke-static {p3, v3, v2, p1}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iput v0, v4, Lla/x1$d;->c:I

    .line 79
    .line 80
    const/4 v3, 0x0

    .line 81
    const/16 v5, 0xc

    .line 82
    .line 83
    iget-object v0, p0, Lla/x1;->b:LI/c;

    .line 84
    .line 85
    invoke-static/range {v0 .. v5}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-ne p0, p2, :cond_3

    .line 90
    .line 91
    return-object p2

    .line 92
    :cond_3
    :goto_2
    new-instance p0, LO1/s;

    .line 93
    .line 94
    const-wide/16 p1, 0x0

    .line 95
    .line 96
    invoke-direct {p0, p1, p2}, LO1/s;-><init>(J)V

    .line 97
    .line 98
    .line 99
    return-object p0
.end method

.method public final V(IJ)J
    .locals 5

    .line 1
    iget p1, p0, Lla/x1;->a:F

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    cmpl-float p1, p1, v0

    .line 5
    .line 6
    if-lez p1, :cond_2

    .line 7
    .line 8
    const-wide v1, 0xffffffffL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    and-long p1, p2, v1

    .line 14
    .line 15
    long-to-int p1, p1

    .line 16
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    cmpg-float p2, p2, v0

    .line 21
    .line 22
    if-gez p2, :cond_2

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    iget p2, p0, Lla/x1;->a:F

    .line 29
    .line 30
    neg-float p3, p2

    .line 31
    cmpg-float v3, p1, p3

    .line 32
    .line 33
    if-gez v3, :cond_0

    .line 34
    .line 35
    move p1, p3

    .line 36
    :cond_0
    add-float/2addr p2, p1

    .line 37
    cmpg-float p3, p2, v0

    .line 38
    .line 39
    if-gez p3, :cond_1

    .line 40
    .line 41
    move p2, v0

    .line 42
    :cond_1
    iput p2, p0, Lla/x1;->a:F

    .line 43
    .line 44
    new-instance p3, Lla/x1$e;

    .line 45
    .line 46
    iget-object v3, p0, Lla/x1;->b:LI/c;

    .line 47
    .line 48
    const/4 v4, 0x0

    .line 49
    invoke-direct {p3, v3, p2, v4}, Lla/x1$e;-><init>(LI/c;FLkotlin/coroutines/Continuation;)V

    .line 50
    .line 51
    .line 52
    const/4 p2, 0x3

    .line 53
    iget-object p0, p0, Lla/x1;->c:LNj/G;

    .line 54
    .line 55
    invoke-static {p0, v4, v4, p3, p2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 56
    .line 57
    .line 58
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 59
    .line 60
    .line 61
    move-result p0

    .line 62
    int-to-long p2, p0

    .line 63
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    int-to-long p0, p0

    .line 68
    const/16 v0, 0x20

    .line 69
    .line 70
    shl-long/2addr p2, v0

    .line 71
    and-long/2addr p0, v1

    .line 72
    or-long/2addr p0, p2

    .line 73
    return-wide p0

    .line 74
    :cond_2
    const-wide/16 p0, 0x0

    .line 75
    .line 76
    return-wide p0
.end method

.method public final w0(IJJ)J
    .locals 7

    .line 1
    const/4 p2, 0x2

    .line 2
    iget-object p3, p0, Lla/x1;->c:LNj/G;

    .line 3
    .line 4
    const/4 v0, 0x3

    .line 5
    const/4 v1, 0x0

    .line 6
    const-wide/16 v2, 0x0

    .line 7
    .line 8
    iget-object v4, p0, Lla/x1;->b:LI/c;

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    if-ne p1, p2, :cond_0

    .line 12
    .line 13
    iget p1, p0, Lla/x1;->a:F

    .line 14
    .line 15
    cmpl-float p1, p1, v5

    .line 16
    .line 17
    if-lez p1, :cond_0

    .line 18
    .line 19
    iput v5, p0, Lla/x1;->a:F

    .line 20
    .line 21
    new-instance p0, Lla/x1$b;

    .line 22
    .line 23
    invoke-direct {p0, v4, v1}, Lla/x1$b;-><init>(LI/c;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    invoke-static {p3, v1, v1, p0, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 27
    .line 28
    .line 29
    return-wide v2

    .line 30
    :cond_0
    const-wide p1, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr p4, p1

    .line 36
    long-to-int p4, p4

    .line 37
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 38
    .line 39
    .line 40
    move-result p5

    .line 41
    cmpl-float p5, p5, v5

    .line 42
    .line 43
    if-lez p5, :cond_1

    .line 44
    .line 45
    iget-object p5, p0, Lla/x1;->d:LU/L;

    .line 46
    .line 47
    invoke-virtual {p5}, LU/L;->h()I

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-nez v6, :cond_1

    .line 52
    .line 53
    invoke-virtual {p5}, LU/L;->i()I

    .line 54
    .line 55
    .line 56
    move-result p5

    .line 57
    if-nez p5, :cond_1

    .line 58
    .line 59
    iget p5, p0, Lla/x1;->a:F

    .line 60
    .line 61
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    const v3, 0x3ecccccd    # 0.4f

    .line 66
    .line 67
    .line 68
    mul-float/2addr v2, v3

    .line 69
    add-float/2addr v2, p5

    .line 70
    iget p5, p0, Lla/x1;->e:F

    .line 71
    .line 72
    invoke-static {v2, v5, p5}, Lui/j;->g(FFF)F

    .line 73
    .line 74
    .line 75
    move-result p5

    .line 76
    iput p5, p0, Lla/x1;->a:F

    .line 77
    .line 78
    new-instance p0, Lla/x1$c;

    .line 79
    .line 80
    invoke-direct {p0, v4, p5, v1}, Lla/x1$c;-><init>(LI/c;FLkotlin/coroutines/Continuation;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p3, v1, v1, p0, v0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 84
    .line 85
    .line 86
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    int-to-long p3, p3

    .line 95
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 96
    .line 97
    .line 98
    move-result p0

    .line 99
    int-to-long v0, p0

    .line 100
    const/16 p0, 0x20

    .line 101
    .line 102
    shl-long/2addr p3, p0

    .line 103
    and-long p0, v0, p1

    .line 104
    .line 105
    or-long/2addr p0, p3

    .line 106
    return-wide p0

    .line 107
    :cond_1
    return-wide v2
.end method

.method public final z(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJ",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LO1/s;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of p1, p5, Lla/x1$a;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    move-object p1, p5

    .line 6
    check-cast p1, Lla/x1$a;

    .line 7
    .line 8
    iget p2, p1, Lla/x1$a;->c:I

    .line 9
    .line 10
    const/high16 p3, -0x80000000

    .line 11
    .line 12
    and-int p4, p2, p3

    .line 13
    .line 14
    if-eqz p4, :cond_0

    .line 15
    .line 16
    sub-int/2addr p2, p3

    .line 17
    iput p2, p1, Lla/x1$a;->c:I

    .line 18
    .line 19
    :goto_0
    move-object v4, p1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance p1, Lla/x1$a;

    .line 22
    .line 23
    check-cast p5, Lgi/c;

    .line 24
    .line 25
    invoke-direct {p1, p0, p5}, Lla/x1$a;-><init>(Lla/x1;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    iget-object p1, v4, Lla/x1$a;->a:Ljava/lang/Object;

    .line 30
    .line 31
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 32
    .line 33
    iget p3, v4, Lla/x1$a;->c:I

    .line 34
    .line 35
    const/4 p4, 0x1

    .line 36
    if-eqz p3, :cond_2

    .line 37
    .line 38
    if-ne p3, p4, :cond_1

    .line 39
    .line 40
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto :goto_2

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iget p1, p0, Lla/x1;->a:F

    .line 56
    .line 57
    const/4 p3, 0x0

    .line 58
    cmpl-float p1, p1, p3

    .line 59
    .line 60
    if-lez p1, :cond_3

    .line 61
    .line 62
    iput p3, p0, Lla/x1;->a:F

    .line 63
    .line 64
    new-instance v1, Ljava/lang/Float;

    .line 65
    .line 66
    invoke-direct {v1, p3}, Ljava/lang/Float;-><init>(F)V

    .line 67
    .line 68
    .line 69
    const/4 p1, 0x5

    .line 70
    const/4 p5, 0x0

    .line 71
    const v0, 0x44bb8000    # 1500.0f

    .line 72
    .line 73
    .line 74
    invoke-static {p3, v0, p5, p1}, LI/m;->e(FFLjava/lang/Object;I)LI/l0;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    iput p4, v4, Lla/x1$a;->c:I

    .line 79
    .line 80
    const/4 v3, 0x0

    .line 81
    const/16 v5, 0xc

    .line 82
    .line 83
    iget-object v0, p0, Lla/x1;->b:LI/c;

    .line 84
    .line 85
    invoke-static/range {v0 .. v5}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-ne p0, p2, :cond_3

    .line 90
    .line 91
    return-object p2

    .line 92
    :cond_3
    :goto_2
    new-instance p0, LO1/s;

    .line 93
    .line 94
    const-wide/16 p1, 0x0

    .line 95
    .line 96
    invoke-direct {p0, p1, p2}, LO1/s;-><init>(J)V

    .line 97
    .line 98
    .line 99
    return-object p0
.end method
