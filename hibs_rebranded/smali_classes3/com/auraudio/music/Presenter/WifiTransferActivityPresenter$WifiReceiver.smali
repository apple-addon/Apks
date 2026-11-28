.class Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "WifiReceiver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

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
    iget-object p1, p0, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter$WifiReceiver;->this$0:Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/Presenter/WifiTransferActivityPresenter;->updateWifi()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
