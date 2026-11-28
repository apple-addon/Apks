.class public final synthetic Lo7/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

.field public final synthetic b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/Map;

.field public final synthetic e:Lcom/apple/android/music/mediaapi/models/Album;


# direct methods
.method public synthetic constructor <init>(ILcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/util/Map;[Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lo7/r;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 5
    .line 6
    iput-object p5, p0, Lo7/r;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput p1, p0, Lo7/r;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lo7/r;->d:Ljava/util/Map;

    .line 11
    .line 12
    iput-object p3, p0, Lo7/r;->e:Lcom/apple/android/music/mediaapi/models/Album;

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
    check-cast v5, Lcom/apple/android/music/J;

    .line 3
    .line 4
    move-object v6, p2

    .line 5
    check-cast v6, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lo7/r;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 8
    .line 9
    iget-object v1, p0, Lo7/r;->b:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget-object v4, p0, Lo7/r;->e:Lcom/apple/android/music/mediaapi/models/Album;

    .line 12
    .line 13
    iget v2, p0, Lo7/r;->c:I

    .line 14
    .line 15
    iget-object v3, p0, Lo7/r;->d:Ljava/util/Map;

    .line 16
    .line 17
    move v7, p3

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->p(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;[Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/util/Map;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/J;Lcom/airbnb/epoxy/l$a;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
