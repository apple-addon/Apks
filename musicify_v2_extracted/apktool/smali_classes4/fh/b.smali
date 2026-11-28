.class public final Lfh/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:[I


# virtual methods
.method public final clone()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    new-instance v0, Lfh/b;

    .line 2
    .line 3
    iget-object v1, p0, Lfh/b;->d:[I

    .line 4
    .line 5
    invoke-virtual {v1}, [I->clone()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, [I

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iget v2, p0, Lfh/b;->a:I

    .line 15
    .line 16
    iput v2, v0, Lfh/b;->a:I

    .line 17
    .line 18
    iget v2, p0, Lfh/b;->b:I

    .line 19
    .line 20
    iput v2, v0, Lfh/b;->b:I

    .line 21
    .line 22
    iget p0, p0, Lfh/b;->c:I

    .line 23
    .line 24
    iput p0, v0, Lfh/b;->c:I

    .line 25
    .line 26
    iput-object v1, v0, Lfh/b;->d:[I

    .line 27
    .line 28
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lfh/b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lfh/b;

    .line 8
    .line 9
    iget v0, p1, Lfh/b;->a:I

    .line 10
    .line 11
    iget v2, p0, Lfh/b;->a:I

    .line 12
    .line 13
    if-ne v2, v0, :cond_1

    .line 14
    .line 15
    iget v0, p0, Lfh/b;->b:I

    .line 16
    .line 17
    iget v2, p1, Lfh/b;->b:I

    .line 18
    .line 19
    if-ne v0, v2, :cond_1

    .line 20
    .line 21
    iget v0, p0, Lfh/b;->c:I

    .line 22
    .line 23
    iget v2, p1, Lfh/b;->c:I

    .line 24
    .line 25
    if-ne v0, v2, :cond_1

    .line 26
    .line 27
    iget-object p0, p0, Lfh/b;->d:[I

    .line 28
    .line 29
    iget-object p1, p1, Lfh/b;->d:[I

    .line 30
    .line 31
    invoke-static {p0, p1}, Ljava/util/Arrays;->equals([I[I)Z

    .line 32
    .line 33
    .line 34
    move-result p0

    .line 35
    if-eqz p0, :cond_1

    .line 36
    .line 37
    const/4 p0, 0x1

    .line 38
    return p0

    .line 39
    :cond_1
    return v1
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    const/16 v0, 0x1f

    .line 2
    .line 3
    iget v1, p0, Lfh/b;->a:I

    .line 4
    .line 5
    const/16 v2, 0x1f

    .line 6
    .line 7
    invoke-static {v1, v0, v1, v2}, LH4/b;->a(IIII)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lfh/b;->b:I

    .line 12
    .line 13
    add-int/2addr v0, v1

    .line 14
    mul-int/2addr v0, v2

    .line 15
    iget v1, p0, Lfh/b;->c:I

    .line 16
    .line 17
    add-int/2addr v0, v1

    .line 18
    mul-int/2addr v0, v2

    .line 19
    iget-object p0, p0, Lfh/b;->d:[I

    .line 20
    .line 21
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([I)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    add-int/2addr p0, v0

    .line 26
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 8

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    iget v1, p0, Lfh/b;->a:I

    .line 4
    .line 5
    add-int/lit8 v2, v1, 0x1

    .line 6
    .line 7
    iget v3, p0, Lfh/b;->b:I

    .line 8
    .line 9
    mul-int/2addr v2, v3

    .line 10
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    move v4, v2

    .line 15
    :goto_0
    if-ge v4, v3, :cond_2

    .line 16
    .line 17
    move v5, v2

    .line 18
    :goto_1
    if-ge v5, v1, :cond_1

    .line 19
    .line 20
    iget v6, p0, Lfh/b;->c:I

    .line 21
    .line 22
    mul-int/2addr v6, v4

    .line 23
    div-int/lit8 v7, v5, 0x20

    .line 24
    .line 25
    add-int/2addr v7, v6

    .line 26
    iget-object v6, p0, Lfh/b;->d:[I

    .line 27
    .line 28
    aget v6, v6, v7

    .line 29
    .line 30
    and-int/lit8 v7, v5, 0x1f

    .line 31
    .line 32
    ushr-int/2addr v6, v7

    .line 33
    and-int/lit8 v6, v6, 0x1

    .line 34
    .line 35
    if-eqz v6, :cond_0

    .line 36
    .line 37
    const-string v6, "X "

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_0
    const-string v6, "  "

    .line 41
    .line 42
    :goto_2
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    add-int/lit8 v5, v5, 0x1

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_1
    const-string v5, "\n"

    .line 49
    .line 50
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    add-int/lit8 v4, v4, 0x1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method
