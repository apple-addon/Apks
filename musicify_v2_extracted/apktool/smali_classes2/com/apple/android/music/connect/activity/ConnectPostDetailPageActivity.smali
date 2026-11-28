.class public Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;
.super Lcom/apple/android/music/common/activity/BaseActivity;
.source "MusicApp"


# static fields
.field public static final synthetic W0:I


# instance fields
.field public S0:Ljava/lang/String;

.field public T0:Lcom/apple/android/music/model/ConnectPost;

.field public U0:Lcom/apple/android/music/common/views/Loader;

.field public V0:Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final I0()V
    .locals 4

    .line 1
    invoke-static {}, Lmb/a;->f()Lmb/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lmb/b;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lmb/b;->h(Landroid/content/Context;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->J0()V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/activity/BaseActivity;->Q0()V

    .line 18
    .line 19
    .line 20
    :goto_0
    if-eqz v0, :cond_2

    .line 21
    .line 22
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->U0:Lcom/apple/android/music/common/views/Loader;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-virtual {v0, v1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->V0:Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;->getConnectPost()Lcom/apple/android/music/model/ConnectPost;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->V0:Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;->getConnectPost()Lcom/apple/android/music/model/ConnectPost;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p0, v0}, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->Y0(Lcom/apple/android/music/model/ConnectPost;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->S0:Ljava/lang/String;

    .line 47
    .line 48
    const-class v1, Lcom/apple/android/music/model/ConnectPostResponse;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    invoke-static {v0, v2, v2, v1}, Lkb/f;->a(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/Map;Ljava/lang/Class;)LMh/m;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v1, LG8/p;

    .line 56
    .line 57
    const/4 v2, 0x5

    .line 58
    invoke-direct {v1, p0, v2}, LG8/p;-><init>(Ljava/lang/Object;I)V

    .line 59
    .line 60
    .line 61
    new-instance v2, LJ4/P0;

    .line 62
    .line 63
    const/4 v3, 0x1

    .line 64
    invoke-direct {v2, p0, v3}, LJ4/P0;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    invoke-static {}, Lyh/a;->a()Lzh/l;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-virtual {v0, v3}, Lzh/m;->i(Lzh/l;)LMh/m;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0, v1, v2}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    iget-object p0, p0, Lcom/apple/android/music/common/activity/BaseActivity;->G0:LAh/a;

    .line 80
    .line 81
    invoke-virtual {p0, v0}, LAh/a;->c(LAh/b;)Z

    .line 82
    .line 83
    .line 84
    :cond_2
    return-void
.end method

.method public final Y0(Lcom/apple/android/music/model/ConnectPost;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->V0:Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;->setConnectPost(Lcom/apple/android/music/model/ConnectPost;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->U0:Lcom/apple/android/music/common/views/Loader;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/model/ConnectPost;->getPostItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget-object v1, LQb/a;->a:LQb/a;

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {}, LQb/a;->j()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    new-instance v2, Landroid/content/Intent;

    .line 25
    .line 26
    const-class v3, Lcom/apple/android/music/common/MainActivity;

    .line 27
    .line 28
    invoke-direct {v2, p0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    const/high16 v3, 0x24000000

    .line 32
    .line 33
    invoke-virtual {v2, v3}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 34
    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    if-eqz v1, :cond_0

    .line 39
    .line 40
    invoke-static {v0}, Lcom/apple/android/music/common/r;->h0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/model/ConnectPost;->getPostItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const/4 v0, 0x0

    .line 48
    new-array v0, v0, [Landroid/util/Pair;

    .line 49
    .line 50
    invoke-static {p1, p0, v0}, Lcom/apple/android/music/player/L0;->u(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;[Landroid/util/Pair;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    invoke-virtual {p0, v2}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->startActivity(Landroid/content/Intent;)V

    .line 54
    .line 55
    .line 56
    new-instance v3, Lcom/apple/android/music/navigation/deeplink/b;

    .line 57
    .line 58
    if-eqz v1, :cond_1

    .line 59
    .line 60
    sget-object p0, Lcom/apple/android/music/common/z;->HOME:Lcom/apple/android/music/common/z;

    .line 61
    .line 62
    :goto_0
    move-object v6, p0

    .line 63
    goto :goto_1

    .line 64
    :cond_1
    sget-object p0, Lcom/apple/android/music/common/z;->NEW:Lcom/apple/android/music/common/z;

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :goto_1
    const/4 v5, 0x0

    .line 68
    const/16 v9, 0x18

    .line 69
    .line 70
    const v4, 0x7f0a0088

    .line 71
    .line 72
    .line 73
    const/4 v7, 0x0

    .line 74
    const/4 v8, 0x0

    .line 75
    invoke-direct/range {v3 .. v9}, Lcom/apple/android/music/navigation/deeplink/b;-><init>(ILandroid/os/Bundle;Lcom/apple/android/music/common/z;LO4/L;ZI)V

    .line 76
    .line 77
    .line 78
    sget-object p0, LM9/p;->f:LPj/c;

    .line 79
    .line 80
    invoke-interface {p0, v3}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const v0, 0x7f150012

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lk/d;->setTheme(I)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1}, Lcom/apple/android/music/common/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Le/i;->getViewModelStore()Landroidx/lifecycle/f0;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p0}, Le/i;->getDefaultViewModelProviderFactory()Landroidx/lifecycle/e0$c;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Le/i;->getDefaultViewModelCreationExtras()Ls3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    const-string v2, "factory"

    .line 23
    .line 24
    invoke-static {v0, v2, p1, v0, v1}, LC3/k;->c(Landroidx/lifecycle/e0$c;Ljava/lang/String;Landroidx/lifecycle/f0;Landroidx/lifecycle/e0$c;Ls3/a;)Lu3/d;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-class v0, Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;

    .line 29
    .line 30
    invoke-static {v0}, Lni/a;->k(Ljava/lang/Class;)Lvi/d;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_3

    .line 39
    .line 40
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    .line 41
    .line 42
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-virtual {p1, v1, v0}, Lu3/d;->a(Ljava/lang/String;Lvi/d;)Landroidx/lifecycle/b0;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;

    .line 51
    .line 52
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->V0:Lcom/apple/android/music/connect/activity/ConnectPostDetailViewModel;

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-eqz p1, :cond_0

    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    const-string v0, "url"

    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->S0:Ljava/lang/String;

    .line 71
    .line 72
    :cond_0
    iget-object p1, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->S0:Ljava/lang/String;

    .line 73
    .line 74
    if-eqz p1, :cond_2

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-eqz p1, :cond_1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_1
    const p1, 0x7f0d01db

    .line 84
    .line 85
    .line 86
    invoke-static {p0, p1}, Landroidx/databinding/g;->e(Lk/d;I)Landroidx/databinding/ViewDataBinding;

    .line 87
    .line 88
    .line 89
    const p1, 0x7f0a040b

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, p1}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Lcom/apple/android/music/common/views/Loader;

    .line 97
    .line 98
    iput-object p1, p0, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->U0:Lcom/apple/android/music/common/views/Loader;

    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/connect/activity/ConnectPostDetailPageActivity;->I0()V

    .line 101
    .line 102
    .line 103
    :cond_2
    :goto_0
    return-void

    .line 104
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 105
    .line 106
    const-string p1, "Local and anonymous classes can not be ViewModels"

    .line 107
    .line 108
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw p0
.end method

.method public final y0()Landroid/view/View;
    .locals 1

    .line 1
    const v0, 0x7f0a02b1

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Lk/d;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method
