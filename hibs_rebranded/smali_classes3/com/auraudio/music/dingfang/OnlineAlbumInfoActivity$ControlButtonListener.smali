.class Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ControlButtonListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x7f0a0122

    .line 6
    .line 7
    .line 8
    if-ne v0, v1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const v1, 0x7f0a05ff

    .line 21
    .line 22
    .line 23
    if-ne v0, v1, :cond_1

    .line 24
    .line 25
    new-instance p1, Landroid/content/Intent;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 28
    .line 29
    const-class v1, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 30
    .line 31
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 32
    .line 33
    .line 34
    const-string v0, "extra_search_type"

    .line 35
    .line 36
    const/4 v1, 0x6

    .line 37
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 43
    .line 44
    .line 45
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    const v0, 0x7f0a05fa

    .line 56
    .line 57
    .line 58
    if-ne p1, v0, :cond_2

    .line 59
    .line 60
    iget-object p1, p0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;->this$0:Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity;

    .line 61
    .line 62
    new-instance v0, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener$1;

    .line 63
    .line 64
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener$1;-><init>(Lcom/auraudio/music/dingfang/OnlineAlbumInfoActivity$ControlButtonListener;)V

    .line 65
    .line 66
    .line 67
    const/4 v1, 0x0

    .line 68
    invoke-static {p1, v1, v0}, Lcom/auraudio/music/dingfang/DingFanTipsManager;->isLogin(Landroid/app/Activity;ZLcom/auraudio/music/smartplayer/user/Callback;)V

    .line 69
    .line 70
    .line 71
    :cond_2
    :goto_0
    return-void
.end method
