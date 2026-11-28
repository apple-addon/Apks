.class public final LV3/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV3/i;


# instance fields
.field public final a:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LV3/h;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LV3/i$c;)J
    .locals 2

    .line 1
    iget-object p0, p1, LV3/i$c;->a:Ljava/io/IOException;

    .line 2
    .line 3
    :goto_0
    if-eqz p0, :cond_2

    .line 4
    .line 5
    instance-of v0, p0, Lz3/B;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    instance-of v0, p0, Ljava/io/FileNotFoundException;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    instance-of v0, p0, LF3/t;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    instance-of v0, p0, LV3/j$g;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    instance-of v0, p0, LF3/k;

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    move-object v0, p0

    .line 26
    check-cast v0, LF3/k;

    .line 27
    .line 28
    iget v0, v0, LF3/k;->a:I

    .line 29
    .line 30
    const/16 v1, 0x7d8

    .line 31
    .line 32
    if-ne v0, v1, :cond_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    :goto_1
    const-wide p0, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    return-wide p0

    .line 46
    :cond_2
    iget p0, p1, LV3/i$c;->b:I

    .line 47
    .line 48
    add-int/lit8 p0, p0, -0x1

    .line 49
    .line 50
    mul-int/lit16 p0, p0, 0x3e8

    .line 51
    .line 52
    const/16 p1, 0x1388

    .line 53
    .line 54
    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    int-to-long p0, p0

    .line 59
    return-wide p0
.end method

.method public final b(LV3/i$a;LV3/i$c;)LV3/i$b;
    .locals 2

    .line 1
    iget-object p0, p2, LV3/i$c;->a:Ljava/io/IOException;

    .line 2
    .line 3
    move-object p2, p0

    .line 4
    :goto_0
    const/4 v0, 0x0

    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    if-eq p2, v1, :cond_1

    .line 12
    .line 13
    instance-of v1, p2, Ljavax/net/ssl/SSLException;

    .line 14
    .line 15
    if-nez v1, :cond_4

    .line 16
    .line 17
    instance-of v1, p2, Ljava/net/SocketException;

    .line 18
    .line 19
    if-nez v1, :cond_4

    .line 20
    .line 21
    instance-of v1, p2, Ljava/net/UnknownHostException;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    instance-of p2, p0, LF3/w;

    .line 32
    .line 33
    if-nez p2, :cond_2

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_2
    check-cast p0, LF3/w;

    .line 37
    .line 38
    iget p0, p0, LF3/w;->c:I

    .line 39
    .line 40
    const/16 p2, 0x190

    .line 41
    .line 42
    if-eq p0, p2, :cond_4

    .line 43
    .line 44
    const/16 p2, 0x193

    .line 45
    .line 46
    if-eq p0, p2, :cond_4

    .line 47
    .line 48
    const/16 p2, 0x194

    .line 49
    .line 50
    if-eq p0, p2, :cond_4

    .line 51
    .line 52
    const/16 p2, 0x19a

    .line 53
    .line 54
    if-eq p0, p2, :cond_4

    .line 55
    .line 56
    const/16 p2, 0x1a0

    .line 57
    .line 58
    if-eq p0, p2, :cond_4

    .line 59
    .line 60
    const/16 p2, 0x1f4

    .line 61
    .line 62
    if-eq p0, p2, :cond_4

    .line 63
    .line 64
    const/16 p2, 0x1f7

    .line 65
    .line 66
    if-ne p0, p2, :cond_3

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    :goto_1
    return-object v0

    .line 70
    :cond_4
    :goto_2
    iget p0, p1, LV3/i$a;->a:I

    .line 71
    .line 72
    iget p2, p1, LV3/i$a;->b:I

    .line 73
    .line 74
    sub-int/2addr p0, p2

    .line 75
    const/4 p2, 0x1

    .line 76
    if-le p0, p2, :cond_5

    .line 77
    .line 78
    new-instance p0, LV3/i$b;

    .line 79
    .line 80
    const-wide/32 v0, 0x493e0

    .line 81
    .line 82
    .line 83
    invoke-direct {p0, p2, v0, v1}, LV3/i$b;-><init>(IJ)V

    .line 84
    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_5
    iget p0, p1, LV3/i$a;->c:I

    .line 88
    .line 89
    iget p1, p1, LV3/i$a;->d:I

    .line 90
    .line 91
    sub-int/2addr p0, p1

    .line 92
    if-le p0, p2, :cond_6

    .line 93
    .line 94
    new-instance p0, LV3/i$b;

    .line 95
    .line 96
    const-wide/32 p1, 0x2bf20

    .line 97
    .line 98
    .line 99
    const/4 v0, 0x2

    .line 100
    invoke-direct {p0, v0, p1, p2}, LV3/i$b;-><init>(IJ)V

    .line 101
    .line 102
    .line 103
    return-object p0

    .line 104
    :cond_6
    return-object v0
.end method

.method public final getMinimumLoadableRetryCount(I)I
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iget p0, p0, LV3/h;->a:I

    .line 3
    .line 4
    if-ne p0, v0, :cond_1

    .line 5
    .line 6
    const/4 p0, 0x7

    .line 7
    if-ne p1, p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x6

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x3

    .line 12
    :cond_1
    return p0
.end method
