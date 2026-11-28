.class public final Lcom/apple/android/music/library2/LibraryViewModel$s;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library2/LibraryViewModel;->updatePinItemNewPositions()V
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
    c = "com.apple.android.music.library2.LibraryViewModel$updatePinItemNewPositions$2"
    f = "LibraryViewModel.kt"
    l = {
        0x401
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/library2/LibraryViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library2/LibraryViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library2/LibraryViewModel$s;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library2/LibraryViewModel$s;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/library2/LibraryViewModel$s;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library2/LibraryViewModel$s;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/library2/LibraryViewModel$s;-><init>(Lcom/apple/android/music/library2/LibraryViewModel;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library2/LibraryViewModel$s;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library2/LibraryViewModel$s;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library2/LibraryViewModel$s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/library2/LibraryViewModel$s;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/library2/LibraryViewModel$s;->b:Lcom/apple/android/music/library2/LibraryViewModel;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    if-eqz v1, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_1

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    goto/16 :goto_2

    .line 19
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
    invoke-static {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->access$isCommitingEditChanges$p(Lcom/apple/android/music/library2/LibraryViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 36
    .line 37
    .line 38
    :try_start_1
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    invoke-static {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->access$get_libraryPins$p(Lcom/apple/android/music/library2/LibraryViewModel;)LQj/j0;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-interface {p1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Ljava/lang/Iterable;

    .line 56
    .line 57
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    move v1, v4

    .line 62
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_3

    .line 67
    .line 68
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    add-int/lit8 v6, v1, 0x1

    .line 73
    .line 74
    if-ltz v1, :cond_2

    .line 75
    .line 76
    check-cast v5, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 77
    .line 78
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move v1, v6

    .line 91
    goto :goto_0

    .line 92
    :cond_2
    invoke-static {}, Lbi/o;->z()V

    .line 93
    .line 94
    .line 95
    const/4 p0, 0x0

    .line 96
    throw p0

    .line 97
    :cond_3
    sget-object p1, LF9/q;->a:LF9/q;

    .line 98
    .line 99
    invoke-static {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library2/LibraryViewModel;)Ljava/util/ArrayList;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->getLibraryPins()LQj/x0;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-interface {v5}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    check-cast v5, Ljava/util/List;

    .line 112
    .line 113
    iput v3, p0, Lcom/apple/android/music/library2/LibraryViewModel$s;->a:I

    .line 114
    .line 115
    invoke-virtual {p1, v1, v5, p0}, LF9/q;->b(Ljava/util/ArrayList;Ljava/util/List;Lgi/c;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    if-ne p0, v0, :cond_4

    .line 120
    .line 121
    return-object v0

    .line 122
    :cond_4
    :goto_1
    invoke-static {}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    invoke-static {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library2/LibraryViewModel;)Ljava/util/ArrayList;

    .line 126
    .line 127
    .line 128
    move-result-object p0

    .line 129
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 130
    .line 131
    .line 132
    invoke-static {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library2/LibraryViewModel;)Ljava/util/ArrayList;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    invoke-static {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->access$getOriginalPinnedItemList$p(Lcom/apple/android/music/library2/LibraryViewModel;)Ljava/util/ArrayList;

    .line 140
    .line 141
    .line 142
    move-result-object p0

    .line 143
    invoke-virtual {p0}, Ljava/util/ArrayList;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 144
    .line 145
    .line 146
    invoke-static {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->access$isCommitingEditChanges$p(Lcom/apple/android/music/library2/LibraryViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 151
    .line 152
    .line 153
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 154
    .line 155
    return-object p0

    .line 156
    :goto_2
    invoke-static {v2}, Lcom/apple/android/music/library2/LibraryViewModel;->access$isCommitingEditChanges$p(Lcom/apple/android/music/library2/LibraryViewModel;)Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 157
    .line 158
    .line 159
    move-result-object p1

    .line 160
    invoke-virtual {p1, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 161
    .line 162
    .line 163
    throw p0
.end method
