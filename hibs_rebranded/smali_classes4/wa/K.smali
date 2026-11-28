.class public final Lwa/K;
.super Lja/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwa/K$a;,
        Lwa/K$b;
    }
.end annotation


# instance fields
.field public final a:Lja/i;

.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lja/J;

.field public final e:Lja/i;


# direct methods
.method public constructor <init>(Lja/i;JLjava/util/concurrent/TimeUnit;Lja/J;Lja/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lwa/K;->a:Lja/i;

    .line 5
    .line 6
    iput-wide p2, p0, Lwa/K;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lwa/K;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, Lwa/K;->d:Lja/J;

    .line 11
    .line 12
    iput-object p6, p0, Lwa/K;->e:Lja/i;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public F0(Lja/f;)V
    .locals 7

    .line 1
    new-instance v0, Loa/b;

    .line 2
    .line 3
    invoke-direct {v0}, Loa/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lja/f;->onSubscribe(Loa/c;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 10
    .line 11
    invoke-direct {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v2, p0, Lwa/K;->d:Lja/J;

    .line 15
    .line 16
    new-instance v3, Lwa/K$a;

    .line 17
    .line 18
    invoke-direct {v3, p0, v1, v0, p1}, Lwa/K$a;-><init>(Lwa/K;Ljava/util/concurrent/atomic/AtomicBoolean;Loa/b;Lja/f;)V

    .line 19
    .line 20
    .line 21
    iget-wide v4, p0, Lwa/K;->b:J

    .line 22
    .line 23
    iget-object v6, p0, Lwa/K;->c:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    invoke-virtual {v2, v3, v4, v5, v6}, Lja/J;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, v2}, Loa/b;->c(Loa/c;)Z

    .line 30
    .line 31
    .line 32
    iget-object v2, p0, Lwa/K;->a:Lja/i;

    .line 33
    .line 34
    new-instance v3, Lwa/K$b;

    .line 35
    .line 36
    invoke-direct {v3, v0, v1, p1}, Lwa/K$b;-><init>(Loa/b;Ljava/util/concurrent/atomic/AtomicBoolean;Lja/f;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v2, v3}, Lja/i;->a(Lja/f;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method
