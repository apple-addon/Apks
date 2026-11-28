.class public final Landroidx/mediarouter/app/q$h$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/mediarouter/app/q$h;->w(Landroid/view/View;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/mediarouter/app/q$h;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/q$h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/mediarouter/app/q$h$b;->a:Landroidx/mediarouter/app/q$h;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$h$b;->a:Landroidx/mediarouter/app/q$h;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-boolean p1, p0, Landroidx/mediarouter/app/q;->a0:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/mediarouter/app/q;->n()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final onAnimationRepeat(Landroid/view/animation/Animation;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onAnimationStart(Landroid/view/animation/Animation;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$h$b;->a:Landroidx/mediarouter/app/q$h;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Landroidx/mediarouter/app/q;->a0:Z

    .line 7
    .line 8
    return-void
.end method
