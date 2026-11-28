.class public final Lׅ/br;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Comparable;


# instance fields
.field public final A:I

.field public final B:I

.field public final X:I

.field public final x:I


# direct methods
.method public constructor <init>(IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/br;->B:I

    .line 5
    .line 6
    rem-int/lit8 p1, p4, 0x4b

    .line 7
    .line 8
    iput p1, p0, Lׅ/br;->x:I

    .line 9
    .line 10
    div-int/lit8 p4, p4, 0x4b

    .line 11
    .line 12
    add-int/2addr p4, p3

    .line 13
    rem-int/lit8 p1, p4, 0x3c

    .line 14
    .line 15
    iput p1, p0, Lׅ/br;->X:I

    .line 16
    .line 17
    div-int/lit8 p4, p4, 0x3c

    .line 18
    .line 19
    add-int/2addr p4, p2

    .line 20
    iput p4, p0, Lׅ/br;->A:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 2

    .line 1
    check-cast p1, Lׅ/br;

    .line 2
    .line 3
    iget v0, p1, Lׅ/br;->A:I

    .line 4
    .line 5
    iget v1, p0, Lׅ/br;->A:I

    .line 6
    .line 7
    if-eq v1, v0, :cond_0

    .line 8
    .line 9
    sub-int/2addr v1, v0

    .line 10
    return v1

    .line 11
    :cond_0
    iget v0, p1, Lׅ/br;->X:I

    .line 12
    .line 13
    iget v1, p0, Lׅ/br;->X:I

    .line 14
    .line 15
    if-eq v1, v0, :cond_1

    .line 16
    .line 17
    sub-int/2addr v1, v0

    .line 18
    return v1

    .line 19
    :cond_1
    iget v0, p0, Lׅ/br;->x:I

    .line 20
    .line 21
    iget p1, p1, Lׅ/br;->x:I

    .line 22
    .line 23
    sub-int/2addr v0, p1

    .line 24
    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lׅ/br;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, Lׅ/br;

    .line 6
    .line 7
    iget v0, p1, Lׅ/br;->A:I

    .line 8
    .line 9
    iget v1, p0, Lׅ/br;->A:I

    .line 10
    .line 11
    if-eq v1, v0, :cond_0

    .line 12
    .line 13
    :goto_0
    sub-int/2addr v1, v0

    .line 14
    goto :goto_1

    .line 15
    :cond_0
    iget v0, p1, Lׅ/br;->X:I

    .line 16
    .line 17
    iget v1, p0, Lׅ/br;->X:I

    .line 18
    .line 19
    if-eq v1, v0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget v0, p0, Lׅ/br;->x:I

    .line 23
    .line 24
    iget p1, p1, Lׅ/br;->x:I

    .line 25
    .line 26
    sub-int v1, v0, p1

    .line 27
    .line 28
    :goto_1
    if-nez v1, :cond_2

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_2
    const/4 p1, 0x0

    .line 33
    return p1
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget v0, p0, Lׅ/br;->A:I

    .line 2
    .line 3
    mul-int/lit8 v0, v0, 0x3c

    .line 4
    .line 5
    iget v1, p0, Lׅ/br;->X:I

    .line 6
    .line 7
    add-int/2addr v0, v1

    .line 8
    mul-int/lit8 v0, v0, 0x4b

    .line 9
    .line 10
    iget v1, p0, Lׅ/br;->x:I

    .line 11
    .line 12
    add-int/2addr v0, v1

    .line 13
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 2
    .line 3
    iget v1, p0, Lׅ/br;->B:I

    .line 4
    .line 5
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget v2, p0, Lׅ/br;->A:I

    .line 10
    .line 11
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget v3, p0, Lׅ/br;->X:I

    .line 16
    .line 17
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget v4, p0, Lׅ/br;->x:I

    .line 22
    .line 23
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    const/4 v5, 0x4

    .line 28
    new-array v5, v5, [Ljava/lang/Object;

    .line 29
    .line 30
    const/4 v6, 0x0

    .line 31
    aput-object v1, v5, v6

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    aput-object v2, v5, v1

    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    aput-object v3, v5, v1

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    aput-object v4, v5, v1

    .line 41
    .line 42
    const-string v1, "%d %02d:%02d:%02d"

    .line 43
    .line 44
    invoke-static {v0, v1, v5}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method

.method public final В()I
    .locals 2

    .line 1
    iget v0, p0, Lׅ/br;->A:I

    .line 2
    .line 3
    const v1, 0xea60

    .line 4
    .line 5
    .line 6
    mul-int v0, v0, v1

    .line 7
    .line 8
    iget v1, p0, Lׅ/br;->X:I

    .line 9
    .line 10
    mul-int/lit16 v1, v1, 0x3e8

    .line 11
    .line 12
    add-int/2addr v1, v0

    .line 13
    iget v0, p0, Lׅ/br;->x:I

    .line 14
    .line 15
    mul-int/lit16 v0, v0, 0x3e8

    .line 16
    .line 17
    div-int/lit8 v0, v0, 0x4b

    .line 18
    .line 19
    add-int/2addr v0, v1

    .line 20
    return v0
.end method
