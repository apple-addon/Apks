.class public Lqd/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lid/i;


# instance fields
.field public final a:Lpd/h;

.field public final b:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Lkd/a;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lhd/c;


# direct methods
.method public constructor <init>(Lhd/c;Lpd/h;Ljava/util/Collection;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lhd/c;",
            "Lpd/h;",
            "Ljava/util/Collection<",
            "Lkd/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqd/f;->c:Lhd/c;

    .line 5
    .line 6
    iput-object p2, p0, Lqd/f;->a:Lpd/h;

    .line 7
    .line 8
    iput-object p3, p0, Lqd/f;->b:Ljava/util/Collection;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public b()Lhd/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lqd/f;->c:Lhd/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lkd/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lqd/f;->b:Ljava/util/Collection;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Lpd/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lqd/f;->a:Lpd/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public final h(Lkd/e;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lqd/f;->b:Ljava/util/Collection;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lkd/a;

    .line 18
    .line 19
    invoke-interface {v1, p1}, Lkd/a;->handleError(Lkd/e;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void
.end method
