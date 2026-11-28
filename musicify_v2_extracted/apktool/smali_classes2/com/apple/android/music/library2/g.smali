.class public final synthetic Lcom/apple/android/music/library2/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/g;->a:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library2/g;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/library2/g;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/g;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/library2/g;->c:I

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library2/g;->a:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 6
    .line 7
    invoke-static {p0, v0, v1, p1}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->g(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILandroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
