.class public final Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->doAnthemQuery(Ljava/lang/String;Ljava/lang/String;LK9/a;Ljava/lang/Integer;Loi/a;)V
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
    c = "com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel$doAnthemQuery$1"
    f = "PlaylistEditViewModel.kt"
    l = {
        0x2cf
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

.field public b:LK9/a;

.field public c:I

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LK9/a;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;


# direct methods
.method public constructor <init>(Ljava/lang/String;LK9/a;Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LK9/a;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->d:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->e:LK9/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->f:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->g:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;

    .line 2
    .line 3
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->f:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v4, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->g:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->d:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->e:LK9/a;

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;-><init>(Ljava/lang/String;LK9/a;Ljava/lang/String;Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->c:I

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
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->b:LK9/a;

    .line 11
    .line 12
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->e:LK9/a;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->d:Ljava/lang/String;

    .line 32
    .line 33
    if-nez v1, :cond_3

    .line 34
    .line 35
    sget-object v1, LK9/a;->QUERY:LK9/a;

    .line 36
    .line 37
    if-eq p1, v1, :cond_2

    .line 38
    .line 39
    invoke-virtual {p1}, LK9/a;->getTitle()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 v1, 0x0

    .line 45
    :cond_3
    :goto_0
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    if-eqz v1, :cond_6

    .line 52
    .line 53
    iget-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->g:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 54
    .line 55
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$getPlaylistEditSession$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LJ9/a;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-eqz v4, :cond_5

    .line 60
    .line 61
    iput-object v3, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 62
    .line 63
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->b:LK9/a;

    .line 64
    .line 65
    iput v2, p0, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel$c;->c:I

    .line 66
    .line 67
    invoke-interface {v4, v1, p1}, LJ9/a;->j(Ljava/lang/String;LK9/a;)Lkotlin/Unit;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    if-ne p0, v0, :cond_4

    .line 72
    .line 73
    return-object v0

    .line 74
    :cond_4
    move-object v0, p1

    .line 75
    move-object p0, v3

    .line 76
    :goto_1
    move-object v3, p0

    .line 77
    move-object p1, v0

    .line 78
    :cond_5
    invoke-static {v3}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->access$get_anthemAction$p(Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;)LQj/j0;

    .line 79
    .line 80
    .line 81
    move-result-object p0

    .line 82
    invoke-interface {p0, p1}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 86
    .line 87
    return-object p0
.end method
