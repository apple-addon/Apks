.class public final Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;
.super LDa/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;,
        Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;",
        "LDa/a;",
        "<init>",
        "()V",
        "a",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic u0:I


# instance fields
.field public f0:Lq8/k5;

.field public g0:Landroidx/viewpager2/widget/ViewPager2;

.field public h0:Lcom/apple/android/music/common/views/CustomSearchView;

.field public i0:I

.field public j0:Z

.field public k0:I

.field public l0:LGa/e;

.field public m0:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Lz9/f;",
            ">;"
        }
    .end annotation
.end field

.field public final n0:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public o0:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;

.field public p0:Lcom/google/android/material/tabs/c;

.field public q0:Lcom/apple/android/music/library2/y;

.field public final r0:Landroidx/lifecycle/d0;

.field public final s0:Landroidx/lifecycle/d0;

.field public final t0:Lcom/apple/android/music/search/fragments/viewpager/h;


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    invoke-direct {p0}, LDa/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->i0:I

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->j0:Z

    .line 9
    .line 10
    new-instance v0, Ljava/util/HashMap;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->n0:Ljava/util/HashMap;

    .line 16
    .line 17
    new-instance v0, LBa/A;

    .line 18
    .line 19
    const/4 v1, 0x5

    .line 20
    invoke-direct {v0, p0, v1}, LBa/A;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    new-instance v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$c;

    .line 24
    .line 25
    invoke-direct {v1, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$c;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V

    .line 26
    .line 27
    .line 28
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 29
    .line 30
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$d;

    .line 31
    .line 32
    invoke-direct {v3, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$d;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$c;)V

    .line 33
    .line 34
    .line 35
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 40
    .line 41
    const-class v4, Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    new-instance v5, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$e;

    .line 48
    .line 49
    invoke-direct {v5, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$e;-><init>(Lai/k;)V

    .line 50
    .line 51
    .line 52
    new-instance v6, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$f;

    .line 53
    .line 54
    invoke-direct {v6, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$f;-><init>(Lai/k;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p0, v4, v5, v6, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->r0:Landroidx/lifecycle/d0;

    .line 62
    .line 63
    new-instance v0, LG5/d;

    .line 64
    .line 65
    const/4 v1, 0x4

    .line 66
    invoke-direct {v0, p0, v1}, LG5/d;-><init>(Ljava/lang/Object;I)V

    .line 67
    .line 68
    .line 69
    new-instance v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$g;

    .line 70
    .line 71
    invoke-direct {v1, p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$g;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V

    .line 72
    .line 73
    .line 74
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$h;

    .line 75
    .line 76
    invoke-direct {v4, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$h;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$g;)V

    .line 77
    .line 78
    .line 79
    invoke-static {v2, v4}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const-class v2, Lcom/apple/android/music/search2/RecentlySearchedViewModel;

    .line 84
    .line 85
    invoke-virtual {v3, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$i;

    .line 90
    .line 91
    invoke-direct {v3, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$i;-><init>(Lai/k;)V

    .line 92
    .line 93
    .line 94
    new-instance v4, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$j;

    .line 95
    .line 96
    invoke-direct {v4, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$j;-><init>(Lai/k;)V

    .line 97
    .line 98
    .line 99
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->s0:Landroidx/lifecycle/d0;

    .line 104
    .line 105
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/h;

    .line 106
    .line 107
    invoke-direct {v0, p0}, Lcom/apple/android/music/search/fragments/viewpager/h;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V

    .line 108
    .line 109
    .line 110
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->t0:Lcom/apple/android/music/search/fragments/viewpager/h;

    .line 111
    .line 112
    return-void
.end method

.method public static I1(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;Lcom/apple/android/music/common/T0;)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    const/4 v6, 0x1

    .line 6
    const-string v2, "viewModelResult"

    .line 7
    .line 8
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v2, v1, LDa/a;->T:Landroidx/recyclerview/widget/RecyclerView;

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object v2, v0, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 19
    .line 20
    const/4 v7, -0x1

    .line 21
    if-nez v2, :cond_1

    .line 22
    .line 23
    move v2, v7

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    sget-object v3, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$b;->a:[I

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    aget v2, v3, v2

    .line 32
    .line 33
    :goto_0
    const/4 v8, 0x0

    .line 34
    if-eq v2, v6, :cond_62

    .line 35
    .line 36
    const/4 v3, 0x3

    .line 37
    const/4 v4, 0x2

    .line 38
    if-eq v2, v4, :cond_3

    .line 39
    .line 40
    if-eq v2, v3, :cond_3

    .line 41
    .line 42
    const/4 v0, 0x4

    .line 43
    if-eq v2, v0, :cond_2

    .line 44
    .line 45
    goto/16 :goto_36

    .line 46
    .line 47
    :cond_2
    invoke-virtual {v1}, LDa/a;->C1()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v1, v8}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->showResponseErrorPage(Z)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_3
    invoke-virtual {v1}, LDa/a;->C1()V

    .line 55
    .line 56
    .line 57
    iget-object v2, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->m0:Ljava/util/HashMap;

    .line 58
    .line 59
    if-nez v2, :cond_4d

    .line 60
    .line 61
    iget-object v0, v0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 62
    .line 63
    check-cast v0, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;

    .line 64
    .line 65
    if-eqz v0, :cond_4c

    .line 66
    .line 67
    iget-object v0, v0, Lcom/apple/android/music/search/Search2PageResultsViewModel$d;->a:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;

    .line 68
    .line 69
    if-eqz v0, :cond_4c

    .line 70
    .line 71
    iget-object v2, v1, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 72
    .line 73
    if-eqz v2, :cond_5

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSearchResultsResponse()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    if-eqz v5, :cond_4

    .line 80
    .line 81
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getQueryContext()Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    goto :goto_1

    .line 86
    :cond_4
    const/4 v5, 0x0

    .line 87
    :goto_1
    iput-object v5, v2, Lcom/apple/android/music/search/SearchViewModel;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 88
    .line 89
    :cond_5
    iget-object v2, v1, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 90
    .line 91
    if-eqz v2, :cond_7

    .line 92
    .line 93
    iget-object v2, v2, Lcom/apple/android/music/search/SearchViewModel;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 94
    .line 95
    if-eqz v2, :cond_7

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 98
    .line 99
    .line 100
    move-result-object v5

    .line 101
    if-eqz v5, :cond_6

    .line 102
    .line 103
    invoke-virtual {v5}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    if-eqz v5, :cond_6

    .line 108
    .line 109
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 110
    .line 111
    .line 112
    move-result-object v5

    .line 113
    if-eqz v5, :cond_6

    .line 114
    .line 115
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getDataSetId()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    goto :goto_2

    .line 120
    :cond_6
    const/4 v5, 0x0

    .line 121
    :goto_2
    invoke-virtual {v2, v5}, Lcom/apple/android/music/mediaapi/models/QueryContext;->setDataSetId(Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    :cond_7
    iget-object v2, v1, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 125
    .line 126
    if-eqz v2, :cond_8

    .line 127
    .line 128
    iget-object v5, v2, Lcom/apple/android/music/search/SearchViewModel;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 129
    .line 130
    if-eqz v5, :cond_8

    .line 131
    .line 132
    invoke-virtual {v2}, Lcom/apple/android/music/search/SearchViewModel;->getNewSearchTerm()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    invoke-virtual {v5, v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->setSearchTerm(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    :cond_8
    iget-object v2, v1, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 140
    .line 141
    if-eqz v2, :cond_a

    .line 142
    .line 143
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSearchResultsResponse()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 144
    .line 145
    .line 146
    move-result-object v5

    .line 147
    if-eqz v5, :cond_9

    .line 148
    .line 149
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getQueryContext()Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    if-eqz v5, :cond_9

    .line 154
    .line 155
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 156
    .line 157
    .line 158
    move-result-object v5

    .line 159
    goto :goto_3

    .line 160
    :cond_9
    const/4 v5, 0x0

    .line 161
    :goto_3
    iput-object v5, v2, Lcom/apple/android/music/search/SearchViewModel;->citations:[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 162
    .line 163
    :cond_a
    iget-object v2, v1, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 164
    .line 165
    if-eqz v2, :cond_c

    .line 166
    .line 167
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSearchResultsResponse()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    if-eqz v5, :cond_b

    .line 172
    .line 173
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getQueryContext()Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 174
    .line 175
    .line 176
    move-result-object v5

    .line 177
    if-eqz v5, :cond_b

    .line 178
    .line 179
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getLinks()[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    goto :goto_4

    .line 184
    :cond_b
    const/4 v5, 0x0

    .line 185
    :goto_4
    iput-object v5, v2, Lcom/apple/android/music/search/SearchViewModel;->links:[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 186
    .line 187
    :cond_c
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSearchResultsResponse()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    if-eqz v2, :cond_d

    .line 192
    .line 193
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse;->getQueryContext()Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    goto :goto_5

    .line 198
    :cond_d
    const/4 v2, 0x0

    .line 199
    :goto_5
    iget-object v5, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 200
    .line 201
    if-eqz v5, :cond_f

    .line 202
    .line 203
    if-eqz v2, :cond_e

    .line 204
    .line 205
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getText()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v10

    .line 209
    goto :goto_6

    .line 210
    :cond_e
    const/4 v10, 0x0

    .line 211
    :goto_6
    invoke-virtual {v5, v10}, Lq8/k5;->t0(Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    :cond_f
    iget-object v5, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 215
    .line 216
    if-eqz v5, :cond_11

    .line 217
    .line 218
    if-eqz v2, :cond_10

    .line 219
    .line 220
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getAnswer()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v10

    .line 224
    goto :goto_7

    .line 225
    :cond_10
    const/4 v10, 0x0

    .line 226
    :goto_7
    invoke-virtual {v5, v10}, Lq8/k5;->u0(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    :cond_11
    iget-object v5, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 230
    .line 231
    if-eqz v5, :cond_25

    .line 232
    .line 233
    if-eqz v2, :cond_15

    .line 234
    .line 235
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 236
    .line 237
    .line 238
    move-result-object v10

    .line 239
    if-eqz v10, :cond_15

    .line 240
    .line 241
    array-length v10, v10

    .line 242
    if-nez v10, :cond_12

    .line 243
    .line 244
    goto :goto_9

    .line 245
    :cond_12
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 246
    .line 247
    .line 248
    move-result-object v10

    .line 249
    if-eqz v10, :cond_13

    .line 250
    .line 251
    array-length v10, v10

    .line 252
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 253
    .line 254
    .line 255
    move-result-object v10

    .line 256
    goto :goto_8

    .line 257
    :cond_13
    const/4 v10, 0x0

    .line 258
    :goto_8
    if-nez v10, :cond_14

    .line 259
    .line 260
    goto :goto_a

    .line 261
    :cond_14
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 262
    .line 263
    .line 264
    move-result v11

    .line 265
    if-nez v11, :cond_16

    .line 266
    .line 267
    :cond_15
    :goto_9
    const/4 v3, 0x0

    .line 268
    goto/16 :goto_16

    .line 269
    .line 270
    :cond_16
    :goto_a
    if-nez v10, :cond_17

    .line 271
    .line 272
    goto :goto_b

    .line 273
    :cond_17
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 274
    .line 275
    .line 276
    move-result v11

    .line 277
    if-ne v11, v6, :cond_18

    .line 278
    .line 279
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 280
    .line 281
    .line 282
    move-result-object v3

    .line 283
    if-eqz v3, :cond_15

    .line 284
    .line 285
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 290
    .line 291
    if-eqz v3, :cond_15

    .line 292
    .line 293
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    goto/16 :goto_16

    .line 298
    .line 299
    :cond_18
    :goto_b
    const-string v11, "getString(...)"

    .line 300
    .line 301
    if-nez v10, :cond_19

    .line 302
    .line 303
    goto :goto_e

    .line 304
    :cond_19
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 305
    .line 306
    .line 307
    move-result v12

    .line 308
    if-ne v12, v4, :cond_1c

    .line 309
    .line 310
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 311
    .line 312
    .line 313
    move-result-object v3

    .line 314
    if-eqz v3, :cond_1a

    .line 315
    .line 316
    aget-object v3, v3, v8

    .line 317
    .line 318
    if-eqz v3, :cond_1a

    .line 319
    .line 320
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    goto :goto_c

    .line 325
    :cond_1a
    const/4 v3, 0x0

    .line 326
    :goto_c
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 327
    .line 328
    .line 329
    move-result-object v10

    .line 330
    if-eqz v10, :cond_1b

    .line 331
    .line 332
    aget-object v10, v10, v6

    .line 333
    .line 334
    if-eqz v10, :cond_1b

    .line 335
    .line 336
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v10

    .line 340
    goto :goto_d

    .line 341
    :cond_1b
    const/4 v10, 0x0

    .line 342
    :goto_d
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 343
    .line 344
    .line 345
    move-result-object v12

    .line 346
    const v13, 0x7f140b69

    .line 347
    .line 348
    .line 349
    invoke-virtual {v12, v13}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v12

    .line 353
    invoke-static {v12, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    filled-new-array {v3, v10}, [Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 361
    .line 362
    .line 363
    move-result-object v3

    .line 364
    invoke-static {v12, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    goto/16 :goto_16

    .line 369
    .line 370
    :cond_1c
    :goto_e
    if-nez v10, :cond_1d

    .line 371
    .line 372
    goto :goto_12

    .line 373
    :cond_1d
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    .line 374
    .line 375
    .line 376
    move-result v10

    .line 377
    if-ne v10, v3, :cond_21

    .line 378
    .line 379
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 380
    .line 381
    .line 382
    move-result-object v10

    .line 383
    if-eqz v10, :cond_1e

    .line 384
    .line 385
    aget-object v10, v10, v8

    .line 386
    .line 387
    if-eqz v10, :cond_1e

    .line 388
    .line 389
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v10

    .line 393
    goto :goto_f

    .line 394
    :cond_1e
    const/4 v10, 0x0

    .line 395
    :goto_f
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 396
    .line 397
    .line 398
    move-result-object v12

    .line 399
    if-eqz v12, :cond_1f

    .line 400
    .line 401
    aget-object v12, v12, v6

    .line 402
    .line 403
    if-eqz v12, :cond_1f

    .line 404
    .line 405
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v12

    .line 409
    goto :goto_10

    .line 410
    :cond_1f
    const/4 v12, 0x0

    .line 411
    :goto_10
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 412
    .line 413
    .line 414
    move-result-object v13

    .line 415
    if-eqz v13, :cond_20

    .line 416
    .line 417
    aget-object v13, v13, v4

    .line 418
    .line 419
    if-eqz v13, :cond_20

    .line 420
    .line 421
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v13

    .line 425
    goto :goto_11

    .line 426
    :cond_20
    const/4 v13, 0x0

    .line 427
    :goto_11
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 428
    .line 429
    .line 430
    move-result-object v14

    .line 431
    const v15, 0x7f140b23

    .line 432
    .line 433
    .line 434
    invoke-virtual {v14, v15}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v14

    .line 438
    invoke-static {v14, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 439
    .line 440
    .line 441
    filled-new-array {v10, v12, v13}, [Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object v10

    .line 445
    invoke-static {v10, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object v3

    .line 449
    invoke-static {v14, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 450
    .line 451
    .line 452
    move-result-object v3

    .line 453
    goto :goto_16

    .line 454
    :cond_21
    :goto_12
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 455
    .line 456
    .line 457
    move-result-object v10

    .line 458
    if-eqz v10, :cond_22

    .line 459
    .line 460
    aget-object v10, v10, v8

    .line 461
    .line 462
    if-eqz v10, :cond_22

    .line 463
    .line 464
    invoke-virtual {v10}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v10

    .line 468
    goto :goto_13

    .line 469
    :cond_22
    const/4 v10, 0x0

    .line 470
    :goto_13
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 471
    .line 472
    .line 473
    move-result-object v12

    .line 474
    if-eqz v12, :cond_23

    .line 475
    .line 476
    aget-object v12, v12, v6

    .line 477
    .line 478
    if-eqz v12, :cond_23

    .line 479
    .line 480
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/Citation;->getSource()Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object v12

    .line 484
    goto :goto_14

    .line 485
    :cond_23
    const/4 v12, 0x0

    .line 486
    :goto_14
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getCitations()[Lcom/apple/android/music/mediaapi/models/internals/Citation;

    .line 487
    .line 488
    .line 489
    move-result-object v13

    .line 490
    if-eqz v13, :cond_24

    .line 491
    .line 492
    array-length v13, v13

    .line 493
    goto :goto_15

    .line 494
    :cond_24
    move v13, v8

    .line 495
    :goto_15
    sub-int/2addr v13, v4

    .line 496
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 497
    .line 498
    .line 499
    move-result-object v14

    .line 500
    const v15, 0x7f1406b2

    .line 501
    .line 502
    .line 503
    invoke-virtual {v14, v15}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 504
    .line 505
    .line 506
    move-result-object v14

    .line 507
    invoke-static {v14, v11}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 508
    .line 509
    .line 510
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 511
    .line 512
    .line 513
    move-result-object v11

    .line 514
    filled-new-array {v10, v12, v11}, [Ljava/lang/Object;

    .line 515
    .line 516
    .line 517
    move-result-object v10

    .line 518
    invoke-static {v10, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 519
    .line 520
    .line 521
    move-result-object v3

    .line 522
    invoke-static {v14, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 523
    .line 524
    .line 525
    move-result-object v3

    .line 526
    :goto_16
    invoke-virtual {v5, v3}, Lq8/k5;->s0(Ljava/lang/String;)V

    .line 527
    .line 528
    .line 529
    :cond_25
    if-eqz v2, :cond_26

    .line 530
    .line 531
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getLinks()[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 532
    .line 533
    .line 534
    move-result-object v3

    .line 535
    goto :goto_17

    .line 536
    :cond_26
    const/4 v3, 0x0

    .line 537
    :goto_17
    if-eqz v3, :cond_37

    .line 538
    .line 539
    array-length v3, v3

    .line 540
    if-nez v3, :cond_27

    .line 541
    .line 542
    goto/16 :goto_1f

    .line 543
    .line 544
    :cond_27
    if-eqz v2, :cond_28

    .line 545
    .line 546
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getText()Ljava/lang/String;

    .line 547
    .line 548
    .line 549
    move-result-object v3

    .line 550
    goto :goto_18

    .line 551
    :cond_28
    const/4 v3, 0x0

    .line 552
    :goto_18
    if-eqz v3, :cond_37

    .line 553
    .line 554
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 555
    .line 556
    .line 557
    move-result v3

    .line 558
    if-nez v3, :cond_29

    .line 559
    .line 560
    goto/16 :goto_1f

    .line 561
    .line 562
    :cond_29
    if-eqz v2, :cond_2a

    .line 563
    .line 564
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getText()Ljava/lang/String;

    .line 565
    .line 566
    .line 567
    move-result-object v3

    .line 568
    goto :goto_19

    .line 569
    :cond_2a
    const/4 v3, 0x0

    .line 570
    :goto_19
    const-string v5, ""

    .line 571
    .line 572
    if-eqz v3, :cond_2f

    .line 573
    .line 574
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 575
    .line 576
    .line 577
    move-result v3

    .line 578
    if-nez v3, :cond_2b

    .line 579
    .line 580
    goto :goto_1b

    .line 581
    :cond_2b
    if-eqz v2, :cond_2c

    .line 582
    .line 583
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getLinks()[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 584
    .line 585
    .line 586
    move-result-object v3

    .line 587
    if-eqz v3, :cond_2c

    .line 588
    .line 589
    invoke-static {v3}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v3

    .line 593
    check-cast v3, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 594
    .line 595
    if-eqz v3, :cond_2c

    .line 596
    .line 597
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;->getLabel()Ljava/lang/String;

    .line 598
    .line 599
    .line 600
    move-result-object v3

    .line 601
    if-nez v3, :cond_2d

    .line 602
    .line 603
    :cond_2c
    move-object v3, v5

    .line 604
    :cond_2d
    if-eqz v2, :cond_2e

    .line 605
    .line 606
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getText()Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v10

    .line 610
    goto :goto_1a

    .line 611
    :cond_2e
    const/4 v10, 0x0

    .line 612
    :goto_1a
    const-string v11, " "

    .line 613
    .line 614
    invoke-static {v10, v11, v3}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v3

    .line 618
    goto :goto_1c

    .line 619
    :cond_2f
    :goto_1b
    const/4 v3, 0x0

    .line 620
    :goto_1c
    iget-object v10, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 621
    .line 622
    if-eqz v10, :cond_30

    .line 623
    .line 624
    iget-object v10, v10, Lq8/k5;->Z:Lq8/Mb;

    .line 625
    .line 626
    if-eqz v10, :cond_30

    .line 627
    .line 628
    iget-object v10, v10, Lq8/Mb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 629
    .line 630
    goto :goto_1d

    .line 631
    :cond_30
    const/4 v10, 0x0

    .line 632
    :goto_1d
    new-instance v11, Landroid/text/SpannableStringBuilder;

    .line 633
    .line 634
    invoke-direct {v11, v3}, Landroid/text/SpannableStringBuilder;-><init>(Ljava/lang/CharSequence;)V

    .line 635
    .line 636
    .line 637
    new-instance v3, Lcom/apple/android/music/search/fragments/viewpager/i;

    .line 638
    .line 639
    invoke-direct {v3, v1}, Lcom/apple/android/music/search/fragments/viewpager/i;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V

    .line 640
    .line 641
    .line 642
    if-eqz v2, :cond_31

    .line 643
    .line 644
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getText()Ljava/lang/String;

    .line 645
    .line 646
    .line 647
    move-result-object v12

    .line 648
    if-nez v12, :cond_32

    .line 649
    .line 650
    :cond_31
    move-object v12, v5

    .line 651
    :cond_32
    if-eqz v2, :cond_33

    .line 652
    .line 653
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getLinks()[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 654
    .line 655
    .line 656
    move-result-object v2

    .line 657
    if-eqz v2, :cond_33

    .line 658
    .line 659
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 660
    .line 661
    .line 662
    move-result-object v2

    .line 663
    check-cast v2, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    .line 664
    .line 665
    if-eqz v2, :cond_33

    .line 666
    .line 667
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;->getLabel()Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v2

    .line 671
    if-nez v2, :cond_34

    .line 672
    .line 673
    :cond_33
    move-object v2, v5

    .line 674
    :cond_34
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 675
    .line 676
    .line 677
    move-result v12

    .line 678
    add-int/2addr v12, v6

    .line 679
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 680
    .line 681
    .line 682
    move-result v2

    .line 683
    add-int/2addr v2, v12

    .line 684
    const/16 v13, 0x21

    .line 685
    .line 686
    invoke-virtual {v11, v3, v12, v2, v13}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v1}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 690
    .line 691
    .line 692
    move-result-object v2

    .line 693
    sget v3, Lcom/apple/android/music/utils/f1;->a:I

    .line 694
    .line 695
    const v3, 0x7f080802

    .line 696
    .line 697
    .line 698
    invoke-virtual {v2, v3}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 699
    .line 700
    .line 701
    move-result-object v3

    .line 702
    if-nez v3, :cond_35

    .line 703
    .line 704
    new-instance v2, Landroid/text/SpannableString;

    .line 705
    .line 706
    invoke-direct {v2, v5}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 707
    .line 708
    .line 709
    goto :goto_1e

    .line 710
    :cond_35
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    .line 711
    .line 712
    .line 713
    move-result-object v3

    .line 714
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 715
    .line 716
    .line 717
    move-result v5

    .line 718
    invoke-virtual {v3}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    .line 719
    .line 720
    .line 721
    move-result v12

    .line 722
    invoke-virtual {v3, v8, v8, v5, v12}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 723
    .line 724
    .line 725
    const v5, 0x7f060081

    .line 726
    .line 727
    .line 728
    invoke-virtual {v2, v5}, Landroid/content/Context;->getColor(I)I

    .line 729
    .line 730
    .line 731
    move-result v2

    .line 732
    sget-object v5, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 733
    .line 734
    invoke-virtual {v3, v5}, Landroid/graphics/drawable/Drawable;->setTintMode(Landroid/graphics/PorterDuff$Mode;)V

    .line 735
    .line 736
    .line 737
    invoke-virtual {v3, v2}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    .line 738
    .line 739
    .line 740
    new-instance v2, Landroid/text/SpannableString;

    .line 741
    .line 742
    const-string v5, "\u00a0\u00a0"

    .line 743
    .line 744
    invoke-direct {v2, v5}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    .line 745
    .line 746
    .line 747
    new-instance v5, Landroid/text/style/ImageSpan;

    .line 748
    .line 749
    invoke-direct {v5, v3, v4}, Landroid/text/style/ImageSpan;-><init>(Landroid/graphics/drawable/Drawable;I)V

    .line 750
    .line 751
    .line 752
    const/16 v3, 0x12

    .line 753
    .line 754
    invoke-virtual {v2, v5, v6, v4, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    .line 755
    .line 756
    .line 757
    :goto_1e
    invoke-virtual {v11, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 758
    .line 759
    .line 760
    iget-object v2, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 761
    .line 762
    if-eqz v2, :cond_36

    .line 763
    .line 764
    invoke-virtual {v2, v11}, Lq8/k5;->r0(Ljava/lang/CharSequence;)V

    .line 765
    .line 766
    .line 767
    :cond_36
    if-eqz v10, :cond_37

    .line 768
    .line 769
    invoke-static {}, Landroid/text/method/LinkMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 770
    .line 771
    .line 772
    move-result-object v2

    .line 773
    invoke-virtual {v10, v2}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 774
    .line 775
    .line 776
    :cond_37
    :goto_1f
    invoke-virtual {v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 777
    .line 778
    .line 779
    move-result-object v2

    .line 780
    if-eqz v2, :cond_38

    .line 781
    .line 782
    invoke-virtual {v2}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 783
    .line 784
    .line 785
    move-result-object v2

    .line 786
    if-eqz v2, :cond_38

    .line 787
    .line 788
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getResults()Lcom/apple/android/music/mediaapi/models/internals/Results;

    .line 789
    .line 790
    .line 791
    move-result-object v2

    .line 792
    if-eqz v2, :cond_38

    .line 793
    .line 794
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Results;->getHideCategories()Ljava/lang/Boolean;

    .line 795
    .line 796
    .line 797
    move-result-object v2

    .line 798
    if-eqz v2, :cond_38

    .line 799
    .line 800
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 801
    .line 802
    .line 803
    move-result v2

    .line 804
    goto :goto_20

    .line 805
    :cond_38
    move v2, v8

    .line 806
    :goto_20
    if-eqz v2, :cond_39

    .line 807
    .line 808
    iget-object v2, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 809
    .line 810
    if-eqz v2, :cond_39

    .line 811
    .line 812
    iget-object v2, v2, Lq8/k5;->a0:Lq8/C2;

    .line 813
    .line 814
    if-eqz v2, :cond_39

    .line 815
    .line 816
    iget-object v2, v2, Lq8/C2;->Z:Lcom/google/android/material/tabs/TabLayout;

    .line 817
    .line 818
    if-eqz v2, :cond_39

    .line 819
    .line 820
    const/16 v3, 0x8

    .line 821
    .line 822
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 823
    .line 824
    .line 825
    :cond_39
    new-instance v2, Ljava/util/HashMap;

    .line 826
    .line 827
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 828
    .line 829
    .line 830
    invoke-virtual {v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 831
    .line 832
    .line 833
    move-result-object v3

    .line 834
    if-eqz v3, :cond_3a

    .line 835
    .line 836
    invoke-virtual {v3}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 837
    .line 838
    .line 839
    move-result-object v3

    .line 840
    if-eqz v3, :cond_3a

    .line 841
    .line 842
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getResults()Lcom/apple/android/music/mediaapi/models/internals/Results;

    .line 843
    .line 844
    .line 845
    move-result-object v3

    .line 846
    if-eqz v3, :cond_3a

    .line 847
    .line 848
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Results;->getRawOrder()[Ljava/lang/String;

    .line 849
    .line 850
    .line 851
    move-result-object v3

    .line 852
    goto :goto_21

    .line 853
    :cond_3a
    const/4 v3, 0x0

    .line 854
    :goto_21
    if-eqz v3, :cond_3c

    .line 855
    .line 856
    array-length v4, v3

    .line 857
    if-nez v4, :cond_3b

    .line 858
    .line 859
    goto :goto_22

    .line 860
    :cond_3b
    invoke-static {}, Lja/T0;->a()Z

    .line 861
    .line 862
    .line 863
    move-result v4

    .line 864
    if-eqz v4, :cond_3d

    .line 865
    .line 866
    sget-object v4, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->PROFILES:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 867
    .line 868
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTag()Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v4

    .line 872
    array-length v5, v3

    .line 873
    add-int/lit8 v10, v5, 0x1

    .line 874
    .line 875
    invoke-static {v3, v10}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 876
    .line 877
    .line 878
    move-result-object v3

    .line 879
    aput-object v4, v3, v5

    .line 880
    .line 881
    check-cast v3, [Ljava/lang/String;

    .line 882
    .line 883
    goto :goto_23

    .line 884
    :cond_3c
    :goto_22
    sget-object v3, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->Companion:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails$Companion;

    .line 885
    .line 886
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails$Companion;->getDefaultOrder()[Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v3

    .line 890
    :cond_3d
    :goto_23
    array-length v4, v3

    .line 891
    if-nez v4, :cond_3e

    .line 892
    .line 893
    move v4, v6

    .line 894
    goto :goto_24

    .line 895
    :cond_3e
    move v4, v8

    .line 896
    :goto_24
    iget-object v5, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->n0:Ljava/util/HashMap;

    .line 897
    .line 898
    if-nez v4, :cond_4b

    .line 899
    .line 900
    array-length v4, v3

    .line 901
    move v11, v7

    .line 902
    move v10, v8

    .line 903
    :goto_25
    if-ge v10, v4, :cond_4b

    .line 904
    .line 905
    aget-object v12, v3, v10

    .line 906
    .line 907
    sget-object v13, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->Companion:Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails$Companion;

    .line 908
    .line 909
    invoke-virtual {v13, v12}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails$Companion;->getResultDetailsByName(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;

    .line 910
    .line 911
    .line 912
    move-result-object v13

    .line 913
    invoke-virtual {v0, v12}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getResponseOfType(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 914
    .line 915
    .line 916
    move-result-object v12

    .line 917
    if-eqz v12, :cond_40

    .line 918
    .line 919
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 920
    .line 921
    .line 922
    move-result-object v14

    .line 923
    check-cast v14, Ljava/util/Collection;

    .line 924
    .line 925
    if-eqz v14, :cond_40

    .line 926
    .line 927
    invoke-interface {v14}, Ljava/util/Collection;->isEmpty()Z

    .line 928
    .line 929
    .line 930
    move-result v14

    .line 931
    if-eqz v14, :cond_3f

    .line 932
    .line 933
    goto :goto_26

    .line 934
    :cond_3f
    move v14, v8

    .line 935
    goto :goto_27

    .line 936
    :cond_40
    :goto_26
    move v14, v6

    .line 937
    :goto_27
    if-eqz v13, :cond_4a

    .line 938
    .line 939
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getHideInAddMusicMode()Z

    .line 940
    .line 941
    .line 942
    move-result v15

    .line 943
    if-eqz v15, :cond_41

    .line 944
    .line 945
    invoke-virtual {v1}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 946
    .line 947
    .line 948
    move-result v15

    .line 949
    if-eqz v15, :cond_41

    .line 950
    .line 951
    goto/16 :goto_2b

    .line 952
    .line 953
    :cond_41
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getSearchSectionType()Lz9/f;

    .line 954
    .line 955
    .line 956
    move-result-object v15

    .line 957
    sget-object v9, Lz9/f;->MUSIC_VIDEOS:Lz9/f;

    .line 958
    .line 959
    if-ne v15, v9, :cond_42

    .line 960
    .line 961
    invoke-virtual {v1}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 962
    .line 963
    .line 964
    move-result-object v9

    .line 965
    if-eqz v9, :cond_42

    .line 966
    .line 967
    invoke-static {}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->getInstance()Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;

    .line 968
    .line 969
    .line 970
    move-result-object v9

    .line 971
    invoke-virtual {v9}, Lcom/apple/android/music/playback/preferences/MediaPlaybackPreferences;->areMusicVideosAllowed()Z

    .line 972
    .line 973
    .line 974
    move-result v9

    .line 975
    if-nez v9, :cond_42

    .line 976
    .line 977
    goto/16 :goto_2b

    .line 978
    .line 979
    :cond_42
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getSearchSectionType()Lz9/f;

    .line 980
    .line 981
    .line 982
    move-result-object v9

    .line 983
    sget-object v15, Lz9/f;->PLAYLISTS:Lz9/f;

    .line 984
    .line 985
    if-ne v9, v15, :cond_44

    .line 986
    .line 987
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSharedPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 988
    .line 989
    .line 990
    move-result-object v9

    .line 991
    if-eqz v9, :cond_44

    .line 992
    .line 993
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSharedPlaylist()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 994
    .line 995
    .line 996
    move-result-object v9

    .line 997
    if-eqz v9, :cond_43

    .line 998
    .line 999
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 1000
    .line 1001
    .line 1002
    move-result-object v9

    .line 1003
    goto :goto_28

    .line 1004
    :cond_43
    const/4 v9, 0x0

    .line 1005
    :goto_28
    check-cast v9, Ljava/util/Collection;

    .line 1006
    .line 1007
    if-eqz v9, :cond_44

    .line 1008
    .line 1009
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 1010
    .line 1011
    .line 1012
    move-result v9

    .line 1013
    if-eqz v9, :cond_46

    .line 1014
    .line 1015
    :cond_44
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getSearchSectionType()Lz9/f;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v9

    .line 1019
    sget-object v15, Lz9/f;->TOP_RESULTS:Lz9/f;

    .line 1020
    .line 1021
    if-ne v9, v15, :cond_47

    .line 1022
    .line 1023
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSharedTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 1024
    .line 1025
    .line 1026
    move-result-object v9

    .line 1027
    if-eqz v9, :cond_47

    .line 1028
    .line 1029
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse;->getSharedTop()Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;

    .line 1030
    .line 1031
    .line 1032
    move-result-object v9

    .line 1033
    if-eqz v9, :cond_45

    .line 1034
    .line 1035
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getData()Ljava/util/List;

    .line 1036
    .line 1037
    .line 1038
    move-result-object v9

    .line 1039
    goto :goto_29

    .line 1040
    :cond_45
    const/4 v9, 0x0

    .line 1041
    :goto_29
    check-cast v9, Ljava/util/Collection;

    .line 1042
    .line 1043
    if-eqz v9, :cond_47

    .line 1044
    .line 1045
    invoke-interface {v9}, Ljava/util/Collection;->isEmpty()Z

    .line 1046
    .line 1047
    .line 1048
    move-result v9

    .line 1049
    if-eqz v9, :cond_46

    .line 1050
    .line 1051
    goto :goto_2a

    .line 1052
    :cond_46
    move v14, v8

    .line 1053
    :cond_47
    :goto_2a
    if-nez v14, :cond_4a

    .line 1054
    .line 1055
    add-int/2addr v11, v6

    .line 1056
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1057
    .line 1058
    .line 1059
    move-result-object v9

    .line 1060
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getSearchSectionType()Lz9/f;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v14

    .line 1064
    invoke-virtual {v2, v9, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1065
    .line 1066
    .line 1067
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1068
    .line 1069
    .line 1070
    move-result-object v9

    .line 1071
    if-eqz v12, :cond_48

    .line 1072
    .line 1073
    invoke-virtual {v12}, Lcom/apple/android/music/mediaapi/models/internals/SearchResultsResponse$SearchSectionResultResponse;->getName()Ljava/lang/String;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v12

    .line 1077
    if-nez v12, :cond_49

    .line 1078
    .line 1079
    :cond_48
    invoke-virtual {v13}, Lcom/apple/android/music/mediaapi/models/internals/AppSearchResultsResponse$ResultDisplayDetails;->getTitle()Ljava/lang/String;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v12

    .line 1083
    :cond_49
    invoke-virtual {v5, v9, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1084
    .line 1085
    .line 1086
    :cond_4a
    :goto_2b
    add-int/2addr v10, v6

    .line 1087
    goto/16 :goto_25

    .line 1088
    .line 1089
    :cond_4b
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 1090
    .line 1091
    .line 1092
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1093
    .line 1094
    .line 1095
    goto :goto_2c

    .line 1096
    :cond_4c
    const/4 v2, 0x0

    .line 1097
    :goto_2c
    iput-object v2, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->m0:Ljava/util/HashMap;

    .line 1098
    .line 1099
    :cond_4d
    iget-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->m0:Ljava/util/HashMap;

    .line 1100
    .line 1101
    if-eqz v0, :cond_4e

    .line 1102
    .line 1103
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 1104
    .line 1105
    .line 1106
    move-result v0

    .line 1107
    :cond_4e
    iget-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->m0:Ljava/util/HashMap;

    .line 1108
    .line 1109
    if-eqz v0, :cond_50

    .line 1110
    .line 1111
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 1112
    .line 1113
    .line 1114
    move-result v0

    .line 1115
    if-eqz v0, :cond_4f

    .line 1116
    .line 1117
    goto :goto_2d

    .line 1118
    :cond_4f
    move v0, v8

    .line 1119
    goto :goto_2e

    .line 1120
    :cond_50
    :goto_2d
    move v0, v6

    .line 1121
    :goto_2e
    if-eqz v0, :cond_57

    .line 1122
    .line 1123
    sget-object v0, LDa/a$a;->STORE:LDa/a$a;

    .line 1124
    .line 1125
    invoke-virtual {v1, v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->F1(LDa/a$a;)V

    .line 1126
    .line 1127
    .line 1128
    invoke-virtual {v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 1129
    .line 1130
    .line 1131
    move-result-object v0

    .line 1132
    if-eqz v0, :cond_51

    .line 1133
    .line 1134
    invoke-virtual {v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1135
    .line 1136
    .line 1137
    move-result-object v0

    .line 1138
    if-eqz v0, :cond_51

    .line 1139
    .line 1140
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getResults()Lcom/apple/android/music/mediaapi/models/internals/Results;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v0

    .line 1144
    if-eqz v0, :cond_51

    .line 1145
    .line 1146
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Results;->getOrder()[Ljava/lang/String;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v0

    .line 1150
    goto :goto_2f

    .line 1151
    :cond_51
    const/4 v0, 0x0

    .line 1152
    :goto_2f
    if-eqz v0, :cond_52

    .line 1153
    .line 1154
    array-length v0, v0

    .line 1155
    if-nez v0, :cond_65

    .line 1156
    .line 1157
    :cond_52
    invoke-virtual {v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v0

    .line 1161
    if-eqz v0, :cond_53

    .line 1162
    .line 1163
    invoke-virtual {v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 1164
    .line 1165
    .line 1166
    move-result-object v0

    .line 1167
    if-eqz v0, :cond_53

    .line 1168
    .line 1169
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getResults()Lcom/apple/android/music/mediaapi/models/internals/Results;

    .line 1170
    .line 1171
    .line 1172
    move-result-object v0

    .line 1173
    if-eqz v0, :cond_53

    .line 1174
    .line 1175
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Results;->getReason()Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;

    .line 1176
    .line 1177
    .line 1178
    move-result-object v0

    .line 1179
    goto :goto_30

    .line 1180
    :cond_53
    const/4 v0, 0x0

    .line 1181
    :goto_30
    if-eqz v0, :cond_54

    .line 1182
    .line 1183
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;->getText()Ljava/lang/String;

    .line 1184
    .line 1185
    .line 1186
    :cond_54
    if-eqz v0, :cond_55

    .line 1187
    .line 1188
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;->getKind()Ljava/lang/String;

    .line 1189
    .line 1190
    .line 1191
    :cond_55
    iget-object v1, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 1192
    .line 1193
    if-eqz v1, :cond_65

    .line 1194
    .line 1195
    iget-object v1, v1, Lq8/k5;->c0:Lq8/fc;

    .line 1196
    .line 1197
    if-eqz v1, :cond_65

    .line 1198
    .line 1199
    iget-object v1, v1, Lq8/fc;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 1200
    .line 1201
    if-eqz v1, :cond_65

    .line 1202
    .line 1203
    if-eqz v0, :cond_56

    .line 1204
    .line 1205
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/ReasonEmptyResult;->getText()Ljava/lang/String;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v9

    .line 1209
    goto :goto_31

    .line 1210
    :cond_56
    const/4 v9, 0x0

    .line 1211
    :goto_31
    invoke-virtual {v1, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 1212
    .line 1213
    .line 1214
    return-void

    .line 1215
    :cond_57
    iget-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 1216
    .line 1217
    if-eqz v0, :cond_58

    .line 1218
    .line 1219
    invoke-virtual {v0, v8}, Landroid/view/View;->setVisibility(I)V

    .line 1220
    .line 1221
    .line 1222
    :cond_58
    iget-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->o0:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;

    .line 1223
    .line 1224
    if-eqz v0, :cond_59

    .line 1225
    .line 1226
    invoke-virtual {v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->d()I

    .line 1227
    .line 1228
    .line 1229
    :cond_59
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1230
    .line 1231
    .line 1232
    iget-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 1233
    .line 1234
    if-eqz v0, :cond_5a

    .line 1235
    .line 1236
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v0

    .line 1240
    goto :goto_32

    .line 1241
    :cond_5a
    const/4 v0, 0x0

    .line 1242
    :goto_32
    if-eqz v0, :cond_5b

    .line 1243
    .line 1244
    goto/16 :goto_36

    .line 1245
    .line 1246
    :cond_5b
    new-instance v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;

    .line 1247
    .line 1248
    iget-object v3, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->m0:Ljava/util/HashMap;

    .line 1249
    .line 1250
    iget v2, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->k0:I

    .line 1251
    .line 1252
    if-ne v2, v6, :cond_5c

    .line 1253
    .line 1254
    move v4, v6

    .line 1255
    goto :goto_33

    .line 1256
    :cond_5c
    move v4, v8

    .line 1257
    :goto_33
    iget v5, v1, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 1258
    .line 1259
    move-object/from16 v2, p0

    .line 1260
    .line 1261
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;Ljava/util/HashMap;ZI)V

    .line 1262
    .line 1263
    .line 1264
    iput-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->o0:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;

    .line 1265
    .line 1266
    iget-object v2, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 1267
    .line 1268
    if-eqz v2, :cond_5d

    .line 1269
    .line 1270
    invoke-virtual {v2, v0}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 1271
    .line 1272
    .line 1273
    :cond_5d
    iget-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 1274
    .line 1275
    if-eqz v0, :cond_5e

    .line 1276
    .line 1277
    iget-object v0, v0, Lq8/k5;->a0:Lq8/C2;

    .line 1278
    .line 1279
    if-eqz v0, :cond_5e

    .line 1280
    .line 1281
    iget-object v9, v0, Lq8/C2;->Z:Lcom/google/android/material/tabs/TabLayout;

    .line 1282
    .line 1283
    goto :goto_34

    .line 1284
    :cond_5e
    const/4 v9, 0x0

    .line 1285
    :goto_34
    if-eqz v9, :cond_5f

    .line 1286
    .line 1287
    iget-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 1288
    .line 1289
    if-eqz v0, :cond_5f

    .line 1290
    .line 1291
    new-instance v2, Lcom/google/android/material/tabs/c;

    .line 1292
    .line 1293
    new-instance v3, LC2/f;

    .line 1294
    .line 1295
    invoke-direct {v3, v1}, LC2/f;-><init>(Ljava/lang/Object;)V

    .line 1296
    .line 1297
    .line 1298
    invoke-direct {v2, v9, v0, v6, v3}, Lcom/google/android/material/tabs/c;-><init>(Lcom/google/android/material/tabs/TabLayout;Landroidx/viewpager2/widget/ViewPager2;ZLcom/google/android/material/tabs/c$b;)V

    .line 1299
    .line 1300
    .line 1301
    iput-object v2, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->p0:Lcom/google/android/material/tabs/c;

    .line 1302
    .line 1303
    invoke-virtual {v2}, Lcom/google/android/material/tabs/c;->a()V

    .line 1304
    .line 1305
    .line 1306
    :cond_5f
    iget-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 1307
    .line 1308
    if-eqz v0, :cond_60

    .line 1309
    .line 1310
    new-instance v2, Lcom/apple/android/music/search/fragments/viewpager/j;

    .line 1311
    .line 1312
    invoke-direct {v2, v1}, Lcom/apple/android/music/search/fragments/viewpager/j;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V

    .line 1313
    .line 1314
    .line 1315
    invoke-virtual {v0, v2}, Landroidx/viewpager2/widget/ViewPager2;->b(Landroidx/viewpager2/widget/ViewPager2$g;)V

    .line 1316
    .line 1317
    .line 1318
    :cond_60
    invoke-virtual {v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 1319
    .line 1320
    .line 1321
    move-result-object v0

    .line 1322
    if-eqz v0, :cond_61

    .line 1323
    .line 1324
    invoke-virtual {v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSelectedFilterIndex()I

    .line 1325
    .line 1326
    .line 1327
    move-result v0

    .line 1328
    if-ne v0, v7, :cond_61

    .line 1329
    .line 1330
    goto :goto_36

    .line 1331
    :cond_61
    invoke-virtual {v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v0

    .line 1335
    if-eqz v0, :cond_65

    .line 1336
    .line 1337
    invoke-virtual {v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSelectedFilterIndex()I

    .line 1338
    .line 1339
    .line 1340
    move-result v0

    .line 1341
    iget-object v1, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 1342
    .line 1343
    if-eqz v1, :cond_65

    .line 1344
    .line 1345
    invoke-virtual {v1, v0, v8}, Landroidx/viewpager2/widget/ViewPager2;->d(IZ)V

    .line 1346
    .line 1347
    .line 1348
    return-void

    .line 1349
    :cond_62
    iget-object v0, v1, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->m0:Ljava/util/HashMap;

    .line 1350
    .line 1351
    if-eqz v0, :cond_64

    .line 1352
    .line 1353
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 1354
    .line 1355
    .line 1356
    move-result v0

    .line 1357
    if-eqz v0, :cond_63

    .line 1358
    .line 1359
    goto :goto_35

    .line 1360
    :cond_63
    move v6, v8

    .line 1361
    :cond_64
    :goto_35
    if-eqz v6, :cond_65

    .line 1362
    .line 1363
    sget-object v0, LDa/a$a;->STORE:LDa/a$a;

    .line 1364
    .line 1365
    invoke-virtual {v1, v0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->H1(LDa/a$a;)V

    .line 1366
    .line 1367
    .line 1368
    :cond_65
    :goto_36
    return-void
.end method


# virtual methods
.method public final F1(LDa/a$a;)V
    .locals 1

    .line 1
    const-string v0, "searchType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LDa/a;->F1(LDa/a$a;)V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/16 p1, 0x8

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final H1(LDa/a$a;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, LDa/a;->H1(LDa/a$a;)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/16 p1, 0x8

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final J1()Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;
    .locals 4

    .line 1
    const-string v0, "f"

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v2

    .line 14
    :goto_0
    const/4 v3, 0x0

    .line 15
    if-ne v1, v2, :cond_1

    .line 16
    .line 17
    return-object v3

    .line 18
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/G;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance v2, Ljava/lang/StringBuilder;

    .line 23
    .line 24
    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->E(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 35
    .line 36
    .line 37
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    instance-of v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 43
    .line 44
    return-object p0

    .line 45
    :catch_0
    :cond_2
    return-object v3
.end method

.method public final K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->r0:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 8
    .line 9
    return-object p0
.end method

.method public final L1()V
    .locals 7

    .line 1
    iget-object v0, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, v0, Lcom/apple/android/music/search/SearchViewModel;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-object v0, v1

    .line 10
    :goto_0
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object v0, v0, Lcom/apple/android/music/search/SearchViewModel;->queryContext:Lcom/apple/android/music/mediaapi/models/QueryContext;

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move-object v0, v1

    .line 21
    :goto_1
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->getMetricImpressionLogger()LN8/d;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    goto :goto_2

    .line 36
    :cond_3
    move-object v2, v1

    .line 37
    :goto_2
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    const-string v3, "SearchQueryContext"

    .line 41
    .line 42
    if-eqz v2, :cond_5

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getAnswer()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v4

    .line 48
    if-nez v4, :cond_4

    .line 49
    .line 50
    move-object v4, v3

    .line 51
    :cond_4
    invoke-virtual {v2, v4}, LN8/d;->e(Ljava/lang/String;)LN8/c;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    goto :goto_3

    .line 56
    :cond_5
    move-object v4, v1

    .line 57
    :goto_3
    if-nez v4, :cond_8

    .line 58
    .line 59
    new-instance v4, LN8/c$b;

    .line 60
    .line 61
    invoke-direct {v4}, LN8/c$b;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getText()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    iput-object v5, v4, LN8/c$b;->k:Ljava/lang/String;

    .line 69
    .line 70
    iput-object v3, v4, LN8/c$b;->b:Ljava/lang/String;

    .line 71
    .line 72
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getAnswer()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-nez v5, :cond_6

    .line 77
    .line 78
    move-object v5, v3

    .line 79
    :cond_6
    iput-object v5, v4, LN8/c$b;->a:Ljava/lang/String;

    .line 80
    .line 81
    const/4 v5, -0x1

    .line 82
    iput v5, v4, LN8/c$b;->d:I

    .line 83
    .line 84
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 85
    .line 86
    .line 87
    move-result-wide v5

    .line 88
    invoke-virtual {v4, v5, v6}, LN8/c$b;->b(J)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v4}, LN8/c$b;->a()LN8/c;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->J1()Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_7

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->getMetricImpressionLogger()LN8/d;

    .line 102
    .line 103
    .line 104
    move-result-object v1

    .line 105
    :cond_7
    if-eqz v1, :cond_8

    .line 106
    .line 107
    const-string p0, "0"

    .line 108
    .line 109
    invoke-virtual {v1, v4, p0}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    :cond_8
    if-eqz v2, :cond_a

    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/QueryContext;->getAnswer()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    if-nez p0, :cond_9

    .line 119
    .line 120
    goto :goto_4

    .line 121
    :cond_9
    move-object v3, p0

    .line 122
    :goto_4
    invoke-virtual {v2, v3}, LN8/d;->b(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    :cond_a
    :goto_5
    return-void
.end method

.method public final getMetricPage()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->getMetricPageId()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "Search_"

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->i0:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_6

    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v0, v1

    .line 17
    :goto_0
    if-nez v0, :cond_1

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_1
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    move-object v0, v1

    .line 30
    :goto_1
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.search.fragments.viewpager.Search2ResultsPagerFragment.ScreenSlidePagerAdapter"

    .line 31
    .line 32
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;

    .line 36
    .line 37
    iget p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->i0:I

    .line 38
    .line 39
    iget-object v0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;->n:Ljava/util/HashMap;

    .line 40
    .line 41
    if-eqz v0, :cond_3

    .line 42
    .line 43
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lz9/f;

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_3
    move-object p0, v1

    .line 55
    :goto_2
    if-eqz p0, :cond_4

    .line 56
    .line 57
    invoke-virtual {p0}, Lz9/f;->e()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    :cond_4
    if-nez v1, :cond_5

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_5
    return-object v1

    .line 65
    :cond_6
    :goto_3
    const-string p0, ""

    .line 66
    .line 67
    return-object p0
.end method

.method public final getMetricPageSearchTerm()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/search/SearchViewModel;->getNewSearchTerm()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p0, 0x0

    .line 11
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Search"

    .line 2
    .line 3
    return-object p0
.end method

.method public final onBackPressed()Z
    .locals 2

    .line 1
    iget-object v0, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/apple/android/music/search/SearchViewModel;->setShowSearchKeyboardAutomatically(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0}, LO4/w;->f()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, LDa/a;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Lcom/apple/android/music/library2/y;

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    invoke-direct {p1, p0, v0}, Lcom/apple/android/music/library2/y;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;I)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->q0:Lcom/apple/android/music/library2/y;

    .line 11
    .line 12
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 3

    .line 1
    const-string v0, "inflater"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2, p3}, Lcom/apple/android/music/library/fragments/LibraryBaseFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;

    .line 7
    .line 8
    .line 9
    iget-object p3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->q0:Lcom/apple/android/music/library2/y;

    .line 10
    .line 11
    if-eqz p3, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->getSearchResultsPageLiveData()Landroidx/lifecycle/MutableLiveData;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1, p3}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    if-eqz p3, :cond_1

    .line 37
    .line 38
    const-string v0, "source_selected_tab_search"

    .line 39
    .line 40
    invoke-virtual {p3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    iput p3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->k0:I

    .line 45
    .line 46
    :cond_1
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 47
    .line 48
    .line 49
    move-result-object p3

    .line 50
    if-eqz p3, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {p3, v0}, Lcom/apple/android/music/search/Search2ViewModel;->setAddMusicMode(Z)V

    .line 57
    .line 58
    .line 59
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 60
    .line 61
    .line 62
    move-result-object p3

    .line 63
    const/4 v0, 0x0

    .line 64
    if-eqz p3, :cond_3

    .line 65
    .line 66
    const-string v1, "intent_key_fragments_to_pop"

    .line 67
    .line 68
    invoke-virtual {p3, v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 69
    .line 70
    .line 71
    move-result p3

    .line 72
    goto :goto_0

    .line 73
    :cond_3
    move p3, v0

    .line 74
    :goto_0
    iput p3, p0, Lcom/apple/android/music/common/BaseActivityFragment;->numOfFragmentsToPop:I

    .line 75
    .line 76
    iget-object p3, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 77
    .line 78
    if-eqz p3, :cond_5

    .line 79
    .line 80
    invoke-virtual {p3}, Lcom/apple/android/music/search/SearchViewModel;->getNewSearchTerm()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    if-eqz p3, :cond_5

    .line 85
    .line 86
    iget v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->k0:I

    .line 87
    .line 88
    if-nez v1, :cond_4

    .line 89
    .line 90
    sget-object v1, LDa/a$a;->STORE:LDa/a$a;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_4
    sget-object v1, LDa/a$a;->LIBRARY:LDa/a$a;

    .line 94
    .line 95
    :goto_1
    invoke-virtual {p0, v1}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->H1(LDa/a$a;)V

    .line 96
    .line 97
    .line 98
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    if-eqz v2, :cond_5

    .line 106
    .line 107
    invoke-virtual {v2, p3, v1}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->performSearch(Ljava/lang/String;LDa/a$a;)V

    .line 108
    .line 109
    .line 110
    :cond_5
    sget-object p3, Landroidx/databinding/g;->b:Lq8/W2;

    .line 111
    .line 112
    const v1, 0x7f0d0258

    .line 113
    .line 114
    .line 115
    invoke-static {p1, v1, p2, v0, p3}, Landroidx/databinding/g;->d(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLandroidx/databinding/f;)Landroidx/databinding/ViewDataBinding;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    check-cast p1, Lq8/k5;

    .line 120
    .line 121
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 122
    .line 123
    .line 124
    move-result-object p2

    .line 125
    invoke-virtual {p1, p2}, Landroidx/databinding/ViewDataBinding;->g0(Landroidx/lifecycle/C;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->getMainViewModel()Lcom/apple/android/music/common/MainActivityViewModel;

    .line 129
    .line 130
    .line 131
    move-result-object p2

    .line 132
    invoke-virtual {p2}, Lcom/apple/android/music/common/SystemBarsAwareViewModel;->getLiveStatusBarHeight()Landroidx/lifecycle/MutableLiveData;

    .line 133
    .line 134
    .line 135
    move-result-object p2

    .line 136
    invoke-virtual {p1, p2}, Lq8/k5;->v0(Landroidx/lifecycle/H;)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p0}, Lcom/apple/android/music/medialibrary/BaseLibraryChildrenFragment;->isAddMusicToPlaylistMode()Z

    .line 140
    .line 141
    .line 142
    move-result p2

    .line 143
    invoke-virtual {p1, p2}, Lq8/k5;->q0(Z)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->isTablet()Z

    .line 147
    .line 148
    .line 149
    move-result p2

    .line 150
    if-eqz p2, :cond_6

    .line 151
    .line 152
    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 153
    .line 154
    .line 155
    move-result-object p2

    .line 156
    invoke-static {p2}, Lcom/apple/android/music/utils/f1;->d(Landroid/content/Context;)I

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    :cond_6
    invoke-virtual {p1, v0}, Lq8/k5;->o0(I)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 164
    .line 165
    .line 166
    move-result-object p2

    .line 167
    if-eqz p2, :cond_7

    .line 168
    .line 169
    invoke-static {p2}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    const/4 p3, 0x1

    .line 174
    if-ne p2, p3, :cond_7

    .line 175
    .line 176
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 177
    .line 178
    .line 179
    move-result-object p2

    .line 180
    const p3, 0x7f070527

    .line 181
    .line 182
    .line 183
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 184
    .line 185
    .line 186
    move-result p2

    .line 187
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 188
    .line 189
    .line 190
    move-result-object p2

    .line 191
    invoke-virtual {p1, p2}, Lq8/k5;->p0(Ljava/lang/Float;)V

    .line 192
    .line 193
    .line 194
    :cond_7
    iput-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 195
    .line 196
    iget-object p1, p1, Landroidx/databinding/ViewDataBinding;->d:Landroid/view/View;

    .line 197
    .line 198
    if-eqz p1, :cond_8

    .line 199
    .line 200
    new-instance p2, LJ3/F;

    .line 201
    .line 202
    invoke-direct {p2, p0}, LJ3/F;-><init>(Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;)V

    .line 203
    .line 204
    .line 205
    sget-object p0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 206
    .line 207
    invoke-static {p1, p2}, Lx2/E$d;->m(Landroid/view/View;Lx2/q;)V

    .line 208
    .line 209
    .line 210
    :cond_8
    return-object p1
.end method

.method public final onDestroyView()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->l0:LGa/e;

    .line 3
    .line 4
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->p0:Lcom/google/android/material/tabs/c;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-boolean v2, v1, Lcom/google/android/material/tabs/c;->g:Z

    .line 9
    .line 10
    const/4 v3, 0x1

    .line 11
    if-ne v2, v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1}, Lcom/google/android/material/tabs/c;->b()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->p0:Lcom/google/android/material/tabs/c;

    .line 17
    .line 18
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroidx/viewpager2/widget/ViewPager2;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 26
    .line 27
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->h0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 28
    .line 29
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->o0:Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment$a;

    .line 30
    .line 31
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->m0:Ljava/util/HashMap;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->n0:Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 36
    .line 37
    .line 38
    iput-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 39
    .line 40
    invoke-super {p0}, LDa/a;->onDestroyView()V

    .line 41
    .line 42
    .line 43
    return-void
.end method

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 2

    .line 1
    const-string v0, "item"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const v1, 0x7f0a0772

    .line 11
    .line 12
    .line 13
    if-ne v0, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-static {p1}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/4 v0, 0x1

    .line 26
    if-ne p1, v0, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->popUntilAddMusicFragment()V

    .line 29
    .line 30
    .line 31
    return v0

    .line 32
    :cond_0
    const/4 p0, 0x0

    .line 33
    return p0

    .line 34
    :cond_1
    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    return p0
.end method

.method public final onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onResume()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->h0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "view"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-super {p0, p1, p2}, LDa/a;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 8
    .line 9
    .line 10
    new-instance p2, LGa/e;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {p2, p0, v1}, LGa/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Z)V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->l0:LGa/e;

    .line 17
    .line 18
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz p2, :cond_0

    .line 22
    .line 23
    iget-object v3, p2, Lq8/k5;->a0:Lq8/C2;

    .line 24
    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    iget-object v3, v3, Lq8/C2;->Y:Landroidx/viewpager2/widget/ViewPager2;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object v3, v2

    .line 31
    :goto_0
    iput-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 32
    .line 33
    if-eqz p2, :cond_1

    .line 34
    .line 35
    iget-object p2, p2, Lq8/k5;->c0:Lq8/fc;

    .line 36
    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    iget-object p2, p2, Lq8/fc;->X:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move-object p2, v2

    .line 43
    :goto_1
    iput-object p2, p0, LDa/a;->Z:Landroid/view/View;

    .line 44
    .line 45
    const/4 p2, 0x2

    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    invoke-virtual {v3, p2}, Landroidx/viewpager2/widget/ViewPager2;->setOffscreenPageLimit(I)V

    .line 49
    .line 50
    .line 51
    :cond_2
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 52
    .line 53
    if-eqz v3, :cond_3

    .line 54
    .line 55
    invoke-virtual {v3, v1}, Landroidx/viewpager2/widget/ViewPager2;->setUserInputEnabled(Z)V

    .line 56
    .line 57
    .line 58
    :cond_3
    new-instance v3, Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 61
    .line 62
    .line 63
    new-instance v4, Ljava/util/ArrayList;

    .line 64
    .line 65
    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 66
    .line 67
    .line 68
    new-instance v5, LN8/c;

    .line 69
    .line 70
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 71
    .line 72
    .line 73
    new-instance v6, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    const-string v6, "filters"

    .line 79
    .line 80
    iput-object v6, v5, LN8/c;->a:Ljava/lang/String;

    .line 81
    .line 82
    iput v1, v5, LN8/c;->b:I

    .line 83
    .line 84
    const-string v6, "shelf"

    .line 85
    .line 86
    iput-object v6, v5, LN8/c;->c:Ljava/lang/String;

    .line 87
    .line 88
    iput-object v2, v5, LN8/c;->d:Ljava/lang/String;

    .line 89
    .line 90
    iput v1, v5, LN8/c;->e:I

    .line 91
    .line 92
    iput-object v3, v5, LN8/c;->f:Ljava/util/List;

    .line 93
    .line 94
    iput-object v2, v5, LN8/c;->g:Ljava/lang/Integer;

    .line 95
    .line 96
    iput-object v2, v5, LN8/c;->i:Ljava/util/Map;

    .line 97
    .line 98
    iput-object v2, v5, LN8/c;->j:Ljava/util/Map;

    .line 99
    .line 100
    iput-object v2, v5, LN8/c;->n:Ljava/lang/String;

    .line 101
    .line 102
    iput-object v2, v5, LN8/c;->o:Ljava/lang/String;

    .line 103
    .line 104
    iput-object v4, v5, LN8/c;->k:Ljava/util/List;

    .line 105
    .line 106
    iput-object v2, v5, LN8/c;->p:Ljava/lang/String;

    .line 107
    .line 108
    iput-object v2, v5, LN8/c;->q:Ljava/lang/String;

    .line 109
    .line 110
    iput-boolean v1, v5, LN8/c;->r:Z

    .line 111
    .line 112
    iput-boolean v1, v5, LN8/c;->s:Z

    .line 113
    .line 114
    iput-object v2, v5, LN8/c;->l:LN8/c$d;

    .line 115
    .line 116
    iput-object v2, v5, LN8/c;->m:Ljava/lang/String;

    .line 117
    .line 118
    iput-object v2, v5, LN8/c;->h:Ljava/lang/String;

    .line 119
    .line 120
    iput-object v2, v5, LN8/c;->t:Ljava/lang/String;

    .line 121
    .line 122
    iget-object v3, p0, LDa/a;->e0:LN8/d;

    .line 123
    .line 124
    if-eqz v3, :cond_4

    .line 125
    .line 126
    const-string v4, "-1"

    .line 127
    .line 128
    invoke-virtual {v3, v5, v4}, LN8/d;->h(LN8/c;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    :cond_4
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 132
    .line 133
    if-eqz v3, :cond_5

    .line 134
    .line 135
    iget-object v3, v3, Lq8/k5;->b0:Lq8/lc;

    .line 136
    .line 137
    if-eqz v3, :cond_5

    .line 138
    .line 139
    iget-object v3, v3, Lq8/lc;->X:Landroid/widget/ImageButton;

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_5
    move-object v3, v2

    .line 143
    :goto_2
    if-eqz v3, :cond_6

    .line 144
    .line 145
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 146
    .line 147
    .line 148
    :cond_6
    if-eqz v3, :cond_7

    .line 149
    .line 150
    new-instance v4, LD9/b;

    .line 151
    .line 152
    const/4 v5, 0x5

    .line 153
    invoke-direct {v4, p0, v5}, LD9/b;-><init>(Ljava/lang/Object;I)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 157
    .line 158
    .line 159
    :cond_7
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    if-eqz v4, :cond_e

    .line 164
    .line 165
    invoke-static {v4}, Lcom/apple/android/music/collection/fragment/DialogHostFragmentKt;->c(Landroid/os/Bundle;)Z

    .line 166
    .line 167
    .line 168
    move-result v4

    .line 169
    if-ne v4, v0, :cond_e

    .line 170
    .line 171
    iget-object v4, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 172
    .line 173
    if-eqz v4, :cond_9

    .line 174
    .line 175
    iget-object v4, v4, Lq8/k5;->X:Landroid/widget/LinearLayout;

    .line 176
    .line 177
    if-eqz v4, :cond_9

    .line 178
    .line 179
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    if-eqz v5, :cond_8

    .line 184
    .line 185
    check-cast v5, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 186
    .line 187
    iput v1, v5, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 188
    .line 189
    invoke-virtual {v4, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 190
    .line 191
    .line 192
    goto :goto_3

    .line 193
    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    .line 194
    .line 195
    const-string p1, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"

    .line 196
    .line 197
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 198
    .line 199
    .line 200
    throw p0

    .line 201
    :cond_9
    :goto_3
    iget-object v4, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 202
    .line 203
    if-eqz v4, :cond_a

    .line 204
    .line 205
    iget-object v4, v4, Lq8/k5;->b0:Lq8/lc;

    .line 206
    .line 207
    if-eqz v4, :cond_a

    .line 208
    .line 209
    iget-object v4, v4, Lq8/lc;->a0:Landroid/widget/RelativeLayout;

    .line 210
    .line 211
    if-eqz v4, :cond_a

    .line 212
    .line 213
    invoke-virtual {v4}, Landroid/view/View;->getPaddingLeft()I

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    invoke-virtual {v4}, Landroid/view/View;->getPaddingRight()I

    .line 218
    .line 219
    .line 220
    move-result v6

    .line 221
    invoke-virtual {v4}, Landroid/view/View;->getPaddingBottom()I

    .line 222
    .line 223
    .line 224
    move-result v7

    .line 225
    invoke-virtual {v4, v5, v1, v6, v7}, Landroid/view/View;->setPadding(IIII)V

    .line 226
    .line 227
    .line 228
    :cond_a
    const/16 v4, 0x8

    .line 229
    .line 230
    if-eqz v3, :cond_b

    .line 231
    .line 232
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 233
    .line 234
    .line 235
    :cond_b
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 236
    .line 237
    if-eqz v3, :cond_c

    .line 238
    .line 239
    iget-object v3, v3, Lq8/k5;->b0:Lq8/lc;

    .line 240
    .line 241
    if-eqz v3, :cond_c

    .line 242
    .line 243
    iget-object v3, v3, Lq8/lc;->Y:Landroid/widget/ImageButton;

    .line 244
    .line 245
    goto :goto_4

    .line 246
    :cond_c
    move-object v3, v2

    .line 247
    :goto_4
    if-eqz v3, :cond_d

    .line 248
    .line 249
    invoke-virtual {v3, v4}, Landroid/view/View;->setVisibility(I)V

    .line 250
    .line 251
    .line 252
    :cond_d
    if-eqz v3, :cond_e

    .line 253
    .line 254
    new-instance v4, Lcom/apple/android/music/listennow/m;

    .line 255
    .line 256
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/listennow/m;-><init>(Ljava/lang/Object;I)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v3, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 260
    .line 261
    .line 262
    :cond_e
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 263
    .line 264
    if-eqz v3, :cond_f

    .line 265
    .line 266
    iget-object v3, v3, Lq8/k5;->b0:Lq8/lc;

    .line 267
    .line 268
    if-eqz v3, :cond_f

    .line 269
    .line 270
    iget-object v3, v3, Lq8/lc;->c0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_f
    move-object v3, v2

    .line 274
    :goto_5
    iput-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->h0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 275
    .line 276
    if-eqz v3, :cond_10

    .line 277
    .line 278
    invoke-virtual {v3, v1}, Landroidx/appcompat/widget/SearchView;->setIconifiedByDefault(Z)V

    .line 279
    .line 280
    .line 281
    :cond_10
    iget-object v3, p0, LDa/a;->c0:Lcom/apple/android/music/search/SearchViewModel;

    .line 282
    .line 283
    if-eqz v3, :cond_12

    .line 284
    .line 285
    invoke-virtual {v3}, Lcom/apple/android/music/search/SearchViewModel;->getNewSearchTerm()Ljava/lang/String;

    .line 286
    .line 287
    .line 288
    move-result-object v3

    .line 289
    if-eqz v3, :cond_12

    .line 290
    .line 291
    iget v4, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->k0:I

    .line 292
    .line 293
    if-nez v4, :cond_11

    .line 294
    .line 295
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 296
    .line 297
    .line 298
    move-result-object v4

    .line 299
    if-eqz v4, :cond_12

    .line 300
    .line 301
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    if-eqz v4, :cond_12

    .line 306
    .line 307
    invoke-static {v3}, Landroid/text/TextUtils;->htmlEncode(Ljava/lang/String;)Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    move-result-object v3

    .line 315
    const v5, 0x7f1408f5

    .line 316
    .line 317
    .line 318
    invoke-virtual {v4, v5, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 319
    .line 320
    .line 321
    move-result-object v3

    .line 322
    goto :goto_6

    .line 323
    :cond_11
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    if-eqz v4, :cond_12

    .line 328
    .line 329
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    if-eqz v4, :cond_12

    .line 334
    .line 335
    invoke-static {v3}, Landroid/text/TextUtils;->htmlEncode(Ljava/lang/String;)Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    const v5, 0x7f1408f6

    .line 344
    .line 345
    .line 346
    invoke-virtual {v4, v5, v3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 347
    .line 348
    .line 349
    move-result-object v3

    .line 350
    goto :goto_6

    .line 351
    :cond_12
    move-object v3, v2

    .line 352
    :goto_6
    if-eqz v3, :cond_13

    .line 353
    .line 354
    iget-object v4, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->h0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 355
    .line 356
    if-eqz v4, :cond_13

    .line 357
    .line 358
    sget-object v5, Lcom/apple/android/music/utils/i;->a:Lcom/apple/android/music/utils/i;

    .line 359
    .line 360
    invoke-static {v3, v1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    .line 361
    .line 362
    .line 363
    move-result-object v3

    .line 364
    invoke-virtual {v4, v3, v1}, Landroidx/appcompat/widget/SearchView;->s(Ljava/lang/CharSequence;Z)V

    .line 365
    .line 366
    .line 367
    :cond_13
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->h0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 368
    .line 369
    if-eqz v1, :cond_14

    .line 370
    .line 371
    invoke-virtual {v1}, Landroidx/appcompat/widget/SearchView;->clearFocus()V

    .line 372
    .line 373
    .line 374
    :cond_14
    invoke-static {}, LH/a;->b()Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 375
    .line 376
    .line 377
    move-result-object v1

    .line 378
    iget-object v3, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->h0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 379
    .line 380
    if-eqz v3, :cond_16

    .line 381
    .line 382
    if-eqz v1, :cond_15

    .line 383
    .line 384
    invoke-virtual {v1}, Lcom/apple/android/music/storeapi/model/BagConfig;->isSearchLyricsEnabled()Z

    .line 385
    .line 386
    .line 387
    move-result v1

    .line 388
    if-eqz v1, :cond_15

    .line 389
    .line 390
    const v1, 0x7f1408e0

    .line 391
    .line 392
    .line 393
    goto :goto_7

    .line 394
    :cond_15
    const v1, 0x7f1408cf

    .line 395
    .line 396
    .line 397
    :goto_7
    invoke-virtual {p0, v1}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    invoke-virtual {v3, v1}, Landroidx/appcompat/widget/SearchView;->setQueryHint(Ljava/lang/CharSequence;)V

    .line 402
    .line 403
    .line 404
    :cond_16
    iget-object v1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->h0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 405
    .line 406
    if-eqz v1, :cond_17

    .line 407
    .line 408
    new-instance v3, Lcom/apple/android/music/common/views/U;

    .line 409
    .line 410
    invoke-direct {v3, p0, v0}, Lcom/apple/android/music/common/views/U;-><init>(Landroidx/fragment/app/o;I)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v1, v3}, Landroidx/appcompat/widget/SearchView;->setOnQueryTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 414
    .line 415
    .line 416
    :cond_17
    iget-object v0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->h0:Lcom/apple/android/music/common/views/CustomSearchView;

    .line 417
    .line 418
    if-eqz v0, :cond_18

    .line 419
    .line 420
    const v1, 0x7f0a098a

    .line 421
    .line 422
    .line 423
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 424
    .line 425
    .line 426
    move-result-object v0

    .line 427
    move-object v2, v0

    .line 428
    check-cast v2, Landroid/widget/EditText;

    .line 429
    .line 430
    :cond_18
    if-eqz v2, :cond_19

    .line 431
    .line 432
    invoke-virtual {v2, p2}, Landroid/view/View;->setTextDirection(I)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v2, p2}, Landroid/view/View;->setTextAlignment(I)V

    .line 436
    .line 437
    .line 438
    :cond_19
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 439
    .line 440
    invoke-static {p1}, Lx2/E$c;->b(Landroid/view/View;)V

    .line 441
    .line 442
    .line 443
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 444
    .line 445
    if-eqz p1, :cond_1a

    .line 446
    .line 447
    iget-object p1, p1, Lq8/k5;->Z:Lq8/Mb;

    .line 448
    .line 449
    if-eqz p1, :cond_1a

    .line 450
    .line 451
    iget-object p1, p1, Lq8/Mb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 452
    .line 453
    if-eqz p1, :cond_1a

    .line 454
    .line 455
    invoke-virtual {p1}, Landroid/widget/TextView;->getLineHeight()I

    .line 456
    .line 457
    .line 458
    move-result v0

    .line 459
    add-int/2addr v0, p2

    .line 460
    invoke-virtual {p1, v0}, Lq/A;->setLineHeight(I)V

    .line 461
    .line 462
    .line 463
    :cond_1a
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 464
    .line 465
    if-eqz p1, :cond_1b

    .line 466
    .line 467
    iget-object p1, p1, Lq8/k5;->Z:Lq8/Mb;

    .line 468
    .line 469
    if-eqz p1, :cond_1b

    .line 470
    .line 471
    iget-object p1, p1, Lq8/Mb;->a0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 472
    .line 473
    if-eqz p1, :cond_1b

    .line 474
    .line 475
    invoke-virtual {p1}, Landroid/widget/TextView;->getLineHeight()I

    .line 476
    .line 477
    .line 478
    move-result v0

    .line 479
    add-int/2addr v0, p2

    .line 480
    invoke-virtual {p1, v0}, Lq/A;->setLineHeight(I)V

    .line 481
    .line 482
    .line 483
    const-string v0, "searchQueryContext"

    .line 484
    .line 485
    invoke-virtual {p1, v0}, Lcom/apple/android/music/common/views/ExpandCollapseTextView;->setActionContext(Ljava/lang/String;)V

    .line 486
    .line 487
    .line 488
    :cond_1b
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 489
    .line 490
    if-eqz p1, :cond_1c

    .line 491
    .line 492
    iget-object p1, p1, Lq8/k5;->Z:Lq8/Mb;

    .line 493
    .line 494
    if-eqz p1, :cond_1c

    .line 495
    .line 496
    iget-object p1, p1, Lq8/Mb;->Z:Lcom/apple/android/music/common/views/CustomTextView;

    .line 497
    .line 498
    if-eqz p1, :cond_1c

    .line 499
    .line 500
    invoke-virtual {p1}, Landroid/widget/TextView;->getLineHeight()I

    .line 501
    .line 502
    .line 503
    move-result v0

    .line 504
    add-int/2addr v0, p2

    .line 505
    invoke-virtual {p1, v0}, Lq/A;->setLineHeight(I)V

    .line 506
    .line 507
    .line 508
    :cond_1c
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 509
    .line 510
    if-eqz p1, :cond_1d

    .line 511
    .line 512
    iget-object p1, p1, Lq8/k5;->Z:Lq8/Mb;

    .line 513
    .line 514
    if-eqz p1, :cond_1d

    .line 515
    .line 516
    iget-object p1, p1, Lq8/Mb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 517
    .line 518
    if-eqz p1, :cond_1d

    .line 519
    .line 520
    new-instance p2, LGf/m;

    .line 521
    .line 522
    const/4 v0, 0x3

    .line 523
    invoke-direct {p2, p0, v0}, LGf/m;-><init>(Ljava/lang/Object;I)V

    .line 524
    .line 525
    .line 526
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 527
    .line 528
    .line 529
    :cond_1d
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 530
    .line 531
    iget-object p2, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->t0:Lcom/apple/android/music/search/fragments/viewpager/h;

    .line 532
    .line 533
    if-eqz p1, :cond_1e

    .line 534
    .line 535
    iget-object p1, p1, Lq8/k5;->Z:Lq8/Mb;

    .line 536
    .line 537
    if-eqz p1, :cond_1e

    .line 538
    .line 539
    iget-object p1, p1, Lq8/Mb;->X:Lcom/google/android/material/card/MaterialCardView;

    .line 540
    .line 541
    if-eqz p1, :cond_1e

    .line 542
    .line 543
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 544
    .line 545
    .line 546
    :cond_1e
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 547
    .line 548
    if-eqz p1, :cond_1f

    .line 549
    .line 550
    iget-object p1, p1, Lq8/k5;->Z:Lq8/Mb;

    .line 551
    .line 552
    if-eqz p1, :cond_1f

    .line 553
    .line 554
    iget-object p1, p1, Lq8/Mb;->b0:Lcom/apple/android/music/common/views/CustomTextView;

    .line 555
    .line 556
    if-eqz p1, :cond_1f

    .line 557
    .line 558
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 559
    .line 560
    .line 561
    :cond_1f
    iget-object p1, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 562
    .line 563
    if-eqz p1, :cond_20

    .line 564
    .line 565
    iget-object p1, p1, Lq8/k5;->Z:Lq8/Mb;

    .line 566
    .line 567
    if-eqz p1, :cond_20

    .line 568
    .line 569
    iget-object p1, p1, Lq8/Mb;->Y:Lcom/apple/android/music/common/views/CustomTextView;

    .line 570
    .line 571
    if-eqz p1, :cond_20

    .line 572
    .line 573
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 574
    .line 575
    .line 576
    :cond_20
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->f0:Lq8/k5;

    .line 577
    .line 578
    if-eqz p0, :cond_21

    .line 579
    .line 580
    iget-object p0, p0, Lq8/k5;->Z:Lq8/Mb;

    .line 581
    .line 582
    if-eqz p0, :cond_21

    .line 583
    .line 584
    iget-object p0, p0, Lq8/Mb;->a0:Lcom/apple/android/music/common/views/ExpandCollapseTextView;

    .line 585
    .line 586
    if-eqz p0, :cond_21

    .line 587
    .line 588
    invoke-virtual {p0, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 589
    .line 590
    .line 591
    :cond_21
    return-void
.end method

.method public final reloadFromFavoriteUpdateEvent(Lcom/apple/android/music/common/v0;)V
    .locals 1

    .line 1
    const-string v0, "newFavoriteStateItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->K1()Lcom/apple/android/music/search/Search2PageResultsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/apple/android/music/search/Search2PageResultsViewModel;->refreshSearchResultsData()V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public final showResponseErrorPage(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/fragment/a;->showResponseErrorPage(Z)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPagerFragment;->g0:Landroidx/viewpager2/widget/ViewPager2;

    .line 5
    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    const/16 p1, 0x8

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method
