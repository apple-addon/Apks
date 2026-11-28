.class public final Lcom/apple/android/music/profiles2/ArtistViewModel$i;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/profiles2/ArtistViewModel;->getPageResponse(Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V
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
    c = "com.apple.android.music.profiles2.ArtistViewModel$getPageResponse$1"
    f = "ArtistViewModel.kt"
    l = {
        0x1c3,
        0x1d3,
        0x1d5
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

.field public b:I

.field public final synthetic c:Lcom/apple/android/music/profiles2/ArtistViewModel;

.field public final synthetic d:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/profiles2/ArtistViewModel;",
            "Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/profiles2/ArtistViewModel$i;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->c:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->d:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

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
    .locals 1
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
    new-instance p1, Lcom/apple/android/music/profiles2/ArtistViewModel$i;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->c:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->d:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

    .line 6
    .line 7
    invoke-direct {p1, v0, p0, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel$i;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->d:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->c:Lcom/apple/android/music/profiles2/ArtistViewModel;

    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x1

    .line 13
    if-eqz v1, :cond_3

    .line 14
    .line 15
    if-eq v1, v7, :cond_2

    .line 16
    .line 17
    if-eq v1, v6, :cond_1

    .line 18
    .line 19
    if-ne v1, v5, :cond_0

    .line 20
    .line 21
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_5

    .line 25
    .line 26
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 27
    .line 28
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 29
    .line 30
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 35
    .line 36
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto/16 :goto_3

    .line 40
    .line 41
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 42
    .line 43
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    sget-object p1, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder;->Companion:Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;

    .line 51
    .line 52
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepositoryHolder$Companion;->getInstance()Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-virtual {v3}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getId()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    if-nez p1, :cond_8

    .line 61
    .line 62
    iput-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 63
    .line 64
    iput v7, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->b:I

    .line 65
    .line 66
    invoke-static {v3, p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getArtistID(Lcom/apple/android/music/profiles2/ArtistViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    if-ne p1, v0, :cond_4

    .line 71
    .line 72
    goto/16 :goto_4

    .line 73
    .line 74
    :cond_4
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 75
    .line 76
    if-eqz p1, :cond_5

    .line 77
    .line 78
    invoke-virtual {v3, p1}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->setId(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_5
    sget-object p0, Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;->GENERIC_PROFILE:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

    .line 83
    .line 84
    const-string p1, " "

    .line 85
    .line 86
    if-eq v2, p0, :cond_7

    .line 87
    .line 88
    sget-object p0, Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;->SIMPLIFIED_RESPONSE:Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;

    .line 89
    .line 90
    if-ne v2, p0, :cond_6

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    new-instance p0, Ljava/lang/Exception;

    .line 94
    .line 95
    invoke-virtual {v3}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getPersistentId()Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    new-instance v1, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string v2, "Unable to get Default Playable Content for Artist Id from persistentID "

    .line 102
    .line 103
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-static {}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 123
    .line 124
    return-object p0

    .line 125
    :cond_7
    :goto_1
    new-instance p0, Ljava/lang/Exception;

    .line 126
    .line 127
    invoke-virtual {v3}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getPersistentId()Ljava/lang/Long;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    new-instance v1, Ljava/lang/StringBuilder;

    .line 132
    .line 133
    const-string v2, "Unable to get Artist Id from persistentID "

    .line 134
    .line 135
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p1

    .line 148
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3}, Lcom/apple/android/music/profiles2/GenericProfileViewModel;->getMGenericProfileResult()Landroidx/lifecycle/MediatorLiveData;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 156
    .line 157
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 158
    .line 159
    invoke-direct {v0, v1, v4, p0}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    .line 167
    return-object p0

    .line 168
    :cond_8
    :goto_2
    iput-object v1, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 169
    .line 170
    iput v6, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->b:I

    .line 171
    .line 172
    invoke-static {v3, v2, p0}, Lcom/apple/android/music/profiles2/ArtistViewModel;->access$getQueryCmd(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p1

    .line 176
    if-ne p1, v0, :cond_9

    .line 177
    .line 178
    goto :goto_4

    .line 179
    :cond_9
    :goto_3
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;

    .line 180
    .line 181
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd$Builder;->build()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    invoke-interface {v1, p1}, Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;->queryEntityWithFlow(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiQueryCmd;)LQj/g;

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    new-instance v1, Lcom/apple/android/music/profiles2/ArtistViewModel$i$a;

    .line 190
    .line 191
    invoke-direct {v1, v3, v2}, Lcom/apple/android/music/profiles2/ArtistViewModel$i$a;-><init>(Lcom/apple/android/music/profiles2/ArtistViewModel;Lcom/apple/android/music/profiles2/GenericProfileViewModel$a;)V

    .line 192
    .line 193
    .line 194
    iput-object v4, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->a:Lcom/apple/android/music/mediaapi/repository/MediaApiRepository;

    .line 195
    .line 196
    iput v5, p0, Lcom/apple/android/music/profiles2/ArtistViewModel$i;->b:I

    .line 197
    .line 198
    invoke-interface {p1, v1, p0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    if-ne p0, v0, :cond_a

    .line 203
    .line 204
    :goto_4
    return-object v0

    .line 205
    :cond_a
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 206
    .line 207
    return-object p0
.end method
