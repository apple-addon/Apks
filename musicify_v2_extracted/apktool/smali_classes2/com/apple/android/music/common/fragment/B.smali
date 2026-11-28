.class public final synthetic Lcom/apple/android/music/common/fragment/B;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/B;->a:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->e:I

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/fragment/B;->a:Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->showLoader(Z)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    invoke-virtual {p0, v0}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
