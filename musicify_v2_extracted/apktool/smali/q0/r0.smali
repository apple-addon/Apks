.class public final Lq0/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LK/I0;


# instance fields
.field public final a:Z

.field public final b:J


# direct methods
.method public constructor <init>(JZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, Lq0/r0;->a:Z

    .line 5
    .line 6
    iput-wide p1, p0, Lq0/r0;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LQ/k;)Lo1/j;
    .locals 2

    .line 1
    new-instance v0, Lq0/r0$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lq0/r0$a;-><init>(Lq0/r0;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lq0/I;

    .line 7
    .line 8
    iget-boolean p0, p0, Lq0/r0;->a:Z

    .line 9
    .line 10
    invoke-direct {v1, p1, p0, v0}, Lq0/I;-><init>(LQ/k;ZLV0/C;)V

    .line 11
    .line 12
    .line 13
    return-object v1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    return p0

    .line 5
    :cond_0
    instance-of v0, p1, Lq0/r0;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_1
    check-cast p1, Lq0/r0;

    .line 11
    .line 12
    iget-boolean v0, p1, Lq0/r0;->a:Z

    .line 13
    .line 14
    iget-boolean v1, p0, Lq0/r0;->a:Z

    .line 15
    .line 16
    if-eq v1, v0, :cond_2

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_2
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 20
    .line 21
    invoke-static {v0, v0}, LO1/f;->e(FF)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    :goto_0
    const/4 p0, 0x0

    .line 28
    return p0

    .line 29
    :cond_3
    iget-wide v0, p0, Lq0/r0;->b:J

    .line 30
    .line 31
    iget-wide p0, p1, Lq0/r0;->b:J

    .line 32
    .line 33
    invoke-static {v0, v1, p0, p1}, LV0/y;->c(JJ)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lq0/r0;->a:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 10
    .line 11
    const/16 v2, 0x3c1

    .line 12
    .line 13
    invoke-static {v1, v0, v2}, LF9/g;->b(FII)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    sget v1, LV0/y;->j:I

    .line 18
    .line 19
    iget-wide v1, p0, Lq0/r0;->b:J

    .line 20
    .line 21
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    add-int/2addr p0, v0

    .line 26
    return p0
.end method
