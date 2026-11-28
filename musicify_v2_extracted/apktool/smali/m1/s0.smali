.class final Lm1/s0;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "Lm1/t0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Lm1/s0;",
        "Lo1/Y;",
        "Lm1/t0;",
        "ui"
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
.field public final a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LO1/l;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LO1/l;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm1/s0;->a:Loi/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 1

    .line 1
    new-instance v0, Lm1/t0;

    .line 2
    .line 3
    iget-object p0, p0, Lm1/s0;->a:Loi/l;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lm1/t0;-><init>(Loi/l;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 6

    .line 1
    check-cast p1, Lm1/t0;

    .line 2
    .line 3
    iget-object p0, p0, Lm1/s0;->a:Loi/l;

    .line 4
    .line 5
    iput-object p0, p1, Lm1/t0;->L:Loi/l;

    .line 6
    .line 7
    const/high16 p0, -0x80000000

    .line 8
    .line 9
    int-to-long v0, p0

    .line 10
    const/16 p0, 0x20

    .line 11
    .line 12
    shl-long v2, v0, p0

    .line 13
    .line 14
    const-wide v4, 0xffffffffL

    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    and-long/2addr v0, v4

    .line 20
    or-long/2addr v0, v2

    .line 21
    iput-wide v0, p1, Lm1/t0;->Q:J

    .line 22
    .line 23
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lm1/s0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lm1/s0;

    .line 12
    .line 13
    iget-object p1, p1, Lm1/s0;->a:Loi/l;

    .line 14
    .line 15
    iget-object p0, p0, Lm1/s0;->a:Loi/l;

    .line 16
    .line 17
    if-ne p0, p1, :cond_2

    .line 18
    .line 19
    return v0

    .line 20
    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lm1/s0;->a:Loi/l;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
