.class public final LNd/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJd/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LJd/b<",
        "LNd/o;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LZh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZh/a<",
            "Ljava/util/concurrent/Executor;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LZh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZh/a<",
            "LOd/d;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LEi/S;

.field public final d:LZh/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LZh/a<",
            "LPd/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LZh/a;LZh/a;LEi/S;LZh/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNd/p;->a:LZh/a;

    .line 5
    .line 6
    iput-object p2, p0, LNd/p;->b:LZh/a;

    .line 7
    .line 8
    iput-object p3, p0, LNd/p;->c:LEi/S;

    .line 9
    .line 10
    iput-object p4, p0, LNd/p;->d:LZh/a;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LNd/p;->a:LZh/a;

    .line 2
    .line 3
    invoke-interface {v0}, LZh/a;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    iget-object v1, p0, LNd/p;->b:LZh/a;

    .line 10
    .line 11
    invoke-interface {v1}, LZh/a;->get()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LOd/d;

    .line 16
    .line 17
    iget-object v2, p0, LNd/p;->c:LEi/S;

    .line 18
    .line 19
    invoke-virtual {v2}, LEi/S;->get()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, LNd/q;

    .line 24
    .line 25
    iget-object p0, p0, LNd/p;->d:LZh/a;

    .line 26
    .line 27
    invoke-interface {p0}, LZh/a;->get()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, LPd/b;

    .line 32
    .line 33
    new-instance v3, LNd/o;

    .line 34
    .line 35
    invoke-direct {v3, v0, v1, v2, p0}, LNd/o;-><init>(Ljava/util/concurrent/Executor;LOd/d;LNd/q;LPd/b;)V

    .line 36
    .line 37
    .line 38
    return-object v3
.end method
