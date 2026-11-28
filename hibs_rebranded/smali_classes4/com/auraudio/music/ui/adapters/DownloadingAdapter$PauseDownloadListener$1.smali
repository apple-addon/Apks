.class Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh5/g$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;

.field final synthetic val$arg0:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener$1;->this$1:Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener$1;->val$arg0:Landroid/view/View;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public isDiplayOnPause(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener$1;->val$arg0:Landroid/view/View;

    .line 4
    .line 5
    check-cast p1, Landroid/widget/ImageButton;

    .line 6
    .line 7
    const v0, 0x7f0804a8

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/DownloadingAdapter$PauseDownloadListener$1;->val$arg0:Landroid/view/View;

    .line 15
    .line 16
    check-cast p1, Landroid/widget/ImageButton;

    .line 17
    .line 18
    const v0, 0x7f0804a6

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 22
    .line 23
    .line 24
    :goto_0
    return-void
.end method
