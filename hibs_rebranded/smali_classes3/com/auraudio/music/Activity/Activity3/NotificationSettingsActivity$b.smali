.class public Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;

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
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->NOTIFICATION_SET:Ljava/lang/String;

    .line 6
    .line 7
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;

    .line 8
    .line 9
    invoke-virtual {p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;->w3(Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;)Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity$a;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 19
    .line 20
    .line 21
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    new-instance p2, LJ4/r;

    .line 26
    .line 27
    sget p4, LJ4/r;->b:I

    .line 28
    .line 29
    invoke-direct {p2, p4}, LJ4/r;-><init>(I)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p2}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_0

    .line 44
    .line 45
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance p2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 52
    .line 53
    .line 54
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;

    .line 55
    .line 56
    const p5, 0x7f130131

    .line 57
    .line 58
    .line 59
    invoke-virtual {p4, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p4

    .line 63
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;

    .line 67
    .line 68
    invoke-static {p4}, Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;->x3(Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object p4

    .line 72
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p4

    .line 76
    check-cast p4, Ljava/lang/String;

    .line 77
    .line 78
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showUiToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 89
    .line 90
    const/16 p2, 0x21

    .line 91
    .line 92
    if-lt p1, p2, :cond_1

    .line 93
    .line 94
    const/4 p1, 0x2

    .line 95
    if-gt p3, p1, :cond_1

    .line 96
    .line 97
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/NotificationSettingsActivity;

    .line 102
    .line 103
    invoke-virtual {p1, p2}, LJ4/p;->l(Landroid/app/Activity;)V

    .line 104
    .line 105
    .line 106
    :cond_1
    return-void
.end method
