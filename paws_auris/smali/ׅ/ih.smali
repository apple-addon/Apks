.class public abstract Lׅ/ih;
.super Lׅ/ce;
.source "_"


# instance fields
.field public final B:Z

.field public А:Z


# direct methods
.method public constructor <init>(Lׅ/k30;Lׅ/x40;Z)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lׅ/ce;-><init>(Lׅ/k30;)V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lׅ/ih;->B:Z

    .line 5
    .line 6
    if-eqz p2, :cond_2

    .line 7
    .line 8
    iget p1, p2, Lׅ/x40;->X:I

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    add-int/2addr p1, v0

    .line 12
    iput p1, p2, Lׅ/x40;->X:I

    .line 13
    .line 14
    iget-object p1, p2, Lׅ/x40;->A:Ljava/nio/MappedByteBuffer;

    .line 15
    .line 16
    if-eqz p1, :cond_2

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
    move-result v1

    .line 26
    add-int/lit8 v1, v1, -0x8

    .line 27
    .line 28
    if-le p2, v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-ne p1, v0, :cond_1

    .line 36
    .line 37
    const/4 p3, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 p3, 0x0

    .line 40
    :cond_2
    :goto_0
    iput-boolean p3, p0, Lׅ/ih;->А:Z

    .line 41
    .line 42
    return-void
.end method


# virtual methods
.method public X(Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lׅ/ih;->у(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final x()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ih;->А:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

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
    iget-boolean v0, p0, Lׅ/ih;->B:Z

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lׅ/ih;->у(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final Х(Ljava/lang/Object;)V
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Boolean;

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
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iget-boolean p1, p0, Lׅ/ih;->B:Z

    .line 17
    .line 18
    :goto_1
    invoke-virtual {p0, p1}, Lׅ/ih;->у(Z)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final у(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lׅ/ih;->А:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput-boolean p1, p0, Lׅ/ih;->А:Z

    .line 6
    .line 7
    iget-object p1, p0, Lׅ/ce;->В:Lׅ/k30;

    .line 8
    .line 9
    invoke-virtual {p1}, Lׅ/k30;->А()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method
