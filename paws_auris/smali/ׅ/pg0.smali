.class public final Lׅ/pg0;
.super Lׅ/qg0;
.source "_"


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget v0, p0, Lׅ/qg0;->А:I

    .line 2
    .line 3
    const-string v1, "IntPref="

    .line 4
    .line 5
    const-string v2, " defVal="

    .line 6
    .line 7
    iget v3, p0, Lׅ/qg0;->B:I

    .line 8
    .line 9
    invoke-static {v0, v1, v3, v2}, Lׅ/su0;->O(ILjava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
