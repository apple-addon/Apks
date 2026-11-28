.class public final LOf/e;
.super Landroid/os/ResultReceiver;
.source "MusicApp"


# instance fields
.field public final synthetic a:LVe/l;


# direct methods
.method public constructor <init>(Landroid/os/Handler;LVe/l;)V
    .locals 0

    .line 1
    iput-object p2, p0, LOf/e;->a:LVe/l;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Landroid/os/ResultReceiver;-><init>(Landroid/os/Handler;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceiveResult(ILandroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p0, p0, LOf/e;->a:LVe/l;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-virtual {p0, p1}, LVe/l;->d(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method
