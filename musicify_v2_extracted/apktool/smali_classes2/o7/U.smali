.class public final synthetic Lo7/U;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/e0;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Playlist;

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic d:Lcom/apple/android/music/mediaapi/models/internals/Relationship;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/U;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/U;->b:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 7
    .line 8
    iput-object p3, p0, Lo7/U;->c:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 9
    .line 10
    iput-object p4, p0, Lo7/U;->d:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 8

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lcom/apple/android/music/F0;

    .line 3
    .line 4
    move-object v5, p2

    .line 5
    check-cast v5, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v2, p0, Lo7/U;->c:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    iget-object v3, p0, Lo7/U;->d:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 10
    .line 11
    iget-object v0, p0, Lo7/U;->a:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v1, p0, Lo7/U;->b:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 14
    .line 15
    move-object v6, p3

    .line 16
    move v7, p4

    .line 17
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->H(Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/internals/Relationship;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
