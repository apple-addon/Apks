.class public final Lׅ/tz0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public B:I

.field public А:I

.field public В:[Ljava/lang/Object;

.field public Х:I

.field public х:I


# virtual methods
.method public final В()Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Lׅ/tz0;->B:I

    .line 2
    .line 3
    iget v1, p0, Lׅ/tz0;->Х:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_0

    .line 7
    .line 8
    return-object v2

    .line 9
    :cond_0
    iget v1, p0, Lׅ/tz0;->А:I

    .line 10
    .line 11
    add-int/lit8 v3, v1, 0x1

    .line 12
    .line 13
    iput v3, p0, Lׅ/tz0;->А:I

    .line 14
    .line 15
    iget v3, p0, Lׅ/tz0;->х:I

    .line 16
    .line 17
    and-int/2addr v1, v3

    .line 18
    iget-object v3, p0, Lׅ/tz0;->В:[Ljava/lang/Object;

    .line 19
    .line 20
    aget-object v4, v3, v1

    .line 21
    .line 22
    aput-object v2, v3, v1

    .line 23
    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    iput v0, p0, Lׅ/tz0;->B:I

    .line 27
    .line 28
    return-object v4
.end method
