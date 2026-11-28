.class public Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;->v3(Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;)[I

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    aget p1, p1, p3

    .line 8
    .line 9
    const/4 p2, 0x1

    .line 10
    if-ne p1, p2, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

    .line 13
    .line 14
    invoke-static {p1, p3}, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;->w3(Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;I)I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getUacSampleBit()I

    .line 23
    .line 24
    .line 25
    move-result p3

    .line 26
    if-eq p1, p3, :cond_1

    .line 27
    .line 28
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    invoke-virtual {p3, p1, p2}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setUacSampleBit(IZ)V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

    .line 36
    .line 37
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;)Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$d;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/UsbSampleBitSettingActivity;

    .line 46
    .line 47
    const p2, 0x7f130471

    .line 48
    .line 49
    .line 50
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;I)V

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    return-void
.end method
