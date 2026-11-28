.class public final LUf/Y$c$a;
.super LUf/Y$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUf/Y$c;->entrySet()Ljava/util/Set;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LUf/Y$a<",
        "TK;TV;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LUf/Y$c;


# direct methods
.method public constructor <init>(LUf/Y$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LUf/Y$c$a;->a:LUf/Y$c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final d()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "TK;TV;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/Y$c$a;->a:LUf/Y$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/Y$c$a;->a:LUf/Y$c;

    .line 2
    .line 3
    check-cast p0, LUf/Y$e;

    .line 4
    .line 5
    iget-object v0, p0, LUf/Y$e;->a:Ljava/util/Map;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iget-object p0, p0, LUf/Y$e;->b:LUf/Y$b;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    new-instance v1, LUf/V;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LUf/V;-><init>(LUf/Y$b;)V

    .line 23
    .line 24
    .line 25
    new-instance p0, LUf/O;

    .line 26
    .line 27
    invoke-direct {p0, v0, v1}, LUf/O;-><init>(Ljava/util/Iterator;LTf/e;)V

    .line 28
    .line 29
    .line 30
    return-object p0
.end method
