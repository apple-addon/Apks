.class public final Lcom/apple/android/music/room2/PathRoomViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room2/PathRoomViewModel;-><init>(Ljava/lang/String;Ljava/util/Map;LAa/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/q<",
        "LQj/h<",
        "-",
        "Lcom/apple/android/music/room2/b;",
        ">;",
        "Lkotlin/Unit;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.room2.PathRoomViewModel$special$$inlined$flatMapLatest$1"
    f = "PathRoomViewModel.kt"
    l = {
        0xbd
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:LQj/h;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LAa/q;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Ljava/util/Map;

.field public final synthetic g:Lcom/apple/android/music/room2/PathRoomViewModel;


# direct methods
.method public constructor <init>(Lkotlin/coroutines/Continuation;LAa/q;Ljava/lang/String;Ljava/util/Map;Lcom/apple/android/music/room2/PathRoomViewModel;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->d:LAa/q;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->e:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->f:Ljava/util/Map;

    .line 6
    .line 7
    iput-object p5, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->g:Lcom/apple/android/music/room2/PathRoomViewModel;

    .line 8
    .line 9
    const/4 p2, 0x3

    .line 10
    invoke-direct {p0, p2, p1}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LQj/h;

    .line 2
    .line 3
    move-object v1, p3

    .line 4
    check-cast v1, Lkotlin/coroutines/Continuation;

    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/room2/PathRoomViewModel$e;

    .line 7
    .line 8
    iget-object v2, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->d:LAa/q;

    .line 9
    .line 10
    iget-object v4, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->f:Ljava/util/Map;

    .line 11
    .line 12
    iget-object v5, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->g:Lcom/apple/android/music/room2/PathRoomViewModel;

    .line 13
    .line 14
    iget-object v3, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->e:Ljava/lang/String;

    .line 15
    .line 16
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/room2/PathRoomViewModel$e;-><init>(Lkotlin/coroutines/Continuation;LAa/q;Ljava/lang/String;Ljava/util/Map;Lcom/apple/android/music/room2/PathRoomViewModel;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, v0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->b:LQj/h;

    .line 20
    .line 21
    iput-object p2, v0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->c:Ljava/lang/Object;

    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    invoke-virtual {v0, p0}, Lcom/apple/android/music/room2/PathRoomViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0

    .line 22
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->b:LQj/h;

    .line 26
    .line 27
    iget-object v1, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->c:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v1, Lkotlin/Unit;

    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->f:Ljava/util/Map;

    .line 32
    .line 33
    new-instance v3, LAa/p;

    .line 34
    .line 35
    iget-object v4, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->e:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v5, 0x0

    .line 38
    invoke-direct {v3, v4, v1, v5}, LAa/p;-><init>(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    new-instance v1, LQj/m0;

    .line 42
    .line 43
    invoke-direct {v1, v3}, LQj/m0;-><init>(Loi/p;)V

    .line 44
    .line 45
    .line 46
    sget-object v3, LNj/Y;->a:LXj/c;

    .line 47
    .line 48
    sget-object v3, LXj/b;->b:LXj/b;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lcom/apple/android/music/library3/Q0;->z(LQj/g;Lei/e;)LQj/g;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    new-instance v3, Lcom/apple/android/music/room2/PathRoomViewModel$d;

    .line 55
    .line 56
    iget-object v4, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->g:Lcom/apple/android/music/room2/PathRoomViewModel;

    .line 57
    .line 58
    invoke-direct {v3, v4, v5}, Lcom/apple/android/music/room2/PathRoomViewModel$d;-><init>(Lcom/apple/android/music/room2/PathRoomViewModel;Lkotlin/coroutines/Continuation;)V

    .line 59
    .line 60
    .line 61
    invoke-static {v1, v3}, Lcom/apple/android/music/library3/Q0;->C(LQj/g;Loi/p;)LRj/k;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iput v2, p0, Lcom/apple/android/music/room2/PathRoomViewModel$e;->a:I

    .line 66
    .line 67
    invoke-static {p1, v1, p0}, Lcom/apple/android/music/library3/Q0;->q(LQj/h;LQj/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    if-ne p0, v0, :cond_2

    .line 72
    .line 73
    return-object v0

    .line 74
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    return-object p0
.end method
