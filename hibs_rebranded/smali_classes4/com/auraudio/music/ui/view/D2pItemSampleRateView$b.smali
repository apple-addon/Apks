.class public Lcom/auraudio/music/ui/view/D2pItemSampleRateView$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->d(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/auraudio/music/ui/view/D2pItemSampleRateView;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$b;->b:Lcom/auraudio/music/ui/view/D2pItemSampleRateView;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$b;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$b;->b:Lcom/auraudio/music/ui/view/D2pItemSampleRateView;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->b(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iget-object p4, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$b;->b:Lcom/auraudio/music/ui/view/D2pItemSampleRateView;

    .line 20
    .line 21
    invoke-static {p4}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->c(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;)[I

    .line 22
    .line 23
    .line 24
    move-result-object p4

    .line 25
    aget p4, p4, p3

    .line 26
    .line 27
    iget-object p5, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$b;->a:Landroid/content/Context;

    .line 28
    .line 29
    invoke-virtual {p2, p1, p4, p5}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    const-string p2, "DSD"

    .line 33
    .line 34
    const-string p4, ""

    .line 35
    .line 36
    invoke-virtual {p1, p2, p4}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    const p2, 0xac44

    .line 45
    .line 46
    .line 47
    mul-int p1, p1, p2

    .line 48
    .line 49
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    iget-object p4, p0, Lcom/auraudio/music/ui/view/D2pItemSampleRateView$b;->b:Lcom/auraudio/music/ui/view/D2pItemSampleRateView;

    .line 54
    .line 55
    invoke-static {p4}, Lcom/auraudio/music/ui/view/D2pItemSampleRateView;->c(Lcom/auraudio/music/ui/view/D2pItemSampleRateView;)[I

    .line 56
    .line 57
    .line 58
    move-result-object p4

    .line 59
    aget p3, p4, p3

    .line 60
    .line 61
    invoke-virtual {p2, p1, p3}, Lcom/hiby/music/sdk/SmartAv;->native_setDsd2pcmSampleRate(II)V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;)V"
        }
    .end annotation

    return-void
.end method
