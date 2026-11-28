.class public final Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings/fragment/SettingsViewModel;->signIn()V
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
    c = "com.apple.android.music.settings.fragment.SettingsViewModel$signIn$1"
    f = "SettingsViewModel.kt"
    l = {
        0x1b,
        0x1d
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Z

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/settings/fragment/SettingsViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/SettingsViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings/fragment/SettingsViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->c:Lcom/apple/android/music/settings/fragment/SettingsViewModel;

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
    new-instance p1, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->c:Lcom/apple/android/music/settings/fragment/SettingsViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;-><init>(Lcom/apple/android/music/settings/fragment/SettingsViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->c:Lcom/apple/android/music/settings/fragment/SettingsViewModel;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x2

    .line 10
    if-eqz v1, :cond_2

    .line 11
    .line 12
    if-eq v1, v4, :cond_1

    .line 13
    .line 14
    if-ne v1, v5, :cond_0

    .line 15
    .line 16
    iget-boolean p0, p0, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->a:Z

    .line 17
    .line 18
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_2

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-static {}, Lcom/apple/android/music/settings/fragment/SettingsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    sget-object p1, LX6/e;->a:LX6/e;

    .line 41
    .line 42
    iput v4, p0, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->b:I

    .line 43
    .line 44
    const/4 v1, 0x3

    .line 45
    invoke-static {p1, v3, p0, v1}, LX6/e;->c(LX6/e;Lg7/b$a;Lgi/c;I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_3

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-static {v2}, Lcom/apple/android/music/settings/fragment/SettingsViewModel;->access$isLifecycleStarted$p(Lcom/apple/android/music/settings/fragment/SettingsViewModel;)LQj/j0;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    new-instance v4, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b$a;

    .line 63
    .line 64
    invoke-direct {v4, v5, v3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 65
    .line 66
    .line 67
    iput-boolean p1, p0, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->a:Z

    .line 68
    .line 69
    iput v5, p0, Lcom/apple/android/music/settings/fragment/SettingsViewModel$b;->b:I

    .line 70
    .line 71
    invoke-static {v1, v4, p0}, Lcom/apple/android/music/library3/Q0;->y(LQj/g;Loi/p;Lgi/c;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    if-ne p0, v0, :cond_4

    .line 76
    .line 77
    :goto_1
    return-object v0

    .line 78
    :cond_4
    move p0, p1

    .line 79
    :goto_2
    invoke-static {v2}, Lcom/apple/android/music/settings/fragment/SettingsViewModel;->access$isLoggedIn$p(Lcom/apple/android/music/settings/fragment/SettingsViewModel;)LQj/j0;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-interface {p1, p0}, LQj/j0;->setValue(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0
.end method
