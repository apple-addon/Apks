.class public Lׅ/oy;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;
.implements Ljava/io/Serializable;


# instance fields
.field public A:I

.field public B:[Ljava/lang/Object;

.field public final X:Z

.field public x:Lׅ/my;


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x1

    const/16 v1, 0x10

    .line 1
    invoke-direct {p0, v1, v0}, Lׅ/oy;-><init>(IZ)V

    return-void
.end method

.method public constructor <init>(IZ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p2, p0, Lׅ/oy;->X:Z

    .line 4
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;)V
    .locals 2

    const/4 v0, 0x1

    const/16 v1, 0x10

    .line 8
    invoke-direct {p0, v0, v1, p1}, Lׅ/oy;-><init>(ZILjava/lang/Class;)V

    return-void
.end method

.method public constructor <init>(ZILjava/lang/Class;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-boolean p1, p0, Lׅ/oy;->X:Z

    .line 7
    invoke-static {p3, p2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Ljava/lang/Object;

    iput-object p1, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;Z)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, Lׅ/oy;->A:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    sub-int/2addr v1, v2

    .line 7
    if-nez p2, :cond_2

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    :goto_0
    if-ltz v1, :cond_4

    .line 13
    .line 14
    add-int/lit8 p2, v1, -0x1

    .line 15
    .line 16
    aget-object v1, v0, v1

    .line 17
    .line 18
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    goto :goto_2

    .line 25
    :cond_1
    move v1, p2

    .line 26
    goto :goto_0

    .line 27
    :cond_2
    :goto_1
    if-ltz v1, :cond_4

    .line 28
    .line 29
    add-int/lit8 p2, v1, -0x1

    .line 30
    .line 31
    aget-object v1, v0, v1

    .line 32
    .line 33
    if-ne v1, p1, :cond_3

    .line 34
    .line 35
    :goto_2
    return v2

    .line 36
    :cond_3
    move v1, p2

    .line 37
    goto :goto_1

    .line 38
    :cond_4
    const/4 p1, 0x0

    .line 39
    return p1
.end method

.method public final B(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, Lׅ/oy;->A:I

    .line 4
    .line 5
    array-length v2, v0

    .line 6
    if-ne v1, v2, :cond_0

    .line 7
    .line 8
    int-to-float v0, v1

    .line 9
    const/high16 v1, 0x3fe00000    # 1.75f

    .line 10
    .line 11
    mul-float v0, v0, v1

    .line 12
    .line 13
    float-to-int v0, v0

    .line 14
    const/16 v1, 0x8

    .line 15
    .line 16
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p0, v0}, Lׅ/oy;->x(I)[Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    iget v1, p0, Lׅ/oy;->A:I

    .line 25
    .line 26
    add-int/lit8 v2, v1, 0x1

    .line 27
    .line 28
    iput v2, p0, Lׅ/oy;->A:I

    .line 29
    .line 30
    aput-object p1, v0, v1

    .line 31
    .line 32
    return-void
.end method

.method public X(Ljava/lang/Object;Z)Z
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez p2, :cond_2

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    iget p2, p0, Lׅ/oy;->A:I

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-ge v3, p2, :cond_4

    .line 14
    .line 15
    aget-object v4, v0, v3

    .line 16
    .line 17
    invoke-virtual {p1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, v3}, Lׅ/oy;->х(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    return v2

    .line 27
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    :goto_1
    iget p2, p0, Lׅ/oy;->A:I

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    :goto_2
    if-ge v3, p2, :cond_4

    .line 34
    .line 35
    aget-object v4, v0, v3

    .line 36
    .line 37
    if-ne v4, p1, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0, v3}, Lׅ/oy;->х(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    return v2

    .line 43
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_4
    return v1
.end method

.method public clear()V
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, Lׅ/oy;->A:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    if-ge v3, v1, :cond_0

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    aput-object v4, v0, v3

    .line 11
    .line 12
    add-int/lit8 v3, v3, 0x1

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iput v2, p0, Lׅ/oy;->A:I

    .line 16
    .line 17
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    .line 1
    if-ne p1, p0, :cond_0

    .line 2
    .line 3
    goto :goto_3

    .line 4
    :cond_0
    iget-boolean v0, p0, Lׅ/oy;->X:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_1
    instance-of v0, p1, Lׅ/oy;

    .line 11
    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_2
    check-cast p1, Lׅ/oy;

    .line 16
    .line 17
    iget-boolean v0, p1, Lׅ/oy;->X:Z

    .line 18
    .line 19
    if-nez v0, :cond_3

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_3
    iget v0, p0, Lׅ/oy;->A:I

    .line 23
    .line 24
    iget v2, p1, Lׅ/oy;->A:I

    .line 25
    .line 26
    if-eq v0, v2, :cond_4

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_4
    iget-object v2, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 30
    .line 31
    iget-object p1, p1, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    :goto_0
    if-ge v3, v0, :cond_8

    .line 35
    .line 36
    aget-object v4, v2, v3

    .line 37
    .line 38
    aget-object v5, p1, v3

    .line 39
    .line 40
    if-nez v4, :cond_5

    .line 41
    .line 42
    if-nez v5, :cond_6

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_5
    invoke-virtual {v4, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-nez v4, :cond_7

    .line 50
    .line 51
    :cond_6
    :goto_1
    return v1

    .line 52
    :cond_7
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_8
    :goto_3
    const/4 p1, 0x1

    .line 56
    return p1
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    iget-boolean v0, p0, Lׅ/oy;->X:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    iget-object v0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 11
    .line 12
    iget v1, p0, Lׅ/oy;->A:I

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v1, :cond_2

    .line 17
    .line 18
    mul-int/lit8 v2, v2, 0x1f

    .line 19
    .line 20
    aget-object v4, v0, v3

    .line 21
    .line 22
    if-eqz v4, :cond_1

    .line 23
    .line 24
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    add-int/2addr v4, v2

    .line 29
    move v2, v4

    .line 30
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return v2
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/oy;->x:Lׅ/my;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/my;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/my;-><init>(Lׅ/oy;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/oy;->x:Lׅ/my;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lׅ/oy;->x:Lׅ/my;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/my;->iterator()Ljava/util/Iterator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/oy;->A:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "[]"

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 9
    .line 10
    new-instance v1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    const/16 v2, 0x20

    .line 13
    .line 14
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 15
    .line 16
    .line 17
    const/16 v2, 0x5b

    .line 18
    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    aget-object v2, v0, v2

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    :goto_0
    iget v3, p0, Lׅ/oy;->A:I

    .line 30
    .line 31
    if-ge v2, v3, :cond_1

    .line 32
    .line 33
    const-string v3, ", "

    .line 34
    .line 35
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    aget-object v3, v0, v2

    .line 39
    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/16 v0, 0x5d

    .line 47
    .line 48
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method

.method public final x(I)[Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v1, p1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, [Ljava/lang/Object;

    .line 16
    .line 17
    iget v1, p0, Lׅ/oy;->A:I

    .line 18
    .line 19
    array-length v2, p1

    .line 20
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-static {v0, v2, p1, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 29
    .line 30
    return-object p1
.end method

.method public final А(I[Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, Lׅ/oy;->A:I

    .line 4
    .line 5
    add-int/2addr v1, p1

    .line 6
    array-length v2, v0

    .line 7
    if-le v1, v2, :cond_0

    .line 8
    .line 9
    int-to-float v0, v1

    .line 10
    const/high16 v1, 0x3fe00000    # 1.75f

    .line 11
    .line 12
    mul-float v0, v0, v1

    .line 13
    .line 14
    float-to-int v0, v0

    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, v0}, Lׅ/oy;->x(I)[Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    :cond_0
    iget v1, p0, Lׅ/oy;->A:I

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    invoke-static {p2, v2, v0, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 29
    .line 30
    .line 31
    iget p2, p0, Lׅ/oy;->A:I

    .line 32
    .line 33
    add-int/2addr p2, p1

    .line 34
    iput p2, p0, Lׅ/oy;->A:I

    .line 35
    .line 36
    return-void
.end method

.method public final Х(II)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/oy;->A:I

    .line 2
    .line 3
    if-ge p2, v0, :cond_3

    .line 4
    .line 5
    if-gt p1, p2, :cond_2

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 8
    .line 9
    sub-int/2addr p2, p1

    .line 10
    add-int/lit8 p2, p2, 0x1

    .line 11
    .line 12
    iget-boolean v2, p0, Lׅ/oy;->X:Z

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    add-int v2, p1, p2

    .line 17
    .line 18
    sub-int/2addr v0, v2

    .line 19
    invoke-static {v1, v2, v1, p1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    add-int/lit8 v0, v0, -0x1

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-ge v2, p2, :cond_1

    .line 27
    .line 28
    add-int v3, p1, v2

    .line 29
    .line 30
    sub-int v4, v0, v2

    .line 31
    .line 32
    aget-object v4, v1, v4

    .line 33
    .line 34
    aput-object v4, v1, v3

    .line 35
    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    :goto_1
    iget p1, p0, Lׅ/oy;->A:I

    .line 40
    .line 41
    sub-int/2addr p1, p2

    .line 42
    iput p1, p0, Lׅ/oy;->A:I

    .line 43
    .line 44
    return-void

    .line 45
    :cond_2
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 46
    .line 47
    const-string v1, "start can\'t be > end: "

    .line 48
    .line 49
    const-string v2, " > "

    .line 50
    .line 51
    invoke-static {p1, v1, p2, v2}, Lׅ/su0;->O(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw v0

    .line 59
    :cond_3
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    .line 60
    .line 61
    const-string v0, "end can\'t be >= size: "

    .line 62
    .line 63
    const-string v1, " >= "

    .line 64
    .line 65
    invoke-static {p2, v0, v1}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    iget v0, p0, Lׅ/oy;->A:I

    .line 70
    .line 71
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-direct {p1, p2}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw p1
.end method

.method public final х(I)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/oy;->A:I

    .line 2
    .line 3
    if-ge p1, v0, :cond_1

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/oy;->B:[Ljava/lang/Object;

    .line 6
    .line 7
    aget-object v2, v1, p1

    .line 8
    .line 9
    add-int/lit8 v0, v0, -0x1

    .line 10
    .line 11
    iput v0, p0, Lׅ/oy;->A:I

    .line 12
    .line 13
    iget-boolean v3, p0, Lׅ/oy;->X:Z

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    add-int/lit8 v3, p1, 0x1

    .line 18
    .line 19
    sub-int/2addr v0, p1

    .line 20
    invoke-static {v1, v3, v1, p1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    aget-object v0, v1, v0

    .line 25
    .line 26
    aput-object v0, v1, p1

    .line 27
    .line 28
    :goto_0
    iget p1, p0, Lׅ/oy;->A:I

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    aput-object v0, v1, p1

    .line 32
    .line 33
    return-object v2

    .line 34
    :cond_1
    new-instance v0, Ljava/lang/IndexOutOfBoundsException;

    .line 35
    .line 36
    const-string v1, "index can\'t be >= size: "

    .line 37
    .line 38
    const-string v2, " >= "

    .line 39
    .line 40
    invoke-static {p1, v1, v2}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget v1, p0, Lׅ/oy;->A:I

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    invoke-direct {v0, p1}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0
.end method
