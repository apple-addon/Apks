.class Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "WifiChangeBroadcastReceiver"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;->this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;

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
    iget-object p2, p0, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter$WifiChangeBroadcastReceiver;->this$0:Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;->access$100(Lcom/auraudio/music/Presenter/HiByLinkFragmentPresenter;Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
