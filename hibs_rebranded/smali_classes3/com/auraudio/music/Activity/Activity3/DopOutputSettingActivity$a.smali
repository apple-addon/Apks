.class public Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity;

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
    const/4 p1, 0x1

    .line 2
    if-eqz p3, :cond_2

    .line 3
    .line 4
    const/4 p2, 0x2

    .line 5
    if-eq p3, p1, :cond_1

    .line 6
    .line 7
    if-eq p3, p2, :cond_0

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/16 p1, 0x8

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_1
    const/4 p1, 0x2

    .line 15
    :cond_2
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    sget-object p3, Lcom/auraudio/music/smartplayer/utils/NameString;->DOP_OUTPUT:Ljava/lang/String;

    .line 20
    .line 21
    iget-object p4, p0, Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity;

    .line 22
    .line 23
    invoke-virtual {p2, p3, p1, p4}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/SmartPlayer;->getInstance()Lcom/auraudio/music/smartplayer/SmartPlayer;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    invoke-virtual {p2, p1}, Lcom/auraudio/music/smartplayer/SmartPlayer;->setDsdMode(I)V

    .line 31
    .line 32
    .line 33
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity;)Lcom/auraudio/music/Activity/Activity3/DopOutputSettingActivity$b;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 40
    .line 41
    .line 42
    return-void
.end method
