.class public final LS1/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:LS1/L;


# direct methods
.method public constructor <init>(LS1/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS1/l;->a:LS1/L;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 1

    .line 1
    iget-object p0, p0, LS1/l;->a:LS1/L;

    .line 2
    .line 3
    invoke-virtual {p0}, Lp1/a;->d()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {p0, v0}, LJc/a;->e(Landroid/view/View;Landroidx/lifecycle/C;)V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, LS1/L;->M:Landroid/view/WindowManager;

    .line 11
    .line 12
    invoke-interface {v0, p0}, Landroid/view/WindowManager;->removeViewImmediate(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
