.class Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/DownloadingAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PauseDownloadListener"
.end annotation


# instance fields
.field source:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;->source:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$200(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;->source:Ljava/lang/String;

    .line 8
    .line 9
    new-instance v2, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 12
    .line 13
    invoke-direct {v2, v3}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V

    .line 14
    .line 15
    .line 16
    new-instance v3, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener$1;

    .line 17
    .line 18
    invoke-direct {v3, p0, p1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener$1;-><init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    invoke-static {v0, v1, v2, v3}, Lh5/g;->l(Landroid/content/Context;Ljava/lang/String;Lcom/auraudio/music/ui/adapters/DownloadingAdapter$DownLoadInterface;Lh5/g$d;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
