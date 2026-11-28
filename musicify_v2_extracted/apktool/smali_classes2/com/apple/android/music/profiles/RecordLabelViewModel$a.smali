.class public final Lcom/apple/android/music/profiles/RecordLabelViewModel$a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles/RecordLabelViewModel;->getPageResponse(Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.profiles.RecordLabelViewModel$getPageResponse$1"
    f = "RecordLabelViewModel.kt"
    l = {
        0x4e
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/profiles/RecordLabelViewModel;

.field public final synthetic d:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/profiles/RecordLabelViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/profiles/RecordLabelViewModel;",
            "Lcom/apple/android/music/profiles/GenericProfileViewModel$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/profiles/RecordLabelViewModel$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->c:Lcom/apple/android/music/profiles/RecordLabelViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->d:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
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
    new-instance p1, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->c:Lcom/apple/android/music/profiles/RecordLabelViewModel;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->d:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;-><init>(Ljava/lang/String;Lcom/apple/android/music/profiles/RecordLabelViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->a:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto/16 :goto_0

    .line 14
    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 16
    .line 17
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    new-instance p1, Lcom/apple/android/music/mediaapi/models/RecordLabel;

    .line 27
    .line 28
    invoke-direct {p1}, Lcom/apple/android/music/mediaapi/models/RecordLabel;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->b:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setId(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    new-instance v1, Lkotlin/Pair;

    .line 37
    .line 38
    const-string v3, "views"

    .line 39
    .line 40
    const-string v4, "top-releases,latest-releases"

    .line 41
    .line 42
    invoke-direct {v1, v3, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    new-instance v3, Lkotlin/Pair;

    .line 46
    .line 47
    const-string v4, "limit[top-releases]"

    .line 48
    .line 49
    const-string v5, "15"

    .line 50
    .line 51
    invoke-direct {v3, v4, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    new-instance v4, Lkotlin/Pair;

    .line 55
    .line 56
    const-string v6, "limit[latest-releases]"

    .line 57
    .line 58
    invoke-direct {v4, v6, v5}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    filled-new-array {v1, v3, v4}, [Lkotlin/Pair;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-static {v1}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Type;->RECORD_LABEL:Lcom/apple/android/music/mediaapi/models/Type;

    .line 70
    .line 71
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    invoke-virtual {p1, v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->setType(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    new-instance v3, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 79
    .line 80
    invoke-direct {v3}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;-><init>()V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v3, p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->forEntity(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withUrlQueryParams(Ljava/util/Map;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    new-instance v1, Ljava/lang/Integer;

    .line 92
    .line 93
    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 94
    .line 95
    .line 96
    new-instance v3, Ljava/lang/Integer;

    .line 97
    .line 98
    const/4 v4, 0x2

    .line 99
    invoke-direct {v3, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 100
    .line 101
    .line 102
    filled-new-array {v1, v3}, [Ljava/lang/Integer;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    invoke-static {v1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withSources(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    new-instance v1, Ljava/lang/Integer;

    .line 115
    .line 116
    invoke-direct {v1, v2}, Ljava/lang/Integer;-><init>(I)V

    .line 117
    .line 118
    .line 119
    new-instance v3, Ljava/lang/Integer;

    .line 120
    .line 121
    invoke-direct {v3, v4}, Ljava/lang/Integer;-><init>(I)V

    .line 122
    .line 123
    .line 124
    new-instance v4, Ljava/lang/Integer;

    .line 125
    .line 126
    const/16 v5, 0x8

    .line 127
    .line 128
    invoke-direct {v4, v5}, Ljava/lang/Integer;-><init>(I)V

    .line 129
    .line 130
    .line 131
    filled-new-array {v1, v3, v4}, [Ljava/lang/Integer;

    .line 132
    .line 133
    .line 134
    move-result-object v1

    .line 135
    invoke-static {v1}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 136
    .line 137
    .line 138
    move-result-object v1

    .line 139
    invoke-virtual {p1, v1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->withMergeStrategy(Ljava/util/Set;)Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    sget-object v1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 144
    .line 145
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-interface {v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 154
    .line 155
    .line 156
    move-result-object p1

    .line 157
    new-instance v1, Lcom/apple/android/music/profiles/RecordLabelViewModel$a$a;

    .line 158
    .line 159
    iget-object v3, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->c:Lcom/apple/android/music/profiles/RecordLabelViewModel;

    .line 160
    .line 161
    iget-object v4, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->d:Lcom/apple/android/music/profiles/GenericProfileViewModel$a;

    .line 162
    .line 163
    invoke-direct {v1, v3, v4}, Lcom/apple/android/music/profiles/RecordLabelViewModel$a$a;-><init>(Lcom/apple/android/music/profiles/RecordLabelViewModel;Lcom/apple/android/music/profiles/GenericProfileViewModel$a;)V

    .line 164
    .line 165
    .line 166
    iput v2, p0, Lcom/apple/android/music/profiles/RecordLabelViewModel$a;->a:I

    .line 167
    .line 168
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p0

    .line 172
    if-ne p0, v0, :cond_2

    .line 173
    .line 174
    return-object v0

    .line 175
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 176
    .line 177
    return-object p0
.end method
