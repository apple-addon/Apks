.class public final Lx0/j0;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/L0;
.implements Lo1/G0;


# instance fields
.field public L:Lx0/z;

.field public M:Z

.field public final Q:Lx0/l0;


# direct methods
.method public constructor <init>(Lx0/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/j0;->L:Lx0/z;

    .line 5
    .line 6
    sget-object p1, Lx0/l0;->a:Lx0/l0;

    .line 7
    .line 8
    iput-object p1, p0, Lx0/j0;->Q:Lx0/l0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lx0/j0;->M:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lx0/j0;->L:Lx0/z;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lx0/z;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public final X1()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final x()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lx0/j0;->Q:Lx0/l0;

    .line 2
    .line 3
    return-object p0
.end method
