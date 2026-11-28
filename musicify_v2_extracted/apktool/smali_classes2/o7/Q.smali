.class public final synthetic Lo7/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/Playlist;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lo7/Q;->a:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 5
    .line 6
    iput-object p1, p0, Lo7/Q;->b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/Q;->a:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 2
    .line 3
    iget-object p0, p0, Lo7/Q;->b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 4
    .line 5
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->a(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
