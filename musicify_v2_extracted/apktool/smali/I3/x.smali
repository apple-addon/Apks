.class public final synthetic LI3/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LC3/w$b;
.implements LJ4/a3$g;
.implements LVe/g;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI3/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Lz3/q;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LI3/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/e1;

    .line 6
    .line 7
    invoke-virtual {p0}, LJ4/e1;->t0()LJ4/B;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    new-instance v0, Lz3/F$b;

    .line 12
    .line 13
    invoke-direct {v0, p2}, Lz3/F$b;-><init>(Lz3/q;)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, p0, v0}, Lz3/F$c;->onEvents(Lz3/F;Lz3/F$b;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LI3/x;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LI3/x;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/lang/Throwable;

    .line 9
    .line 10
    check-cast v0, Lcom/apple/android/music/utils/C;

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/apple/android/music/utils/C;->a()V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p1, Ljava/lang/Throwable;

    .line 17
    .line 18
    sget-object p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 19
    .line 20
    const-string p0, "throwable"

    .line 21
    .line 22
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    check-cast v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 26
    .line 27
    const/4 p0, 0x1

    .line 28
    iput-boolean p0, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->n0:Z

    .line 29
    .line 30
    iget-object p0, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 31
    .line 32
    if-eqz p0, :cond_0

    .line 33
    .line 34
    iget-boolean p0, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->m0:Z

    .line 35
    .line 36
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    iput-object p0, v0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->o0:Ljava/lang/Boolean;

    .line 41
    .line 42
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 47
    .line 48
    check-cast p1, Lw6/c;

    .line 49
    .line 50
    invoke-static {v0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->q(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Lw6/c;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/x;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/a3;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object p0, p0, LJ4/G2;->t:LJ4/n4;

    .line 8
    .line 9
    invoke-virtual {p0}, LJ4/n4;->h0()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LI3/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LI3/s0;

    .line 6
    .line 7
    iget-boolean v0, p0, LI3/s0;->l:Z

    .line 8
    .line 9
    iget p0, p0, LI3/s0;->m:I

    .line 10
    .line 11
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onPlayWhenReadyChanged(ZI)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    iget-object p0, p0, LI3/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LSa/E;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LSa/E;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method
