.class public Lm6/s$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/tidal/OnlineServiceManager$OnLoginListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lm6/s;->u2(Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lm6/s;


# direct methods
.method public constructor <init>(Lm6/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$b;->a:Lm6/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onLoginFailed(ILjava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lm6/s$b;->a:Lm6/s;

    .line 2
    .line 3
    invoke-static {p1}, Lm6/s;->j2(Lm6/s;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance p1, Lorg/json/JSONObject;

    .line 7
    .line 8
    invoke-direct {p1, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p2, "subStatus"

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    const/16 p2, 0xbb9

    .line 18
    .line 19
    if-ne p1, p2, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lm6/s$b;->a:Lm6/s;

    .line 22
    .line 23
    invoke-static {p1}, Lm6/s;->k2(Lm6/s;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    iget-object p2, p0, Lm6/s$b;->a:Lm6/s;

    .line 28
    .line 29
    const v0, 0x7f130789

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :catch_0
    move-exception p1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object p1, p0, Lm6/s$b;->a:Lm6/s;

    .line 43
    .line 44
    invoke-static {p1}, Lm6/s;->l2(Lm6/s;)Landroid/app/Activity;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    iget-object p2, p0, Lm6/s$b;->a:Lm6/s;

    .line 49
    .line 50
    const v0, 0x7f130158

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, v0}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :goto_0
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    return-void
.end method

.method public onLoginSuccess()V
    .locals 4

    .line 1
    iget-object v0, p0, Lm6/s$b;->a:Lm6/s;

    .line 2
    .line 3
    invoke-static {v0}, Lm6/s;->h2(Lm6/s;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lm6/s$b;->a:Lm6/s;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v0, v1}, Lm6/s;->i2(Lm6/s;Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x3

    .line 17
    const/4 v2, 0x1

    .line 18
    const-string v3, "index"

    .line 19
    .line 20
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    iget-object v0, p0, Lm6/s$b;->a:Lm6/s;

    .line 2
    .line 3
    invoke-static {v0}, Lm6/s;->S1(Lm6/s;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
