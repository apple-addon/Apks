.class public final synthetic Lo7/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lq8/Pd;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;


# direct methods
.method public synthetic constructor <init>(Lq8/Pd;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/F;->a:Lq8/Pd;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/F;->b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/F;->a:Lq8/Pd;

    .line 2
    .line 3
    iget-object p0, p0, Lo7/F;->b:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->d(Lq8/Pd;Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
