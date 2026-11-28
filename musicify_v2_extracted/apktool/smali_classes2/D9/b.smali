.class public final synthetic LD9/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LD9/b;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LD9/b;->b:Ljava/lang/Object;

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
    iget-object v0, p0, LD9/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LD9/b;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    sget p0, Lcom/google/android/material/search/SearchView;->i0:I

    .line 9
    .line 10
    check-cast v0, Lcom/google/android/material/search/SearchView;

    .line 11
    .line 12
    iget-object p0, v0, Lcom/google/android/material/search/SearchView;->g0:Lcom/google/android/material/search/SearchView$c;

    .line 13
    .line 14
    sget-object p1, Lcom/google/android/material/search/SearchView$c;->HIDDEN:Lcom/google/android/material/search/SearchView$c;

    .line 15
    .line 16
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    if-nez p0, :cond_1

    .line 21
    .line 22
    iget-object p0, v0, Lcom/google/android/material/search/SearchView;->g0:Lcom/google/android/material/search/SearchView$c;

    .line 23
    .line 24
    sget-object p1, Lcom/google/android/material/search/SearchView$c;->HIDING:Lcom/google/android/material/search/SearchView$c;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p0, v0, Lcom/google/android/material/search/SearchView;->L:Lcom/google/android/material/search/e;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/google/android/material/search/e;->j()Landroid/animation/AnimatorSet;

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void

    .line 39
    :pswitch_0
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;

    .line 40
    .line 41
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->h0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 46
    .line 47
    .line 48
    :cond_2
    iget-object p0, v0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 49
    .line 50
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/SearchViewModel;->setShowSearchKeyboardAutomatically(Ljava/lang/Boolean;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    if-eqz p0, :cond_3

    .line 60
    .line 61
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->CANCEL:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 62
    .line 63
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 64
    .line 65
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    const-string v4, "cancel"

    .line 70
    .line 71
    const/4 v5, 0x0

    .line 72
    const/4 v6, 0x0

    .line 73
    const/4 v7, 0x0

    .line 74
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/metrics/b;->t(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    invoke-static {v0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :pswitch_1
    check-cast v0, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 86
    .line 87
    invoke-static {v0, p1}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->j(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Landroid/view/View;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :pswitch_2
    check-cast v0, Lcom/apple/android/music/listennow/ListenNowEpoxyController;

    .line 92
    .line 93
    invoke-static {v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getOnShowLocationPicker$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Loi/a;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, Lcom/apple/android/music/listennow/ListenNowEpoxyController;->access$getMCtx$p(Lcom/apple/android/music/listennow/ListenNowEpoxyController;)Landroid/content/Context;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    sget-object p1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 105
    .line 106
    sget-object v0, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 107
    .line 108
    const-string v1, "ChooseLocation"

    .line 109
    .line 110
    const/4 v2, 0x0

    .line 111
    invoke-static {p0, p1, v0, v1, v2}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :pswitch_3
    check-cast v0, Lcom/apple/android/music/common/views/EmojiSearchFragment;

    .line 116
    .line 117
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 118
    .line 119
    .line 120
    return-void

    .line 121
    :pswitch_4
    check-cast v0, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 122
    .line 123
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/MusicContentFragment;->p1()V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :pswitch_5
    const/4 p0, 0x1

    .line 128
    check-cast v0, LD9/c;

    .line 129
    .line 130
    iput-boolean p0, v0, LD9/q;->d:Z

    .line 131
    .line 132
    iget-object p0, v0, Lcom/apple/android/music/medialibrary/actions/RemoveFromLibraryMLAction;->h:Lcom/apple/android/music/model/BaseContentItem;

    .line 133
    .line 134
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    iget-object p1, v0, LD9/c;->j:Ljava/lang/ref/WeakReference;

    .line 141
    .line 142
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    check-cast p1, Landroid/content/Context;

    .line 147
    .line 148
    invoke-static {p0, p1}, LF9/o;->a(Lcom/apple/android/music/model/BaseContentItem;Landroid/content/Context;)V

    .line 149
    .line 150
    .line 151
    return-void

    .line 152
    nop

    .line 153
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
