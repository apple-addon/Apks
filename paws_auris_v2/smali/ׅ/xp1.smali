.class public final Lׅ/xp1;
.super Ljava/lang/Object;
.source "_"


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of p1, p1, Lׅ/xp1;

    .line 6
    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    return v0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    const v0, 0x7f080a84

    .line 2
    .line 3
    .line 4
    mul-int/lit8 v0, v0, 0x1f

    .line 5
    .line 6
    const v1, 0x7f0804ef

    .line 7
    .line 8
    .line 9
    add-int/2addr v0, v1

    .line 10
    mul-int/lit8 v0, v0, 0x1f

    .line 11
    .line 12
    const v1, 0x7f080246

    .line 13
    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    mul-int/lit8 v0, v0, 0x1f

    .line 17
    .line 18
    add-int/lit16 v0, v0, 0x4d5

    .line 19
    .line 20
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    const-string v0, ", msg="

    .line 2
    .line 3
    const-string v1, ", okButton="

    .line 4
    .line 5
    const v2, 0x7f080a84

    .line 6
    .line 7
    .line 8
    const v3, 0x7f0804ef

    .line 9
    .line 10
    .line 11
    const-string v4, "Confirmation(title="

    .line 12
    .line 13
    invoke-static {v2, v3, v4, v0, v1}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, ", confirmAll=false)"

    .line 18
    .line 19
    const v2, 0x7f080246

    .line 20
    .line 21
    .line 22
    invoke-static {v2, v1, v0}, Lׅ/hw1;->у(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method
