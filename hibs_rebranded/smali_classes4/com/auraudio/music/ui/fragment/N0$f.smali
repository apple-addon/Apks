.class public Lcom/auraudio/music/ui/fragment/N0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStartListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/N0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/N0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/N0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$f;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onStartFail()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$f;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$f$c;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/N0$f$c;-><init>(Lcom/auraudio/music/ui/fragment/N0$f;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onStartReady()V
    .locals 2

    .line 1
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LS7/e;->f()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$f;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$f$b;

    .line 15
    .line 16
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/N0$f$b;-><init>(Lcom/auraudio/music/ui/fragment/N0$f;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onTimeOut()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$f;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lcom/auraudio/music/ui/fragment/N0$f$a;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lcom/auraudio/music/ui/fragment/N0$f$a;-><init>(Lcom/auraudio/music/ui/fragment/N0$f;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
