.class public final Lw0/h4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lh1/a;


# instance fields
.field public final synthetic a:Lw0/n4;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LO/D0;


# direct methods
.method public constructor <init>(Lw0/n4;Loi/l;LO/D0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lw0/n4;",
            "Loi/l<",
            "-",
            "Ljava/lang/Float;",
            "Lkotlin/Unit;",
            ">;",
            "LO/D0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/h4;->a:Lw0/n4;

    .line 5
    .line 6
    iput-object p2, p0, Lw0/h4;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/h4;->c:LO/D0;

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
    iget-object p3, p0, Lw0/h4;->c:LO/D0;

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
    iget-object v0, p0, Lw0/h4;->a:Lw0/n4;

    .line 17
    .line 18
    iget-object v1, v0, Lw0/n4;->d:Lx0/v;

    .line 19
    .line 20
    invoke-virtual {v1}, Lx0/v;->g()F

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    iget-object v0, v0, Lw0/n4;->d:Lx0/v;

    .line 25
    .line 26
    invoke-virtual {v0}, Lx0/v;->e()Lx0/V;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {v0}, Lx0/V;->d()F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    const/4 v2, 0x0

    .line 35
    cmpg-float v2, p3, v2

    .line 36
    .line 37
    if-gez v2, :cond_1

    .line 38
    .line 39
    cmpl-float v0, v1, v0

    .line 40
    .line 41
    if-lez v0, :cond_1

    .line 42
    .line 43
    new-instance v0, Ljava/lang/Float;

    .line 44
    .line 45
    invoke-direct {v0, p3}, Ljava/lang/Float;-><init>(F)V

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, Lw0/h4;->b:Loi/l;

    .line 49
    .line 50
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_1
    const-wide/16 p1, 0x0

    .line 55
    .line 56
    :goto_1
    new-instance p0, LO1/s;

    .line 57
    .line 58
    invoke-direct {p0, p1, p2}, LO1/s;-><init>(J)V

    .line 59
    .line 60
    .line 61
    return-object p0
.end method

.method public final V(IJ)J
    .locals 2

    .line 1
    iget-object v0, p0, Lw0/h4;->c:LO/D0;

    .line 2
    .line 3
    sget-object v1, LO/D0;->Horizontal:LO/D0;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x20

    .line 8
    .line 9
    shr-long/2addr p2, v0

    .line 10
    :goto_0
    long-to-int p2, p2

    .line 11
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const-wide v0, 0xffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    and-long/2addr p2, v0

    .line 22
    goto :goto_0

    .line 23
    :goto_1
    const/4 p3, 0x0

    .line 24
    cmpg-float p3, p2, p3

    .line 25
    .line 26
    if-gez p3, :cond_1

    .line 27
    .line 28
    const/4 p3, 0x1

    .line 29
    if-ne p1, p3, :cond_1

    .line 30
    .line 31
    iget-object p1, p0, Lw0/h4;->a:Lw0/n4;

    .line 32
    .line 33
    iget-object p1, p1, Lw0/n4;->d:Lx0/v;

    .line 34
    .line 35
    invoke-virtual {p1, p2}, Lx0/v;->d(F)F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    invoke-virtual {p0, p1}, Lw0/h4;->a(F)J

    .line 40
    .line 41
    .line 42
    move-result-wide p0

    .line 43
    return-wide p0

    .line 44
    :cond_1
    const-wide/16 p0, 0x0

    .line 45
    .line 46
    return-wide p0
.end method

.method public final a(F)J
    .locals 4

    .line 1
    sget-object v0, LO/D0;->Horizontal:LO/D0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object p0, p0, Lw0/h4;->c:LO/D0;

    .line 5
    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    move v0, p1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v1

    .line 11
    :goto_0
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 12
    .line 13
    if-ne p0, v2, :cond_1

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move p1, v1

    .line 17
    :goto_1
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    int-to-long v0, p0

    .line 22
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    int-to-long p0, p0

    .line 27
    const/16 v2, 0x20

    .line 28
    .line 29
    shl-long/2addr v0, v2

    .line 30
    const-wide v2, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr p0, v2

    .line 36
    or-long/2addr p0, v0

    .line 37
    return-wide p0
.end method

.method public final w0(IJJ)J
    .locals 0

    .line 1
    const/4 p2, 0x1

    .line 2
    if-ne p1, p2, :cond_1

    .line 3
    .line 4
    iget-object p1, p0, Lw0/h4;->a:Lw0/n4;

    .line 5
    .line 6
    iget-object p1, p1, Lw0/n4;->d:Lx0/v;

    .line 7
    .line 8
    iget-object p2, p0, Lw0/h4;->c:LO/D0;

    .line 9
    .line 10
    sget-object p3, LO/D0;->Horizontal:LO/D0;

    .line 11
    .line 12
    if-ne p2, p3, :cond_0

    .line 13
    .line 14
    const/16 p2, 0x20

    .line 15
    .line 16
    shr-long p2, p4, p2

    .line 17
    .line 18
    :goto_0
    long-to-int p2, p2

    .line 19
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    const-wide p2, 0xffffffffL

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    and-long/2addr p2, p4

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    invoke-virtual {p1, p2}, Lx0/v;->d(F)F

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-virtual {p0, p1}, Lw0/h4;->a(F)J

    .line 36
    .line 37
    .line 38
    move-result-wide p0

    .line 39
    return-wide p0

    .line 40
    :cond_1
    const-wide/16 p0, 0x0

    .line 41
    .line 42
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
    iget-object p1, p0, Lw0/h4;->c:LO/D0;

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
    iget-object p0, p0, Lw0/h4;->b:Loi/l;

    .line 22
    .line 23
    invoke-interface {p0, p2}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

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
