.class Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "SonginfoOnclickListener"
.end annotation


# instance fields
.field Position:I

.field mFile:Ljava/io/File;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Ljava/io/File;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p3, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;->Position:I

    .line 7
    .line 8
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;->mFile:Ljava/io/File;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;->mFile:Ljava/io/File;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->access$100(Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;Ljava/io/File;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;->this$0:Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;

    .line 13
    .line 14
    iget v0, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;->Position:I

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter$SonginfoOnclickListener;->mFile:Ljava/io/File;

    .line 17
    .line 18
    invoke-virtual {p1, v0, v1}, Lcom/auraudio/music/ui/adapters/DownloadPathAdapter;->showOptionMenu(ILjava/io/File;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
