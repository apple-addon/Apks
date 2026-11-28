.class public final Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->reload(Ljava/lang/String;)V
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
    c = "com.apple.android.music.settings2.model.DownloadLocationSettingsViewModel$reload$1"
    f = "DownloadLocationSettingsViewModel.kt"
    l = {
        0x6c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->b:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->c:Ljava/lang/String;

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
    new-instance p1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->b:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;-><init>(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->b:Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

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
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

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
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 28
    .line 29
    sget-object p1, LXj/b;->b:LXj/b;

    .line 30
    .line 31
    new-instance v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;

    .line 32
    .line 33
    iget-object v4, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->c:Ljava/lang/String;

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    invoke-direct {v1, v2, v4, v5}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d$a;-><init>(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    iput v3, p0, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$d;->a:I

    .line 40
    .line 41
    invoke-static {p1, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    if-ne p1, v0, :cond_2

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_2
    :goto_0
    check-cast p1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 49
    .line 50
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;)LQj/j0;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    :cond_3
    invoke-interface {p0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    move-object v1, v0

    .line 59
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 60
    .line 61
    if-eqz v1, :cond_4

    .line 62
    .line 63
    iget-object v2, p1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->a:Lcom/apple/android/music/download/g;

    .line 64
    .line 65
    iget-object v4, p1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->c:Ljava/lang/String;

    .line 66
    .line 67
    const/4 v5, 0x0

    .line 68
    iget-boolean v3, p1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->b:Z

    .line 69
    .line 70
    const/16 v6, 0x8

    .line 71
    .line 72
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;->a(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;Lcom/apple/android/music/download/g;ZLjava/lang/String;ZI)Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel$b;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    goto :goto_1

    .line 77
    :cond_4
    move-object v1, p1

    .line 78
    :goto_1
    invoke-interface {p0, v0, v1}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0
.end method
