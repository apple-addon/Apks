.class public final Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;-><init>(Landroid/app/Application;)V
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
    c = "com.apple.android.music.settings2.model.RestrictionsSettingsViewModel$1"
    f = "RestrictionsSettingsViewModel.kt"
    l = {
        0x5b
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;->b:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;->b:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;-><init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 3
    .line 4
    iget v2, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;->a:I

    .line 5
    .line 6
    if-eqz v2, :cond_1

    .line 7
    .line 8
    if-ne v2, v0, :cond_0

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
    sget-object p1, Lja/L0;->r:Lai/t;

    .line 26
    .line 27
    invoke-virtual {p1}, Lai/t;->getValue()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, LQj/x0;

    .line 32
    .line 33
    sget-object v2, Lja/L0;->o:Lai/t;

    .line 34
    .line 35
    invoke-virtual {v2}, Lai/t;->getValue()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, LQj/x0;

    .line 40
    .line 41
    new-instance v3, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$a;

    .line 42
    .line 43
    const/4 v4, 0x3

    .line 44
    const/4 v5, 0x0

    .line 45
    invoke-direct {v3, v4, v5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 46
    .line 47
    .line 48
    new-instance v4, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;

    .line 49
    .line 50
    iget-object v6, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;->b:Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;

    .line 51
    .line 52
    invoke-direct {v4, v6}, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a$b;-><init>(Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel;)V

    .line 53
    .line 54
    .line 55
    iput v0, p0, Lcom/apple/android/music/settings2/model/RestrictionsSettingsViewModel$a;->a:I

    .line 56
    .line 57
    const/4 v6, 0x2

    .line 58
    new-array v6, v6, [LQj/g;

    .line 59
    .line 60
    const/4 v7, 0x0

    .line 61
    aput-object p1, v6, v7

    .line 62
    .line 63
    aput-object v2, v6, v0

    .line 64
    .line 65
    sget-object p1, LQj/h0;->a:LQj/h0;

    .line 66
    .line 67
    new-instance v0, LQj/g0;

    .line 68
    .line 69
    invoke-direct {v0, v3, v5}, LQj/g0;-><init>(Loi/q;Lkotlin/coroutines/Continuation;)V

    .line 70
    .line 71
    .line 72
    invoke-static {v4, p0, p1, v0, v6}, LRj/n;->a(LQj/h;Lkotlin/coroutines/Continuation;Loi/a;Loi/q;[LQj/g;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 77
    .line 78
    if-ne p0, p1, :cond_2

    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    :goto_0
    if-ne p0, v1, :cond_3

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 87
    .line 88
    return-object p0
.end method
