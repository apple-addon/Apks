.class public final LRe/i1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/util/List<",
        "LRe/l4;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LRe/i1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p3, p0, LRe/i1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p4, p0, LRe/i1;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p1, p0, LRe/i1;->d:LRe/V0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRe/i1;->d:LRe/V0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/c4;->i0()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 9
    .line 10
    iget-object v0, v0, LRe/c4;->c:LRe/o;

    .line 11
    .line 12
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, LRe/i1;->c:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v2, p0, LRe/i1;->a:Ljava/lang/String;

    .line 18
    .line 19
    iget-object p0, p0, LRe/i1;->b:Ljava/lang/String;

    .line 20
    .line 21
    invoke-virtual {v0, v2, p0, v1}, LRe/o;->a0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
