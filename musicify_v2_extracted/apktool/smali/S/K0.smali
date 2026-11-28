.class final LS/K0;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LS/Q0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LS/K0;",
        "Lo1/Y;",
        "LS/Q0;",
        "foundation-layout"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:Z

.field public final f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lp1/I0;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(FFFFLoi/l;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    iput p1, p0, LS/K0;->a:F

    .line 3
    iput p2, p0, LS/K0;->b:F

    .line 4
    iput p3, p0, LS/K0;->c:F

    .line 5
    iput p4, p0, LS/K0;->d:F

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LS/K0;->e:Z

    .line 7
    iput-object p5, p0, LS/K0;->f:Loi/l;

    const/4 p0, 0x0

    cmpl-float p5, p1, p0

    const/4 v1, 0x0

    if-gez p5, :cond_1

    .line 8
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move p1, v1

    goto :goto_1

    :cond_1
    :goto_0
    move p1, v0

    :goto_1
    cmpl-float p5, p2, p0

    if-gez p5, :cond_3

    .line 9
    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_2

    :cond_2
    move p2, v1

    goto :goto_3

    :cond_3
    :goto_2
    move p2, v0

    :goto_3
    and-int/2addr p1, p2

    cmpl-float p2, p3, p0

    if-gez p2, :cond_5

    .line 10
    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    move-result p2

    if-eqz p2, :cond_4

    goto :goto_4

    :cond_4
    move p2, v1

    goto :goto_5

    :cond_5
    :goto_4
    move p2, v0

    :goto_5
    and-int/2addr p1, p2

    cmpl-float p0, p4, p0

    if-gez p0, :cond_7

    .line 11
    invoke-static {p4}, Ljava/lang/Float;->isNaN(F)Z

    move-result p0

    if-eqz p0, :cond_6

    goto :goto_6

    :cond_6
    move v0, v1

    :cond_7
    :goto_6
    and-int p0, p1, v0

    if-nez p0, :cond_8

    .line 12
    const-string p0, "Padding must be non-negative"

    .line 13
    invoke-static {p0}, LT/a;->a(Ljava/lang/String;)V

    :cond_8
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 2

    .line 1
    new-instance v0, LS/Q0;

    .line 2
    .line 3
    invoke-direct {v0}, LO0/i$c;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, LS/K0;->a:F

    .line 7
    .line 8
    iput v1, v0, LS/Q0;->L:F

    .line 9
    .line 10
    iget v1, p0, LS/K0;->b:F

    .line 11
    .line 12
    iput v1, v0, LS/Q0;->M:F

    .line 13
    .line 14
    iget v1, p0, LS/K0;->c:F

    .line 15
    .line 16
    iput v1, v0, LS/Q0;->Q:F

    .line 17
    .line 18
    iget v1, p0, LS/K0;->d:F

    .line 19
    .line 20
    iput v1, v0, LS/Q0;->T:F

    .line 21
    .line 22
    iget-boolean p0, p0, LS/K0;->e:Z

    .line 23
    .line 24
    iput-boolean p0, v0, LS/Q0;->U:Z

    .line 25
    .line 26
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 1

    .line 1
    check-cast p1, LS/Q0;

    .line 2
    .line 3
    iget v0, p0, LS/K0;->a:F

    .line 4
    .line 5
    iput v0, p1, LS/Q0;->L:F

    .line 6
    .line 7
    iget v0, p0, LS/K0;->b:F

    .line 8
    .line 9
    iput v0, p1, LS/Q0;->M:F

    .line 10
    .line 11
    iget v0, p0, LS/K0;->c:F

    .line 12
    .line 13
    iput v0, p1, LS/Q0;->Q:F

    .line 14
    .line 15
    iget v0, p0, LS/K0;->d:F

    .line 16
    .line 17
    iput v0, p1, LS/Q0;->T:F

    .line 18
    .line 19
    iget-boolean p0, p0, LS/K0;->e:Z

    .line 20
    .line 21
    iput-boolean p0, p1, LS/Q0;->U:Z

    .line 22
    .line 23
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, LS/K0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LS/K0;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    if-nez p1, :cond_1

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_1
    iget v0, p0, LS/K0;->a:F

    .line 13
    .line 14
    iget v1, p1, LS/K0;->a:F

    .line 15
    .line 16
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget v0, p0, LS/K0;->b:F

    .line 23
    .line 24
    iget v1, p1, LS/K0;->b:F

    .line 25
    .line 26
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget v0, p0, LS/K0;->c:F

    .line 33
    .line 34
    iget v1, p1, LS/K0;->c:F

    .line 35
    .line 36
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    iget v0, p0, LS/K0;->d:F

    .line 43
    .line 44
    iget v1, p1, LS/K0;->d:F

    .line 45
    .line 46
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_2

    .line 51
    .line 52
    iget-boolean p0, p0, LS/K0;->e:Z

    .line 53
    .line 54
    iget-boolean p1, p1, LS/K0;->e:Z

    .line 55
    .line 56
    if-ne p0, p1, :cond_2

    .line 57
    .line 58
    const/4 p0, 0x1

    .line 59
    return p0

    .line 60
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 61
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, LS/K0;->a:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, LS/K0;->b:F

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, LS/K0;->c:F

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget v2, p0, LS/K0;->d:F

    .line 23
    .line 24
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-boolean p0, p0, LS/K0;->e:Z

    .line 29
    .line 30
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    add-int/2addr p0, v0

    .line 35
    return p0
.end method
