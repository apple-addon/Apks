.class public final Lׅ/dy1;
.super Lׅ/ce;
.source "_"

# interfaces
.implements Lׅ/im1;


# instance fields
.field public B:[Ljava/lang/String;


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 6
    .line 7
    const-string v2, "StringArrayPref@"

    .line 8
    .line 9
    const-string v3, " ="

    .line 10
    .line 11
    invoke-static {v0, v2, v3}, Lׅ/fw1;->p(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    const-string v1, " defVal=null"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method public final x()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final y()V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iput-object v1, p0, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 11
    .line 12
    iget-object v0, p0, Lׅ/ce;->В:Lׅ/k30;

    .line 13
    .line 14
    invoke-virtual {v0}, Lׅ/k30;->А()V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final А(Lׅ/pw0;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    array-length v1, v0

    .line 6
    invoke-virtual {p1, v1}, Lׅ/pw0;->A(I)V

    .line 7
    .line 8
    .line 9
    array-length v1, v0

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-ge v3, v1, :cond_2

    .line 13
    .line 14
    aget-object v4, v0, v3

    .line 15
    .line 16
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 17
    .line 18
    .line 19
    move-result v5

    .line 20
    if-lez v5, :cond_0

    .line 21
    .line 22
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 23
    .line 24
    invoke-virtual {v4, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    array-length v5, v4

    .line 29
    const/high16 v6, 0x100000

    .line 30
    .line 31
    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-virtual {p1, v5}, Lׅ/pw0;->A(I)V

    .line 36
    .line 37
    .line 38
    if-lez v5, :cond_1

    .line 39
    .line 40
    invoke-virtual {p1, v4, v5}, Lׅ/pw0;->А([BI)V

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-virtual {p1, v2}, Lׅ/pw0;->A(I)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    return-void

    .line 51
    :cond_3
    const/4 v0, -0x1

    .line 52
    invoke-virtual {p1, v0}, Lׅ/pw0;->A(I)V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final Х(Ljava/lang/Object;)V
    .locals 1

    .line 1
    instance-of v0, p1, [Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, [Ljava/lang/String;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    iget-object v0, p0, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([Ljava/lang/Object;[Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    iput-object p1, p0, Lׅ/dy1;->B:[Ljava/lang/String;

    .line 18
    .line 19
    iget-object p1, p0, Lׅ/ce;->В:Lׅ/k30;

    .line 20
    .line 21
    invoke-virtual {p1}, Lׅ/k30;->А()V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
.end method
