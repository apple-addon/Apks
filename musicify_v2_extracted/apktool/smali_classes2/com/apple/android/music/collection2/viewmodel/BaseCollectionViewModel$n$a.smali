.class public final Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:LQj/h;

.field public final synthetic b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;


# direct methods
.method public constructor <init>(LQj/h;Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a;->a:LQj/h;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a$a;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a$a;->b:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a$a;->b:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a$a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a$a;-><init>(Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a$a;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a$a;->b:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    check-cast p1, Lkotlin/Pair;

    .line 52
    .line 53
    invoke-virtual {p1}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    iget-object p2, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a;->b:Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;

    .line 62
    .line 63
    invoke-virtual {p2, p1}, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel;->transformToTrackList(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    goto :goto_1

    .line 68
    :cond_3
    const/4 p1, 0x0

    .line 69
    :goto_1
    if-nez p1, :cond_4

    .line 70
    .line 71
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 72
    .line 73
    :cond_4
    iput v3, v0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a$a;->b:I

    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/collection2/viewmodel/BaseCollectionViewModel$n$a;->a:LQj/h;

    .line 76
    .line 77
    invoke-interface {p0, p1, v0}, LQj/h;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    if-ne p0, v1, :cond_5

    .line 82
    .line 83
    return-object v1

    .line 84
    :cond_5
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0
.end method
