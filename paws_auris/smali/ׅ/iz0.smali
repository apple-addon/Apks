.class public final Lׅ/iz0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Iterable;


# static fields
.field public static final p:Ljava/lang/Object;


# instance fields
.field public A:[Ljava/lang/Object;

.field public B:I

.field public H:Lׅ/fz0;

.field public K:I

.field public P:Lׅ/hz0;

.field public X:[Ljava/lang/Object;

.field public x:I

.field public y:I

.field public Р:Lׅ/fz0;

.field public р:Lׅ/hz0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/iz0;->p:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/16 v0, 0x33

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1}, Lׅ/iz0;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const p2, 0x3f4ccccd    # 0.8f

    .line 3
    invoke-static {p1, p2}, Lׅ/jz0;->B(IF)I

    move-result p1

    int-to-float v0, p1

    mul-float v0, v0, p2

    float-to-int p2, v0

    .line 4
    iput p2, p0, Lׅ/iz0;->x:I

    add-int/lit8 p2, p1, -0x1

    .line 5
    iput p2, p0, Lׅ/iz0;->K:I

    int-to-long v0, p2

    .line 6
    invoke-static {v0, v1}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    move-result p2

    iput p2, p0, Lׅ/iz0;->y:I

    .line 7
    new-array p2, p1, [Ljava/lang/Object;

    iput-object p2, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 8
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;)I
    .locals 6

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 4
    .line 5
    iget v1, p0, Lׅ/iz0;->K:I

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    int-to-long v2, v2

    .line 12
    const-wide v4, -0x61c8864680b583ebL

    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    mul-long v2, v2, v4

    .line 18
    .line 19
    iget v4, p0, Lׅ/iz0;->y:I

    .line 20
    .line 21
    ushr-long/2addr v2, v4

    .line 22
    long-to-int v3, v2

    .line 23
    :goto_0
    aget-object v2, v0, v3

    .line 24
    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    add-int/lit8 v3, v3, 0x1

    .line 28
    .line 29
    neg-int p1, v3

    .line 30
    return p1

    .line 31
    :cond_0
    invoke-virtual {v2, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    return v3

    .line 38
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 39
    .line 40
    and-int/2addr v3, v1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 43
    .line 44
    const-string v0, "key cannot be null."

    .line 45
    .line 46
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p1
.end method

.method public final B()V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/iz0;->B:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lׅ/iz0;->B:I

    .line 8
    .line 9
    iget-object v0, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 16
    .line 17
    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final X()Lׅ/hz0;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/iz0;->P:Lׅ/hz0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/hz0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/gz0;-><init>(Lׅ/iz0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/iz0;->P:Lׅ/hz0;

    .line 11
    .line 12
    new-instance v0, Lׅ/hz0;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lׅ/gz0;-><init>(Lׅ/iz0;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/iz0;->р:Lׅ/hz0;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/iz0;->P:Lׅ/hz0;

    .line 20
    .line 21
    iget-boolean v1, v0, Lׅ/gz0;->y:Z

    .line 22
    .line 23
    const/4 v2, -0x1

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    iput v2, v0, Lׅ/gz0;->x:I

    .line 29
    .line 30
    iput v2, v0, Lׅ/gz0;->X:I

    .line 31
    .line 32
    invoke-virtual {v0}, Lׅ/gz0;->B()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lׅ/iz0;->P:Lׅ/hz0;

    .line 36
    .line 37
    iput-boolean v4, v0, Lׅ/gz0;->y:Z

    .line 38
    .line 39
    iget-object v1, p0, Lׅ/iz0;->р:Lׅ/hz0;

    .line 40
    .line 41
    iput-boolean v3, v1, Lׅ/gz0;->y:Z

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_1
    iget-object v0, p0, Lׅ/iz0;->р:Lׅ/hz0;

    .line 45
    .line 46
    iput v2, v0, Lׅ/gz0;->x:I

    .line 47
    .line 48
    iput v2, v0, Lׅ/gz0;->X:I

    .line 49
    .line 50
    invoke-virtual {v0}, Lׅ/gz0;->B()V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lׅ/iz0;->р:Lׅ/hz0;

    .line 54
    .line 55
    iput-boolean v4, v0, Lׅ/gz0;->y:Z

    .line 56
    .line 57
    iget-object v1, p0, Lׅ/iz0;->P:Lׅ/hz0;

    .line 58
    .line 59
    iput-boolean v3, v1, Lׅ/gz0;->y:Z

    .line 60
    .line 61
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lׅ/iz0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lׅ/iz0;

    .line 12
    .line 13
    iget v1, p1, Lׅ/iz0;->B:I

    .line 14
    .line 15
    iget v3, p0, Lׅ/iz0;->B:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v3, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 23
    .line 24
    array-length v4, v1

    .line 25
    const/4 v5, 0x0

    .line 26
    :goto_0
    if-ge v5, v4, :cond_6

    .line 27
    .line 28
    aget-object v6, v1, v5

    .line 29
    .line 30
    if-eqz v6, :cond_5

    .line 31
    .line 32
    aget-object v7, v3, v5

    .line 33
    .line 34
    if-nez v7, :cond_4

    .line 35
    .line 36
    invoke-virtual {p1, v6}, Lׅ/iz0;->A(Ljava/lang/Object;)I

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    if-gez v6, :cond_3

    .line 41
    .line 42
    sget-object v6, Lׅ/iz0;->p:Ljava/lang/Object;

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    iget-object v7, p1, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 46
    .line 47
    aget-object v6, v7, v6

    .line 48
    .line 49
    :goto_1
    if-eqz v6, :cond_5

    .line 50
    .line 51
    return v2

    .line 52
    :cond_4
    invoke-virtual {p1, v6}, Lׅ/iz0;->А(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v6

    .line 56
    invoke-virtual {v7, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    if-nez v6, :cond_5

    .line 61
    .line 62
    return v2

    .line 63
    :cond_5
    add-int/lit8 v5, v5, 0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 6

    .line 1
    iget v0, p0, Lׅ/iz0;->B:I

    .line 2
    .line 3
    iget-object v1, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 6
    .line 7
    array-length v3, v1

    .line 8
    const/4 v4, 0x0

    .line 9
    :goto_0
    if-ge v4, v3, :cond_2

    .line 10
    .line 11
    aget-object v5, v1, v4

    .line 12
    .line 13
    if-eqz v5, :cond_1

    .line 14
    .line 15
    invoke-virtual {v5}, Ljava/lang/Object;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    add-int/2addr v5, v0

    .line 20
    aget-object v0, v2, v4

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    add-int/2addr v0, v5

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    move v0, v5

    .line 31
    :cond_1
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 5

    .line 1
    iget-object v0, p0, Lׅ/iz0;->H:Lׅ/fz0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lׅ/fz0;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lׅ/fz0;-><init>(Lׅ/iz0;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/iz0;->H:Lׅ/fz0;

    .line 11
    .line 12
    new-instance v0, Lׅ/fz0;

    .line 13
    .line 14
    invoke-direct {v0, p0}, Lׅ/fz0;-><init>(Lׅ/iz0;)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lׅ/iz0;->Р:Lׅ/fz0;

    .line 18
    .line 19
    :cond_0
    iget-object v0, p0, Lׅ/iz0;->H:Lׅ/fz0;

    .line 20
    .line 21
    iget-boolean v1, v0, Lׅ/gz0;->y:Z

    .line 22
    .line 23
    const/4 v2, -0x1

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    iput v2, v0, Lׅ/gz0;->x:I

    .line 29
    .line 30
    iput v2, v0, Lׅ/gz0;->X:I

    .line 31
    .line 32
    invoke-virtual {v0}, Lׅ/gz0;->B()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lׅ/iz0;->H:Lׅ/fz0;

    .line 36
    .line 37
    iput-boolean v4, v0, Lׅ/gz0;->y:Z

    .line 38
    .line 39
    iget-object v1, p0, Lׅ/iz0;->Р:Lׅ/fz0;

    .line 40
    .line 41
    iput-boolean v3, v1, Lׅ/gz0;->y:Z

    .line 42
    .line 43
    return-object v0

    .line 44
    :cond_1
    iget-object v0, p0, Lׅ/iz0;->Р:Lׅ/fz0;

    .line 45
    .line 46
    iput v2, v0, Lׅ/gz0;->x:I

    .line 47
    .line 48
    iput v2, v0, Lׅ/gz0;->X:I

    .line 49
    .line 50
    invoke-virtual {v0}, Lׅ/gz0;->B()V

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lׅ/iz0;->Р:Lׅ/fz0;

    .line 54
    .line 55
    iput-boolean v4, v0, Lׅ/gz0;->y:Z

    .line 56
    .line 57
    iget-object v1, p0, Lׅ/iz0;->H:Lׅ/fz0;

    .line 58
    .line 59
    iput-boolean v3, v1, Lׅ/gz0;->y:Z

    .line 60
    .line 61
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 8

    .line 1
    iget v0, p0, Lׅ/iz0;->B:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "{}"

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    const/16 v1, 0x20

    .line 11
    .line 12
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 13
    .line 14
    .line 15
    const/16 v1, 0x7b

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v2, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 23
    .line 24
    array-length v3, v1

    .line 25
    :goto_0
    add-int/lit8 v4, v3, -0x1

    .line 26
    .line 27
    const/16 v5, 0x3d

    .line 28
    .line 29
    const-string v6, "(this)"

    .line 30
    .line 31
    if-lez v3, :cond_4

    .line 32
    .line 33
    aget-object v3, v1, v4

    .line 34
    .line 35
    if-nez v3, :cond_1

    .line 36
    .line 37
    move v3, v4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    if-ne v3, p0, :cond_2

    .line 40
    .line 41
    move-object v3, v6

    .line 42
    :cond_2
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    aget-object v3, v2, v4

    .line 49
    .line 50
    if-ne v3, p0, :cond_3

    .line 51
    .line 52
    move-object v3, v6

    .line 53
    :cond_3
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    :cond_4
    :goto_1
    add-int/lit8 v3, v4, -0x1

    .line 57
    .line 58
    if-lez v4, :cond_8

    .line 59
    .line 60
    aget-object v4, v1, v3

    .line 61
    .line 62
    if-nez v4, :cond_5

    .line 63
    .line 64
    goto :goto_2

    .line 65
    :cond_5
    const-string v7, ", "

    .line 66
    .line 67
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    if-ne v4, p0, :cond_6

    .line 71
    .line 72
    move-object v4, v6

    .line 73
    :cond_6
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    aget-object v4, v2, v3

    .line 80
    .line 81
    if-ne v4, p0, :cond_7

    .line 82
    .line 83
    move-object v4, v6

    .line 84
    :cond_7
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    :goto_2
    move v4, v3

    .line 88
    goto :goto_1

    .line 89
    :cond_8
    const/16 v1, 0x7d

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    return-object v0
.end method

.method public final А(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lׅ/iz0;->A(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-gez p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    return-object p1

    .line 9
    :cond_0
    iget-object v0, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 10
    .line 11
    aget-object p1, v0, p1

    .line 12
    .line 13
    return-object p1
.end method

.method public final Х(I)V
    .locals 10

    .line 1
    iget-object v0, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    int-to-float v1, p1

    .line 5
    const v2, 0x3f4ccccd    # 0.8f

    .line 6
    .line 7
    .line 8
    mul-float v1, v1, v2

    .line 9
    .line 10
    float-to-int v1, v1

    .line 11
    iput v1, p0, Lׅ/iz0;->x:I

    .line 12
    .line 13
    add-int/lit8 v1, p1, -0x1

    .line 14
    .line 15
    iput v1, p0, Lׅ/iz0;->K:I

    .line 16
    .line 17
    int-to-long v1, v1

    .line 18
    invoke-static {v1, v2}, Ljava/lang/Long;->numberOfLeadingZeros(J)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    iput v1, p0, Lׅ/iz0;->y:I

    .line 23
    .line 24
    iget-object v1, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 25
    .line 26
    iget-object v2, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 27
    .line 28
    new-array v3, p1, [Ljava/lang/Object;

    .line 29
    .line 30
    iput-object v3, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 31
    .line 32
    new-array p1, p1, [Ljava/lang/Object;

    .line 33
    .line 34
    iput-object p1, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 35
    .line 36
    iget p1, p0, Lׅ/iz0;->B:I

    .line 37
    .line 38
    if-lez p1, :cond_2

    .line 39
    .line 40
    const/4 p1, 0x0

    .line 41
    :goto_0
    if-ge p1, v0, :cond_2

    .line 42
    .line 43
    aget-object v3, v1, p1

    .line 44
    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    aget-object v4, v2, p1

    .line 48
    .line 49
    iget-object v5, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 50
    .line 51
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    int-to-long v6, v6

    .line 56
    const-wide v8, -0x61c8864680b583ebL

    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    mul-long v6, v6, v8

    .line 62
    .line 63
    iget v8, p0, Lׅ/iz0;->y:I

    .line 64
    .line 65
    ushr-long/2addr v6, v8

    .line 66
    long-to-int v7, v6

    .line 67
    :goto_1
    aget-object v6, v5, v7

    .line 68
    .line 69
    if-nez v6, :cond_0

    .line 70
    .line 71
    aput-object v3, v5, v7

    .line 72
    .line 73
    iget-object v3, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 74
    .line 75
    aput-object v4, v3, v7

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 79
    .line 80
    iget v6, p0, Lׅ/iz0;->K:I

    .line 81
    .line 82
    and-int/2addr v7, v6

    .line 83
    goto :goto_1

    .line 84
    :cond_1
    :goto_2
    add-int/lit8 p1, p1, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    return-void
.end method

.method public final х(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lׅ/iz0;->A(Ljava/lang/Object;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 8
    .line 9
    aget-object v1, p1, v0

    .line 10
    .line 11
    aput-object p2, p1, v0

    .line 12
    .line 13
    return-object v1

    .line 14
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 15
    .line 16
    neg-int v0, v0

    .line 17
    iget-object v1, p0, Lׅ/iz0;->A:[Ljava/lang/Object;

    .line 18
    .line 19
    aput-object p1, v1, v0

    .line 20
    .line 21
    iget-object p1, p0, Lׅ/iz0;->X:[Ljava/lang/Object;

    .line 22
    .line 23
    aput-object p2, p1, v0

    .line 24
    .line 25
    iget p1, p0, Lׅ/iz0;->B:I

    .line 26
    .line 27
    add-int/lit8 p1, p1, 0x1

    .line 28
    .line 29
    iput p1, p0, Lׅ/iz0;->B:I

    .line 30
    .line 31
    iget p2, p0, Lׅ/iz0;->x:I

    .line 32
    .line 33
    if-lt p1, p2, :cond_1

    .line 34
    .line 35
    array-length p1, v1

    .line 36
    shl-int/lit8 p1, p1, 0x1

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lׅ/iz0;->Х(I)V

    .line 39
    .line 40
    .line 41
    :cond_1
    const/4 p1, 0x0

    .line 42
    return-object p1
.end method
