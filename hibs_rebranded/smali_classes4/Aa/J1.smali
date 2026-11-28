.class public final LAa/J1;
.super LAa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAa/J1$c;,
        LAa/J1$a;,
        LAa/J1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "LAa/a<",
        "TT;",
        "Lja/B<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field public final b:J

.field public final c:J

.field public final d:Ljava/util/concurrent/TimeUnit;

.field public final e:Lja/J;

.field public final f:J

.field public final g:I

.field public final h:Z


# direct methods
.method public constructor <init>(Lja/G;JJLjava/util/concurrent/TimeUnit;Lja/J;JIZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/G<",
            "TT;>;JJ",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "JIZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, LAa/a;-><init>(Lja/G;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, LAa/J1;->b:J

    .line 5
    .line 6
    iput-wide p4, p0, LAa/J1;->c:J

    .line 7
    .line 8
    iput-object p6, p0, LAa/J1;->d:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p7, p0, LAa/J1;->e:Lja/J;

    .line 11
    .line 12
    iput-wide p8, p0, LAa/J1;->f:J

    .line 13
    .line 14
    iput p10, p0, LAa/J1;->g:I

    .line 15
    .line 16
    iput-boolean p11, p0, LAa/J1;->h:Z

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
            "-",
            "Lja/B<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    new-instance v1, LJa/m;

    .line 2
    .line 3
    invoke-direct {v1, p1}, LJa/m;-><init>(Lja/I;)V

    .line 4
    .line 5
    .line 6
    iget-wide v2, p0, LAa/J1;->b:J

    .line 7
    .line 8
    iget-wide v4, p0, LAa/J1;->c:J

    .line 9
    .line 10
    cmp-long p1, v2, v4

    .line 11
    .line 12
    if-nez p1, :cond_1

    .line 13
    .line 14
    iget-wide v7, p0, LAa/J1;->f:J

    .line 15
    .line 16
    const-wide v4, 0x7fffffffffffffffL

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    cmp-long p1, v7, v4

    .line 22
    .line 23
    if-nez p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 26
    .line 27
    new-instance v7, LAa/J1$b;

    .line 28
    .line 29
    iget-wide v2, p0, LAa/J1;->b:J

    .line 30
    .line 31
    iget-object v4, p0, LAa/J1;->d:Ljava/util/concurrent/TimeUnit;

    .line 32
    .line 33
    iget-object v5, p0, LAa/J1;->e:Lja/J;

    .line 34
    .line 35
    iget v6, p0, LAa/J1;->g:I

    .line 36
    .line 37
    move-object v0, v7

    .line 38
    invoke-direct/range {v0 .. v6}, LAa/J1$b;-><init>(Lja/I;JLjava/util/concurrent/TimeUnit;Lja/J;I)V

    .line 39
    .line 40
    .line 41
    invoke-interface {p1, v7}, Lja/G;->subscribe(Lja/I;)V

    .line 42
    .line 43
    .line 44
    return-void

    .line 45
    :cond_0
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 46
    .line 47
    new-instance v10, LAa/J1$a;

    .line 48
    .line 49
    iget-object v4, p0, LAa/J1;->d:Ljava/util/concurrent/TimeUnit;

    .line 50
    .line 51
    iget-object v5, p0, LAa/J1;->e:Lja/J;

    .line 52
    .line 53
    iget v6, p0, LAa/J1;->g:I

    .line 54
    .line 55
    iget-boolean v9, p0, LAa/J1;->h:Z

    .line 56
    .line 57
    move-object v0, v10

    .line 58
    invoke-direct/range {v0 .. v9}, LAa/J1$a;-><init>(Lja/I;JLjava/util/concurrent/TimeUnit;Lja/J;IJZ)V

    .line 59
    .line 60
    .line 61
    invoke-interface {p1, v10}, Lja/G;->subscribe(Lja/I;)V

    .line 62
    .line 63
    .line 64
    return-void

    .line 65
    :cond_1
    iget-object p1, p0, LAa/a;->a:Lja/G;

    .line 66
    .line 67
    new-instance v9, LAa/J1$c;

    .line 68
    .line 69
    iget-object v6, p0, LAa/J1;->d:Ljava/util/concurrent/TimeUnit;

    .line 70
    .line 71
    iget-object v0, p0, LAa/J1;->e:Lja/J;

    .line 72
    .line 73
    invoke-virtual {v0}, Lja/J;->c()Lja/J$c;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    iget v8, p0, LAa/J1;->g:I

    .line 78
    .line 79
    move-object v0, v9

    .line 80
    invoke-direct/range {v0 .. v8}, LAa/J1$c;-><init>(Lja/I;JJLjava/util/concurrent/TimeUnit;Lja/J$c;I)V

    .line 81
    .line 82
    .line 83
    invoke-interface {p1, v9}, Lja/G;->subscribe(Lja/I;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method
