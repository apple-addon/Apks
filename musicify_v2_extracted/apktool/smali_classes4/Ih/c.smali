.class public final LIh/c;
.super LIh/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/c$a;,
        LIh/c$c;,
        LIh/c$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "LIh/b<",
        "TT;TU;>;"
    }
.end annotation


# instance fields
.field public final c:J

.field public final d:J

.field public final e:Ljava/util/concurrent/TimeUnit;

.field public final f:LOh/b;

.field public final g:LRh/b;

.field public final h:I


# direct methods
.method public constructor <init>(Lzh/c;JJLOh/b;LRh/b;)V
    .locals 1

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    invoke-direct {p0, p1}, LIh/b;-><init>(Lzh/c;)V

    .line 4
    .line 5
    .line 6
    iput-wide p2, p0, LIh/c;->c:J

    .line 7
    .line 8
    iput-wide p4, p0, LIh/c;->d:J

    .line 9
    .line 10
    iput-object v0, p0, LIh/c;->e:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    iput-object p6, p0, LIh/c;->f:LOh/b;

    .line 13
    .line 14
    iput-object p7, p0, LIh/c;->g:LRh/b;

    .line 15
    .line 16
    const p1, 0x7fffffff

    .line 17
    .line 18
    .line 19
    iput p1, p0, LIh/c;->h:I

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-wide v3, v0, LIh/c;->c:J

    .line 6
    .line 7
    iget-wide v5, v0, LIh/c;->d:J

    .line 8
    .line 9
    cmp-long v2, v3, v5

    .line 10
    .line 11
    iget-object v7, v0, LIh/b;->b:Lzh/c;

    .line 12
    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    iget v2, v0, LIh/c;->h:I

    .line 16
    .line 17
    const v5, 0x7fffffff

    .line 18
    .line 19
    .line 20
    if-ne v2, v5, :cond_0

    .line 21
    .line 22
    new-instance v2, LIh/c$b;

    .line 23
    .line 24
    new-instance v5, LYh/a;

    .line 25
    .line 26
    invoke-direct {v5, v1}, LYh/a;-><init>(Lzh/f;)V

    .line 27
    .line 28
    .line 29
    iget-object v6, v0, LIh/c;->f:LOh/b;

    .line 30
    .line 31
    move-object v1, v2

    .line 32
    iget-object v2, v0, LIh/c;->g:LRh/b;

    .line 33
    .line 34
    move-object v8, v1

    .line 35
    move-object v1, v5

    .line 36
    iget-object v5, v0, LIh/c;->e:Ljava/util/concurrent/TimeUnit;

    .line 37
    .line 38
    move-object v0, v8

    .line 39
    invoke-direct/range {v0 .. v6}, LIh/c$b;-><init>(LYh/a;LRh/b;JLjava/util/concurrent/TimeUnit;LOh/b;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v7, v0}, Lzh/c;->g(Lzh/f;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    iget-object v2, v0, LIh/c;->f:LOh/b;

    .line 47
    .line 48
    invoke-virtual {v2}, LOh/b;->b()Lzh/l$b;

    .line 49
    .line 50
    .line 51
    move-result-object v15

    .line 52
    iget-wide v11, v0, LIh/c;->c:J

    .line 53
    .line 54
    iget-wide v13, v0, LIh/c;->d:J

    .line 55
    .line 56
    cmp-long v2, v11, v13

    .line 57
    .line 58
    if-nez v2, :cond_1

    .line 59
    .line 60
    new-instance v8, LIh/c$a;

    .line 61
    .line 62
    new-instance v9, LYh/a;

    .line 63
    .line 64
    invoke-direct {v9, v1}, LYh/a;-><init>(Lzh/f;)V

    .line 65
    .line 66
    .line 67
    iget-object v10, v0, LIh/c;->g:LRh/b;

    .line 68
    .line 69
    iget-object v13, v0, LIh/c;->e:Ljava/util/concurrent/TimeUnit;

    .line 70
    .line 71
    iget v14, v0, LIh/c;->h:I

    .line 72
    .line 73
    invoke-direct/range {v8 .. v15}, LIh/c$a;-><init>(LYh/a;LRh/b;JLjava/util/concurrent/TimeUnit;ILzh/l$b;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v7, v8}, Lzh/c;->g(Lzh/f;)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_1
    new-instance v8, LIh/c$c;

    .line 81
    .line 82
    new-instance v9, LYh/a;

    .line 83
    .line 84
    invoke-direct {v9, v1}, LYh/a;-><init>(Lzh/f;)V

    .line 85
    .line 86
    .line 87
    iget-object v10, v0, LIh/c;->g:LRh/b;

    .line 88
    .line 89
    iget-object v0, v0, LIh/c;->e:Ljava/util/concurrent/TimeUnit;

    .line 90
    .line 91
    move-object/from16 v16, v15

    .line 92
    .line 93
    move-object v15, v0

    .line 94
    invoke-direct/range {v8 .. v16}, LIh/c$c;-><init>(LYh/a;LRh/b;JJLjava/util/concurrent/TimeUnit;Lzh/l$b;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v7, v8}, Lzh/c;->g(Lzh/f;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method
