.class public final Lyd/d;
.super Lxd/c;
.source "MusicApp"


# static fields
.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final V:Lxd/c;

.field public final W:[Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lxd/c;[Ljava/lang/Class;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lxd/c;",
            "[",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxd/c;-><init>(Lxd/c;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyd/d;->V:Lxd/c;

    .line 5
    .line 6
    iput-object p2, p0, Lyd/d;->W:[Ljava/lang/Class;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(Lod/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyd/d;->V:Lxd/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lxd/c;->f(Lod/l;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(Lod/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyd/d;->V:Lxd/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lxd/c;->g(Lod/l;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final h(LBd/n;)Lxd/c;
    .locals 2

    .line 1
    new-instance v0, Lyd/d;

    .line 2
    .line 3
    iget-object v1, p0, Lyd/d;->V:Lxd/c;

    .line 4
    .line 5
    invoke-virtual {v1, p1}, Lxd/c;->h(LBd/n;)Lxd/c;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p0, p0, Lyd/d;->W:[Ljava/lang/Class;

    .line 10
    .line 11
    invoke-direct {v0, p1, p0}, Lyd/d;-><init>(Lxd/c;[Ljava/lang/Class;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public final i(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lyd/d;->V:Lxd/c;

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lxd/c;->i(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final j(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lyd/d;->V:Lxd/c;

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lxd/c;->j(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
