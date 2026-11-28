.class public final synthetic Lcom/apple/android/music/common/A0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/ReactionsFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/ReactionsFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/A0;->a:Lcom/apple/android/music/common/ReactionsFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "MORE_EMOJIS_ICON"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object p0, p0, Lcom/apple/android/music/common/A0;->a:Lcom/apple/android/music/common/ReactionsFragment;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/apple/android/music/common/ReactionsFragment;->c:Landroidx/lifecycle/d0;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 20
    .line 21
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getOnEmojiKeySelectedLiveData()Landroidx/lifecycle/H;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, LCk/H;

    .line 30
    .line 31
    const/4 v2, 0x4

    .line 32
    invoke-direct {v1, p0, v2}, LCk/H;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    new-instance v2, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;

    .line 36
    .line 37
    invoke-direct {v2, v1}, Lcom/apple/android/music/common/ReactionsFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    const-string v0, "getChildFragmentManager(...)"

    .line 52
    .line 53
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->showEmojiKeyboard(Landroidx/fragment/app/G;)Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 57
    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getCurrentUsersReaction()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    const/4 v1, 0x0

    .line 69
    if-eqz v0, :cond_1

    .line 70
    .line 71
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-eqz v0, :cond_1

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getReaction()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    goto :goto_0

    .line 82
    :cond_1
    move-object v0, v1

    .line 83
    :goto_0
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    const-string v2, "binding"

    .line 88
    .line 89
    if-eqz v0, :cond_3

    .line 90
    .line 91
    iget-object p1, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 92
    .line 93
    if-eqz p1, :cond_2

    .line 94
    .line 95
    iget-object p1, p1, Lq8/i5;->X:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->setSelectedEmoji(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0, v1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->updateReaction(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_2
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    throw v1

    .line 112
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/common/ReactionsFragment;->a:Lq8/i5;

    .line 113
    .line 114
    if-eqz v0, :cond_4

    .line 115
    .line 116
    iget-object v0, v0, Lq8/i5;->X:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 117
    .line 118
    invoke-virtual {v0, p1}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->setSelectedEmoji(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    const/4 v1, 0x1

    .line 126
    invoke-virtual {v0, v1, p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->getMostRecentReactions(ILjava/lang/String;)Ljava/util/List;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/ReactionsFragment;->e1(Ljava/util/List;)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/apple/android/music/common/ReactionsFragment;->d1()Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ReactionsViewModel;->updateReaction(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 141
    .line 142
    return-object p0

    .line 143
    :cond_4
    invoke-static {v2}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw v1
.end method
