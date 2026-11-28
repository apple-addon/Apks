.class public abstract Lׅ/vh0;
.super Lׅ/e4;
.source "_"


# instance fields
.field public р:Lׅ/em0;


# virtual methods
.method public final X([IZ)I
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p2, :cond_3

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/vh0;->р:Lׅ/em0;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, v1, Lׅ/em0;->О:[Lׅ/dm0;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v1, 0x0

    .line 12
    :goto_0
    if-eqz v1, :cond_3

    .line 13
    .line 14
    array-length p2, p1

    .line 15
    array-length v2, p1

    .line 16
    const/4 v3, 0x1

    .line 17
    invoke-static {p1, v3}, Lkotlin/collections/ArraysKt;->Н([II)V

    .line 18
    .line 19
    .line 20
    array-length v3, v1

    .line 21
    const/4 v4, 0x0

    .line 22
    :goto_1
    if-ge v4, v3, :cond_2

    .line 23
    .line 24
    aget-object v5, v1, v4

    .line 25
    .line 26
    iget v5, v5, Lׅ/dm0;->В:I

    .line 27
    .line 28
    if-ltz v5, :cond_1

    .line 29
    .line 30
    if-ge v5, p2, :cond_1

    .line 31
    .line 32
    aput v0, p1, v5

    .line 33
    .line 34
    add-int/lit8 v2, v2, -0x1

    .line 35
    .line 36
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    return v2

    .line 40
    :cond_3
    if-eqz p2, :cond_4

    .line 41
    .line 42
    array-length v0, p1

    .line 43
    :cond_4
    invoke-static {p1, p2}, Lkotlin/collections/ArraysKt;->Н([II)V

    .line 44
    .line 45
    .line 46
    return v0
.end method

.method public Х(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/vh0;->р:Lׅ/em0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/em0;->О:[Lׅ/dm0;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    array-length v0, v0

    .line 10
    sub-int/2addr p1, v0

    .line 11
    :cond_0
    return p1
.end method
