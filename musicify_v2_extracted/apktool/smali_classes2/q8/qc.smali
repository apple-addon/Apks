.class public abstract Lq8/qc;
.super Landroidx/databinding/ViewDataBinding;
.source "MusicApp"


# instance fields
.field public final X:Lq8/S8;

.field public final Y:Lq8/lc;

.field public Z:Landroidx/lifecycle/H;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public a0:F

.field public b0:Z


# direct methods
.method public constructor <init>(Landroidx/databinding/f;Landroid/view/View;Lq8/S8;Lq8/lc;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    .line 3
    .line 4
    .line 5
    iput-object p3, p0, Lq8/qc;->X:Lq8/S8;

    .line 6
    .line 7
    iput-object p4, p0, Lq8/qc;->Y:Lq8/lc;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public abstract o0(F)V
.end method

.method public abstract p0(Z)V
.end method

.method public abstract q0(Landroidx/lifecycle/H;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/H<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation
.end method
