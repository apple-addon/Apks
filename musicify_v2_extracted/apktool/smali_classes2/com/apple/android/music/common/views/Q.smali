.class public final Lcom/apple/android/music/common/views/Q;
.super Landroidx/fragment/app/o;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/common/views/Q;",
        "Landroidx/fragment/app/o;",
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
.field public final a:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LBa/i;

    .line 5
    .line 6
    const/4 v1, 0x3

    .line 7
    invoke-direct {v0, p0, v1}, LBa/i;-><init>(Ljava/lang/Object;I)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 11
    .line 12
    new-instance v2, Lcom/apple/android/music/common/views/Q$a;

    .line 13
    .line 14
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/views/Q$a;-><init>(LBa/i;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 22
    .line 23
    const-class v2, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    new-instance v2, Lcom/apple/android/music/common/views/Q$b;

    .line 30
    .line 31
    invoke-direct {v2, v0}, Lcom/apple/android/music/common/views/Q$b;-><init>(Lai/k;)V

    .line 32
    .line 33
    .line 34
    new-instance v3, Lcom/apple/android/music/common/views/Q$c;

    .line 35
    .line 36
    invoke-direct {v3, v0}, Lcom/apple/android/music/common/views/Q$c;-><init>(Lai/k;)V

    .line 37
    .line 38
    .line 39
    new-instance v4, Lcom/apple/android/music/common/views/Q$d;

    .line 40
    .line 41
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/common/views/Q$d;-><init>(Lcom/apple/android/music/common/views/Q;Lai/k;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Lcom/apple/android/music/common/views/Q;->a:Landroidx/lifecycle/d0;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 6

    .line 1
    const/4 p3, 0x3

    .line 2
    const-string v0, "inflater"

    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string v1, "groupId"

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 v0, 0x0

    .line 25
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/common/views/Q;->a:Landroidx/lifecycle/d0;

    .line 26
    .line 27
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 32
    .line 33
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    invoke-virtual {v2, v3}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojisByGroupId(I)V

    .line 41
    .line 42
    .line 43
    sget v2, Lq8/s3;->Y:I

    .line 44
    .line 45
    sget-object v2, Landroidx/databinding/g;->b:Lq8/W2;

    .line 46
    .line 47
    const v3, 0x7f0d020f

    .line 48
    .line 49
    .line 50
    const/4 v4, 0x1

    .line 51
    invoke-static {p1, v3, p2, v4, v2}, Landroidx/databinding/ViewDataBinding;->w(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lq8/s3;

    .line 56
    .line 57
    const-string p2, "inflate(...)"

    .line 58
    .line 59
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object p2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 63
    .line 64
    const v2, 0x7f0a034e

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Lcom/apple/android/music/common/views/CustomTextView;

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_1

    .line 78
    .line 79
    const v0, 0x7f140794

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(I)V

    .line 83
    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_1
    const v0, 0x7f14078a

    .line 87
    .line 88
    .line 89
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(I)V

    .line 90
    .line 91
    .line 92
    :goto_1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;

    .line 93
    .line 94
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object v3

    .line 98
    const-string v4, "requireContext(...)"

    .line 99
    .line 100
    invoke-static {v3, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    check-cast v4, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 108
    .line 109
    invoke-direct {v0, v3, v4}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardEpoxyController;-><init>(Landroid/content/Context;Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    check-cast v3, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 117
    .line 118
    invoke-virtual {v3}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojiKeysLiveData()Landroidx/lifecycle/H;

    .line 119
    .line 120
    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    new-instance v5, LD1/h;

    .line 127
    .line 128
    invoke-direct {v5, v2, p3, v0}, LD1/h;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    new-instance v2, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;

    .line 132
    .line 133
    invoke-direct {v2, v5}, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v3, v4, v2}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 137
    .line 138
    .line 139
    new-instance v2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 140
    .line 141
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 142
    .line 143
    .line 144
    const/16 v3, 0x8

    .line 145
    .line 146
    invoke-direct {v2, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 147
    .line 148
    .line 149
    iget-object p1, p1, Lq8/s3;->X:Lcom/airbnb/epoxy/EpoxyRecyclerView;

    .line 150
    .line 151
    invoke-virtual {p1, v2}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$n;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v0}, Lcom/airbnb/epoxy/EpoxyRecyclerView;->setController(Lcom/airbnb/epoxy/r;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v1}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p1

    .line 161
    check-cast p1, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 162
    .line 163
    invoke-virtual {p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getOnEmojiKeyVariationSelectedLiveData()Landroidx/lifecycle/H;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    new-instance v1, LU5/G;

    .line 172
    .line 173
    invoke-direct {v1, p0, p3}, LU5/G;-><init>(Ljava/lang/Object;I)V

    .line 174
    .line 175
    .line 176
    new-instance p0, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;

    .line 177
    .line 178
    invoke-direct {p0, v1}, Lcom/apple/android/music/common/views/EmojiKeyboard$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1, v0, p0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 182
    .line 183
    .line 184
    return-object p2
.end method
