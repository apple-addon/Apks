.class public abstract Lׅ/dy0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;


# direct methods
.method public static B(IF)I
    .locals 2

    .line 1
    if-ltz p0, :cond_2

    .line 2
    .line 3
    int-to-float v0, p0

    .line 4
    div-float/2addr v0, p1

    .line 5
    float-to-double v0, v0

    .line 6
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    double-to-int p1, v0

    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    sget v0, Lׅ/up0;->В:I

    .line 17
    .line 18
    const/4 v0, 0x1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 23
    .line 24
    shr-int/lit8 v1, p1, 0x1

    .line 25
    .line 26
    or-int/2addr p1, v1

    .line 27
    shr-int/lit8 v1, p1, 0x2

    .line 28
    .line 29
    or-int/2addr p1, v1

    .line 30
    shr-int/lit8 v1, p1, 0x4

    .line 31
    .line 32
    or-int/2addr p1, v1

    .line 33
    shr-int/lit8 v1, p1, 0x8

    .line 34
    .line 35
    or-int/2addr p1, v1

    .line 36
    shr-int/lit8 v1, p1, 0x10

    .line 37
    .line 38
    or-int/2addr p1, v1

    .line 39
    add-int/2addr v0, p1

    .line 40
    :goto_0
    const/high16 p1, 0x40000000    # 2.0f

    .line 41
    .line 42
    if-gt v0, p1, :cond_1

    .line 43
    .line 44
    return v0

    .line 45
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 46
    .line 47
    const-string v0, "The required capacity is too large: "

    .line 48
    .line 49
    invoke-static {p0, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p1

    .line 57
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    const-string v0, "capacity must be >= 0: "

    .line 60
    .line 61
    invoke-static {p0, v0}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    throw p1
.end method
