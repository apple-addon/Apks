.class public final Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->getEmojisByGroupId(I)V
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
    c = "com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel$getEmojisByGroupId$1"
    f = "EmojiKeyboardViewModel.kt"
    l = {
        0x3f,
        0x43
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;


# direct methods
.method public constructor <init>(ILcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->b:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->c:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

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
    new-instance p1, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;

    .line 2
    .line 3
    iget v0, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->b:I

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->c:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;-><init>(ILcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->a:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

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
    :goto_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->c:Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;

    .line 30
    .line 31
    iget v1, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->b:I

    .line 32
    .line 33
    if-nez v1, :cond_3

    .line 34
    .line 35
    invoke-static {p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->access$getEmojiProvider$p(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)Lcom/apple/android/music/data/emoji/EmojiProvider;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v1}, Lcom/apple/android/music/data/emoji/EmojiProvider;->getRecentlyUsed()LQj/g;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    new-instance v2, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e$a;

    .line 44
    .line 45
    const/4 v4, 0x0

    .line 46
    invoke-direct {v2, p1, v4}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e$a;-><init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;Lkotlin/coroutines/Continuation;)V

    .line 47
    .line 48
    .line 49
    new-instance v4, LQj/w;

    .line 50
    .line 51
    invoke-direct {v4, v1, v2}, LQj/w;-><init>(LQj/g;Loi/p;)V

    .line 52
    .line 53
    .line 54
    new-instance v1, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e$b;

    .line 55
    .line 56
    invoke-direct {v1, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e$b;-><init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V

    .line 57
    .line 58
    .line 59
    iput v3, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->a:I

    .line 60
    .line 61
    invoke-virtual {v4, v1, p0}, LQj/w;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    if-ne p0, v0, :cond_4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_3
    invoke-static {p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;->access$getEmojiProvider$p(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)Lcom/apple/android/music/data/emoji/EmojiProvider;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    new-instance v4, Ljava/lang/Integer;

    .line 73
    .line 74
    invoke-direct {v4, v1}, Ljava/lang/Integer;-><init>(I)V

    .line 75
    .line 76
    .line 77
    filled-new-array {v4}, [Ljava/lang/Integer;

    .line 78
    .line 79
    .line 80
    move-result-object v5

    .line 81
    const/4 v7, 0x1

    .line 82
    const/4 v8, 0x0

    .line 83
    const/4 v4, 0x0

    .line 84
    const/4 v6, 0x0

    .line 85
    const/16 v9, 0x15

    .line 86
    .line 87
    const/4 v10, 0x0

    .line 88
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/data/emoji/EmojiProvider;->getGroups$default(Lcom/apple/android/music/data/emoji/EmojiProvider;[Ljava/lang/String;[Ljava/lang/Integer;ZZLjava/lang/String;ILjava/lang/Object;)LQj/g;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    new-instance v3, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e$c;

    .line 93
    .line 94
    invoke-direct {v3, p1}, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e$c;-><init>(Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel;)V

    .line 95
    .line 96
    .line 97
    iput v2, p0, Lcom/apple/android/music/common/actionsheet/EmojiKeyboardViewModel$e;->a:I

    .line 98
    .line 99
    invoke-interface {v1, v3, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    if-ne p0, v0, :cond_4

    .line 104
    .line 105
    :goto_1
    return-object v0

    .line 106
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0
.end method
