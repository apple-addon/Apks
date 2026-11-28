.class public final Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->showEmptyFavoritePlaylistMessage()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$F;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$F;->b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$F;->a:Landroid/view/View;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController$F;->b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 4
    .line 5
    invoke-static {p0, v0}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->access$centerViewInRemainingScreenSpace(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
