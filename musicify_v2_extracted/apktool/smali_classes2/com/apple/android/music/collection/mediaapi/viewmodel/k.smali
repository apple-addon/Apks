.class public final synthetic Lcom/apple/android/music/collection/mediaapi/viewmodel/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/k;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 13
    .line 14
    invoke-static {v1, v0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->A(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->l:Lcom/apple/android/music/search/d;

    .line 19
    .line 20
    check-cast v1, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 21
    .line 22
    iget-object p0, v1, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->f:Lai/t;

    .line 23
    .line 24
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, LGa/c;

    .line 29
    .line 30
    new-instance p1, Lcom/apple/android/music/mediaapi/models/Curator;

    .line 31
    .line 32
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/Curator;-><init>()V

    .line 33
    .line 34
    .line 35
    check-cast v0, Lq8/lc;

    .line 36
    .line 37
    iget-object v0, v0, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 38
    .line 39
    const-string v1, "searchview"

    .line 40
    .line 41
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-virtual {p0, p1, v0, v2, v1}, LGa/c;->j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;

    .line 51
    .line 52
    check-cast v1, Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v1, v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;->d(Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/viewmodel/ManageCollabViewModel;Landroid/view/View;)V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
