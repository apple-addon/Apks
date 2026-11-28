.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->addSelectedItemToPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.viewmodel.SelectPlaylistViewModel"
    f = "SelectPlaylistViewModel.kt"
    l = {
        0x15e,
        0x185,
        0x196,
        0x19a
    }
    m = "addSelectedItemToPlaylist"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public c:Ljava/io/Serializable;

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

.field public j:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->g:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->j:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->j:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel$b;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/SelectPlaylistViewModel;->addSelectedItemToPlaylist(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
