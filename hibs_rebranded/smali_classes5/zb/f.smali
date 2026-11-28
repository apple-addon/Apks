.class public Lzb/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/k;


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:[B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public d()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lzb/f;->e:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/f;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public g([BII)I
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    invoke-static {p1, p2}, LFb/a;->b([BI)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lzb/f;->a:I

    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x4

    .line 8
    .line 9
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iput v0, p0, Lzb/f;->b:I

    .line 14
    .line 15
    add-int/lit8 v0, p2, 0x8

    .line 16
    .line 17
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iput v0, p0, Lzb/f;->c:I

    .line 22
    .line 23
    add-int/lit8 v0, p2, 0xc

    .line 24
    .line 25
    invoke-static {p1, v0}, LFb/a;->b([BI)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iput v0, p0, Lzb/f;->d:I

    .line 30
    .line 31
    add-int/lit8 v0, p2, 0x10

    .line 32
    .line 33
    add-int/lit8 p3, p3, -0x10

    .line 34
    .line 35
    new-array p3, p3, [B

    .line 36
    .line 37
    iput-object p3, p0, Lzb/f;->e:[B

    .line 38
    .line 39
    array-length v1, p3

    .line 40
    if-lez v1, :cond_0

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    array-length v2, p3

    .line 44
    invoke-static {p1, v0, p3, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 45
    .line 46
    .line 47
    :cond_0
    sub-int/2addr v0, p2

    .line 48
    return v0
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/f;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public i()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/f;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public k()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/f;->b:I

    .line 2
    .line 3
    return v0
.end method
