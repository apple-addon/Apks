.class public final Lׅ/qv0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Lׅ/bh;

.field public B:[I

.field public А:I

.field public В:[J

.field public х:Lׅ/bh;


# direct methods
.method public constructor <init>(Lׅ/yg;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v1, v0, [J

    .line 6
    .line 7
    iput-object v1, p0, Lׅ/qv0;->В:[J

    .line 8
    .line 9
    new-array v0, v0, [I

    .line 10
    .line 11
    iput-object v0, p0, Lׅ/qv0;->B:[I

    .line 12
    .line 13
    iput-object p1, p0, Lׅ/qv0;->A:Lׅ/bh;

    .line 14
    .line 15
    return-void
.end method

.method public static В(Lׅ/qv0;Z)I
    .locals 2

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lׅ/qv0;->A:Lׅ/bh;

    .line 5
    .line 6
    instance-of v1, v0, Lׅ/yg;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_1
    if-eqz p1, :cond_4

    .line 13
    .line 14
    iget-object p0, p0, Lׅ/qv0;->х:Lׅ/bh;

    .line 15
    .line 16
    if-eqz p0, :cond_2

    .line 17
    .line 18
    const/4 p0, 0x2

    .line 19
    return p0

    .line 20
    :cond_2
    if-eqz v0, :cond_6

    .line 21
    .line 22
    iget-boolean p0, v0, Lׅ/bh;->у:Z

    .line 23
    .line 24
    if-eqz p0, :cond_3

    .line 25
    .line 26
    const/4 p0, 0x6

    .line 27
    return p0

    .line 28
    :cond_3
    const/4 p0, 0x3

    .line 29
    return p0

    .line 30
    :cond_4
    if-eqz v0, :cond_5

    .line 31
    .line 32
    const/4 p0, 0x4

    .line 33
    return p0

    .line 34
    :cond_5
    iget-object p0, p0, Lׅ/qv0;->х:Lׅ/bh;

    .line 35
    .line 36
    if-eqz p0, :cond_6

    .line 37
    .line 38
    const/4 p0, 0x5

    .line 39
    return p0

    .line 40
    :cond_6
    :goto_0
    const/4 p0, 0x0

    .line 41
    return p0
.end method


# virtual methods
.method public final A()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/qv0;->A:Lׅ/bh;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/bh;->Х()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lׅ/qv0;->х:Lׅ/bh;

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    invoke-virtual {v0}, Lׅ/bh;->Х()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    :cond_1
    const/4 v0, 0x1

    .line 22
    return v0

    .line 23
    :cond_2
    const/4 v0, 0x0

    .line 24
    return v0
.end method

.method public final B(ZZ)Lׅ/bh;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/qv0;->A:Lׅ/bh;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/yg;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    if-eqz p1, :cond_4

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/qv0;->х:Lׅ/bh;

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_1
    if-eqz v0, :cond_3

    .line 16
    .line 17
    if-eqz p2, :cond_2

    .line 18
    .line 19
    iget-boolean p1, v0, Lׅ/bh;->у:Z

    .line 20
    .line 21
    if-eqz p1, :cond_3

    .line 22
    .line 23
    :cond_2
    return-object v0

    .line 24
    :cond_3
    const/4 p1, 0x0

    .line 25
    return-object p1

    .line 26
    :cond_4
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, " lowRes="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lׅ/qv0;->A:Lׅ/bh;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, " hiRes="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lׅ/qv0;->х:Lׅ/bh;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    return-object v0
.end method

.method public final А()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/qv0;->A:Lׅ/bh;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/bh;->Х()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lׅ/bh;->B:Ljava/lang/String;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, Lׅ/qv0;->х:Lׅ/bh;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Lׅ/bh;->Х()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    iget-object v0, v0, Lׅ/bh;->B:Ljava/lang/String;

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    const/4 v0, 0x0

    .line 28
    return-object v0
.end method

.method public final Х(Lׅ/bh;Z)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/qv0;->A:Lׅ/bh;

    .line 2
    .line 3
    instance-of v1, v0, Lׅ/yg;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    return v2

    .line 9
    :cond_0
    iget-object v1, p0, Lׅ/qv0;->х:Lׅ/bh;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    :cond_1
    instance-of v3, p1, Lׅ/yg;

    .line 16
    .line 17
    if-eqz v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    const/4 v3, 0x1

    .line 21
    if-eqz p2, :cond_3

    .line 22
    .line 23
    if-nez v1, :cond_4

    .line 24
    .line 25
    iput-object p1, p0, Lׅ/qv0;->х:Lׅ/bh;

    .line 26
    .line 27
    iput-object p0, p1, Lׅ/bh;->X:Lׅ/qv0;

    .line 28
    .line 29
    return v3

    .line 30
    :cond_3
    if-nez v0, :cond_4

    .line 31
    .line 32
    iput-object p1, p0, Lׅ/qv0;->A:Lׅ/bh;

    .line 33
    .line 34
    iput-object p0, p1, Lׅ/bh;->X:Lׅ/qv0;

    .line 35
    .line 36
    return v3

    .line 37
    :cond_4
    return v2
.end method

.method public final х(IJ)V
    .locals 7

    .line 1
    iget v0, p0, Lׅ/qv0;->А:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-ne v0, v2, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lׅ/qv0;->B:[I

    .line 8
    .line 9
    aget v0, v0, v1

    .line 10
    .line 11
    if-ne v0, p1, :cond_3

    .line 12
    .line 13
    iget-object p1, p0, Lׅ/qv0;->В:[J

    .line 14
    .line 15
    aget-wide v2, p1, v1

    .line 16
    .line 17
    cmp-long p1, v2, p2

    .line 18
    .line 19
    if-nez p1, :cond_3

    .line 20
    .line 21
    iput v1, p0, Lׅ/qv0;->А:I

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    :goto_0
    iget v0, p0, Lׅ/qv0;->А:I

    .line 25
    .line 26
    if-ge v1, v0, :cond_3

    .line 27
    .line 28
    iget-object v3, p0, Lׅ/qv0;->B:[I

    .line 29
    .line 30
    aget v4, v3, v1

    .line 31
    .line 32
    if-ne v4, p1, :cond_2

    .line 33
    .line 34
    iget-object v4, p0, Lׅ/qv0;->В:[J

    .line 35
    .line 36
    aget-wide v5, v4, v1

    .line 37
    .line 38
    cmp-long v4, v5, p2

    .line 39
    .line 40
    if-nez v4, :cond_2

    .line 41
    .line 42
    add-int/lit8 v4, v0, -0x1

    .line 43
    .line 44
    if-ge v1, v4, :cond_1

    .line 45
    .line 46
    add-int/lit8 v4, v1, 0x1

    .line 47
    .line 48
    sub-int/2addr v0, v1

    .line 49
    sub-int/2addr v0, v2

    .line 50
    invoke-static {v3, v4, v3, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lׅ/qv0;->В:[J

    .line 54
    .line 55
    iget v3, p0, Lׅ/qv0;->А:I

    .line 56
    .line 57
    sub-int/2addr v3, v1

    .line 58
    sub-int/2addr v3, v2

    .line 59
    invoke-static {v0, v4, v0, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 60
    .line 61
    .line 62
    iget v0, p0, Lׅ/qv0;->А:I

    .line 63
    .line 64
    sub-int/2addr v0, v2

    .line 65
    iput v0, p0, Lׅ/qv0;->А:I

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    sub-int/2addr v0, v2

    .line 69
    iput v0, p0, Lׅ/qv0;->А:I

    .line 70
    .line 71
    return-void

    .line 72
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    return-void
.end method
