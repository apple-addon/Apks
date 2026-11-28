.class public final Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$a;->a:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment$a;->a:Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/fragments/LibraryRecentlyAddedFragment;->M:Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library/LibraryRecentlyAddedViewModel;->onRefresh()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
