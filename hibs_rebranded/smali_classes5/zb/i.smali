.class public Lzb/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/k;


# instance fields
.field public a:I

.field public b:[B

.field public c:I

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x10

    .line 5
    .line 6
    new-array v0, v0, [B

    .line 7
    .line 8
    iput-object v0, p0, Lzb/i;->b:[B

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/i;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/i;->d:I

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
    move-result p3

    .line 5
    iput p3, p0, Lzb/i;->a:I

    .line 6
    .line 7
    add-int/lit8 p3, p2, 0x4

    .line 8
    .line 9
    iget-object v0, p0, Lzb/i;->b:[B

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/16 v2, 0x10

    .line 13
    .line 14
    invoke-static {p1, p3, v0, v1, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 p3, p2, 0x14

    .line 18
    .line 19
    invoke-static {p1, p3}, LFb/a;->a([BI)I

    .line 20
    .line 21
    .line 22
    move-result p3

    .line 23
    iput p3, p0, Lzb/i;->c:I

    .line 24
    .line 25
    add-int/lit8 p3, p2, 0x16

    .line 26
    .line 27
    invoke-static {p1, p3}, LFb/a;->a([BI)I

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    iput p1, p0, Lzb/i;->d:I

    .line 32
    .line 33
    add-int/lit8 p1, p2, 0x18

    .line 34
    .line 35
    sub-int/2addr p1, p2

    .line 36
    return p1
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/i;->c:I

    .line 2
    .line 3
    return v0
.end method

.method public i()[B
    .locals 1

    .line 1
    iget-object v0, p0, Lzb/i;->b:[B

    .line 2
    .line 3
    return-object v0
.end method
