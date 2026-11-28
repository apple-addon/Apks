.class public Lcom/auraudio/music/ui/fragment/e1$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "i"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/e1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/e1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$i;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$i;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/e1;->t1(Lcom/auraudio/music/ui/fragment/e1;Z)Z

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/e1$i;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 18
    .line 19
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/e1;->s1(Lcom/auraudio/music/ui/fragment/e1;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/e1$i;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 24
    .line 25
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/e1;->w1(Lcom/auraudio/music/ui/fragment/e1;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-static {}, Lcom/auraudio/music/helpers/AcquirePermissionsHelper;->hasFilePermission()Z

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    invoke-interface {p1, v0, v1, v2}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->checkScanEnable(ZLcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanEnableListener;Z)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method
