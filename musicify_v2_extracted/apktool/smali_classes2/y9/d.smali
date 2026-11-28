.class public final Ly9/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljk/v;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly9/d$a;
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Ly9/d;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lok/f;)Ljk/D;
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p1, Lok/f;->e:Ljk/A;

    .line 3
    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 5
    .line 6
    .line 7
    iget-object v1, v0, Ljk/A;->a:Ljk/u;

    .line 8
    .line 9
    iget-object v1, p1, Lok/f;->d:Lnk/c;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v1, v1, Lnk/c;->f:Lnk/g;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v2

    .line 18
    :goto_0
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Lok/f;->b(Ljk/A;)Ljk/D;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v3, "X-Apple-AMD-Action"

    .line 26
    .line 27
    invoke-static {v3, v1}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    const/4 v4, 0x1

    .line 32
    const/4 v5, 0x0

    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    move v3, v4

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    move v3, v5

    .line 38
    :goto_1
    const-string v6, "X-Apple-AMD-Data"

    .line 39
    .line 40
    invoke-static {v6, v1}, Ljk/D;->b(Ljava/lang/String;Ljk/D;)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_2
    move v4, v5

    .line 48
    :goto_2
    if-eqz v3, :cond_5

    .line 49
    .line 50
    if-eqz v4, :cond_5

    .line 51
    .line 52
    invoke-virtual {v1}, Ljk/D;->close()V

    .line 53
    .line 54
    .line 55
    new-instance v1, Ly9/f;

    .line 56
    .line 57
    invoke-direct {v1, p0, v2}, Ly9/f;-><init>(Ly9/d;Lkotlin/coroutines/Continuation;)V

    .line 58
    .line 59
    .line 60
    sget-object v2, Lei/f;->a:Lei/f;

    .line 61
    .line 62
    invoke-static {v2, v1}, LNj/g;->d(Lei/e;Loi/p;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Ly9/d$a;

    .line 67
    .line 68
    invoke-virtual {v0}, Ljk/A;->b()Ljk/A$a;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    iget-object v2, v1, Ly9/d$a;->a:Ljava/lang/String;

    .line 73
    .line 74
    const-string v3, ""

    .line 75
    .line 76
    if-nez v2, :cond_3

    .line 77
    .line 78
    move-object v2, v3

    .line 79
    :cond_3
    const-string v4, "X-Apple-AMD-M"

    .line 80
    .line 81
    invoke-virtual {v0, v4, v2}, Ljk/A$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object v1, v1, Ly9/d$a;->b:Ljava/lang/String;

    .line 85
    .line 86
    if-nez v1, :cond_4

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_4
    move-object v3, v1

    .line 90
    :goto_3
    const-string v1, "X-Apple-AMD"

    .line 91
    .line 92
    invoke-virtual {v0, v1, v3}, Ljk/A$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Ljk/A$a;->b()Ljk/A;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {p1, v0}, Lok/f;->b(Ljk/A;)Ljk/D;

    .line 100
    .line 101
    .line 102
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 103
    monitor-exit p0

    .line 104
    return-object p1

    .line 105
    :catchall_0
    move-exception p1

    .line 106
    goto :goto_4

    .line 107
    :cond_5
    :try_start_1
    iget-object p1, v1, Ljk/D;->f:Ljk/t;

    .line 108
    .line 109
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    iget-object p1, v1, Ljk/D;->a:Ljk/A;

    .line 113
    .line 114
    iget-object p1, p1, Ljk/A;->a:Ljk/u;

    .line 115
    .line 116
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 117
    .line 118
    .line 119
    monitor-exit p0

    .line 120
    return-object v1

    .line 121
    :goto_4
    monitor-exit p0

    .line 122
    throw p1
.end method

.method public final b(Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p1, Ly9/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Ly9/e;

    .line 7
    .line 8
    iget v1, v0, Ly9/e;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Ly9/e;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Ly9/e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Ly9/e;-><init>(Ly9/d;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Ly9/e;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Ly9/e;->d:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    iget-object p1, v0, Ly9/e;->a:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 37
    .line 38
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 43
    .line 44
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 45
    .line 46
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;

    .line 54
    .line 55
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;-><init>()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Request$Builder;->build()Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    new-instance v1, Lub/a;

    .line 63
    .line 64
    invoke-direct {v1}, Lub/a;-><init>()V

    .line 65
    .line 66
    .line 67
    iput-object p0, v0, Ly9/e;->a:Lcom/apple/android/music/storeapi/modelprivate/Request;

    .line 68
    .line 69
    iput v2, v0, Ly9/e;->d:I

    .line 70
    .line 71
    invoke-virtual {v1, p0, v0}, Lub/a;->a(Lcom/apple/android/music/storeapi/modelprivate/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    if-ne v0, p1, :cond_3

    .line 76
    .line 77
    return-object p1

    .line 78
    :cond_3
    move-object p1, p0

    .line 79
    :goto_1
    new-instance p0, Ly9/d$a;

    .line 80
    .line 81
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const-string v1, "X-Apple-AMD-M"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/modelprivate/Request;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const-string v1, "X-Apple-AMD"

    .line 96
    .line 97
    invoke-virtual {p1, v1}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    invoke-direct {p0, v0, p1}, Ly9/d$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    return-object p0
.end method
