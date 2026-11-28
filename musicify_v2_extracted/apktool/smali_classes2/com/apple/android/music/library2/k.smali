.class public final synthetic Lcom/apple/android/music/library2/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

.field public final synthetic c:Landroidx/lifecycle/MutableLiveData;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Landroidx/lifecycle/MutableLiveData;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/k;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library2/k;->b:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/library2/k;->c:Landroidx/lifecycle/MutableLiveData;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lcom/apple/android/music/w1;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/library2/k;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/library2/k;->b:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/library2/k;->c:Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    move v5, p3

    .line 14
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Landroidx/lifecycle/MutableLiveData;Lcom/apple/android/music/w1;Lcom/airbnb/epoxy/l$a;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
