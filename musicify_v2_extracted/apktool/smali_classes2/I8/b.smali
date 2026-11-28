.class public final LI8/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI8/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    .line 1
    :try_start_0
    new-instance p0, LI8/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, LI/B0;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    new-instance v2, LN6/f$a;

    .line 18
    .line 19
    invoke-direct {v2}, LN6/f$a;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    iput-boolean v3, v2, LN6/f$a;->n:Z

    .line 24
    .line 25
    sget-object v3, LN6/g$a;->Downloaded:LN6/g$a;

    .line 26
    .line 27
    iput-object v3, v2, LN6/h$a;->c:LN6/g$a;

    .line 28
    .line 29
    const/4 v3, 0x0

    .line 30
    iput-boolean v3, v2, LN6/h$a;->f:Z

    .line 31
    .line 32
    new-instance v3, LN6/f;

    .line 33
    .line 34
    invoke-direct {v3, v2}, LN6/f;-><init>(LN6/f$a;)V

    .line 35
    .line 36
    .line 37
    check-cast v1, Lcom/apple/android/medialibrary/library/a;

    .line 38
    .line 39
    invoke-virtual {v1, v3}, Lcom/apple/android/medialibrary/library/a;->g(LN6/g;)Lzh/m;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    sget-object v2, LWh/a;->c:LOh/f;

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v1, p0, v0}, Lzh/m;->j(LDh/e;LDh/e;)LHh/f;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catch_0
    move-exception p0

    .line 54
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, p0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 65
    .line 66
    return-object p0
.end method
