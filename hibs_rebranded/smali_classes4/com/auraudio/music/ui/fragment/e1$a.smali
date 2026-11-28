.class public Lcom/auraudio/music/ui/fragment/e1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/e1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/e1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$a;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onDisable()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$a;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/ui/fragment/e1$a$b;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e1$a$b;-><init>(Lcom/auraudio/music/ui/fragment/e1$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onEnable()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$a;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->s1(Lcom/auraudio/music/ui/fragment/e1;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Landroid/content/Intent;

    .line 10
    .line 11
    const-string v1, "scanfileing_broadcast"

    .line 12
    .line 13
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e1$a;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 17
    .line 18
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$a;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 30
    .line 31
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->u1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/Activity/SettingActivity;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e1$a;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 42
    .line 43
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    const-class v2, Lcom/auraudio/music/Activity/Activity3/ScanAppointActivity;

    .line 48
    .line 49
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e1$a;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 53
    .line 54
    invoke-virtual {v1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method

.method public onTimeOut()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$a;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/ui/fragment/e1$a$a;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/e1$a$a;-><init>(Lcom/auraudio/music/ui/fragment/e1$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
