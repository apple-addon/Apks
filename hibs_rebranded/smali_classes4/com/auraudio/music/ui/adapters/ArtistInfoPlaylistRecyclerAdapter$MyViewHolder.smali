.class public Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyViewHolder"
.end annotation


# instance fields
.field artrsitView:Landroid/widget/TextView;

.field cb:Landroid/widget/CheckBox;

.field coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

.field imageViewAnimation:Lcom/auraudio/music/ui/widgets/BlockingImageView;

.field mItemView:Landroid/view/View;

.field optionImageView:Landroid/widget/ImageView;

.field quality:Landroid/widget/ImageView;

.field public songName:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->this$0:Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->mItemView:Landroid/view/View;

    .line 7
    .line 8
    const p1, 0x7f0a04b5

    .line 9
    .line 10
    .line 11
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 16
    .line 17
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->songName:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 18
    .line 19
    const p1, 0x7f0a04b7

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
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->artrsitView:Landroid/widget/TextView;

    .line 29
    .line 30
    const p1, 0x7f0a07e3

    .line 31
    .line 32
    .line 33
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/ImageView;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->quality:Landroid/widget/ImageView;

    .line 40
    .line 41
    const p1, 0x7f0a06cc

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroid/widget/ImageView;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->optionImageView:Landroid/widget/ImageView;

    .line 51
    .line 52
    const p1, 0x7f0a04b3

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    check-cast p1, Landroid/widget/CheckBox;

    .line 60
    .line 61
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->cb:Landroid/widget/CheckBox;

    .line 62
    .line 63
    const p1, 0x7f0a0222

    .line 64
    .line 65
    .line 66
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    check-cast p1, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 71
    .line 72
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->imageViewAnimation:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 73
    .line 74
    const p1, 0x7f0a04b4

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 82
    .line 83
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/ArtistInfoPlaylistRecyclerAdapter$MyViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 84
    .line 85
    return-void
.end method
