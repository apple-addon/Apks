.class public Lcom/auraudio/music/ui/fragment/e1$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/e1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/e1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/e1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/e1$e;->a:Lcom/auraudio/music/ui/fragment/e1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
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
    new-instance v0, Lcom/auraudio/music/ui/fragment/e1$e$a;

    .line 12
    .line 13
    invoke-direct {v0, p0, p1, p2}, Lcom/auraudio/music/ui/fragment/e1$e$a;-><init>(Lcom/auraudio/music/ui/fragment/e1$e;Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;Z)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0}, Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile;->check_has_scan(Lcom/auraudio/music/smartplayer/contentprovider/filescan/IScanFile$CheckHasScan;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    return-void
.end method
