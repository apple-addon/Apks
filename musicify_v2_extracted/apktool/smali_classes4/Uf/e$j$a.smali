.class public LUf/e$j$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/e$j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TV;>;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "TV;>;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "TV;>;"
        }
    .end annotation
.end field

.field public final synthetic c:LUf/e$j;


# direct methods
.method public constructor <init>(LUf/e$j;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUf/e$j$a;->c:LUf/e$j;

    .line 2
    iget-object p1, p1, LUf/e$j;->b:Ljava/util/Collection;

    iput-object p1, p0, LUf/e$j$a;->b:Ljava/util/Collection;

    .line 3
    instance-of v0, p1, Ljava/util/List;

    if-eqz v0, :cond_0

    .line 4
    check-cast p1, Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->listIterator()Ljava/util/ListIterator;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    .line 6
    :goto_0
    iput-object p1, p0, LUf/e$j$a;->a:Ljava/util/Iterator;

    return-void
.end method

.method public constructor <init>(LUf/e$k;Ljava/util/ListIterator;)V
    .locals 0

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUf/e$j$a;->c:LUf/e$j;

    .line 8
    iget-object p1, p1, LUf/e$j;->b:Ljava/util/Collection;

    iput-object p1, p0, LUf/e$j$a;->b:Ljava/util/Collection;

    .line 9
    iput-object p2, p0, LUf/e$j$a;->a:Ljava/util/Iterator;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, LUf/e$j$a;->c:LUf/e$j;

    .line 2
    .line 3
    invoke-virtual {v0}, LUf/e$j;->e()V

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, LUf/e$j;->b:Ljava/util/Collection;

    .line 7
    .line 8
    iget-object p0, p0, LUf/e$j$a;->b:Ljava/util/Collection;

    .line 9
    .line 10
    if-ne v0, p0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 16
    .line 17
    .line 18
    throw p0
.end method

.method public final hasNext()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/e$j$a;->a()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LUf/e$j$a;->a:Ljava/util/Iterator;

    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public final next()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, LUf/e$j$a;->a()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, LUf/e$j$a;->a:Ljava/util/Iterator;

    .line 5
    .line 6
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public final remove()V
    .locals 2

    .line 1
    iget-object v0, p0, LUf/e$j$a;->a:Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LUf/e$j$a;->c:LUf/e$j;

    .line 7
    .line 8
    iget-object v0, p0, LUf/e$j;->e:LUf/e;

    .line 9
    .line 10
    iget v1, v0, LUf/e;->f:I

    .line 11
    .line 12
    add-int/lit8 v1, v1, -0x1

    .line 13
    .line 14
    iput v1, v0, LUf/e;->f:I

    .line 15
    .line 16
    invoke-virtual {p0}, LUf/e$j;->f()V

    .line 17
    .line 18
    .line 19
    return-void
.end method
