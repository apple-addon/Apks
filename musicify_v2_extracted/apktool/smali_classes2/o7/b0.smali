.class public final synthetic Lo7/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/e0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public synthetic constructor <init>(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lo7/b0;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lo7/b0;->b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 7
    .line 8
    iput-object p3, p0, Lo7/b0;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 7

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, Lq7/e;

    .line 3
    .line 4
    move-object v4, p2

    .line 5
    check-cast v4, Lq7/d$a;

    .line 6
    .line 7
    iget-object v1, p0, Lo7/b0;->b:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 8
    .line 9
    iget-object v2, p0, Lo7/b0;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget v0, p0, Lo7/b0;->a:I

    .line 12
    .line 13
    move-object v5, p3

    .line 14
    move v6, p4

    .line 15
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->e0(ILcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lq7/e;Lq7/d$a;Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
