.class public Lcom/apple/android/music/model/GroupingPageData;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field private id:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        alternate = {
            "iTunesBrandAdamId"
        }
        value = "id"
    .end annotation
.end field

.field private languages:Lcom/apple/android/music/model/ShowsAndMoviesLanguages;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "languages"
    .end annotation
.end field

.field private linksPageModule:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/GenresLinksTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "links"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field

.field liveURLData:Lcom/apple/android/music/model/LiveUrlData;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "liveURLData"
    .end annotation
.end field

.field public metricsBase:Lcom/apple/android/music/model/MetricsBase;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "metricsBase"
    .end annotation
.end field

.field private musicArtists:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "musicArtists"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private otherEpisodes:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "otherEpisodes"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private radioLinks:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/GenresLinksTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "radioLinks"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation
.end field

.field private rootPageModule:Lcom/apple/android/music/model/PageModule;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/FcStructureTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "fcStructure"
    .end annotation
.end field

.field private unAvailableContentIds:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/JsonAdapter;
        value = Lcom/apple/android/music/typeadapter/UnavailableContentTypeAdapter;
    .end annotation

    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "unAvailableContentIds"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private xmerchAdamIds:Ljava/util/List;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "xmerchAdamIds"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/model/GroupingPageData;->unAvailableContentIds:Ljava/util/List;

    .line 7
    .line 8
    iput-object v0, p0, Lcom/apple/android/music/model/GroupingPageData;->linksPageModule:Ljava/util/List;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/model/GroupingPageData;->radioLinks:Ljava/util/List;

    .line 11
    .line 12
    iput-object v0, p0, Lcom/apple/android/music/model/GroupingPageData;->xmerchAdamIds:Ljava/util/List;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLanguages()Lcom/apple/android/music/model/ShowsAndMoviesLanguages;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->languages:Lcom/apple/android/music/model/ShowsAndMoviesLanguages;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLinksPageModule()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->linksPageModule:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLiveURLData()Lcom/apple/android/music/model/LiveUrlData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->liveURLData:Lcom/apple/android/music/model/LiveUrlData;

    .line 2
    .line 3
    return-object p0
.end method

.method public getMusicArtists()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->musicArtists:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getOtherEpisodes()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->otherEpisodes:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRadioLinks()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/Link;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->radioLinks:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getRootPageModule()Lcom/apple/android/music/model/PageModule;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/model/GroupingPageData;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    if-eqz v0, :cond_8

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_8

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/apple/android/music/model/PageModule;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    const/16 v3, 0x13c

    .line 30
    .line 31
    if-eq v2, v3, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/16 v3, 0x146

    .line 38
    .line 39
    if-eq v2, v3, :cond_1

    .line 40
    .line 41
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    const/16 v3, 0x13d

    .line 46
    .line 47
    if-eq v2, v3, :cond_1

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    const/16 v3, 0x1e8

    .line 54
    .line 55
    if-eq v2, v3, :cond_1

    .line 56
    .line 57
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getKind()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    const/16 v3, 0x1e9

    .line 62
    .line 63
    if-ne v2, v3, :cond_0

    .line 64
    .line 65
    :cond_1
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    const-string v3, "subscriptionCover"

    .line 74
    .line 75
    const-string v4, "subscriptionHero"

    .line 76
    .line 77
    if-nez v2, :cond_5

    .line 78
    .line 79
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getChildren()Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    :cond_2
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 88
    .line 89
    .line 90
    move-result v2

    .line 91
    if-eqz v2, :cond_0

    .line 92
    .line 93
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Lcom/apple/android/music/model/PageModule;

    .line 98
    .line 99
    invoke-virtual {v2}, Lcom/apple/android/music/model/PageModule;->getItemCount()I

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-lez v5, :cond_2

    .line 104
    .line 105
    const/4 v5, 0x0

    .line 106
    invoke-virtual {v2, v5}, Lcom/apple/android/music/model/PageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    invoke-virtual {v2, v5}, Lcom/apple/android/music/model/PageModule;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 111
    .line 112
    .line 113
    move-result-object v5

    .line 114
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    invoke-interface {v5, v7}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    instance-of v7, v6, Lcom/apple/android/music/model/Link;

    .line 123
    .line 124
    if-eqz v7, :cond_3

    .line 125
    .line 126
    invoke-virtual {v2}, Lcom/apple/android/music/model/PageModule;->getImageUrl()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v5

    .line 130
    :cond_3
    if-nez v5, :cond_4

    .line 131
    .line 132
    invoke-interface {v6}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    :cond_4
    if-nez v5, :cond_2

    .line 137
    .line 138
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 139
    .line 140
    .line 141
    goto :goto_0

    .line 142
    :cond_5
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getContentItems()Ljava/util/List;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    :cond_6
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    if-eqz v2, :cond_0

    .line 155
    .line 156
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 161
    .line 162
    if-eqz v2, :cond_6

    .line 163
    .line 164
    filled-new-array {v4, v3}, [Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    invoke-interface {v2, v5}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrlWithEditorialType([Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v5

    .line 172
    if-nez v5, :cond_7

    .line 173
    .line 174
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getImageUrl()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v5

    .line 178
    :cond_7
    if-nez v5, :cond_6

    .line 179
    .line 180
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 181
    .line 182
    .line 183
    goto :goto_1

    .line 184
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 185
    .line 186
    return-object p0
.end method

.method public getUnAvailableContentIds()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->unAvailableContentIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getXmerchAdamIds()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/GroupingPageData;->xmerchAdamIds:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/GroupingPageData;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setLiveURLData(Lcom/apple/android/music/model/LiveUrlData;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/GroupingPageData;->liveURLData:Lcom/apple/android/music/model/LiveUrlData;

    .line 2
    .line 3
    return-void
.end method

.method public setRootPageModule(Lcom/apple/android/music/model/PageModule;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/GroupingPageData;->rootPageModule:Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    return-void
.end method
