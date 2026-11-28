.class public Lzb/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/k;


# instance fields
.field public a:[B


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
    iget-object v0, p0, Lzb/g;->a:[B

    .line 2
    .line 3
    return-object v0
.end method

.method public g([BII)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Llb/h;
        }
    .end annotation

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    if-lt p3, v0, :cond_0

    .line 4
    .line 5
    new-array p3, v0, [B

    .line 6
    .line 7
    iput-object p3, p0, Lzb/g;->a:[B

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p1, p2, p3, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 p3, p2, 0x18

    .line 14
    .line 15
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 16
    .line 17
    .line 18
    add-int/lit8 p1, p2, 0x1c

    .line 19
    .line 20
    sub-int/2addr p1, p2

    .line 21
    return p1

    .line 22
    :cond_0
    new-instance p1, Llb/h;

    .line 23
    .line 24
    const-string p2, "Invalid resume key"

    .line 25
    .line 26
    invoke-direct {p1, p2}, Llb/h;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p1
.end method
