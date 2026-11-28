.class public final Lcom/apple/android/music/collection/fragment/DialogHostFragment;
.super Landroidx/fragment/app/DialogFragment;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/collection/fragment/DialogHostFragment$a;,
        Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/android/music/collection/fragment/DialogHostFragment;",
        "Landroidx/fragment/app/DialogFragment;",
        "<init>",
        "()V",
        "b",
        "a",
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


# static fields
.field public static final d:Ljava/lang/String;

.field public static final e:Ljava/lang/String;

.field public static final f:Ljava/lang/String;

.field public static final g:Ljava/lang/String;

.field public static final h:Ljava/lang/String;


# instance fields
.field public a:Ljava/lang/String;

.field public final b:Landroidx/lifecycle/d0;

.field public final c:Landroidx/lifecycle/d0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Lcom/apple/android/music/collection/fragment/DialogHostFragment;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, ".BUNDLE_KEY_CLASS"

    .line 14
    .line 15
    invoke-static {v2, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sput-object v2, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    const-string v3, ".BUNDLE_KEY_THEME"

    .line 30
    .line 31
    invoke-static {v2, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    sput-object v2, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->e:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-string v3, ".BUNDLE_WIDTH_RESOURCE"

    .line 46
    .line 47
    invoke-static {v2, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    sput-object v2, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->f:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-interface {v2}, Lvi/d;->h()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const-string v3, ".BUNDLE_HEIGHT_RESOURCE"

    .line 62
    .line 63
    invoke-static {v2, v3}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    sput-object v2, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->g:Ljava/lang/String;

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-interface {v0}, Lvi/d;->h()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    const-string v1, ".KEY_GUEST_FRAGMENT_TAG"

    .line 78
    .line 79
    invoke-static {v0, v1}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sput-object v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->h:Ljava/lang/String;

    .line 84
    .line 85
    return-void
.end method

.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/DialogFragment;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lcom/apple/android/music/collection/fragment/DialogHostFragment$c;

    .line 13
    .line 14
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$c;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, Lcom/apple/android/music/collection/fragment/DialogHostFragment$d;

    .line 18
    .line 19
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$d;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v4, Lcom/apple/android/music/collection/fragment/DialogHostFragment$e;

    .line 23
    .line 24
    invoke-direct {v4, p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$e;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->b:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    new-instance v1, Lcom/apple/android/music/collection/fragment/DialogHostFragment$f;

    .line 34
    .line 35
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$f;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;)V

    .line 36
    .line 37
    .line 38
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 39
    .line 40
    new-instance v3, Lcom/apple/android/music/collection/fragment/DialogHostFragment$g;

    .line 41
    .line 42
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$g;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment$f;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    const-class v2, Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 50
    .line 51
    invoke-virtual {v0, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    new-instance v2, Lcom/apple/android/music/collection/fragment/DialogHostFragment$h;

    .line 56
    .line 57
    invoke-direct {v2, v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$h;-><init>(Lai/k;)V

    .line 58
    .line 59
    .line 60
    new-instance v3, Lcom/apple/android/music/collection/fragment/DialogHostFragment$i;

    .line 61
    .line 62
    invoke-direct {v3, v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$i;-><init>(Lai/k;)V

    .line 63
    .line 64
    .line 65
    new-instance v4, Lcom/apple/android/music/collection/fragment/DialogHostFragment$j;

    .line 66
    .line 67
    invoke-direct {v4, p0, v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$j;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;Lai/k;)V

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v0, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->c:Landroidx/lifecycle/d0;

    .line 75
    .line 76
    return-void
.end method


# virtual methods
.method public final d1()Lcom/apple/android/music/collection/DialogHostViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->c:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final e1()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/fragment/app/G;->Q()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iget-object p0, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    instance-of v0, p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    check-cast p0, Lcom/apple/android/music/common/BaseActivityFragment;

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    :goto_0
    if-eqz p0, :cond_2

    .line 31
    .line 32
    invoke-virtual {p0}, Landroidx/fragment/app/o;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onBackPressed()Z

    .line 36
    .line 37
    .line 38
    :cond_2
    :goto_1
    return-void
.end method

.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    .line 1
    const-string v0, "dialog"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCancel(Landroid/content/DialogInterface;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->e1()V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->e:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    :goto_0
    if-eqz p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v0, 0x0

    .line 31
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    invoke-virtual {p0, v0, p1}, Landroidx/fragment/app/DialogFragment;->setStyle(II)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 5

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Landroidx/databinding/g;->b:Lq8/W2;

    .line 7
    .line 8
    const v1, 0x7f0d023c

    .line 9
    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-static {p1, v1, p2, v2, v0}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lq8/q4;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const/4 v0, 0x1

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    const-string v1, "intent_key_is_dialog_flow_origin"

    .line 26
    .line 27
    invoke-virtual {p2, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-ne p2, v0, :cond_0

    .line 32
    .line 33
    iget-object p2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 34
    .line 35
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    const v1, 0x7f0804f7

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, v1}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p1, p2}, Lq8/q4;->r0(Landroid/graphics/drawable/Drawable;)V

    .line 47
    .line 48
    .line 49
    iget-object p2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 50
    .line 51
    invoke-virtual {p2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    const v1, 0x7f140295

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    iget-object v1, p1, Lq8/q4;->c0:Landroid/widget/ImageView;

    .line 63
    .line 64
    invoke-virtual {v1, p2}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 65
    .line 66
    .line 67
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    const/4 v1, 0x0

    .line 72
    if-eqz p2, :cond_1

    .line 73
    .line 74
    sget-object v3, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {p2, v3}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    move-object p2, v1

    .line 82
    :goto_0
    instance-of v3, p2, Ljava/lang/Class;

    .line 83
    .line 84
    if-eqz v3, :cond_2

    .line 85
    .line 86
    check-cast p2, Ljava/lang/Class;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    move-object p2, v1

    .line 90
    :goto_1
    if-eqz p2, :cond_3

    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    :cond_3
    instance-of p2, v1, Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;

    .line 97
    .line 98
    if-eqz p2, :cond_4

    .line 99
    .line 100
    move-object p2, v1

    .line 101
    check-cast p2, Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;

    .line 102
    .line 103
    invoke-interface {p2}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;->getItemDrawable()Landroid/graphics/drawable/Drawable;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-virtual {p1, p2}, Lq8/q4;->o0(Landroid/graphics/drawable/Drawable;)V

    .line 108
    .line 109
    .line 110
    :cond_4
    instance-of p2, v1, Landroidx/fragment/app/o;

    .line 111
    .line 112
    if-eqz p2, :cond_5

    .line 113
    .line 114
    if-nez p3, :cond_5

    .line 115
    .line 116
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    invoke-virtual {p2}, Landroidx/fragment/app/G;->Q()Z

    .line 121
    .line 122
    .line 123
    move-result p2

    .line 124
    if-nez p2, :cond_7

    .line 125
    .line 126
    move-object p2, v1

    .line 127
    check-cast p2, Landroidx/fragment/app/o;

    .line 128
    .line 129
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 130
    .line 131
    .line 132
    move-result-object p3

    .line 133
    invoke-virtual {p2, p3}, Landroidx/fragment/app/o;->setArguments(Landroid/os/Bundle;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 137
    .line 138
    .line 139
    move-result-object p3

    .line 140
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    new-instance v3, Landroidx/fragment/app/a;

    .line 144
    .line 145
    invoke-direct {v3, p3}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/G;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    move-result-object p3

    .line 152
    invoke-virtual {p3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p3

    .line 156
    iput-object p3, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->a:Ljava/lang/String;

    .line 157
    .line 158
    const v4, 0x7f0a02fb

    .line 159
    .line 160
    .line 161
    invoke-virtual {v3, v4, p2, p3, v0}, Landroidx/fragment/app/a;->d(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    .line 162
    .line 163
    .line 164
    new-instance p2, Lcom/apple/android/music/collection/fragment/a;

    .line 165
    .line 166
    check-cast v1, Landroidx/fragment/app/o;

    .line 167
    .line 168
    invoke-direct {p2, v1, p0}, Lcom/apple/android/music/collection/fragment/a;-><init>(Landroidx/fragment/app/o;Lcom/apple/android/music/collection/fragment/DialogHostFragment;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v3, p2}, Landroidx/fragment/app/S;->f(Ljava/lang/Runnable;)V

    .line 172
    .line 173
    .line 174
    invoke-virtual {v3, v2}, Landroidx/fragment/app/a;->h(Z)I

    .line 175
    .line 176
    .line 177
    goto :goto_2

    .line 178
    :cond_5
    if-nez p2, :cond_6

    .line 179
    .line 180
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    goto :goto_2

    .line 184
    :cond_6
    if-eqz p3, :cond_7

    .line 185
    .line 186
    sget-object p2, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->h:Ljava/lang/String;

    .line 187
    .line 188
    invoke-virtual {p3, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-result-object p2

    .line 192
    iput-object p2, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->a:Ljava/lang/String;

    .line 193
    .line 194
    :cond_7
    :goto_2
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 198
    .line 199
    .line 200
    move-result-object p2

    .line 201
    invoke-virtual {p1, p2}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 202
    .line 203
    .line 204
    iget-object p2, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->b:Landroidx/lifecycle/d0;

    .line 205
    .line 206
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object p3

    .line 210
    check-cast p3, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 211
    .line 212
    invoke-virtual {p3}, Lcom/apple/android/music/collection/DialogFlowViewModel;->getPromptMessageLiveResult()Landroidx/lifecycle/H;

    .line 213
    .line 214
    .line 215
    move-result-object p3

    .line 216
    invoke-virtual {p1, p3}, Lq8/q4;->t0(Landroidx/lifecycle/H;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 220
    .line 221
    .line 222
    move-result-object p3

    .line 223
    invoke-virtual {p3}, Lcom/apple/android/music/collection/DialogHostViewModel;->getActionModeTitleLiveResult()Landroidx/lifecycle/H;

    .line 224
    .line 225
    .line 226
    move-result-object p3

    .line 227
    invoke-virtual {p1, p3}, Lq8/q4;->p0(Landroidx/lifecycle/H;)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {p2}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object p2

    .line 234
    check-cast p2, Lcom/apple/android/music/collection/DialogFlowViewModel;

    .line 235
    .line 236
    invoke-virtual {p2}, Lcom/apple/android/music/collection/DialogFlowViewModel;->getPromptMessageLiveResult()Landroidx/lifecycle/H;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 241
    .line 242
    .line 243
    move-result-object p3

    .line 244
    new-instance v0, LY9/g;

    .line 245
    .line 246
    const/4 v1, 0x1

    .line 247
    invoke-direct {v0, p1, v1, p0}, LY9/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 248
    .line 249
    .line 250
    new-instance v1, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 251
    .line 252
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p2, p3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 256
    .line 257
    .line 258
    new-instance p2, Lcom/apple/android/music/collection/fragment/b;

    .line 259
    .line 260
    const/4 p3, 0x0

    .line 261
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/fragment/b;-><init>(Landroidx/fragment/app/o;I)V

    .line 262
    .line 263
    .line 264
    iget-object p3, p1, Lq8/q4;->c0:Landroid/widget/ImageView;

    .line 265
    .line 266
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 267
    .line 268
    .line 269
    new-instance p2, Lcom/apple/android/music/collection/fragment/c;

    .line 270
    .line 271
    const/4 p3, 0x0

    .line 272
    invoke-direct {p2, p0, p3}, Lcom/apple/android/music/collection/fragment/c;-><init>(Ljava/lang/Object;I)V

    .line 273
    .line 274
    .line 275
    iget-object p3, p1, Lq8/q4;->d0:Landroid/widget/ImageView;

    .line 276
    .line 277
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 278
    .line 279
    .line 280
    new-instance p2, Lcom/apple/android/music/collection/fragment/d;

    .line 281
    .line 282
    invoke-direct {p2, p0, p1, p1}, Lcom/apple/android/music/collection/fragment/d;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;Lq8/q4;Lq8/q4;)V

    .line 283
    .line 284
    .line 285
    iget-object p3, p1, Lq8/q4;->Y:Landroid/widget/ImageView;

    .line 286
    .line 287
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 288
    .line 289
    .line 290
    new-instance p2, Lcom/apple/android/music/collection/fragment/e;

    .line 291
    .line 292
    invoke-direct {p2, p0, p1, p1}, Lcom/apple/android/music/collection/fragment/e;-><init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;Lq8/q4;Lq8/q4;)V

    .line 293
    .line 294
    .line 295
    iget-object p3, p1, Lq8/q4;->Z:Landroid/widget/ImageView;

    .line 296
    .line 297
    invoke-virtual {p3, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 301
    .line 302
    .line 303
    move-result-object p2

    .line 304
    invoke-virtual {p2}, Lcom/apple/android/music/collection/DialogHostViewModel;->getPositiveOptionEnabledLiveResult()Landroidx/lifecycle/H;

    .line 305
    .line 306
    .line 307
    move-result-object p2

    .line 308
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 309
    .line 310
    .line 311
    move-result-object p3

    .line 312
    new-instance v0, LM0/s;

    .line 313
    .line 314
    const/4 v1, 0x4

    .line 315
    invoke-direct {v0, p1, v1}, LM0/s;-><init>(Ljava/lang/Object;I)V

    .line 316
    .line 317
    .line 318
    new-instance v1, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 319
    .line 320
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {p2, p3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 327
    .line 328
    .line 329
    move-result-object p2

    .line 330
    invoke-virtual {p2}, Lcom/apple/android/music/collection/DialogHostViewModel;->getPositiveOptionVisibleLiveResult()Landroidx/lifecycle/H;

    .line 331
    .line 332
    .line 333
    move-result-object p2

    .line 334
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 335
    .line 336
    .line 337
    move-result-object p3

    .line 338
    new-instance v0, LY9/i;

    .line 339
    .line 340
    const/4 v1, 0x2

    .line 341
    invoke-direct {v0, p1, v1}, LY9/i;-><init>(Ljava/lang/Object;I)V

    .line 342
    .line 343
    .line 344
    new-instance v1, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 345
    .line 346
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {p2, p3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 353
    .line 354
    .line 355
    move-result-object p2

    .line 356
    invoke-virtual {p2}, Lcom/apple/android/music/collection/DialogHostViewModel;->getActionModeActiveLiveResult()Landroidx/lifecycle/H;

    .line 357
    .line 358
    .line 359
    move-result-object p2

    .line 360
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 361
    .line 362
    .line 363
    move-result-object p3

    .line 364
    new-instance v0, LSb/N2;

    .line 365
    .line 366
    const/4 v1, 0x2

    .line 367
    invoke-direct {v0, p1, v1}, LSb/N2;-><init>(Ljava/lang/Object;I)V

    .line 368
    .line 369
    .line 370
    new-instance v1, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 371
    .line 372
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {p2, p3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 379
    .line 380
    .line 381
    move-result-object p2

    .line 382
    invoke-virtual {p2}, Lcom/apple/android/music/collection/DialogHostViewModel;->getNegativeOptionDrawableLiveResult()Landroidx/lifecycle/H;

    .line 383
    .line 384
    .line 385
    move-result-object p2

    .line 386
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 387
    .line 388
    .line 389
    move-result-object p3

    .line 390
    new-instance v0, LW/n;

    .line 391
    .line 392
    const/4 v1, 0x4

    .line 393
    invoke-direct {v0, p1, v1}, LW/n;-><init>(Ljava/lang/Object;I)V

    .line 394
    .line 395
    .line 396
    new-instance v1, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 397
    .line 398
    invoke-direct {v1, v0}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {p2, p3, v1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {p0}, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d1()Lcom/apple/android/music/collection/DialogHostViewModel;

    .line 405
    .line 406
    .line 407
    move-result-object p2

    .line 408
    invoke-virtual {p2}, Lcom/apple/android/music/collection/DialogHostViewModel;->getPositiveOptionDrawableLiveResult()Landroidx/lifecycle/H;

    .line 409
    .line 410
    .line 411
    move-result-object p2

    .line 412
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 413
    .line 414
    .line 415
    move-result-object p0

    .line 416
    new-instance p3, LBa/c0;

    .line 417
    .line 418
    const/4 v0, 0x3

    .line 419
    invoke-direct {p3, p1, v0}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 420
    .line 421
    .line 422
    new-instance v0, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;

    .line 423
    .line 424
    invoke-direct {v0, p3}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {p2, p0, v0}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 428
    .line 429
    .line 430
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 431
    .line 432
    return-object p0
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "outState"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Landroidx/fragment/app/DialogFragment;->onSaveInstanceState(Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    sget-object v0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->h:Ljava/lang/String;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, v0, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 4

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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const/4 v0, -0x1

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    sget-object v2, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->f:Ljava/lang/String;

    .line 18
    .line 19
    invoke-virtual {p2, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    :try_start_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 30
    .line 31
    .line 32
    move-result p2
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    goto :goto_0

    .line 34
    :catch_0
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    invoke-virtual {v2, p2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    :goto_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    goto :goto_1

    .line 47
    :cond_0
    move-object p2, v1

    .line 48
    :goto_1
    if-eqz p2, :cond_1

    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result p2

    .line 54
    goto :goto_2

    .line 55
    :cond_1
    move p2, v0

    .line 56
    :goto_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-eqz v2, :cond_3

    .line 61
    .line 62
    sget-object v3, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->g:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    :try_start_1
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 75
    .line 76
    .line 77
    move-result p1
    :try_end_1
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    .line 78
    goto :goto_3

    .line 79
    :catch_1
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    :goto_3
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    :cond_2
    if-eqz v1, :cond_3

    .line 92
    .line 93
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 94
    .line 95
    .line 96
    move-result v0

    .line 97
    :cond_3
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    if-eqz p1, :cond_4

    .line 102
    .line 103
    invoke-virtual {p1}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-eqz p1, :cond_4

    .line 108
    .line 109
    invoke-virtual {p1, p2, v0}, Landroid/view/Window;->setLayout(II)V

    .line 110
    .line 111
    .line 112
    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    if-eqz p1, :cond_5

    .line 117
    .line 118
    const/4 p2, 0x0

    .line 119
    invoke-virtual {p1, p2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 120
    .line 121
    .line 122
    :cond_5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    if-eqz p1, :cond_6

    .line 127
    .line 128
    const-string p2, "intent_key_is_dialog_flow_origin"

    .line 129
    .line 130
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    const/4 p2, 0x1

    .line 135
    if-ne p1, p2, :cond_6

    .line 136
    .line 137
    invoke-virtual {p0}, Landroidx/fragment/app/DialogFragment;->getDialog()Landroid/app/Dialog;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    if-eqz p0, :cond_6

    .line 142
    .line 143
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    if-eqz p0, :cond_6

    .line 148
    .line 149
    const p1, 0x7f15001d

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0, p1}, Landroid/view/Window;->setWindowAnimations(I)V

    .line 153
    .line 154
    .line 155
    :cond_6
    return-void
.end method
