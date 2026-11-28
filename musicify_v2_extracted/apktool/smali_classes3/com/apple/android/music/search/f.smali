.class public final Lcom/apple/android/music/search/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search/f$a;
    }
.end annotation


# direct methods
.method public static a(Landroidx/appcompat/widget/SearchView;)LXh/b;
    .locals 2

    .line 1
    new-instance v0, LXh/b;

    .line 2
    .line 3
    invoke-direct {v0}, LXh/b;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/apple/android/music/search/e;

    .line 7
    .line 8
    invoke-direct {v1, v0}, Lcom/apple/android/music/search/e;-><init>(LXh/b;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextListener(Landroidx/appcompat/widget/SearchView$m;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
