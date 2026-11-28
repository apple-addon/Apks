.class public final LM5/u$a;
.super LM5/E$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM5/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LM5/E$a<",
        "LM5/u$a;",
        "LM5/u;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "+",
            "Landroidx/work/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "workerClass"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, LM5/E$a;-><init>(Ljava/lang/Class;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b()LM5/E;
    .locals 3

    .line 1
    new-instance v0, LM5/u;

    .line 2
    .line 3
    iget-object v1, p0, LM5/E$a;->a:Ljava/util/UUID;

    .line 4
    .line 5
    iget-object v2, p0, LM5/E$a;->b:LU5/z;

    .line 6
    .line 7
    iget-object p0, p0, LM5/E$a;->c:Ljava/util/Set;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, p0}, LM5/E;-><init>(Ljava/util/UUID;LU5/z;Ljava/util/Set;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final c()LM5/E$a;
    .locals 0

    .line 1
    return-object p0
.end method
