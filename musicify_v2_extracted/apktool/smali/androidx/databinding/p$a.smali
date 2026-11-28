.class public final Landroidx/databinding/p$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewStub$OnInflateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/databinding/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/databinding/p;


# direct methods
.method public constructor <init>(Landroidx/databinding/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/databinding/p$a;->a:Landroidx/databinding/p;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onInflate(Landroid/view/ViewStub;Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p0, p0, Landroidx/databinding/p$a;->a:Landroidx/databinding/p;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/databinding/p;->c:Landroid/view/View;

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 6
    .line 7
    iget-object v0, v0, Landroidx/databinding/ViewDataBinding;->k:Landroidx/databinding/f;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/ViewStub;->getLayoutResource()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    sget-object v2, Landroidx/databinding/g;->a:Landroidx/databinding/DataBinderMapperImpl;

    .line 14
    .line 15
    invoke-virtual {v2, v0, p2, v1}, Landroidx/databinding/MergedDataBinderMapper;->getDataBinder(Landroidx/databinding/f;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/databinding/p;->b:Landroidx/databinding/ViewDataBinding;

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Landroidx/databinding/p;->a:Landroid/view/ViewStub;

    .line 23
    .line 24
    iget-object v1, p0, Landroidx/databinding/p;->d:Landroid/view/ViewStub$OnInflateListener;

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    invoke-interface {v1, p1, p2}, Landroid/view/ViewStub$OnInflateListener;->onInflate(Landroid/view/ViewStub;Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Landroidx/databinding/p;->d:Landroid/view/ViewStub$OnInflateListener;

    .line 32
    .line 33
    :cond_0
    iget-object p1, p0, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 34
    .line 35
    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->x()V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Landroidx/databinding/p;->e:Landroidx/databinding/ViewDataBinding;

    .line 39
    .line 40
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding;->l()V

    .line 41
    .line 42
    .line 43
    return-void
.end method
