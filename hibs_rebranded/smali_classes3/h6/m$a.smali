.class public Lh6/m$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh6/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public a:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

.field public final synthetic b:Lh6/m;


# direct methods
.method public constructor <init>(Lh6/m;Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/m$a;->b:Lh6/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lh6/m$a;->a:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lh6/m$a;->a:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->cancelDownload()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lh6/m$a;->b:Lh6/m;

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 9
    .line 10
    .line 11
    return-void
.end method
