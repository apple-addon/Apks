.class public final LZ2/u;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(I)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "appWidget-"

    .line 2
    .line 3
    invoke-static {p0, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final b(LZ2/i;)Z
    .locals 3

    .line 1
    iget p0, p0, LZ2/i;->a:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/high16 v1, -0x80000000

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    if-gt v1, p0, :cond_0

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    if-ge p0, v1, :cond_0

    .line 11
    .line 12
    move v2, v0

    .line 13
    :cond_0
    xor-int/lit8 p0, v2, 0x1

    .line 14
    .line 15
    return p0
.end method
