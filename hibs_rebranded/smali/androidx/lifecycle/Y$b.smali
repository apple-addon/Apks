.class public final Landroidx/lifecycle/Y$b;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/Y;->c(Landroidx/lifecycle/LiveData;Lyc/l;)Landroidx/lifecycle/LiveData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/l<",
        "TX;",
        "Lac/T0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/lifecycle/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/E<",
            "TY;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "TX;TY;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/lifecycle/E;Lyc/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/E<",
            "TY;>;",
            "Lyc/l<",
            "TX;TY;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/lifecycle/Y$b;->a:Landroidx/lifecycle/E;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/lifecycle/Y$b;->b:Lyc/l;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TX;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/Y$b;->a:Landroidx/lifecycle/E;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/lifecycle/Y$b;->b:Lyc/l;

    .line 4
    .line 5
    invoke-interface {v1, p1}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Landroidx/lifecycle/G;->r(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/lifecycle/Y$b;->c(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 5
    .line 6
    return-object p1
.end method
