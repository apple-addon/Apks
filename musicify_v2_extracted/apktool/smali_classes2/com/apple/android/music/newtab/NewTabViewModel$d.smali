.class public final Lcom/apple/android/music/newtab/NewTabViewModel$d;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/newtab/NewTabViewModel;-><init>(LO9/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcom/apple/android/music/newtab/f;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.newtab.NewTabViewModel$newTabUiStateFlow$4$1"
    f = "NewTabViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/newtab/NewTabViewModel;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/newtab/NewTabViewModel;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/newtab/NewTabViewModel;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/newtab/NewTabViewModel$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/newtab/NewTabViewModel$d;->b:Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/newtab/NewTabViewModel$d;->c:Z

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/newtab/NewTabViewModel$d;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/newtab/NewTabViewModel$d;->b:Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/newtab/NewTabViewModel$d;->c:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/newtab/NewTabViewModel$d;-><init>(Lcom/apple/android/music/newtab/NewTabViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/newtab/NewTabViewModel$d;->a:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/newtab/NewTabViewModel$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/newtab/NewTabViewModel$d;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/newtab/NewTabViewModel$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/apple/android/music/newtab/NewTabViewModel$d;->a:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-static {v1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 24
    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    move-object v1, v0

    .line 33
    :goto_0
    iget-object v2, p0, Lcom/apple/android/music/newtab/NewTabViewModel$d;->b:Lcom/apple/android/music/newtab/NewTabViewModel;

    .line 34
    .line 35
    invoke-virtual {v2, v1}, Lcom/apple/android/music/newtab/NewTabViewModel;->setPageId(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    if-eqz p1, :cond_1

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    if-eqz v1, :cond_1

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    goto :goto_1

    .line 57
    :cond_1
    move-object v1, v0

    .line 58
    :goto_1
    invoke-virtual {v2, v1}, Lcom/apple/android/music/newtab/NewTabViewModel;->setPageRecoId(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    if-eqz p1, :cond_d

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_2

    .line 68
    .line 69
    array-length v1, v1

    .line 70
    if-nez v1, :cond_d

    .line 71
    .line 72
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    if-eqz p1, :cond_3

    .line 77
    .line 78
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 83
    .line 84
    goto :goto_2

    .line 85
    :cond_3
    move-object p1, v0

    .line 86
    :goto_2
    if-eqz p1, :cond_4

    .line 87
    .line 88
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getUrl()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-nez v1, :cond_6

    .line 93
    .line 94
    :cond_4
    if-eqz p1, :cond_5

    .line 95
    .line 96
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getHref()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    goto :goto_3

    .line 101
    :cond_5
    move-object v1, v0

    .line 102
    :cond_6
    :goto_3
    invoke-virtual {v2, v1}, Lcom/apple/android/music/newtab/NewTabViewModel;->setRootUrl(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    if-eqz p1, :cond_7

    .line 106
    .line 107
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    if-eqz p1, :cond_7

    .line 112
    .line 113
    const-string v1, "tabs"

    .line 114
    .line 115
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 120
    .line 121
    if-eqz p1, :cond_7

    .line 122
    .line 123
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    if-eqz p1, :cond_7

    .line 128
    .line 129
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p1

    .line 133
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_7
    move-object p1, v0

    .line 137
    :goto_4
    if-eqz p1, :cond_8

    .line 138
    .line 139
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    if-eqz p1, :cond_8

    .line 144
    .line 145
    const-string v1, "children"

    .line 146
    .line 147
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 152
    .line 153
    if-eqz p1, :cond_8

    .line 154
    .line 155
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    goto :goto_5

    .line 160
    :cond_8
    move-object p1, v0

    .line 161
    :goto_5
    if-eqz p1, :cond_c

    .line 162
    .line 163
    array-length v1, p1

    .line 164
    if-nez v1, :cond_9

    .line 165
    .line 166
    goto :goto_7

    .line 167
    :cond_9
    new-instance v0, Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 170
    .line 171
    .line 172
    array-length v1, p1

    .line 173
    const/4 v3, 0x0

    .line 174
    :goto_6
    if-ge v3, v1, :cond_b

    .line 175
    .line 176
    aget-object v4, p1, v3

    .line 177
    .line 178
    invoke-static {v2, v4}, Lcom/apple/android/music/newtab/NewTabViewModel;->access$isEditorialIncluded(Lcom/apple/android/music/newtab/NewTabViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_a

    .line 183
    .line 184
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    :cond_a
    add-int/lit8 v3, v3, 0x1

    .line 188
    .line 189
    goto :goto_6

    .line 190
    :cond_b
    new-instance p1, Lcom/apple/android/music/newtab/f$c;

    .line 191
    .line 192
    iget-boolean p0, p0, Lcom/apple/android/music/newtab/NewTabViewModel$d;->c:Z

    .line 193
    .line 194
    invoke-static {v2, v0}, Lcom/apple/android/music/newtab/NewTabViewModel;->access$prepareMainContentData(Lcom/apple/android/music/newtab/NewTabViewModel;Ljava/util/List;)Ljava/util/List;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-direct {p1, v0, p0}, Lcom/apple/android/music/newtab/f$c;-><init>(Ljava/util/List;Z)V

    .line 199
    .line 200
    .line 201
    return-object p1

    .line 202
    :cond_c
    :goto_7
    new-instance p0, Lcom/apple/android/music/newtab/f$a;

    .line 203
    .line 204
    invoke-direct {p0, v0}, Lcom/apple/android/music/newtab/f$a;-><init>(Ljava/util/List;)V

    .line 205
    .line 206
    .line 207
    return-object p0

    .line 208
    :cond_d
    new-instance p0, Lcom/apple/android/music/newtab/f$a;

    .line 209
    .line 210
    if-eqz p1, :cond_e

    .line 211
    .line 212
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    if-eqz p1, :cond_e

    .line 217
    .line 218
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    :cond_e
    invoke-direct {p0, v0}, Lcom/apple/android/music/newtab/f$a;-><init>(Ljava/util/List;)V

    .line 223
    .line 224
    .line 225
    return-object p0
.end method
