.class public final LK/K;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/G0;


# instance fields
.field public Q:LK/B;

.field public T:F

.field public U:LV0/i0;

.field public V:LV0/f0;

.field public final W:LS0/c;


# direct methods
.method public constructor <init>(FLV0/i0;LV0/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LK/K;->T:F

    .line 5
    .line 6
    iput-object p2, p0, LK/K;->U:LV0/i0;

    .line 7
    .line 8
    iput-object p3, p0, LK/K;->V:LV0/f0;

    .line 9
    .line 10
    new-instance p1, LK/F;

    .line 11
    .line 12
    const/4 p2, 0x0

    .line 13
    invoke-direct {p1, p0, p2}, LK/F;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    new-instance p2, LS0/d;

    .line 17
    .line 18
    new-instance p3, LS0/f;

    .line 19
    .line 20
    invoke-direct {p3}, LS0/f;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-direct {p2, p3, p1}, LS0/d;-><init>(LS0/f;Loi/l;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0, p2}, Lo1/m;->r2(Lo1/j;)Lo1/j;

    .line 27
    .line 28
    .line 29
    iput-object p2, p0, LK/K;->W:LS0/c;

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 0

    .line 1
    iget-object p0, p0, LK/K;->V:LV0/f0;

    .line 2
    .line 3
    invoke-static {p1, p0}, Lw1/H;->o(Lw1/L;LV0/f0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g2()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final w()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
