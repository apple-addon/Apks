.class public final Lcom/apple/android/music/player/L0$i;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/L0;->s(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V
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
    c = "com.apple.android.music.player.PlayerHelper$playItem$2"
    f = "PlayerHelper.kt"
    l = {
        0x1a8
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;IILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/content/Context;",
            "II",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/player/L0$i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/L0$i;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/player/L0$i;->c:Landroid/content/Context;

    .line 4
    .line 5
    iput p3, p0, Lcom/apple/android/music/player/L0$i;->d:I

    .line 6
    .line 7
    iput p4, p0, Lcom/apple/android/music/player/L0$i;->e:I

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
    new-instance v0, Lcom/apple/android/music/player/L0$i;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/player/L0$i;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/player/L0$i;->c:Landroid/content/Context;

    .line 6
    .line 7
    iget v3, p0, Lcom/apple/android/music/player/L0$i;->d:I

    .line 8
    .line 9
    iget v4, p0, Lcom/apple/android/music/player/L0$i;->e:I

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/player/L0$i;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;IILkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/L0$i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/player/L0$i;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/L0$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/player/L0$i;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/player/L0$i;->c:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/player/L0$i;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    const/4 v4, 0x1

    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v4, :cond_0

    .line 13
    .line 14
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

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
    iput v4, p0, Lcom/apple/android/music/player/L0$i;->a:I

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-static {v3, v2, p1, v4, p0}, Lcom/apple/android/music/utils/i;->b(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;ZZLgi/c;)Ljava/lang/Object;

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
    invoke-static {v3}, Lcom/apple/android/music/player/L0;->g(Lcom/apple/android/music/model/CollectionItemView;)Z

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
    invoke-static {p1, v3}, Lcom/apple/android/music/player/L0;->e(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;)Z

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
    new-instance p1, Lcom/apple/android/music/player/L0$i$a;

    .line 72
    .line 73
    iget v0, p0, Lcom/apple/android/music/player/L0$i;->d:I

    .line 74
    .line 75
    iget p0, p0, Lcom/apple/android/music/player/L0$i;->e:I

    .line 76
    .line 77
    invoke-direct {p1, v0, p0, v2, v3}, Lcom/apple/android/music/player/L0$i$a;-><init>(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 78
    .line 79
    .line 80
    invoke-static {v3, v2, p1}, Lcom/apple/android/music/player/L0;->d(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Lw2/a;)Z

    .line 81
    .line 82
    .line 83
    :cond_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0
.end method
