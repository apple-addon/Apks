.class public final LLa/a;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# static fields
.field public static final synthetic a:I


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance p2, LLa/a$a;

    .line 6
    .line 7
    invoke-direct {p2, p1, p0}, LLa/a$a;-><init>(Landroid/content/Context;Landroid/content/BroadcastReceiver$PendingResult;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    .line 11
    .line 12
    .line 13
    return-void
.end method
