.class public final LRe/c1;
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

.field public final synthetic b:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;Ljava/lang/String;)V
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
    iput-object p2, p0, LRe/c1;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p1, p0, LRe/c1;->b:LRe/V0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRe/c1;->b:LRe/V0;

    .line 2
    .line 3
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v0}, LRe/c4;->i0()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, LRe/c4;->c:LRe/o;

    .line 9
    .line 10
    invoke-static {v0}, LRe/c4;->t(LRe/Y3;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LRe/c1;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v0, p0}, LRe/o;->s0(Ljava/lang/String;)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
