.class public final LAa/q;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/q$a;,
        LAa/q$c;,
        LAa/q$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U::",
        "Ljava/util/Collection<",
        "-TT;>;>",
        "LAa/a<",
        "TT;TU;>;"
    }
.end annotation


# instance fields
.field public final b:J

.field public final c:J

.field public final d:Ljava/util/concurrent/TimeUnit;

.field public final e:Lja/J;

.field public final f:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "TU;>;"
        }
    .end annotation
.end field

.field public final g:I

.field public final h:Z


# direct methods
.method public constructor <init>(Lja/G;JJLjava/util/concurrent/TimeUnit;Lja/J;Ljava/util/concurrent/Callable;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Ljava/util/concurrent/Callable<",
            "TU;>;IZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LAa/q;->b:J

    .line 5
    .line 6
    iput-wide p4, p0, LAa/q;->c:J

    .line 7
    .line 8
    iput-object p6, p0, LAa/q;->d:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p7, p0, LAa/q;->e:Lja/J;

    .line 11
    .line 12
    iput-object p8, p0, LAa/q;->f:Ljava/util/concurrent/Callable;

    .line 13
    .line 14
    iput p9, p0, LAa/q;->g:I

    .line 15
    .line 16
    iput-boolean p10, p0, LAa/q;->h:Z

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public subscribeActual(Lja/I;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/I<",
            "-TU;>;)V"
        }
    .end annotation

    .line 1
    iget-wide v0, p0, LAa/q;->b:J

    .line 2
    .line 3
    iget-wide v2, p0, LAa/q;->c:J

    .line 4
    .line 5
    cmp-long v4, v0, v2

    .line 6
    .line 7
    if-nez v4, :cond_0

    .line 8
    .line 9
    iget v0, p0, LAa/q;->g:I

    .line 10
    .line 11
    const v1, 0x7fffffff

    .line 12
    .line 13
    .line 14
    if-ne v0, v1, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 17
    .line 18
    new-instance v8, LAa/q$b;

    .line 19
    .line 20
    new-instance v2, LJa/m;

    .line 21
    .line 22
    invoke-direct {v2, p1}, LJa/m;-><init>(Lja/I;)V

    .line 23
    .line 24
    .line 25
    iget-object v3, p0, LAa/q;->f:Ljava/util/concurrent/Callable;

    .line 26
    .line 27
    iget-wide v4, p0, LAa/q;->b:J

    .line 28
    .line 29
    iget-object v6, p0, LAa/q;->d:Ljava/util/concurrent/TimeUnit;

    .line 30
    .line 31
    iget-object v7, p0, LAa/q;->e:Lja/J;

    .line 32
    .line 33
    move-object v1, v8

    .line 34
    invoke-direct/range {v1 .. v7}, LAa/q$b;-><init>(Lja/I;Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {v0, v8}, Lja/G;->subscribe(Lja/I;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object v0, p0, LAa/q;->e:Lja/J;

    .line 42
    .line 43
    invoke-virtual {v0}, Lja/J;->c()Lja/J$c;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    iget-wide v0, p0, LAa/q;->b:J

    .line 48
    .line 49
    iget-wide v2, p0, LAa/q;->c:J

    .line 50
    .line 51
    cmp-long v4, v0, v2

    .line 52
    .line 53
    if-nez v4, :cond_1

    .line 54
    .line 55
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 56
    .line 57
    new-instance v10, LAa/q$a;

    .line 58
    .line 59
    new-instance v2, LJa/m;

    .line 60
    .line 61
    invoke-direct {v2, p1}, LJa/m;-><init>(Lja/I;)V

    .line 62
    .line 63
    .line 64
    iget-object v3, p0, LAa/q;->f:Ljava/util/concurrent/Callable;

    .line 65
    .line 66
    iget-wide v4, p0, LAa/q;->b:J

    .line 67
    .line 68
    iget-object v6, p0, LAa/q;->d:Ljava/util/concurrent/TimeUnit;

    .line 69
    .line 70
    iget v7, p0, LAa/q;->g:I

    .line 71
    .line 72
    iget-boolean v8, p0, LAa/q;->h:Z

    .line 73
    .line 74
    move-object v1, v10

    .line 75
    invoke-direct/range {v1 .. v9}, LAa/q$a;-><init>(Lja/I;Ljava/util/concurrent/Callable;JLjava/util/concurrent/TimeUnit;IZLja/J$c;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0, v10}, Lja/G;->subscribe(Lja/I;)V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :cond_1
    iget-object v0, p0, LAa/a;->a:Lja/G;

    .line 83
    .line 84
    new-instance v10, LAa/q$c;

    .line 85
    .line 86
    new-instance v2, LJa/m;

    .line 87
    .line 88
    invoke-direct {v2, p1}, LJa/m;-><init>(Lja/I;)V

    .line 89
    .line 90
    .line 91
    iget-object v3, p0, LAa/q;->f:Ljava/util/concurrent/Callable;

    .line 92
    .line 93
    iget-wide v4, p0, LAa/q;->b:J

    .line 94
    .line 95
    iget-wide v6, p0, LAa/q;->c:J

    .line 96
    .line 97
    iget-object v8, p0, LAa/q;->d:Ljava/util/concurrent/TimeUnit;

    .line 98
    .line 99
    move-object v1, v10

    .line 100
    invoke-direct/range {v1 .. v9}, LAa/q$c;-><init>(Lja/I;Ljava/util/concurrent/Callable;JJLjava/util/concurrent/TimeUnit;Lja/J$c;)V

    .line 101
    .line 102
    .line 103
    invoke-interface {v0, v10}, Lja/G;->subscribe(Lja/I;)V

    .line 104
    .line 105
    .line 106
    return-void
.end method
