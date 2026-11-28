.class public final Lj9/a$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj9/a;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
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
    c = "com.apple.android.music.log.AppleMusicApplicationCrashHandler$uncaughtException$1"
    f = "AppleMusicApplicationCrashHandler.kt"
    l = {
        0x21
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lj9/a;

.field public final synthetic c:Ljava/lang/Thread;

.field public final synthetic d:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Lj9/a;Ljava/lang/Thread;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj9/a;",
            "Ljava/lang/Thread;",
            "Ljava/lang/Throwable;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lj9/a$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lj9/a$b;->b:Lj9/a;

    .line 2
    .line 3
    iput-object p2, p0, Lj9/a$b;->c:Ljava/lang/Thread;

    .line 4
    .line 5
    iput-object p3, p0, Lj9/a$b;->d:Ljava/lang/Throwable;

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
    new-instance p1, Lj9/a$b;

    .line 2
    .line 3
    iget-object v0, p0, Lj9/a$b;->c:Ljava/lang/Thread;

    .line 4
    .line 5
    iget-object v1, p0, Lj9/a$b;->d:Ljava/lang/Throwable;

    .line 6
    .line 7
    iget-object p0, p0, Lj9/a$b;->b:Lj9/a;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lj9/a$b;-><init>(Lj9/a;Ljava/lang/Thread;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lj9/a$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lj9/a$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lj9/a$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lj9/a$b;->a:I

    .line 6
    .line 7
    iget-object v3, v0, Lj9/a$b;->c:Ljava/lang/Thread;

    .line 8
    .line 9
    iget-object v4, v0, Lj9/a$b;->b:Lj9/a;

    .line 10
    .line 11
    iget-object v5, v0, Lj9/a$b;->d:Ljava/lang/Throwable;

    .line 12
    .line 13
    const/4 v6, 0x1

    .line 14
    const-string v7, "After Saving uncaughtException"

    .line 15
    .line 16
    iget-object v4, v4, Lj9/a;->a:Ljava/lang/Thread$UncaughtExceptionHandler;

    .line 17
    .line 18
    const-string v8, "Calling UncaughtExceptionHandler.uncaughtException()"

    .line 19
    .line 20
    const/4 v9, 0x0

    .line 21
    const-string v12, "a"

    .line 22
    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    if-ne v2, v6, :cond_0

    .line 26
    .line 27
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    move-object/from16 v0, p1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    move-object v14, v0

    .line 35
    goto :goto_2

    .line 36
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 37
    .line 38
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    throw v0

    .line 44
    :cond_1
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    const-string v2, "uncaughtException()"

    .line 48
    .line 49
    invoke-static {v12, v2, v9}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 50
    .line 51
    .line 52
    :try_start_1
    new-instance v2, Lj9/a$b$a;

    .line 53
    .line 54
    const/4 v10, 0x0

    .line 55
    invoke-direct {v2, v5, v10}, Lj9/a$b$a;-><init>(Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)V

    .line 56
    .line 57
    .line 58
    iput v6, v0, Lj9/a$b;->a:I

    .line 59
    .line 60
    const-wide/16 v10, 0x1388

    .line 61
    .line 62
    invoke-static {v10, v11, v2, v0}, LNj/S0;->b(JLoi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-ne v0, v1, :cond_2

    .line 67
    .line 68
    return-object v1

    .line 69
    :cond_2
    :goto_0
    check-cast v0, Ljava/lang/Number;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    .line 73
    .line 74
    invoke-static {v12, v8, v9}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 75
    .line 76
    .line 77
    if-eqz v4, :cond_3

    .line 78
    .line 79
    :goto_1
    invoke-interface {v4, v3, v5}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    invoke-static {v12, v7, v9}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 83
    .line 84
    .line 85
    goto :goto_4

    .line 86
    :goto_2
    :try_start_2
    const-string v13, "Error persisting diagnostics state during crash handling"

    .line 87
    .line 88
    sget-object v10, LR6/b;->b:LW6/a;

    .line 89
    .line 90
    if-nez v10, :cond_4

    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_4
    const/4 v15, 0x0

    .line 94
    const/4 v11, 0x6

    .line 95
    invoke-virtual/range {v10 .. v15}, LW6/a;->a(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Z)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 96
    .line 97
    .line 98
    :goto_3
    invoke-static {v12, v8, v9}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 99
    .line 100
    .line 101
    if-eqz v4, :cond_3

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object v0

    .line 107
    :catchall_1
    move-exception v0

    .line 108
    invoke-static {v12, v8, v9}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 109
    .line 110
    .line 111
    if-eqz v4, :cond_5

    .line 112
    .line 113
    invoke-interface {v4, v3, v5}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    .line 114
    .line 115
    .line 116
    :cond_5
    invoke-static {v12, v7, v9}, LR6/b;->f(Ljava/lang/String;Ljava/lang/String;Z)I

    .line 117
    .line 118
    .line 119
    throw v0
.end method
