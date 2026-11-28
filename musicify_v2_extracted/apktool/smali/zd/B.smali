.class public final Lzd/B;
.super Lzd/x;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/x<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lpd/a;
.end annotation


# virtual methods
.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    invoke-virtual {p2, p0}, Lcom/fasterxml/jackson/core/f;->u(I)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2, p3}, Lzd/B;->f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method
