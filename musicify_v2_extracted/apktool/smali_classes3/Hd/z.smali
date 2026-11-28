.class public final LHd/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJd/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LJd/b<",
        "LHd/y;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LMd/d;

.field public final b:LNd/m;

.field public final c:LNd/p;


# direct methods
.method public constructor <init>(LMd/d;LNd/m;LNd/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LHd/z;->a:LMd/d;

    .line 5
    .line 6
    iput-object p2, p0, LHd/z;->b:LNd/m;

    .line 7
    .line 8
    iput-object p3, p0, LHd/z;->c:LNd/p;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 6

    .line 1
    new-instance v1, LB3/h;

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v2, LQd/b;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-direct {v2, v0}, LQd/b;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LHd/z;->a:LMd/d;

    .line 13
    .line 14
    invoke-virtual {v0}, LMd/d;->get()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    move-object v3, v0

    .line 19
    check-cast v3, LMd/e;

    .line 20
    .line 21
    iget-object v0, p0, LHd/z;->b:LNd/m;

    .line 22
    .line 23
    invoke-virtual {v0}, LNd/m;->get()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    move-object v4, v0

    .line 28
    check-cast v4, LNd/l;

    .line 29
    .line 30
    iget-object p0, p0, LHd/z;->c:LNd/p;

    .line 31
    .line 32
    invoke-virtual {p0}, LNd/p;->get()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    move-object v5, p0

    .line 37
    check-cast v5, LNd/o;

    .line 38
    .line 39
    new-instance v0, LHd/y;

    .line 40
    .line 41
    invoke-direct/range {v0 .. v5}, LHd/y;-><init>(LQd/a;LQd/a;LMd/e;LNd/l;LNd/o;)V

    .line 42
    .line 43
    .line 44
    return-object v0
.end method
