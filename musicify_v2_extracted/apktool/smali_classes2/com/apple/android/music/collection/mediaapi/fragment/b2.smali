.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/b2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b2;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b2;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b2;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/b2;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/lang/Boolean;

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/common/activity/BaseActivity;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-eqz p0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/common/activity/BaseActivity;->P0()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void

    .line 27
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/commerce/model/FuseSkuDetails;

    .line 28
    .line 29
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    check-cast v0, Lcom/apple/android/music/commerce/fragments/OffersFragment;

    .line 33
    .line 34
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/fragments/OffersFragment;->q1(Lcom/apple/android/music/commerce/model/FuseSkuDetails;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :pswitch_1
    check-cast p1, Ljava/util/List;

    .line 39
    .line 40
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->x:Ljava/util/HashMap;

    .line 41
    .line 42
    const-string p0, "suggestedPlaylists"

    .line 43
    .line 44
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    move-object p0, p1

    .line 48
    check-cast p0, Ljava/util/Collection;

    .line 49
    .line 50
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-nez p0, :cond_1

    .line 55
    .line 56
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;

    .line 57
    .line 58
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistResultLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, Lcom/apple/android/medialibrary/results/l;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->s1()Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->getLibraryUserPlaylistWithAddToPlaylistItem()Landroidx/lifecycle/H;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Ljava/util/Set;

    .line 85
    .line 86
    iget-object v0, v0, Lcom/apple/android/music/collection/mediaapi/fragment/SelectPlaylistFragment;->b:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

    .line 87
    .line 88
    if-eqz v0, :cond_1

    .line 89
    .line 90
    const/4 v2, 0x0

    .line 91
    invoke-virtual {v0, p1, p0, v2, v1}, Lcom/airbnb/epoxy/Typed4EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_1
    return-void

    .line 95
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
