.class public abstract Lׅ/i40;
.super Lׅ/ce;
.source "_"


# instance fields
.field public final B:F

.field public А:F


# direct methods
.method public constructor <init>(Lׅ/y10;Lׅ/l30;F)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lׅ/ce;-><init>(Lׅ/y10;)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, Lׅ/i40;->B:F

    .line 5
    .line 6
    if-eqz p2, :cond_1

    .line 7
    .line 8
    iget p1, p2, Lׅ/l30;->X:I

    .line 9
    .line 10
    add-int/lit8 p1, p1, 0x1

    .line 11
    .line 12
    iput p1, p2, Lׅ/l30;->X:I

    .line 13
    .line 14
    iget-object p1, p2, Lׅ/l30;->A:Ljava/nio/MappedByteBuffer;

    .line 15
    .line 16
    if-eqz p1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    invoke-virtual {p1}, Ljava/nio/Buffer;->limit()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    add-int/lit8 v0, v0, -0x8

    .line 27
    .line 28
    if-le p2, v0, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getFloat()F

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    :cond_1
    :goto_0
    iput p3, p0, Lׅ/i40;->А:F

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final x()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i40;->А:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final y()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i40;->B:F

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lׅ/i40;->у(F)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Х(Ljava/lang/Object;)V
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/Float;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Float;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-eqz p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iget p1, p0, Lׅ/i40;->B:F

    .line 17
    .line 18
    :goto_1
    invoke-virtual {p0, p1}, Lׅ/i40;->у(F)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final у(F)V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/i40;->А:F

    .line 2
    .line 3
    cmpg-float v0, v0, p1

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput p1, p0, Lׅ/i40;->А:F

    .line 9
    .line 10
    iget-object p1, p0, Lׅ/ce;->В:Lׅ/y10;

    .line 11
    .line 12
    invoke-virtual {p1}, Lׅ/y10;->А()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public х(F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/i40;->у(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
