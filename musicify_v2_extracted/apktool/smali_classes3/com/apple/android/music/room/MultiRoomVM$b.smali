.class public final Lcom/apple/android/music/room/MultiRoomVM$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/room/MultiRoomVM;->loadData(Landroidx/lifecycle/H;)V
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
    c = "com.apple.android.music.room.MultiRoomVM$loadData$1"
    f = "MultiRoomVM.kt"
    l = {
        0x3d,
        0x40,
        0x44
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Z

.field public final synthetic c:Lw9/a;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLw9/a;Ljava/lang/String;Ljava/util/HashMap;Landroidx/lifecycle/H;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lw9/a;",
            "Ljava/lang/String;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Landroidx/lifecycle/H<",
            "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/room/MultiRoomVM$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->b:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->c:Lw9/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->d:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->e:Ljava/util/HashMap;

    .line 8
    .line 9
    iput-object p5, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->f:Landroidx/lifecycle/H;

    .line 10
    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Lcom/apple/android/music/room/MultiRoomVM$b;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->e:Ljava/util/HashMap;

    .line 4
    .line 5
    iget-object v5, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->f:Landroidx/lifecycle/H;

    .line 6
    .line 7
    iget-boolean v1, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->b:Z

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->c:Lw9/a;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->d:Ljava/lang/String;

    .line 12
    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/room/MultiRoomVM$b;-><init>(ZLw9/a;Ljava/lang/String;Ljava/util/HashMap;Landroidx/lifecycle/H;Lkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/room/MultiRoomVM$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/room/MultiRoomVM$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/room/MultiRoomVM$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->e:Ljava/util/HashMap;

    .line 6
    .line 7
    const/4 v3, 0x3

    .line 8
    const/4 v4, 0x2

    .line 9
    const/4 v5, 0x1

    .line 10
    iget-object v6, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->c:Lw9/a;

    .line 11
    .line 12
    if-eqz v1, :cond_3

    .line 13
    .line 14
    if-eq v1, v5, :cond_2

    .line 15
    .line 16
    if-eq v1, v4, :cond_1

    .line 17
    .line 18
    if-ne v1, v3, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_4

    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-boolean p1, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->b:Z

    .line 44
    .line 45
    iget-object v1, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->d:Ljava/lang/String;

    .line 46
    .line 47
    if-eqz p1, :cond_7

    .line 48
    .line 49
    iput v5, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->a:I

    .line 50
    .line 51
    invoke-interface {v6, v1, v2, p0}, Lw9/a;->Q(Ljava/lang/String;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    if-ne p1, v0, :cond_4

    .line 56
    .line 57
    goto :goto_3

    .line 58
    :cond_4
    :goto_0
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiMultiplexResponse;

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    if-eqz p1, :cond_5

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiMultiplexResponse;->getResults()Lcom/apple/android/music/mediaapi/models/internals/MultiplexResult;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-eqz p1, :cond_5

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/MultiplexResult;->getTarget()Lcom/apple/android/music/mediaapi/models/internals/Target;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    if-eqz p1, :cond_5

    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Target;->getHref()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    goto :goto_1

    .line 80
    :cond_5
    move-object p1, v1

    .line 81
    :goto_1
    if-eqz p1, :cond_9

    .line 82
    .line 83
    iput v4, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->a:I

    .line 84
    .line 85
    invoke-interface {v6, p0, p1, v2}, Lw9/a;->T(Lgi/c;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-ne p1, v0, :cond_6

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_6
    :goto_2
    move-object v1, p1

    .line 93
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_7
    iput v3, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->a:I

    .line 97
    .line 98
    invoke-interface {v6, v1, v2, p0}, Lw9/a;->y(Ljava/lang/String;Ljava/util/HashMap;Lgi/c;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    if-ne p1, v0, :cond_8

    .line 103
    .line 104
    :goto_3
    return-object v0

    .line 105
    :cond_8
    :goto_4
    move-object v1, p1

    .line 106
    check-cast v1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 107
    .line 108
    :cond_9
    :goto_5
    sget-object p1, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    iget-object p0, p0, Lcom/apple/android/music/room/MultiRoomVM$b;->f:Landroidx/lifecycle/H;

    .line 114
    .line 115
    invoke-static {p0, v1}, Lcom/apple/android/music/utils/i;->B(Landroidx/lifecycle/H;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 119
    .line 120
    return-object p0
.end method
