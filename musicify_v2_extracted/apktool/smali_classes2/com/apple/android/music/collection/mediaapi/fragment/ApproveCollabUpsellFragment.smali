.class public final Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;
.super Lcom/apple/android/music/social/lightidentity/a;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;",
        "Lcom/apple/android/music/social/lightidentity/a;",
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
.field public static final synthetic j:I


# instance fields
.field public h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/social/lightidentity/a;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 4

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/social/lightidentity/a;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-virtual {p0, p2}, Lcom/apple/android/music/social/lightidentity/a;->showLoader(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    const-string p3, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel"

    .line 19
    .line 20
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    check-cast p2, Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 24
    .line 25
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 26
    .line 27
    const p2, 0x7f0a0692

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Landroid/view/ViewStub;

    .line 35
    .line 36
    new-instance p3, Lkotlin/jvm/internal/F;

    .line 37
    .line 38
    invoke-direct {p3}, Lkotlin/jvm/internal/F;-><init>()V

    .line 39
    .line 40
    .line 41
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/q;

    .line 42
    .line 43
    invoke-direct {v0, p3, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/q;-><init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, v0}, Landroid/view/ViewStub;->setOnInflateListener(Landroid/view/ViewStub$OnInflateListener;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 50
    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;->getRefreshLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-eqz v0, :cond_0

    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    new-instance v2, LD1/y;

    .line 64
    .line 65
    const/4 v3, 0x1

    .line 66
    invoke-direct {v2, p0, v3, p3}, LD1/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment$sam$androidx_lifecycle_Observer$0;

    .line 70
    .line 71
    invoke-direct {p3, v2}, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0, v1, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 75
    .line 76
    .line 77
    :cond_0
    const p3, 0x7f0d016d

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2, p3}, Landroid/view/ViewStub;->setLayoutResource(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 84
    .line 85
    .line 86
    const p2, 0x7f0a02a2

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    const/16 p3, 0x8

    .line 94
    .line 95
    invoke-virtual {p2, p3}, Landroid/view/View;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    const p2, 0x7f0a00dd

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 102
    .line 103
    .line 104
    move-result-object p2

    .line 105
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 106
    .line 107
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/r;

    .line 108
    .line 109
    const/4 v0, 0x0

    .line 110
    invoke-direct {p3, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/r;-><init>(Ljava/lang/Object;I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 114
    .line 115
    .line 116
    const p2, 0x7f0a02e1

    .line 117
    .line 118
    .line 119
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    check-cast p2, Lcom/apple/android/music/common/views/CustomTextButton;

    .line 124
    .line 125
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/fragment/s;

    .line 126
    .line 127
    invoke-direct {p3, p0, v0}, Lcom/apple/android/music/collection/mediaapi/fragment/s;-><init>(Ljava/lang/Object;I)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 131
    .line 132
    .line 133
    return-object p1
.end method
