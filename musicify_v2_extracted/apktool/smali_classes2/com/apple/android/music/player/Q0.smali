.class public final Lcom/apple/android/music/player/Q0;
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
    c = "com.apple.android.music.player.PlayerHelper$playItemCollectionWithShuffle$2"
    f = "PlayerHelper.kt"
    l = {
        0xec
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:LZ6/f;

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LZ6/f;ZZLjava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/content/Context;",
            "LZ6/f;",
            "ZZ",
            "Ljava/lang/String;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/Q0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/Q0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/Q0;->c:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/player/Q0;->d:LZ6/f;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/player/Q0;->e:Z

    .line 8
    .line 9
    iput-boolean p5, p0, Lcom/apple/android/music/player/Q0;->f:Z

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/player/Q0;->g:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p7, p0, Lcom/apple/android/music/player/Q0;->h:Loi/a;

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lcom/apple/android/music/player/Q0;

    .line 2
    .line 3
    iget-object v7, p0, Lcom/apple/android/music/player/Q0;->h:Loi/a;

    .line 4
    .line 5
    iget-boolean v4, p0, Lcom/apple/android/music/player/Q0;->e:Z

    .line 6
    .line 7
    iget-boolean v5, p0, Lcom/apple/android/music/player/Q0;->f:Z

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/player/Q0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/player/Q0;->c:Landroid/content/Context;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/apple/android/music/player/Q0;->d:LZ6/f;

    .line 14
    .line 15
    iget-object v6, p0, Lcom/apple/android/music/player/Q0;->g:Ljava/lang/String;

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/player/Q0;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LZ6/f;ZZLjava/lang/String;Loi/a;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/Q0;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/Q0;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/Q0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/player/Q0;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/player/Q0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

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
    iput v3, p0, Lcom/apple/android/music/player/Q0;->a:I

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iget-object v1, p0, Lcom/apple/android/music/player/Q0;->c:Landroid/content/Context;

    .line 31
    .line 32
    invoke-static {v2, v1, p1, v3, p0}, Lcom/apple/android/music/utils/i;->b(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZZLgi/c;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-ne p1, v0, :cond_2

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_5

    .line 46
    .line 47
    sget-object p1, Lcom/apple/android/music/player/L0;->a:Lcom/apple/android/music/player/L0;

    .line 48
    .line 49
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    .line 51
    .line 52
    invoke-static {v2}, Lcom/apple/android/music/player/L0;->g(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-eqz p1, :cond_3

    .line 57
    .line 58
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_3
    const/4 p1, 0x0

    .line 62
    invoke-static {p1, v2}, Lcom/apple/android/music/player/L0;->e(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-nez p1, :cond_4

    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0

    .line 71
    :cond_4
    new-instance v0, Lcom/apple/android/music/player/Q0$a;

    .line 72
    .line 73
    iget-object v7, p0, Lcom/apple/android/music/player/Q0;->h:Loi/a;

    .line 74
    .line 75
    iget-object v1, p0, Lcom/apple/android/music/player/Q0;->d:LZ6/f;

    .line 76
    .line 77
    iget-boolean v2, p0, Lcom/apple/android/music/player/Q0;->e:Z

    .line 78
    .line 79
    iget-boolean v3, p0, Lcom/apple/android/music/player/Q0;->f:Z

    .line 80
    .line 81
    iget-object v4, p0, Lcom/apple/android/music/player/Q0;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 82
    .line 83
    iget-object v5, p0, Lcom/apple/android/music/player/Q0;->c:Landroid/content/Context;

    .line 84
    .line 85
    iget-object v6, p0, Lcom/apple/android/music/player/Q0;->g:Ljava/lang/String;

    .line 86
    .line 87
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/player/Q0$a;-><init>(LZ6/f;ZZLcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Ljava/lang/String;Loi/a;)V

    .line 88
    .line 89
    .line 90
    invoke-static {v4, v5, v0}, Lcom/apple/android/music/player/L0;->d(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lw2/a;)Z

    .line 91
    .line 92
    .line 93
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0
.end method
