.class public final LK3/c$c;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LK3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:LK3/c;


# direct methods
.method public constructor <init>(LK3/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK3/c$c;->a:LK3/c;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->isInitialStickyBroadcast()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, LK3/c$c;->a:LK3/c;

    .line 8
    .line 9
    invoke-virtual {p0}, LK3/c;->a()LUf/l0;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LK3/c;->j:Lz3/f;

    .line 14
    .line 15
    iget-object v2, p0, LK3/c;->i:Landroid/media/AudioDeviceInfo;

    .line 16
    .line 17
    invoke-static {p1, p2, v1, v2, v0}, LK3/a;->b(Landroid/content/Context;Landroid/content/Intent;Lz3/f;Landroid/media/AudioDeviceInfo;LUf/l0;)LK3/a;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0, p1}, LK3/c;->b(LK3/a;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
