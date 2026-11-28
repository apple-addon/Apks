.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->onTrackAddedToLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel"
    f = "PlaylistViewModel.kt"
    l = {
        0x50c
    }
    m = "onTrackAddedToLibrary"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

.field public b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public c:I

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

.field public f:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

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
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->f:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel$v;->e:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;

    .line 13
    .line 14
    invoke-virtual {v1, p1, v0, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistViewModel;->onTrackAddedToLibrary(Lcom/apple/android/music/mediaapi/models/MediaEntity;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
