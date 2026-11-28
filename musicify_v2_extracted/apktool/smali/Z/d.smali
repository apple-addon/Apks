.class public final LZ/d;
.super LK/V;
.source "MusicApp"


# instance fields
.field public p0:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final u2(Lw1/L;)V
    .locals 3

    .line 1
    iget-boolean p0, p0, LZ/d;->p0:Z

    .line 2
    .line 3
    sget-object v0, Lw1/H;->a:[Lvi/l;

    .line 4
    .line 5
    sget-object v0, Lw1/D;->I:Lw1/K;

    .line 6
    .line 7
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 8
    .line 9
    const/16 v2, 0x16

    .line 10
    .line 11
    aget-object v1, v1, v2

    .line 12
    .line 13
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p1, v0, p0}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
