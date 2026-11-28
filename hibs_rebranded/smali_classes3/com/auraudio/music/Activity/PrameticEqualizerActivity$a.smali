.class public Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/PrameticEqualizerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:LE4/a;

.field public b:I

.field public c:Landroid/widget/TextView;

.field public d:Ljava/lang/String;

.field public final synthetic e:Lcom/auraudio/music/Activity/PrameticEqualizerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/PrameticEqualizerActivity;LE4/a;ILandroid/widget/TextView;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;->e:Lcom/auraudio/music/Activity/PrameticEqualizerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;->a:LE4/a;

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;->b:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;->c:Landroid/widget/TextView;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;->d:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;D)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/ui/widgets/ZeroPointSeekBar;->getValue()D

    .line 2
    .line 3
    .line 4
    move-result-wide p1

    .line 5
    double-to-float p1, p1

    .line 6
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    iget p3, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;->b:I

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;->a:LE4/a;

    .line 13
    .line 14
    invoke-virtual {v0}, LE4/a;->c()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p2, p3, v0, p1}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoFloat(ILjava/lang/String;F)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;->c:Landroid/widget/TextView;

    .line 22
    .line 23
    new-instance p3, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$a;->d:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public b()V
    .locals 0

    .line 1
    return-void
.end method

.method public c()V
    .locals 0

    .line 1
    return-void
.end method
