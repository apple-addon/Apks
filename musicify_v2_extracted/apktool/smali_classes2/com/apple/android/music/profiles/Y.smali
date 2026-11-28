.class public final synthetic Lcom/apple/android/music/profiles/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public final synthetic d:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic f:Landroid/content/Context;

.field public final synthetic g:Lcom/apple/android/music/common/t0;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Landroid/content/Context;Lcom/apple/android/music/common/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/Y;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/Y;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/Y;->c:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/Y;->d:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/profiles/Y;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/profiles/Y;->f:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/profiles/Y;->g:Lcom/apple/android/music/common/t0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/A1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 6
    .line 7
    instance-of p2, p1, Lq8/We;

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    check-cast p1, Lq8/We;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/profiles/Y;->a:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/apple/android/music/profiles/Y;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    if-eqz p1, :cond_3

    .line 20
    .line 21
    const-string p2, "getRoot(...)"

    .line 22
    .line 23
    iget-object v2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 24
    .line 25
    invoke-static {v2, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    check-cast p2, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 35
    .line 36
    iget-object v0, p0, Lcom/apple/android/music/profiles/Y;->f:Landroid/content/Context;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const v5, 0x7f070194

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    invoke-static {v4, v0}, Lq8/G0;->c(FLandroid/content/Context;)F

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    float-to-int v0, v0

    .line 54
    invoke-virtual {p2, v0}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginStart(I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v2, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 58
    .line 59
    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    if-eqz v3, :cond_1

    .line 63
    .line 64
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    iget-object p2, p0, Lcom/apple/android/music/profiles/Y;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 69
    .line 70
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v5

    .line 74
    const/4 p2, 0x0

    .line 75
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 76
    .line 77
    .line 78
    move-result-object v6

    .line 79
    iget-object v0, p0, Lcom/apple/android/music/profiles/Y;->d:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;

    .line 80
    .line 81
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;->g(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    :cond_1
    iget-object p1, p1, Lq8/We;->Y:Lcom/apple/android/music/common/SwipingPageHeaderActionButton;

    .line 85
    .line 86
    invoke-virtual {p1, v3}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setMediaEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 87
    .line 88
    .line 89
    new-instance p2, LGf/x;

    .line 90
    .line 91
    iget-object p3, p0, Lcom/apple/android/music/profiles/Y;->g:Lcom/apple/android/music/common/t0;

    .line 92
    .line 93
    const/4 v0, 0x3

    .line 94
    invoke-direct {p2, p3, v0}, LGf/x;-><init>(Ljava/lang/Object;I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 102
    .line 103
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 104
    .line 105
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p0

    .line 109
    :cond_3
    :goto_1
    if-eqz v1, :cond_4

    .line 110
    .line 111
    if-eqz v3, :cond_4

    .line 112
    .line 113
    iget-object p0, p0, Lcom/apple/android/music/profiles/Y;->c:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 114
    .line 115
    invoke-interface {p0, v1, v3}, Lcom/apple/android/music/profiles/X;->onConfigureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    return-void
.end method
