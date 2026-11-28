.class public Lzb/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/p;


# instance fields
.field public a:I

.field public b:[B

.field public c:I

.field public d:[I


# direct methods
.method public constructor <init>(I[BI[I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lzb/h;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lzb/h;->b:[B

    .line 7
    .line 8
    iput p3, p0, Lzb/h;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lzb/h;->d:[I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public k([BI)I
    .locals 6

    .line 1
    iget v0, p0, Lzb/h;->a:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1, p1, p2}, LFb/a;->g(J[BI)V

    .line 5
    .line 6
    .line 7
    add-int/lit8 v0, p2, 0x4

    .line 8
    .line 9
    iget-object v1, p0, Lzb/h;->b:[B

    .line 10
    .line 11
    const/16 v2, 0x10

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {v1, v3, p1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 15
    .line 16
    .line 17
    add-int/lit8 v0, p2, 0x14

    .line 18
    .line 19
    iget v1, p0, Lzb/h;->c:I

    .line 20
    .line 21
    int-to-long v1, v1

    .line 22
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 23
    .line 24
    .line 25
    add-int/lit8 v0, p2, 0x16

    .line 26
    .line 27
    iget-object v1, p0, Lzb/h;->d:[I

    .line 28
    .line 29
    array-length v1, v1

    .line 30
    int-to-long v1, v1

    .line 31
    invoke-static {v1, v2, p1, v0}, LFb/a;->f(J[BI)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v0, p2, 0x18

    .line 35
    .line 36
    iget-object v1, p0, Lzb/h;->d:[I

    .line 37
    .line 38
    array-length v2, v1

    .line 39
    :goto_0
    if-ge v3, v2, :cond_0

    .line 40
    .line 41
    aget v4, v1, v3

    .line 42
    .line 43
    int-to-long v4, v4

    .line 44
    invoke-static {v4, v5, p1, v0}, LFb/a;->f(J[BI)V

    .line 45
    .line 46
    .line 47
    add-int/lit8 v0, v0, 0x2

    .line 48
    .line 49
    add-int/lit8 v3, v3, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    sub-int/2addr v0, p2

    .line 53
    return v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lzb/h;->d:[I

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    mul-int/lit8 v0, v0, 0x2

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x18

    .line 7
    .line 8
    return v0
.end method
