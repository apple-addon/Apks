.class public final LM3/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV3/j$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LM3/b$b;,
        LM3/b$c;,
        LM3/b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LV3/j$a<",
        "LV3/k<",
        "LM3/g;",
        ">;>;"
    }
.end annotation


# static fields
.field public static final V:LF9/g;


# instance fields
.field public H:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LM3/m;",
            ">;"
        }
    .end annotation
.end field

.field public L:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LM3/m;",
            ">;"
        }
    .end annotation
.end field

.field public M:Landroid/net/Uri;

.field public Q:LM3/d;

.field public T:Z

.field public U:J

.field public final a:LL3/c;

.field public final b:LM3/i;

.field public final c:LV3/h;

.field public final d:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Landroid/net/Uri;",
            "LM3/b$c;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "LM3/j;",
            ">;"
        }
    .end annotation
.end field

.field public f:LR3/z$a;

.field public g:LV3/j;

.field public h:Landroid/os/Handler;

.field public j:Landroidx/media3/exoplayer/hls/HlsMediaSource;

.field public k:LM3/f;

.field public l:Lz3/B;

.field public x:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LM3/m;",
            ">;"
        }
    .end annotation
.end field

.field public y:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LM3/m;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LF9/g;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, LF9/g;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, LM3/b;->V:LF9/g;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(LL3/c;LV3/h;LM3/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM3/b;->a:LL3/c;

    .line 5
    .line 6
    iput-object p3, p0, LM3/b;->b:LM3/i;

    .line 7
    .line 8
    iput-object p2, p0, LM3/b;->c:LV3/h;

    .line 9
    .line 10
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LM3/b;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 16
    .line 17
    new-instance p1, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 23
    .line 24
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    iput-wide p1, p0, LM3/b;->U:J

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LM3/m;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LM3/m;

    .line 13
    .line 14
    new-instance v2, LM3/b$c;

    .line 15
    .line 16
    invoke-direct {v2, p0, v1}, LM3/b$c;-><init>(LM3/b;LM3/m;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, v1, LM3/m;->b:Ljava/util/HashMap;

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, LUf/L;->y(Ljava/util/Collection;)LUf/L;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v1}, LUf/C;->r()LUf/z0;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Landroid/net/Uri;

    .line 44
    .line 45
    iget-object v4, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-virtual {v4, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    return-void
.end method

.method public final b(Landroid/net/Uri;)V
    .locals 1

    .line 1
    iget-object p0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM3/b$c;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LM3/b$c;->b:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, LM3/b$b;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    iput-boolean p1, p0, LM3/b$b;->x:Z

    .line 31
    .line 32
    :cond_0
    return-void
.end method

.method public final c(LV3/j$d;JJZ)V
    .locals 11

    .line 1
    check-cast p1, LV3/k;

    .line 2
    .line 3
    new-instance v0, LR3/q;

    .line 4
    .line 5
    iget-wide v1, p1, LV3/k;->a:J

    .line 6
    .line 7
    iget-object v1, p1, LV3/k;->d:LF3/A;

    .line 8
    .line 9
    iget-object v2, v1, LF3/A;->c:Landroid/net/Uri;

    .line 10
    .line 11
    iget-object v3, v1, LF3/A;->d:Ljava/util/Map;

    .line 12
    .line 13
    iget-wide v8, v1, LF3/A;->b:J

    .line 14
    .line 15
    iget-object v1, p1, LV3/k;->b:LF3/n;

    .line 16
    .line 17
    move-wide v4, p2

    .line 18
    move-wide v6, p4

    .line 19
    invoke-direct/range {v0 .. v9}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, LM3/b;->c:LV3/h;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, LM3/b;->f:LR3/z$a;

    .line 28
    .line 29
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    const/4 v2, 0x4

    .line 40
    const/4 v3, -0x1

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    const/4 v6, 0x0

    .line 44
    move-object v1, v0

    .line 45
    move-object v0, p0

    .line 46
    invoke-virtual/range {v0 .. v10}, LR3/z$a;->b(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 47
    .line 48
    .line 49
    return-void
.end method

.method public final d(Landroid/net/Uri;J)Z
    .locals 0

    .line 1
    iget-object p0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM3/b$c;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-static {p0, p1, p2, p3}, LM3/b$c;->c(LM3/b$c;Landroid/net/Uri;J)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return p0
.end method

.method public final e(LV3/j$d;JJI)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, LV3/k;

    .line 4
    .line 5
    if-nez p6, :cond_0

    .line 6
    .line 7
    new-instance v1, LR3/q;

    .line 8
    .line 9
    iget-wide v2, v0, LV3/k;->a:J

    .line 10
    .line 11
    iget-object v2, v0, LV3/k;->b:LF3/n;

    .line 12
    .line 13
    move-wide/from16 v7, p2

    .line 14
    .line 15
    invoke-direct {v1, v2, v7, v8}, LR3/q;-><init>(LF3/n;J)V

    .line 16
    .line 17
    .line 18
    move-object v5, v1

    .line 19
    :goto_0
    move-object/from16 v1, p0

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_0
    move-wide/from16 v7, p2

    .line 23
    .line 24
    new-instance v3, LR3/q;

    .line 25
    .line 26
    iget-wide v1, v0, LV3/k;->a:J

    .line 27
    .line 28
    iget-object v1, v0, LV3/k;->d:LF3/A;

    .line 29
    .line 30
    iget-object v5, v1, LF3/A;->c:Landroid/net/Uri;

    .line 31
    .line 32
    iget-object v6, v1, LF3/A;->d:Ljava/util/Map;

    .line 33
    .line 34
    iget-wide v11, v1, LF3/A;->b:J

    .line 35
    .line 36
    iget-object v4, v0, LV3/k;->b:LF3/n;

    .line 37
    .line 38
    move-wide/from16 v9, p4

    .line 39
    .line 40
    invoke-direct/range {v3 .. v12}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 41
    .line 42
    .line 43
    move-object v5, v3

    .line 44
    goto :goto_0

    .line 45
    :goto_1
    iget-object v4, v1, LM3/b;->f:LR3/z$a;

    .line 46
    .line 47
    iget v6, v0, LV3/k;->c:I

    .line 48
    .line 49
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    const/4 v7, -0x1

    .line 60
    const/4 v8, 0x0

    .line 61
    const/4 v9, 0x0

    .line 62
    const/4 v10, 0x0

    .line 63
    move/from16 v15, p6

    .line 64
    .line 65
    invoke-virtual/range {v4 .. v15}, LR3/z$a;->e(LR3/q;IILz3/r;ILjava/lang/Object;JJI)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final f(LV3/j$d;JJ)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    check-cast v0, LV3/k;

    .line 6
    .line 7
    iget-object v2, v0, LV3/k;->f:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v2, LM3/g;

    .line 10
    .line 11
    instance-of v3, v2, LM3/d;

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    iget-object v4, v2, LM3/g;->a:Ljava/lang/String;

    .line 16
    .line 17
    sget-object v5, LM3/f;->p:LM3/f;

    .line 18
    .line 19
    invoke-static {v4}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    new-instance v4, Lz3/r$a;

    .line 24
    .line 25
    invoke-direct {v4}, Lz3/r$a;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v5, "0"

    .line 29
    .line 30
    iput-object v5, v4, Lz3/r$a;->a:Ljava/lang/String;

    .line 31
    .line 32
    const-string v5, "application/x-mpegURL"

    .line 33
    .line 34
    invoke-static {v5}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    iput-object v5, v4, Lz3/r$a;->m:Ljava/lang/String;

    .line 39
    .line 40
    new-instance v8, Lz3/r;

    .line 41
    .line 42
    invoke-direct {v8, v4}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 43
    .line 44
    .line 45
    new-instance v6, LM3/f$c;

    .line 46
    .line 47
    const/4 v14, 0x0

    .line 48
    const/4 v15, 0x0

    .line 49
    const/4 v9, 0x0

    .line 50
    const/4 v10, 0x0

    .line 51
    const/4 v11, 0x0

    .line 52
    const/4 v12, 0x0

    .line 53
    const/4 v13, 0x0

    .line 54
    invoke-direct/range {v6 .. v15}, LM3/f$c;-><init>(Landroid/net/Uri;Lz3/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {v6}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    new-instance v5, LM3/f;

    .line 62
    .line 63
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 64
    .line 65
    sget-object v6, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 66
    .line 67
    const/4 v6, 0x0

    .line 68
    invoke-direct {v5, v4, v6}, LM3/f;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_0
    move-object v5, v2

    .line 73
    check-cast v5, LM3/f;

    .line 74
    .line 75
    :goto_0
    iput-object v5, v1, LM3/b;->k:LM3/f;

    .line 76
    .line 77
    :try_start_0
    iget-object v4, v5, LM3/f;->e:Ljava/util/List;

    .line 78
    .line 79
    invoke-static {v4}, LM3/m;->b(Ljava/util/List;)LUf/E;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    iput-object v4, v1, LM3/b;->x:LUf/E;

    .line 84
    .line 85
    iget-object v4, v5, LM3/f;->f:Ljava/util/List;

    .line 86
    .line 87
    invoke-static {v4}, LM3/m;->a(Ljava/util/List;)LUf/E;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    iput-object v4, v1, LM3/b;->y:LUf/E;

    .line 92
    .line 93
    iget-object v4, v5, LM3/f;->g:Ljava/util/List;

    .line 94
    .line 95
    invoke-static {v4}, LM3/m;->a(Ljava/util/List;)LUf/E;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    iput-object v4, v1, LM3/b;->H:LUf/E;

    .line 100
    .line 101
    iget-object v4, v5, LM3/f;->h:Ljava/util/List;

    .line 102
    .line 103
    invoke-static {v4}, LM3/m;->a(Ljava/util/List;)LUf/E;

    .line 104
    .line 105
    .line 106
    move-result-object v4

    .line 107
    iput-object v4, v1, LM3/b;->L:LUf/E;
    :try_end_0
    .catch Lz3/B; {:try_start_0 .. :try_end_0} :catch_0

    .line 108
    .line 109
    iget-object v4, v1, LM3/b;->x:LUf/E;

    .line 110
    .line 111
    const/4 v5, 0x0

    .line 112
    invoke-interface {v4, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    check-cast v4, LM3/m;

    .line 117
    .line 118
    move v6, v5

    .line 119
    :goto_1
    iget-object v7, v1, LM3/b;->x:LUf/E;

    .line 120
    .line 121
    invoke-virtual {v7}, Ljava/util/AbstractCollection;->size()I

    .line 122
    .line 123
    .line 124
    move-result v7

    .line 125
    if-ge v6, v7, :cond_2

    .line 126
    .line 127
    iget-object v7, v1, LM3/b;->x:LUf/E;

    .line 128
    .line 129
    invoke-interface {v7, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v7

    .line 133
    check-cast v7, LM3/m;

    .line 134
    .line 135
    iget-object v8, v7, LM3/m;->a:LM3/m$a;

    .line 136
    .line 137
    iget-object v8, v8, LM3/m$a;->a:Lz3/r;

    .line 138
    .line 139
    iget v8, v8, Lz3/r;->f:I

    .line 140
    .line 141
    and-int/lit16 v8, v8, 0x4000

    .line 142
    .line 143
    if-nez v8, :cond_1

    .line 144
    .line 145
    move-object v4, v7

    .line 146
    goto :goto_2

    .line 147
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_2
    :goto_2
    invoke-virtual {v4}, LM3/m;->c()Landroid/net/Uri;

    .line 151
    .line 152
    .line 153
    move-result-object v4

    .line 154
    iput-object v4, v1, LM3/b;->M:Landroid/net/Uri;

    .line 155
    .line 156
    iget-object v4, v1, LM3/b;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 157
    .line 158
    new-instance v6, LM3/b$a;

    .line 159
    .line 160
    invoke-direct {v6, v1}, LM3/b$a;-><init>(LM3/b;)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {v4, v6}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    iget-object v4, v1, LM3/b;->x:LUf/E;

    .line 167
    .line 168
    invoke-virtual {v1, v4}, LM3/b;->a(Ljava/util/List;)V

    .line 169
    .line 170
    .line 171
    iget-object v4, v1, LM3/b;->y:LUf/E;

    .line 172
    .line 173
    invoke-virtual {v1, v4}, LM3/b;->a(Ljava/util/List;)V

    .line 174
    .line 175
    .line 176
    iget-object v4, v1, LM3/b;->H:LUf/E;

    .line 177
    .line 178
    invoke-virtual {v1, v4}, LM3/b;->a(Ljava/util/List;)V

    .line 179
    .line 180
    .line 181
    iget-object v4, v1, LM3/b;->L:LUf/E;

    .line 182
    .line 183
    invoke-virtual {v1, v4}, LM3/b;->a(Ljava/util/List;)V

    .line 184
    .line 185
    .line 186
    new-instance v6, LR3/q;

    .line 187
    .line 188
    iget-object v7, v0, LV3/k;->b:LF3/n;

    .line 189
    .line 190
    iget-object v4, v0, LV3/k;->d:LF3/A;

    .line 191
    .line 192
    iget-object v8, v4, LF3/A;->c:Landroid/net/Uri;

    .line 193
    .line 194
    iget-object v9, v4, LF3/A;->d:Ljava/util/Map;

    .line 195
    .line 196
    iget-wide v14, v4, LF3/A;->b:J

    .line 197
    .line 198
    move-wide/from16 v10, p2

    .line 199
    .line 200
    move-wide/from16 v12, p4

    .line 201
    .line 202
    invoke-direct/range {v6 .. v15}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 203
    .line 204
    .line 205
    iget-object v4, v1, LM3/b;->d:Ljava/util/HashMap;

    .line 206
    .line 207
    iget-object v7, v1, LM3/b;->M:Landroid/net/Uri;

    .line 208
    .line 209
    invoke-virtual {v4, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v4

    .line 213
    check-cast v4, LM3/b$c;

    .line 214
    .line 215
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 216
    .line 217
    .line 218
    if-eqz v3, :cond_3

    .line 219
    .line 220
    iget-object v0, v0, LV3/k;->d:LF3/A;

    .line 221
    .line 222
    iget-object v0, v0, LF3/A;->c:Landroid/net/Uri;

    .line 223
    .line 224
    check-cast v2, LM3/d;

    .line 225
    .line 226
    iget-object v3, v4, LM3/b$c;->b:Ljava/util/HashMap;

    .line 227
    .line 228
    invoke-virtual {v3, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    invoke-static {v4}, LF3/m;->y(Z)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v3, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    check-cast v0, LM3/b$b;

    .line 240
    .line 241
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v2, v6}, LM3/b$b;->g(LM3/d;LR3/q;)V

    .line 245
    .line 246
    .line 247
    goto :goto_3

    .line 248
    :cond_3
    iget-object v0, v1, LM3/b;->M:Landroid/net/Uri;

    .line 249
    .line 250
    invoke-static {v4, v0, v5}, LM3/b$c;->b(LM3/b$c;Landroid/net/Uri;Z)V

    .line 251
    .line 252
    .line 253
    :goto_3
    iget-object v0, v1, LM3/b;->c:LV3/h;

    .line 254
    .line 255
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 256
    .line 257
    .line 258
    move-object v7, v6

    .line 259
    iget-object v6, v1, LM3/b;->f:LR3/z$a;

    .line 260
    .line 261
    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    const-wide v15, -0x7fffffffffffffffL    # -4.9E-324

    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    const/4 v8, 0x4

    .line 272
    const/4 v9, -0x1

    .line 273
    const/4 v10, 0x0

    .line 274
    const/4 v11, 0x0

    .line 275
    const/4 v12, 0x0

    .line 276
    invoke-virtual/range {v6 .. v16}, LR3/z$a;->c(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 277
    .line 278
    .line 279
    return-void

    .line 280
    :catch_0
    move-exception v0

    .line 281
    iput-object v0, v1, LM3/b;->l:Lz3/B;

    .line 282
    .line 283
    return-void
.end method

.method public final g(Landroid/net/Uri;Z)LM3/d;
    .locals 2

    .line 1
    iget-object v0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, LM3/b$c;

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-static {v1, p1}, LM3/b$c;->a(LM3/b$c;Landroid/net/Uri;)LM3/d;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, p1}, LM3/b;->o(Landroid/net/Uri;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, LM3/b$c;

    .line 29
    .line 30
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    iget-object p2, p0, LM3/b$c;->b:Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, LM3/b$b;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    iget-boolean v0, v0, LM3/b$b;->x:Z

    .line 52
    .line 53
    if-eqz v0, :cond_1

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    check-cast p2, LM3/b$b;

    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    const/4 v0, 0x1

    .line 73
    iput-boolean v0, p2, LM3/b$b;->x:Z

    .line 74
    .line 75
    invoke-static {p0, p1}, LM3/b$c;->a(LM3/b$c;Landroid/net/Uri;)LM3/d;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    if-eqz p2, :cond_2

    .line 80
    .line 81
    iget-boolean p2, p2, LM3/d;->o:Z

    .line 82
    .line 83
    if-nez p2, :cond_2

    .line 84
    .line 85
    invoke-static {p0, p1, v0}, LM3/b$c;->b(LM3/b$c;Landroid/net/Uri;Z)V

    .line 86
    .line 87
    .line 88
    :cond_2
    :goto_0
    return-object v1
.end method

.method public final h(Landroid/net/Uri;)LM3/m;
    .locals 0

    .line 1
    iget-object p0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM3/b$c;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, LM3/b$c;->a:LM3/m;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method

.method public final i(I)LUf/E;
    .locals 1

    .line 1
    if-eqz p1, :cond_3

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p1, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object p0, p0, LM3/b;->L:LUf/E;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    iget-object p0, p0, LM3/b;->H:LUf/E;

    .line 18
    .line 19
    return-object p0

    .line 20
    :cond_2
    iget-object p0, p0, LM3/b;->y:LUf/E;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_3
    iget-object p0, p0, LM3/b;->x:LUf/E;

    .line 24
    .line 25
    return-object p0
.end method

.method public final j(LV3/j$d;JJLjava/io/IOException;I)LV3/j$b;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LV3/k;

    .line 6
    .line 7
    new-instance v2, LR3/q;

    .line 8
    .line 9
    iget-wide v3, v1, LV3/k;->a:J

    .line 10
    .line 11
    iget-object v3, v1, LV3/k;->d:LF3/A;

    .line 12
    .line 13
    iget-object v4, v3, LF3/A;->c:Landroid/net/Uri;

    .line 14
    .line 15
    iget-object v5, v3, LF3/A;->d:Ljava/util/Map;

    .line 16
    .line 17
    iget-wide v10, v3, LF3/A;->b:J

    .line 18
    .line 19
    iget-object v3, v1, LV3/k;->b:LF3/n;

    .line 20
    .line 21
    move-wide/from16 v6, p2

    .line 22
    .line 23
    move-wide/from16 v8, p4

    .line 24
    .line 25
    invoke-direct/range {v2 .. v11}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 26
    .line 27
    .line 28
    iget-object v3, v0, LM3/b;->c:LV3/h;

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    move-object/from16 v3, p6

    .line 34
    .line 35
    :goto_0
    const/4 v4, 0x1

    .line 36
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    if-eqz v3, :cond_2

    .line 42
    .line 43
    instance-of v7, v3, Lz3/B;

    .line 44
    .line 45
    if-nez v7, :cond_1

    .line 46
    .line 47
    instance-of v7, v3, Ljava/io/FileNotFoundException;

    .line 48
    .line 49
    if-nez v7, :cond_1

    .line 50
    .line 51
    instance-of v7, v3, LF3/t;

    .line 52
    .line 53
    if-nez v7, :cond_1

    .line 54
    .line 55
    instance-of v7, v3, LV3/j$g;

    .line 56
    .line 57
    if-nez v7, :cond_1

    .line 58
    .line 59
    instance-of v7, v3, LF3/k;

    .line 60
    .line 61
    if-eqz v7, :cond_0

    .line 62
    .line 63
    move-object v7, v3

    .line 64
    check-cast v7, LF3/k;

    .line 65
    .line 66
    iget v7, v7, LF3/k;->a:I

    .line 67
    .line 68
    const/16 v8, 0x7d8

    .line 69
    .line 70
    if-ne v7, v8, :cond_0

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    invoke-virtual {v3}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    goto :goto_0

    .line 78
    :cond_1
    :goto_1
    move-wide v7, v5

    .line 79
    goto :goto_2

    .line 80
    :cond_2
    add-int/lit8 v3, p7, -0x1

    .line 81
    .line 82
    mul-int/lit16 v3, v3, 0x3e8

    .line 83
    .line 84
    const/16 v7, 0x1388

    .line 85
    .line 86
    invoke-static {v3, v7}, Ljava/lang/Math;->min(II)I

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    int-to-long v7, v3

    .line 91
    :goto_2
    cmp-long v3, v7, v5

    .line 92
    .line 93
    const/4 v15, 0x0

    .line 94
    if-nez v3, :cond_3

    .line 95
    .line 96
    move v14, v4

    .line 97
    goto :goto_3

    .line 98
    :cond_3
    move v14, v15

    .line 99
    :goto_3
    iget-object v0, v0, LM3/b;->f:LR3/z$a;

    .line 100
    .line 101
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    iget v4, v1, LV3/k;->c:I

    .line 112
    .line 113
    const/4 v5, -0x1

    .line 114
    const/4 v6, 0x0

    .line 115
    move-wide/from16 v16, v7

    .line 116
    .line 117
    const/4 v7, 0x0

    .line 118
    const/4 v8, 0x0

    .line 119
    move-object/from16 v13, p6

    .line 120
    .line 121
    move-object v3, v2

    .line 122
    move-object v2, v0

    .line 123
    move-wide/from16 v0, v16

    .line 124
    .line 125
    invoke-virtual/range {v2 .. v14}, LR3/z$a;->d(LR3/q;IILz3/r;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 126
    .line 127
    .line 128
    if-eqz v14, :cond_4

    .line 129
    .line 130
    sget-object v0, LV3/j;->f:LV3/j$b;

    .line 131
    .line 132
    return-object v0

    .line 133
    :cond_4
    new-instance v2, LV3/j$b;

    .line 134
    .line 135
    invoke-direct {v2, v15, v0, v1}, LV3/j$b;-><init>(IJ)V

    .line 136
    .line 137
    .line 138
    return-object v2
.end method

.method public final k(Landroid/net/Uri;)Landroid/net/Uri;
    .locals 2

    .line 1
    iget-object p0, p0, LM3/b;->Q:LM3/d;

    .line 2
    .line 3
    if-eqz p0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LM3/d;->v:LM3/d$g;

    .line 6
    .line 7
    iget-boolean v0, v0, LM3/d$g;->e:Z

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, LM3/d;->t:LUf/G;

    .line 12
    .line 13
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LM3/d$d;

    .line 18
    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    iget-wide v0, p0, LM3/d$d;->b:J

    .line 26
    .line 27
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v1, "_HLS_msn"

    .line 32
    .line 33
    invoke-virtual {p1, v1, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 34
    .line 35
    .line 36
    const/4 v0, -0x1

    .line 37
    iget p0, p0, LM3/d$d;->c:I

    .line 38
    .line 39
    if-eq p0, v0, :cond_0

    .line 40
    .line 41
    const-string v0, "_HLS_part"

    .line 42
    .line 43
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {p1, v0, p0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 48
    .line 49
    .line 50
    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_1
    return-object p1
.end method

.method public final l(LM3/m;J)Z
    .locals 4

    .line 1
    iget-object p0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p1}, LM3/m;->c()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, LM3/b$c;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    if-eqz p0, :cond_2

    .line 15
    .line 16
    iget-object p0, p0, LM3/b$c;->b:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    const/4 v0, 0x1

    .line 27
    move v1, v0

    .line 28
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, LM3/b$b;

    .line 39
    .line 40
    iget-wide v2, v2, LM3/b$b;->j:J

    .line 41
    .line 42
    cmp-long v2, p2, v2

    .line 43
    .line 44
    if-gtz v2, :cond_0

    .line 45
    .line 46
    move v2, v0

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    move v2, p1

    .line 49
    :goto_1
    and-int/2addr v1, v2

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return v1

    .line 52
    :cond_2
    return p1
.end method

.method public final m(Landroid/net/Uri;J)Z
    .locals 2

    .line 1
    iget-object p0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM3/b$c;

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    iget-object p0, p0, LM3/b$c;->b:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, LM3/b$b;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-wide p0, p0, LM3/b$b;->j:J

    .line 31
    .line 32
    cmp-long p0, p2, p0

    .line 33
    .line 34
    if-gtz p0, :cond_0

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_0
    return v0
.end method

.method public final n(Landroid/net/Uri;)Z
    .locals 6

    .line 1
    iget-object p0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM3/b$c;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, LM3/b$c;->b:Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, LM3/b$b;

    .line 26
    .line 27
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, LM3/b$b;->e:LM3/d;

    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    iget-object p1, p0, LM3/b$b;->e:LM3/d;

    .line 40
    .line 41
    iget-wide v2, p1, LM3/d;->u:J

    .line 42
    .line 43
    invoke-static {v2, v3}, LC3/d0;->e0(J)J

    .line 44
    .line 45
    .line 46
    move-result-wide v2

    .line 47
    const-wide/16 v4, 0x7530

    .line 48
    .line 49
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 50
    .line 51
    .line 52
    move-result-wide v2

    .line 53
    iget-object p1, p0, LM3/b$b;->e:LM3/d;

    .line 54
    .line 55
    iget-boolean v4, p1, LM3/d;->o:Z

    .line 56
    .line 57
    const/4 v5, 0x1

    .line 58
    if-nez v4, :cond_3

    .line 59
    .line 60
    const/4 v4, 0x2

    .line 61
    iget p1, p1, LM3/d;->d:I

    .line 62
    .line 63
    if-eq p1, v4, :cond_3

    .line 64
    .line 65
    if-eq p1, v5, :cond_3

    .line 66
    .line 67
    iget-wide p0, p0, LM3/b$b;->f:J

    .line 68
    .line 69
    add-long/2addr p0, v2

    .line 70
    cmp-long p0, p0, v0

    .line 71
    .line 72
    if-lez p0, :cond_2

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 76
    return p0

    .line 77
    :cond_3
    :goto_1
    return v5
.end method

.method public final o(Landroid/net/Uri;)V
    .locals 3

    .line 1
    iget-object v0, p0, LM3/b;->M:Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 8
    .line 9
    iget-object v0, p0, LM3/b;->k:LM3/f;

    .line 10
    .line 11
    iget-object v0, v0, LM3/f;->e:Ljava/util/List;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-ge v1, v2, :cond_3

    .line 19
    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, LM3/f$c;

    .line 25
    .line 26
    iget-object v2, v2, LM3/f$c;->a:Landroid/net/Uri;

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, LM3/b;->Q:LM3/d;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    iget-boolean v0, v0, LM3/d;->o:Z

    .line 39
    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    iput-object p1, p0, LM3/b;->M:Landroid/net/Uri;

    .line 44
    .line 45
    iget-object v0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 46
    .line 47
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, LM3/b$c;

    .line 52
    .line 53
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {v0, p1}, LM3/b$c;->a(LM3/b$c;Landroid/net/Uri;)LM3/d;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    if-eqz v1, :cond_1

    .line 61
    .line 62
    iget-boolean v2, v1, LM3/d;->o:Z

    .line 63
    .line 64
    if-eqz v2, :cond_1

    .line 65
    .line 66
    iput-object v1, p0, LM3/b;->Q:LM3/d;

    .line 67
    .line 68
    iget-object p0, p0, LM3/b;->j:Landroidx/media3/exoplayer/hls/HlsMediaSource;

    .line 69
    .line 70
    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/hls/HlsMediaSource;->v(LM3/d;)V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :cond_1
    invoke-virtual {p0, p1}, LM3/b;->k(Landroid/net/Uri;)Landroid/net/Uri;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    iget-object v0, v0, LM3/b$c;->b:Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    invoke-static {v1}, LF3/m;->y(Z)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, LM3/b$b;

    .line 92
    .line 93
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p1, p0}, LM3/b$b;->d(Landroid/net/Uri;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_3
    :goto_1
    return-void
.end method

.method public final p(Landroid/net/Uri;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM3/b$c;

    .line 8
    .line 9
    if-eqz p0, :cond_4

    .line 10
    .line 11
    iget-object p0, p0, LM3/b$c;->b:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, LM3/b$b;

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LM3/b$b;->c:LV3/j;

    .line 30
    .line 31
    iget-object v0, p1, LV3/j;->c:Ljava/io/IOException;

    .line 32
    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    iget-object p1, p1, LV3/j;->b:LV3/j$c;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    iget-object v0, p1, LV3/j$c;->e:Ljava/io/IOException;

    .line 40
    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget v1, p1, LV3/j$c;->f:I

    .line 44
    .line 45
    iget p1, p1, LV3/j$c;->a:I

    .line 46
    .line 47
    if-gt v1, p1, :cond_0

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_0
    throw v0

    .line 51
    :cond_1
    :goto_0
    iget-object p0, p0, LM3/b$b;->l:Ljava/io/IOException;

    .line 52
    .line 53
    if-nez p0, :cond_2

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_2
    throw p0

    .line 57
    :cond_3
    throw v0

    .line 58
    :cond_4
    :goto_1
    return-void
.end method

.method public final q(Landroid/net/Uri;)V
    .locals 1

    .line 1
    iget-object p0, p0, LM3/b;->d:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LM3/b$c;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-static {p0, p1, v0}, LM3/b$c;->b(LM3/b$c;Landroid/net/Uri;Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
