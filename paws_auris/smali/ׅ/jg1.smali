.class public final Lׅ/jg1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:Ljava/lang/String;

.field public B:Z

.field public X:Ljava/lang/String;

.field public А:Ljava/lang/String;

.field public В:Lׅ/sg1;

.field public Х:Ljava/lang/String;

.field public х:Ljava/lang/String;


# virtual methods
.method public final B(Ljava/lang/String;Lׅ/sg1;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lׅ/jg1;->B:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lׅ/jg1;->A:Ljava/lang/String;

    .line 8
    .line 9
    iput-object v0, p0, Lׅ/jg1;->х:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lׅ/jg1;->X:Ljava/lang/String;

    .line 14
    .line 15
    iput-object p2, p0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 16
    .line 17
    invoke-interface {p2, p0, p1}, Lׅ/sg1;->z0(Lׅ/jg1;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 9

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Lׅ/jg1;->B:Z

    .line 6
    .line 7
    iget-object v2, p0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v3, p0, Lׅ/jg1;->A:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v4, p0, Lׅ/jg1;->х:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v5, p0, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, p0, Lׅ/jg1;->X:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v7, p0, Lׅ/jg1;->В:Lׅ/sg1;

    .line 18
    .line 19
    new-instance v8, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v0, " broad="

    .line 28
    .line 29
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, " song="

    .line 36
    .line 37
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, " album="

    .line 44
    .line 45
    const-string v1, " artist="

    .line 46
    .line 47
    invoke-static {v8, v0, v3, v1, v4}, Lׅ/su0;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const-string v0, " genre="

    .line 51
    .line 52
    const-string v1, " playlist="

    .line 53
    .line 54
    invoke-static {v8, v0, v5, v1, v6}, Lׅ/su0;->e(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v0, " itemSearchableEntity="

    .line 58
    .line 59
    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    return-object v0
.end method

.method public final В()I
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/jg1;->А:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x1

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 15
    :goto_1
    iget-object v1, p0, Lׅ/jg1;->A:Ljava/lang/String;

    .line 16
    .line 17
    if-eqz v1, :cond_3

    .line 18
    .line 19
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_2

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_2
    or-int/lit8 v0, v0, 0x2

    .line 27
    .line 28
    :cond_3
    :goto_2
    iget-object v1, p0, Lׅ/jg1;->х:Ljava/lang/String;

    .line 29
    .line 30
    if-eqz v1, :cond_5

    .line 31
    .line 32
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_4

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_4
    or-int/lit8 v0, v0, 0x4

    .line 40
    .line 41
    :cond_5
    :goto_3
    iget-object v1, p0, Lׅ/jg1;->Х:Ljava/lang/String;

    .line 42
    .line 43
    if-eqz v1, :cond_7

    .line 44
    .line 45
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_6

    .line 50
    .line 51
    goto :goto_4

    .line 52
    :cond_6
    or-int/lit8 v0, v0, 0x8

    .line 53
    .line 54
    :cond_7
    :goto_4
    iget-object v1, p0, Lׅ/jg1;->X:Ljava/lang/String;

    .line 55
    .line 56
    if-eqz v1, :cond_9

    .line 57
    .line 58
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-nez v1, :cond_8

    .line 63
    .line 64
    goto :goto_5

    .line 65
    :cond_8
    or-int/lit8 v0, v0, 0x16

    .line 66
    .line 67
    :cond_9
    :goto_5
    return v0
.end method
