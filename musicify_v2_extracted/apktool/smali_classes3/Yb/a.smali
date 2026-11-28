.class public final synthetic LYb/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LYb/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LYb/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, LYb/a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LYb/a;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Ll0/b1;

    .line 9
    .line 10
    invoke-static {v0}, LM/c;->a(Ln1/f;)LM/a;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    sget-object p0, Ll0/U0;->b:Ljava/util/Set;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    sget-object p0, Ll0/U0;->a:Ljava/util/Set;

    .line 20
    .line 21
    :goto_0
    return-object p0

    .line 22
    :pswitch_0
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 23
    .line 24
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 25
    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    check-cast v0, LN8/q;

    .line 29
    .line 30
    const-string v3, "Close"

    .line 31
    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v7, 0x0

    .line 36
    const/16 v10, 0x3e0

    .line 37
    .line 38
    invoke-static/range {v0 .. v10}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_1
    check-cast v0, Ljava/lang/Exception;

    .line 45
    .line 46
    invoke-static {v0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->b(Ljava/lang/Exception;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0

    .line 51
    :pswitch_2
    sget p0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;->U:I

    .line 52
    .line 53
    const p0, 0x7f140131

    .line 54
    .line 55
    .line 56
    check-cast v0, Lcom/apple/android/music/settings2/fragment/AccountSettingsFragment;

    .line 57
    .line 58
    invoke-virtual {v0, p0}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    const-string v1, "getString(...)"

    .line 63
    .line 64
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    const-string v1, "edit-address"

    .line 68
    .line 69
    filled-new-array {v1}, [Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static {v0, p0, v1}, Lcom/google/android/gms/internal/measurement/h0;->h(Landroidx/fragment/app/o;Ljava/lang/String;[Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0

    .line 79
    :pswitch_3
    sget-object p0, Ly7/H$c;->a:Ly7/H$c;

    .line 80
    .line 81
    check-cast v0, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 82
    .line 83
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    sget v2, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->k:I

    .line 88
    .line 89
    invoke-virtual {v0}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->y1()Lcom/apple/android/music/collection2/viewmodel/AlbumViewModel;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    invoke-virtual {v2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->getData()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Lcom/apple/android/music/mediaapi/models/Album;

    .line 98
    .line 99
    invoke-virtual {v0, p0, v1, v2}, Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;->A1(Ly7/H;Landroid/view/View;Lcom/apple/android/music/mediaapi/models/Album;)V

    .line 100
    .line 101
    .line 102
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 103
    .line 104
    return-object p0

    .line 105
    :pswitch_4
    new-instance p0, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 106
    .line 107
    check-cast v0, LYb/e;

    .line 108
    .line 109
    invoke-direct {p0, v0}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;-><init>(LN8/q;)V

    .line 110
    .line 111
    .line 112
    return-object p0

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
