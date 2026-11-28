.class public final Lx0/Q;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/G0;


# instance fields
.field public L:LSa/y;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final I0(Lw1/L;)V
    .locals 3

    .line 1
    sget-object v0, Lx0/l0;->a:Lx0/l0;

    .line 2
    .line 3
    new-instance v1, LCk/k0;

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    invoke-direct {v1, p1, v2}, LCk/k0;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    invoke-static {p0, v0, v1}, LR6/b;->i(Lo1/j;Ljava/lang/Object;Loi/l;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lx0/Q;->L:LSa/y;

    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-void
.end method

.method public final k2()V
    .locals 3

    .line 1
    sget-object v0, Lx0/l0;->a:Lx0/l0;

    .line 2
    .line 3
    new-instance v1, Lcom/apple/android/music/common/views/N0;

    .line 4
    .line 5
    const/4 v2, 0x6

    .line 6
    invoke-direct {v1, v2}, Lcom/apple/android/music/common/views/N0;-><init>(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {p0, v0, v1}, LR6/b;->i(Lo1/j;Ljava/lang/Object;Loi/l;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
