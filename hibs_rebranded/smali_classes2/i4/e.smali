.class public Li4/e;
.super Li4/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Li4/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Li4/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public d:I
    .annotation build Lf/J;
    .end annotation
.end field

.field public e:Li4/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Li4/e$a<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(II)V
    .locals 1
    .param p1    # I
        .annotation build Lf/J;
        .end annotation
    .end param

    .line 1
    new-instance v0, Li4/d;

    invoke-direct {v0, p2}, Li4/d;-><init>(I)V

    invoke-direct {p0, p1, v0}, Li4/e;-><init>(ILi4/e$a;)V

    return-void
.end method

.method public constructor <init>(ILi4/e$a;)V
    .locals 0
    .param p1    # I
        .annotation build Lf/J;
        .end annotation
    .end param
    .param p2    # Li4/e$a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Li4/e$a<",
            "TT;>;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Li4/c;-><init>()V

    .line 3
    iput p1, p0, Li4/e;->d:I

    .line 4
    iput-object p2, p0, Li4/e;->e:Li4/e$a;

    return-void
.end method

.method public static synthetic u(ILandroidx/databinding/ViewDataBinding;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Li4/e;->v(ILandroidx/databinding/ViewDataBinding;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(ILandroidx/databinding/ViewDataBinding;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0, p2}, Landroidx/databinding/ViewDataBinding;->Z0(ILjava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public e()I
    .locals 1

    .line 1
    iget v0, p0, Li4/e;->d:I

    .line 2
    .line 3
    return v0
.end method

.method public t(Landroidx/databinding/ViewDataBinding;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/databinding/ViewDataBinding;",
            "TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Li4/e;->e:Li4/e$a;

    .line 2
    .line 3
    invoke-interface {v0, p1, p2}, Li4/e$a;->a(Landroidx/databinding/ViewDataBinding;Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
