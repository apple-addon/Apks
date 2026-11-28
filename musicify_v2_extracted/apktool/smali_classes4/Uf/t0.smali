.class public final LUf/t0;
.super LUf/b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/b<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final c:Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LUf/u0;


# direct methods
.method public constructor <init>(LUf/u0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/t0;->d:LUf/u0;

    .line 2
    .line 3
    invoke-direct {p0}, LUf/b;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p1, LUf/u0;->a:LUf/L;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LUf/t0;->c:Ljava/util/Iterator;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    :cond_0
    iget-object v0, p0, LUf/t0;->c:Ljava/util/Iterator;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LUf/t0;->d:LUf/u0;

    .line 14
    .line 15
    iget-object v1, v1, LUf/u0;->b:LUf/L;

    .line 16
    .line 17
    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    return-object v0

    .line 24
    :cond_1
    sget-object v0, LUf/b$b;->DONE:LUf/b$b;

    .line 25
    .line 26
    iput-object v0, p0, LUf/b;->a:LUf/b$b;

    .line 27
    .line 28
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method
