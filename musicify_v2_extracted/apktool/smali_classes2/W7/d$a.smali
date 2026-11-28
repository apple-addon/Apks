.class public final LW7/d$a;
.super Lcom/google/android/material/snackbar/Snackbar$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LW7/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# virtual methods
.method public final bridge synthetic a(Lcom/google/android/material/snackbar/BaseTransientBottomBar;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/material/snackbar/Snackbar;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LW7/d$a;->c(Lcom/google/android/material/snackbar/Snackbar;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(Lcom/google/android/material/snackbar/Snackbar;I)V
    .locals 0

    .line 1
    const/4 p0, 0x3

    .line 2
    if-eq p2, p0, :cond_0

    .line 3
    .line 4
    sget-object p0, LW7/d;->b:Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-virtual {p0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    :cond_0
    sget-object p0, LW7/d;->b:Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-virtual {p0}, Ljava/util/HashSet;->size()I

    .line 12
    .line 13
    .line 14
    return-void
.end method
