.class Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->onSuccessOnline(Ljava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

.field final synthetic val$onlinedata:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->val$onlinedata:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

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
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 18
    .line 19
    iget-object v1, v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 20
    .line 21
    invoke-static {v1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)LE5/f;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-nez v1, :cond_0

    .line 26
    .line 27
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 28
    .line 29
    iget-object v1, v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 30
    .line 31
    new-instance v2, LE5/f;

    .line 32
    .line 33
    iget-object v3, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->val$onlinedata:Ljava/util/List;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/view/Display;->getHeight()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-object v4, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 40
    .line 41
    iget-object v4, v4, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 42
    .line 43
    invoke-static {v4}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    invoke-interface {v4}, Lt5/N$a;->o1()Lm4/b;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    iget-object v5, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 52
    .line 53
    iget-object v5, v5, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 54
    .line 55
    invoke-static {v5}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    invoke-interface {v5}, Lt5/N$a;->f2()Lm4/d;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-direct {v2, v3, v0, v4, v5}, LE5/f;-><init>(Ljava/util/List;ILm4/b;Lm4/d;)V

    .line 64
    .line 65
    .line 66
    invoke-static {v1, v2}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$102(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;LE5/f;)LE5/f;

    .line 67
    .line 68
    .line 69
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 70
    .line 71
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 72
    .line 73
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)LE5/f;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->val$onlinedata:Ljava/util/List;

    .line 78
    .line 79
    invoke-virtual {v0, v1}, LE5/f;->F(Ljava/util/List;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 83
    .line 84
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 85
    .line 86
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)LE5/f;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 91
    .line 92
    iget-object v1, v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, LE5/f;->D(LE5/f$g;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 98
    .line 99
    iget-object v0, v0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 100
    .line 101
    invoke-static {v0}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$200(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)Lt5/N$a;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    iget-object v1, p0, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1$1;->this$1:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;

    .line 106
    .line 107
    iget-object v1, v1, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;

    .line 108
    .line 109
    invoke-static {v1}, Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/PluginManagerActivityPresenter;)LE5/f;

    .line 110
    .line 111
    .line 112
    move-result-object v1

    .line 113
    invoke-interface {v0, v1}, Lt5/N$a;->z1(LE5/f;)V

    .line 114
    .line 115
    .line 116
    return-void
.end method
