.class public final Landroidx/databinding/ViewDataBinding$h;
.super Landroidx/databinding/h$a;
.source "MusicApp"

# interfaces
.implements Landroidx/databinding/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/databinding/ViewDataBinding;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/databinding/h$a;",
        "Landroidx/databinding/l<",
        "Landroidx/databinding/h;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroidx/databinding/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/databinding/q<",
            "Landroidx/databinding/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/databinding/ViewDataBinding;ILjava/lang/ref/ReferenceQueue;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/databinding/ViewDataBinding;",
            "I",
            "Ljava/lang/ref/ReferenceQueue<",
            "Landroidx/databinding/ViewDataBinding;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Landroidx/databinding/h$a;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroidx/databinding/q;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2, p0, p3}, Landroidx/databinding/q;-><init>(Landroidx/databinding/ViewDataBinding;ILandroidx/databinding/l;Ljava/lang/ref/ReferenceQueue;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/databinding/ViewDataBinding$h;->a:Landroidx/databinding/q;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(ILandroidx/databinding/h;)V
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding$h;->a:Landroidx/databinding/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/databinding/ViewDataBinding;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/databinding/q;->a()Z

    .line 12
    .line 13
    .line 14
    :cond_0
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget-object v1, p0, Landroidx/databinding/q;->c:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Landroidx/databinding/h;

    .line 20
    .line 21
    if-eq v1, p2, :cond_2

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_2
    iget-boolean v1, v0, Landroidx/databinding/ViewDataBinding;->H:Z

    .line 25
    .line 26
    if-nez v1, :cond_3

    .line 27
    .line 28
    iget p0, p0, Landroidx/databinding/q;->b:I

    .line 29
    .line 30
    invoke-virtual {v0, p0, p1, p2}, Landroidx/databinding/ViewDataBinding;->S(IILjava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_3

    .line 35
    .line 36
    invoke-virtual {v0}, Landroidx/databinding/ViewDataBinding;->b0()V

    .line 37
    .line 38
    .line 39
    :cond_3
    :goto_0
    return-void
.end method

.method public final addListener(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/databinding/h;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Landroidx/databinding/h;->addOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final removeListener(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroidx/databinding/h;

    .line 2
    .line 3
    invoke-interface {p1, p0}, Landroidx/databinding/h;->removeOnPropertyChangedCallback(Landroidx/databinding/h$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setLifecycleOwner(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    return-void
.end method
