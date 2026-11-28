.class public final Lcom/apple/android/music/room/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/c0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/room/j;->a:Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Lcom/airbnb/epoxy/o;)V
    .locals 1

    .line 1
    const-string v0, "result"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/room/j;->a:Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Lcom/airbnb/epoxy/r;->removeModelBuildListener(Lcom/airbnb/epoxy/c0;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/apple/android/music/room/epoxy/PaginatedPathRoomEpoxyController;->requestModelsVisibilityCheck()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
