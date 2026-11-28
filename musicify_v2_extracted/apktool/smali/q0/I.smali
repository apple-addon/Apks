.class public final Lq0/I;
.super Lo1/m;
.source "MusicApp"

# interfaces
.implements Lo1/h;
.implements Lo1/k0;


# instance fields
.field public final Q:LQ/k;

.field public final T:Z

.field public final U:F

.field public final V:LV0/C;

.field public W:Lv0/a;


# direct methods
.method public constructor <init>(LQ/k;ZLV0/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/m;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lq0/I;->Q:LQ/k;

    .line 5
    .line 6
    iput-boolean p2, p0, Lq0/I;->T:Z

    .line 7
    .line 8
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 9
    .line 10
    iput p1, p0, Lq0/I;->U:F

    .line 11
    .line 12
    iput-object p3, p0, Lq0/I;->V:LV0/C;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final j2()V
    .locals 2

    .line 1
    new-instance v0, LN5/B;

    .line 2
    .line 3
    const/16 v1, 0xe

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, v0}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final u0()V
    .locals 2

    .line 1
    new-instance v0, LN5/B;

    .line 2
    .line 3
    const/16 v1, 0xe

    .line 4
    .line 5
    invoke-direct {v0, p0, v1}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, v0}, Lo1/l0;->a(LO0/i$c;Loi/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
