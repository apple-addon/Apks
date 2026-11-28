.class public LO2/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;
.implements LR2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO2/j$a;,
        LO2/j$b;
    }
.end annotation


# static fields
.field public static final f:Ljava/lang/String; = "EngineRunnable"


# instance fields
.field public final a:LI2/p;

.field public final b:LO2/j$a;

.field public final c:LO2/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO2/b<",
            "***>;"
        }
    .end annotation
.end field

.field public d:LO2/j$b;

.field public volatile e:Z


# direct methods
.method public constructor <init>(LO2/j$a;LO2/b;LI2/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/j$a;",
            "LO2/b<",
            "***>;",
            "LI2/p;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO2/j;->b:LO2/j$a;

    .line 5
    .line 6
    iput-object p2, p0, LO2/j;->c:LO2/b;

    .line 7
    .line 8
    sget-object p1, LO2/j$b;->a:LO2/j$b;

    .line 9
    .line 10
    iput-object p1, p0, LO2/j;->d:LO2/j$b;

    .line 11
    .line 12
    iput-object p3, p0, LO2/j;->a:LI2/p;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LO2/j;->e:Z

    .line 3
    .line 4
    iget-object v0, p0, LO2/j;->c:LO2/b;

    .line 5
    .line 6
    invoke-virtual {v0}, LO2/b;->c()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final b()LO2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LO2/j;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LO2/j;->c()LO2/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0

    .line 12
    :cond_0
    invoke-virtual {p0}, LO2/j;->d()LO2/l;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public final c()LO2/l;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, LO2/j;->c:LO2/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LO2/b;->f()LO2/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    goto :goto_0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    const/4 v1, 0x3

    .line 10
    const-string v2, "EngineRunnable"

    .line 11
    .line 12
    invoke-static {v2, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v3, "Exception decoding result from cache: "

    .line 24
    .line 25
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 36
    .line 37
    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    :goto_0
    if-nez v0, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, LO2/j;->c:LO2/b;

    .line 42
    .line 43
    invoke-virtual {v0}, LO2/b;->h()LO2/l;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    :cond_1
    return-object v0
.end method

.method public final d()LO2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LO2/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO2/j;->c:LO2/b;

    .line 2
    .line 3
    invoke-virtual {v0}, LO2/b;->d()LO2/l;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final e()Z
    .locals 2

    .line 1
    iget-object v0, p0, LO2/j;->d:LO2/j$b;

    .line 2
    .line 3
    sget-object v1, LO2/j$b;->a:LO2/j$b;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public final f(LO2/l;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO2/j;->b:LO2/j$a;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lh3/g;->e(LO2/l;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LO2/j;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p1, LO2/j$b;->b:LO2/j$b;

    .line 8
    .line 9
    iput-object p1, p0, LO2/j;->d:LO2/j$b;

    .line 10
    .line 11
    iget-object p1, p0, LO2/j;->b:LO2/j$a;

    .line 12
    .line 13
    invoke-interface {p1, p0}, LO2/j$a;->g(LO2/j;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v0, p0, LO2/j;->b:LO2/j$a;

    .line 18
    .line 19
    invoke-interface {v0, p1}, Lh3/g;->b(Ljava/lang/Exception;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method

.method public getPriority()I
    .locals 1

    .line 1
    iget-object v0, p0, LO2/j;->a:LI2/p;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public run()V
    .locals 5

    .line 1
    iget-boolean v0, p0, LO2/j;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    :try_start_0
    invoke-virtual {p0}, LO2/j;->b()LO2/l;

    .line 8
    .line 9
    .line 10
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    move-object v4, v1

    .line 12
    move-object v1, v0

    .line 13
    move-object v0, v4

    .line 14
    goto :goto_0

    .line 15
    :catch_0
    move-exception v1

    .line 16
    const/4 v2, 0x2

    .line 17
    const-string v3, "EngineRunnable"

    .line 18
    .line 19
    invoke-static {v3, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    const-string v2, "Exception decoding"

    .line 26
    .line 27
    invoke-static {v3, v2, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    iget-boolean v2, p0, LO2/j;->e:Z

    .line 31
    .line 32
    if-eqz v2, :cond_3

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-interface {v0}, LO2/l;->a()V

    .line 37
    .line 38
    .line 39
    :cond_2
    return-void

    .line 40
    :cond_3
    if-nez v0, :cond_4

    .line 41
    .line 42
    invoke-virtual {p0, v1}, LO2/j;->g(Ljava/lang/Exception;)V

    .line 43
    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_4
    invoke-virtual {p0, v0}, LO2/j;->f(LO2/l;)V

    .line 47
    .line 48
    .line 49
    :goto_1
    return-void
.end method
