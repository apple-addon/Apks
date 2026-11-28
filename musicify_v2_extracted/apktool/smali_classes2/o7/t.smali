.class public final synthetic Lo7/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/f0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Album;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/t;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/t;->b:Lcom/apple/android/music/mediaapi/models/Album;

    .line 7
    .line 8
    iput-object p3, p0, Lo7/t;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput p4, p0, Lo7/t;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)Z
    .locals 8

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lq7/c;

    .line 3
    .line 4
    move-object v5, p2

    .line 5
    check-cast v5, Lq7/a;

    .line 6
    .line 7
    iget-object v0, p0, Lo7/t;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 8
    .line 9
    iget-object v1, p0, Lo7/t;->b:Lcom/apple/android/music/mediaapi/models/Album;

    .line 10
    .line 11
    iget-object v2, p0, Lo7/t;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    iget v3, p0, Lo7/t;->d:I

    .line 14
    .line 15
    move-object v6, p3

    .line 16
    move v7, p4

    .line 17
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->G(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILq7/c;Lq7/a;Landroid/view/View;I)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method
