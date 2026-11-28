.class public final Lyd/p;
.super Lod/l;
.source "MusicApp"

# interfaces
.implements Lxd/h;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lod/l<",
        "Ljava/lang/Object;",
        ">;",
        "Lxd/h;"
    }
.end annotation


# instance fields
.field public final a:Lvd/d;

.field public final b:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lvd/d;Lod/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvd/d;",
            "Lod/l<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lod/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyd/p;->a:Lvd/d;

    .line 5
    .line 6
    iput-object p2, p0, Lyd/p;->b:Lod/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lod/w;Lod/c;)Lod/l;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/w;",
            "Lod/c;",
            ")",
            "Lod/l<",
            "*>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lod/i;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lyd/p;->b:Lod/l;

    .line 2
    .line 3
    instance-of v1, v0, Lxd/h;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, v0, p2}, Lod/w;->r(Lod/l;Lod/c;)Lod/l;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move-object p1, v0

    .line 13
    :goto_0
    if-ne p1, v0, :cond_1

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_1
    new-instance p2, Lyd/p;

    .line 17
    .line 18
    iget-object p0, p0, Lyd/p;->a:Lvd/d;

    .line 19
    .line 20
    invoke-direct {p2, p0, p1}, Lyd/p;-><init>(Lvd/d;Lod/l;)V

    .line 21
    .line 22
    .line 23
    return-object p2
.end method

.method public final c()Ljava/lang/Class;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    const-class p0, Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lyd/p;->b:Lod/l;

    .line 2
    .line 3
    iget-object p0, p0, Lyd/p;->a:Lvd/d;

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2, p3, p0}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lyd/p;->b:Lod/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3, p4}, Lod/l;->g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
