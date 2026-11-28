.class public Lcom/auraudio/music/onlinesource/sonyhires/e$b;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/e;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->b:Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->a:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/e$b;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->c(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;I)Landroid/view/View;
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->b:Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const v1, 0x7f0d01c4

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const v1, 0x7f0a04b5

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    check-cast v1, Landroid/widget/TextView;

    .line 27
    .line 28
    const v2, 0x7f0a04b7

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    check-cast v2, Landroid/widget/TextView;

    .line 36
    .line 37
    const v3, 0x7f0a04b4

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    check-cast v3, Landroid/widget/ImageView;

    .line 45
    .line 46
    const v4, 0x7f0a08b8

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Landroid/widget/TextView;

    .line 54
    .line 55
    const/4 v5, 0x1

    .line 56
    add-int/2addr p2, v5

    .line 57
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    new-array v5, v5, [Ljava/lang/Object;

    .line 62
    .line 63
    const/4 v6, 0x0

    .line 64
    aput-object p2, v5, v6

    .line 65
    .line 66
    const-string p2, "%02d"

    .line 67
    .line 68
    invoke-static {p2, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p2

    .line 72
    invoke-virtual {v4, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v1, v6}, Landroid/view/View;->setFocusable(Z)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v6}, Landroid/widget/TextView;->setEnabled(Z)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p2

    .line 92
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 93
    .line 94
    .line 95
    move-result v1

    .line 96
    if-nez v1, :cond_1

    .line 97
    .line 98
    const-string v1, "null"

    .line 99
    .line 100
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_0

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_0
    invoke-virtual {v2, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    :goto_0
    const/16 p2, 0x8

    .line 112
    .line 113
    invoke-virtual {v2, p2}, Landroid/view/View;->setVisibility(I)V

    .line 114
    .line 115
    .line 116
    :goto_1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->b:Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 117
    .line 118
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-static {p2, p1, v3}, Lcom/auraudio/music/onlinesource/sonyhires/e;->B1(Lcom/auraudio/music/onlinesource/sonyhires/e;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 123
    .line 124
    .line 125
    return-object v0
.end method

.method public final c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->a:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->a:Ljava/util/List;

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

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->getItem(I)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->b:Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 11
    .line 12
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    const v0, 0x7f0d02b9

    .line 21
    .line 22
    .line 23
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/e$b;)V

    .line 30
    .line 31
    .line 32
    const v1, 0x7f0a06dd

    .line 33
    .line 34
    .line 35
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Landroid/widget/TextView;

    .line 40
    .line 41
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;->a:Landroid/widget/TextView;

    .line 42
    .line 43
    const v1, 0x7f0a06df

    .line 44
    .line 45
    .line 46
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Landroid/widget/FrameLayout;

    .line 51
    .line 52
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;->c:Landroid/widget/FrameLayout;

    .line 53
    .line 54
    const v1, 0x7f0a06dc

    .line 55
    .line 56
    .line 57
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Landroid/widget/TextView;

    .line 62
    .line 63
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;->b:Landroid/widget/TextView;

    .line 64
    .line 65
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;

    .line 74
    .line 75
    :goto_0
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;->a:Landroid/widget/TextView;

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;->getName()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 82
    .line 83
    .line 84
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;->b:Landroid/widget/TextView;

    .line 85
    .line 86
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->b:Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 87
    .line 88
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/e;->z1(Lcom/auraudio/music/onlinesource/sonyhires/e;)Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingInfoBean;->getName()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyRankingCategoryBean;->getTrackList()Ljava/util/List;

    .line 100
    .line 101
    .line 102
    move-result-object p1

    .line 103
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-lez v1, :cond_2

    .line 108
    .line 109
    iget-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;->c:Landroid/widget/FrameLayout;

    .line 110
    .line 111
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v1

    .line 115
    check-cast v1, Landroid/widget/LinearLayout;

    .line 116
    .line 117
    if-nez v1, :cond_2

    .line 118
    .line 119
    new-instance v1, Landroid/widget/LinearLayout;

    .line 120
    .line 121
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->b:Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 122
    .line 123
    invoke-static {v2}, Lcom/auraudio/music/onlinesource/sonyhires/e;->A1(Lcom/auraudio/music/onlinesource/sonyhires/e;)Landroid/app/Activity;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    invoke-direct {v1, v2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 128
    .line 129
    .line 130
    const/4 v2, 0x1

    .line 131
    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 132
    .line 133
    .line 134
    const/4 v2, 0x0

    .line 135
    :goto_1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-ge v2, v3, :cond_1

    .line 140
    .line 141
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v3

    .line 145
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 146
    .line 147
    invoke-virtual {p0, v3, v2}, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->b(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    invoke-virtual {v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 152
    .line 153
    .line 154
    add-int/lit8 v2, v2, 0x1

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/e$b;->b:Lcom/auraudio/music/onlinesource/sonyhires/e;

    .line 158
    .line 159
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 164
    .line 165
    .line 166
    move-result-object p1

    .line 167
    const v2, 0x7f0d02fe

    .line 168
    .line 169
    .line 170
    invoke-virtual {p1, v2, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    invoke-virtual {v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 175
    .line 176
    .line 177
    iget-object p1, v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;->c:Landroid/widget/FrameLayout;

    .line 178
    .line 179
    invoke-virtual {p1, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 180
    .line 181
    .line 182
    iget-object p1, v0, Lcom/auraudio/music/onlinesource/sonyhires/e$b$a;->c:Landroid/widget/FrameLayout;

    .line 183
    .line 184
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 185
    .line 186
    .line 187
    :cond_2
    return-object p2
.end method
