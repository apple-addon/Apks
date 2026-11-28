.class public final LOh/b$a;
.super Lzh/l$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LOh/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LEh/d;

.field public final b:LAh/a;

.field public final c:LEh/d;

.field public final d:LOh/b$c;

.field public volatile e:Z


# direct methods
.method public constructor <init>(LOh/b$c;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LOh/b$a;->d:LOh/b$c;

    .line 5
    .line 6
    new-instance p1, LEh/d;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LOh/b$a;->a:LEh/d;

    .line 12
    .line 13
    new-instance v0, LAh/a;

    .line 14
    .line 15
    invoke-direct {v0}, LAh/a;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LOh/b$a;->b:LAh/a;

    .line 19
    .line 20
    new-instance v1, LEh/d;

    .line 21
    .line 22
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, LOh/b$a;->c:LEh/d;

    .line 26
    .line 27
    invoke-virtual {v1, p1}, LEh/d;->c(LAh/b;)Z

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, v0}, LEh/d;->c(LAh/b;)Z

    .line 31
    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Runnable;)LAh/b;
    .locals 6

    .line 1
    iget-boolean v0, p0, LOh/b$a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v0, p0, LOh/b$a;->d:LOh/b$c;

    .line 9
    .line 10
    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 11
    .line 12
    iget-object v5, p0, LOh/b$a;->a:LEh/d;

    .line 13
    .line 14
    const-wide/16 v2, 0x0

    .line 15
    .line 16
    move-object v1, p1

    .line 17
    invoke-virtual/range {v0 .. v5}, LOh/h;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;LAh/c;)LOh/l;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public final c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;
    .locals 6

    .line 1
    iget-boolean v0, p0, LOh/b$a;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p0, LEh/c;->INSTANCE:LEh/c;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    iget-object v0, p0, LOh/b$a;->d:LOh/b$c;

    .line 9
    .line 10
    iget-object v5, p0, LOh/b$a;->b:LAh/a;

    .line 11
    .line 12
    move-object v1, p1

    .line 13
    move-wide v2, p2

    .line 14
    move-object v4, p4

    .line 15
    invoke-virtual/range {v0 .. v5}, LOh/h;->f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;LAh/c;)LOh/l;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LOh/b$a;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, LOh/b$a;->e:Z

    .line 7
    .line 8
    iget-object p0, p0, LOh/b$a;->c:LEh/d;

    .line 9
    .line 10
    invoke-virtual {p0}, LEh/d;->dispose()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LOh/b$a;->e:Z

    .line 2
    .line 3
    return p0
.end method
