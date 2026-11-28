.class public final Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->search(Ljava/lang/String;)V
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
    c = "com.apple.android.music.icloud2.model.AddNewMemberViewModel$search$2"
    f = "AddNewMemberViewModel.kt"
    l = {
        0xd2,
        0xd3
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->b:Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->c:Ljava/lang/String;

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
    new-instance p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->b:Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;-><init>(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->b:Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    if-eqz v1, :cond_2

    .line 10
    .line 11
    if-eq v1, v4, :cond_1

    .line 12
    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 20
    .line 21
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    .line 23
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p0

    .line 27
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput v4, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->a:I

    .line 35
    .line 36
    const-wide/16 v4, 0xfa

    .line 37
    .line 38
    invoke-static {v4, v5, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne p1, v0, :cond_3

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_3
    :goto_0
    iput v3, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->a:I

    .line 46
    .line 47
    iget-object p1, p0, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$g;->c:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v2, p1, p0}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->access$queryContacts(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-ne p1, v0, :cond_4

    .line 54
    .line 55
    :goto_1
    return-object v0

    .line 56
    :cond_4
    :goto_2
    move-object v5, p1

    .line 57
    check-cast v5, Ljava/util/List;

    .line 58
    .line 59
    invoke-static {v2}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel;)LQj/j0;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    :cond_5
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    move-object v3, p1

    .line 68
    check-cast v3, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 69
    .line 70
    const/4 v8, 0x0

    .line 71
    const/4 v9, 0x0

    .line 72
    const/4 v4, 0x0

    .line 73
    const/4 v6, 0x0

    .line 74
    const/4 v7, 0x0

    .line 75
    const/16 v10, 0x75

    .line 76
    .line 77
    invoke-static/range {v3 .. v10}, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;->a(Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;Ljava/lang/String;Ljava/util/List;ZZLjava/lang/Boolean;Ljava/lang/Integer;I)Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$c;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    invoke-interface {p0, p1, v0}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_5

    .line 86
    .line 87
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0
.end method
