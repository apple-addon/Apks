.class public final Lcom/apple/android/music/collection/mediaapi/fragment/A1;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$getPlaylistEditMultiSelectActions$updateSelectModeAtPosition$1$1$1"
    f = "PlaylistEditFragment.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Z

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(ILcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lkotlin/coroutines/Continuation;Loi/l;Z)V
    .locals 0

    .line 1
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->a:Loi/l;

    .line 2
    .line 3
    iput-boolean p5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->b:Z

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->d:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;

    .line 2
    .line 3
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 4
    .line 5
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->d:I

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->a:Loi/l;

    .line 8
    .line 9
    iget-boolean v5, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->b:Z

    .line 10
    .line 11
    move-object v3, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/fragment/A1;-><init>(ILcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Lkotlin/coroutines/Continuation;Loi/l;Z)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->b:Z

    .line 7
    .line 8
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->a:Loi/l;

    .line 13
    .line 14
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    sget-object v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->c:Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->A1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/A1;->d:I

    .line 26
    .line 27
    invoke-virtual {v0, p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->selectTrackIndexForDeletion(ZI)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
