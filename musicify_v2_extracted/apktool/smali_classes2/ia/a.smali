.class public final Lia/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/x$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lia/a$a;,
        Lia/a$b;,
        Lia/a$c;
    }
.end annotation


# static fields
.field public static final a:Lia/a;

.field public static b:Z

.field public static final c:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lia/a$a;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Lia/a$b;",
            ">;"
        }
    .end annotation
.end field

.field public static volatile e:LJ4/D;

.field public static volatile f:LJ4/x;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lia/a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lia/a;->a:Lia/a;

    .line 7
    .line 8
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-static {v0}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "newSetFromMap(...)"

    .line 18
    .line 19
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lia/a;->c:Ljava/util/Set;

    .line 23
    .line 24
    new-instance v0, Ljava/util/HashSet;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lia/a;->d:Ljava/util/HashSet;

    .line 30
    .line 31
    return-void
.end method

.method public static final a(Lia/a$a;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lia/a;->c:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static final b()V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    sget-object v2, Lia/a;->f:LJ4/x;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    iget-object v2, v2, LJ4/B;->c:LJ4/B$b;

    .line 8
    .line 9
    invoke-interface {v2}, LJ4/B$b;->k()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ne v2, v0, :cond_0

    .line 14
    .line 15
    move v2, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v2, v1

    .line 18
    :goto_0
    sget-boolean v3, Lia/a;->b:Z

    .line 19
    .line 20
    if-nez v3, :cond_4

    .line 21
    .line 22
    if-eqz v2, :cond_1

    .line 23
    .line 24
    goto/16 :goto_5

    .line 25
    .line 26
    :cond_1
    sput-boolean v0, Lia/a;->b:Z

    .line 27
    .line 28
    sget-object v8, Lia/a;->a:Lia/a;

    .line 29
    .line 30
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    sget-object v2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 34
    .line 35
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    new-instance v6, LJ4/w4;

    .line 40
    .line 41
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    new-instance v3, Landroid/content/ComponentName;

    .line 46
    .line 47
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    const-class v7, Lcom/apple/android/music/player/MediaPlaybackService;

    .line 52
    .line 53
    invoke-direct {v3, v4, v7}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 54
    .line 55
    .line 56
    invoke-direct {v6, v2, v3}, LJ4/w4;-><init>(Landroid/content/Context;Landroid/content/ComponentName;)V

    .line 57
    .line 58
    .line 59
    sget-object v7, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 60
    .line 61
    sget v2, LC3/d0;->a:I

    .line 62
    .line 63
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    :goto_1
    move-object v9, v2

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    goto :goto_1

    .line 76
    :goto_2
    new-instance v10, LJ4/D;

    .line 77
    .line 78
    invoke-direct {v10, v9}, LJ4/D;-><init>(Landroid/os/Looper;)V

    .line 79
    .line 80
    .line 81
    iget-object v2, v6, LJ4/w4;->a:LJ4/w4$a;

    .line 82
    .line 83
    invoke-interface {v2}, LJ4/w4$a;->B()Z

    .line 84
    .line 85
    .line 86
    move-result v2

    .line 87
    if-eqz v2, :cond_3

    .line 88
    .line 89
    new-instance v2, LJ4/e;

    .line 90
    .line 91
    new-instance v3, LF3/j$a;

    .line 92
    .line 93
    invoke-direct {v3, v5}, LF3/j$a;-><init>(Landroid/content/Context;)V

    .line 94
    .line 95
    .line 96
    new-instance v4, LF3/j;

    .line 97
    .line 98
    invoke-direct {v4, v3}, LF3/j;-><init>(LF3/j$a;)V

    .line 99
    .line 100
    .line 101
    invoke-direct {v2, v4}, LJ4/e;-><init>(LC3/g;)V

    .line 102
    .line 103
    .line 104
    :goto_3
    move-object v11, v2

    .line 105
    goto :goto_4

    .line 106
    :cond_3
    const/4 v2, 0x0

    .line 107
    goto :goto_3

    .line 108
    :goto_4
    new-instance v4, LJ4/x;

    .line 109
    .line 110
    invoke-direct/range {v4 .. v11}, LJ4/B;-><init>(Landroid/content/Context;LJ4/w4;Landroid/os/Bundle;LJ4/B$a;Landroid/os/Looper;LJ4/D;LJ4/e;)V

    .line 111
    .line 112
    .line 113
    new-instance v2, Landroid/os/Handler;

    .line 114
    .line 115
    invoke-direct {v2, v9}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 116
    .line 117
    .line 118
    new-instance v3, LJ4/w;

    .line 119
    .line 120
    invoke-direct {v3, v10, v1, v4}, LJ4/w;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v2, v3}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 124
    .line 125
    .line 126
    sput-object v10, Lia/a;->e:LJ4/D;

    .line 127
    .line 128
    sget-object v1, Lia/a;->e:LJ4/D;

    .line 129
    .line 130
    if-eqz v1, :cond_5

    .line 131
    .line 132
    new-instance v2, Lcom/apple/android/music/search/fragments/viewpager/g;

    .line 133
    .line 134
    invoke-direct {v2, v1, v0}, Lcom/apple/android/music/search/fragments/viewpager/g;-><init>(Ljava/lang/Object;I)V

    .line 135
    .line 136
    .line 137
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v0}, Landroid/content/Context;->getMainExecutor()Ljava/util/concurrent/Executor;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v1, v2, v0}, LZf/b;->o(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 146
    .line 147
    .line 148
    return-void

    .line 149
    :cond_4
    :goto_5
    if-eqz v2, :cond_5

    .line 150
    .line 151
    sput-boolean v1, Lia/a;->b:Z

    .line 152
    .line 153
    sget-object v0, Lia/a;->a:Lia/a;

    .line 154
    .line 155
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    invoke-static {}, Lia/a;->d()V

    .line 159
    .line 160
    .line 161
    :cond_5
    return-void
.end method

.method public static c(Lia/a$a;)V
    .locals 1

    .line 1
    new-instance v0, Lia/a$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p0, v0, Lia/a$b;->a:Lia/a$a;

    .line 7
    .line 8
    sget-object p0, Lia/a;->d:Ljava/util/HashSet;

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    invoke-static {}, Lia/a;->b()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static d()V
    .locals 4

    .line 1
    sget-object v0, Lia/a;->f:LJ4/x;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, LJ4/B;->Y(Lz3/F$c;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Lia/a;->c:Ljava/util/Set;

    .line 11
    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :catch_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lia/a$a;

    .line 27
    .line 28
    :try_start_0
    invoke-interface {v2, v0}, Lia/a$a;->onBrowserConnected(LJ4/x;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    sget-object v1, Lia/a;->d:Ljava/util/HashSet;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_2

    .line 39
    .line 40
    new-instance v2, Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/util/HashSet;->clear()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const-string v2, "iterator(...)"

    .line 53
    .line 54
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_2

    .line 62
    .line 63
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    check-cast v2, Lia/a$b;

    .line 68
    .line 69
    :try_start_1
    iget-object v3, v2, Lia/a$b;->a:Lia/a$a;

    .line 70
    .line 71
    if-eqz v3, :cond_1

    .line 72
    .line 73
    invoke-interface {v3, v0}, Lia/a$a;->onBrowserConnected(LJ4/x;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 74
    .line 75
    .line 76
    :catch_1
    :cond_1
    const/4 v3, 0x0

    .line 77
    iput-object v3, v2, Lia/a$b;->a:Lia/a$a;

    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    return-void
.end method

.method public static e()V
    .locals 3

    .line 1
    sget-object v0, Lia/a;->d:Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "iterator(...)"

    .line 22
    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lia/a$b;

    .line 37
    .line 38
    :try_start_0
    iget-object v2, v1, Lia/a$b;->a:Lia/a$a;

    .line 39
    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    invoke-interface {v2}, Lia/a$a;->onConnectionFailed()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    :catch_0
    :cond_0
    const/4 v2, 0x0

    .line 46
    iput-object v2, v1, Lia/a$b;->a:Lia/a$a;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    return-void
.end method

.method public static final f(Lia/a$a;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lia/a;->c:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/B;",
            "LJ4/r4;",
            "Landroid/os/Bundle;",
            ")",
            "LZf/q<",
            "LJ4/v4;",
            ">;"
        }
    .end annotation

    .line 1
    const-string p0, "controller"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "args"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 12
    .line 13
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/player/e;->i(LJ4/B;LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final l(LJ4/B;)V
    .locals 1

    .line 1
    const-string p0, "controller"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    sput-boolean p0, Lia/a;->b:Z

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    sput-object p0, Lia/a;->f:LJ4/x;

    .line 11
    .line 12
    sget-object v0, Lia/a;->e:LJ4/D;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-static {v0}, LJ4/B;->o0(LZf/q;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    sput-object p0, Lia/a;->e:LJ4/D;

    .line 20
    .line 21
    sget-object p0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Lcom/apple/android/music/player/e;->l(LJ4/B;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final u(LJ4/B;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    const-string p0, "controller"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "extras"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2}, Landroid/os/BaseBundle;->size()I

    .line 12
    .line 13
    .line 14
    sget-object p0, Lcom/apple/android/music/player/e;->a:Lcom/apple/android/music/player/e;

    .line 15
    .line 16
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/player/e;->u(LJ4/B;Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
