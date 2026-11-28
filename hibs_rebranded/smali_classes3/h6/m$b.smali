.class public Lh6/m$b;
.super Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh6/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:Lh6/m$c;

.field public final synthetic b:Lh6/m;


# direct methods
.method public constructor <init>(Lh6/m;Lh6/m$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/m$b;->b:Lh6/m;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lh6/m$b;->a:Lh6/m$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onLoading(JJ)V
    .locals 7

    .line 1
    const-wide/16 v0, 0xa

    .line 2
    .line 3
    mul-long v2, p1, v0

    .line 4
    .line 5
    const-wide/16 v4, 0x400

    .line 6
    .line 7
    div-long/2addr v2, v4

    .line 8
    div-long/2addr v2, v4

    .line 9
    long-to-double v2, v2

    .line 10
    mul-long v0, v0, p3

    .line 11
    .line 12
    div-long/2addr v0, v4

    .line 13
    div-long/2addr v0, v4

    .line 14
    long-to-double v0, v0

    .line 15
    new-instance v4, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-wide/high16 v5, 0x4024000000000000L    # 10.0

    .line 21
    .line 22
    div-double/2addr v2, v5

    .line 23
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v2, "M/"

    .line 27
    .line 28
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    div-double/2addr v0, v5

    .line 32
    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, "M"

    .line 36
    .line 37
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, Lh6/m$b;->a:Lh6/m$c;

    .line 45
    .line 46
    iget-object v1, v1, Lh6/m$c;->d:Landroid/widget/ProgressBar;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lh6/m$b;->a:Lh6/m$c;

    .line 53
    .line 54
    iget-object v1, v1, Lh6/m$c;->d:Landroid/widget/ProgressBar;

    .line 55
    .line 56
    div-long/2addr p1, p3

    .line 57
    long-to-int p2, p1

    .line 58
    invoke-virtual {v1, p2}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, Lh6/m$b;->a:Lh6/m$c;

    .line 62
    .line 63
    iget-object p1, p1, Lh6/m$c;->b:Landroid/widget/TextView;

    .line 64
    .line 65
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lh6/m$b;->a:Lh6/m$c;

    .line 69
    .line 70
    iget-object p1, p1, Lh6/m$c;->b:Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public onStop()V
    .locals 2

    .line 1
    iget-object v0, p0, Lh6/m$b;->a:Lh6/m$c;

    .line 2
    .line 3
    iget-object v0, v0, Lh6/m$c;->d:Landroid/widget/ProgressBar;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lh6/m$b;->a:Lh6/m$c;

    .line 10
    .line 11
    iget-object v0, v0, Lh6/m$c;->b:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
