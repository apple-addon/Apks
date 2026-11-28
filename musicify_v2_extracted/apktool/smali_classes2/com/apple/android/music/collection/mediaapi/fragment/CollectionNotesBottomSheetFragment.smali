.class public final Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;
.super Lcom/google/android/material/bottomsheet/c;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/collection/mediaapi/fragment/F;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;",
        "Lcom/google/android/material/bottomsheet/c;",
        "Lcom/apple/android/music/collection/mediaapi/fragment/F;",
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


# static fields
.field public static final synthetic b:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/google/android/material/bottomsheet/c;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$a;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$a;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$b;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$b;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$c;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$c;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;->a:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final getTheme()I
    .locals 0

    .line 1
    const p0, 0x7f15022f

    .line 2
    .line 3
    .line 4
    return p0
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    const-string p3, "inflater"

    .line 2
    .line 3
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 7
    .line 8
    const v0, 0x7f0d0171

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p1, v0, p2, v1, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    check-cast p1, Lq8/O1;

    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getParentFragmentManager()Landroidx/fragment/app/G;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    const-string p3, "getParentFragmentManager(...)"

    .line 23
    .line 24
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p0, p0, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/F;->e(Lcom/apple/android/music/collection/mediaapi/fragment/F;Landroidx/fragment/app/G;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_2

    .line 32
    .line 33
    iget-object p2, p1, Lq8/O1;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 34
    .line 35
    const-string p3, "notesText"

    .line 36
    .line 37
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 41
    .line 42
    .line 43
    move-result-object p3

    .line 44
    const/4 v0, 0x0

    .line 45
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/fragment/F;->s:Lcom/apple/android/music/collection/mediaapi/fragment/F$a;

    .line 46
    .line 47
    if-eqz p3, :cond_0

    .line 48
    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    sget-object v2, Lcom/apple/android/music/collection/mediaapi/fragment/F$a;->b:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    if-eqz p3, :cond_0

    .line 59
    .line 60
    const-string v2, "\n"

    .line 61
    .line 62
    const-string v3, "<br />"

    .line 63
    .line 64
    invoke-static {p3, v2, v3}, LGj/w;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p3

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    move-object p3, v0

    .line 70
    :goto_0
    invoke-static {p3}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 71
    .line 72
    .line 73
    move-result-object p3

    .line 74
    sget-object v2, Landroid/widget/TextView$BufferType;->SPANNABLE:Landroid/widget/TextView$BufferType;

    .line 75
    .line 76
    invoke-virtual {p2, p3, v2}, Lcom/apple/android/music/common/views/CustomTextView;->setText(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V

    .line 77
    .line 78
    .line 79
    iget-object p2, p1, Lq8/O1;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 80
    .line 81
    const-string p3, "notesCollectionTitle"

    .line 82
    .line 83
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-eqz p0, :cond_1

    .line 91
    .line 92
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    sget-object p3, Lcom/apple/android/music/collection/mediaapi/fragment/F$a;->c:Ljava/lang/String;

    .line 96
    .line 97
    invoke-virtual {p0, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    :cond_1
    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 102
    .line 103
    .line 104
    :cond_2
    iget-object p0, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 105
    .line 106
    return-object p0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 2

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
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    instance-of p2, p2, Lcom/apple/android/music/common/MainActivity;

    .line 14
    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment;->a:Landroidx/lifecycle/d0;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/apple/android/music/common/MainActivityViewModel;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveNavBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    new-instance v1, Lcom/apple/android/music/collection/mediaapi/fragment/C;

    .line 39
    .line 40
    invoke-direct {v1, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/C;-><init>(Landroid/view/View;I)V

    .line 41
    .line 42
    .line 43
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0;

    .line 44
    .line 45
    invoke-direct {p1, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/CollectionNotesBottomSheetFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, p0, p1}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method
