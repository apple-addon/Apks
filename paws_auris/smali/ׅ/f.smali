.class public final Lׅ/f;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:Lׅ/i;

.field public В:Lׅ/q;


# virtual methods
.method public final finalize()V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/f;->В:Lׅ/q;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    new-instance v1, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v2, "leaked request="

    .line 8
    .line 9
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const-string v1, "AAProvider"

    .line 20
    .line 21
    invoke-static {v1, v0}, Lׅ/su0;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lׅ/f;->В:Lׅ/q;

    .line 25
    .line 26
    iget-object v1, p0, Lׅ/f;->B:Lׅ/i;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget-object v0, v0, Lׅ/q;->Х:Lׅ/bh;

    .line 34
    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    invoke-virtual {v1, v0}, Lׅ/i;->р(Lׅ/bh;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    iput-object v2, p0, Lׅ/f;->В:Lׅ/q;

    .line 41
    .line 42
    :cond_1
    iput-object v2, p0, Lׅ/f;->B:Lׅ/i;

    .line 43
    .line 44
    :cond_2
    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    .line 45
    .line 46
    .line 47
    return-void
.end method
