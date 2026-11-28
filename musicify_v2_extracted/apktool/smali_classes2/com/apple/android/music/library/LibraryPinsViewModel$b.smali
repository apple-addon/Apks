.class public final Lcom/apple/android/music/library/LibraryPinsViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData()V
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
    c = "com.apple.android.music.library.LibraryPinsViewModel$loadData$1"
    f = "LibraryPinsViewModel.kt"
    l = {
        0x99,
        0xa0
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/medialibrary/results/l;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/library/LibraryPinsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/library/LibraryPinsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/library/LibraryPinsViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->c:Lcom/apple/android/music/library/LibraryPinsViewModel;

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
    new-instance p1, Lcom/apple/android/music/library/LibraryPinsViewModel$b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->c:Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/library/LibraryPinsViewModel$b;-><init>(Lcom/apple/android/music/library/LibraryPinsViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/library/LibraryPinsViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    const-string v0, "getString(...)"

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->b:I

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->c:Lcom/apple/android/music/library/LibraryPinsViewModel;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x2

    .line 11
    const/4 v6, 0x1

    .line 12
    if-eqz v2, :cond_2

    .line 13
    .line 14
    if-eq v2, v6, :cond_1

    .line 15
    .line 16
    if-ne v2, v5, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->a:Lcom/apple/android/medialibrary/results/l;

    .line 19
    .line 20
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch LA6/b; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    goto :goto_2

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
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch LA6/b; {:try_start_1 .. :try_end_1} :catch_0

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :try_start_2
    new-instance p1, Lcom/apple/android/music/library/model/LibraryQueryHelper;

    .line 40
    .line 41
    invoke-static {v3}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$isDownloadedMusicMode(Lcom/apple/android/music/library/LibraryPinsViewModel;)Z

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-direct {p1, v2}, Lcom/apple/android/music/library/model/LibraryQueryHelper;-><init>(Z)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibraryPins()Lzh/m;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    iput v6, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->b:I

    .line 53
    .line 54
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    if-ne p1, v1, :cond_3

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    :goto_0
    const-string v2, "toSuspendable(...)"

    .line 62
    .line 63
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 67
    .line 68
    invoke-static {}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->a:Lcom/apple/android/medialibrary/results/l;

    .line 78
    .line 79
    iput v5, p0, Lcom/apple/android/music/library/LibraryPinsViewModel$b;->b:I

    .line 80
    .line 81
    invoke-virtual {v3, p1, p0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->loadData(Lcom/apple/android/medialibrary/results/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    if-ne p0, v1, :cond_4

    .line 86
    .line 87
    :goto_1
    return-object v1

    .line 88
    :cond_4
    move-object p0, p1

    .line 89
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-lez p1, :cond_5

    .line 94
    .line 95
    invoke-static {v3, v6}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$setHasLoadedOnce$p(Lcom/apple/android/music/library/LibraryPinsViewModel;Z)V

    .line 96
    .line 97
    .line 98
    goto :goto_4

    .line 99
    :cond_5
    invoke-static {}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    invoke-static {v3}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$isDownloadedMusicMode(Lcom/apple/android/music/library/LibraryPinsViewModel;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_6

    .line 107
    .line 108
    const p1, 0x7f140496

    .line 109
    .line 110
    .line 111
    invoke-static {v3, p1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getString(Lcom/apple/android/music/library/LibraryPinsViewModel;I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    const v0, 0x7f140495

    .line 116
    .line 117
    .line 118
    invoke-static {v3, v0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getString(Lcom/apple/android/music/library/LibraryPinsViewModel;I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v3, p1, v0}, Lcom/apple/android/music/library/LibraryPinsViewModel;->setError(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    goto :goto_3

    .line 126
    :cond_6
    invoke-static {v3}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getContext(Lcom/apple/android/music/library/LibraryPinsViewModel;)Landroid/content/Context;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    const v1, 0x7f14049b

    .line 131
    .line 132
    .line 133
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-static {v3}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getContext(Lcom/apple/android/music/library/LibraryPinsViewModel;)Landroid/content/Context;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    const v2, 0x7f140499

    .line 145
    .line 146
    .line 147
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v1

    .line 151
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v3, p1, v1}, Lcom/apple/android/music/library/LibraryPinsViewModel;->setError(Ljava/lang/String;Ljava/lang/String;)V

    .line 155
    .line 156
    .line 157
    :goto_3
    invoke-static {v3, v4}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$setLoadInProgress$p(Lcom/apple/android/music/library/LibraryPinsViewModel;Z)V

    .line 158
    .line 159
    .line 160
    :goto_4
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V
    :try_end_2
    .catch LA6/b; {:try_start_2 .. :try_end_2} :catch_0

    .line 161
    .line 162
    .line 163
    goto :goto_5

    .line 164
    :catch_0
    invoke-static {}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    invoke-static {v3, v4}, Lcom/apple/android/music/library/LibraryPinsViewModel;->access$setLoadInProgress$p(Lcom/apple/android/music/library/LibraryPinsViewModel;Z)V

    .line 168
    .line 169
    .line 170
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 171
    .line 172
    return-object p0
.end method
