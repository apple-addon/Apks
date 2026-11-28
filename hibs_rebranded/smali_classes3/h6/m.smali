.class public Lh6/m;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/m$c;,
        Lh6/m$a;,
        Lh6/m$b;
    }
.end annotation


# static fields
.field public static g:Ljava/lang/String; = "DOWNLOAD_LIST"

.field public static final h:Ljava/lang/String; = "SonyDownloadingAdapter"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lh6/m;->d:Ljava/util/List;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lh6/m;->e:Ljava/util/List;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lh6/m;->f:Ljava/util/List;

    .line 24
    .line 25
    iput-object p1, p0, Lh6/m;->a:Landroid/content/Context;

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lh6/m;->f:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh6/m;->f:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/m;->f:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lh6/m;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    .line 1
    int-to-long v0, p1

    .line 2
    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lh6/m;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const p3, 0x7f0d0296

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    new-instance p3, Lh6/m$c;

    .line 18
    .line 19
    invoke-direct {p3, p0}, Lh6/m$c;-><init>(Lh6/m;)V

    .line 20
    .line 21
    .line 22
    const v0, 0x7f0a0208

    .line 23
    .line 24
    .line 25
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/widget/TextView;

    .line 30
    .line 31
    iput-object v0, p3, Lh6/m$c;->a:Landroid/widget/TextView;

    .line 32
    .line 33
    const v0, 0x7f0a0207

    .line 34
    .line 35
    .line 36
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/TextView;

    .line 41
    .line 42
    iput-object v0, p3, Lh6/m$c;->b:Landroid/widget/TextView;

    .line 43
    .line 44
    const v0, 0x7f0a0209

    .line 45
    .line 46
    .line 47
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/widget/TextView;

    .line 52
    .line 53
    iput-object v0, p3, Lh6/m$c;->c:Landroid/widget/TextView;

    .line 54
    .line 55
    const v0, 0x7f0a0206

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    check-cast v0, Landroid/widget/ProgressBar;

    .line 63
    .line 64
    iput-object v0, p3, Lh6/m$c;->d:Landroid/widget/ProgressBar;

    .line 65
    .line 66
    const v0, 0x7f0a013a

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroid/widget/ImageButton;

    .line 74
    .line 75
    iput-object v0, p3, Lh6/m$c;->e:Landroid/widget/ImageButton;

    .line 76
    .line 77
    const v0, 0x7f0a065b

    .line 78
    .line 79
    .line 80
    invoke-static {p2, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    check-cast v0, Landroid/widget/ImageButton;

    .line 85
    .line 86
    iput-object v0, p3, Lh6/m$c;->f:Landroid/widget/ImageButton;

    .line 87
    .line 88
    const v0, 0x7f0a0409

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    check-cast v0, Landroid/widget/ImageView;

    .line 96
    .line 97
    iput-object v0, p3, Lh6/m$c;->g:Landroid/widget/ImageView;

    .line 98
    .line 99
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p3

    .line 107
    check-cast p3, Lh6/m$c;

    .line 108
    .line 109
    :goto_0
    iget-object v0, p0, Lh6/m;->f:Ljava/util/List;

    .line 110
    .line 111
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->getSonyAudioInfoBean()Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    iget-object v1, p3, Lh6/m$c;->a:Landroid/widget/TextView;

    .line 122
    .line 123
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 128
    .line 129
    .line 130
    iget-object v1, p3, Lh6/m$c;->e:Landroid/widget/ImageButton;

    .line 131
    .line 132
    new-instance v2, Lh6/m$a;

    .line 133
    .line 134
    invoke-direct {v2, p0, p1}, Lh6/m$a;-><init>(Lh6/m;Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->isDownloading()Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-eqz v1, :cond_1

    .line 145
    .line 146
    iget-object v1, p3, Lh6/m$c;->c:Landroid/widget/TextView;

    .line 147
    .line 148
    const-string v2, "\u6b63\u5728\u4e0b\u8f7d"

    .line 149
    .line 150
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 151
    .line 152
    .line 153
    new-instance v1, Lh6/m$b;

    .line 154
    .line 155
    invoke-direct {v1, p0, p3}, Lh6/m$b;-><init>(Lh6/m;Lh6/m$c;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;->setDownloadListener(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/action/FinalDownFileResult;)V

    .line 159
    .line 160
    .line 161
    goto :goto_1

    .line 162
    :cond_1
    iget-object p1, p3, Lh6/m$c;->c:Landroid/widget/TextView;

    .line 163
    .line 164
    const-string v1, "\u6392\u961f\u4e2d"

    .line 165
    .line 166
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 167
    .line 168
    .line 169
    iget-object p1, p3, Lh6/m$c;->b:Landroid/widget/TextView;

    .line 170
    .line 171
    const/4 v1, 0x4

    .line 172
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 173
    .line 174
    .line 175
    :goto_1
    iget-object p1, p0, Lh6/m;->a:Landroid/content/Context;

    .line 176
    .line 177
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 178
    .line 179
    .line 180
    move-result-object p1

    .line 181
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {p1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    const v0, 0x7f08048f

    .line 190
    .line 191
    .line 192
    invoke-virtual {p1, v0}, LI2/f;->x0(I)LI2/f;

    .line 193
    .line 194
    .line 195
    move-result-object p1

    .line 196
    iget-object p3, p3, Lh6/m$c;->g:Landroid/widget/ImageView;

    .line 197
    .line 198
    invoke-virtual {p1, p3}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 199
    .line 200
    .line 201
    return-object p2
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lh6/m;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/NetStatus;->isNetwork_Normal(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
