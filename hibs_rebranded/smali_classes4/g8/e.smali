.class public final Lg8/e;
.super Lb8/a;
.source "SourceFile"


# instance fields
.field public i:S

.field public j:[B


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lb8/a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lb8/d;->b:Lb8/d;

    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lb8/a;->s(Lb8/d;)V

    .line 7
    .line 8
    .line 9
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
    invoke-virtual {p0}, Lg8/e;->v()[B

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lb8/a;->l()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget-object v1, Lb8/e;->h:Lb8/e;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    const/16 v0, 0x28

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/16 v0, 0x18

    .line 23
    .line 24
    :goto_0
    iget-object v1, p0, Lg8/e;->j:[B

    .line 25
    .line 26
    array-length v1, v1

    .line 27
    add-int/2addr v0, v1

    .line 28
    int-to-short v0, v0

    .line 29
    invoke-virtual {p0, v0}, Lb8/a;->o(S)V

    .line 30
    .line 31
    .line 32
    invoke-super {p0, p1}, Lb8/a;->b(Ld8/e;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lg8/e;->v()[B

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    array-length v1, v0

    .line 40
    invoke-virtual {p1, v1}, Ld8/g;->n(I)V

    .line 41
    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {p1, v1}, Ld8/g;->q(I)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Lg8/e;->u()S

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    invoke-virtual {p1, v1}, Ld8/g;->q(I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 59
    .line 60
    new-instance v0, Ljava/lang/StringBuilder;

    .line 61
    .line 62
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 63
    .line 64
    .line 65
    const-string v1, "Invalid stub: "

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Lg8/e;->v()[B

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw p1
.end method

.method public d(Ld8/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Unmarshal Not Implemented."

    .line 4
    .line 5
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public u()S
    .locals 1

    .line 1
    iget-short v0, p0, Lg8/e;->i:S

    .line 2
    .line 3
    return v0
.end method

.method public v()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lg8/e;->j:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public w(S)V
    .locals 0

    .line 1
    iput-short p1, p0, Lg8/e;->i:S

    .line 2
    .line 3
    return-void
.end method

.method public x([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg8/e;->j:[B

    .line 2
    .line 3
    return-void
.end method
