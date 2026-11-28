.class public Li6/f$b;
.super Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li6/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public a:Li6/f$d;

.field public final synthetic b:Li6/f;


# direct methods
.method public constructor <init>(Li6/f;Li6/f$d;)V
    .locals 0

    .line 2
    iput-object p1, p0, Li6/f$b;->b:Li6/f;

    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;-><init>()V

    .line 3
    iput-object p2, p0, Li6/f$b;->a:Li6/f$d;

    return-void
.end method

.method public synthetic constructor <init>(Li6/f;Li6/f$d;Li6/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Li6/f$b;-><init>(Li6/f;Li6/f$d;)V

    return-void
.end method


# virtual methods
.method public onCompleted()V
    .locals 3

    .line 1
    iget-object v0, p0, Li6/f$b;->a:Li6/f$d;

    .line 2
    .line 3
    iget-object v0, v0, Li6/f$d;->c:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Li6/f$b;->a:Li6/f$d;

    .line 14
    .line 15
    iget-object v1, v1, Li6/f$d;->c:Landroid/widget/ImageView;

    .line 16
    .line 17
    const v2, 0x7f0804e6

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Li6/f$b;->a:Li6/f$d;

    .line 24
    .line 25
    iget-object v0, v0, Li6/f$d;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 26
    .line 27
    const/4 v1, 0x4

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Li6/f$b;->a:Li6/f$d;

    .line 32
    .line 33
    iget-object v0, v0, Li6/f$d;->g:Landroid/widget/TextView;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public onErroe(Ljava/lang/String;I)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "onErroe: "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, "--code"

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string p2, "ChannelListViewAdapter"

    .line 27
    .line 28
    invoke-static {p2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Li6/f$b;->b:Li6/f;

    .line 32
    .line 33
    invoke-static {p1}, Li6/f;->c(Li6/f;)Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    const p2, 0x7f130210

    .line 38
    .line 39
    .line 40
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    iget-object p2, p0, Li6/f$b;->a:Li6/f$d;

    .line 48
    .line 49
    iget-object p2, p2, Li6/f$d;->c:Landroid/widget/ImageView;

    .line 50
    .line 51
    const v0, 0x7f0804e5

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 55
    .line 56
    .line 57
    iget-object p1, p0, Li6/f$b;->a:Li6/f$d;

    .line 58
    .line 59
    iget-object p1, p1, Li6/f$d;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 60
    .line 61
    const/4 p2, 0x4

    .line 62
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, Li6/f$b;->a:Li6/f$d;

    .line 66
    .line 67
    iget-object p1, p1, Li6/f$d;->g:Landroid/widget/TextView;

    .line 68
    .line 69
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 70
    .line 71
    .line 72
    iget-object p1, p0, Li6/f$b;->a:Li6/f$d;

    .line 73
    .line 74
    iget-object p1, p1, Li6/f$d;->c:Landroid/widget/ImageView;

    .line 75
    .line 76
    const/4 p2, 0x0

    .line 77
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 78
    .line 79
    .line 80
    return-void
.end method

.method public onLoading(JJ)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x3e8

    .line 2
    .line 3
    mul-long p1, p1, v0

    .line 4
    .line 5
    div-long/2addr p1, p3

    .line 6
    long-to-double p1, p1

    .line 7
    const-wide/high16 p3, 0x4024000000000000L    # 10.0

    .line 8
    .line 9
    div-double/2addr p1, p3

    .line 10
    iget-object p3, p0, Li6/f$b;->a:Li6/f$d;

    .line 11
    .line 12
    iget-object p3, p3, Li6/f$d;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 13
    .line 14
    const/4 p4, 0x0

    .line 15
    invoke-virtual {p3, p4}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    iget-object p3, p0, Li6/f$b;->a:Li6/f$d;

    .line 19
    .line 20
    iget-object p3, p3, Li6/f$d;->g:Landroid/widget/TextView;

    .line 21
    .line 22
    invoke-virtual {p3, p4}, Landroid/view/View;->setVisibility(I)V

    .line 23
    .line 24
    .line 25
    iget-object p3, p0, Li6/f$b;->a:Li6/f$d;

    .line 26
    .line 27
    iget-object p3, p3, Li6/f$d;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 28
    .line 29
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 30
    .line 31
    .line 32
    move-result-object p4

    .line 33
    invoke-virtual {p3, p4}, Lcom/auraudio/music/ui/widgets/ArcView;->setProgress(Ljava/lang/Double;)V

    .line 34
    .line 35
    .line 36
    iget-object p3, p0, Li6/f$b;->a:Li6/f$d;

    .line 37
    .line 38
    iget-object p3, p3, Li6/f$d;->g:Landroid/widget/TextView;

    .line 39
    .line 40
    new-instance p4, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p4, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string p1, "%"

    .line 49
    .line 50
    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 58
    .line 59
    .line 60
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Li6/f$b;->a:Li6/f$d;

    .line 2
    .line 3
    iget-object v0, v0, Li6/f$d;->c:Landroid/widget/ImageView;

    .line 4
    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStop()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Li6/f$b;->a:Li6/f$d;

    .line 6
    .line 7
    iget-object v1, v1, Li6/f$d;->c:Landroid/widget/ImageView;

    .line 8
    .line 9
    const v2, 0x7f0804e5

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Li6/f$b;->a:Li6/f$d;

    .line 16
    .line 17
    iget-object v0, v0, Li6/f$d;->f:Lcom/auraudio/music/ui/widgets/ArcView;

    .line 18
    .line 19
    const/4 v1, 0x4

    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Li6/f$b;->a:Li6/f$d;

    .line 24
    .line 25
    iget-object v0, v0, Li6/f$d;->g:Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Li6/f$b;->a:Li6/f$d;

    .line 31
    .line 32
    iget-object v0, v0, Li6/f$d;->c:Landroid/widget/ImageView;

    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    return-void
.end method
