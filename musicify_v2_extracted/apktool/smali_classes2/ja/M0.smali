.class public final Lja/M0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lja/M0;

.field public static final b:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:LO2/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/e$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static volatile f:Ljava/lang/Long;

.field public static volatile g:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lja/M0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lja/M0;->a:Lja/M0;

    .line 7
    .line 8
    const-string v0, "key_is_show_search_weights_enabled"

    .line 9
    .line 10
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lja/M0;->b:LO2/e$a;

    .line 15
    .line 16
    const-string v0, "key_search2_show_recently_searched_widget"

    .line 17
    .line 18
    invoke-static {v0}, LO2/h;->a(Ljava/lang/String;)LO2/e$a;

    .line 19
    .line 20
    .line 21
    const-string v0, "key_search_nonsub_upsell_close_time"

    .line 22
    .line 23
    invoke-static {v0}, LO2/h;->c(Ljava/lang/String;)LO2/e$a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lja/M0;->c:LO2/e$a;

    .line 28
    .line 29
    const-string v0, "recent_search"

    .line 30
    .line 31
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 32
    .line 33
    .line 34
    const-string v0, "recent_search_media_entity"

    .line 35
    .line 36
    invoke-static {v0}, LO2/h;->d(Ljava/lang/String;)LO2/e$a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sput-object v0, Lja/M0;->d:LO2/e$a;

    .line 41
    .line 42
    const-string v0, "last_used_search_tab_ordinal"

    .line 43
    .line 44
    invoke-static {v0}, LO2/h;->b(Ljava/lang/String;)LO2/e$a;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, Lja/M0;->e:LO2/e$a;

    .line 49
    .line 50
    return-void
.end method

.method public static final a(Lja/M0;Lgi/c;)Ljava/io/Serializable;
    .locals 4

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    instance-of v0, p1, Lja/O0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object v0, p1

    .line 9
    check-cast v0, Lja/O0;

    .line 10
    .line 11
    iget v1, v0, Lja/O0;->c:I

    .line 12
    .line 13
    const/high16 v2, -0x80000000

    .line 14
    .line 15
    and-int v3, v1, v2

    .line 16
    .line 17
    if-eqz v3, :cond_0

    .line 18
    .line 19
    sub-int/2addr v1, v2

    .line 20
    iput v1, v0, Lja/O0;->c:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v0, Lja/O0;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1}, Lja/O0;-><init>(Lja/M0;Lgi/c;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-object p0, v0, Lja/O0;->a:Ljava/lang/Object;

    .line 29
    .line 30
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 31
    .line 32
    iget v1, v0, Lja/O0;->c:I

    .line 33
    .line 34
    sget-object v2, Lja/M0;->d:LO2/e$a;

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    if-eqz v1, :cond_2

    .line 38
    .line 39
    if-ne v1, v3, :cond_1

    .line 40
    .line 41
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lja/M0;->c()Lja/E0;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    iput v3, v0, Lja/O0;->c:I

    .line 61
    .line 62
    invoke-virtual {p0, v2, v0}, Lja/E0;->f(LO2/e$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    if-ne p0, p1, :cond_3

    .line 67
    .line 68
    goto :goto_2

    .line 69
    :cond_3
    :goto_1
    check-cast p0, Ljava/lang/String;

    .line 70
    .line 71
    sget-object p1, Lbi/x;->a:Lbi/x;

    .line 72
    .line 73
    if-eqz p0, :cond_6

    .line 74
    .line 75
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    :try_start_0
    invoke-static {p0}, Lx9/a2;->c(Ljava/lang/String;)Ljava/util/List;

    .line 83
    .line 84
    .line 85
    move-result-object p0
    :try_end_0
    .catch Lbk/i; {:try_start_0 .. :try_end_0} :catch_0

    .line 86
    if-nez p0, :cond_5

    .line 87
    .line 88
    goto :goto_2

    .line 89
    :cond_5
    move-object p1, p0

    .line 90
    goto :goto_2

    .line 91
    :catch_0
    move-exception p0

    .line 92
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    new-instance v0, Ljava/lang/Exception;

    .line 96
    .line 97
    const-string v1, "getRecentSearchesMediaEntity(): Exception while json parsing"

    .line 98
    .line 99
    invoke-direct {v0, v1, p0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 100
    .line 101
    .line 102
    invoke-static {v0}, Ldc/c;->c(Ljava/lang/Throwable;)V

    .line 103
    .line 104
    .line 105
    sget-object p0, Lja/M0;->a:Lja/M0;

    .line 106
    .line 107
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    invoke-static {}, Lja/M0;->c()Lja/E0;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    const/4 v0, 0x0

    .line 115
    invoke-virtual {p0, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :cond_6
    :goto_2
    check-cast p1, Ljava/io/Serializable;

    .line 119
    .line 120
    return-object p1
.end method

.method public static final b()I
    .locals 5

    .line 1
    sget-object v0, Lja/M0;->g:Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0

    .line 10
    :cond_0
    sget-object v0, Lja/M0;->a:Lja/M0;

    .line 11
    .line 12
    monitor-enter v0

    .line 13
    :try_start_0
    sget-object v1, Lja/M0;->g:Ljava/lang/Integer;

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    monitor-exit v0

    .line 22
    return v1

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    :try_start_1
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 26
    .line 27
    sget-object v1, LXj/b;->b:LXj/b;

    .line 28
    .line 29
    new-instance v2, Lja/M0$a;

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x0

    .line 33
    invoke-direct {v2, v3, v4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 34
    .line 35
    .line 36
    invoke-static {v1, v2}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Ljava/lang/Number;

    .line 41
    .line 42
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    sput-object v2, Lja/M0;->g:Ljava/lang/Integer;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    monitor-exit v0

    .line 53
    return v1

    .line 54
    :goto_0
    monitor-exit v0

    .line 55
    throw v1
.end method

.method public static c()Lja/E0;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->e()Lja/E0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
