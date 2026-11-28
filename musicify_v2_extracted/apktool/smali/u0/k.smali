.class public final Lu0/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lh1/a;


# instance fields
.field public final a:Lu0/i;

.field public final b:Lu0/j;

.field public final c:Z


# direct methods
.method public constructor <init>(Lu0/i;Lu0/j;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lu0/k;->a:Lu0/i;

    .line 5
    .line 6
    iput-object p2, p0, Lu0/k;->b:Lu0/j;

    .line 7
    .line 8
    iput-boolean p3, p0, Lu0/k;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final F1(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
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
    instance-of v0, p3, Lu0/k$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lu0/k$a;

    .line 7
    .line 8
    iget v1, v0, Lu0/k$a;->c:I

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
    iput v1, v0, Lu0/k$a;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lu0/k$a;

    .line 21
    .line 22
    check-cast p3, Lgi/c;

    .line 23
    .line 24
    invoke-direct {v0, p0, p3}, Lu0/k$a;-><init>(Lu0/k;Lgi/c;)V

    .line 25
    .line 26
    .line 27
    :goto_0
    iget-object p3, v0, Lu0/k$a;->a:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v2, v0, Lu0/k$a;->c:I

    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    if-ne v2, v3, :cond_1

    .line 37
    .line 38
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1, p2}, LO1/s;->c(J)F

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    new-instance p2, Ljava/lang/Float;

    .line 58
    .line 59
    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 60
    .line 61
    .line 62
    iput v3, v0, Lu0/k$a;->c:I

    .line 63
    .line 64
    iget-object p0, p0, Lu0/k;->b:Lu0/j;

    .line 65
    .line 66
    invoke-virtual {p0, p2, v0}, Lu0/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    if-ne p3, v1, :cond_3

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_3
    :goto_1
    check-cast p3, Ljava/lang/Number;

    .line 74
    .line 75
    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    .line 76
    .line 77
    .line 78
    move-result p0

    .line 79
    const/4 p1, 0x0

    .line 80
    invoke-static {p1, p0}, LJi/e;->b(FF)J

    .line 81
    .line 82
    .line 83
    move-result-wide p0

    .line 84
    new-instance p2, LO1/s;

    .line 85
    .line 86
    invoke-direct {p2, p0, p1}, LO1/s;-><init>(J)V

    .line 87
    .line 88
    .line 89
    return-object p2
.end method

.method public final V(IJ)J
    .locals 4

    .line 1
    iget-boolean v0, p0, Lu0/k;->c:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    const-wide v0, 0xffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    and-long p1, p2, v0

    .line 15
    .line 16
    long-to-int p1, p1

    .line 17
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    const/4 p3, 0x0

    .line 22
    cmpg-float p2, p2, p3

    .line 23
    .line 24
    if-gez p2, :cond_1

    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p0, p0, Lu0/k;->a:Lu0/i;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lu0/i;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/lang/Number;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    int-to-long p1, p1

    .line 51
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    int-to-long v2, p0

    .line 56
    const/16 p0, 0x20

    .line 57
    .line 58
    shl-long p0, p1, p0

    .line 59
    .line 60
    and-long p2, v2, v0

    .line 61
    .line 62
    or-long/2addr p0, p2

    .line 63
    return-wide p0

    .line 64
    :cond_1
    :goto_0
    const-wide/16 p0, 0x0

    .line 65
    .line 66
    return-wide p0
.end method

.method public final w0(IJJ)J
    .locals 2

    .line 1
    iget-boolean p2, p0, Lu0/k;->c:Z

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p2, 0x1

    .line 7
    if-ne p1, p2, :cond_1

    .line 8
    .line 9
    const-wide p1, 0xffffffffL

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    and-long p3, p4, p1

    .line 15
    .line 16
    long-to-int p3, p3

    .line 17
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 18
    .line 19
    .line 20
    move-result p4

    .line 21
    const/4 p5, 0x0

    .line 22
    cmpl-float p4, p4, p5

    .line 23
    .line 24
    if-lez p4, :cond_1

    .line 25
    .line 26
    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    invoke-static {p3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 31
    .line 32
    .line 33
    move-result-object p3

    .line 34
    iget-object p0, p0, Lu0/k;->a:Lu0/i;

    .line 35
    .line 36
    invoke-virtual {p0, p3}, Lu0/i;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, Ljava/lang/Number;

    .line 41
    .line 42
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 43
    .line 44
    .line 45
    move-result p0

    .line 46
    invoke-static {p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    int-to-long p3, p3

    .line 51
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    int-to-long v0, p0

    .line 56
    const/16 p0, 0x20

    .line 57
    .line 58
    shl-long/2addr p3, p0

    .line 59
    and-long p0, v0, p1

    .line 60
    .line 61
    or-long/2addr p0, p3

    .line 62
    return-wide p0

    .line 63
    :cond_1
    :goto_0
    const-wide/16 p0, 0x0

    .line 64
    .line 65
    return-wide p0
.end method
