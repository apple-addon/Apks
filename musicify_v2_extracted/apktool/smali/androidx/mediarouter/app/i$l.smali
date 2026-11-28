.class public final Landroidx/mediarouter/app/i$l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "l"
.end annotation


# instance fields
.field public final a:Landroidx/mediarouter/app/i$l$a;

.field public final synthetic b:Landroidx/mediarouter/app/i;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/mediarouter/app/i$l;->b:Landroidx/mediarouter/app/i;

    .line 5
    .line 6
    new-instance p1, Landroidx/mediarouter/app/i$l$a;

    .line 7
    .line 8
    invoke-direct {p1, p0}, Landroidx/mediarouter/app/i$l$a;-><init>(Landroidx/mediarouter/app/i$l;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Landroidx/mediarouter/app/i$l;->a:Landroidx/mediarouter/app/i$l$a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LN4/m$g;

    .line 8
    .line 9
    sget p1, Landroidx/mediarouter/app/i;->R0:I

    .line 10
    .line 11
    invoke-virtual {p0, p2}, LN4/m$g;->j(I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public final onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/i$l;->b:Landroidx/mediarouter/app/i;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/mediarouter/app/i;->o0:LN4/m$g;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v0, Landroidx/mediarouter/app/i;->m0:Landroid/widget/SeekBar;

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/mediarouter/app/i$l;->a:Landroidx/mediarouter/app/i$l$a;

    .line 10
    .line 11
    invoke-virtual {v1, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, LN4/m$g;

    .line 19
    .line 20
    iput-object p0, v0, Landroidx/mediarouter/app/i;->o0:LN4/m$g;

    .line 21
    .line 22
    return-void
.end method

.method public final onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 2

    .line 1
    iget-object p1, p0, Landroidx/mediarouter/app/i$l;->b:Landroidx/mediarouter/app/i;

    .line 2
    .line 3
    iget-object p1, p1, Landroidx/mediarouter/app/i;->m0:Landroid/widget/SeekBar;

    .line 4
    .line 5
    iget-object p0, p0, Landroidx/mediarouter/app/i$l;->a:Landroidx/mediarouter/app/i$l$a;

    .line 6
    .line 7
    const-wide/16 v0, 0x1f4

    .line 8
    .line 9
    invoke-virtual {p1, p0, v0, v1}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method
