.class public final Lzf/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnAttachStateChangeListener;


# instance fields
.field public final synthetic a:Lcom/google/android/material/search/SearchBar;


# direct methods
.method public constructor <init>(Lcom/google/android/material/search/SearchBar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lzf/a;->a:Lcom/google/android/material/search/SearchBar;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onViewAttachedToWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lzf/a;->a:Lcom/google/android/material/search/SearchBar;

    .line 2
    .line 3
    new-instance p1, Ly2/e;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/search/SearchBar;->N0:LJ4/k0;

    .line 6
    .line 7
    invoke-direct {p1, v0}, Ly2/e;-><init>(Ly2/d;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/android/material/search/SearchBar;->M0:Landroid/view/accessibility/AccessibilityManager;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityManager;->addTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lzf/a;->a:Lcom/google/android/material/search/SearchBar;

    .line 2
    .line 3
    new-instance p1, Ly2/e;

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/material/search/SearchBar;->N0:LJ4/k0;

    .line 6
    .line 7
    invoke-direct {p1, v0}, Ly2/e;-><init>(Ly2/d;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/google/android/material/search/SearchBar;->M0:Landroid/view/accessibility/AccessibilityManager;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Landroid/view/accessibility/AccessibilityManager;->removeTouchExplorationStateChangeListener(Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;)Z

    .line 13
    .line 14
    .line 15
    return-void
.end method
