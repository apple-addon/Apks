.class public final Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->buildModelsInternal(Lcom/apple/android/music/mediaapi/models/Album;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/b0<",
        "Lcom/apple/android/music/i1;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$l;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/i1;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p2, Lcom/airbnb/epoxy/l$a;->a:Landroidx/databinding/ViewDataBinding;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object p2, p1

    .line 12
    :goto_0
    instance-of p3, p2, Lq8/O3;

    .line 13
    .line 14
    if-eqz p3, :cond_1

    .line 15
    .line 16
    check-cast p2, Lq8/O3;

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move-object p2, p1

    .line 20
    :goto_1
    if-eqz p2, :cond_3

    .line 21
    .line 22
    new-instance p3, Lcom/apple/android/music/collection/mediaapi/controller/a;

    .line 23
    .line 24
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$l;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 25
    .line 26
    invoke-direct {p3, p0}, Lcom/apple/android/music/collection/mediaapi/controller/a;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->access$getCallbacks$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Lo7/A;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-interface {v0}, Lo7/A;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :cond_2
    invoke-virtual {p2, p1}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p3}, Lq8/O3;->o0(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->access$getAlbumPageViewController$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Lo7/E;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p2, p1}, Lq8/O3;->p0(Lcom/apple/android/music/common/R0;)V

    .line 50
    .line 51
    .line 52
    new-instance p1, Lcom/apple/android/music/settings2/fragment/E;

    .line 53
    .line 54
    const/4 p3, 0x1

    .line 55
    invoke-direct {p1, p0, p3}, Lcom/apple/android/music/settings2/fragment/E;-><init>(Ljava/lang/Object;I)V

    .line 56
    .line 57
    .line 58
    iget-object p2, p2, Lq8/O3;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 59
    .line 60
    invoke-virtual {p2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 61
    .line 62
    .line 63
    invoke-static {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->access$getCallbacks$p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)Lo7/A;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    if-eqz p0, :cond_3

    .line 68
    .line 69
    invoke-interface {p0}, Lo7/A;->j()Lcom/apple/android/music/collection/mediaapi/viewmodel/g;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-eqz p0, :cond_3

    .line 74
    .line 75
    invoke-interface {p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/g;->metricsPageRenderEvent()Lcom/apple/android/music/figarometrics/events/PageRenderEvent;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_3

    .line 80
    .line 81
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 82
    .line 83
    .line 84
    move-result-wide p1

    .line 85
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/figarometrics/events/PageRenderEvent;->setPageEndTime(J)V

    .line 86
    .line 87
    .line 88
    :cond_3
    return-void
.end method
