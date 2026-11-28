.class public Lcom/auraudio/music/ui/fragment/N0$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/N0;->n2()V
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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$h;->a:Lcom/auraudio/music/ui/fragment/N0;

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
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/contentprovider/ContentProvider;->getInstance()Lcom/auraudio/music/smartplayer/contentprovider/IContentProvider;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Lcom/auraudio/music/smartplayer/contentprovider/IContentProviderRealize;->getScanFile()Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$h;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 12
    .line 13
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->V1(Lcom/auraudio/music/ui/fragment/N0;)Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->scan_cancel(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$ScanCancelListener;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$h;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method
