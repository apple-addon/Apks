.class public final synthetic Lcom/apple/android/music/collection/mediaapi/viewmodel/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin$a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/v;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onEvent(Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/v;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->b(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lcom/apple/android/medialibrary/playlist/events/OnDuplicatesDialogEvent;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
