.class public final LAk/l$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LAk/l$a;->l0(LAk/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LAk/f<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LAk/f;

.field public final synthetic b:LAk/l$a;


# direct methods
.method public constructor <init>(LAk/l$a;LAk/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/l$a$a;->b:LAk/l$a;

    .line 5
    .line 6
    iput-object p2, p0, LAk/l$a$a;->a:LAk/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(LAk/d;Ljava/lang/Throwable;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/d<",
            "TT;>;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LAk/l$a$a;->b:LAk/l$a;

    .line 2
    .line 3
    iget-object p1, p1, LAk/l$a;->a:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v0, LAk/k;

    .line 6
    .line 7
    iget-object v1, p0, LAk/l$a$a;->a:LAk/f;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-direct {v0, p0, v1, p2, v2}, LAk/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 11
    .line 12
    .line 13
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final g(LAk/d;LAk/E;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/d<",
            "TT;>;",
            "LAk/E<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LAk/l$a$a;->b:LAk/l$a;

    .line 2
    .line 3
    iget-object p1, p1, LAk/l$a;->a:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v0, LAk/j;

    .line 6
    .line 7
    iget-object v1, p0, LAk/l$a$a;->a:LAk/f;

    .line 8
    .line 9
    invoke-direct {v0, p0, v1, p2}, LAk/j;-><init>(LAk/l$a$a;LAk/f;LAk/E;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
