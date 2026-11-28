.class Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->onSuccessLocal(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

.field final synthetic val$lcoal:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;->val$lcoal:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Landroid/app/Activity;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 18
    .line 19
    iget-object v1, v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 20
    .line 21
    new-instance v2, LE5/c;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;->val$lcoal:Ljava/util/List;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/Display;->getHeight()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object v4, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 30
    .line 31
    iget-object v4, v4, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 32
    .line 33
    invoke-static {v4}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    invoke-interface {v4}, Lt5/N$a;->o1()Lm4/b;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    iget-object v5, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 42
    .line 43
    iget-object v5, v5, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 44
    .line 45
    invoke-static {v5}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-interface {v5}, Lt5/N$a;->f2()Lm4/d;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-direct {v2, v3, v0, v4, v5}, LE5/c;-><init>(Ljava/util/List;ILm4/b;Lm4/d;)V

    .line 54
    .line 55
    .line 56
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$302(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;LE5/c;)LE5/c;

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 60
    .line 61
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 62
    .line 63
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$2;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 68
    .line 69
    iget-object v1, v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 70
    .line 71
    invoke-static {v1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$300(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)LE5/c;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-interface {v0, v1}, Lt5/N$a;->L0(LE5/c;)V

    .line 76
    .line 77
    .line 78
    return-void
.end method
