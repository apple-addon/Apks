.class public final synthetic Lcom/apple/android/music/search/fragments/viewpager/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search/fragments/viewpager/b;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/search/fragments/viewpager/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/a;->a:Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 3
    .line 4
    sget v1, Lcom/apple/android/music/search/fragments/viewpager/b;->n0:I

    .line 5
    .line 6
    if-eqz p1, :cond_9

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/a;->a:Lcom/apple/android/music/search/fragments/viewpager/b;

    .line 9
    .line 10
    sget-object v1, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 11
    .line 12
    iget-object v2, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 13
    .line 14
    if-ne v1, v2, :cond_0

    .line 15
    .line 16
    sget-object v1, LDa/a$a;->HINTS:LDa/a$a;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lcom/apple/android/music/search/fragments/viewpager/b;->H1(LDa/a$a;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 22
    .line 23
    if-eq v1, v2, :cond_3

    .line 24
    .line 25
    sget-object v1, Lcom/apple/android/music/common/U0;->CACHED:Lcom/apple/android/music/common/U0;

    .line 26
    .line 27
    if-ne v1, v2, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    sget-object p1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 31
    .line 32
    if-ne p1, v2, :cond_2

    .line 33
    .line 34
    invoke-virtual {p0}, LDa/a;->C1()V

    .line 35
    .line 36
    .line 37
    new-instance p1, Ljava/lang/RuntimeException;

    .line 38
    .line 39
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 40
    .line 41
    .line 42
    sget-object v0, LDa/a$a;->HINTS:LDa/a$a;

    .line 43
    .line 44
    invoke-virtual {p0, p1, v0}, LDa/a;->G1(Ljava/lang/Throwable;LDa/a$a;)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_2
    sget-object p1, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 49
    .line 50
    if-ne p1, v2, :cond_9

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/BaseActivityFragment;->setShowOfflineBanner(Z)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->showNetworkErrorPage()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_3
    :goto_0
    invoke-virtual {p0}, LDa/a;->C1()V

    .line 60
    .line 61
    .line 62
    iget-object p1, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p1, Lcom/apple/android/music/search/Search2HintsViewModel$b;

    .line 65
    .line 66
    const/4 v1, 0x0

    .line 67
    if-eqz p1, :cond_4

    .line 68
    .line 69
    iget-object p1, p1, Lcom/apple/android/music/search/Search2HintsViewModel$b;->a:Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_4
    move-object p1, v1

    .line 73
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    if-eqz v2, :cond_5

    .line 78
    .line 79
    invoke-virtual {v2}, Lcom/apple/android/music/search/Search2ViewModel;->getLastHintSearchTerm()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    goto :goto_2

    .line 84
    :cond_5
    move-object v2, v1

    .line 85
    :goto_2
    iput-object v2, p0, LDa/a;->V:Ljava/lang/String;

    .line 86
    .line 87
    sget-object v2, LDa/a$a;->HINTS:LDa/a$a;

    .line 88
    .line 89
    invoke-virtual {p0, v2}, LDa/a;->E1(LDa/a$a;)V

    .line 90
    .line 91
    .line 92
    if-eqz p1, :cond_9

    .line 93
    .line 94
    iget-object v2, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 95
    .line 96
    if-eqz v2, :cond_7

    .line 97
    .line 98
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/b;->J1()Lcom/apple/android/music/search/Search2HintsViewModel;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    if-eqz v3, :cond_6

    .line 103
    .line 104
    invoke-virtual {v3}, Lcom/apple/android/music/search/Search2ViewModel;->getLastHintSearchTerm()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    :cond_6
    invoke-virtual {v2, v1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->setCurrentSearchingTerm(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/b;->h0:Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;

    .line 112
    .line 113
    if-eqz v1, :cond_8

    .line 114
    .line 115
    invoke-virtual {v1, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchHintsEpoxyController;->setData(Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;)V

    .line 116
    .line 117
    .line 118
    :cond_8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getView()Landroid/view/View;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    if-eqz p1, :cond_9

    .line 123
    .line 124
    new-instance v1, LQg/d;

    .line 125
    .line 126
    invoke-direct {v1, p0, v0}, LQg/d;-><init>(Ljava/lang/Object;I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p1, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 130
    .line 131
    .line 132
    :cond_9
    return-void
.end method
