.class public final Lׅ/b40;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final INSTANCE:Lׅ/b40;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/b40;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/b40;->INSTANCE:Lׅ/b40;

    .line 7
    .line 8
    return-void
.end method

.method public static В(III[I[I[I[I[I[I[I)Z
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    if-ge v1, p1, :cond_1

    .line 4
    .line 5
    aget v2, p3, v1

    .line 6
    .line 7
    int-to-long v2, v2

    .line 8
    int-to-long v4, p0

    .line 9
    mul-long v2, v2, v4

    .line 10
    .line 11
    const/16 v4, 0x10

    .line 12
    .line 13
    shr-long/2addr v2, v4

    .line 14
    long-to-int v3, v2

    .line 15
    aget v2, p4, v1

    .line 16
    .line 17
    if-ge v3, v2, :cond_0

    .line 18
    .line 19
    move v3, v2

    .line 20
    :cond_0
    aput v3, p8, v1

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p0, 0x0

    .line 26
    :goto_1
    const/4 p3, 0x1

    .line 27
    if-ge p0, p1, :cond_6

    .line 28
    .line 29
    aget p4, p9, p0

    .line 30
    .line 31
    aget v1, p8, p4

    .line 32
    .line 33
    aget v2, p5, p4

    .line 34
    .line 35
    if-nez v2, :cond_2

    .line 36
    .line 37
    sub-int p3, p2, v1

    .line 38
    .line 39
    div-int/lit8 p3, p3, 0x2

    .line 40
    .line 41
    aget v2, p7, p4

    .line 42
    .line 43
    :goto_2
    add-int/2addr p3, v2

    .line 44
    goto :goto_3

    .line 45
    :cond_2
    aget v3, p6, p4

    .line 46
    .line 47
    if-ne v2, p3, :cond_3

    .line 48
    .line 49
    add-int/2addr v3, p1

    .line 50
    aget p3, p9, v3

    .line 51
    .line 52
    aget v2, p7, p4

    .line 53
    .line 54
    sub-int/2addr p3, v2

    .line 55
    sub-int/2addr p3, v1

    .line 56
    goto :goto_3

    .line 57
    :cond_3
    add-int p3, p1, v3

    .line 58
    .line 59
    aget p3, p9, p3

    .line 60
    .line 61
    aget v2, p8, v3

    .line 62
    .line 63
    add-int/2addr p3, v2

    .line 64
    aget v2, p7, p4

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :goto_3
    if-ltz p3, :cond_5

    .line 68
    .line 69
    add-int/2addr v1, p3

    .line 70
    if-le v1, p2, :cond_4

    .line 71
    .line 72
    goto :goto_4

    .line 73
    :cond_4
    add-int/2addr p4, p1

    .line 74
    aput p3, p9, p4

    .line 75
    .line 76
    add-int/lit8 p0, p0, 0x1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_5
    :goto_4
    return v0

    .line 80
    :cond_6
    return p3
.end method
