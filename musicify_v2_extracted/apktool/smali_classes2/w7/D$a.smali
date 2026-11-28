.class public final Lw7/D$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw7/D;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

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
    c = "com.apple.android.music.collection2.composables.playlist.PlaylistEditMainSheetViewKt$PlaylistEditListItemHeader$7$1$1"
    f = "PlaylistEditMainSheetView.kt"
    l = {
        0x1c4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lz0/s0;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

.field public final synthetic d:Lz0/s0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lz0/s0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;",
            "Lz0/s0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lw7/D$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw7/D$a;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lw7/D$a;->d:Lz0/s0;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Lw7/D$a;

    .line 2
    .line 3
    iget-object v0, p0, Lw7/D$a;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lw7/D$a;->d:Lz0/s0;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lw7/D$a;-><init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lz0/s0;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lw7/D$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lw7/D$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lw7/D$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lw7/D$a;->b:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lw7/D$a;->a:Lz0/s0;

    .line 11
    .line 12
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0

    .line 24
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lw7/D$a;->d:Lz0/s0;

    .line 28
    .line 29
    iput-object p1, p0, Lw7/D$a;->a:Lz0/s0;

    .line 30
    .line 31
    iput v2, p0, Lw7/D$a;->b:I

    .line 32
    .line 33
    iget-object v1, p0, Lw7/D$a;->c:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 34
    .line 35
    invoke-virtual {v1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->getPlaylistDuration(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    if-ne p0, v0, :cond_2

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_2
    move-object v3, p1

    .line 43
    move-object p1, p0

    .line 44
    move-object p0, v3

    .line 45
    :goto_0
    check-cast p1, Ljava/lang/Number;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 48
    .line 49
    .line 50
    move-result-wide v0

    .line 51
    invoke-interface {p0, v0, v1}, Lz0/s0;->r(J)V

    .line 52
    .line 53
    .line 54
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0
.end method
