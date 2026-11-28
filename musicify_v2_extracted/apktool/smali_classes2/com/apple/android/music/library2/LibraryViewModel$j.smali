.class public final Lcom/apple/android/music/library2/LibraryViewModel$j;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/LibraryViewModel;->notifyPinItemsChanged(Ljava/util/List;)V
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
    c = "com.apple.android.music.library2.LibraryViewModel$notifyPinItemsChanged$2"
    f = "LibraryViewModel.kt"
    l = {
        0x3a2
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/library2/LibraryViewModel;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lcom/apple/android/music/library2/LibraryViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library2/LibraryViewModel$j;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel$j;->b:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/library2/LibraryViewModel$j;->c:Lcom/apple/android/music/library2/LibraryViewModel;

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
    new-instance p1, Lcom/apple/android/music/library2/LibraryViewModel$j;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/library2/LibraryViewModel$j;->b:Ljava/util/List;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel$j;->c:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/library2/LibraryViewModel$j;-><init>(Ljava/util/List;Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryViewModel$j;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library2/LibraryViewModel$j;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel$j;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/library2/LibraryViewModel$j;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/library2/LibraryViewModel$j;->b:Ljava/util/List;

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
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LA6/b; {:try_start_0 .. :try_end_0} :catch_0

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
    :try_start_1
    sget-object p1, Lcom/apple/android/music/library2/LibraryViewModel;->Companion:Lcom/apple/android/music/library2/LibraryViewModel$a;

    .line 28
    .line 29
    iput v3, p0, Lcom/apple/android/music/library2/LibraryViewModel$j;->a:I

    .line 30
    .line 31
    invoke-virtual {p1, v2, p0}, Lcom/apple/android/music/library2/LibraryViewModel$a;->a(Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1
    :try_end_1
    .catch LA6/b; {:try_start_1 .. :try_end_1} :catch_0

    .line 35
    if-ne p1, v0, :cond_2

    .line 36
    .line 37
    return-object v0

    .line 38
    :catch_0
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    :cond_2
    :goto_0
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-object p1, v2

    .line 51
    check-cast p1, Ljava/lang/Iterable;

    .line 52
    .line 53
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    const/4 v0, 0x0

    .line 58
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-eqz v1, :cond_4

    .line 63
    .line 64
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    add-int/lit8 v3, v0, 0x1

    .line 69
    .line 70
    if-ltz v0, :cond_3

    .line 71
    .line 72
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 73
    .line 74
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move v0, v3

    .line 87
    goto :goto_1

    .line 88
    :cond_3
    invoke-static {}, Lbi/o;->z()V

    .line 89
    .line 90
    .line 91
    const/4 p0, 0x0

    .line 92
    throw p0

    .line 93
    :cond_4
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel$j;->c:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 97
    .line 98
    invoke-static {p0}, Lcom/apple/android/music/library2/LibraryViewModel;->access$get_libraryPins$p(Lcom/apple/android/music/library2/LibraryViewModel;)LQj/j0;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-interface {p0, v2}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0
.end method
