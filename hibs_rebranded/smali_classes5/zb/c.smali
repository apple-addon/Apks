.class public Lzb/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/k;


# instance fields
.field public a:I

.field public b:I

.field public c:I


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
.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/c;->b:I

    .line 2
    .line 3
    return v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/c;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public g([BII)I
    .locals 0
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
    iput p3, p0, Lzb/c;->a:I

    .line 6
    .line 7
    add-int/lit8 p3, p2, 0x4

    .line 8
    .line 9
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    iput p3, p0, Lzb/c;->b:I

    .line 14
    .line 15
    add-int/lit8 p3, p2, 0x8

    .line 16
    .line 17
    invoke-static {p1, p3}, LFb/a;->b([BI)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iput p1, p0, Lzb/c;->c:I

    .line 22
    .line 23
    add-int/lit8 p1, p2, 0xc

    .line 24
    .line 25
    sub-int/2addr p1, p2

    .line 26
    return p1
.end method

.method public h()I
    .locals 1

    .line 1
    iget v0, p0, Lzb/c;->c:I

    .line 2
    .line 3
    return v0
.end method
