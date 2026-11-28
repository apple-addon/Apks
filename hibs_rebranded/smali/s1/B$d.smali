.class public Ls1/B$d;
.super Ls1/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls1/B;->d(Li1/T;Ljava/lang/String;)Ls1/B;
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

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Li1/T;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x1010
        }
        names = {
            "val$workManager",
            "val$name"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ls1/B$d;->b:Li1/T;

    .line 2
    .line 3
    iput-object p2, p0, Ls1/B$d;->c:Ljava/lang/String;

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
    invoke-virtual {p0}, Ls1/B$d;->h()Ljava/util/List;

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
    iget-object v0, p0, Ls1/B$d;->b:Li1/T;

    .line 2
    .line 3
    invoke-virtual {v0}, Li1/T;->S()Landroidx/work/impl/WorkDatabase;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->X()Lr1/x;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Ls1/B$d;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-interface {v0, v1}, Lr1/x;->r(Ljava/lang/String;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sget-object v1, Lr1/w;->A:Lp/a;

    .line 18
    .line 19
    invoke-interface {v1, v0}, Lp/a;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Ljava/util/List;

    .line 24
    .line 25
    return-object v0
.end method
