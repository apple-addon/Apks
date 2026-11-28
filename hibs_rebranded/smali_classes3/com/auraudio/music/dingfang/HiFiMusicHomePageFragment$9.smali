.class Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->updateIndexListView(Lcom/auraudio/music/online/df/IndexInfo$Menu;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

.field final synthetic val$menu:Lcom/auraudio/music/online/df/IndexInfo$Menu;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;Lcom/auraudio/music/online/df/IndexInfo$Menu;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;->val$menu:Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;->val$menu:Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->moretype()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "Musiclist"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    new-instance p1, Landroid/content/Intent;

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2700(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/app/Activity;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    const-class v1, Lcom/auraudio/music/dingfang/OnlineMenuPlayListContentActivity;

    .line 24
    .line 25
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    new-instance p1, Landroid/content/Intent;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;->access$2800(Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;)Landroid/app/Activity;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-class v1, Lcom/auraudio/music/dingfang/OnlineMenuContentActivity;

    .line 38
    .line 39
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 40
    .line 41
    .line 42
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;->val$menu:Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuid()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const-string v1, "menuid"

    .line 49
    .line 50
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;->val$menu:Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuname()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const-string v1, "artisttype"

    .line 60
    .line 61
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;->this$0:Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment;

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMusicHomePageFragment$9;->val$menu:Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuname()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const/4 v1, 0x1

    .line 80
    invoke-virtual {p1, v0, v1, v1}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 81
    .line 82
    .line 83
    return-void
.end method
