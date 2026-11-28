.class final LK/v;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LK/y;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LK/v;",
        "Lo1/Y;",
        "LK/y;",
        "foundation"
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
.field public final a:J

.field public final b:LV0/v;

.field public final c:F

.field public final d:LV0/f0;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(JLV0/S;LV0/f0;Lp1/G0$a;I)V
    .locals 0

    and-int/lit8 p5, p6, 0x1

    if-eqz p5, :cond_0

    .line 1
    sget-wide p1, LV0/y;->i:J

    :cond_0
    and-int/lit8 p5, p6, 0x2

    if-eqz p5, :cond_1

    const/4 p3, 0x0

    .line 2
    :cond_1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 3
    iput-wide p1, p0, LK/v;->a:J

    .line 4
    iput-object p3, p0, LK/v;->b:LV0/v;

    const/high16 p1, 0x3f800000    # 1.0f

    .line 5
    iput p1, p0, LK/v;->c:F

    .line 6
    iput-object p4, p0, LK/v;->d:LV0/f0;

    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 3

    .line 1
    new-instance v0, LK/y;

    .line 2
    .line 3
    invoke-direct {v0}, LO0/i$c;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-wide v1, p0, LK/v;->a:J

    .line 7
    .line 8
    iput-wide v1, v0, LK/y;->L:J

    .line 9
    .line 10
    iget-object v1, p0, LK/v;->b:LV0/v;

    .line 11
    .line 12
    iput-object v1, v0, LK/y;->M:LV0/v;

    .line 13
    .line 14
    iget v1, p0, LK/v;->c:F

    .line 15
    .line 16
    iput v1, v0, LK/y;->Q:F

    .line 17
    .line 18
    iget-object p0, p0, LK/v;->d:LV0/f0;

    .line 19
    .line 20
    iput-object p0, v0, LK/y;->T:LV0/f0;

    .line 21
    .line 22
    const-wide v1, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    iput-wide v1, v0, LK/y;->U:J

    .line 28
    .line 29
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 2

    .line 1
    check-cast p1, LK/y;

    .line 2
    .line 3
    iget-wide v0, p0, LK/v;->a:J

    .line 4
    .line 5
    iput-wide v0, p1, LK/y;->L:J

    .line 6
    .line 7
    iget-object v0, p0, LK/v;->b:LV0/v;

    .line 8
    .line 9
    iput-object v0, p1, LK/y;->M:LV0/v;

    .line 10
    .line 11
    iget v0, p0, LK/v;->c:F

    .line 12
    .line 13
    iput v0, p1, LK/y;->Q:F

    .line 14
    .line 15
    iget-object v0, p1, LK/y;->T:LV0/f0;

    .line 16
    .line 17
    iget-object p0, p0, LK/v;->d:LV0/f0;

    .line 18
    .line 19
    invoke-static {v0, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    iput-object p0, p1, LK/y;->T:LV0/f0;

    .line 26
    .line 27
    invoke-static {p1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {p0}, Lo1/E;->Q()V

    .line 32
    .line 33
    .line 34
    :cond_0
    invoke-static {p1}, Lo1/s;->a(Lo1/r;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    instance-of v0, p1, LK/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LK/v;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p1, 0x0

    .line 9
    :goto_0
    const/4 v0, 0x0

    .line 10
    if-nez p1, :cond_1

    .line 11
    .line 12
    return v0

    .line 13
    :cond_1
    iget-wide v1, p0, LK/v;->a:J

    .line 14
    .line 15
    iget-wide v3, p1, LK/v;->a:J

    .line 16
    .line 17
    invoke-static {v1, v2, v3, v4}, LV0/y;->c(JJ)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget-object v1, p0, LK/v;->b:LV0/v;

    .line 24
    .line 25
    iget-object v2, p1, LK/v;->b:LV0/v;

    .line 26
    .line 27
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    iget v1, p0, LK/v;->c:F

    .line 34
    .line 35
    iget v2, p1, LK/v;->c:F

    .line 36
    .line 37
    cmpg-float v1, v1, v2

    .line 38
    .line 39
    if-nez v1, :cond_2

    .line 40
    .line 41
    iget-object p0, p0, LK/v;->d:LV0/f0;

    .line 42
    .line 43
    iget-object p1, p1, LK/v;->d:LV0/f0;

    .line 44
    .line 45
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    const/4 p0, 0x1

    .line 52
    return p0

    .line 53
    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    sget v0, LV0/y;->j:I

    .line 2
    .line 3
    iget-wide v0, p0, LK/v;->a:J

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    mul-int/2addr v0, v1

    .line 12
    iget-object v2, p0, LK/v;->b:LV0/v;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v2, 0x0

    .line 22
    :goto_0
    add-int/2addr v0, v2

    .line 23
    mul-int/2addr v0, v1

    .line 24
    iget v2, p0, LK/v;->c:F

    .line 25
    .line 26
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object p0, p0, LK/v;->d:LV0/f0;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    add-int/2addr p0, v0

    .line 37
    return p0
.end method
