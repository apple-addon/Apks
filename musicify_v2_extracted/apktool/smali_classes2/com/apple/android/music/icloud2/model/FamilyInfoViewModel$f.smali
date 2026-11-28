.class public final Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->requestMissingProfileImages()V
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
    c = "com.apple.android.music.icloud2.model.FamilyInfoViewModel$requestMissingProfileImages$1"
    f = "FamilyInfoViewModel.kt"
    l = {
        0xf7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

.field public b:Ljava/util/Iterator;

.field public c:J

.field public d:I

.field public final synthetic e:Ljava/util/ArrayList;

.field public final synthetic f:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->e:Ljava/util/ArrayList;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->f:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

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
    new-instance p1, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->e:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->f:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;-><init>(Ljava/util/ArrayList;Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->d:I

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
    iget-wide v3, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->c:J

    .line 11
    .line 12
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->b:Ljava/util/Iterator;

    .line 13
    .line 14
    iget-object v5, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 15
    .line 16
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 21
    .line 22
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 23
    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->e:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->f:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 38
    .line 39
    move-object v5, v1

    .line 40
    move-object v1, p1

    .line 41
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_4

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    check-cast p1, Ljava/lang/Number;

    .line 52
    .line 53
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    iput-object v5, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->a:Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 58
    .line 59
    iput-object v1, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->b:Ljava/util/Iterator;

    .line 60
    .line 61
    iput-wide v3, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->c:J

    .line 62
    .line 63
    iput v2, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$f;->d:I

    .line 64
    .line 65
    invoke-static {v5, v3, v4, p0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->access$loadProfileImage(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    if-ne p1, v0, :cond_3

    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_3
    :goto_1
    check-cast p1, Ljava/lang/String;

    .line 73
    .line 74
    if-eqz p1, :cond_2

    .line 75
    .line 76
    new-instance v6, Ljava/lang/Long;

    .line 77
    .line 78
    invoke-direct {v6, v3, v4}, Ljava/lang/Long;-><init>(J)V

    .line 79
    .line 80
    .line 81
    invoke-static {v5}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->access$getProfileImages$p(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;)Ljava/util/Map;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-interface {v3, v6, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    invoke-static {v5}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->access$rebuildItems(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0
.end method
