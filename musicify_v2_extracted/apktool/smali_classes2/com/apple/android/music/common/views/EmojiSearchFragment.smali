.class public final Lcom/apple/android/music/common/views/EmojiSearchFragment;
.super Lcom/google/android/material/bottomsheet/c;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/common/views/EmojiSearchFragment;",
        "Lcom/google/android/material/bottomsheet/c;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public a:Lq8/w3;

.field public b:Lcom/apple/android/music/common/views/X;

.field public final c:Ljava/lang/String;

.field public final d:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/apple/android/music/common/views/EmojiSearchFragment;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iput-object v0, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->c:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, LAa/e;

    .line 13
    .line 14
    const/4 v1, 0x5

    .line 15
    invoke-direct {v0, p0, v1}, LAa/e;-><init>(Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 19
    .line 20
    new-instance v2, Lcom/apple/android/music/common/views/EmojiSearchFragment$c;

    .line 21
    .line 22
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/views/EmojiSearchFragment$c;-><init>(LAa/e;)V

    .line 23
    .line 24
    .line 25
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 30
    .line 31
    const-class v2, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    new-instance v2, Lcom/apple/android/music/common/views/EmojiSearchFragment$d;

    .line 38
    .line 39
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/views/EmojiSearchFragment$d;-><init>(Lai/k;)V

    .line 40
    .line 41
    .line 42
    new-instance v3, Lcom/apple/android/music/common/views/EmojiSearchFragment$e;

    .line 43
    .line 44
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/views/EmojiSearchFragment$e;-><init>(Lai/k;)V

    .line 45
    .line 46
    .line 47
    new-instance v4, Lcom/apple/android/music/common/views/EmojiSearchFragment$f;

    .line 48
    .line 49
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/common/views/EmojiSearchFragment$f;-><init>(Lcom/apple/android/music/common/views/EmojiSearchFragment;Lai/k;)V

    .line 50
    .line 51
    .line 52
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->d:Landroidx/lifecycle/d0;

    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final getTheme()I
    .locals 0

    .line 1
    const p0, 0x7f150170

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final onCreateDialog(Landroid/os/Bundle;)Landroid/app/Dialog;
    .locals 4

    .line 1
    new-instance p1, Lcom/apple/android/music/common/actionsheet/v;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const v1, 0x7f150170

    .line 11
    .line 12
    .line 13
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/common/actionsheet/v;-><init>(Landroid/content/Context;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/view/Window;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const v3, 0x7f060032

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v3}, Landroid/content/Context;->getColor(I)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-virtual {v0, v2}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 34
    .line 35
    .line 36
    :cond_0
    const/4 v0, 0x0

    .line 37
    invoke-virtual {p0, v0, v1}, Landroidx/fragment/app/DialogFragment;->setStyle(II)V

    .line 38
    .line 39
    .line 40
    return-object p1
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget p3, Lq8/w3;->Y:I

    .line 7
    .line 8
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 9
    .line 10
    const v0, 0x7f0d0211

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x1

    .line 14
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lq8/w3;

    .line 19
    .line 20
    iput-object p1, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->a:Lq8/w3;

    .line 21
    .line 22
    new-instance p1, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    const-string p3, "requireContext(...)"

    .line 29
    .line 30
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p3, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->d:Landroidx/lifecycle/d0;

    .line 34
    .line 35
    invoke-virtual {p3}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 40
    .line 41
    invoke-direct {p1, p2, v0}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p3}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    check-cast p2, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 49
    .line 50
    invoke-virtual {p2}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojiKeysLiveData()Landroidx/lifecycle/H;

    .line 51
    .line 52
    .line 53
    move-result-object p2

    .line 54
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    new-instance v1, LS/M0;

    .line 59
    .line 60
    const/16 v2, 0x9

    .line 61
    .line 62
    invoke-direct {v1, p1, v2}, LS/M0;-><init>(Ljava/lang/Object;I)V

    .line 63
    .line 64
    .line 65
    new-instance p1, Lcom/apple/android/music/common/views/EmojiSearchFragment$sam$androidx_lifecycle_Observer$0;

    .line 66
    .line 67
    invoke-direct {p1, v1}, Lcom/apple/android/music/common/views/EmojiSearchFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, v0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p3}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 78
    .line 79
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getOnEmojiKeySearchLiveData()Landroidx/lifecycle/H;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    new-instance p3, LO4/D;

    .line 88
    .line 89
    const/4 v0, 0x5

    .line 90
    invoke-direct {p3, p0, v0}, LO4/D;-><init>(Ljava/lang/Object;I)V

    .line 91
    .line 92
    .line 93
    new-instance v0, Lcom/apple/android/music/common/views/EmojiSearchFragment$sam$androidx_lifecycle_Observer$0;

    .line 94
    .line 95
    invoke-direct {v0, p3}, Lcom/apple/android/music/common/views/EmojiSearchFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, p2, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->a:Lq8/w3;

    .line 102
    .line 103
    if-eqz p1, :cond_0

    .line 104
    .line 105
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 106
    .line 107
    if-eqz p1, :cond_0

    .line 108
    .line 109
    new-instance p2, LD9/b;

    .line 110
    .line 111
    const/4 p3, 0x2

    .line 112
    invoke-direct {p2, p0, p3}, LD9/b;-><init>(Ljava/lang/Object;I)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 116
    .line 117
    .line 118
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->a:Lq8/w3;

    .line 119
    .line 120
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 124
    .line 125
    const-string p1, "getRoot(...)"

    .line 126
    .line 127
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    return-object p0
.end method

.method public final onPause()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 3

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    const p2, 0x7f0a0348

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    check-cast p2, Landroidx/recyclerview/widget/RecyclerView;

    .line 17
    .line 18
    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-direct {v0, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 28
    .line 29
    .line 30
    new-instance v0, Lcom/apple/android/music/common/views/X;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->d:Landroidx/lifecycle/d0;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 39
    .line 40
    invoke-direct {v0, v1}, Lcom/apple/android/music/common/views/X;-><init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V

    .line 41
    .line 42
    .line 43
    iput-object v0, p0, Lcom/apple/android/music/common/views/EmojiSearchFragment;->b:Lcom/apple/android/music/common/views/X;

    .line 44
    .line 45
    invoke-virtual {p2, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 46
    .line 47
    .line 48
    const p2, 0x7f0a0998

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    const-string v0, "findViewById(...)"

    .line 56
    .line 57
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast p2, Lcom/apple/android/music/common/views/CustomSearchView;

    .line 61
    .line 62
    const v0, 0x7f0a098a

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    check-cast v0, Landroid/widget/EditText;

    .line 70
    .line 71
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    const v2, 0x7f06010f

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setHintTextColor(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    new-instance v1, Lcom/apple/android/music/common/views/EmojiSearchFragment$a;

    .line 101
    .line 102
    invoke-direct {v1, p2, p0, p1}, Lcom/apple/android/music/common/views/EmojiSearchFragment$a;-><init>(Lcom/apple/android/music/common/views/CustomSearchView;Lcom/apple/android/music/common/views/EmojiSearchFragment;Landroid/view/View;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 106
    .line 107
    .line 108
    new-instance p1, Lcom/apple/android/music/common/views/EmojiSearchFragment$b;

    .line 109
    .line 110
    invoke-direct {p1, p0}, Lcom/apple/android/music/common/views/EmojiSearchFragment$b;-><init>(Lcom/apple/android/music/common/views/EmojiSearchFragment;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2, p1}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextListener(Landroidx/appcompat/widget/SearchView$m;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method
