.class public final synthetic Landroidx/work/impl/utils/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Landroidx/work/impl/utils/n;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Landroidx/work/impl/utils/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/work/impl/utils/n;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 10

    .line 1
    iget-object v0, p0, Landroidx/work/impl/utils/n;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/work/impl/utils/n;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Landroidx/work/impl/utils/n;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Landroidx/lifecycle/C;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 13
    .line 14
    invoke-static {v1, v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->u(Landroidx/lifecycle/C;Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 20
    .line 21
    check-cast v1, Loi/a;

    .line 22
    .line 23
    invoke-interface {v1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-object v2, v0

    .line 27
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->D1()V

    .line 30
    .line 31
    .line 32
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 33
    .line 34
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->getMetricPageId()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v8, 0x0

    .line 42
    const-string v5, "contextualAction"

    .line 43
    .line 44
    const/16 v9, 0x1e8

    .line 45
    .line 46
    invoke-static/range {v2 .. v9}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->C1(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;I)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_1
    check-cast v1, LK/w0;

    .line 53
    .line 54
    check-cast v0, Landroidx/work/impl/WorkDatabase;

    .line 55
    .line 56
    invoke-virtual {v1, v0}, LK/w0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
