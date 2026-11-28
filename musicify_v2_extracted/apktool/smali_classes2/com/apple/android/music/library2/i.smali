.class public final synthetic Lcom/apple/android/music/library2/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

.field public final synthetic b:Lcom/apple/android/music/k0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library2/i;->a:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library2/i;->b:Lcom/apple/android/music/k0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library2/i;->a:Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library2/i;->b:Lcom/apple/android/music/k0;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->a(Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;Lcom/apple/android/music/k0;Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
