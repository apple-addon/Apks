.class public final LRe/p1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "LRe/m;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LRe/k4;

.field public final synthetic b:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;LRe/k4;)V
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
    iput-object p2, p0, LRe/p1;->a:LRe/k4;

    .line 5
    .line 6
    iput-object p1, p0, LRe/p1;->b:LRe/V0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final synthetic call()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LRe/p1;->b:LRe/V0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/c4;->i0()V

    .line 6
    .line 7
    .line 8
    new-instance v1, LRe/m;

    .line 9
    .line 10
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 11
    .line 12
    iget-object p0, p0, LRe/p1;->a:LRe/k4;

    .line 13
    .line 14
    iget-object p0, p0, LRe/k4;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, p0}, LRe/c4;->i(Ljava/lang/String;)Landroid/os/Bundle;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-direct {v1, p0}, LRe/m;-><init>(Landroid/os/Bundle;)V

    .line 21
    .line 22
    .line 23
    return-object v1
.end method
