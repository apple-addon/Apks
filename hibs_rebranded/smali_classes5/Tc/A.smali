.class public final LTc/A;
.super LTc/g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "LTc/g<",
        "TE;>;"
    }
.end annotation


# instance fields
.field public final e:Ljc/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljc/d<",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljc/g;LTc/d;Lyc/p;)V
    .locals 1
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LTc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lyc/p;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljc/g;",
            "LTc/d<",
            "TE;>;",
            "Lyc/p<",
            "-",
            "LTc/D<",
            "-TE;>;-",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, LTc/g;-><init>(Ljc/g;LTc/d;Z)V

    .line 3
    .line 4
    .line 5
    invoke-static {p3, p0, p0}, Llc/b;->c(Lyc/p;Ljava/lang/Object;Ljc/d;)Ljc/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, LTc/A;->e:Ljc/d;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public f1()V
    .locals 1

    .line 1
    iget-object v0, p0, LTc/A;->e:Ljc/d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lad/a;->c(Ljc/d;Ljc/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o()LTc/F;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LTc/F<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    invoke-virtual {p0}, LTc/g;->E1()LTc/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, LTc/d;->o()LTc/F;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, LRc/U0;->start()Z

    .line 10
    .line 11
    .line 12
    return-object v0
.end method
