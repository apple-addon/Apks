.class public Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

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
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->AUTO_MATCH:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 8
    .line 9
    invoke-virtual {p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->B3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-eqz p1, :cond_1

    .line 30
    .line 31
    if-eqz p3, :cond_0

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    if-ne p3, p1, :cond_1

    .line 35
    .line 36
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    new-instance p2, Ljava/lang/StringBuilder;

    .line 41
    .line 42
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 43
    .line 44
    .line 45
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 46
    .line 47
    const p5, 0x7f130131

    .line 48
    .line 49
    .line 50
    invoke-virtual {p4, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p4

    .line 54
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$d;->a:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 58
    .line 59
    invoke-static {p4}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->B3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;

    .line 60
    .line 61
    .line 62
    move-result-object p4

    .line 63
    invoke-virtual {p4, p3}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;->getItem(I)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p3

    .line 67
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p3

    .line 71
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showUiToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
.end method
