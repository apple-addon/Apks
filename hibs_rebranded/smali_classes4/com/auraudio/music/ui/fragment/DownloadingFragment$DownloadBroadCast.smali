.class public Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/DownloadingFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "DownloadBroadCast"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/DownloadingFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/DownloadingFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;->a:Lcom/auraudio/music/ui/fragment/DownloadingFragment;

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
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object p2, Lh5/e;->p:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/DownloadingFragment$DownloadBroadCast;->a:Lcom/auraudio/music/ui/fragment/DownloadingFragment;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/DownloadingFragment;->t1(Lcom/auraudio/music/ui/fragment/DownloadingFragment;)Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
