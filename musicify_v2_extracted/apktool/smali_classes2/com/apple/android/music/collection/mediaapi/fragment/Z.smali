.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Z;->a:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/Z;->a:Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;

    .line 2
    .line 3
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/viewmodel/h;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;->v1(Lcom/apple/android/music/collection/mediaapi/fragment/NewPlaylistFragment;Lcom/apple/android/music/collection/mediaapi/viewmodel/h;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
