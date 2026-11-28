.class public final LLj/b;
.super LKj/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "LKj/b<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "TK;",
            "LLj/a<",
            "TV;>;>;"
        }
    .end annotation
.end field

.field public d:LLj/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LLj/a<",
            "TV;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/Map;Ljava/lang/Object;LLj/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "TK;",
            "LLj/a<",
            "TV;>;>;TK;",
            "LLj/a<",
            "TV;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "mutableMap"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p3, LLj/a;->a:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-direct {p0, p2, v0}, LKj/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LLj/b;->c:Ljava/util/Map;

    .line 12
    .line 13
    iput-object p3, p0, LLj/b;->d:LLj/a;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LLj/b;->d:LLj/a;

    .line 2
    .line 3
    iget-object p0, p0, LLj/a;->a:Ljava/lang/Object;

    .line 4
    .line 5
    return-object p0
.end method

.method public final setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)TV;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LLj/b;->d:LLj/a;

    .line 2
    .line 3
    new-instance v1, LLj/a;

    .line 4
    .line 5
    iget-object v2, v0, LLj/a;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, v0, LLj/a;->c:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {v1, p1, v2, v3}, LLj/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iput-object v1, p0, LLj/b;->d:LLj/a;

    .line 13
    .line 14
    iget-object p1, p0, LLj/b;->c:Ljava/util/Map;

    .line 15
    .line 16
    iget-object p0, p0, LKj/b;->a:Ljava/lang/Object;

    .line 17
    .line 18
    invoke-interface {p1, p0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    iget-object p0, v0, LLj/a;->a:Ljava/lang/Object;

    .line 22
    .line 23
    return-object p0
.end method
