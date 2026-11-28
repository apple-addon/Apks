.class public final Lׅ/iv;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public А:I

.field public В:I

.field public х:Z


# virtual methods
.method public final В()I
    .locals 3

    .line 1
    iget v0, p0, Lׅ/iv;->А:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/iv;->В:I

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lׅ/iv;->A:I

    .line 7
    .line 8
    iget v2, p0, Lׅ/iv;->B:I

    .line 9
    .line 10
    sub-int/2addr v1, v2

    .line 11
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method
