.class public abstract Li4/b;
.super Li4/h;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Li4/h<",
        "TT;",
        "Li4/a;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Li4/h;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public abstract m(Li4/a;Ljava/lang/Object;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Li4/a;",
            "TT;)V"
        }
    .end annotation
.end method

.method public o(Landroid/view/ViewGroup;)Li4/a;
    .locals 1
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Li4/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Li4/h;->f(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Li4/a;-><init>(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Li4/b;->s(Li4/a;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public s(Li4/a;)V
    .locals 0
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    return-void
.end method
