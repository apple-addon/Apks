.class public final Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->buildPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/e0<",
        "Lcom/apple/android/music/Z0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$c;->a:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$c;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$c;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final i(Lcom/airbnb/epoxy/w;Ljava/lang/Object;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/Z0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$c;->a:Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;

    .line 6
    .line 7
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->access$getViewCallback$p(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;)Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    iget-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$c;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    invoke-interface {p2, p3}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$b;->s(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 14
    .line 15
    .line 16
    const/4 p2, 0x0

    .line 17
    const/4 p4, 0x0

    .line 18
    invoke-virtual {p3, p2, p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->access$getMCtx$p(Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;)Landroid/content/Context;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    sget-object p4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->playlist:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController$c;->c:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p1, p2, p3, p4, p0}, Lcom/apple/android/music/metrics/b;->G(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_0
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/SelectPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    return-void
.end method
