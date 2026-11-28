.class public final LLj/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/Iterator;
.implements Lpi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Ljava/util/Map$Entry<",
        "+TK;+TV;>;>;",
        "Lpi/a;"
    }
.end annotation


# instance fields
.field public final a:LLj/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LLj/p<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LLj/c;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LLj/c<",
            "TK;TV;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "map"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v0, LLj/p;

    .line 10
    .line 11
    iget-object v1, p1, LLj/c;->a:Ljava/lang/Object;

    .line 12
    .line 13
    iget-object p1, p1, LLj/c;->c:LKj/d;

    .line 14
    .line 15
    invoke-direct {v0, v1, p1}, LLj/p;-><init>(Ljava/lang/Object;Ljava/util/Map;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, LLj/m;->a:LLj/p;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 0

    .line 1
    iget-object p0, p0, LLj/m;->a:LLj/p;

    .line 2
    .line 3
    invoke-virtual {p0}, LLj/p;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, LLj/m;->a:LLj/p;

    .line 2
    .line 3
    iget-object v0, p0, LLj/p;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {p0}, LLj/p;->a()LLj/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v1, LKj/b;

    .line 10
    .line 11
    iget-object p0, p0, LLj/a;->a:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v1, v0, p0}, LKj/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    return-object v1
.end method

.method public final remove()V
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Operation is not supported for read-only collection"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method
