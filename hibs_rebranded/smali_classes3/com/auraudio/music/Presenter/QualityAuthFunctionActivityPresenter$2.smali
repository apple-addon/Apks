.class Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->showMmqDialog()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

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
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)LP6/A;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 8
    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isInternational()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 v0, 0x1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-static {}, Lcom/auraudio/music/tools/HibyPayTool;->getInstance()Lcom/auraudio/music/tools/HibyPayTool;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    new-instance v2, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2$1;

    .line 28
    .line 29
    invoke-direct {v2, p0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2$1;-><init>(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1, v0, v2}, Lcom/auraudio/music/tools/HibyPayTool;->showInternationalChangePayDialog(Landroid/app/Activity;ZLandroid/view/View$OnClickListener;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getMobile()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    new-instance p1, Landroid/content/Intent;

    .line 53
    .line 54
    iget-object v1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 55
    .line 56
    invoke-static {v1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    const-class v2, Lcom/auraudio/music/Activity/Activity3/ChangeBindMobileActivity;

    .line 61
    .line 62
    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 63
    .line 64
    .line 65
    const-string v1, "bindTip"

    .line 66
    .line 67
    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 71
    .line 72
    invoke-static {v0}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)Landroid/app/Activity;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-virtual {v0, p1}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter$2;->this$0:Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;

    .line 81
    .line 82
    invoke-static {p1}, Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;->access$400(Lcom/auraudio/music/Presenter/QualityAuthFunctionActivityPresenter;)V

    .line 83
    .line 84
    .line 85
    :goto_0
    return-void
.end method
