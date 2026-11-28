.class public final LF8/c$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LF8/c;->subscribe(Lzh/n;)V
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
    c = "com.apple.android.music.download.v3.producer.DownloadablesFactoryImpl$createAssetDownloadable$$inlined$singleFromCoroutine$1$1"
    f = "DownloadablesFactoryImpl.kt"
    l = {
        0x28
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:LMh/a$a;

.field public final synthetic c:LF8/b;

.field public final synthetic d:Lcom/apple/android/music/download/controller/DownloadService;

.field public final synthetic e:LH8/b;

.field public final synthetic f:Ls8/a;

.field public final synthetic g:Lu8/c;


# direct methods
.method public constructor <init>(LMh/a$a;Lkotlin/coroutines/Continuation;LF8/b;Lcom/apple/android/music/download/controller/DownloadService;LH8/b;Ls8/a;Lu8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LF8/c$a;->b:LMh/a$a;

    .line 2
    .line 3
    iput-object p3, p0, LF8/c$a;->c:LF8/b;

    .line 4
    .line 5
    iput-object p4, p0, LF8/c$a;->d:Lcom/apple/android/music/download/controller/DownloadService;

    .line 6
    .line 7
    iput-object p5, p0, LF8/c$a;->e:LH8/b;

    .line 8
    .line 9
    iput-object p6, p0, LF8/c$a;->f:Ls8/a;

    .line 10
    .line 11
    iput-object p7, p0, LF8/c$a;->g:Lu8/c;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, LF8/c$a;

    .line 2
    .line 3
    iget-object v7, p0, LF8/c$a;->g:Lu8/c;

    .line 4
    .line 5
    iget-object v1, p0, LF8/c$a;->b:LMh/a$a;

    .line 6
    .line 7
    iget-object v3, p0, LF8/c$a;->c:LF8/b;

    .line 8
    .line 9
    iget-object v4, p0, LF8/c$a;->d:Lcom/apple/android/music/download/controller/DownloadService;

    .line 10
    .line 11
    iget-object v5, p0, LF8/c$a;->e:LH8/b;

    .line 12
    .line 13
    iget-object v6, p0, LF8/c$a;->f:Ls8/a;

    .line 14
    .line 15
    move-object v2, p2

    .line 16
    invoke-direct/range {v0 .. v7}, LF8/c$a;-><init>(LMh/a$a;Lkotlin/coroutines/Continuation;LF8/b;Lcom/apple/android/music/download/controller/DownloadService;LH8/b;Ls8/a;Lu8/c;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, LF8/c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LF8/c$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LF8/c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LF8/c$a;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LF8/c$a;->b:LMh/a$a;

    .line 6
    .line 7
    iget-object v5, p0, LF8/c$a;->e:LH8/b;

    .line 8
    .line 9
    iget-object v3, p0, LF8/c$a;->c:LF8/b;

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    if-ne v1, v4, :cond_0

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catch_0
    move-exception v0

    .line 21
    move-object p0, v0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw p0

    .line 31
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    move p1, v4

    .line 35
    :try_start_1
    iget-object v4, p0, LF8/c$a;->d:Lcom/apple/android/music/download/controller/DownloadService;

    .line 36
    .line 37
    iget-object v6, p0, LF8/c$a;->f:Ls8/a;

    .line 38
    .line 39
    iget-object v7, p0, LF8/c$a;->g:Lu8/c;

    .line 40
    .line 41
    iput p1, p0, LF8/c$a;->a:I

    .line 42
    .line 43
    move-object v8, p0

    .line 44
    invoke-static/range {v3 .. v8}, LF8/b;->a(LF8/b;Lcom/apple/android/music/download/controller/DownloadService;LH8/b;Ls8/a;Lu8/c;Lgi/c;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-ne p1, v0, :cond_2

    .line 49
    .line 50
    return-object v0

    .line 51
    :cond_2
    :goto_0
    check-cast p1, Lz8/a;

    .line 52
    .line 53
    new-instance p0, Lz8/d;

    .line 54
    .line 55
    iget-object v0, v3, LF8/b;->a:Ljava/util/Map;

    .line 56
    .line 57
    sget-object v1, Lz8/f$e;->ASSET:Lz8/f$e;

    .line 58
    .line 59
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Lz8/e;

    .line 64
    .line 65
    if-nez v0, :cond_3

    .line 66
    .line 67
    new-instance v0, Lz8/e;

    .line 68
    .line 69
    const/4 v1, 0x7

    .line 70
    invoke-direct {v0, v1}, Lz8/e;-><init>(I)V

    .line 71
    .line 72
    .line 73
    :cond_3
    invoke-direct {p0, v5, p1, v0}, Lz8/d;-><init>(LH8/b;Lz8/a;Lz8/e;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, LMh/a$a;->e()Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_4

    .line 81
    .line 82
    invoke-virtual {v2, p0}, LMh/a$a;->a(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :goto_1
    invoke-virtual {v2}, LMh/a$a;->e()Z

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    if-nez p1, :cond_4

    .line 91
    .line 92
    invoke-virtual {v2, p0}, LMh/a$a;->c(Ljava/lang/Throwable;)Z

    .line 93
    .line 94
    .line 95
    :catch_1
    :cond_4
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0
.end method
