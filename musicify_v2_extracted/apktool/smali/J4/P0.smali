.class public final synthetic LJ4/P0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LC3/w$a;
.implements LDh/e;
.implements Ls6/n;
.implements Ltg/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/P0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/P0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/P0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lrg/a;

    .line 4
    .line 5
    iget-object p0, p0, Lrg/a;->a:Ltg/a;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Ltg/a;->a(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LJ4/P0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    iget-object p0, p0, LJ4/P0;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$a;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment$a;->a:Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryDetailsPageFragment;->X:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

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
    iget-object p0, p0, LJ4/P0;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lcom/apple/android/music/library/LibraryBaseViewModel;

    .line 26
    .line 27
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 28
    .line 29
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryBaseViewModel;->a(Lcom/apple/android/music/library/LibraryBaseViewModel;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_1
    check-cast p1, Ljava/lang/Throwable;

    .line 34
    .line 35
    iget-object p0, p0, LJ4/P0;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;

    .line 38
    .line 39
    iget-object p1, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->U0:Lcom/apple/android/music/common/views/Loader;

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 42
    .line 43
    .line 44
    new-instance p1, Ljava/lang/Throwable;

    .line 45
    .line 46
    const-string v0, "empty response"

    .line 47
    .line 48
    invoke-direct {p1, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 52
    .line 53
    .line 54
    const/4 p1, 0x1

    .line 55
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->R0(Z)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lz3/F$c;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/P0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lz3/D;

    .line 6
    .line 7
    invoke-interface {p1, p0}, Lz3/F$c;->onPlayerError(Lz3/D;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onPurchasesUpdated(Lcom/android/billingclient/api/d;Ljava/util/List;)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/P0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;

    .line 4
    .line 5
    invoke-static {p0, p1, p2}, Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;->i(Lcom/apple/mediaservices/amskit/purchase/google/GooglePurchaseTask;Lcom/android/billingclient/api/d;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
