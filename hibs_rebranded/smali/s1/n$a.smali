.class public Ls1/n$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/H;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls1/n;->a(Landroidx/lifecycle/LiveData;Lp/a;Lu1/c;)Landroidx/lifecycle/LiveData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/H<",
        "TIn;>;"
    }
.end annotation


# instance fields
.field public a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TOut;"
        }
    .end annotation
.end field

.field public final synthetic b:Lu1/c;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lp/a;

.field public final synthetic e:Landroidx/lifecycle/E;


# direct methods
.method public constructor <init>(Lu1/c;Ljava/lang/Object;Lp/a;Landroidx/lifecycle/E;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1010,
            0x1010,
            0x1010,
            0x1010
        }
        names = {
            "val$workTaskExecutor",
            "val$lock",
            "val$mappingMethod",
            "val$outputLiveData"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ls1/n$a;->b:Lu1/c;

    .line 2
    .line 3
    iput-object p2, p0, Ls1/n$a;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Ls1/n$a;->d:Lp/a;

    .line 6
    .line 7
    iput-object p4, p0, Ls1/n$a;->e:Landroidx/lifecycle/E;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-object p1, p0, Ls1/n$a;->a:Ljava/lang/Object;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public e(Ljava/lang/Object;)V
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "input"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TIn;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Ls1/n$a;->b:Lu1/c;

    .line 2
    .line 3
    new-instance v1, Ls1/n$a$a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Ls1/n$a$a;-><init>(Ls1/n$a;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lu1/c;->d(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
