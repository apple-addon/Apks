.class public final LKh/d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lzh/k;
.implements LAh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LKh/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LKh/d$a$a;,
        LKh/d$a$b;,
        LKh/d$a$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lzh/k<",
        "TT;>;",
        "LAh/b;"
    }
.end annotation


# instance fields
.field public final a:Lzh/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/k<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public final b:J

.field public final c:Ljava/util/concurrent/TimeUnit;

.field public final d:Lzh/l$b;

.field public e:LAh/b;


# direct methods
.method public constructor <init>(Lzh/k;JLjava/util/concurrent/TimeUnit;Lzh/l$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LKh/d$a;->a:Lzh/k;

    .line 5
    .line 6
    iput-wide p2, p0, LKh/d$a;->b:J

    .line 7
    .line 8
    iput-object p4, p0, LKh/d$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p5, p0, LKh/d$a;->d:Lzh/l$b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(LAh/b;)V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/d$a;->e:LAh/b;

    .line 2
    .line 3
    invoke-static {v0, p1}, LEh/b;->p(LAh/b;LAh/b;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iput-object p1, p0, LKh/d$a;->e:LAh/b;

    .line 10
    .line 11
    iget-object p1, p0, LKh/d$a;->a:Lzh/k;

    .line 12
    .line 13
    invoke-interface {p1, p0}, Lzh/k;->a(LAh/b;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final b()V
    .locals 5

    .line 1
    new-instance v0, LKh/d$a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKh/d$a$a;-><init>(LKh/d$a;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LKh/d$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iget-object v2, p0, LKh/d$a;->d:Lzh/l$b;

    .line 9
    .line 10
    iget-wide v3, p0, LKh/d$a;->b:J

    .line 11
    .line 12
    invoke-virtual {v2, v0, v3, v4, v1}, Lzh/l$b;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final c(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LKh/d$a$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LKh/d$a$c;-><init>(LKh/d$a;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LKh/d$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iget-object v1, p0, LKh/d$a;->d:Lzh/l$b;

    .line 9
    .line 10
    iget-wide v2, p0, LKh/d$a;->b:J

    .line 11
    .line 12
    invoke-virtual {v1, v0, v2, v3, p1}, Lzh/l$b;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final dispose()V
    .locals 1

    .line 1
    iget-object v0, p0, LKh/d$a;->e:LAh/b;

    .line 2
    .line 3
    invoke-interface {v0}, LAh/b;->dispose()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LKh/d$a;->d:Lzh/l$b;

    .line 7
    .line 8
    invoke-interface {p0}, LAh/b;->dispose()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e()Z
    .locals 0

    .line 1
    iget-object p0, p0, LKh/d$a;->d:Lzh/l$b;

    .line 2
    .line 3
    invoke-interface {p0}, LAh/b;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final onError(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    new-instance v0, LKh/d$a$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LKh/d$a$b;-><init>(LKh/d$a;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LKh/d$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iget-object p0, p0, LKh/d$a;->d:Lzh/l$b;

    .line 9
    .line 10
    const-wide/16 v1, 0x0

    .line 11
    .line 12
    invoke-virtual {p0, v0, v1, v2, p1}, Lzh/l$b;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)LAh/b;

    .line 13
    .line 14
    .line 15
    return-void
.end method
