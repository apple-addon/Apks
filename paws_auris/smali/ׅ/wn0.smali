.class public final Lׅ/wn0;
.super Lׅ/mg0;
.source "_"


# virtual methods
.method public final A()J
    .locals 4

    .line 1
    iget-boolean v0, p0, Lׅ/mg0;->A:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p0, Lׅ/mg0;->y:Z

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget v0, p0, Lׅ/mg0;->X:I

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    const-wide/16 v1, 0x0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v1, p0, Lׅ/mg0;->K:Ljava/lang/Iterable;

    .line 18
    .line 19
    check-cast v1, Lׅ/xn0;

    .line 20
    .line 21
    iget-object v1, v1, Lׅ/xn0;->A:[J

    .line 22
    .line 23
    aget-wide v2, v1, v0

    .line 24
    .line 25
    move-wide v1, v2

    .line 26
    :goto_0
    iput v0, p0, Lׅ/mg0;->x:I

    .line 27
    .line 28
    invoke-virtual {p0}, Lׅ/mg0;->B()V

    .line 29
    .line 30
    .line 31
    return-wide v1

    .line 32
    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    .line 33
    .line 34
    const-string v1, "#iterator() cannot be used nested."

    .line 35
    .line 36
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw v0

    .line 40
    :cond_2
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 41
    .line 42
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 43
    .line 44
    .line 45
    throw v0
.end method
