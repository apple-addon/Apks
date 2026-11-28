.class public final LLj/n;
.super Lbi/j;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lbi/j<",
        "TK;>;"
    }
.end annotation


# instance fields
.field public final a:LLj/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LLj/c<",
            "TK;TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LLj/c;)V
    .locals 1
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
    iput-object p1, p0, LLj/n;->a:LLj/c;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LLj/n;->a:LLj/c;

    .line 2
    .line 3
    iget-object p0, p0, LLj/c;->c:LKj/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, LKj/d;->containsKey(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, LLj/n;->a:LLj/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LLj/c;->d()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TK;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LLj/o;

    .line 2
    .line 3
    iget-object p0, p0, LLj/n;->a:LLj/c;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LLj/o;-><init>(LLj/c;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
