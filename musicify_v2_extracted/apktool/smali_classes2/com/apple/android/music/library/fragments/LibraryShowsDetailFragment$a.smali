.class public final Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$a;->a:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment$a;->a:Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/common/fragment/a;->canLoadContent()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Y:Lcom/apple/android/music/library/LibraryShowsDetailViewModel;

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Lcom/apple/android/music/library/LibraryShowsDetailViewModel;->updateRefreshLoader(I)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 16
    .line 17
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$g;->UserInitiatedPoll:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 22
    .line 23
    new-instance v2, LG4/E;

    .line 24
    .line 25
    const/4 v3, 0x5

    .line 26
    invoke-direct {v2, p0, v3}, LG4/E;-><init>(Ljava/lang/Object;I)V

    .line 27
    .line 28
    .line 29
    new-instance v3, LI3/J;

    .line 30
    .line 31
    const/4 v4, 0x3

    .line 32
    invoke-direct {v3, p0, v4}, LI3/J;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/AppleMusicApplication;->l(Lcom/apple/android/medialibrary/library/MediaLibrary$g;LDh/e;LDh/e;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_0
    iget-object p0, v0, Lcom/apple/android/music/library/fragments/LibraryShowsDetailFragment;->Q:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 40
    .line 41
    invoke-virtual {p0, v2}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 42
    .line 43
    .line 44
    return-void
.end method
