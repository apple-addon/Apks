.class public final synthetic LF7/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LF7/i;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    iget p0, p0, LF7/i;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    return-object p0

    .line 12
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy;->Companion:Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/UserProfileStoreProxy$Companion;->create()Lcom/apple/android/music/storeapi/stores/interfaces/UserProfileStoreInterface;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_1
    const-string p0, "Error loading more follow requests"

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_2
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowUnsubscribedViewModel;->c()Landroid/os/Bundle;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :pswitch_3
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->x()LXa/c;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :pswitch_4
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->g()Landroidx/lifecycle/MutableLiveData;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_5
    new-instance p0, Ls2/a;

    .line 38
    .line 39
    invoke-direct {p0}, Ls2/a;-><init>()V

    .line 40
    .line 41
    .line 42
    return-object p0

    .line 43
    :pswitch_6
    invoke-static {}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->l()LQj/j0;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
