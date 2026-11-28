.class public Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp6/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->c(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp6/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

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
    .locals 3

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const p3, 0x7f0d01d1

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;

    .line 22
    .line 23
    invoke-direct {p3, p0}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->d:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v0, 0x7f0a04b5

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->a:Landroid/widget/TextView;

    .line 47
    .line 48
    const v0, 0x7f0a04b7

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->b:Landroid/widget/TextView;

    .line 58
    .line 59
    const v0, 0x7f0a04b6

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/TextView;

    .line 67
    .line 68
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->c:Landroid/widget/TextView;

    .line 69
    .line 70
    const v0, 0x7f0a04b9

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/ImageView;

    .line 78
    .line 79
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->g:Landroid/widget/ImageView;

    .line 80
    .line 81
    const v0, 0x7f0a01fb

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->e:Landroid/view/View;

    .line 89
    .line 90
    const v0, 0x7f0a06cc

    .line 91
    .line 92
    .line 93
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    check-cast v0, Landroid/widget/ImageView;

    .line 98
    .line 99
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->f:Landroid/widget/ImageView;

    .line 100
    .line 101
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object p3

    .line 109
    check-cast p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;

    .line 110
    .line 111
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 112
    .line 113
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

    .line 114
    .line 115
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    check-cast v1, Lp6/b;

    .line 120
    .line 121
    invoke-virtual {v1}, Lp6/b;->c()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    iget-object v2, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->d:Landroid/widget/ImageView;

    .line 126
    .line 127
    invoke-static {v0, v1, v2}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->C3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->a:Landroid/widget/TextView;

    .line 131
    .line 132
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

    .line 133
    .line 134
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    check-cast v1, Lp6/b;

    .line 139
    .line 140
    invoke-virtual {v1}, Lp6/b;->d()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 145
    .line 146
    .line 147
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->b:Landroid/widget/TextView;

    .line 148
    .line 149
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

    .line 150
    .line 151
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    check-cast v1, Lp6/b;

    .line 156
    .line 157
    invoke-virtual {v1}, Lp6/b;->e()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v1

    .line 161
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 162
    .line 163
    .line 164
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->c:Landroid/widget/TextView;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

    .line 167
    .line 168
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v1

    .line 172
    check-cast v1, Lp6/b;

    .line 173
    .line 174
    invoke-virtual {v1}, Lp6/b;->g()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 179
    .line 180
    .line 181
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->b:Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;

    .line 182
    .line 183
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;->a:Ljava/util/List;

    .line 184
    .line 185
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    check-cast v1, Lp6/b;

    .line 190
    .line 191
    invoke-virtual {v1}, Lp6/b;->f()Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v1

    .line 195
    invoke-static {v0, v1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;->D3(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity;Ljava/lang/String;)Z

    .line 196
    .line 197
    .line 198
    move-result v0

    .line 199
    if-eqz v0, :cond_1

    .line 200
    .line 201
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->g:Landroid/widget/ImageView;

    .line 202
    .line 203
    const/4 v1, 0x0

    .line 204
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 205
    .line 206
    .line 207
    :cond_1
    iget-object p3, p3, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$b;->f:Landroid/widget/ImageView;

    .line 208
    .line 209
    new-instance v0, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$a;

    .line 210
    .line 211
    invoke-direct {v0, p0, p1}, Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d$a;-><init>(Lcom/auraudio/music/onlinesource/tidal/TidalAlbumGroupActivity$d;I)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {p3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 215
    .line 216
    .line 217
    return-object p2
.end method
