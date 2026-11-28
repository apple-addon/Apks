.class public Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->I3(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:LP6/A;

.field public final synthetic c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Landroid/content/Context;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->a:Landroid/content/Context;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->b:LP6/A;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;Landroid/content/Context;Loa/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c(Landroid/content/Context;Loa/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;Landroid/content/Context;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->d(Landroid/content/Context;Ljava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public final synthetic c(Landroid/content/Context;Loa/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 2
    .line 3
    const v0, 0x7f1301f0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {p1, v0}, LP6/K;->b(Landroid/content/Context;Ljava/lang/String;)Landroid/app/Dialog;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->F3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Landroid/app/Dialog;)Landroid/app/Dialog;

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->E3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Landroid/app/Dialog;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final synthetic d(Landroid/content/Context;Ljava/lang/Boolean;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->E3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Landroid/app/Dialog;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    if-eqz p2, :cond_0

    .line 8
    .line 9
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 10
    .line 11
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->E3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Landroid/app/Dialog;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    invoke-virtual {p2}, Landroid/app/Dialog;->isShowing()Z

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_0

    .line 20
    .line 21
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 22
    .line 23
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->E3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Landroid/app/Dialog;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p2}, Landroid/app/Dialog;->dismiss()V

    .line 28
    .line 29
    .line 30
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 31
    .line 32
    const/4 v0, 0x0

    .line 33
    invoke-static {p2, v0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->F3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Landroid/app/Dialog;)Landroid/app/Dialog;

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->waiteClientDisconnect()V

    .line 37
    .line 38
    .line 39
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 40
    .line 41
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->H3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 46
    .line 47
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->G3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {p1, v0}, LO5/f;->i(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p2, v0}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    invoke-static {p1}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-virtual {p1}, LI2/l;->n()V

    .line 63
    .line 64
    .line 65
    invoke-static {}, LF5/b;->h()V

    .line 66
    .line 67
    .line 68
    invoke-static {}, LF5/b;->g()V

    .line 69
    .line 70
    .line 71
    invoke-static {}, LF5/b;->i()V

    .line 72
    .line 73
    .line 74
    invoke-static {}, Lcom/hiby/music/smartlink/service/MediaInfoService;->getCacheDir()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-static {p1}, Lcom/hiby/music/smartlink/util/FileUtil;->deleteFileInDir(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableMobileData()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_1

    .line 86
    .line 87
    const/4 p1, 0x1

    .line 88
    goto :goto_0

    .line 89
    :cond_1
    const/4 p1, 0x2

    .line 90
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/NameString;->AUTO_MATCH:Ljava/lang/String;

    .line 95
    .line 96
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 97
    .line 98
    invoke-virtual {p2, v0, p1, v1}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setIntSharedPreference(Ljava/lang/String;ILandroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 102
    .line 103
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->B3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;)Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$c;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 108
    .line 109
    .line 110
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->restartApp()V

    .line 111
    .line 112
    .line 113
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->c:Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {v0}, LO5/f;->f(Landroid/content/Context;)Lja/B;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0, v1}, Lja/B;->subscribeOn(Lja/J;)Lja/B;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->a:Landroid/content/Context;

    .line 18
    .line 19
    new-instance v2, LB4/V;

    .line 20
    .line 21
    invoke-direct {v2, p0, v1}, LB4/V;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v2}, Lja/B;->doOnSubscribe(Lra/g;)Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {v0, v1}, Lja/B;->observeOn(Lja/J;)Lja/B;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->a:Landroid/content/Context;

    .line 37
    .line 38
    new-instance v2, LB4/W;

    .line 39
    .line 40
    invoke-direct {v2, p0, v1}, LB4/W;-><init>(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;Landroid/content/Context;)V

    .line 41
    .line 42
    .line 43
    new-instance v1, LB4/Q;

    .line 44
    .line 45
    invoke-direct {v1}, LB4/Q;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v2, v1}, Lja/B;->subscribe(Lra/g;Lra/g;)Loa/c;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-static {p1, v0}, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;->D3(Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity;Loa/c;)Loa/c;

    .line 53
    .line 54
    .line 55
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/AutoMatchingActivity$b;->b:LP6/A;

    .line 56
    .line 57
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 58
    .line 59
    .line 60
    return-void
.end method
