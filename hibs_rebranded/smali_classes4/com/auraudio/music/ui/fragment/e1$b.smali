.class public Lcom/auraudio/music/ui/fragment/e1$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfigListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/e1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/e1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$b;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onScanConfig(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZZ)V
    .locals 2

    .line 1
    iget-object p4, p0, Lcom/auraudio/music/ui/fragment/e1$b;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    invoke-static {p4}, Lcom/auraudio/music/ui/fragment/e1;->x1(Lcom/auraudio/music/ui/fragment/e1;)Landroid/os/Handler;

    .line 4
    .line 5
    .line 6
    move-result-object p4

    .line 7
    new-instance v0, Lcom/auraudio/music/ui/fragment/e1$j;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e1$b;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 10
    .line 11
    invoke-direct {v0, v1, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/e1$j;-><init>(Lcom/auraudio/music/ui/fragment/e1;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanConfig;ZZ)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p4, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method
