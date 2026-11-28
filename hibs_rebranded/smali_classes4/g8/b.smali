.class public final Lg8/b;
.super Lb8/a;
.source "SourceFile"


# instance fields
.field public i:S

.field public j:S


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lb8/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(Ld8/e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lg8/b$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Lb8/a;->k()Lb8/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    aget v0, v0, v1

    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    const/16 v0, 0x10

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lb8/a;->o(S)V

    .line 22
    .line 23
    .line 24
    invoke-super {p0, p1}, Lb8/a;->b(Ld8/e;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v1, "Invalid PDU type: "

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Lb8/a;->k()Lb8/d;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p1

    .line 55
    :cond_1
    const/16 v0, 0x14

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lb8/a;->o(S)V

    .line 58
    .line 59
    .line 60
    invoke-super {p0, p1}, Lb8/a;->b(Ld8/e;)V

    .line 61
    .line 62
    .line 63
    iget-short v0, p0, Lg8/b;->i:S

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 66
    .line 67
    .line 68
    iget-short v0, p0, Lg8/b;->j:S

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 71
    .line 72
    .line 73
    :goto_0
    return-void
.end method

.method public d(Ld8/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Lb8/a;->d(Ld8/d;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lg8/b$a;->a:[I

    .line 5
    .line 6
    invoke-virtual {p0}, Lb8/a;->k()Lb8/d;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    aget v0, v0, v1

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    if-eq v0, v1, :cond_1

    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lb8/a;->g()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    add-int/lit8 v0, v0, -0x10

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Ld8/d;->b(I)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 33
    .line 34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    const-string v1, "Invalid PDU type: "

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lb8/a;->k()Lb8/d;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    throw p1

    .line 59
    :cond_1
    invoke-virtual {p1}, Ld8/d;->m()S

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iput-short v0, p0, Lg8/b;->i:S

    .line 64
    .line 65
    invoke-virtual {p1}, Ld8/d;->m()S

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iput-short v0, p0, Lg8/b;->j:S

    .line 70
    .line 71
    invoke-virtual {p0}, Lb8/a;->g()I

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    add-int/lit8 v0, v0, -0x14

    .line 76
    .line 77
    invoke-virtual {p1, v0}, Ld8/d;->b(I)V

    .line 78
    .line 79
    .line 80
    :goto_0
    return-void
.end method

.method public u()S
    .locals 1

    .line 1
    iget-short v0, p0, Lg8/b;->j:S

    .line 2
    .line 3
    return v0
.end method

.method public v()S
    .locals 1

    .line 1
    iget-short v0, p0, Lg8/b;->i:S

    .line 2
    .line 3
    return v0
.end method

.method public w()Z
    .locals 2

    .line 1
    sget-object v0, Lb8/d;->n:Lb8/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lb8/a;->k()Lb8/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public x()Z
    .locals 2

    .line 1
    sget-object v0, Lb8/d;->o:Lb8/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Lb8/a;->k()Lb8/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public y(S)V
    .locals 0

    .line 1
    iput-short p1, p0, Lg8/b;->j:S

    .line 2
    .line 3
    return-void
.end method

.method public z(S)V
    .locals 0

    .line 1
    iput-short p1, p0, Lg8/b;->i:S

    .line 2
    .line 3
    return-void
.end method
