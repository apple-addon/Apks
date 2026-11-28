.class public final synthetic Lo7/o0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/Playlist;

.field public final synthetic e:Lq8/Qb;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lq8/Qb;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/o0;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/o0;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p3, p0, Lo7/o0;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lo7/o0;->d:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 11
    .line 12
    iput-object p5, p0, Lo7/o0;->e:Lq8/Qb;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 7

    .line 1
    iget-object v4, p0, Lo7/o0;->e:Lq8/Qb;

    .line 2
    .line 3
    iget-object v1, p0, Lo7/o0;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 4
    .line 5
    iget v2, p0, Lo7/o0;->c:I

    .line 6
    .line 7
    iget-object v0, p0, Lo7/o0;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    iget-object v3, p0, Lo7/o0;->d:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    move v6, p2

    .line 13
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->r(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILcom/apple/android/music/mediaapi/models/Playlist;Lq8/Qb;Landroid/widget/CompoundButton;Z)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
