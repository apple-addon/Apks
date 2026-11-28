.class public LP6/b0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:LP6/b0;


# direct methods
.method public constructor <init>(LP6/b0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/b0$b;->a:LP6/b0;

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
    iget-object p1, p0, LP6/b0$b;->a:LP6/b0;

    .line 2
    .line 3
    invoke-static {p1, p2}, LP6/b0;->g(LP6/b0;I)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LP6/b0$b;->a:LP6/b0;

    .line 7
    .line 8
    invoke-static {p1, p2}, LP6/b0;->h(LP6/b0;I)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, LP6/b0$b;->a:LP6/b0;

    .line 22
    .line 23
    invoke-static {p1}, LP6/b0;->i(LP6/b0;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/b0$b;->a:LP6/b0;

    .line 2
    .line 3
    invoke-static {p1}, LP6/b0;->j(LP6/b0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/b0$b;->a:LP6/b0;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {v0, p1}, LP6/b0;->k(LP6/b0;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
