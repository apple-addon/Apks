.class public final LAk/l$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LAk/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAk/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LAk/d<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/concurrent/Executor;

.field public final b:LAk/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LAk/d<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;LAk/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "LAk/d<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LAk/l$a;->a:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    iput-object p2, p0, LAk/l$a;->b:LAk/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final L()Z
    .locals 0

    .line 1
    iget-object p0, p0, LAk/l$a;->b:LAk/d;

    .line 2
    .line 3
    invoke-interface {p0}, LAk/d;->L()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final cancel()V
    .locals 0

    .line 1
    iget-object p0, p0, LAk/l$a;->b:LAk/d;

    .line 2
    .line 3
    invoke-interface {p0}, LAk/d;->cancel()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final clone()LAk/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LAk/d<",
            "TT;>;"
        }
    .end annotation

    .line 2
    new-instance v0, LAk/l$a;

    iget-object v1, p0, LAk/l$a;->b:LAk/d;

    invoke-interface {v1}, LAk/d;->clone()LAk/d;

    move-result-object v1

    iget-object p0, p0, LAk/l$a;->a:Ljava/util/concurrent/Executor;

    invoke-direct {v0, p0, v1}, LAk/l$a;-><init>(Ljava/util/concurrent/Executor;LAk/d;)V

    return-object v0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LAk/l$a;->clone()LAk/d;

    move-result-object p0

    return-object p0
.end method

.method public final d()LAk/E;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LAk/E<",
            "TT;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LAk/l$a;->b:LAk/d;

    .line 2
    .line 3
    invoke-interface {p0}, LAk/d;->d()LAk/E;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final isCanceled()Z
    .locals 0

    .line 1
    iget-object p0, p0, LAk/l$a;->b:LAk/d;

    .line 2
    .line 3
    invoke-interface {p0}, LAk/d;->isCanceled()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final l0(LAk/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LAk/f<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LAk/l$a$a;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LAk/l$a$a;-><init>(LAk/l$a;LAk/f;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LAk/l$a;->b:LAk/d;

    .line 7
    .line 8
    invoke-interface {p0, v0}, LAk/d;->l0(LAk/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final u()Ljk/A;
    .locals 0

    .line 1
    iget-object p0, p0, LAk/l$a;->b:LAk/d;

    .line 2
    .line 3
    invoke-interface {p0}, LAk/d;->u()Ljk/A;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
