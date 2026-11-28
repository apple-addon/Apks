.class public Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->x3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)[Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    aget-object p1, p1, p3

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 10
    .line 11
    invoke-static {p2, p1}, Lcom/auraudio/music/smartplayer/utils/ReplayGainUtil;->saveSettings(Landroid/content/Context;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->y3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;->z3(Lcom/auraudio/music/Activity/Activity3/ReplayGainSettingActivity;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
