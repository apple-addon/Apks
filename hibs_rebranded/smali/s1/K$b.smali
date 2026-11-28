.class public Ls1/K$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls1/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# static fields
.field public static final c:Ljava/lang/String; = "WrkTimerRunnable"


# instance fields
.field public final a:Ls1/K;

.field public final b:Lr1/o;


# direct methods
.method public constructor <init>(Ls1/K;Lr1/o;)V
    .locals 0
    .param p1    # Ls1/K;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lr1/o;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "workTimer",
            "id"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls1/K$b;->a:Ls1/K;

    .line 5
    .line 6
    iput-object p2, p0, Ls1/K$b;->b:Lr1/o;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    .line 1
    iget-object v0, p0, Ls1/K$b;->a:Ls1/K;

    .line 2
    .line 3
    iget-object v0, v0, Ls1/K;->d:Ljava/lang/Object;

    .line 4
    .line 5
    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Ls1/K$b;->a:Ls1/K;

    .line 7
    .line 8
    iget-object v1, v1, Ls1/K;->b:Ljava/util/Map;

    .line 9
    .line 10
    iget-object v2, p0, Ls1/K$b;->b:Lr1/o;

    .line 11
    .line 12
    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Ls1/K$b;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    iget-object v1, p0, Ls1/K$b;->a:Ls1/K;

    .line 21
    .line 22
    iget-object v1, v1, Ls1/K;->c:Ljava/util/Map;

    .line 23
    .line 24
    iget-object v2, p0, Ls1/K$b;->b:Lr1/o;

    .line 25
    .line 26
    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Ls1/K$a;

    .line 31
    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    iget-object v2, p0, Ls1/K$b;->b:Lr1/o;

    .line 35
    .line 36
    invoke-interface {v1, v2}, Ls1/K$a;->a(Lr1/o;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v1

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    invoke-static {}, Lh1/s;->e()Lh1/s;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    const-string v2, "WrkTimerRunnable"

    .line 47
    .line 48
    const-string v3, "Timer with %s is already marked as complete."

    .line 49
    .line 50
    const/4 v4, 0x1

    .line 51
    new-array v4, v4, [Ljava/lang/Object;

    .line 52
    .line 53
    iget-object v5, p0, Ls1/K$b;->b:Lr1/o;

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    aput-object v5, v4, v6

    .line 57
    .line 58
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {v1, v2, v3}, Lh1/s;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    :cond_1
    :goto_0
    monitor-exit v0

    .line 66
    return-void

    .line 67
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    throw v1
.end method
