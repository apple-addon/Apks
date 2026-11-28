.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/search/fragments/viewpager/k;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/k;->b:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 8

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/k;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/search/fragments/viewpager/k;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroidx/fragment/app/DialogFragment;->dismiss()V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    invoke-virtual {p1, p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e1(Z)V

    .line 15
    .line 16
    .line 17
    invoke-static {p1}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->x:I

    .line 22
    .line 23
    check-cast p1, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->v1()Landroidx/viewpager2/widget/ViewPager2;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    const/4 v0, 0x0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_0

    .line 37
    .line 38
    invoke-virtual {p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->t1()Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->CANCEL:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 45
    .line 46
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 47
    .line 48
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const/4 v6, 0x0

    .line 53
    const/4 v7, 0x0

    .line 54
    const-string v4, "cancel"

    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->s1()Lcom/apple/android/music/search/fragments/viewpager/Search2LibraryFragment;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-eqz p0, :cond_3

    .line 66
    .line 67
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->CANCEL:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 68
    .line 69
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const/4 v6, 0x0

    .line 76
    const/4 v7, 0x0

    .line 77
    const-string v4, "cancel"

    .line 78
    .line 79
    const/4 v5, 0x0

    .line 80
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_1
    invoke-virtual {p1}, Landroidx/fragment/app/o;->isAdded()Z

    .line 85
    .line 86
    .line 87
    move-result p0

    .line 88
    if-eqz p0, :cond_2

    .line 89
    .line 90
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    const-string v1, "SEARCH_RECENTLY_SEARCHED_FRAGMENT_TAG"

    .line 95
    .line 96
    invoke-virtual {p0, v1}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    goto :goto_0

    .line 101
    :cond_2
    move-object p0, v0

    .line 102
    :goto_0
    check-cast p0, Lcom/apple/android/music/search2/RecentlySearchedFragment;

    .line 103
    .line 104
    if-eqz p0, :cond_3

    .line 105
    .line 106
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->CANCEL:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 107
    .line 108
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 109
    .line 110
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    const/4 v6, 0x0

    .line 115
    const/4 v7, 0x0

    .line 116
    const-string v4, "cancel"

    .line 117
    .line 118
    const/4 v5, 0x0

    .line 119
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 120
    .line 121
    .line 122
    :cond_3
    :goto_1
    iget-object p0, p1, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->j:Lcom/apple/android/music/search/SearchViewModel;

    .line 123
    .line 124
    if-eqz p0, :cond_4

    .line 125
    .line 126
    invoke-virtual {p0, v0}, Lcom/apple/android/music/search/SearchViewModel;->setCurrentQueryTerm(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    :cond_4
    invoke-virtual {p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchActivityBaseFragment;->dismissKeyboard()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 133
    .line 134
    .line 135
    return-void

    .line 136
    nop

    .line 137
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
