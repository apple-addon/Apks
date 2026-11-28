.class public final synthetic Lcom/apple/android/music/common/views/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/views/EmojiKeyboard;

.field public final synthetic b:Lq8/u3;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/views/EmojiKeyboard;Lq8/u3;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/views/T;->a:Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/views/T;->b:Lq8/u3;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lcom/apple/android/music/common/views/Y;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/views/T;->a:Lcom/apple/android/music/common/views/EmojiKeyboard;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/apple/android/music/common/views/EmojiKeyboard;->b:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/common/views/T;->b:Lq8/u3;

    .line 8
    .line 9
    iget-object v2, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 10
    .line 11
    const-string v3, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    move-object v1, v2

    .line 19
    check-cast v1, Landroid/view/ViewGroup;

    .line 20
    .line 21
    iget-object v4, v0, Lcom/apple/android/music/common/views/EmojiKeyboard;->b:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 22
    .line 23
    invoke-virtual {v1, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    new-instance v1, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    invoke-static {v4}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v1, v4}, Lcom/apple/android/music/player/viewmodel/EmojiBar;-><init>(Landroid/content/Context;)V

    .line 36
    .line 37
    .line 38
    const/4 v4, 0x0

    .line 39
    iput-boolean v4, v1, Lcom/apple/android/music/player/viewmodel/EmojiBar;->g:Z

    .line 40
    .line 41
    iput-object v1, v0, Lcom/apple/android/music/common/views/EmojiKeyboard;->b:Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 42
    .line 43
    iget-object v5, p1, Lcom/apple/android/music/common/views/Y;->a:Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 44
    .line 45
    invoke-virtual {v5}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getVariationList()Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    check-cast v5, Ljava/lang/Iterable;

    .line 50
    .line 51
    new-instance v6, Ljava/util/ArrayList;

    .line 52
    .line 53
    const/16 v7, 0xa

    .line 54
    .line 55
    invoke-static {v5, v7}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 56
    .line 57
    .line 58
    move-result v7

    .line 59
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_1

    .line 71
    .line 72
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    check-cast v7, Lcom/apple/android/music/data/emoji/db/entities/Emoji;

    .line 77
    .line 78
    invoke-virtual {v7}, Lcom/apple/android/music/data/emoji/db/entities/Emoji;->getEmojiInUnicode()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_1
    new-array v4, v4, [Ljava/lang/String;

    .line 87
    .line 88
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    check-cast v4, [Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v1, v4}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->setEmojis([Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/music/player/viewmodel/EmojiBar;->getOnEmojiBarEmojiSelectedLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    new-instance v6, Lb0/Q1;

    .line 106
    .line 107
    const/4 v7, 0x1

    .line 108
    invoke-direct {v6, v0, p0, v1, v7}, Lb0/Q1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 109
    .line 110
    .line 111
    new-instance p0, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;

    .line 112
    .line 113
    invoke-direct {p0, v6}, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v4, v5, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 117
    .line 118
    .line 119
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    check-cast v2, Landroid/view/ViewGroup;

    .line 123
    .line 124
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 125
    .line 126
    .line 127
    new-instance p0, Lcom/apple/android/music/common/views/EmojiKeyboard$a;

    .line 128
    .line 129
    invoke-direct {p0, v1, v1, v0, p1}, Lcom/apple/android/music/common/views/EmojiKeyboard$a;-><init>(Lcom/apple/android/music/player/viewmodel/EmojiBar;Lcom/apple/android/music/player/viewmodel/EmojiBar;Lcom/apple/android/music/common/views/EmojiKeyboard;Lcom/apple/android/music/common/views/Y;)V

    .line 130
    .line 131
    .line 132
    invoke-static {v1, p0}, Lx2/t;->a(Landroid/view/View;Ljava/lang/Runnable;)Lx2/t;

    .line 133
    .line 134
    .line 135
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 136
    .line 137
    return-object p0
.end method
