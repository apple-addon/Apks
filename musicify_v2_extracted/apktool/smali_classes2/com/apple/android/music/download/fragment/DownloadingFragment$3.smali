.class Lcom/apple/android/music/download/fragment/DownloadingFragment$3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/download/fragment/DownloadingFragment;->loadDownloadingData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/download/fragment/DownloadingFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/download/fragment/DownloadingFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$3;->this$0:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(Ljava/lang/Boolean;)V
    .locals 0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$3;->this$0:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    invoke-static {p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment;->t1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)Lcom/apple/android/music/common/views/Loader;

    move-result-object p0

    const/4 p1, 0x1

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/views/Loader;->e(Z)V

    return-void

    .line 5
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$3;->this$0:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    invoke-static {p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment;->t1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)Lcom/apple/android/music/common/views/Loader;

    move-result-object p0

    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/download/fragment/DownloadingFragment$3;->onChanged(Ljava/lang/Boolean;)V

    return-void
.end method
