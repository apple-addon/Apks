.class public Lcom/auraudio/music/ui/fragment/e0$j;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/e0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/e0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/e0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e0$j;->a:Lcom/auraudio/music/ui/fragment/e0;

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
    .locals 1

    .line 1
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string p2, "updata_sdcard_file"

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 12
    .line 13
    const-string v0, "tag -n Receive notifications from SD card insertion"

    .line 14
    .line 15
    invoke-virtual {p2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    new-instance p1, Landroid/os/Message;

    .line 21
    .line 22
    invoke-direct {p1}, Landroid/os/Message;-><init>()V

    .line 23
    .line 24
    .line 25
    const/4 p2, 0x1

    .line 26
    iput p2, p1, Landroid/os/Message;->what:I

    .line 27
    .line 28
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/e0$j;->a:Lcom/auraudio/music/ui/fragment/e0;

    .line 29
    .line 30
    invoke-static {p2}, Lcom/auraudio/music/ui/fragment/e0;->E1(Lcom/auraudio/music/ui/fragment/e0;)Landroid/os/Handler;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method
