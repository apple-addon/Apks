.class Lcom/apple/android/music/download/fragment/DownloadingFragment$5;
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
        "Lcom/apple/android/music/common/w0;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/download/fragment/DownloadingFragment;

.field final synthetic val$viewSelector:Lcom/apple/android/music/download/f;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/download/fragment/DownloadingFragment;Lcom/apple/android/music/download/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$5;->this$0:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$5;->val$viewSelector:Lcom/apple/android/music/download/f;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onChanged(Lcom/apple/android/music/common/w0;)V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$5;->this$0:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    invoke-static {v0}, Lcom/apple/android/music/download/fragment/DownloadingFragment;->r1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)LZ6/d;

    move-result-object v0

    new-instance v1, Lcom/apple/android/music/download/fragment/DownloadingFragment$c;

    iget-object v2, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$5;->this$0:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    .line 3
    invoke-direct {v1}, Lq8/W2;-><init>()V

    .line 4
    new-instance v3, Lcom/apple/android/music/download/fragment/DownloadingFragment$d;

    invoke-direct {v3, v2, p1}, Lcom/apple/android/music/download/fragment/DownloadingFragment$d;-><init>(Lcom/apple/android/music/download/fragment/DownloadingFragment;Lcom/apple/android/music/common/w0;)V

    iput-object v3, v1, Lcom/apple/android/music/download/fragment/DownloadingFragment$c;->b:Lcom/apple/android/music/download/fragment/DownloadingFragment$d;

    .line 5
    iput-object v1, v0, LZ6/d;->l:Lq8/w0;

    .line 6
    iget-object v0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$5;->val$viewSelector:Lcom/apple/android/music/download/f;

    .line 7
    iput-object p1, v0, Lcom/apple/android/music/download/f;->c:Lcom/apple/android/music/common/w0;

    .line 8
    iget-object p0, p0, Lcom/apple/android/music/download/fragment/DownloadingFragment$5;->this$0:Lcom/apple/android/music/download/fragment/DownloadingFragment;

    invoke-static {p0}, Lcom/apple/android/music/download/fragment/DownloadingFragment;->u1(Lcom/apple/android/music/download/fragment/DownloadingFragment;)Lf8/a;

    move-result-object p0

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lf8/a;->g(LZ6/f;Z)V

    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/common/w0;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/download/fragment/DownloadingFragment$5;->onChanged(Lcom/apple/android/music/common/w0;)V

    return-void
.end method
