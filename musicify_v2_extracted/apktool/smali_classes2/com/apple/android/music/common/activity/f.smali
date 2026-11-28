.class public final synthetic Lcom/apple/android/music/common/activity/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# instance fields
.field public final synthetic a:LDh/e;

.field public final synthetic b:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(LDh/e;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/f;->a:LDh/e;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/activity/f;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onDismiss(Landroid/content/DialogInterface;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/common/activity/f;->a:LDh/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/f;->b:Ljava/util/ArrayList;

    .line 4
    .line 5
    sget v0, Lcom/apple/android/music/common/activity/BaseActivity;->R0:I

    .line 6
    .line 7
    :try_start_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 8
    .line 9
    invoke-interface {p1, v0}, LDh/e;->accept(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    const-string p1, "CastRemoteQueueOverwrite"

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/metrics/b;->INSTANCE:Lcom/apple/android/music/metrics/b;

    .line 15
    .line 16
    new-instance v0, LL9/a;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v0, p1, p0, v1, v2}, LL9/a;-><init>(Ljava/lang/String;Ljava/util/ArrayList;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-static {}, LN8/j;->c()LN8/j;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, v0}, LN8/j;->d(Lcom/apple/android/music/figarometrics/events/Event;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 28
    .line 29
    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception p0

    .line 32
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 33
    .line 34
    .line 35
    return-void
.end method
