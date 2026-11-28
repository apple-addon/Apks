.class public final Lg8/h;
.super Lb8/a;
.source "SourceFile"


# instance fields
.field public i:[B


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lb8/a;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lb8/d;->d:Lb8/d;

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
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lg8/h;->i:[B

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    add-int/lit8 v0, v0, 0x18

    .line 5
    .line 6
    int-to-short v0, v0

    .line 7
    invoke-virtual {p0, v0}, Lb8/a;->o(S)V

    .line 8
    .line 9
    .line 10
    invoke-super {p0, p1}, Lb8/a;->b(Ld8/e;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p1, v0}, Ld8/g;->n(I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Ld8/g;->q(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Ld8/g;->h(I)V

    .line 21
    .line 22
    .line 23
    sget-object v0, Le8/a;->d:Le8/a;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Ld8/g;->a(Le8/a;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lg8/h;->u()[B

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lb8/a;->e()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    new-array v0, v0, [B

    .line 40
    .line 41
    invoke-virtual {p1, v0}, Ld8/g;->e([B)V

    .line 42
    .line 43
    .line 44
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
    invoke-virtual {p0}, Lb8/a;->g()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0}, Lb8/a;->e()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    sub-int/2addr v0, v1

    .line 13
    add-int/lit8 v0, v0, -0x18

    .line 14
    .line 15
    new-array v0, v0, [B

    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lg8/h;->v([B)V

    .line 18
    .line 19
    .line 20
    const/16 v0, 0x8

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ld8/d;->b(I)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lg8/h;->u()[B

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {p1, v0}, Ld8/d;->i([B)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lb8/a;->e()I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    invoke-virtual {p1, v0}, Ld8/d;->b(I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public u()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lg8/h;->i:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public v([B)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg8/h;->i:[B

    .line 2
    .line 3
    return-void
.end method
