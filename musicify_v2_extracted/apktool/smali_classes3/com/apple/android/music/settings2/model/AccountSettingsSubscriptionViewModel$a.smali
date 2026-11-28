.class public final Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;->observeSubscriptionChanges()V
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
    c = "com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel$observeSubscriptionChanges$1"
    f = "AccountSettingsSubscriptionViewModel.kt"
    l = {
        0x5e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;->b:Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;->b:Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;->a:I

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    sget-object p1, Lja/a1;->a:Lja/a1;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {}, Lja/a1;->j()Lja/E0;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget-object v1, Lja/a1;->D:LO2/e$a;

    .line 35
    .line 36
    sget-object v3, Lja/a1;->E:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {p1, v1, v3}, Lja/E0;->c(LO2/e$a;Ljava/lang/Object;)LQj/g;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance v1, Lja/e1;

    .line 43
    .line 44
    invoke-direct {v1, p1}, Lja/e1;-><init>(LQj/g;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v1, v2}, Lcom/apple/android/music/library3/Q0;->p(LQj/g;I)LQj/D;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance v1, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a$a;

    .line 52
    .line 53
    iget-object v3, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;->b:Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;

    .line 54
    .line 55
    invoke-direct {v1, v3}, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a$a;-><init>(Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel;)V

    .line 56
    .line 57
    .line 58
    iput v2, p0, Lcom/apple/android/music/settings2/model/AccountSettingsSubscriptionViewModel$a;->a:I

    .line 59
    .line 60
    new-instance v2, LSa/a;

    .line 61
    .line 62
    invoke-direct {v2, v1}, LSa/a;-><init>(LQj/h;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1, v2, p0}, LQj/D;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    if-ne p0, v0, :cond_2

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    :goto_0
    if-ne p0, v0, :cond_3

    .line 75
    .line 76
    return-object v0

    .line 77
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
