.class public LEb/a;
.super Lvb/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvb/c<",
        "LEb/b;",
        ">;"
    }
.end annotation


# instance fields
.field public V1:I

.field public b2:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ldb/i;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, p1, v0}, Lvb/c;-><init>(Ldb/i;I)V

    .line 3
    .line 4
    .line 5
    iput-object p2, p0, LEb/a;->b2:Ljava/lang/String;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public M0([BI)I
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public W0([BI)I
    .locals 5

    .line 1
    const-wide/16 v0, 0x9

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->f(J[BI)V

    .line 4
    .line 5
    .line 6
    iget v0, p0, LEb/a;->V1:I

    .line 7
    .line 8
    int-to-long v0, v0

    .line 9
    add-int/lit8 v2, p2, 0x2

    .line 10
    .line 11
    invoke-static {v0, v1, p1, v2}, LFb/a;->f(J[BI)V

    .line 12
    .line 13
    .line 14
    add-int/lit8 v0, p2, 0x4

    .line 15
    .line 16
    iget-object v1, p0, LEb/a;->b2:Ljava/lang/String;

    .line 17
    .line 18
    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_16LE:Ljava/nio/charset/Charset;

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    array-length v2, v1

    .line 25
    int-to-long v2, v2

    .line 26
    add-int/lit8 v4, p2, 0x6

    .line 27
    .line 28
    invoke-static {v2, v3, p1, v4}, LFb/a;->f(J[BI)V

    .line 29
    .line 30
    .line 31
    add-int/lit8 v2, p2, 0x8

    .line 32
    .line 33
    invoke-virtual {p0}, Lvb/b;->A0()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    sub-int v3, v2, v3

    .line 38
    .line 39
    int-to-long v3, v3

    .line 40
    invoke-static {v3, v4, p1, v0}, LFb/a;->f(J[BI)V

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x0

    .line 44
    array-length v3, v1

    .line 45
    invoke-static {v1, v0, p1, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 46
    .line 47
    .line 48
    array-length p1, v1

    .line 49
    add-int/2addr v2, p1

    .line 50
    sub-int/2addr v2, p2

    .line 51
    return v2
.end method

.method public bridge synthetic Y0(Ldb/d;Lvb/c;)Lvb/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LEb/a;->e1(Ldb/d;Lvb/c;)LEb/b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public e1(Ldb/d;Lvb/c;)LEb/b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldb/d;",
            "Lvb/c<",
            "LEb/b;",
            ">;)",
            "LEb/b;"
        }
    .end annotation

    .line 1
    new-instance p2, LEb/b;

    .line 2
    .line 3
    invoke-interface {p1}, Ldb/d;->b()Ldb/i;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p2, p1}, LEb/b;-><init>(Ldb/i;)V

    .line 8
    .line 9
    .line 10
    return-object p2
.end method

.method public p0(Lvb/b;)Z
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    invoke-virtual {p1, v0}, Lvb/b;->T0(I)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0, p1}, Lvb/b;->p0(Lvb/b;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, LEb/a;->b2:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x2

    .line 8
    .line 9
    add-int/lit8 v0, v0, 0x48

    .line 10
    .line 11
    invoke-static {v0}, Lvb/b;->U0(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method
