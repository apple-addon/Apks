.class public Lcom/auraudio/music/Activity/SettingActivity$d;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/SettingActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/SettingActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/SettingActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$d;->a:Lcom/auraudio/music/Activity/SettingActivity;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/SettingActivity;Lcom/auraudio/music/Activity/SettingActivity$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Activity/SettingActivity$d;-><init>(Lcom/auraudio/music/Activity/SettingActivity;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "com.auraudio.music.Activity.SettingActivity.HibyLink_DisConnect_Filter"

    .line 6
    .line 7
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/SettingActivity$d;->a:Lcom/auraudio/music/Activity/SettingActivity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/Activity/SettingActivity;->x3(Lcom/auraudio/music/Activity/SettingActivity;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
