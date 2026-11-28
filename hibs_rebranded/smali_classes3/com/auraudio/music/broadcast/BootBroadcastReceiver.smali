.class public Lcom/auraudio/music/broadcast/BootBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/broadcast/BootBroadcastReceiver$a;
    }
.end annotation


# static fields
.field public static final f:Ljava/lang/String; = "BootBroadcastReceiver"


# instance fields
.field public a:Landroid/view/WindowManager;

.field public b:Landroid/view/View;

.field public c:Landroid/content/Context;

.field public d:Z

.field public e:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver;->d:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver;->e:Z

    .line 8
    .line 9
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/broadcast/BootBroadcastReceiver;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic b(Lcom/auraudio/music/broadcast/BootBroadcastReceiver;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver;->e:Z

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver;->c:Landroid/content/Context;

    .line 2
    .line 3
    :try_start_0
    const-string p2, "phone"

    .line 4
    .line 5
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    check-cast p2, Landroid/telephony/TelephonyManager;

    .line 10
    .line 11
    new-instance v0, Lcom/auraudio/music/broadcast/BootBroadcastReceiver$a;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/broadcast/BootBroadcastReceiver$a;-><init>(Lcom/auraudio/music/broadcast/BootBroadcastReceiver;Landroid/content/Context;)V

    .line 14
    .line 15
    .line 16
    const/16 p1, 0x20

    .line 17
    .line 18
    invoke-virtual {p2, v0, p1}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 24
    .line 25
    .line 26
    :goto_0
    return-void
.end method
