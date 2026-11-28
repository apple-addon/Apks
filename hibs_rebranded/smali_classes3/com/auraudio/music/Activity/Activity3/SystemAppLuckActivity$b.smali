.class public Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic a()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->d()V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->c()V

    return-void
.end method

.method public static synthetic d()V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final synthetic c()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 2
    .line 3
    const/16 v1, 0x14c

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->requestSettingCanDrawOverlays(Landroid/app/Activity;I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 6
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
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/4 p2, 0x0

    .line 4
    const/16 p4, 0x1d

    .line 5
    .line 6
    if-lt p1, p4, :cond_0

    .line 7
    .line 8
    const/4 p5, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p5, 0x0

    .line 11
    :goto_0
    if-lt p1, p4, :cond_1

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 14
    .line 15
    invoke-static {p1}, LB4/t4;->a(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    :cond_1
    if-eqz p5, :cond_2

    .line 20
    .line 21
    if-nez p2, :cond_2

    .line 22
    .line 23
    if-nez p3, :cond_2

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 26
    .line 27
    const p1, 0x7f1302f1

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 35
    .line 36
    const p2, 0x7f1306e4

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 44
    .line 45
    const p2, 0x7f1300ec

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    new-instance v4, LB4/x4;

    .line 53
    .line 54
    invoke-direct {v4, p0}, LB4/x4;-><init>(Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;)V

    .line 55
    .line 56
    .line 57
    new-instance v5, LB4/y4;

    .line 58
    .line 59
    invoke-direct {v5}, LB4/y4;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-static/range {v0 .. v5}, Lcom/auraudio/music/tools/OptionMenuUtils;->showConfirmDialog(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_2
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    sget-object p2, Lcom/auraudio/music/smartplayer/utils/NameString;->SYSTEM_APP:Ljava/lang/String;

    .line 71
    .line 72
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 73
    .line 74
    invoke-virtual {p1, p2, p3, p4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 75
    .line 76
    .line 77
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;->x3(Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;)Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$a;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 84
    .line 85
    .line 86
    :goto_1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    invoke-static {p1}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_3

    .line 95
    .line 96
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    new-instance p2, Ljava/lang/StringBuilder;

    .line 101
    .line 102
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    .line 104
    .line 105
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 106
    .line 107
    const p5, 0x7f130131

    .line 108
    .line 109
    .line 110
    invoke-virtual {p4, p5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p4

    .line 114
    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity$b;->a:Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;

    .line 118
    .line 119
    invoke-static {p4}, Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;->y3(Lcom/auraudio/music/Activity/Activity3/SystemAppLuckActivity;)Ljava/util/List;

    .line 120
    .line 121
    .line 122
    move-result-object p4

    .line 123
    invoke-interface {p4, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p3

    .line 127
    check-cast p3, Ljava/lang/String;

    .line 128
    .line 129
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showUiToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_3
    return-void
.end method
