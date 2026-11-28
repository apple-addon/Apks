.class public final Lcom/apple/android/music/library2/LibraryDownloadsEpoxyController;
.super Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0019\u0010\r\u001a\u00020\u000c2\u0008\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0014\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "Lcom/apple/android/music/library2/LibraryDownloadsEpoxyController;",
        "Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;",
        "Le/i;",
        "context",
        "Landroidx/lifecycle/C;",
        "viewLifecycleOwner",
        "Lcom/apple/android/music/library2/LibraryViewModel;",
        "viewModel",
        "<init>",
        "(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V",
        "Lcom/apple/android/music/library2/I;",
        "titles",
        "",
        "buildPageTitleModel",
        "(Lcom/apple/android/music/library2/I;)V",
        "",
        "getRecentsSectionTitle",
        "()Ljava/lang/String;",
        "Lcom/apple/android/music/common/t0;",
        "createViewController",
        "()Lcom/apple/android/music/common/t0;",
        "LQ7/e;",
        "banner",
        "",
        "shouldShowActionBanner",
        "(LQ7/e;)Z",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# direct methods
.method public constructor <init>(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V
    .locals 9

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "viewLifecycleOwner"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "viewModel"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/16 v7, 0x18

    .line 17
    .line 18
    const/4 v8, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v6, 0x0

    .line 21
    move-object v1, p0

    .line 22
    move-object v2, p1

    .line 23
    move-object v3, p2

    .line 24
    move-object v4, p3

    .line 25
    invoke-direct/range {v1 .. v8}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;-><init>(Le/i;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;Lcom/apple/android/music/common/banner/ActionBannerViewModel;LN8/q;ILkotlin/jvm/internal/g;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method


# virtual methods
.method public buildPageTitleModel(Lcom/apple/android/music/library2/I;)V
    .locals 0

    .line 1
    return-void
.end method

.method public createViewController()Lcom/apple/android/music/common/t0;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getContext()Le/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getViewModel()Lcom/apple/android/music/library2/LibraryViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v2, Lcom/apple/android/music/library2/LibraryDownloadsEpoxyController$a;

    .line 14
    .line 15
    invoke-direct {v2, v0, v1, p0}, Lcom/apple/android/music/library2/m;-><init>(Landroid/content/Context;Landroidx/lifecycle/C;Lcom/apple/android/music/library2/LibraryViewModel;)V

    .line 16
    .line 17
    .line 18
    new-instance p0, LF9/a$b;

    .line 19
    .line 20
    invoke-direct {p0}, LF9/a$b;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, LF9/a$b;->a:Z

    .line 25
    .line 26
    new-instance v0, LF9/a;

    .line 27
    .line 28
    invoke-direct {v0, p0}, LF9/a;-><init>(LF9/a$b;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, v2, Lcom/apple/android/music/common/r;->x:LF9/a;

    .line 32
    .line 33
    return-object v2
.end method

.method public getRecentsSectionTitle()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/library2/LibraryMainContentEpoxyController;->getContext()Le/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f140862

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "getString(...)"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method

.method public shouldShowActionBanner(LQ7/e;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method
