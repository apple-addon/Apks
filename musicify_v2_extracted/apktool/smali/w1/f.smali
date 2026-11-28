.class public final Lw1/f;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/G0;


# instance fields
.field public L:Z

.field public final M:Z

.field public Q:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "-",
            "Lw1/L;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO0/i$c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p2, p0, Lw1/f;->L:Z

    .line 5
    .line 6
    iput-boolean p3, p0, Lw1/f;->M:Z

    .line 7
    .line 8
    iput-object p1, p0, Lw1/f;->Q:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lw1/f;->Q:Loi/l;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final T()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lw1/f;->M:Z

    .line 2
    .line 3
    return p0
.end method

.method public final X1()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lw1/f;->L:Z

    .line 2
    .line 3
    return p0
.end method
