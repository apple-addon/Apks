.class public final synthetic Lcom/apple/android/music/collection/mediaapi/viewmodel/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent$a;
.implements LDh/e;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 8
    .line 9
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->c(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/w;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Lzh/n;

    .line 10
    .line 11
    invoke-static {v0, p1, p0}, Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;->b(Lcom/apple/android/music/player/mediarouter/cast/MusicTokenProvider;Ljava/lang/String;Lzh/n;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
