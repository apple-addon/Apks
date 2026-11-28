.class public Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/DownloadingAdapter3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyViewHolder"
.end annotation


# instance fields
.field private cancleButton:Landroid/widget/ImageButton;

.field private content_view_text_waitdownload:Landroid/widget/TextView;

.field private mItemView:Landroid/view/View;

.field private nameTextView:Landroid/widget/TextView;

.field private pBar:Landroid/widget/ProgressBar;

.field private pauseButton:Landroid/widget/ImageButton;

.field private proTextView:Landroid/widget/TextView;

.field final synthetic this$0:Lcom/auraudio/music/dingfang/DownloadingAdapter3;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/DownloadingAdapter3;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->this$0:Lcom/auraudio/music/dingfang/DownloadingAdapter3;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->mItemView:Landroid/view/View;

    .line 7
    .line 8
    const p1, 0x7f0a0208

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/widget/TextView;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 18
    .line 19
    const p1, 0x7f0a0207

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Landroid/widget/TextView;

    .line 27
    .line 28
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->proTextView:Landroid/widget/TextView;

    .line 29
    .line 30
    const p1, 0x7f0a0206

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/ProgressBar;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->pBar:Landroid/widget/ProgressBar;

    .line 40
    .line 41
    const p1, 0x7f0a013a

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroid/widget/ImageButton;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->cancleButton:Landroid/widget/ImageButton;

    .line 51
    .line 52
    const p1, 0x7f0a0209

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Landroid/widget/TextView;

    .line 60
    .line 61
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->content_view_text_waitdownload:Landroid/widget/TextView;

    .line 62
    .line 63
    const p1, 0x7f0a065b

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    check-cast p1, Landroid/widget/ImageButton;

    .line 71
    .line 72
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->pauseButton:Landroid/widget/ImageButton;

    .line 73
    .line 74
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    iget-object p2, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->pBar:Landroid/widget/ProgressBar;

    .line 79
    .line 80
    invoke-virtual {p1, p2}, Lcom/auraudio/music/skinloader/a;->k0(Landroid/widget/ProgressBar;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public static synthetic access$1000(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->content_view_text_waitdownload:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1100(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->pauseButton:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$1200(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ImageButton;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->cancleButton:Landroid/widget/ImageButton;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$500(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/view/View;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->mItemView:Landroid/view/View;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$600(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->pBar:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$800(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->nameTextView:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$900(Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$MyViewHolder;->proTextView:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method
