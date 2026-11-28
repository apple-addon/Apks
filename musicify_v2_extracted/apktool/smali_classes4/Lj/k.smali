.class public final LLj/k;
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
        "TV;>;",
        "Lpi/a;"
    }
.end annotation


# instance fields
.field public final a:LLj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LLj/i<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LLj/d;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LLj/d<",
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
    new-instance v0, LLj/i;

    .line 10
    .line 11
    iget-object v1, p1, LLj/d;->b:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0, v1, p1}, LLj/i;-><init>(Ljava/lang/Object;LLj/d;)V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LLj/k;->a:LLj/i;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 0

    .line 1
    iget-object p0, p0, LLj/k;->a:LLj/i;

    .line 2
    .line 3
    invoke-virtual {p0}, LLj/i;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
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
    iget-object p0, p0, LLj/k;->a:LLj/i;

    .line 2
    .line 3
    invoke-virtual {p0}, LLj/i;->a()LLj/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, LLj/a;->a:Ljava/lang/Object;

    .line 8
    .line 9
    return-object p0
.end method

.method public final remove()V
    .locals 0

    .line 1
    iget-object p0, p0, LLj/k;->a:LLj/i;

    .line 2
    .line 3
    invoke-virtual {p0}, LLj/i;->remove()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
