.class public final Landroidx/mediarouter/app/q$j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public final synthetic a:Landroidx/mediarouter/app/q;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/mediarouter/app/q$j;->a:Landroidx/mediarouter/app/q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 0

    .line 1
    if-eqz p3, :cond_2

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LN4/m$g;

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/mediarouter/app/q$j;->a:Landroidx/mediarouter/app/q;

    .line 10
    .line 11
    iget-object p0, p0, Landroidx/mediarouter/app/q;->X:Ljava/util/HashMap;

    .line 12
    .line 13
    iget-object p3, p1, LN4/m$g;->c:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p0, p3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Landroidx/mediarouter/app/q$f;

    .line 20
    .line 21
    if-eqz p0, :cond_1

    .line 22
    .line 23
    if-nez p2, :cond_0

    .line 24
    .line 25
    const/4 p3, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const/4 p3, 0x0

    .line 28
    :goto_0
    invoke-virtual {p0, p3}, Landroidx/mediarouter/app/q$f;->t(Z)V

    .line 29
    .line 30
    .line 31
    :cond_1
    invoke-virtual {p1, p2}, LN4/m$g;->j(I)V

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void
.end method

.method public final onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$j;->a:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/mediarouter/app/q;->Y:LN4/m$g;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/mediarouter/app/q;->T:Landroidx/mediarouter/app/q$a;

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    check-cast p1, LN4/m$g;

    .line 18
    .line 19
    iput-object p1, p0, Landroidx/mediarouter/app/q;->Y:LN4/m$g;

    .line 20
    .line 21
    return-void
.end method

.method public final onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$j;->a:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    const-wide/16 v0, 0x1f4

    .line 5
    .line 6
    iget-object p0, p0, Landroidx/mediarouter/app/q;->T:Landroidx/mediarouter/app/q$a;

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0, v1}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method
