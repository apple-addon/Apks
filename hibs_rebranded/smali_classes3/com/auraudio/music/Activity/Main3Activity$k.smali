.class public Lcom/auraudio/music/Activity/Main3Activity$k;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/Main3Activity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "k"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Main3Activity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Main3Activity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity$k;->a:Lcom/auraudio/music/Activity/Main3Activity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/auraudio/music/tools/Util;->isPureMusicMode(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductPRO()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity$k;->a:Lcom/auraudio/music/Activity/Main3Activity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/Activity/Main3Activity;->M3(Lcom/auraudio/music/Activity/Main3Activity;)LP6/F1;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/Activity/Main3Activity$k;->a:Lcom/auraudio/music/Activity/Main3Activity;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/Activity/Main3Activity;->M3(Lcom/auraudio/music/Activity/Main3Activity;)LP6/F1;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const/4 p2, 0x1

    .line 28
    invoke-virtual {p1, p2}, LP6/F1;->n(Z)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method
