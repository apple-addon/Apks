.class public final synthetic LA6/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LG6/a;
.implements LC3/w$a;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LA6/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LA6/i;->b:Ljava/lang/Object;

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
    .locals 1

    .line 1
    iget v0, p0, LA6/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 7
    .line 8
    iget-object p0, p0, LA6/i;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/library/fragments/X;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/X;->a:Lcom/apple/android/music/library/fragments/Y;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/Y;->L:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    invoke-virtual {p0, p1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void

    .line 23
    :pswitch_0
    iget-object p0, p0, LA6/i;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 26
    .line 27
    check-cast p1, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->b(Lcom/apple/android/music/library/LibraryShowsDetailViewModel;Ljava/lang/Boolean;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LA6/i;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LA6/i;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/o1$c;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 13
    .line 14
    iget v0, p0, LJ4/m4;->t:I

    .line 15
    .line 16
    iget-boolean p0, p0, LJ4/m4;->u:Z

    .line 17
    .line 18
    invoke-interface {p1, v0, p0}, Lz3/F$c;->onDeviceVolumeChanged(IZ)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object p0, p0, LA6/i;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, LI3/s0;

    .line 25
    .line 26
    iget-object p0, p0, LI3/s0;->o:Lz3/E;

    .line 27
    .line 28
    invoke-interface {p1, p0}, Lz3/F$c;->onPlaybackParametersChanged(Lz3/E;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    nop

    .line 33
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
