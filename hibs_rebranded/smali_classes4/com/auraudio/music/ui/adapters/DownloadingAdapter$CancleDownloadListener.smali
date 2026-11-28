.class Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;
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
    name = "CancleDownloadListener"
.end annotation


# instance fields
.field source:Ljava/lang/String;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;->source:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/adapters/DownloadingAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;->source:Ljava/lang/String;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;->source:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {p1, v0, v1}, Lh5/i;->a(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lh5/i;->e()Lh5/i;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Lh5/i;->i()V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$CancleDownloadListener;->this$0:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 32
    .line 33
    .line 34
    return-void
.end method
