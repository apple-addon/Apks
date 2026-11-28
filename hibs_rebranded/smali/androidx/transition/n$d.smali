.class public Landroidx/transition/n$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/transition/F$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/n;->G(Landroidx/fragment/app/Fragment;Ljava/lang/Object;LY/e;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Runnable;

.field public final synthetic b:Landroidx/transition/n;


# direct methods
.method public constructor <init>(Landroidx/transition/n;Ljava/lang/Runnable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/transition/n$d;->b:Landroidx/transition/n;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/transition/n$d;->a:Ljava/lang/Runnable;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public synthetic k(Landroidx/transition/F;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/transition/J;->a(Landroidx/transition/F$j;Landroidx/transition/F;Z)V

    return-void
.end method

.method public synthetic n(Landroidx/transition/F;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Landroidx/transition/J;->b(Landroidx/transition/F$j;Landroidx/transition/F;Z)V

    return-void
.end method

.method public onTransitionCancel(Landroidx/transition/F;)V
    .locals 0
    .param p1    # Landroidx/transition/F;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public onTransitionEnd(Landroidx/transition/F;)V
    .locals 0
    .param p1    # Landroidx/transition/F;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Landroidx/transition/n$d;->a:Ljava/lang/Runnable;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onTransitionPause(Landroidx/transition/F;)V
    .locals 0
    .param p1    # Landroidx/transition/F;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public onTransitionResume(Landroidx/transition/F;)V
    .locals 0
    .param p1    # Landroidx/transition/F;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public onTransitionStart(Landroidx/transition/F;)V
    .locals 0
    .param p1    # Landroidx/transition/F;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method
