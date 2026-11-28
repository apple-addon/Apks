.class public Lcom/auraudio/music/ui/fragment/N0$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/N0;->o2()V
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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public TimeOut()V
    .locals 0

    return-void
.end method

.method public onScanState(Ljava/lang/String;IZZII)V
    .locals 0

    .line 1
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/N0$i;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 2
    .line 3
    invoke-static {p4}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    new-instance p5, Lcom/auraudio/music/ui/fragment/N0$i$a;

    .line 8
    .line 9
    invoke-direct {p5, p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/N0$i$a;-><init>(Lcom/auraudio/music/ui/fragment/N0$i;Ljava/lang/String;IZ)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p4, p5}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
