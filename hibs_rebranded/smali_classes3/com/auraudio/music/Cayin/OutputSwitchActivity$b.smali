.class public Lcom/auraudio/music/Cayin/OutputSwitchActivity$b;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/OutputSwitchActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/OutputSwitchActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/OutputSwitchActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/OutputSwitchActivity$b;->a:Lcom/auraudio/music/Cayin/OutputSwitchActivity;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/Cayin/OutputSwitchActivity;Lcom/auraudio/music/Cayin/OutputSwitchActivity$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/Cayin/OutputSwitchActivity$b;-><init>(Lcom/auraudio/music/Cayin/OutputSwitchActivity;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    const-string p1, "com.android.systemui.spdif_iis_value_change"

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p2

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
    iget-object p1, p0, Lcom/auraudio/music/Cayin/OutputSwitchActivity$b;->a:Lcom/auraudio/music/Cayin/OutputSwitchActivity;

    .line 14
    .line 15
    invoke-static {p1}, Lcom/auraudio/music/Cayin/OutputSwitchActivity;->u3(Lcom/auraudio/music/Cayin/OutputSwitchActivity;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method
