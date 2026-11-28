.class public final Lׅ/eo0;
.super Lׅ/nc;
.source "_"


# virtual methods
.method public final bridge synthetic A(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lׅ/fo0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/eo0;->K(Lׅ/fo0;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method

.method public final K(Lׅ/fo0;)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, Lׅ/nc;->К(Lׅ/kl0;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 5
    .line 6
    const-wide/16 v1, 0x0

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-eqz v3, :cond_1

    .line 15
    .line 16
    const/4 v3, 0x6

    .line 17
    invoke-interface {v0, v3}, Landroid/database/Cursor;->isNull(I)Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-interface {v0, v3}, Landroid/database/Cursor;->getLong(I)J

    .line 25
    .line 26
    .line 27
    move-result-wide v1

    .line 28
    :goto_0
    iput-wide v1, p1, Lׅ/fo0;->j:J

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    iput-wide v1, p1, Lׅ/fo0;->j:J

    .line 32
    .line 33
    :goto_1
    return-void
.end method

.method public final bridge synthetic у(Lׅ/kl0;)Z
    .locals 0

    .line 1
    check-cast p1, Lׅ/fo0;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lׅ/eo0;->K(Lׅ/fo0;)V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method
