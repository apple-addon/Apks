.class public final synthetic LI3/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LJ4/a3$g;
.implements LJ4/i4$f;
.implements Lh/b;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LI3/G;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LI3/G;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/G;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 4
    .line 5
    check-cast p1, Lw6/c;

    .line 6
    .line 7
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->b(Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;Lw6/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public c(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lh/a;

    .line 2
    .line 3
    sget v0, Lcom/apple/android/music/commerce/activities/p;->i0:I

    .line 4
    .line 5
    const-string v0, "result"

    .line 6
    .line 7
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, LI3/G;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lcom/apple/android/music/commerce/activities/p;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/activities/p;->U()Lcom/apple/android/music/account/DialogConnectorViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/account/DialogConnectorViewModel;->consumePendingPrivacySplashCallback()Loi/l;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    new-instance p1, Lyb/d;

    .line 25
    .line 26
    invoke-direct {p1}, Lyb/d;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public f(LJ4/q2$e;)V
    .locals 0

    .line 1
    iget-object p0, p0, LI3/G;->b:Ljava/lang/Object;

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
    invoke-virtual {p0}, LJ4/n4;->g0()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LI3/G;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lz3/w;

    .line 4
    .line 5
    invoke-static {p0}, LUf/E;->E(Ljava/lang/Object;)LUf/l0;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p1, p2, p0}, LJ4/G2;->r(LJ4/q2$e;LUf/l0;)LZf/q;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LI3/G;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LI3/G;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/o1$c;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/m4;->s:Lz3/o;

    .line 15
    .line 16
    invoke-interface {p1, p0}, Lz3/F$c;->onDeviceInfoChanged(Lz3/o;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :pswitch_0
    iget-object p0, p0, LI3/G;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, LI3/s0;

    .line 23
    .line 24
    invoke-virtual {p0}, LI3/s0;->m()Z

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    invoke-interface {p1, p0}, Lz3/F$c;->onIsPlayingChanged(Z)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
