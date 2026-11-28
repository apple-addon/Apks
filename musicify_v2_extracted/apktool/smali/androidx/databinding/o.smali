.class public final Landroidx/databinding/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public final synthetic a:Landroidx/databinding/ViewDataBinding;


# direct methods
.method public constructor <init>(Landroidx/databinding/ViewDataBinding;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/databinding/o;->a:Landroidx/databinding/ViewDataBinding;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final doFrame(J)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/databinding/o;->a:Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/databinding/ViewDataBinding;->a:Landroidx/databinding/ViewDataBinding$e;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/databinding/ViewDataBinding$e;->run()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
