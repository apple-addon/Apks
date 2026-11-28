.class public final LNa/c$a;
.super Lja/J$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LNa/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LNa/c$a$a;
    }
.end annotation


# instance fields
.field public volatile a:Z

.field public final synthetic b:LNa/c;


# direct methods
.method public constructor <init>(LNa/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LNa/c$a;->b:LNa/c;

    .line 2
    .line 3
    invoke-direct {p0}, Lja/J$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/util/concurrent/TimeUnit;)J
    .locals 2
    .param p1    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lna/f;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LNa/c$a;->b:LNa/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LNa/c;->d(Ljava/util/concurrent/TimeUnit;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public b(Ljava/lang/Runnable;)Loa/c;
    .locals 8
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Lna/f;
    .end annotation

    .line 1
    iget-boolean v0, p0, LNa/c$a;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lsa/e;->a:Lsa/e;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v7, LNa/c$b;

    .line 9
    .line 10
    iget-object v0, p0, LNa/c$a;->b:LNa/c;

    .line 11
    .line 12
    iget-wide v5, v0, LNa/c;->c:J

    .line 13
    .line 14
    const-wide/16 v1, 0x1

    .line 15
    .line 16
    add-long/2addr v1, v5

    .line 17
    iput-wide v1, v0, LNa/c;->c:J

    .line 18
    .line 19
    const-wide/16 v2, 0x0

    .line 20
    .line 21
    move-object v0, v7

    .line 22
    move-object v1, p0

    .line 23
    move-object v4, p1

    .line 24
    invoke-direct/range {v0 .. v6}, LNa/c$b;-><init>(LNa/c$a;JLjava/lang/Runnable;J)V

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, LNa/c$a;->b:LNa/c;

    .line 28
    .line 29
    iget-object p1, p1, LNa/c;->b:Ljava/util/Queue;

    .line 30
    .line 31
    invoke-interface {p1, v7}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    new-instance p1, LNa/c$a$a;

    .line 35
    .line 36
    invoke-direct {p1, p0, v7}, LNa/c$a$a;-><init>(LNa/c$a;LNa/c$b;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1}, Loa/d;->f(Ljava/lang/Runnable;)Loa/c;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    return-object p1
.end method

.method public c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Loa/c;
    .locals 8
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p4    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Lna/f;
    .end annotation

    .line 1
    iget-boolean v0, p0, LNa/c$a;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, Lsa/e;->a:Lsa/e;

    .line 6
    .line 7
    return-object p1

    .line 8
    :cond_0
    new-instance v7, LNa/c$b;

    .line 9
    .line 10
    iget-object v0, p0, LNa/c$a;->b:LNa/c;

    .line 11
    .line 12
    iget-wide v0, v0, LNa/c;->d:J

    .line 13
    .line 14
    invoke-virtual {p4, p2, p3}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 15
    .line 16
    .line 17
    move-result-wide p2

    .line 18
    add-long v2, v0, p2

    .line 19
    .line 20
    iget-object p2, p0, LNa/c$a;->b:LNa/c;

    .line 21
    .line 22
    iget-wide v5, p2, LNa/c;->c:J

    .line 23
    .line 24
    const-wide/16 p3, 0x1

    .line 25
    .line 26
    add-long/2addr p3, v5

    .line 27
    iput-wide p3, p2, LNa/c;->c:J

    .line 28
    .line 29
    move-object v0, v7

    .line 30
    move-object v1, p0

    .line 31
    move-object v4, p1

    .line 32
    invoke-direct/range {v0 .. v6}, LNa/c$b;-><init>(LNa/c$a;JLjava/lang/Runnable;J)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LNa/c$a;->b:LNa/c;

    .line 36
    .line 37
    iget-object p1, p1, LNa/c;->b:Ljava/util/Queue;

    .line 38
    .line 39
    invoke-interface {p1, v7}, Ljava/util/Queue;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    new-instance p1, LNa/c$a$a;

    .line 43
    .line 44
    invoke-direct {p1, p0, v7}, LNa/c$a$a;-><init>(LNa/c$a;LNa/c$b;)V

    .line 45
    .line 46
    .line 47
    invoke-static {p1}, Loa/d;->f(Ljava/lang/Runnable;)Loa/c;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1
.end method

.method public dispose()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LNa/c$a;->a:Z

    .line 3
    .line 4
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LNa/c$a;->a:Z

    .line 2
    .line 3
    return v0
.end method
