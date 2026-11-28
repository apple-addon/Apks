.class public final synthetic Lo7/W;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/W;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 5
    .line 6
    iput-boolean p2, p0, Lo7/W;->b:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/W;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 2
    .line 3
    iget-boolean p0, p0, Lo7/W;->b:Z

    .line 4
    .line 5
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->Q(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;ZLandroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
