.class public Ls1/B$e;
.super Ls1/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls1/B;->e(Li1/T;Lh1/K;)Ls1/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls1/B<",
        "Ljava/util/List<",
        "Lh1/I;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic b:Li1/T;

.field public final synthetic c:Lh1/K;


# direct methods
.method public constructor <init>(Li1/T;Lh1/K;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x1010
        }
        names = {
            "val$workManager",
            "val$querySpec"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ls1/B$e;->b:Li1/T;

    .line 2
    .line 3
    iput-object p2, p0, Ls1/B$e;->c:Lh1/K;

    .line 4
    .line 5
    invoke-direct {p0}, Ls1/B;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic g()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ls1/B$e;->h()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lh1/I;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls1/B$e;->b:Li1/T;

    .line 2
    .line 3
    invoke-virtual {v0}, Li1/T;->S()Landroidx/work/impl/WorkDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->T()Lr1/g;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Ls1/B$e;->c:Lh1/K;

    .line 12
    .line 13
    invoke-static {v1}, Ls1/y;->b(Lh1/K;)LY0/h;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v0, v1}, Lr1/g;->b(LY0/h;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, Lr1/w;->A:Lp/a;

    .line 22
    .line 23
    invoke-interface {v1, v0}, Lp/a;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Ljava/util/List;

    .line 28
    .line 29
    return-object v0
.end method
