.class public Ls1/n;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lf/c0;
    value = {
        .enum Lf/c0$a;->b:Lf/c0$a;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Landroidx/lifecycle/LiveData;Lp/a;Lu1/c;)Landroidx/lifecycle/LiveData;
    .locals 3
    .param p0    # Landroidx/lifecycle/LiveData;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p1    # Lp/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lu1/c;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "LambdaLast"
        }
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x10,
            0x10
        }
        names = {
            "inputLiveData",
            "mappingMethod",
            "workTaskExecutor"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<In:",
            "Ljava/lang/Object;",
            "Out:",
            "Ljava/lang/Object;",
            ">(",
            "Landroidx/lifecycle/LiveData<",
            "TIn;>;",
            "Lp/a<",
            "TIn;TOut;>;",
            "Lu1/c;",
            ")",
            "Landroidx/lifecycle/LiveData<",
            "TOut;>;"
        }
    .end annotation

    .annotation build Lf/O;
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroidx/lifecycle/E;

    .line 7
    .line 8
    invoke-direct {v1}, Landroidx/lifecycle/E;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v2, Ls1/n$a;

    .line 12
    .line 13
    invoke-direct {v2, p2, v0, p1, v1}, Ls1/n$a;-><init>(Lu1/c;Ljava/lang/Object;Lp/a;Landroidx/lifecycle/E;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1, p0, v2}, Landroidx/lifecycle/E;->s(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/H;)V

    .line 17
    .line 18
    .line 19
    return-object v1
.end method
