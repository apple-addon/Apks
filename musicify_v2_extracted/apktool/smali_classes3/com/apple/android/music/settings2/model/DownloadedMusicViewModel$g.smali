.class public final Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->deleteSelected()V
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
    c = "com.apple.android.music.settings2.model.DownloadedMusicViewModel$deleteSelected$2"
    f = "DownloadedMusicViewModel.kt"
    l = {
        0x232
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

.field public final synthetic c:I

.field public final synthetic d:Z

.field public final synthetic e:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;IZLjava/util/ArrayList;Lkotlin/coroutines/Continuation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->b:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 2
    .line 3
    iput p2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->c:I

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->d:Z

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->e:Ljava/util/ArrayList;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;

    .line 2
    .line 3
    iget-object v4, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->e:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->b:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

    .line 6
    .line 7
    iget v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->c:I

    .line 8
    .line 9
    iget-boolean v3, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->d:Z

    .line 10
    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;IZLjava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    .line 13
    .line 14
    .line 15
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->b:Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;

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
    new-instance v1, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;

    .line 32
    .line 33
    iget-object v4, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->e:Ljava/util/ArrayList;

    .line 34
    .line 35
    const/4 v5, 0x0

    .line 36
    iget-boolean v6, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->d:Z

    .line 37
    .line 38
    invoke-direct {v1, v2, v6, v4, v5}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g$a;-><init>(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;ZLjava/util/ArrayList;Lkotlin/coroutines/Continuation;)V

    .line 39
    .line 40
    .line 41
    iput v3, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->a:I

    .line 42
    .line 43
    invoke-static {p1, v1, p0}, LNj/g;->f(Lei/e;Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-ne p1, v0, :cond_2

    .line 48
    .line 49
    return-object v0

    .line 50
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    invoke-static {v2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$get_state$p(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;)LQj/j0;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    :cond_3
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    move-object v3, v1

    .line 65
    check-cast v3, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 66
    .line 67
    sget-object v6, Lbi/z;->a:Lbi/z;

    .line 68
    .line 69
    const/4 v9, 0x0

    .line 70
    const/4 v10, 0x0

    .line 71
    const/4 v4, 0x0

    .line 72
    const/4 v5, 0x0

    .line 73
    const/4 v7, 0x0

    .line 74
    const/4 v8, 0x0

    .line 75
    const/16 v11, 0x61

    .line 76
    .line 77
    invoke-static/range {v3 .. v11}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;->a(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;Ljava/util/List;ZLjava/util/Set;ZZZZI)Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    invoke-interface {v0, v1, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_3

    .line 86
    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    iget p0, p0, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$g;->c:I

    .line 90
    .line 91
    invoke-static {v2, p0}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->access$postRemovedSnackBar(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;I)V

    .line 92
    .line 93
    .line 94
    :cond_4
    invoke-virtual {v2}, Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel;->refresh()V

    .line 95
    .line 96
    .line 97
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0
.end method
