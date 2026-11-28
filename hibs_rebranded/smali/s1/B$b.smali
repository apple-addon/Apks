.class public Ls1/B$b;
.super Ls1/B;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls1/B;->c(Li1/T;Ljava/util/UUID;)Ls1/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ls1/B<",
        "Lh1/I;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Li1/T;

.field public final synthetic c:Ljava/util/UUID;


# direct methods
.method public constructor <init>(Li1/T;Ljava/util/UUID;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x1010
        }
        names = {
            "val$workManager",
            "val$id"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ls1/B$b;->b:Li1/T;

    .line 2
    .line 3
    iput-object p2, p0, Ls1/B$b;->c:Ljava/util/UUID;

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
    invoke-virtual {p0}, Ls1/B$b;->h()Lh1/I;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h()Lh1/I;
    .locals 2

    .line 1
    iget-object v0, p0, Ls1/B$b;->b:Li1/T;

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
    iget-object v1, p0, Ls1/B$b;->c:Ljava/util/UUID;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v0, v1}, Lr1/x;->j(Ljava/lang/String;)Lr1/w$c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lr1/w$c;->S()Lh1/I;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v0, 0x0

    .line 29
    :goto_0
    return-object v0
.end method
