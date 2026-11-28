.class public final Lp0/T;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(Lz1/Q;IIIJZZ)Lp0/d0;
    .locals 8

    .line 1
    new-instance v0, Lp0/d0;

    .line 2
    .line 3
    if-eqz p6, :cond_0

    .line 4
    .line 5
    const/4 p4, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance p6, Lp0/D;

    .line 8
    .line 9
    new-instance v1, Lp0/D$a;

    .line 10
    .line 11
    sget v2, Lz1/W;->c:I

    .line 12
    .line 13
    const/16 v2, 0x20

    .line 14
    .line 15
    shr-long v2, p4, v2

    .line 16
    .line 17
    long-to-int v2, v2

    .line 18
    invoke-static {p0, v2}, Lcom/apple/android/music/library3/librarypin/p;->i(Lz1/Q;I)LK1/g;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    const-wide/16 v4, 0x1

    .line 23
    .line 24
    invoke-direct {v1, v3, v2, v4, v5}, Lp0/D$a;-><init>(LK1/g;IJ)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Lp0/D$a;

    .line 28
    .line 29
    const-wide v6, 0xffffffffL

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    and-long/2addr v6, p4

    .line 35
    long-to-int v3, v6

    .line 36
    invoke-static {p0, v3}, Lcom/apple/android/music/library3/librarypin/p;->i(Lz1/Q;I)LK1/g;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    invoke-direct {v2, v6, v3, v4, v5}, Lp0/D$a;-><init>(LK1/g;IJ)V

    .line 41
    .line 42
    .line 43
    invoke-static {p4, p5}, Lz1/W;->h(J)Z

    .line 44
    .line 45
    .line 46
    move-result p4

    .line 47
    invoke-direct {p6, v1, v2, p4}, Lp0/D;-><init>(Lp0/D$a;Lp0/D$a;Z)V

    .line 48
    .line 49
    .line 50
    move-object p4, p6

    .line 51
    :goto_0
    new-instance p5, Lp0/B;

    .line 52
    .line 53
    invoke-direct {p5, p1, p2, p3, p0}, Lp0/B;-><init>(IIILz1/Q;)V

    .line 54
    .line 55
    .line 56
    invoke-direct {v0, p7, p4, p5}, Lp0/d0;-><init>(ZLp0/D;Lp0/B;)V

    .line 57
    .line 58
    .line 59
    return-object v0
.end method
