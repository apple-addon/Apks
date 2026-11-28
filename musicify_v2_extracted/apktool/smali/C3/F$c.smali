.class public final LC3/F$c;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LC3/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public final synthetic a:LC3/F;


# direct methods
.method public constructor <init>(LC3/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC3/F$c;->a:LC3/F;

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
    .locals 2

    .line 1
    iget-object p2, p0, LC3/F$c;->a:LC3/F;

    .line 2
    .line 3
    iget-object p2, p2, LC3/F;->a:Ljava/util/concurrent/Executor;

    .line 4
    .line 5
    new-instance v0, LC3/H;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1, p1}, LC3/H;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
