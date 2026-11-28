.class public final Lcom/apple/android/music/browse/TopChartViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/browse/TopChartViewModel;->prepareStoreData()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/model/TopChartsPageResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/browse/TopChartViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/browse/TopChartViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/browse/TopChartViewModel$a;->a:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Lcom/apple/android/music/model/TopChartsPageData;->getTopCharts()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string v0, "null pageData"

    .line 26
    .line 27
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/apple/android/music/model/TopChartsPageData;->getTopCharts()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    invoke-virtual {p1}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Lcom/apple/android/music/model/TopChartsPageData;->getTopCharts()Ljava/util/List;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    goto :goto_1

    .line 63
    :cond_1
    const-string v0, "null"

    .line 64
    .line 65
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1}, Lcom/apple/android/music/model/TopChartsPageResponse;->getRootPageModule()Lcom/apple/android/music/model/PageModule;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-static {v0}, Lcom/apple/android/music/browse/TopChartViewModel;->f(Lcom/apple/android/music/model/PageModule;)V

    .line 73
    .line 74
    .line 75
    iget-object p0, p0, Lcom/apple/android/music/browse/TopChartViewModel$a;->a:Lcom/apple/android/music/browse/TopChartViewModel;

    .line 76
    .line 77
    invoke-static {p0, p1}, Lcom/apple/android/music/browse/TopChartViewModel;->d(Lcom/apple/android/music/browse/TopChartViewModel;Lcom/apple/android/music/model/TopChartsPageResponse;)V

    .line 78
    .line 79
    .line 80
    new-instance p1, Lcom/apple/android/music/browse/q;

    .line 81
    .line 82
    invoke-virtual {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->getTitle()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-static {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->c(Lcom/apple/android/music/browse/TopChartViewModel;)Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/browse/q;-><init>(Ljava/lang/String;Lcom/apple/android/music/model/TopChartsPageResponse;)V

    .line 91
    .line 92
    .line 93
    invoke-static {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->c(Lcom/apple/android/music/browse/TopChartViewModel;)Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {v0}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    iget-object v0, v0, Lcom/apple/android/music/model/TopChartsPageData;->selectedTopChartGenre:Lcom/apple/android/music/model/Link;

    .line 102
    .line 103
    invoke-virtual {p0, v0}, Lcom/apple/android/music/browse/TopChartViewModel;->setSelectedChartGenre(Lcom/apple/android/music/model/Link;)V

    .line 104
    .line 105
    .line 106
    invoke-static {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->c(Lcom/apple/android/music/browse/TopChartViewModel;)Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {v0}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    iget-object v0, v0, Lcom/apple/android/music/model/TopChartsPageData;->topChartGenreLinks:Lcom/apple/android/music/model/Link;

    .line 115
    .line 116
    if-eqz v0, :cond_2

    .line 117
    .line 118
    invoke-static {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->c(Lcom/apple/android/music/browse/TopChartViewModel;)Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-virtual {v0}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iget-object v0, v0, Lcom/apple/android/music/model/TopChartsPageData;->topChartGenreLinks:Lcom/apple/android/music/model/Link;

    .line 127
    .line 128
    invoke-virtual {v0}, Lcom/apple/android/music/model/Link;->getChildren()Ljava/util/List;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    if-eqz v0, :cond_2

    .line 133
    .line 134
    new-instance v0, Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-static {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->c(Lcom/apple/android/music/browse/TopChartViewModel;)Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v1}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    iget-object v1, v1, Lcom/apple/android/music/model/TopChartsPageData;->topChartGenreLinks:Lcom/apple/android/music/model/Link;

    .line 145
    .line 146
    invoke-virtual {v1}, Lcom/apple/android/music/model/Link;->getChildren()Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v1

    .line 150
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 151
    .line 152
    .line 153
    invoke-static {p0, v0}, Lcom/apple/android/music/browse/TopChartViewModel;->e(Lcom/apple/android/music/browse/TopChartViewModel;Ljava/util/ArrayList;)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->getChartGenreList()Ljava/util/List;

    .line 157
    .line 158
    .line 159
    move-result-object v0

    .line 160
    invoke-static {p0}, Lcom/apple/android/music/browse/TopChartViewModel;->c(Lcom/apple/android/music/browse/TopChartViewModel;)Lcom/apple/android/music/model/TopChartsPageResponse;

    .line 161
    .line 162
    .line 163
    move-result-object v1

    .line 164
    invoke-virtual {v1}, Lcom/apple/android/music/model/TopChartsPageResponse;->getPageData()Lcom/apple/android/music/model/TopChartsPageData;

    .line 165
    .line 166
    .line 167
    move-result-object v1

    .line 168
    iget-object v1, v1, Lcom/apple/android/music/model/TopChartsPageData;->topChartGenreLinks:Lcom/apple/android/music/model/Link;

    .line 169
    .line 170
    const/4 v2, 0x0

    .line 171
    invoke-interface {v0, v2, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/common/StoreResponseViewModel;->getPageResponse()Landroidx/lifecycle/MutableLiveData;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 179
    .line 180
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 181
    .line 182
    const/4 v2, 0x0

    .line 183
    invoke-direct {v0, v1, p1, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 187
    .line 188
    .line 189
    return-void
.end method
