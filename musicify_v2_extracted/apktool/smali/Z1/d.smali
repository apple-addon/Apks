.class public LZ1/d;
.super LZ1/a;
.source "MusicApp"

# interfaces
.implements La2/e;


# instance fields
.field public final k0:LZ1/f;

.field public final l0:LZ1/f$d;

.field public final m0:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LZ1/f;LZ1/f$d;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LZ1/a;-><init>(LZ1/f;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LZ1/d;->m0:Ljava/util/ArrayList;

    .line 10
    .line 11
    iput-object p1, p0, LZ1/d;->k0:LZ1/f;

    .line 12
    .line 13
    iput-object p2, p0, LZ1/d;->l0:LZ1/f$d;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public apply()V
    .locals 0

    .line 1
    return-void
.end method

.method public final b()Lc2/e;
    .locals 0

    .line 1
    invoke-virtual {p0}, LZ1/d;->s()Lc2/j;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final varargs q([Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget-object p0, p0, LZ1/d;->m0:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {p0, p1}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final r()V
    .locals 0

    .line 1
    invoke-super {p0}, LZ1/a;->apply()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public s()Lc2/j;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method
