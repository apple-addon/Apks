.class public Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/view/SeekbarView$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:Landroid/widget/TextView;

.field public d:Ljava/lang/String;

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public final synthetic i:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;IILandroid/widget/TextView;Ljava/lang/String;III)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->i:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/16 p1, 0x14

    .line 7
    .line 8
    iput p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->g:I

    .line 9
    .line 10
    iput p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->a:I

    .line 11
    .line 12
    iput p3, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->b:I

    .line 13
    .line 14
    iput-object p4, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->c:Landroid/widget/TextView;

    .line 15
    .line 16
    iput-object p5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->d:Ljava/lang/String;

    .line 17
    .line 18
    iput p6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->e:I

    .line 19
    .line 20
    iput p7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->f:I

    .line 21
    .line 22
    iput p8, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->h:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/ui/view/SeekbarView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public b(Lcom/auraudio/music/ui/view/SeekBarGroup;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->i:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->s4()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public c(Z)V
    .locals 0

    .line 1
    return-void
.end method

.method public d(Lcom/auraudio/music/ui/view/SeekbarView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public e(Lcom/auraudio/music/ui/view/SeekbarView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public f(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->i:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->a:I

    .line 6
    .line 7
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->H3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public g(Lcom/auraudio/music/ui/view/SeekbarView;I)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->i:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->D3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-le p2, v0, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->i:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 10
    .line 11
    invoke-static {p2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->D3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    :cond_0
    move v5, p2

    .line 16
    new-instance p2, Ljava/lang/StringBuilder;

    .line 17
    .line 18
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->d:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, ":"

    .line 27
    .line 28
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->i:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->E3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;)I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    sub-int v0, v5, v0

    .line 38
    .line 39
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    iget-object p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->c:Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {p2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    iget p2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->g:I

    .line 52
    .line 53
    if-eq v5, p2, :cond_1

    .line 54
    .line 55
    iput v5, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->g:I

    .line 56
    .line 57
    iget-object v0, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->i:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 58
    .line 59
    iget v1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->b:I

    .line 60
    .line 61
    iget-object v2, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->c:Landroid/widget/TextView;

    .line 62
    .line 63
    iget v6, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->e:I

    .line 64
    .line 65
    iget v7, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->f:I

    .line 66
    .line 67
    iget v8, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->h:I

    .line 68
    .line 69
    move-object v4, p1

    .line 70
    invoke-static/range {v0 .. v8}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->F3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;ILandroid/widget/TextView;Ljava/lang/String;Lcom/auraudio/music/ui/view/SeekbarView;IIII)V

    .line 71
    .line 72
    .line 73
    :cond_1
    iget p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->b:I

    .line 74
    .line 75
    const/16 p2, 0x9

    .line 76
    .line 77
    if-ne p1, p2, :cond_2

    .line 78
    .line 79
    iget-object p1, p0, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity$k;->i:Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;

    .line 80
    .line 81
    const/4 p2, 0x0

    .line 82
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;->G3(Lcom/auraudio/music/Activity/SlidingRowPeakingActivity;Z)Z

    .line 83
    .line 84
    .line 85
    :cond_2
    return-void
.end method
