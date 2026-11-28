.class public final synthetic Lo7/r0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Playlist;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/r0;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/r0;->b:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lo7/r0;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 2
    .line 3
    iget-object p0, p0, Lo7/r0;->b:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->a0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/Playlist;Landroid/widget/CompoundButton;Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
