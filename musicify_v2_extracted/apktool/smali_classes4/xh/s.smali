.class public final Lxh/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lh1/a;


# instance fields
.field public final synthetic a:Lxh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/o<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lxh/J;

.field public final synthetic c:LO/D0;


# direct methods
.method public constructor <init>(Lxh/o;Lxh/J;LO/D0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxh/s;->a:Lxh/o;

    .line 5
    .line 6
    iput-object p2, p0, Lxh/s;->b:Lxh/J;

    .line 7
    .line 8
    iput-object p3, p0, Lxh/s;->c:LO/D0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final F1(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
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
    iget-object p3, p0, Lxh/s;->c:LO/D0;

    .line 2
    .line 3
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 4
    .line 5
    if-ne p3, v0, :cond_0

    .line 6
    .line 7
    invoke-static {p1, p2}, LO1/s;->b(J)F

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p1, p2}, LO1/s;->c(J)F

    .line 13
    .line 14
    .line 15
    move-result p3

    .line 16
    :goto_0
    iget-object v0, p0, Lxh/s;->a:Lxh/o;

    .line 17
    .line 18
    invoke-virtual {v0}, Lxh/o;->g()F

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    invoke-virtual {v0}, Lxh/o;->e()Lxh/Y;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-interface {v0}, Lxh/Y;->d()F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    const/4 v2, 0x0

    .line 31
    cmpg-float v2, p3, v2

    .line 32
    .line 33
    if-gez v2, :cond_1

    .line 34
    .line 35
    cmpl-float v0, v1, v0

    .line 36
    .line 37
    if-lez v0, :cond_1

    .line 38
    .line 39
    new-instance v0, Ljava/lang/Float;

    .line 40
    .line 41
    invoke-direct {v0, p3}, Ljava/lang/Float;-><init>(F)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Lxh/s;->b:Lxh/J;

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Lxh/J;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    const-wide/16 p1, 0x0

    .line 51
    .line 52
    :goto_1
    new-instance p0, LO1/s;

    .line 53
    .line 54
    invoke-direct {p0, p1, p2}, LO1/s;-><init>(J)V

    .line 55
    .line 56
    .line 57
    return-object p0
.end method

.method public final V(IJ)J
    .locals 6

    .line 1
    iget-object v0, p0, Lxh/s;->c:LO/D0;

    .line 2
    .line 3
    sget-object v1, LO/D0;->Horizontal:LO/D0;

    .line 4
    .line 5
    const-wide v2, 0xffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    const/16 v4, 0x20

    .line 11
    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    shr-long/2addr p2, v4

    .line 15
    long-to-int p2, p2

    .line 16
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    and-long/2addr p2, v2

    .line 22
    long-to-int p2, p2

    .line 23
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    :goto_0
    const/4 p3, 0x0

    .line 28
    cmpg-float v5, p2, p3

    .line 29
    .line 30
    if-gez v5, :cond_3

    .line 31
    .line 32
    const/4 v5, 0x1

    .line 33
    if-ne p1, v5, :cond_3

    .line 34
    .line 35
    iget-object p0, p0, Lxh/s;->a:Lxh/o;

    .line 36
    .line 37
    invoke-virtual {p0, p2}, Lxh/o;->d(F)F

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-ne v0, v1, :cond_1

    .line 42
    .line 43
    move p1, p0

    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move p1, p3

    .line 46
    :goto_1
    sget-object p2, LO/D0;->Vertical:LO/D0;

    .line 47
    .line 48
    if-ne v0, p2, :cond_2

    .line 49
    .line 50
    move p3, p0

    .line 51
    :cond_2
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    int-to-long p0, p0

    .line 56
    invoke-static {p3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    int-to-long p2, p2

    .line 61
    shl-long/2addr p0, v4

    .line 62
    and-long/2addr p2, v2

    .line 63
    or-long/2addr p0, p2

    .line 64
    return-wide p0

    .line 65
    :cond_3
    const-wide/16 p0, 0x0

    .line 66
    .line 67
    return-wide p0
.end method

.method public final w0(IJJ)J
    .locals 2

    .line 1
    const/4 p2, 0x1

    .line 2
    if-ne p1, p2, :cond_3

    .line 3
    .line 4
    iget-object p1, p0, Lxh/s;->c:LO/D0;

    .line 5
    .line 6
    sget-object p2, LO/D0;->Horizontal:LO/D0;

    .line 7
    .line 8
    const-wide v0, 0xffffffffL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    const/16 p3, 0x20

    .line 14
    .line 15
    if-ne p1, p2, :cond_0

    .line 16
    .line 17
    shr-long/2addr p4, p3

    .line 18
    long-to-int p4, p4

    .line 19
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    .line 21
    .line 22
    move-result p4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    and-long/2addr p4, v0

    .line 25
    long-to-int p4, p4

    .line 26
    invoke-static {p4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 27
    .line 28
    .line 29
    move-result p4

    .line 30
    :goto_0
    iget-object p0, p0, Lxh/s;->a:Lxh/o;

    .line 31
    .line 32
    invoke-virtual {p0, p4}, Lxh/o;->d(F)F

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    const/4 p4, 0x0

    .line 37
    if-ne p1, p2, :cond_1

    .line 38
    .line 39
    move p2, p0

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move p2, p4

    .line 42
    :goto_1
    sget-object p5, LO/D0;->Vertical:LO/D0;

    .line 43
    .line 44
    if-ne p1, p5, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move p0, p4

    .line 48
    :goto_2
    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    int-to-long p1, p1

    .line 53
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    int-to-long p4, p0

    .line 58
    shl-long p0, p1, p3

    .line 59
    .line 60
    and-long p2, p4, v0

    .line 61
    .line 62
    or-long/2addr p0, p2

    .line 63
    return-wide p0

    .line 64
    :cond_3
    const-wide/16 p0, 0x0

    .line 65
    .line 66
    return-wide p0
.end method

.method public final z(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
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
    iget-object p1, p0, Lxh/s;->c:LO/D0;

    .line 2
    .line 3
    sget-object p2, LO/D0;->Horizontal:LO/D0;

    .line 4
    .line 5
    if-ne p1, p2, :cond_0

    .line 6
    .line 7
    invoke-static {p3, p4}, LO1/s;->b(J)F

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p3, p4}, LO1/s;->c(J)F

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    :goto_0
    new-instance p2, Ljava/lang/Float;

    .line 17
    .line 18
    invoke-direct {p2, p1}, Ljava/lang/Float;-><init>(F)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lxh/s;->b:Lxh/J;

    .line 22
    .line 23
    invoke-virtual {p0, p2}, Lxh/J;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    new-instance p0, LO1/s;

    .line 27
    .line 28
    invoke-direct {p0, p3, p4}, LO1/s;-><init>(J)V

    .line 29
    .line 30
    .line 31
    return-object p0
.end method
