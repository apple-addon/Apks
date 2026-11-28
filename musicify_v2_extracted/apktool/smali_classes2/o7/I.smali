.class public final synthetic Lo7/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo7/I;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 5
    .line 6
    iput p2, p0, Lo7/I;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 1

    .line 1
    check-cast p1, Lq7/g;

    .line 2
    .line 3
    check-cast p2, Lq7/f$a;

    .line 4
    .line 5
    iget-object v0, p0, Lo7/I;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 6
    .line 7
    iget p0, p0, Lo7/I;->b:I

    .line 8
    .line 9
    invoke-static {v0, p0, p1, p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->a(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;ILq7/g;Lq7/f$a;I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
