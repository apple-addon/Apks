.class public final synthetic Lcom/auraudio/music/ui/adapters/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/m;->a:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/m;->a:Lcom/auraudio/music/ui/adapters/DownloadingAdapter;

    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    return-void
.end method
