.class public final synthetic Lcom/apple/android/music/profiles/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic f:Lcom/apple/android/music/common/t0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/common/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/b0;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/b0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/b0;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/b0;->d:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/profiles/b0;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/profiles/b0;->f:Lcom/apple/android/music/common/t0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/s1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p1, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 6
    .line 7
    instance-of p2, p1, Lq8/ye;

    .line 8
    .line 9
    if-eqz p2, :cond_0

    .line 10
    .line 11
    check-cast p1, Lq8/ye;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    :goto_0
    iget-object v1, p0, Lcom/apple/android/music/profiles/b0;->b:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/apple/android/music/profiles/b0;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object v2, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 22
    .line 23
    const-string p2, "getRoot(...)"

    .line 24
    .line 25
    invoke-static {v2, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    iget-object p2, p0, Lcom/apple/android/music/profiles/b0;->e:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getTitle()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    const/4 p2, 0x1

    .line 39
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    iget-object v0, p0, Lcom/apple/android/music/profiles/b0;->d:Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;

    .line 44
    .line 45
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController$c;->g(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget-object p2, p1, Lq8/ye;->g0:Lcom/apple/android/music/common/SwipingTrackActionButton;

    .line 49
    .line 50
    invoke-virtual {p2, v3}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->setMediaEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 51
    .line 52
    .line 53
    new-instance p2, Lcom/apple/android/music/listennow/q;

    .line 54
    .line 55
    iget-object p3, p0, Lcom/apple/android/music/profiles/b0;->f:Lcom/apple/android/music/common/t0;

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    invoke-direct {p2, p3, v3, v0}, Lcom/apple/android/music/listennow/q;-><init>(Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p1, Lq8/ye;->c0:Landroid/widget/ImageView;

    .line 62
    .line 63
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/profiles/b0;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 67
    .line 68
    invoke-interface {p0, v1, v3}, Lcom/apple/android/music/profiles/X;->onConfigureImpressions(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 69
    .line 70
    .line 71
    return-void
.end method
