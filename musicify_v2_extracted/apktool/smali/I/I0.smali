.class public final synthetic LI/I0;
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
    iput p1, p0, LI/I0;->a:I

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
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget p0, p0, LI/I0;->a:I

    .line 3
    .line 4
    packed-switch p0, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    sget-object p0, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy;->Companion:Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy$Companion;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/stores/proxy/AccountStoreProxy$Companion;->create()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :pswitch_0
    sget p0, Lcom/apple/android/music/profiles/GenericProfileFragment;->y:I

    .line 15
    .line 16
    new-instance p0, Lh8/a;

    .line 17
    .line 18
    const v1, 0x7f0a062d

    .line 19
    .line 20
    .line 21
    const v2, 0x7f0a0638

    .line 22
    .line 23
    .line 24
    const v3, 0x7f0a00d2

    .line 25
    .line 26
    .line 27
    invoke-direct {p0, v1, v2, v3}, Lh8/a;-><init>(III)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Lh8/a;

    .line 31
    .line 32
    const v3, 0x7f0a0637

    .line 33
    .line 34
    .line 35
    invoke-direct {v2, v1, v3, v0}, Lh8/a;-><init>(III)V

    .line 36
    .line 37
    .line 38
    filled-new-array {p0, v2}, [Lh8/a;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    invoke-static {p0}, Lbi/o;->v([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :pswitch_1
    invoke-static {}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->j()Ljava/util/Set;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    return-object p0

    .line 52
    :pswitch_2
    invoke-static {}, Lcom/apple/android/music/settings2/model/InternalDebugSettingsViewModel;->f()Lkotlin/Unit;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :pswitch_3
    new-instance p0, LM0/t;

    .line 58
    .line 59
    new-instance v1, LI/J0;

    .line 60
    .line 61
    invoke-direct {v1, v0}, LI/J0;-><init>(I)V

    .line 62
    .line 63
    .line 64
    invoke-direct {p0, v1}, LM0/t;-><init>(Loi/l;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, LM0/t;->d()V

    .line 68
    .line 69
    .line 70
    return-object p0

    .line 71
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
