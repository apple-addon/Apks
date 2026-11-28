.class public final Lׅ/dr0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

.field public final B:Lׅ/t0;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/dr0;->A:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 5
    .line 6
    new-instance p1, Lׅ/t0;

    .line 7
    .line 8
    const/16 v0, 0xe

    .line 9
    .line 10
    invoke-direct {p1, v0, p0}, Lׅ/t0;-><init>(ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, Lׅ/dr0;->B:Lׅ/t0;

    .line 14
    .line 15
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
    move-result-object p1

    .line 7
    check-cast p1, Lׅ/tr0;

    .line 8
    .line 9
    invoke-virtual {p1, p2}, Lׅ/tr0;->у(I)V

    .line 10
    .line 11
    .line 12
    iget-object p3, p0, Lׅ/dr0;->A:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 13
    .line 14
    iget-object p3, p3, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->v:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {p3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p3

    .line 20
    check-cast p3, Landroid/widget/TextView;

    .line 21
    .line 22
    if-eqz p3, :cond_0

    .line 23
    .line 24
    invoke-static {p1, p2}, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->К(Lׅ/tr0;I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public final onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/dr0;->A:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->t:Lׅ/tr0;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object v1, v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->q:Landroid/widget/SeekBar;

    .line 8
    .line 9
    iget-object v2, p0, Lׅ/dr0;->B:Lׅ/t0;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Lׅ/tr0;

    .line 19
    .line 20
    iput-object p1, v0, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->t:Lׅ/tr0;

    .line 21
    .line 22
    return-void
.end method

.method public final onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lׅ/dr0;->A:Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/maxmpz/audioplayer/dialogs/MediaRouteControllerActivity;->q:Landroid/widget/SeekBar;

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/dr0;->B:Lׅ/t0;

    .line 6
    .line 7
    const-wide/16 v1, 0x1f4

    .line 8
    .line 9
    invoke-virtual {p1, v0, v1, v2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method
