.class final LH/X0;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LH/Y0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LH/X0;",
        "Lo1/Y;",
        "LH/Y0;",
        "animation"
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
.field public final a:LI/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/E<",
            "LO1/l;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LO0/e;


# direct methods
.method public constructor <init>(LI/E;)V
    .locals 1

    .line 1
    sget-object v0, LO0/c$a;->a:LO0/e;

    .line 2
    .line 3
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LH/X0;->a:LI/E;

    .line 7
    .line 8
    iput-object v0, p0, LH/X0;->b:LO0/e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 2

    .line 1
    new-instance v0, LH/Y0;

    .line 2
    .line 3
    iget-object v1, p0, LH/X0;->a:LI/E;

    .line 4
    .line 5
    iget-object p0, p0, LH/X0;->b:LO0/e;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, LH/Y0;-><init>(LI/l;LO0/e;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 1

    .line 1
    check-cast p1, LH/Y0;

    .line 2
    .line 3
    iget-object v0, p0, LH/X0;->a:LI/E;

    .line 4
    .line 5
    iput-object v0, p1, LH/Y0;->L:LI/l;

    .line 6
    .line 7
    iget-object p0, p0, LH/X0;->b:LO0/e;

    .line 8
    .line 9
    iput-object p0, p1, LH/Y0;->M:LO0/e;

    .line 10
    .line 11
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, LH/X0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LH/X0;

    .line 6
    .line 7
    iget-object v0, p1, LH/X0;->a:LI/E;

    .line 8
    .line 9
    iget-object v1, p0, LH/X0;->a:LI/E;

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p1, p1, LH/X0;->b:LO0/e;

    .line 18
    .line 19
    iget-object p0, p0, LH/X0;->b:LO0/e;

    .line 20
    .line 21
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    return p0

    .line 29
    :cond_0
    const/4 p0, 0x0

    .line 30
    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LH/X0;->a:LI/E;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object p0, p0, LH/X0;->b:LO0/e;

    .line 10
    .line 11
    invoke-virtual {p0}, LO0/e;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    add-int/2addr p0, v0

    .line 16
    mul-int/lit8 p0, p0, 0x1f

    .line 17
    .line 18
    return p0
.end method
