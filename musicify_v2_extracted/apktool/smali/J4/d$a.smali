.class public final LJ4/d$a;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LJ4/d;


# direct methods
.method public constructor <init>(LJ4/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/d$a;->a:LJ4/d;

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
    .locals 1

    .line 1
    iget-object p0, p0, LJ4/d$a;->a:LJ4/d;

    .line 2
    .line 3
    iget-object p1, p0, LJ4/d;->c:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance p2, LJ4/c;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {p2, p0, v0}, LJ4/c;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
