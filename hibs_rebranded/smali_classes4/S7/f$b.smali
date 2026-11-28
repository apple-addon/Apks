.class public LS7/f$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS7/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field public static final A:Ljava/lang/String; = "memoryCache() and memoryCacheSize() calls overlap each other"

.field public static final B:Ljava/lang/String; = "threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls."

.field public static final C:I = 0x3

.field public static final D:I = 0x3

.field public static final E:LT7/g;

.field public static final y:Ljava/lang/String; = "diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other"

.field public static final z:Ljava/lang/String; = "diskCache() and diskCacheFileNameGenerator() calls overlap each other"


# instance fields
.field public a:Landroid/content/Context;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:LZ7/a;

.field public g:Ljava/util/concurrent/Executor;

.field public h:Ljava/util/concurrent/Executor;

.field public i:Z

.field public j:Z

.field public k:I

.field public l:I

.field public m:Z

.field public n:LT7/g;

.field public o:I

.field public p:J

.field public q:I

.field public r:LQ7/c;

.field public s:LM7/a;

.field public t:LP7/a;

.field public u:Lcom/nostra13/universalimageloader/core/download/b;

.field public v:LV7/b;

.field public w:LS7/c;

.field public x:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LT7/g;->a:LT7/g;

    .line 2
    .line 3
    sput-object v0, LS7/f$b;->E:LT7/g;

    .line 4
    .line 5
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, LS7/f$b;->b:I

    .line 6
    .line 7
    iput v0, p0, LS7/f$b;->c:I

    .line 8
    .line 9
    iput v0, p0, LS7/f$b;->d:I

    .line 10
    .line 11
    iput v0, p0, LS7/f$b;->e:I

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-object v1, p0, LS7/f$b;->f:LZ7/a;

    .line 15
    .line 16
    iput-object v1, p0, LS7/f$b;->g:Ljava/util/concurrent/Executor;

    .line 17
    .line 18
    iput-object v1, p0, LS7/f$b;->h:Ljava/util/concurrent/Executor;

    .line 19
    .line 20
    iput-boolean v0, p0, LS7/f$b;->i:Z

    .line 21
    .line 22
    iput-boolean v0, p0, LS7/f$b;->j:Z

    .line 23
    .line 24
    const/4 v2, 0x3

    .line 25
    iput v2, p0, LS7/f$b;->k:I

    .line 26
    .line 27
    iput v2, p0, LS7/f$b;->l:I

    .line 28
    .line 29
    iput-boolean v0, p0, LS7/f$b;->m:Z

    .line 30
    .line 31
    sget-object v2, LS7/f$b;->E:LT7/g;

    .line 32
    .line 33
    iput-object v2, p0, LS7/f$b;->n:LT7/g;

    .line 34
    .line 35
    iput v0, p0, LS7/f$b;->o:I

    .line 36
    .line 37
    const-wide/16 v2, 0x0

    .line 38
    .line 39
    iput-wide v2, p0, LS7/f$b;->p:J

    .line 40
    .line 41
    iput v0, p0, LS7/f$b;->q:I

    .line 42
    .line 43
    iput-object v1, p0, LS7/f$b;->r:LQ7/c;

    .line 44
    .line 45
    iput-object v1, p0, LS7/f$b;->s:LM7/a;

    .line 46
    .line 47
    iput-object v1, p0, LS7/f$b;->t:LP7/a;

    .line 48
    .line 49
    iput-object v1, p0, LS7/f$b;->u:Lcom/nostra13/universalimageloader/core/download/b;

    .line 50
    .line 51
    iput-object v1, p0, LS7/f$b;->w:LS7/c;

    .line 52
    .line 53
    iput-boolean v0, p0, LS7/f$b;->x:Z

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iput-object p1, p0, LS7/f$b;->a:Landroid/content/Context;

    .line 60
    .line 61
    return-void
.end method

