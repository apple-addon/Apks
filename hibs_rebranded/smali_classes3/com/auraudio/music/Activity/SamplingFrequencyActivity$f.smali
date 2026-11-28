.class public Lcom/auraudio/music/Activity/SamplingFrequencyActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/SamplingFrequencyActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$f;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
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
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;

    .line 6
    .line 7
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->nonsupport_sampling:Landroid/widget/TextView;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->isShown()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$f;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->w3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->defaultSampling:[Ljava/lang/String;

    .line 22
    .line 23
    aget-object p1, p1, p3

    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/Activity/SamplingFrequencyActivity$f;->a:Lcom/auraudio/music/Activity/SamplingFrequencyActivity;

    .line 26
    .line 27
    invoke-static {p2}, Lcom/auraudio/music/Activity/SamplingFrequencyActivity;->w3(Lcom/auraudio/music/Activity/SamplingFrequencyActivity;)Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    invoke-virtual {p2, p1}, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->setSelect(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    if-eqz p2, :cond_0

    .line 43
    .line 44
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    invoke-virtual {p2}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    invoke-virtual {p2, p1}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->forceSampleRate(I)V

    .line 57
    .line 58
    .line 59
    :cond_0
    return-void
.end method
