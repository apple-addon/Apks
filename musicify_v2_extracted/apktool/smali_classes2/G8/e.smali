.class public final synthetic LG8/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;
.implements Lh/b;
.implements LDh/g;
.implements Lcom/apple/android/music/player/PlayerTransitionImageView$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LG8/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LG8/e;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LG8/e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LG8/e;->a:I

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Throwable;

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    :cond_0
    check-cast v0, Lcom/apple/android/music/settings/fragment/NotificationsSettingsFragment;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lcom/apple/android/music/common/fragment/a;->onResponseError(Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    const-string p0, "it"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "addDownloadableArtist query operation resulted in ERROR "

    .line 27
    .line 28
    check-cast v0, LG8/x;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, LG8/x;->k(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lcom/apple/android/music/common/O;

    .line 2
    .line 3
    iget-object p0, p0, LG8/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/common/N;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v0, p1, Lcom/apple/android/music/common/O;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    new-instance v1, Lcom/apple/android/music/common/M;

    .line 13
    .line 14
    invoke-direct {v1, v0}, Lcom/apple/android/music/common/M;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1, v1}, Lcom/apple/android/music/common/N;->v(Lcom/apple/android/music/common/O;Lcom/apple/android/music/common/N$a;)V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method

.method public c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object p0, p0, LG8/e;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 4
    .line 5
    check-cast p1, Lh/a;

    .line 6
    .line 7
    const-string v0, "result"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/t;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v1, LEe/l;

    .line 17
    .line 18
    invoke-static {v0}, Lne/m;->h(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    new-instance v2, LXd/s;

    .line 22
    .line 23
    invoke-direct {v2}, LXd/s;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-direct {v1, v0, v2}, LEe/l;-><init>(Landroid/app/Activity;LXd/s;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p1, Lh/a;->b:Landroid/content/Intent;

    .line 30
    .line 31
    invoke-virtual {v1, p1}, LEe/l;->e(Landroid/content/Intent;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setCarrierBundlePhoneNumber(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :catch_0
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->A1()Lcom/apple/android/music/commerce/WebViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    const/4 p1, 0x0

    .line 48
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/WebViewModel;->setCarrierBundlePhoneNumber(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public run()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->t0:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, LG8/e;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/player/fragment/m;->g1()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
