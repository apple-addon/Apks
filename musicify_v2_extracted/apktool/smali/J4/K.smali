.class public final synthetic LJ4/K;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements Lcom/airbnb/epoxy/e0;
.implements LVe/g;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/K;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/K;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/q0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/K;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 8
    .line 9
    invoke-static {p0, p1, p2, p3, p4}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->w(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/q0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LJ4/K;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LJ4/K;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/m4;

    .line 11
    .line 12
    iget p0, p0, LJ4/m4;->n:F

    .line 13
    .line 14
    invoke-interface {p1, p0}, Lz3/F$c;->onVolumeChanged(F)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    iget-object p0, p0, LJ4/K;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, LJ4/e1;

    .line 21
    .line 22
    iget-object p0, p0, LJ4/e1;->z:Lz3/F$a;

    .line 23
    .line 24
    invoke-interface {p1, p0}, Lz3/F$c;->onAvailableCommandsChanged(Lz3/F$a;)V

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/K;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LBa/d0;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->c(LBa/d0;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
