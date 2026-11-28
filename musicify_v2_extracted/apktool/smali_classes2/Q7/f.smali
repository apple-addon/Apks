.class public final synthetic LQ7/f;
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
    iput p1, p0, LQ7/f;->a:I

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
    .locals 7

    .line 1
    iget p0, p0, LQ7/f;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object p0, Lsc/q;->f:Lsc/q;

    .line 7
    .line 8
    return-object p0

    .line 9
    :pswitch_0
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 10
    .line 11
    sget-object p0, LXj/b;->b:LXj/b;

    .line 12
    .line 13
    return-object p0

    .line 14
    :pswitch_1
    sget p0, Lcom/apple/android/music/settings2/fragment/InternalDebugSettingsFragment;->l0:I

    .line 15
    .line 16
    new-instance v0, Lj8/B;

    .line 17
    .line 18
    sget-object v6, Lj8/K;->LOCALITY:Lj8/K;

    .line 19
    .line 20
    const-wide v3, -0x403fa58f7121ab4bL    # -0.12776

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    const/4 v5, 0x1

    .line 26
    const-wide v1, 0x4049c0ebedfa43feL    # 51.5072

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    invoke-direct/range {v0 .. v6}, Lj8/B;-><init>(DDZLj8/K;)V

    .line 32
    .line 33
    .line 34
    const-string p0, "London"

    .line 35
    .line 36
    invoke-static {v0, p0}, Lja/r;->h(Lj8/B;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0, p0}, Lja/r;->j(Lj8/B;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_2
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/AddMusicSuggestionsViewModel;->f()Landroidx/lifecycle/MediatorLiveData;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :pswitch_3
    const-string p0, "updateSharedPlaylists(): PUT rejected"

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_4
    invoke-static {}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->c()Lkotlin/Unit;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0

    .line 58
    :pswitch_5
    invoke-static {}, Lcom/apple/android/music/common/banner/ActionBannerViewModel;->a()Landroidx/lifecycle/MutableLiveData;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
