.class public final Lcom/apple/android/music/radio3/RadioViewModel$h;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio3/RadioViewModel;-><init>()V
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
        "Lcom/apple/android/music/radio3/g;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.radio3.RadioViewModel$radioUiStateFlow$4$1"
    f = "RadioViewModel.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public synthetic a:Ljava/lang/Object;

.field public final synthetic b:Lcom/apple/android/music/radio3/RadioViewModel;

.field public final synthetic c:Z


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio3/RadioViewModel;ZLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/radio3/RadioViewModel;",
            "Z",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/radio3/RadioViewModel$h;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio3/RadioViewModel$h;->b:Lcom/apple/android/music/radio3/RadioViewModel;

    .line 2
    .line 3
    iput-boolean p2, p0, Lcom/apple/android/music/radio3/RadioViewModel$h;->c:Z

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
    new-instance v0, Lcom/apple/android/music/radio3/RadioViewModel$h;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/radio3/RadioViewModel$h;->b:Lcom/apple/android/music/radio3/RadioViewModel;

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/radio3/RadioViewModel$h;->c:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/radio3/RadioViewModel$h;-><init>(Lcom/apple/android/music/radio3/RadioViewModel;ZLkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/radio3/RadioViewModel$h;->a:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/radio3/RadioViewModel$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/radio3/RadioViewModel$h;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/radio3/RadioViewModel$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/radio3/RadioViewModel$h;->a:Ljava/lang/Object;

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
    goto :goto_0

    .line 26
    :cond_0
    move-object v1, v0

    .line 27
    :goto_0
    if-eqz p1, :cond_1

    .line 28
    .line 29
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getData()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    if-eqz v2, :cond_1

    .line 34
    .line 35
    invoke-static {v2}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 40
    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    goto :goto_1

    .line 48
    :cond_1
    move-object v2, v0

    .line 49
    :goto_1
    iget-object v3, p0, Lcom/apple/android/music/radio3/RadioViewModel$h;->b:Lcom/apple/android/music/radio3/RadioViewModel;

    .line 50
    .line 51
    invoke-static {v3, v2}, Lcom/apple/android/music/radio3/RadioViewModel;->access$setPageId$p(Lcom/apple/android/music/radio3/RadioViewModel;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v3}, Lcom/apple/android/music/radio3/RadioViewModel;->getPageId()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-static {v3, v2}, Lcom/apple/android/music/radio3/RadioViewModel;->access$setPageRecoId$p(Lcom/apple/android/music/radio3/RadioViewModel;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    if-eqz p1, :cond_a

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    array-length v2, v2

    .line 70
    if-nez v2, :cond_a

    .line 71
    .line 72
    :cond_2
    if-eqz v1, :cond_3

    .line 73
    .line 74
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getHref()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    goto :goto_2

    .line 79
    :cond_3
    move-object p1, v0

    .line 80
    :goto_2
    invoke-static {v3, p1}, Lcom/apple/android/music/radio3/RadioViewModel;->access$setRootUrl$p(Lcom/apple/android/music/radio3/RadioViewModel;Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    if-eqz v1, :cond_4

    .line 84
    .line 85
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-eqz p1, :cond_4

    .line 90
    .line 91
    const-string v1, "tabs"

    .line 92
    .line 93
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 98
    .line 99
    if-eqz p1, :cond_4

    .line 100
    .line 101
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    if-eqz p1, :cond_4

    .line 106
    .line 107
    invoke-static {p1}, Lbi/n;->S([Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_4
    move-object p1, v0

    .line 115
    :goto_3
    if-eqz p1, :cond_5

    .line 116
    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getRelationships()Ljava/util/Map;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    if-eqz p1, :cond_5

    .line 122
    .line 123
    const-string v1, "children"

    .line 124
    .line 125
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 130
    .line 131
    if-eqz p1, :cond_5

    .line 132
    .line 133
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Relationship;->getEntities()[Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 134
    .line 135
    .line 136
    move-result-object p1

    .line 137
    goto :goto_4

    .line 138
    :cond_5
    move-object p1, v0

    .line 139
    :goto_4
    if-eqz p1, :cond_9

    .line 140
    .line 141
    array-length v1, p1

    .line 142
    if-nez v1, :cond_6

    .line 143
    .line 144
    goto :goto_6

    .line 145
    :cond_6
    new-instance v0, Ljava/util/ArrayList;

    .line 146
    .line 147
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 148
    .line 149
    .line 150
    array-length v1, p1

    .line 151
    const/4 v2, 0x0

    .line 152
    :goto_5
    if-ge v2, v1, :cond_8

    .line 153
    .line 154
    aget-object v4, p1, v2

    .line 155
    .line 156
    invoke-static {v3, v4}, Lcom/apple/android/music/radio3/RadioViewModel;->access$isEditorialIncluded(Lcom/apple/android/music/radio3/RadioViewModel;Lcom/apple/android/music/mediaapi/models/MediaEntity;)Z

    .line 157
    .line 158
    .line 159
    move-result v5

    .line 160
    if-eqz v5, :cond_7

    .line 161
    .line 162
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    :cond_7
    add-int/lit8 v2, v2, 0x1

    .line 166
    .line 167
    goto :goto_5

    .line 168
    :cond_8
    invoke-static {v0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    new-instance v0, Lcom/apple/android/music/radio3/g$c;

    .line 173
    .line 174
    iget-boolean p0, p0, Lcom/apple/android/music/radio3/RadioViewModel$h;->c:Z

    .line 175
    .line 176
    invoke-direct {v0, p1, p0}, Lcom/apple/android/music/radio3/g$c;-><init>(Ljava/util/ArrayList;Z)V

    .line 177
    .line 178
    .line 179
    return-object v0

    .line 180
    :cond_9
    :goto_6
    new-instance p0, Lcom/apple/android/music/radio3/g$a;

    .line 181
    .line 182
    invoke-direct {p0, v0}, Lcom/apple/android/music/radio3/g$a;-><init>(Ljava/util/List;)V

    .line 183
    .line 184
    .line 185
    return-object p0

    .line 186
    :cond_a
    new-instance p0, Lcom/apple/android/music/radio3/g$a;

    .line 187
    .line 188
    if-eqz p1, :cond_b

    .line 189
    .line 190
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;->getErrors()[Lcom/apple/android/music/mediaapi/models/Error;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    if-eqz p1, :cond_b

    .line 195
    .line 196
    invoke-static {p1}, Lbi/n;->m0([Ljava/lang/Object;)Ljava/util/List;

    .line 197
    .line 198
    .line 199
    move-result-object v0

    .line 200
    :cond_b
    invoke-direct {p0, v0}, Lcom/apple/android/music/radio3/g$a;-><init>(Ljava/util/List;)V

    .line 201
    .line 202
    .line 203
    return-object p0
.end method
