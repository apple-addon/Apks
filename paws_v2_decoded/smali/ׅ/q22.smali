.class public final Lׅ/q22;
.super Lׅ/qd;
.source "_"

# interfaces
.implements Lׅ/b9;


# instance fields
.field public c:Z

.field public с:Ljava/lang/String;


# virtual methods
.method public final В(Lׅ/nc;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/kl0;->Н:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    invoke-interface {v0}, Landroid/database/Cursor;->moveToFirst()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_3

    .line 10
    .line 11
    const/4 v1, 0x4

    .line 12
    invoke-interface {v0, v1}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lׅ/q22;->с:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v0, :cond_3

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    iget-object p1, p1, Lׅ/nc;->H:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p1, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/content/ContentProvider;->getContext()Landroid/content/Context;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    iget-object v0, p0, Lׅ/q22;->с:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-static {p1, v0}, Lׅ/fk1;->А(Landroid/content/Context;Ljava/lang/String;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-nez p1, :cond_2

    .line 51
    .line 52
    const/4 p1, 0x1

    .line 53
    iput-boolean p1, p0, Lׅ/q22;->c:Z

    .line 54
    .line 55
    return-void

    .line 56
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 57
    iput-boolean p1, p0, Lׅ/q22;->c:Z

    .line 58
    .line 59
    :cond_3
    :goto_1
    return-void
.end method
