.class public abstract Lׅ/gz0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;
.implements Ljava/util/Iterator;


# instance fields
.field public final A:Lׅ/iz0;

.field public B:Z

.field public X:I

.field public x:I

.field public y:Z


# direct methods
.method public constructor <init>(Lׅ/iz0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lׅ/gz0;->y:Z

    .line 6
    .line 7
    iput-object p1, p0, Lׅ/gz0;->A:Lׅ/iz0;

    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    iput p1, p0, Lׅ/gz0;->x:I

    .line 11
    .line 12
    iput p1, p0, Lׅ/gz0;->X:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lׅ/gz0;->B()V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final B()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/gz0;->A:Lׅ/iz0;

    .line 2
    .line 3
    iget-object v0, v0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    :cond_0
    iget v2, p0, Lׅ/gz0;->X:I

    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    add-int/2addr v2, v3

    .line 10
    iput v2, p0, Lׅ/gz0;->X:I

    .line 11
    .line 12
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    aget-object v2, v0, v2

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    iput-boolean v3, p0, Lׅ/gz0;->B:Z

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lׅ/gz0;->B:Z

    .line 23
    .line 24
    return-void
.end method

.method public final remove()V
    .locals 11

    .line 1
    iget v0, p0, Lׅ/gz0;->x:I

    .line 2
    .line 3
    if-ltz v0, :cond_3

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/gz0;->A:Lׅ/iz0;

    .line 6
    .line 7
    iget-object v2, v1, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v3, v1, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 10
    .line 11
    iget v4, v1, Lׅ/iz0;->K:I

    .line 12
    .line 13
    add-int/lit8 v5, v0, 0x1

    .line 14
    .line 15
    :goto_0
    and-int/2addr v5, v4

    .line 16
    aget-object v6, v2, v5

    .line 17
    .line 18
    if-eqz v6, :cond_1

    .line 19
    .line 20
    invoke-virtual {v6}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    int-to-long v7, v7

    .line 25
    const-wide v9, -0x61c8864680b583ebL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    mul-long v7, v7, v9

    .line 31
    .line 32
    iget v9, v1, Lׅ/iz0;->y:I

    .line 33
    .line 34
    ushr-long/2addr v7, v9

    .line 35
    long-to-int v8, v7

    .line 36
    sub-int v7, v5, v8

    .line 37
    .line 38
    and-int/2addr v7, v4

    .line 39
    sub-int v8, v0, v8

    .line 40
    .line 41
    and-int/2addr v8, v4

    .line 42
    if-le v7, v8, :cond_0

    .line 43
    .line 44
    aput-object v6, v2, v0

    .line 45
    .line 46
    aget-object v6, v3, v5

    .line 47
    .line 48
    aput-object v6, v3, v0

    .line 49
    .line 50
    move v0, v5

    .line 51
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 v4, 0x0

    .line 55
    aput-object v4, v2, v0

    .line 56
    .line 57
    aput-object v4, v3, v0

    .line 58
    .line 59
    iget v2, v1, Lׅ/iz0;->B:I

    .line 60
    .line 61
    add-int/lit8 v2, v2, -0x1

    .line 62
    .line 63
    iput v2, v1, Lׅ/iz0;->B:I

    .line 64
    .line 65
    iget v1, p0, Lׅ/gz0;->x:I

    .line 66
    .line 67
    if-eq v0, v1, :cond_2

    .line 68
    .line 69
    iget v0, p0, Lׅ/gz0;->X:I

    .line 70
    .line 71
    add-int/lit8 v0, v0, -0x1

    .line 72
    .line 73
    iput v0, p0, Lׅ/gz0;->X:I

    .line 74
    .line 75
    :cond_2
    const/4 v0, -0x1

    .line 76
    iput v0, p0, Lׅ/gz0;->x:I

    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 80
    .line 81
    const-string v1, "next must be called before remove."

    .line 82
    .line 83
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    throw v0
.end method
