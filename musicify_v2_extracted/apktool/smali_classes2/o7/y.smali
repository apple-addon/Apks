.class public final synthetic Lo7/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/Album;

.field public final synthetic c:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/y;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/y;->b:Lcom/apple/android/music/mediaapi/models/Album;

    .line 7
    .line 8
    iput-object p3, p0, Lo7/y;->c:Ljava/lang/Integer;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 6

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lcom/apple/android/music/K;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lo7/y;->a:Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;

    .line 8
    .line 9
    iget-object v1, p0, Lo7/y;->b:Lcom/apple/android/music/mediaapi/models/Album;

    .line 10
    .line 11
    iget-object v2, p0, Lo7/y;->c:Ljava/lang/Integer;

    .line 12
    .line 13
    move v5, p3

    .line 14
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->K(Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;Lcom/apple/android/music/mediaapi/models/Album;Ljava/lang/Integer;Lcom/apple/android/music/K;Lcom/airbnb/epoxy/l$a;I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
