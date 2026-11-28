.class public final synthetic Lcom/auraudio/music/dingfang/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

.field public final synthetic b:Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/DownloadingAdapter3;Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/dingfang/p;->a:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    iput-object p2, p0, Lcom/auraudio/music/dingfang/p;->b:Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/p;->a:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/p;->b:Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/dingfang/DownloadingAdapter3;->d(Lcom/auraudio/music/dingfang/DownloadingAdapter3;Lcom/auraudio/music/dingfang/DownloadingAdapter3$DownloadTaskInfo;Landroid/view/View;)V

    return-void
.end method
