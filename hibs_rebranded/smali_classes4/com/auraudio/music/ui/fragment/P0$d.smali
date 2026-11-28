.class public Lcom/auraudio/music/ui/fragment/P0$d;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/P0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/P0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/P0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$d;->a:Lcom/auraudio/music/ui/fragment/P0;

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
    const-string p1, "TAG"

    .line 2
    .line 3
    const-string p2, "onReceive: 1115485"

    .line 4
    .line 5
    invoke-static {p1, p2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$d;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 9
    .line 10
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/P0;->C1(Lcom/auraudio/music/ui/fragment/P0;)Landroid/os/Handler;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance p2, Lcom/auraudio/music/ui/fragment/P0$f;

    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$d;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 17
    .line 18
    invoke-direct {p2, v0}, Lcom/auraudio/music/ui/fragment/P0$f;-><init>(Lcom/auraudio/music/ui/fragment/P0;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 22
    .line 23
    .line 24
    return-void
.end method
