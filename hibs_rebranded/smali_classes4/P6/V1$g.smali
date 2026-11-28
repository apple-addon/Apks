.class public LP6/V1$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/V1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "g"
.end annotation


# instance fields
.field public final synthetic a:LP6/V1;


# direct methods
.method public constructor <init>(LP6/V1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/V1$g;->a:LP6/V1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    const/4 p3, 0x1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, LP6/V1$g;->a:LP6/V1;

    .line 13
    .line 14
    iput-boolean p3, p1, LP6/V1;->x:Z

    .line 15
    .line 16
    :cond_0
    iget-object p1, p0, LP6/V1$g;->a:LP6/V1;

    .line 17
    .line 18
    invoke-static {p1}, LP6/V1;->e(LP6/V1;)Lcom/kyleduo/switchbutton/SwitchButton;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 p3, 0x0

    .line 26
    :goto_0
    invoke-virtual {p1, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, LP6/V1$g;->a:LP6/V1;

    .line 30
    .line 31
    invoke-static {p1, p2}, LP6/V1;->h(LP6/V1;I)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, LP6/V1$g;->a:LP6/V1;

    .line 35
    .line 36
    invoke-static {p1, p2}, LP6/V1;->i(LP6/V1;I)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 1

    .line 1
    iget-object p1, p0, LP6/V1$g;->a:LP6/V1;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p1, LP6/V1;->x:Z

    .line 5
    .line 6
    invoke-static {p1}, LP6/V1;->j(LP6/V1;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-static {p1}, LE5/r;->q(I)V

    .line 6
    .line 7
    .line 8
    if-lez p1, :cond_1

    .line 9
    .line 10
    invoke-static {}, LE5/r;->o()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    invoke-static {}, LE5/r;->i()LE5/r;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, LE5/r;->h()V

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-static {}, LE5/r;->i()LE5/r;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, LE5/r;->v()V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-static {}, LE5/r;->i()LE5/r;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, LE5/r;->g()V

    .line 37
    .line 38
    .line 39
    :goto_0
    invoke-static {}, LR4/i;->e()LR4/i;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {p1}, LR4/i;->u()V

    .line 44
    .line 45
    .line 46
    return-void
.end method