.method public static synthetic a(LS7/f$b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LS7/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/f$b;->b:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic c(LS7/f$b;)LT7/g;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->n:LT7/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LS7/f$b;)LM7/a;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->s:LM7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic e(LS7/f$b;)LQ7/c;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->r:LQ7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(LS7/f$b;)LS7/c;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->w:LS7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(LS7/f$b;)Lcom/nostra13/universalimageloader/core/download/b;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->u:Lcom/nostra13/universalimageloader/core/download/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(LS7/f$b;)LV7/b;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->v:LV7/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(LS7/f$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS7/f$b;->i:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic j(LS7/f$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS7/f$b;->j:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic k(LS7/f$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LS7/f$b;->x:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic l(LS7/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/f$b;->c:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic m(LS7/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/f$b;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic n(LS7/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/f$b;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic o(LS7/f$b;)LZ7/a;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->f:LZ7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic p(LS7/f$b;)Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->g:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic q(LS7/f$b;)Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    iget-object p0, p0, LS7/f$b;->h:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic r(LS7/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/f$b;->k:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic s(LS7/f$b;)I
    .locals 0

    .line 1
    iget p0, p0, LS7/f$b;->l:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public A(I)LS7/f$b;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LS7/f$b;->F(I)LS7/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public B(LM7/a;)LS7/f$b;
    .locals 6

    .line 1
    iget-wide v0, p0, LS7/f$b;->p:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    const/4 v4, 0x0

    .line 6
    cmp-long v5, v0, v2

    .line 7
    .line 8
    if-gtz v5, :cond_0

    .line 9
    .line 10
    iget v0, p0, LS7/f$b;->q:I

    .line 11
    .line 12
    if-lez v0, :cond_1

    .line 13
    .line 14
    :cond_0
    const-string v0, "diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other"

    .line 15
    .line 16
    new-array v1, v4, [Ljava/lang/Object;

    .line 17
    .line 18
    invoke-static {v0, v1}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, LS7/f$b;->t:LP7/a;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    const-string v0, "diskCache() and diskCacheFileNameGenerator() calls overlap each other"

    .line 26
    .line 27
    new-array v1, v4, [Ljava/lang/Object;

    .line 28
    .line 29
    invoke-static {v0, v1}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    iput-object p1, p0, LS7/f$b;->s:LM7/a;

    .line 33
    .line 34
    return-object p0
.end method

.method public C(IILZ7/a;)LS7/f$b;
    .locals 0

    .line 1
    iput p1, p0, LS7/f$b;->d:I

    .line 2
    .line 3
    iput p2, p0, LS7/f$b;->e:I

    .line 4
    .line 5
    iput-object p3, p0, LS7/f$b;->f:LZ7/a;

    .line 6
    .line 7
    return-object p0
.end method

.method public D(I)LS7/f$b;
    .locals 2

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LS7/f$b;->s:LM7/a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    new-array v0, v0, [Ljava/lang/Object;

    .line 9
    .line 10
    const-string v1, "diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other"

    .line 11
    .line 12
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iput p1, p0, LS7/f$b;->q:I

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string v0, "maxFileCount must be a positive number"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public E(LP7/a;)LS7/f$b;
    .locals 2

    .line 1
    iget-object v0, p0, LS7/f$b;->s:LM7/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    new-array v0, v0, [Ljava/lang/Object;

    .line 7
    .line 8
    const-string v1, "diskCache() and diskCacheFileNameGenerator() calls overlap each other"

    .line 9
    .line 10
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iput-object p1, p0, LS7/f$b;->t:LP7/a;

    .line 14
    .line 15
    return-object p0
.end method

.method public F(I)LS7/f$b;
    .locals 2

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LS7/f$b;->s:LM7/a;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    new-array v0, v0, [Ljava/lang/Object;

    .line 9
    .line 10
    const-string v1, "diskCache(), diskCacheSize() and diskCacheFileCount calls overlap each other"

    .line 11
    .line 12
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    int-to-long v0, p1

    .line 16
    iput-wide v0, p0, LS7/f$b;->p:J

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 20
    .line 21
    const-string v0, "maxCacheSize must be a positive number"

    .line 22
    .line 23
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    throw p1
.end method

.method public G(LV7/b;)LS7/f$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/f$b;->v:LV7/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public H(Lcom/nostra13/universalimageloader/core/download/b;)LS7/f$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/f$b;->u:Lcom/nostra13/universalimageloader/core/download/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final I()V
    .locals 5

    .line 1
    iget-object v0, p0, LS7/f$b;->g:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iget v0, p0, LS7/f$b;->k:I

    .line 7
    .line 8
    iget v2, p0, LS7/f$b;->l:I

    .line 9
    .line 10
    iget-object v3, p0, LS7/f$b;->n:LT7/g;

    .line 11
    .line 12
    invoke-static {v0, v2, v3}, LS7/a;->c(IILT7/g;)Ljava/util/concurrent/Executor;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, LS7/f$b;->g:Ljava/util/concurrent/Executor;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iput-boolean v1, p0, LS7/f$b;->i:Z

    .line 20
    .line 21
    :goto_0
    iget-object v0, p0, LS7/f$b;->h:Ljava/util/concurrent/Executor;

    .line 22
    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    iget v0, p0, LS7/f$b;->k:I

    .line 26
    .line 27
    iget v1, p0, LS7/f$b;->l:I

    .line 28
    .line 29
    iget-object v2, p0, LS7/f$b;->n:LT7/g;

    .line 30
    .line 31
    invoke-static {v0, v1, v2}, LS7/a;->c(IILT7/g;)Ljava/util/concurrent/Executor;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    iput-object v0, p0, LS7/f$b;->h:Ljava/util/concurrent/Executor;

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iput-boolean v1, p0, LS7/f$b;->j:Z

    .line 39
    .line 40
    :goto_1
    iget-object v0, p0, LS7/f$b;->s:LM7/a;

    .line 41
    .line 42
    if-nez v0, :cond_3

    .line 43
    .line 44
    iget-object v0, p0, LS7/f$b;->t:LP7/a;

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    invoke-static {}, LS7/a;->d()LP7/a;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, LS7/f$b;->t:LP7/a;

    .line 53
    .line 54
    :cond_2
    iget-object v0, p0, LS7/f$b;->a:Landroid/content/Context;

    .line 55
    .line 56
    iget-object v1, p0, LS7/f$b;->t:LP7/a;

    .line 57
    .line 58
    iget-wide v2, p0, LS7/f$b;->p:J

    .line 59
    .line 60
    iget v4, p0, LS7/f$b;->q:I

    .line 61
    .line 62
    invoke-static {v0, v1, v2, v3, v4}, LS7/a;->b(Landroid/content/Context;LP7/a;JI)LM7/a;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iput-object v0, p0, LS7/f$b;->s:LM7/a;

    .line 67
    .line 68
    :cond_3
    iget-object v0, p0, LS7/f$b;->r:LQ7/c;

    .line 69
    .line 70
    if-nez v0, :cond_4

    .line 71
    .line 72
    iget-object v0, p0, LS7/f$b;->a:Landroid/content/Context;

    .line 73
    .line 74
    iget v1, p0, LS7/f$b;->o:I

    .line 75
    .line 76
    invoke-static {v0, v1}, LS7/a;->g(Landroid/content/Context;I)LQ7/c;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iput-object v0, p0, LS7/f$b;->r:LQ7/c;

    .line 81
    .line 82
    :cond_4
    iget-boolean v0, p0, LS7/f$b;->m:Z

    .line 83
    .line 84
    if-eqz v0, :cond_5

    .line 85
    .line 86
    new-instance v0, LR7/b;

    .line 87
    .line 88
    iget-object v1, p0, LS7/f$b;->r:LQ7/c;

    .line 89
    .line 90
    invoke-static {}, La8/e;->a()Ljava/util/Comparator;

    .line 91
    .line 92
    .line 93
    move-result-object v2

    .line 94
    invoke-direct {v0, v1, v2}, LR7/b;-><init>(LQ7/c;Ljava/util/Comparator;)V

    .line 95
    .line 96
    .line 97
    iput-object v0, p0, LS7/f$b;->r:LQ7/c;

    .line 98
    .line 99
    :cond_5
    iget-object v0, p0, LS7/f$b;->u:Lcom/nostra13/universalimageloader/core/download/b;

    .line 100
    .line 101
    if-nez v0, :cond_6

    .line 102
    .line 103
    iget-object v0, p0, LS7/f$b;->a:Landroid/content/Context;

    .line 104
    .line 105
    invoke-static {v0}, LS7/a;->f(Landroid/content/Context;)Lcom/nostra13/universalimageloader/core/download/b;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    iput-object v0, p0, LS7/f$b;->u:Lcom/nostra13/universalimageloader/core/download/b;

    .line 110
    .line 111
    :cond_6
    iget-object v0, p0, LS7/f$b;->v:LV7/b;

    .line 112
    .line 113
    if-nez v0, :cond_7

    .line 114
    .line 115
    iget-boolean v0, p0, LS7/f$b;->x:Z

    .line 116
    .line 117
    invoke-static {v0}, LS7/a;->e(Z)LV7/b;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    iput-object v0, p0, LS7/f$b;->v:LV7/b;

    .line 122
    .line 123
    :cond_7
    iget-object v0, p0, LS7/f$b;->w:LS7/c;

    .line 124
    .line 125
    if-nez v0, :cond_8

    .line 126
    .line 127
    invoke-static {}, LS7/c;->t()LS7/c;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iput-object v0, p0, LS7/f$b;->w:LS7/c;

    .line 132
    .line 133
    :cond_8
    return-void
.end method

.method public J(LQ7/c;)LS7/f$b;
    .locals 2

    .line 1
    iget v0, p0, LS7/f$b;->o:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    new-array v0, v0, [Ljava/lang/Object;

    .line 7
    .line 8
    const-string v1, "memoryCache() and memoryCacheSize() calls overlap each other"

    .line 9
    .line 10
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iput-object p1, p0, LS7/f$b;->r:LQ7/c;

    .line 14
    .line 15
    return-object p0
.end method

.method public K(II)LS7/f$b;
    .locals 0

    .line 1
    iput p1, p0, LS7/f$b;->b:I

    .line 2
    .line 3
    iput p2, p0, LS7/f$b;->c:I

    .line 4
    .line 5
    return-object p0
.end method

.method public L(I)LS7/f$b;
    .locals 2

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, LS7/f$b;->r:LQ7/c;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    new-array v0, v0, [Ljava/lang/Object;

    .line 9
    .line 10
    const-string v1, "memoryCache() and memoryCacheSize() calls overlap each other"

    .line 11
    .line 12
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iput p1, p0, LS7/f$b;->o:I

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    const-string v0, "memoryCacheSize must be a positive number"

    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw p1
.end method

.method public M(I)LS7/f$b;
    .locals 2

    .line 1
    if-lez p1, :cond_1

    .line 2
    .line 3
    const/16 v0, 0x64

    .line 4
    .line 5
    if-ge p1, v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, LS7/f$b;->r:LQ7/c;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    new-array v0, v0, [Ljava/lang/Object;

    .line 13
    .line 14
    const-string v1, "memoryCache() and memoryCacheSize() calls overlap each other"

    .line 15
    .line 16
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/Runtime;->maxMemory()J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    long-to-float v0, v0

    .line 28
    int-to-float p1, p1

    .line 29
    const/high16 v1, 0x42c80000    # 100.0f

    .line 30
    .line 31
    div-float/2addr p1, v1

    .line 32
    mul-float v0, v0, p1

    .line 33
    .line 34
    float-to-int p1, v0

    .line 35
    iput p1, p0, LS7/f$b;->o:I

    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    const-string v0, "availableMemoryPercent must be in range (0 < % < 100)"

    .line 41
    .line 42
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
.end method

.method public N(Ljava/util/concurrent/Executor;)LS7/f$b;
    .locals 2

    .line 1
    iget v0, p0, LS7/f$b;->k:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget v0, p0, LS7/f$b;->l:I

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LS7/f$b;->n:LT7/g;

    .line 11
    .line 12
    sget-object v1, LS7/f$b;->E:LT7/g;

    .line 13
    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    new-array v0, v0, [Ljava/lang/Object;

    .line 18
    .line 19
    const-string v1, "threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls."

    .line 20
    .line 21
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iput-object p1, p0, LS7/f$b;->g:Ljava/util/concurrent/Executor;

    .line 25
    .line 26
    return-object p0
.end method

.method public O(Ljava/util/concurrent/Executor;)LS7/f$b;
    .locals 2

    .line 1
    iget v0, p0, LS7/f$b;->k:I

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget v0, p0, LS7/f$b;->l:I

    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, LS7/f$b;->n:LT7/g;

    .line 11
    .line 12
    sget-object v1, LS7/f$b;->E:LT7/g;

    .line 13
    .line 14
    if-eq v0, v1, :cond_1

    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    new-array v0, v0, [Ljava/lang/Object;

    .line 18
    .line 19
    const-string v1, "threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls."

    .line 20
    .line 21
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_1
    iput-object p1, p0, LS7/f$b;->h:Ljava/util/concurrent/Executor;

    .line 25
    .line 26
    return-object p0
.end method

.method public P(LT7/g;)LS7/f$b;
    .locals 2

    .line 1
    iget-object v0, p0, LS7/f$b;->g:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LS7/f$b;->h:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const-string v1, "threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls."

    .line 13
    .line 14
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iput-object p1, p0, LS7/f$b;->n:LT7/g;

    .line 18
    .line 19
    return-object p0
.end method

.method public Q(I)LS7/f$b;
    .locals 2

    .line 1
    iget-object v0, p0, LS7/f$b;->g:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LS7/f$b;->h:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const-string v1, "threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls."

    .line 13
    .line 14
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iput p1, p0, LS7/f$b;->k:I

    .line 18
    .line 19
    return-object p0
.end method

.method public R(I)LS7/f$b;
    .locals 2

    .line 1
    iget-object v0, p0, LS7/f$b;->g:Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LS7/f$b;->h:Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    new-array v0, v0, [Ljava/lang/Object;

    .line 11
    .line 12
    const-string v1, "threadPoolSize(), threadPriority() and tasksProcessingOrder() calls can overlap taskExecutor() and taskExecutorForCachedImages() calls."

    .line 13
    .line 14
    invoke-static {v1, v0}, La8/d;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_1
    const/4 v0, 0x1

    .line 18
    if-ge p1, v0, :cond_2

    .line 19
    .line 20
    iput v0, p0, LS7/f$b;->l:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    const/16 v0, 0xa

    .line 24
    .line 25
    if-le p1, v0, :cond_3

    .line 26
    .line 27
    iput v0, p0, LS7/f$b;->l:I

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_3
    iput p1, p0, LS7/f$b;->l:I

    .line 31
    .line 32
    :goto_0
    return-object p0
.end method

.method public S()LS7/f$b;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LS7/f$b;->x:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public t()LS7/f;
    .locals 2

    .line 1
    invoke-virtual {p0}, LS7/f$b;->I()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LS7/f;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, LS7/f;-><init>(LS7/f$b;LS7/f$a;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public u(LS7/c;)LS7/f$b;
    .locals 0

    .line 1
    iput-object p1, p0, LS7/f$b;->w:LS7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public v()LS7/f$b;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LS7/f$b;->m:Z

    .line 3
    .line 4
    return-object p0
.end method

.method public w(LM7/a;)LS7/f$b;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LS7/f$b;->B(LM7/a;)LS7/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public x(IILZ7/a;)LS7/f$b;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LS7/f$b;->C(IILZ7/a;)LS7/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public y(I)LS7/f$b;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LS7/f$b;->D(I)LS7/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public z(LP7/a;)LS7/f$b;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, LS7/f$b;->E(LP7/a;)LS7/f$b;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
