.class public Lcom/auraudio/music/tools/ViewHolderList;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public artrsitView:Landroid/widget/TextView;

.field public imageViewAnimation:Lcom/auraudio/music/ui/widgets/BlockingImageView;

.field public mCheckBox:Landroid/widget/CheckBox;

.field public mMmqShow:Landroid/widget/ImageView;

.field public mPlayCountContainer:Landroid/widget/LinearLayout;

.field public mQuality:Landroid/widget/ImageView;

.field public mRelativeLayout:Landroid/widget/RelativeLayout;

.field public mSongSource:Landroid/widget/ImageView;

.field public mTvPlayCount:Landroid/widget/TextView;

.field public mViewHolderImage:Landroid/widget/ImageView;

.field public moption:Landroid/widget/ImageView;

.field public progressBar:Landroid/widget/ProgressBar;

.field public songName:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a0222

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->imageViewAnimation:Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 14
    .line 15
    const v0, 0x7f0a005d

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->mRelativeLayout:Landroid/widget/RelativeLayout;

    .line 25
    .line 26
    const v0, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->mViewHolderImage:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v0, 0x7f0a04b5

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 45
    .line 46
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->songName:Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 47
    .line 48
    const v0, 0x7f0a04b7

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->artrsitView:Landroid/widget/TextView;

    .line 58
    .line 59
    const v0, 0x7f0a04b3

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/CheckBox;

    .line 67
    .line 68
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->mCheckBox:Landroid/widget/CheckBox;

    .line 69
    .line 70
    const v0, 0x7f0a04be

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/ImageView;

    .line 78
    .line 79
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->mQuality:Landroid/widget/ImageView;

    .line 80
    .line 81
    const v0, 0x7f0a06cc

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Landroid/widget/ImageView;

    .line 89
    .line 90
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->moption:Landroid/widget/ImageView;

    .line 91
    .line 92
    const v0, 0x7f0a074c

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Landroid/widget/ProgressBar;

    .line 100
    .line 101
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->progressBar:Landroid/widget/ProgressBar;

    .line 102
    .line 103
    const v0, 0x7f0a04b9

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Landroid/widget/ImageView;

    .line 111
    .line 112
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->mMmqShow:Landroid/widget/ImageView;

    .line 113
    .line 114
    const v0, 0x7f0a07e7

    .line 115
    .line 116
    .line 117
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Landroid/widget/ImageView;

    .line 122
    .line 123
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->mSongSource:Landroid/widget/ImageView;

    .line 124
    .line 125
    const v0, 0x7f0a04ed

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    check-cast v0, Landroid/widget/LinearLayout;

    .line 133
    .line 134
    iput-object v0, p0, Lcom/auraudio/music/tools/ViewHolderList;->mPlayCountContainer:Landroid/widget/LinearLayout;

    .line 135
    .line 136
    const v0, 0x7f0a0862

    .line 137
    .line 138
    .line 139
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    check-cast p1, Landroid/widget/TextView;

    .line 144
    .line 145
    iput-object p1, p0, Lcom/auraudio/music/tools/ViewHolderList;->mTvPlayCount:Landroid/widget/TextView;

    .line 146
    .line 147
    return-void
.end method
