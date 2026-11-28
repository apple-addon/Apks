.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->waitForSaveToComplete(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel"
    f = "NewPlaylistViewModel.kt"
    l = {
        0x110
    }
    m = "waitForSaveToComplete"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

.field public c:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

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
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->c:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel$c;->b:Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 11
    .line 12
    const-wide/16 v0, 0x0

    .line 13
    .line 14
    invoke-static {p1, v0, v1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->access$waitForSaveToComplete(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
