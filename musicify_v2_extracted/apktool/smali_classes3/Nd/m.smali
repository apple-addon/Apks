.class public final LNd/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJd/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LJd/b<",
        "LNd/l;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LJd/c;

.field public final b:LZh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZh/a<",
            "LId/e;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LZh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZh/a<",
            "LOd/d;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LEi/S;

.field public final e:LZh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZh/a<",
            "Ljava/util/concurrent/Executor;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LZh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZh/a<",
            "LPd/b;",
            ">;"
        }
    .end annotation
.end field

.field public final g:LZh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZh/a<",
            "LOd/c;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJd/c;LZh/a;LZh/a;LEi/S;LZh/a;LZh/a;LZh/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNd/m;->a:LJd/c;

    .line 5
    .line 6
    iput-object p2, p0, LNd/m;->b:LZh/a;

    .line 7
    .line 8
    iput-object p3, p0, LNd/m;->c:LZh/a;

    .line 9
    .line 10
    iput-object p4, p0, LNd/m;->d:LEi/S;

    .line 11
    .line 12
    iput-object p5, p0, LNd/m;->e:LZh/a;

    .line 13
    .line 14
    iput-object p6, p0, LNd/m;->f:LZh/a;

    .line 15
    .line 16
    iput-object p7, p0, LNd/m;->g:LZh/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v0, p0, LNd/m;->a:LJd/c;

    .line 2
    .line 3
    iget-object v0, v0, LJd/c;->a:Ljava/lang/Object;

    .line 4
    .line 5
    move-object v2, v0

    .line 6
    check-cast v2, Landroid/content/Context;

    .line 7
    .line 8
    iget-object v0, p0, LNd/m;->b:LZh/a;

    .line 9
    .line 10
    invoke-interface {v0}, LZh/a;->get()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    move-object v3, v0

    .line 15
    check-cast v3, LId/e;

    .line 16
    .line 17
    iget-object v0, p0, LNd/m;->c:LZh/a;

    .line 18
    .line 19
    invoke-interface {v0}, LZh/a;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    move-object v4, v0

    .line 24
    check-cast v4, LOd/d;

    .line 25
    .line 26
    iget-object v0, p0, LNd/m;->d:LEi/S;

    .line 27
    .line 28
    invoke-virtual {v0}, LEi/S;->get()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    move-object v5, v0

    .line 33
    check-cast v5, LNd/q;

    .line 34
    .line 35
    iget-object v0, p0, LNd/m;->e:LZh/a;

    .line 36
    .line 37
    invoke-interface {v0}, LZh/a;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    move-object v6, v0

    .line 42
    check-cast v6, Ljava/util/concurrent/Executor;

    .line 43
    .line 44
    iget-object v0, p0, LNd/m;->f:LZh/a;

    .line 45
    .line 46
    invoke-interface {v0}, LZh/a;->get()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    move-object v7, v0

    .line 51
    check-cast v7, LPd/b;

    .line 52
    .line 53
    new-instance v8, LB3/h;

    .line 54
    .line 55
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 56
    .line 57
    .line 58
    new-instance v9, LQd/b;

    .line 59
    .line 60
    const/4 v0, 0x0

    .line 61
    invoke-direct {v9, v0}, LQd/b;-><init>(I)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p0, LNd/m;->g:LZh/a;

    .line 65
    .line 66
    invoke-interface {p0}, LZh/a;->get()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    move-object v10, p0

    .line 71
    check-cast v10, LOd/c;

    .line 72
    .line 73
    new-instance v1, LNd/l;

    .line 74
    .line 75
    invoke-direct/range {v1 .. v10}, LNd/l;-><init>(Landroid/content/Context;LId/e;LOd/d;LNd/q;Ljava/util/concurrent/Executor;LPd/b;LQd/a;LQd/a;LOd/c;)V

    .line 76
    .line 77
    .line 78
    return-object v1
.end method
