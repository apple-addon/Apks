.class public final synthetic Lo7/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/Playlist;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/q0;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/q0;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p3, p0, Lo7/q0;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lo7/q0;->d:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lcom/apple/android/music/Q0;

    .line 3
    .line 4
    move-object v5, p2

    .line 5
    check-cast v5, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lo7/q0;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    iget-object v1, p0, Lo7/q0;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget-object v3, p0, Lo7/q0;->d:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 12
    .line 13
    iget v2, p0, Lo7/q0;->c:I

    .line 14
    .line 15
    move v6, p3

    .line 16
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->d0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/Q0;Lcom/airbnb/epoxy/l$a;I)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
