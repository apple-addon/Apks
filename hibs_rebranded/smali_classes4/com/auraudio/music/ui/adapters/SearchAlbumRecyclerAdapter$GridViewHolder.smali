.class public Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;
.super Landroidx/recyclerview/widget/RecyclerView$E;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "GridViewHolder"
.end annotation


# instance fields
.field artrsitView:Landroid/widget/TextView;

.field checkbox:Landroid/widget/CheckBox;

.field containerView:Landroid/widget/RelativeLayout;

.field coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

.field mmqFlagShow:Landroid/widget/ImageView;

.field songName:Landroid/widget/TextView;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

.field titleBackground:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->this$0:Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/recyclerview/widget/RecyclerView$E;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    const p1, 0x7f0a0469

    .line 7
    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->containerView:Landroid/widget/RelativeLayout;

    .line 16
    .line 17
    const p1, 0x7f0a0019

    .line 18
    .line 19
    .line 20
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/widget/TextView;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->songName:Landroid/widget/TextView;

    .line 27
    .line 28
    const p1, 0x7f0a0016

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroid/widget/TextView;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->artrsitView:Landroid/widget/TextView;

    .line 38
    .line 39
    const p1, 0x7f0a0017

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->coverView:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 49
    .line 50
    const p1, 0x7f0a016d

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    check-cast p1, Landroid/widget/CheckBox;

    .line 58
    .line 59
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->checkbox:Landroid/widget/CheckBox;

    .line 60
    .line 61
    const p1, 0x7f0a00d1

    .line 62
    .line 63
    .line 64
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 69
    .line 70
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->titleBackground:Landroid/widget/RelativeLayout;

    .line 71
    .line 72
    const p1, 0x7f0a0392

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Landroid/widget/ImageView;

    .line 80
    .line 81
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SearchAlbumRecyclerAdapter$GridViewHolder;->mmqFlagShow:Landroid/widget/ImageView;

    .line 82
    .line 83
    return-void
.end method
