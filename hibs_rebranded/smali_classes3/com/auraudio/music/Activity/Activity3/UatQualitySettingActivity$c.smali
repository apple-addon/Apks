.class public Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;->v3(Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eq p3, p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;

    .line 10
    .line 11
    invoke-static {p1, p3}, Lcom/hiby/music/sdk/uat/SmartUAT;->setQuality(Landroid/content/Context;I)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;->w3(Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;)Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity$b;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    new-instance p2, Ljava/lang/StringBuilder;

    .line 38
    .line 39
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 40
    .line 41
    .line 42
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;

    .line 43
    .line 44
    const p5, 0x7f130131

    .line 45
    .line 46
    .line 47
    invoke-virtual {p4, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p4

    .line 51
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;

    .line 55
    .line 56
    invoke-static {p4}, Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/UatQualitySettingActivity;)Ljava/util/List;

    .line 57
    .line 58
    .line 59
    move-result-object p4

    .line 60
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showUiToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    return-void
.end method
