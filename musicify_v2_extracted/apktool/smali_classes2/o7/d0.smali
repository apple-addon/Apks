.class public final synthetic Lo7/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

.field public final synthetic b:Landroid/widget/ImageView;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/widget/ImageView;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/d0;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 5
    .line 6
    iput-object p2, p0, Lo7/d0;->b:Landroid/widget/ImageView;

    .line 7
    .line 8
    iput-boolean p3, p0, Lo7/d0;->c:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget-object v0, p0, Lo7/d0;->a:Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 4
    .line 5
    iget-object v1, p0, Lo7/d0;->b:Landroid/widget/ImageView;

    .line 6
    .line 7
    iget-boolean p0, p0, Lo7/d0;->c:Z

    .line 8
    .line 9
    invoke-static {v0, v1, p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->g0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/widget/ImageView;ZLjava/lang/Throwable;)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
