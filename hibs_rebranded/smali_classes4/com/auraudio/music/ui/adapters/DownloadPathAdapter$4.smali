.class Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->showOptionMenu(ILjava/io/File;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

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
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$4;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->mDialog:LP6/A;

    .line 4
    .line 5
    invoke-virtual {p1}, LP6/A;->cancel()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
