.class public final Lcom/airbnb/epoxy/n;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lcom/airbnb/epoxy/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation
.end field

.field public final b:LF/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/u<",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lcom/airbnb/epoxy/w;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    .line 4
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    .line 5
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/airbnb/epoxy/w;

    iput-object p1, p0, Lcom/airbnb/epoxy/n;->a:Lcom/airbnb/epoxy/w;

    .line 6
    iput-object v2, p0, Lcom/airbnb/epoxy/n;->b:LF/u;

    return-void

    .line 7
    :cond_0
    iput-object v2, p0, Lcom/airbnb/epoxy/n;->a:Lcom/airbnb/epoxy/w;

    .line 8
    new-instance v1, LF/u;

    invoke-direct {v1, v0}, LF/u;-><init>(I)V

    iput-object v1, p0, Lcom/airbnb/epoxy/n;->b:LF/u;

    .line 9
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/airbnb/epoxy/w;

    .line 10
    iget-object v1, p0, Lcom/airbnb/epoxy/n;->b:LF/u;

    .line 11
    iget-wide v2, v0, Lcom/airbnb/epoxy/w;->a:J

    .line 12
    invoke-virtual {v1, v2, v3, v0}, LF/u;->i(JLjava/lang/Object;)V

    goto :goto_0

    :cond_1
    return-void

    .line 13
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "Models must not be empty"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method
