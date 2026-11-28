.class public final synthetic Lo7/Y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/Playlist;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;ZLjava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/Y;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/Y;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lo7/Y;->c:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 9
    .line 10
    iput-boolean p4, p0, Lo7/Y;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lo7/Y;->e:Ljava/lang/Integer;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lcom/apple/android/music/K;

    .line 3
    .line 4
    move-object v6, p2

    .line 5
    check-cast v6, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lo7/Y;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    iget-object v2, p0, Lo7/Y;->c:Lcom/apple/android/music/mediaapi/models/Playlist;

    .line 10
    .line 11
    iget-boolean v3, p0, Lo7/Y;->d:Z

    .line 12
    .line 13
    iget-object v4, p0, Lo7/Y;->e:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v1, p0, Lo7/Y;->b:Ljava/lang/String;

    .line 16
    .line 17
    move v7, p3

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->U(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/Playlist;ZLjava/lang/Integer;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
