.class public final synthetic Lcom/apple/android/music/collection/mediaapi/viewmodel/u;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/u;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/u;->b:Ljava/lang/Object;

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
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/u;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/u;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/mediaservices/utils/b;

    .line 9
    .line 10
    sget-object p0, Lcom/apple/android/music/common/actionsheet/S;->j:Ljava/lang/String;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/common/actionsheet/S;

    .line 13
    .line 14
    if-eqz p1, :cond_2

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->b()Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_2

    .line 21
    .line 22
    iget-object p0, v0, Lcom/apple/android/music/common/actionsheet/S;->e:[Ljava/lang/String;

    .line 23
    .line 24
    if-nez p0, :cond_0

    .line 25
    .line 26
    const-string p0, "story"

    .line 27
    .line 28
    :goto_0
    move-object v9, p0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const-string p0, "lyric"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :goto_1
    invoke-virtual {v0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iget-object p0, v0, Lcom/apple/android/music/common/actionsheet/S;->b:Landroidx/lifecycle/d0;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;

    .line 44
    .line 45
    invoke-virtual {v2}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->getItemToShare()Lcom/apple/android/music/model/CollectionItemView;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;

    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/ShareSheetViewModel;->getShareOptionItem()Lcom/apple/android/music/model/CollectionItemView;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    sget-object v3, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 60
    .line 61
    new-instance v7, Ljava/util/HashMap;

    .line 62
    .line 63
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 64
    .line 65
    .line 66
    if-eqz v2, :cond_1

    .line 67
    .line 68
    invoke-static {v2}, Lcom/apple/android/music/metrics/b;->q(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    const-string v3, "kind"

    .line 73
    .line 74
    invoke-virtual {v7, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    :cond_1
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->app:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 78
    .line 79
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SHARE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 80
    .line 81
    invoke-interface {p0}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    const/4 v8, 0x0

    .line 86
    const/4 v5, 0x0

    .line 87
    const/4 v6, 0x0

    .line 88
    invoke-static/range {v1 .. v9}, Lcom/apple/android/music/metrics/b;->u(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    :try_start_0
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, Landroid/content/Intent;

    .line 96
    .line 97
    const/16 v1, 0xd6a

    .line 98
    .line 99
    invoke-virtual {v0, p0, v1}, Landroidx/fragment/app/o;->startActivityForResult(Landroid/content/Intent;I)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/utils/b;->a()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 107
    .line 108
    .line 109
    :catch_0
    :cond_2
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 110
    .line 111
    .line 112
    return-void

    .line 113
    :pswitch_0
    check-cast p1, LI7/b;

    .line 114
    .line 115
    sget p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    .line 116
    .line 117
    check-cast v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 118
    .line 119
    invoke-virtual {v0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->h0(LI7/b;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 124
    .line 125
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;

    .line 126
    .line 127
    invoke-static {v0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->d(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiSearchResultsResponse;)V

    .line 128
    .line 129
    .line 130
    return-void

    .line 131
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
