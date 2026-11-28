.class public Lcom/auraudio/music/ui/fragment/Q0$i;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/Q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Q0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Q0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$i;->a:Lcom/auraudio/music/ui/fragment/Q0;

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
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$i;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/Q0;->H1(Lcom/auraudio/music/ui/fragment/Q0;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance p2, Lcom/auraudio/music/ui/fragment/Q0$k;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$i;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {p2, v0, v1, v2}, Lcom/auraudio/music/ui/fragment/Q0$k;-><init>(Lcom/auraudio/music/ui/fragment/Q0;ILjava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method
