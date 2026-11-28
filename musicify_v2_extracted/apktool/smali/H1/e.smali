.class public final LH1/e;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz1/X;)Z
    .locals 2

    .line 1
    iget-object p0, p0, Lz1/X;->c:Lz1/D;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lz1/D;->b:Lz1/B;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lz1/m;

    .line 10
    .line 11
    iget p0, p0, Lz1/B;->b:I

    .line 12
    .line 13
    invoke-direct {v0, p0}, Lz1/m;-><init>(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    const/4 p0, 0x0

    .line 19
    const/4 v1, 0x1

    .line 20
    if-nez v0, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    iget v0, v0, Lz1/m;->a:I

    .line 24
    .line 25
    if-ne v0, v1, :cond_2

    .line 26
    .line 27
    move p0, v1

    .line 28
    :cond_2
    :goto_1
    xor-int/2addr p0, v1

    .line 29
    return p0
.end method
