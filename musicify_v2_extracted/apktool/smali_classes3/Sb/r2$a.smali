.class public final LSb/r2$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/r2;->a(Lcom/apple/android/music/settings2/model/b$b;LO2/e;Lja/E0;LO0/i;Lz0/n;II)V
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
    c = "com.apple.android.music.ui.component.PreferenceViewKt$PreferenceView$1$1$1"
    f = "PreferenceView.kt"
    l = {
        0x2e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lja/E0;

.field public final synthetic c:Lcom/apple/android/music/settings2/model/b$b;

.field public final synthetic d:Z


# direct methods
.method public constructor <init>(Lja/E0;Lcom/apple/android/music/settings2/model/b$b;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/E0;",
            "Lcom/apple/android/music/settings2/model/b$b;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LSb/r2$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LSb/r2$a;->b:Lja/E0;

    .line 2
    .line 3
    iput-object p2, p0, LSb/r2$a;->c:Lcom/apple/android/music/settings2/model/b$b;

    .line 4
    .line 5
    iput-boolean p3, p0, LSb/r2$a;->d:Z

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance p1, LSb/r2$a;

    .line 2
    .line 3
    iget-object v0, p0, LSb/r2$a;->c:Lcom/apple/android/music/settings2/model/b$b;

    .line 4
    .line 5
    iget-boolean v1, p0, LSb/r2$a;->d:Z

    .line 6
    .line 7
    iget-object p0, p0, LSb/r2$a;->b:Lja/E0;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, LSb/r2$a;-><init>(Lja/E0;Lcom/apple/android/music/settings2/model/b$b;ZLkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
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
    invoke-virtual {p0, p1, p2}, LSb/r2$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LSb/r2$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LSb/r2$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, LSb/r2$a;->a:I

    .line 4
    .line 5
    iget-boolean v2, p0, LSb/r2$a;->d:Z

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget-object v4, p0, LSb/r2$a;->c:Lcom/apple/android/music/settings2/model/b$b;

    .line 9
    .line 10
    if-eqz v1, :cond_1

    .line 11
    .line 12
    if-ne v1, v3, :cond_0

    .line 13
    .line 14
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p0

    .line 26
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    :try_start_1
    iget-object p1, p0, LSb/r2$a;->b:Lja/E0;

    .line 30
    .line 31
    move-object v1, v4

    .line 32
    check-cast v1, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 33
    .line 34
    iget-object v1, v1, Lcom/apple/android/music/settings2/model/b$b$i;->b:LSa/N;

    .line 35
    .line 36
    iget-object v1, v1, LSa/N;->a:LO2/e$a;

    .line 37
    .line 38
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    iput v3, p0, LSb/r2$a;->a:I

    .line 43
    .line 44
    invoke-virtual {p1, v1, v5, p0}, Lja/E0;->g(LO2/e$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    if-ne p0, v0, :cond_2

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_2
    :goto_0
    move-object p0, v4

    .line 52
    check-cast p0, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/settings2/model/b$b$i;->f:Loi/l;

    .line 55
    .line 56
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 61
    .line 62
    .line 63
    goto :goto_1

    .line 64
    :catch_0
    check-cast v4, Lcom/apple/android/music/settings2/model/b$b$i;

    .line 65
    .line 66
    iget-object p0, v4, Lcom/apple/android/music/settings2/model/b$b$i;->b:LSa/N;

    .line 67
    .line 68
    iget-object p0, p0, LSa/N;->a:LO2/e$a;

    .line 69
    .line 70
    iget-object p0, p0, LO2/e$a;->a:Ljava/lang/String;

    .line 71
    .line 72
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0

    .line 75
    :catch_1
    move-exception p0

    .line 76
    throw p0
.end method
