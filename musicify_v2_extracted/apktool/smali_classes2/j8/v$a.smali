.class public final Lj8/v$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj8/v;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "com.apple.android.music.concerts.ConcertUtils$fetchAndPlayArtistRadio$1$1"
    f = "ConcertUtils.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:LN8/q;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LN8/q;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Landroid/content/Context;",
            "LN8/q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lj8/v$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lj8/v$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 2
    .line 3
    iput-object p2, p0, Lj8/v$a;->b:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lj8/v$a;->c:LN8/q;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, Lj8/v$a;

    .line 2
    .line 3
    iget-object v0, p0, Lj8/v$a;->b:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v1, p0, Lj8/v$a;->c:LN8/q;

    .line 6
    .line 7
    iget-object p0, p0, Lj8/v$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lj8/v$a;-><init>(Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;LN8/q;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, Lj8/v$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lj8/v$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj8/v$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lj8/v$a;->b:Landroid/content/Context;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iget-object v1, p0, Lj8/v$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    invoke-static {p1, v1, v0}, Lcom/apple/android/music/player/L0;->G(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 12
    .line 13
    .line 14
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 15
    .line 16
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->PLAY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 17
    .line 18
    const/4 p1, 0x0

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v5, v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v5, p1

    .line 28
    :goto_0
    new-instance v0, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    sget-object v2, LN8/c;->Companion:LN8/c$c;

    .line 34
    .line 35
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    const/16 v2, 0x9

    .line 39
    .line 40
    invoke-static {v2}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const-string v6, "kind"

    .line 45
    .line 46
    invoke-virtual {v0, v6, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    new-instance v8, Ljava/util/HashMap;

    .line 50
    .line 51
    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 52
    .line 53
    .line 54
    const-string v2, "actionDetails"

    .line 55
    .line 56
    invoke-virtual {v8, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getRecommendationId()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    :cond_1
    const-string v0, "data.reco.dataSetId"

    .line 66
    .line 67
    invoke-static {v0, p1}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 68
    .line 69
    .line 70
    move-result-object v11

    .line 71
    const/4 v9, 0x0

    .line 72
    const-string v10, "contextualAction"

    .line 73
    .line 74
    iget-object v2, p0, Lj8/v$a;->c:LN8/q;

    .line 75
    .line 76
    const/4 v6, 0x0

    .line 77
    const/4 v7, 0x0

    .line 78
    invoke-static/range {v2 .. v11}, Lcom/apple/android/music/metrics/c;->g(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    .line 79
    .line 80
    .line 81
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
