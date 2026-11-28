.class public LJ4/p$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ4/p;->T(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LJ4/p;


# direct methods
.method public constructor <init>(LJ4/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ4/p$c;->a:LJ4/p;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 0

    .line 1
    iget-object p1, p0, LJ4/p$c;->a:LJ4/p;

    .line 2
    .line 3
    check-cast p2, Lcom/auraudio/music/service/HibyService$a;

    .line 4
    .line 5
    invoke-virtual {p2}, Lcom/auraudio/music/service/HibyService$a;->a()Lcom/auraudio/music/service/HibyService;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p1, p2}, LJ4/p;->g(LJ4/p;Lcom/auraudio/music/service/HibyService;)Lcom/auraudio/music/service/HibyService;

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    iget-object p1, p0, LJ4/p$c;->a:LJ4/p;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, LJ4/p;->g(LJ4/p;Lcom/auraudio/music/service/HibyService;)Lcom/auraudio/music/service/HibyService;

    .line 5
    .line 6
    .line 7
    return-void
.end method
