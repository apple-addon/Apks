.class public Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/DownloadedFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "UpdateUiReceiver"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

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
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lh5/g;->n:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    const-string p1, "DOWN_FINISH"

    .line 14
    .line 15
    const/4 v0, -0x1

    .line 16
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->G1()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string p2, "ADD_TO_PLAYLIST_FINISH"

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_1

    .line 35
    .line 36
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadedFragment$UpdateUiReceiver;->a:Lcom/auraudio/music/ui/fragment/DownloadedFragment;

    .line 37
    .line 38
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/DownloadedFragment;->E1(Lcom/auraudio/music/ui/fragment/DownloadedFragment;)Lcom/auraudio/music/ui/adapters/DownloadedAdapter;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/ui/adapters/FileAdapter;->cancelSelect()V

    .line 43
    .line 44
    .line 45
    :cond_1
    :goto_0
    return-void
.end method
