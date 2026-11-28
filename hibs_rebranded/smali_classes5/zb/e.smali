.class public Lzb/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/p;


# instance fields
.field public final a:[B

.field public final b:[Lzb/d;


# direct methods
.method public varargs constructor <init>([B[Lzb/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lzb/e;->a:[B

    .line 5
    .line 6
    iput-object p2, p0, Lzb/e;->b:[Lzb/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public k([BI)I
    .locals 5

    .line 1
    iget-object v0, p0, Lzb/e;->a:[B

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v0, v2, p1, p2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 7
    .line 8
    .line 9
    add-int/lit8 v0, p2, 0x18

    .line 10
    .line 11
    iget-object v1, p0, Lzb/e;->b:[Lzb/d;

    .line 12
    .line 13
    array-length v1, v1

    .line 14
    int-to-long v3, v1

    .line 15
    invoke-static {v3, v4, p1, v0}, LFb/a;->g(J[BI)V

    .line 16
    .line 17
    .line 18
    add-int/lit8 v0, p2, 0x20

    .line 19
    .line 20
    iget-object v1, p0, Lzb/e;->b:[Lzb/d;

    .line 21
    .line 22
    array-length v3, v1

    .line 23
    :goto_0
    if-ge v2, v3, :cond_0

    .line 24
    .line 25
    aget-object v4, v1, v2

    .line 26
    .line 27
    invoke-virtual {v4, p1, v0}, Lzb/d;->k([BI)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    add-int/2addr v0, v4

    .line 32
    add-int/lit8 v2, v2, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    sub-int/2addr v0, p2

    .line 36
    return v0
.end method

.method public size()I
    .locals 1

    .line 1
    iget-object v0, p0, Lzb/e;->b:[Lzb/d;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    mul-int/lit8 v0, v0, 0x18

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x20

    .line 7
    .line 8
    return v0
.end method
