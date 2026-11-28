.class public final Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/B;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;-><init>(Le/i;Lo7/A;Lcom/apple/android/music/collection/mediaapi/controller/b;Lcom/apple/android/music/viewmodel/FloatingElementsViewModel;Landroid/os/Bundle;Landroidx/lifecycle/C;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/lifecycle/C;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/C;Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$a;->a:Landroidx/lifecycle/C;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$a;->b:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final pauseAllMotion()V
    .locals 0
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_STOP:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$a;->b:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->pauseMotion()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final removeSelf()V
    .locals 1
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_DESTROY:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$a;->a:Landroidx/lifecycle/C;

    .line 5
    .line 6
    invoke-interface {v0}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p0}, Landroidx/lifecycle/u;->d(Landroidx/lifecycle/B;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final restartMotionOnVisibleCards()V
    .locals 0
    .annotation runtime Landroidx/lifecycle/L;
        value = .enum Landroidx/lifecycle/u$a;->ON_START:Landroidx/lifecycle/u$a;
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController$a;->b:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->restartMotion()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
