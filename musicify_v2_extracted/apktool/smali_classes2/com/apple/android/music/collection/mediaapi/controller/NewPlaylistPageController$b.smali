.class public final Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;
.super Landroidx/recyclerview/widget/RecyclerView$D;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation


# instance fields
.field public final u:Lq8/E2;

.field public final synthetic v:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Lq8/E2;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq8/E2;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;->v:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 2
    .line 3
    iget-object p1, p2, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$D;-><init>(Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$b;->u:Lq8/E2;

    .line 9
    .line 10
    return-void
.end method
