.class public final Ly9/k;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljk/y;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v1, Ly9/k;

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
    .locals 6

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/16 v5, 0xff

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v5}, Ly9/k;-><init>(Ljava/lang/String;ZLw9/b;Ljk/c;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZLw9/b;Ljk/c;I)V
    .locals 14

    move/from16 v0, p5

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 2
    const-string v1, "https://amp-api.music.apple.com/"

    goto :goto_0

    :cond_0
    move-object v1, p1

    .line 3
    :goto_0
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v2

    and-int/lit8 v3, v0, 0x4

    if-eqz v3, :cond_1

    const/4 v3, 0x0

    goto :goto_1

    :cond_1
    move/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v0, 0x8

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    move-object v4, v5

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_3

    move-object v6, v5

    goto :goto_3

    :cond_3
    move-object/from16 v6, p4

    :goto_3
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_4

    const-wide/16 v10, 0xa

    goto :goto_4

    :cond_4
    const-wide/16 v10, 0x3c

    :goto_4
    and-int/lit8 v7, v0, 0x40

    const-wide/16 v12, 0x1e

    if-eqz v7, :cond_5

    const-wide/16 v8, 0xa

    goto :goto_5

    :cond_5
    move-wide v8, v12

    :goto_5
    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_6

    const-wide/16 v12, 0xa

    .line 4
    :cond_6
    const-string v0, "executorService"

    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object v1, p0, Ly9/k;->a:Ljava/lang/String;

    .line 7
    new-instance v0, Ljk/y$a;

    invoke-direct {v0}, Ljk/y$a;-><init>()V

    .line 8
    new-instance v1, Ly9/d;

    invoke-direct {v1}, Ly9/d;-><init>()V

    .line 9
    iget-object v2, v0, Ljk/y$a;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    new-instance v1, Ly9/a;

    .line 11
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 12
    iget-object v7, v0, Ljk/y$a;->d:Ljava/util/ArrayList;

    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    new-instance v1, Ly9/c;

    .line 14
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 15
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 16
    new-instance v1, LI/k1;

    sget-object v2, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const/4 v7, 0x5

    invoke-direct {v1, v7, v2}, LI/k1;-><init>(ILjava/util/concurrent/TimeUnit;)V

    .line 17
    iput-object v1, v0, Ljk/y$a;->b:LI/k1;

    if-nez v4, :cond_7

    .line 18
    new-instance v4, Lw9/b;

    .line 19
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 20
    :cond_7
    iput-object v4, v0, Ljk/y$a;->j:Ljk/m;

    .line 21
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v10, v11, v1}, Ljk/y$a;->a(JLjava/util/concurrent/TimeUnit;)V

    .line 22
    invoke-virtual {v0, v8, v9, v1}, Ljk/y$a;->b(JLjava/util/concurrent/TimeUnit;)V

    .line 23
    invoke-virtual {v0, v12, v13, v1}, Ljk/y$a;->c(JLjava/util/concurrent/TimeUnit;)V

    if-eqz v6, :cond_8

    .line 24
    iput-object v6, v0, Ljk/y$a;->k:Ljk/c;

    :cond_8
    if-eqz v3, :cond_a

    .line 25
    invoke-static {}, LH1/n;->e()LPb/f;

    invoke-static {}, LPb/f;->a()Z

    move-result v1

    if-eqz v1, :cond_a

    .line 26
    new-instance v1, Ljava/net/Proxy;

    sget-object v2, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    new-instance v3, Ljava/net/InetSocketAddress;

    const-string v4, "10.0.2.2"

    const/16 v6, 0x22b8

    invoke-direct {v3, v4, v6}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    invoke-direct {v1, v2, v3}, Ljava/net/Proxy;-><init>(Ljava/net/Proxy$Type;Ljava/net/SocketAddress;)V

    .line 27
    iget-object v2, v0, Ljk/y$a;->m:Ljava/net/Proxy;

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    .line 28
    iput-object v5, v0, Ljk/y$a;->C:LV0/m0;

    .line 29
    :cond_9
    iput-object v1, v0, Ljk/y$a;->m:Ljava/net/Proxy;

    .line 30
    :cond_a
    new-instance v1, Ljk/y;

    invoke-direct {v1, v0}, Ljk/y;-><init>(Ljk/y$a;)V

    .line 31
    iput-object v1, p0, Ly9/k;->b:Ljk/y;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;ZLjava/util/LinkedHashMap;Ljava/util/Map;Ljk/C;Lgi/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, LNj/l;

    .line 2
    .line 3
    invoke-static {p7}, Lcom/apple/android/music/library3/W;->c(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    .line 6
    move-result-object p7

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-direct {v0, v1, p7}, LNj/l;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, LNj/l;->s()V

    .line 12
    .line 13
    .line 14
    if-eqz p3, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    new-instance p3, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object p7, p0, Ly9/k;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {p3, p7, p1}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    :goto_0
    const-string p3, "<this>"

    .line 29
    .line 30
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/4 p3, 0x0

    .line 34
    :try_start_0
    new-instance p7, Ljk/u$a;

    .line 35
    .line 36
    invoke-direct {p7}, Ljk/u$a;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p7, p3, p1}, Ljk/u$a;->d(Ljk/u;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p7}, Ljk/u$a;->b()Ljk/u;

    .line 43
    .line 44
    .line 45
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    goto :goto_1

    .line 47
    :catch_0
    move-object p1, p3

    .line 48
    :goto_1
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p1}, Ljk/u;->f()Ljk/u$a;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    :cond_1
    if-eqz p5, :cond_3

    .line 55
    .line 56
    invoke-interface {p5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    :cond_2
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    .line 66
    .line 67
    move-result p5

    .line 68
    if-eqz p5, :cond_3

    .line 69
    .line 70
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p5

    .line 74
    check-cast p5, Ljava/util/Map$Entry;

    .line 75
    .line 76
    invoke-interface {p5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p7

    .line 80
    check-cast p7, Ljava/lang/String;

    .line 81
    .line 82
    invoke-interface {p5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p5

    .line 86
    check-cast p5, Ljava/lang/String;

    .line 87
    .line 88
    if-eqz p3, :cond_2

    .line 89
    .line 90
    invoke-virtual {p3, p7, p5}, Ljk/u$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_3
    if-eqz p3, :cond_5

    .line 95
    .line 96
    invoke-virtual {p3}, Ljk/u$a;->b()Ljk/u;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    new-instance p3, Ljk/A$a;

    .line 101
    .line 102
    invoke-direct {p3}, Ljk/A$a;-><init>()V

    .line 103
    .line 104
    .line 105
    iput-object p1, p3, Ljk/A$a;->a:Ljk/u;

    .line 106
    .line 107
    invoke-virtual {p3, p2, p6}, Ljk/A$a;->f(Ljava/lang/String;Ljk/C;)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p4}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 119
    .line 120
    .line 121
    move-result p2

    .line 122
    if-eqz p2, :cond_4

    .line 123
    .line 124
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p2

    .line 128
    check-cast p2, Ljava/util/Map$Entry;

    .line 129
    .line 130
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p4

    .line 134
    check-cast p4, Ljava/lang/String;

    .line 135
    .line 136
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p2

    .line 140
    check-cast p2, Ljava/lang/String;

    .line 141
    .line 142
    invoke-virtual {p3, p4, p2}, Ljk/A$a;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    goto :goto_3

    .line 146
    :cond_4
    invoke-virtual {p3}, Ljk/A$a;->b()Ljk/A;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    iget-object p0, p0, Ly9/k;->b:Ljk/y;

    .line 151
    .line 152
    invoke-virtual {p0, p1}, Ljk/y;->a(Ljk/A;)Lnk/e;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    new-instance p1, LVi/K;

    .line 157
    .line 158
    const/4 p2, 0x2

    .line 159
    invoke-direct {p1, p0, p2}, LVi/K;-><init>(Ljava/lang/Object;I)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {v0, p1}, LNj/l;->u(Loi/l;)V

    .line 163
    .line 164
    .line 165
    new-instance p1, LG5/m;

    .line 166
    .line 167
    invoke-direct {p1, v0}, LG5/m;-><init>(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, p1}, Lnk/e;->z0(Ljk/f;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v0}, LNj/l;->r()Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 178
    .line 179
    return-object p0

    .line 180
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 181
    .line 182
    const-string p1, "Invalid URL"

    .line 183
    .line 184
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    throw p0
.end method
