.class public final LX3/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/V$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX3/k$a;,
        LX3/k$c;,
        LX3/k$d;,
        LX3/k$g;,
        LX3/k$b;,
        LX3/k$e;,
        LX3/k$f;
    }
.end annotation


# static fields
.field public static final u:LX3/b;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LX3/k$f;

.field public final c:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "LX3/k$c;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Z

.field public final e:LX3/e;

.field public final f:LC3/Q;

.field public final g:Ljava/util/concurrent/CopyOnWriteArraySet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArraySet<",
            "LX3/k$d;",
            ">;"
        }
    .end annotation
.end field

.field public final h:J

.field public final i:LX3/p;

.field public j:LC3/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC3/T<",
            "LX3/k$g;",
            ">;"
        }
    .end annotation
.end field

.field public final k:Lz3/r;

.field public l:LC3/t;

.field public m:LX3/n;

.field public n:Landroid/util/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/Pair<",
            "Landroid/view/Surface;",
            "LC3/L;",
            ">;"
        }
    .end annotation
.end field

.field public o:I

.field public p:I

.field public q:J

.field public r:Z

.field public s:I

.field public t:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LX3/b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LX3/k;->u:LX3/b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(LX3/k$a;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, LX3/k$a;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object v0, p0, LX3/k;->a:Landroid/content/Context;

    .line 7
    .line 8
    new-instance v0, LC3/T;

    .line 9
    .line 10
    invoke-direct {v0}, LC3/T;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LX3/k;->j:LC3/T;

    .line 14
    .line 15
    iget-object v0, p1, LX3/k$a;->c:LX3/k$f;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LX3/k;->b:LX3/k$f;

    .line 21
    .line 22
    new-instance v0, Landroid/util/SparseArray;

    .line 23
    .line 24
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v0, p0, LX3/k;->c:Landroid/util/SparseArray;

    .line 28
    .line 29
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 30
    .line 31
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 32
    .line 33
    iget-boolean v0, p1, LX3/k$a;->d:Z

    .line 34
    .line 35
    iput-boolean v0, p0, LX3/k;->d:Z

    .line 36
    .line 37
    iget-object v0, p1, LX3/k$a;->e:LC3/Q;

    .line 38
    .line 39
    iput-object v0, p0, LX3/k;->f:LC3/Q;

    .line 40
    .line 41
    iget-wide v1, p1, LX3/k$a;->g:J

    .line 42
    .line 43
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    cmp-long v5, v1, v3

    .line 49
    .line 50
    if-eqz v5, :cond_0

    .line 51
    .line 52
    neg-long v1, v1

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move-wide v1, v3

    .line 55
    :goto_0
    iput-wide v1, p0, LX3/k;->h:J

    .line 56
    .line 57
    iget-object v1, p1, LX3/k$a;->h:LX3/p;

    .line 58
    .line 59
    iput-object v1, p0, LX3/k;->i:LX3/p;

    .line 60
    .line 61
    new-instance v2, LX3/e;

    .line 62
    .line 63
    iget-object p1, p1, LX3/k$a;->b:LX3/o;

    .line 64
    .line 65
    invoke-direct {v2, p1, v1, v0}, LX3/e;-><init>(LX3/o;LX3/p;LC3/Q;)V

    .line 66
    .line 67
    .line 68
    iput-object v2, p0, LX3/k;->e:LX3/e;

    .line 69
    .line 70
    new-instance p1, Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 71
    .line 72
    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, LX3/k;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    .line 76
    .line 77
    new-instance p1, Lz3/r$a;

    .line 78
    .line 79
    invoke-direct {p1}, Lz3/r$a;-><init>()V

    .line 80
    .line 81
    .line 82
    new-instance v0, Lz3/r;

    .line 83
    .line 84
    invoke-direct {v0, p1}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 85
    .line 86
    .line 87
    iput-object v0, p0, LX3/k;->k:Lz3/r;

    .line 88
    .line 89
    iput-wide v3, p0, LX3/k;->q:J

    .line 90
    .line 91
    const/4 p1, -0x1

    .line 92
    iput p1, p0, LX3/k;->s:I

    .line 93
    .line 94
    const/4 p1, 0x0

    .line 95
    iput p1, p0, LX3/k;->p:I

    .line 96
    .line 97
    return-void
.end method

.method public static a(LX3/k;Z)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget v1, p0, LX3/k;->p:I

    .line 3
    .line 4
    if-ne v1, v0, :cond_3

    .line 5
    .line 6
    iget v1, p0, LX3/k;->o:I

    .line 7
    .line 8
    add-int/2addr v1, v0

    .line 9
    iput v1, p0, LX3/k;->o:I

    .line 10
    .line 11
    iget-object v2, p0, LX3/k;->e:LX3/e;

    .line 12
    .line 13
    invoke-virtual {v2, p1}, LX3/e;->q(Z)V

    .line 14
    .line 15
    .line 16
    :goto_0
    iget-object v1, p0, LX3/k;->j:LC3/T;

    .line 17
    .line 18
    invoke-virtual {v1}, LC3/T;->h()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-le v1, v0, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, LX3/k;->j:LC3/T;

    .line 25
    .line 26
    invoke-virtual {v1}, LC3/T;->e()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    iget-object v1, p0, LX3/k;->j:LC3/T;

    .line 31
    .line 32
    invoke-virtual {v1}, LC3/T;->h()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-ne v1, v0, :cond_1

    .line 37
    .line 38
    iget-object v1, p0, LX3/k;->j:LC3/T;

    .line 39
    .line 40
    invoke-virtual {v1}, LC3/T;->e()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, LX3/k$g;

    .line 45
    .line 46
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    sget-object v3, LUf/E;->b:LUf/E$b;

    .line 50
    .line 51
    sget-object v7, LUf/l0;->e:LUf/l0;

    .line 52
    .line 53
    iget-object v3, p0, LX3/k;->k:Lz3/r;

    .line 54
    .line 55
    iget-wide v4, v1, LX3/k$g;->a:J

    .line 56
    .line 57
    iget v6, v1, LX3/k$g;->b:I

    .line 58
    .line 59
    invoke-virtual/range {v2 .. v7}, LX3/e;->k(Lz3/r;JILjava/util/List;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    iput-wide v1, p0, LX3/k;->q:J

    .line 68
    .line 69
    if-eqz p1, :cond_2

    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    iput-boolean p1, p0, LX3/k;->r:Z

    .line 73
    .line 74
    :cond_2
    iget-object p1, p0, LX3/k;->l:LC3/t;

    .line 75
    .line 76
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    new-instance v1, LI3/y;

    .line 80
    .line 81
    invoke-direct {v1, p0, v0}, LI3/y;-><init>(Ljava/lang/Object;I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {p1, v1}, LC3/t;->post(Ljava/lang/Runnable;)Z

    .line 85
    .line 86
    .line 87
    :cond_3
    return-void
.end method


# virtual methods
.method public final b(Landroid/view/Surface;II)V
    .locals 0

    .line 1
    return-void
.end method
