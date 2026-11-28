.class public final LFb/v;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LFb/v;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LFb/v;

    .line 2
    .line 3
    invoke-direct {v0}, LFb/v;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LFb/v;->a:LFb/v;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static p(Ljava/util/Map;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/gson/Gson;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string v0, "toJson(...)"

    .line 11
    .line 12
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p5, LFb/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, LFb/a;

    .line 7
    .line 8
    iget v1, v0, LFb/a;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/a;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/a;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, LFb/a;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, LFb/a;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LFb/a;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LFb/a;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse$Companion;

    .line 43
    .line 44
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LFb/a;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse$Companion;

    .line 58
    .line 59
    iget-object p1, v0, LFb/a;->c:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Ljava/util/Map;

    .line 62
    .line 63
    iget-object p2, v0, LFb/a;->b:Ljava/lang/String;

    .line 64
    .line 65
    iget-object p3, v0, LFb/a;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p3, LFb/v;

    .line 68
    .line 69
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object v6, p3

    .line 73
    move-object p3, p0

    .line 74
    move-object p0, v6

    .line 75
    move-object v6, p2

    .line 76
    move-object p2, p1

    .line 77
    move-object p1, v6

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance p5, Lkotlin/Pair;

    .line 83
    .line 84
    const-string v2, "invitationCode"

    .line 85
    .line 86
    invoke-direct {p5, v2, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    new-instance p2, Lkotlin/Pair;

    .line 90
    .line 91
    const-string v2, "appleIdForPurchases"

    .line 92
    .line 93
    invoke-direct {p2, v2, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    new-instance p3, Lkotlin/Pair;

    .line 97
    .line 98
    const-string v2, "passwordToken"

    .line 99
    .line 100
    invoke-direct {p3, v2, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    filled-new-array {p5, p2, p3}, [Lkotlin/Pair;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-static {p2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    sget-object p3, Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse$Companion;

    .line 112
    .line 113
    new-instance p4, Ltb/c$a;

    .line 114
    .line 115
    invoke-direct {p4}, Ltb/c$a;-><init>()V

    .line 116
    .line 117
    .line 118
    iput-object p0, v0, LFb/a;->a:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object p1, v0, LFb/a;->b:Ljava/lang/String;

    .line 121
    .line 122
    iput-object p2, v0, LFb/a;->c:Ljava/lang/Object;

    .line 123
    .line 124
    iput-object p3, v0, LFb/a;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse$Companion;

    .line 125
    .line 126
    iput v5, v0, LFb/a;->g:I

    .line 127
    .line 128
    const-string p5, "acceptInvitation"

    .line 129
    .line 130
    invoke-static {p4, p5, v3, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p5

    .line 134
    if-ne p5, v1, :cond_4

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_4
    :goto_1
    check-cast p5, Ltb/c$a;

    .line 138
    .line 139
    sget-object p4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 140
    .line 141
    invoke-virtual {p5, p4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 142
    .line 143
    .line 144
    invoke-static {p5, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string p1, "Content-Type"

    .line 148
    .line 149
    const-string p4, "application/json"

    .line 150
    .line 151
    invoke-virtual {p5, p1, p4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    invoke-static {p2}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 162
    .line 163
    const-string p2, "getBytes(...)"

    .line 164
    .line 165
    invoke-static {p0, p1, p2, p5}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    iput-object p3, v0, LFb/a;->a:Ljava/lang/Object;

    .line 170
    .line 171
    iput-object v3, v0, LFb/a;->b:Ljava/lang/String;

    .line 172
    .line 173
    iput-object v3, v0, LFb/a;->c:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object v3, v0, LFb/a;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse$Companion;

    .line 176
    .line 177
    iput v4, v0, LFb/a;->g:I

    .line 178
    .line 179
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p5

    .line 183
    if-ne p5, v1, :cond_5

    .line 184
    .line 185
    :goto_2
    return-object v1

    .line 186
    :cond_5
    move-object p0, p3

    .line 187
    :goto_3
    check-cast p5, Ltb/f;

    .line 188
    .line 189
    invoke-static {p5}, LH1/n;->i(Ltb/f;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0, p5}, Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse$Companion;->toAcceptFamilyInvitationResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    return-object p0
.end method

.method public final b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p8, LFb/b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p8

    .line 6
    check-cast v0, LFb/b;

    .line 7
    .line 8
    iget v1, v0, LFb/b;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/b;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/b;

    .line 21
    .line 22
    invoke-direct {v0, p0, p8}, LFb/b;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p8, v0, LFb/b;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LFb/b;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LFb/b;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 43
    .line 44
    invoke-static {p8}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LFb/b;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 58
    .line 59
    iget-object p1, v0, LFb/b;->c:Ljava/util/LinkedHashMap;

    .line 60
    .line 61
    iget-object p2, v0, LFb/b;->b:Ljava/lang/String;

    .line 62
    .line 63
    iget-object p3, v0, LFb/b;->a:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p3, LFb/v;

    .line 66
    .line 67
    invoke-static {p8}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object v6, p2

    .line 71
    move-object p2, p0

    .line 72
    move-object p0, p3

    .line 73
    move-object p3, p8

    .line 74
    move-object p8, p1

    .line 75
    move-object p1, v6

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    invoke-static {p8}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance p8, Ljava/util/LinkedHashMap;

    .line 81
    .line 82
    invoke-direct {p8}, Ljava/util/LinkedHashMap;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v2, "appleId"

    .line 86
    .line 87
    invoke-interface {p8, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    const-string p2, "password"

    .line 91
    .line 92
    invoke-interface {p8, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    const-string p2, "appleIdForPurchases"

    .line 96
    .line 97
    invoke-interface {p8, p2, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    const-string p2, "appleIdForPurchasesPassword"

    .line 101
    .line 102
    invoke-interface {p8, p2, p5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    const-string p2, "verificationToken"

    .line 106
    .line 107
    invoke-interface {p8, p2, p6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    if-eqz p7, :cond_4

    .line 111
    .line 112
    invoke-virtual {p7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    invoke-static {p2}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    const-string p3, "hasAskToBuyEnabled"

    .line 121
    .line 122
    invoke-interface {p8, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    :cond_4
    sget-object p2, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 126
    .line 127
    new-instance p3, Ltb/c$a;

    .line 128
    .line 129
    invoke-direct {p3}, Ltb/c$a;-><init>()V

    .line 130
    .line 131
    .line 132
    iput-object p0, v0, LFb/b;->a:Ljava/lang/Object;

    .line 133
    .line 134
    iput-object p1, v0, LFb/b;->b:Ljava/lang/String;

    .line 135
    .line 136
    iput-object p8, v0, LFb/b;->c:Ljava/util/LinkedHashMap;

    .line 137
    .line 138
    iput-object p2, v0, LFb/b;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 139
    .line 140
    iput v5, v0, LFb/b;->g:I

    .line 141
    .line 142
    const-string p4, "addFamilyMember"

    .line 143
    .line 144
    invoke-static {p3, p4, v3, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 145
    .line 146
    .line 147
    move-result-object p3

    .line 148
    if-ne p3, v1, :cond_5

    .line 149
    .line 150
    goto :goto_2

    .line 151
    :cond_5
    :goto_1
    check-cast p3, Ltb/c$a;

    .line 152
    .line 153
    sget-object p4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 154
    .line 155
    invoke-virtual {p3, p4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 156
    .line 157
    .line 158
    invoke-static {p3, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    const-string p1, "Content-Type"

    .line 162
    .line 163
    const-string p4, "application/json"

    .line 164
    .line 165
    invoke-virtual {p3, p1, p4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    invoke-static {p8}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object p0

    .line 175
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 176
    .line 177
    const-string p4, "getBytes(...)"

    .line 178
    .line 179
    invoke-static {p0, p1, p4, p3}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    iput-object p2, v0, LFb/b;->a:Ljava/lang/Object;

    .line 184
    .line 185
    iput-object v3, v0, LFb/b;->b:Ljava/lang/String;

    .line 186
    .line 187
    iput-object v3, v0, LFb/b;->c:Ljava/util/LinkedHashMap;

    .line 188
    .line 189
    iput-object v3, v0, LFb/b;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 190
    .line 191
    iput v4, v0, LFb/b;->g:I

    .line 192
    .line 193
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object p8

    .line 197
    if-ne p8, v1, :cond_6

    .line 198
    .line 199
    :goto_2
    return-object v1

    .line 200
    :cond_6
    move-object p0, p2

    .line 201
    :goto_3
    check-cast p8, Ltb/f;

    .line 202
    .line 203
    invoke-static {p8}, LH1/n;->i(Ltb/f;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p0, p8}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;->toFamilyMemberDetailsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    return-object p0
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LFb/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LFb/c;

    .line 7
    .line 8
    iget v1, v0, LFb/c;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/c;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LFb/c;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LFb/c;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LFb/c;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LFb/c;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 43
    .line 44
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LFb/c;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 58
    .line 59
    iget-object p1, v0, LFb/c;->c:Ljava/util/Map;

    .line 60
    .line 61
    check-cast p1, Ljava/util/Map;

    .line 62
    .line 63
    iget-object p2, v0, LFb/c;->b:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v2, v0, LFb/c;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v2, LFb/v;

    .line 68
    .line 69
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object v7, p3

    .line 73
    move-object p3, p0

    .line 74
    move-object p0, v2

    .line 75
    move-object v2, v7

    .line 76
    move-object v7, p2

    .line 77
    move-object p2, p1

    .line 78
    move-object p1, v7

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    new-instance p3, Lkotlin/Pair;

    .line 84
    .line 85
    const-string v2, "email"

    .line 86
    .line 87
    invoke-direct {p3, v2, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-static {p3}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    sget-object p3, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 95
    .line 96
    new-instance v2, Ltb/c$a;

    .line 97
    .line 98
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 99
    .line 100
    .line 101
    iput-object p0, v0, LFb/c;->a:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object p1, v0, LFb/c;->b:Ljava/lang/String;

    .line 104
    .line 105
    move-object v6, p2

    .line 106
    check-cast v6, Ljava/util/Map;

    .line 107
    .line 108
    iput-object v6, v0, LFb/c;->c:Ljava/util/Map;

    .line 109
    .line 110
    iput-object p3, v0, LFb/c;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 111
    .line 112
    iput v5, v0, LFb/c;->g:I

    .line 113
    .line 114
    const-string v5, "cancelInvitation"

    .line 115
    .line 116
    invoke-static {v2, v5, v3, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    if-ne v2, v1, :cond_4

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_4
    :goto_1
    check-cast v2, Ltb/c$a;

    .line 124
    .line 125
    sget-object v5, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 126
    .line 127
    invoke-virtual {v2, v5}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v2, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string p1, "Content-Type"

    .line 134
    .line 135
    const-string v5, "application/json"

    .line 136
    .line 137
    invoke-virtual {v2, p1, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    invoke-static {p2}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 148
    .line 149
    const-string p2, "getBytes(...)"

    .line 150
    .line 151
    invoke-static {p0, p1, p2, v2}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    iput-object p3, v0, LFb/c;->a:Ljava/lang/Object;

    .line 156
    .line 157
    iput-object v3, v0, LFb/c;->b:Ljava/lang/String;

    .line 158
    .line 159
    iput-object v3, v0, LFb/c;->c:Ljava/util/Map;

    .line 160
    .line 161
    iput-object v3, v0, LFb/c;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 162
    .line 163
    iput v4, v0, LFb/c;->g:I

    .line 164
    .line 165
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    if-ne p0, v1, :cond_5

    .line 170
    .line 171
    :goto_2
    return-object v1

    .line 172
    :cond_5
    move-object v7, p3

    .line 173
    move-object p3, p0

    .line 174
    move-object p0, v7

    .line 175
    :goto_3
    check-cast p3, Ltb/f;

    .line 176
    .line 177
    invoke-static {p3}, LH1/n;->i(Ltb/f;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, p3}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;->toFamilyMemberDetailsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0
.end method

.method public final d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p6, LFb/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, LFb/d;

    .line 7
    .line 8
    iget v1, v0, LFb/d;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/d;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/d;

    .line 21
    .line 22
    invoke-direct {v0, p0, p6}, LFb/d;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/d;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p6, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/d;->f:I

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    if-eq v1, v3, :cond_2

    .line 36
    .line 37
    if-ne v1, v2, :cond_1

    .line 38
    .line 39
    iget-object p1, v0, LFb/d;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse$Companion;

    .line 42
    .line 43
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/d;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse$Companion;

    .line 57
    .line 58
    iget-object p2, v0, LFb/d;->b:Ljava/lang/StringBuilder;

    .line 59
    .line 60
    iget-object p3, v0, LFb/d;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast p3, Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object v5, p3

    .line 68
    move-object p3, p1

    .line 69
    move-object p1, v5

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    new-instance p0, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v1, "UTF-8"

    .line 80
    .line 81
    if-eqz p2, :cond_4

    .line 82
    .line 83
    const-string v4, "appleId="

    .line 84
    .line 85
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-static {p2, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    :cond_4
    if-eqz p3, :cond_5

    .line 96
    .line 97
    const-string v4, "&firstName="

    .line 98
    .line 99
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-static {p3, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object p3

    .line 106
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    :cond_5
    if-eqz p4, :cond_6

    .line 110
    .line 111
    const-string p3, "&lastName="

    .line 112
    .line 113
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-static {p4, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p3

    .line 120
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    :cond_6
    if-eqz p5, :cond_7

    .line 124
    .line 125
    const-string p3, "&password="

    .line 126
    .line 127
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    invoke-static {p5, v1}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    :cond_7
    sget-object p3, Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse$Companion;

    .line 138
    .line 139
    new-instance p4, Ltb/c$a;

    .line 140
    .line 141
    invoke-direct {p4}, Ltb/c$a;-><init>()V

    .line 142
    .line 143
    .line 144
    iput-object p1, v0, LFb/d;->a:Ljava/lang/Object;

    .line 145
    .line 146
    iput-object p0, v0, LFb/d;->b:Ljava/lang/StringBuilder;

    .line 147
    .line 148
    iput-object p3, v0, LFb/d;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse$Companion;

    .line 149
    .line 150
    iput v3, v0, LFb/d;->f:I

    .line 151
    .line 152
    const-string p5, "checkAppleIdAvailability"

    .line 153
    .line 154
    invoke-static {p4, p5, p2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    if-ne p2, p6, :cond_8

    .line 159
    .line 160
    goto :goto_2

    .line 161
    :cond_8
    move-object v5, p2

    .line 162
    move-object p2, p0

    .line 163
    move-object p0, v5

    .line 164
    :goto_1
    check-cast p0, Ltb/c$a;

    .line 165
    .line 166
    sget-object p4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 167
    .line 168
    invoke-virtual {p0, p4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 169
    .line 170
    .line 171
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    const-string p1, "Content-Type"

    .line 175
    .line 176
    const-string p4, "application/x-www-form-urlencoded"

    .line 177
    .line 178
    invoke-virtual {p0, p1, p4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    const-string p2, "toString(...)"

    .line 186
    .line 187
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    sget-object p2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 191
    .line 192
    const-string p4, "getBytes(...)"

    .line 193
    .line 194
    invoke-static {p1, p2, p4, p0}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 195
    .line 196
    .line 197
    move-result-object p0

    .line 198
    iput-object p3, v0, LFb/d;->a:Ljava/lang/Object;

    .line 199
    .line 200
    const/4 p1, 0x0

    .line 201
    iput-object p1, v0, LFb/d;->b:Ljava/lang/StringBuilder;

    .line 202
    .line 203
    iput-object p1, v0, LFb/d;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse$Companion;

    .line 204
    .line 205
    iput v2, v0, LFb/d;->f:I

    .line 206
    .line 207
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object p0

    .line 211
    if-ne p0, p6, :cond_9

    .line 212
    .line 213
    :goto_2
    return-object p6

    .line 214
    :cond_9
    move-object p1, p3

    .line 215
    :goto_3
    check-cast p0, Ltb/f;

    .line 216
    .line 217
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse$Companion;->toAppleIdAvailabilityResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdAvailabilityResponse;

    .line 221
    .line 222
    .line 223
    move-result-object p0

    .line 224
    return-object p0
.end method

.method public final e(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LFb/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LFb/e;

    .line 7
    .line 8
    iget v1, v0, LFb/e;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/e;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/e;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LFb/e;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/e;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/e;->e:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/e;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/e;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse$Companion;

    .line 57
    .line 58
    iget-object v1, v0, LFb/e;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v5, v1

    .line 66
    move-object v1, p1

    .line 67
    move-object p1, v5

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse$Companion;

    .line 73
    .line 74
    new-instance v1, Ltb/c$a;

    .line 75
    .line 76
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, v0, LFb/e;->a:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object p0, v0, LFb/e;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse$Companion;

    .line 82
    .line 83
    iput v4, v0, LFb/e;->e:I

    .line 84
    .line 85
    const-string v4, "checkEligibility"

    .line 86
    .line 87
    invoke-static {v1, v4, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-ne v1, p2, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move-object v5, v1

    .line 95
    move-object v1, p0

    .line 96
    move-object p0, v5

    .line 97
    :goto_1
    check-cast p0, Ltb/c$a;

    .line 98
    .line 99
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 100
    .line 101
    invoke-virtual {p0, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 102
    .line 103
    .line 104
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    iput-object v1, v0, LFb/e;->a:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v2, v0, LFb/e;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse$Companion;

    .line 114
    .line 115
    iput v3, v0, LFb/e;->e:I

    .line 116
    .line 117
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-ne p0, p2, :cond_5

    .line 122
    .line 123
    :goto_2
    return-object p2

    .line 124
    :cond_5
    move-object p1, v1

    .line 125
    :goto_3
    check-cast p0, Ltb/f;

    .line 126
    .line 127
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse$Companion;->toFamilyEligibilityResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyEligibilityResponse;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0
.end method

.method public final f(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LFb/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LFb/f;

    .line 7
    .line 8
    iget v1, v0, LFb/f;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/f;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/f;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LFb/f;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/f;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/f;->f:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/f;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/f;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;

    .line 57
    .line 58
    iget-object p2, v0, LFb/f;->b:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v1, v0, LFb/f;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object v5, p2

    .line 68
    move-object p2, p1

    .line 69
    move-object p1, v1

    .line 70
    :goto_1
    move-object v1, v5

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;

    .line 76
    .line 77
    new-instance v1, Ltb/c$a;

    .line 78
    .line 79
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object p1, v0, LFb/f;->a:Ljava/lang/Object;

    .line 83
    .line 84
    iput-object p2, v0, LFb/f;->b:Ljava/lang/String;

    .line 85
    .line 86
    iput-object p0, v0, LFb/f;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;

    .line 87
    .line 88
    iput v4, v0, LFb/f;->f:I

    .line 89
    .line 90
    const-string v4, "checkiCloudMember"

    .line 91
    .line 92
    invoke-static {v1, v4, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-ne v1, p3, :cond_4

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    move-object v5, p2

    .line 100
    move-object p2, p0

    .line 101
    move-object p0, v1

    .line 102
    goto :goto_1

    .line 103
    :goto_2
    check-cast p0, Ltb/c$a;

    .line 104
    .line 105
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 106
    .line 107
    invoke-virtual {p0, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string p1, "email-address"

    .line 114
    .line 115
    invoke-virtual {p0, p1, v1}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    iput-object p2, v0, LFb/f;->a:Ljava/lang/Object;

    .line 123
    .line 124
    iput-object v2, v0, LFb/f;->b:Ljava/lang/String;

    .line 125
    .line 126
    iput-object v2, v0, LFb/f;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;

    .line 127
    .line 128
    iput v3, v0, LFb/f;->f:I

    .line 129
    .line 130
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    if-ne p0, p3, :cond_5

    .line 135
    .line 136
    :goto_3
    return-object p3

    .line 137
    :cond_5
    move-object p1, p2

    .line 138
    :goto_4
    check-cast p0, Ltb/f;

    .line 139
    .line 140
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;->toCheckICloudMemberResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    return-object p0
.end method

.method public final g(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LFb/g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LFb/g;

    .line 7
    .line 8
    iget v1, v0, LFb/g;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/g;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/g;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LFb/g;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/g;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/g;->f:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/g;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/g;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse$Companion;

    .line 57
    .line 58
    iget-object p2, v0, LFb/g;->b:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v1, v0, LFb/g;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object v5, p2

    .line 68
    move-object p2, p1

    .line 69
    move-object p1, v1

    .line 70
    :goto_1
    move-object v1, v5

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse$Companion;

    .line 76
    .line 77
    new-instance v1, Ltb/c$a;

    .line 78
    .line 79
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object p1, v0, LFb/g;->a:Ljava/lang/Object;

    .line 83
    .line 84
    iput-object p2, v0, LFb/g;->b:Ljava/lang/String;

    .line 85
    .line 86
    iput-object p0, v0, LFb/g;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse$Companion;

    .line 87
    .line 88
    iput v4, v0, LFb/g;->f:I

    .line 89
    .line 90
    const-string v4, "createChildAccount"

    .line 91
    .line 92
    invoke-static {v1, v4, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-ne v1, p3, :cond_4

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    move-object v5, p2

    .line 100
    move-object p2, p0

    .line 101
    move-object p0, v1

    .line 102
    goto :goto_1

    .line 103
    :goto_2
    check-cast p0, Ltb/c$a;

    .line 104
    .line 105
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 106
    .line 107
    invoke-virtual {p0, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string p1, "Content-Type"

    .line 114
    .line 115
    const-string v4, "application/json"

    .line 116
    .line 117
    invoke-virtual {p0, p1, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 121
    .line 122
    const-string v4, "getBytes(...)"

    .line 123
    .line 124
    invoke-static {v1, p1, v4, p0}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    iput-object p2, v0, LFb/g;->a:Ljava/lang/Object;

    .line 129
    .line 130
    iput-object v2, v0, LFb/g;->b:Ljava/lang/String;

    .line 131
    .line 132
    iput-object v2, v0, LFb/g;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse$Companion;

    .line 133
    .line 134
    iput v3, v0, LFb/g;->f:I

    .line 135
    .line 136
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-ne p0, p3, :cond_5

    .line 141
    .line 142
    :goto_3
    return-object p3

    .line 143
    :cond_5
    move-object p1, p2

    .line 144
    :goto_4
    check-cast p0, Ltb/f;

    .line 145
    .line 146
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse$Companion;->toCreateChildAccountResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/CreateChildAccountResponse;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    return-object p0
.end method

.method public final h(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LFb/h;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LFb/h;

    .line 7
    .line 8
    iget v1, v0, LFb/h;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/h;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/h;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LFb/h;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/h;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/h;->e:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/h;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/h;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse$Companion;

    .line 57
    .line 58
    iget-object v1, v0, LFb/h;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v5, v1

    .line 66
    move-object v1, p1

    .line 67
    move-object p1, v5

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse$Companion;

    .line 73
    .line 74
    new-instance v1, Ltb/c$a;

    .line 75
    .line 76
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, v0, LFb/h;->a:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object p0, v0, LFb/h;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse$Companion;

    .line 82
    .line 83
    iput v4, v0, LFb/h;->e:I

    .line 84
    .line 85
    const-string v4, "createFamilyIfEligible"

    .line 86
    .line 87
    invoke-static {v1, v4, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-ne v1, p2, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move-object v5, v1

    .line 95
    move-object v1, p0

    .line 96
    move-object p0, v5

    .line 97
    :goto_1
    check-cast p0, Ltb/c$a;

    .line 98
    .line 99
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 100
    .line 101
    invoke-virtual {p0, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 102
    .line 103
    .line 104
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    iput-object v1, v0, LFb/h;->a:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v2, v0, LFb/h;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse$Companion;

    .line 114
    .line 115
    iput v3, v0, LFb/h;->e:I

    .line 116
    .line 117
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-ne p0, p2, :cond_5

    .line 122
    .line 123
    :goto_2
    return-object p2

    .line 124
    :cond_5
    move-object p1, v1

    .line 125
    :goto_3
    check-cast p0, Ltb/f;

    .line 126
    .line 127
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse$Companion;->toFamilyResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyResponse;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0
.end method

.method public final i(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LFb/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LFb/i;

    .line 7
    .line 8
    iget v1, v0, LFb/i;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/i;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/i;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LFb/i;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LFb/i;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LFb/i;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LFb/i;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 43
    .line 44
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LFb/i;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 58
    .line 59
    iget-object p1, v0, LFb/i;->c:Ljava/util/Map;

    .line 60
    .line 61
    check-cast p1, Ljava/util/Map;

    .line 62
    .line 63
    iget-object p2, v0, LFb/i;->b:Ljava/lang/String;

    .line 64
    .line 65
    iget-object v2, v0, LFb/i;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast v2, LFb/v;

    .line 68
    .line 69
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object v7, p3

    .line 73
    move-object p3, p0

    .line 74
    move-object p0, v2

    .line 75
    move-object v2, v7

    .line 76
    move-object v7, p2

    .line 77
    move-object p2, p1

    .line 78
    move-object p1, v7

    .line 79
    goto :goto_1

    .line 80
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    new-instance p3, Lkotlin/Pair;

    .line 84
    .line 85
    const-string v2, "invitationCode"

    .line 86
    .line 87
    invoke-direct {p3, v2, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-static {p3}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 91
    .line 92
    .line 93
    move-result-object p2

    .line 94
    sget-object p3, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 95
    .line 96
    new-instance v2, Ltb/c$a;

    .line 97
    .line 98
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 99
    .line 100
    .line 101
    iput-object p0, v0, LFb/i;->a:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object p1, v0, LFb/i;->b:Ljava/lang/String;

    .line 104
    .line 105
    move-object v6, p2

    .line 106
    check-cast v6, Ljava/util/Map;

    .line 107
    .line 108
    iput-object v6, v0, LFb/i;->c:Ljava/util/Map;

    .line 109
    .line 110
    iput-object p3, v0, LFb/i;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 111
    .line 112
    iput v5, v0, LFb/i;->g:I

    .line 113
    .line 114
    const-string v5, "rejectInvitation"

    .line 115
    .line 116
    invoke-static {v2, v5, v3, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    if-ne v2, v1, :cond_4

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_4
    :goto_1
    check-cast v2, Ltb/c$a;

    .line 124
    .line 125
    sget-object v5, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 126
    .line 127
    invoke-virtual {v2, v5}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v2, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    const-string p1, "Content-Type"

    .line 134
    .line 135
    const-string v5, "application/json"

    .line 136
    .line 137
    invoke-virtual {v2, p1, v5}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    .line 142
    .line 143
    invoke-static {p2}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p0

    .line 147
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 148
    .line 149
    const-string p2, "getBytes(...)"

    .line 150
    .line 151
    invoke-static {p0, p1, p2, v2}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    iput-object p3, v0, LFb/i;->a:Ljava/lang/Object;

    .line 156
    .line 157
    iput-object v3, v0, LFb/i;->b:Ljava/lang/String;

    .line 158
    .line 159
    iput-object v3, v0, LFb/i;->c:Ljava/util/Map;

    .line 160
    .line 161
    iput-object v3, v0, LFb/i;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 162
    .line 163
    iput v4, v0, LFb/i;->g:I

    .line 164
    .line 165
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    if-ne p0, v1, :cond_5

    .line 170
    .line 171
    :goto_2
    return-object v1

    .line 172
    :cond_5
    move-object v7, p3

    .line 173
    move-object p3, p0

    .line 174
    move-object p0, v7

    .line 175
    :goto_3
    check-cast p3, Ltb/f;

    .line 176
    .line 177
    invoke-static {p3}, LH1/n;->i(Ltb/f;)V

    .line 178
    .line 179
    .line 180
    invoke-virtual {p0, p3}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;->toICloudBaseResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    return-object p0
.end method

.method public final j(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LFb/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LFb/j;

    .line 7
    .line 8
    iget v1, v0, LFb/j;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/j;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LFb/j;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/j;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/j;->e:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/j;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/j;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse$Companion;

    .line 57
    .line 58
    iget-object v1, v0, LFb/j;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v5, v1

    .line 66
    move-object v1, p1

    .line 67
    move-object p1, v5

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse$Companion;

    .line 73
    .line 74
    new-instance v1, Ltb/c$a;

    .line 75
    .line 76
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, v0, LFb/j;->a:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object p0, v0, LFb/j;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse$Companion;

    .line 82
    .line 83
    iput v4, v0, LFb/j;->e:I

    .line 84
    .line 85
    const-string v4, "childSecurityQuestions"

    .line 86
    .line 87
    invoke-static {v1, v4, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-ne v1, p2, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move-object v5, v1

    .line 95
    move-object v1, p0

    .line 96
    move-object p0, v5

    .line 97
    :goto_1
    check-cast p0, Ltb/c$a;

    .line 98
    .line 99
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 100
    .line 101
    invoke-virtual {p0, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 102
    .line 103
    .line 104
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    iput-object v1, v0, LFb/j;->a:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v2, v0, LFb/j;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse$Companion;

    .line 114
    .line 115
    iput v3, v0, LFb/j;->e:I

    .line 116
    .line 117
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-ne p0, p2, :cond_5

    .line 122
    .line 123
    :goto_2
    return-object p2

    .line 124
    :cond_5
    move-object p1, v1

    .line 125
    :goto_3
    check-cast p0, Ltb/f;

    .line 126
    .line 127
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse$Companion;->toSecurityQuestionsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/SecurityQuestionsResponse;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0
.end method

.method public final k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lgi/c;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p5, LFb/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, LFb/k;

    .line 7
    .line 8
    iget v1, v0, LFb/k;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/k;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, LFb/k;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/k;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p5, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/k;->g:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/k;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_5

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p1, v0, LFb/k;->d:Ljava/util/Map;

    .line 58
    .line 59
    move-object p4, p1

    .line 60
    check-cast p4, Ljava/util/Map;

    .line 61
    .line 62
    iget-object p3, v0, LFb/k;->c:Ljava/lang/String;

    .line 63
    .line 64
    iget-object p2, v0, LFb/k;->b:Ljava/lang/String;

    .line 65
    .line 66
    iget-object p1, v0, LFb/k;->a:Ljava/lang/Object;

    .line 67
    .line 68
    check-cast p1, Ljava/lang/String;

    .line 69
    .line 70
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    invoke-static {p0}, LG4/f;->b(Ljava/lang/Object;)Ltb/c$a;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    iput-object p1, v0, LFb/k;->a:Ljava/lang/Object;

    .line 79
    .line 80
    iput-object p2, v0, LFb/k;->b:Ljava/lang/String;

    .line 81
    .line 82
    iput-object p3, v0, LFb/k;->c:Ljava/lang/String;

    .line 83
    .line 84
    move-object v1, p4

    .line 85
    check-cast v1, Ljava/util/Map;

    .line 86
    .line 87
    iput-object v1, v0, LFb/k;->d:Ljava/util/Map;

    .line 88
    .line 89
    iput v4, v0, LFb/k;->g:I

    .line 90
    .line 91
    const-string v1, "getTermsAndConditions"

    .line 92
    .line 93
    invoke-static {p0, v1, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-ne p0, p5, :cond_4

    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_4
    :goto_1
    check-cast p0, Ltb/c$a;

    .line 101
    .line 102
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    const-string p1, "Content-Type"

    .line 106
    .line 107
    const-string v1, "application/json"

    .line 108
    .line 109
    invoke-virtual {p0, p1, v1}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 110
    .line 111
    .line 112
    const-string p1, "country"

    .line 113
    .line 114
    invoke-virtual {p0, p1, p2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    if-eqz p4, :cond_5

    .line 118
    .line 119
    invoke-interface {p4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    if-eqz p2, :cond_5

    .line 132
    .line 133
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object p2

    .line 137
    check-cast p2, Ljava/util/Map$Entry;

    .line 138
    .line 139
    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Ljava/lang/String;

    .line 144
    .line 145
    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    check-cast p2, Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {p0, v1, p2}, Ltb/c$a;->g(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_5
    if-nez p4, :cond_6

    .line 156
    .line 157
    if-eqz p3, :cond_6

    .line 158
    .line 159
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 160
    .line 161
    invoke-virtual {p0, p1}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 162
    .line 163
    .line 164
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 165
    .line 166
    invoke-virtual {p3, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    const-string p2, "getBytes(...)"

    .line 171
    .line 172
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, p1}, Ltb/c$a;->b([B)V

    .line 176
    .line 177
    .line 178
    goto :goto_3

    .line 179
    :cond_6
    sget-object p1, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 180
    .line 181
    invoke-virtual {p0, p1}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 182
    .line 183
    .line 184
    :goto_3
    sget-object p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse$Companion;

    .line 185
    .line 186
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 187
    .line 188
    .line 189
    move-result-object p0

    .line 190
    iput-object p1, v0, LFb/k;->a:Ljava/lang/Object;

    .line 191
    .line 192
    iput-object v2, v0, LFb/k;->b:Ljava/lang/String;

    .line 193
    .line 194
    iput-object v2, v0, LFb/k;->c:Ljava/lang/String;

    .line 195
    .line 196
    iput-object v2, v0, LFb/k;->d:Ljava/util/Map;

    .line 197
    .line 198
    iput v3, v0, LFb/k;->g:I

    .line 199
    .line 200
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object p0

    .line 204
    if-ne p0, p5, :cond_7

    .line 205
    .line 206
    :goto_4
    return-object p5

    .line 207
    :cond_7
    :goto_5
    check-cast p0, Ltb/f;

    .line 208
    .line 209
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse$Companion;->toTermsConditionsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudTermsConditionsResponse;

    .line 213
    .line 214
    .line 215
    move-result-object p0

    .line 216
    return-object p0
.end method

.method public final l(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LFb/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LFb/l;

    .line 7
    .line 8
    iget v1, v0, LFb/l;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/l;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LFb/l;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/l;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/l;->e:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/l;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/l;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 57
    .line 58
    iget-object v1, v0, LFb/l;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v5, v1

    .line 66
    move-object v1, p1

    .line 67
    move-object p1, v5

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 73
    .line 74
    new-instance v1, Ltb/c$a;

    .line 75
    .line 76
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, v0, LFb/l;->a:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object p0, v0, LFb/l;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 82
    .line 83
    iput v4, v0, LFb/l;->e:I

    .line 84
    .line 85
    const-string v4, "getFamilyMemberDetails"

    .line 86
    .line 87
    invoke-static {v1, v4, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-ne v1, p2, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move-object v5, v1

    .line 95
    move-object v1, p0

    .line 96
    move-object p0, v5

    .line 97
    :goto_1
    check-cast p0, Ltb/c$a;

    .line 98
    .line 99
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 100
    .line 101
    invoke-virtual {p0, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 102
    .line 103
    .line 104
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    iput-object v1, v0, LFb/l;->a:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v2, v0, LFb/l;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 114
    .line 115
    iput v3, v0, LFb/l;->e:I

    .line 116
    .line 117
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-ne p0, p2, :cond_5

    .line 122
    .line 123
    :goto_2
    return-object p2

    .line 124
    :cond_5
    move-object p1, v1

    .line 125
    :goto_3
    check-cast p0, Ltb/f;

    .line 126
    .line 127
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;->toFamilyMemberDetailsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0
.end method

.method public final m(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LFb/m;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LFb/m;

    .line 7
    .line 8
    iget v1, v0, LFb/m;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/m;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/m;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LFb/m;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/m;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/m;->f:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/m;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/m;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse$Companion;

    .line 57
    .line 58
    iget-object p2, v0, LFb/m;->b:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v1, v0, LFb/m;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object v5, p2

    .line 68
    move-object p2, p1

    .line 69
    move-object p1, v1

    .line 70
    :goto_1
    move-object v1, v5

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse$Companion;

    .line 76
    .line 77
    new-instance v1, Ltb/c$a;

    .line 78
    .line 79
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object p1, v0, LFb/m;->a:Ljava/lang/Object;

    .line 83
    .line 84
    iput-object p2, v0, LFb/m;->b:Ljava/lang/String;

    .line 85
    .line 86
    iput-object p0, v0, LFb/m;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse$Companion;

    .line 87
    .line 88
    iput v4, v0, LFb/m;->f:I

    .line 89
    .line 90
    const-string v4, "getParentalConsentTerms"

    .line 91
    .line 92
    invoke-static {v1, v4, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-ne v1, p3, :cond_4

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    move-object v5, p2

    .line 100
    move-object p2, p0

    .line 101
    move-object p0, v1

    .line 102
    goto :goto_1

    .line 103
    :goto_2
    check-cast p0, Ltb/c$a;

    .line 104
    .line 105
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 106
    .line 107
    invoke-virtual {p0, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string p1, "Content-Type"

    .line 114
    .line 115
    const-string v4, "application/json"

    .line 116
    .line 117
    invoke-virtual {p0, p1, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 121
    .line 122
    const-string v4, "getBytes(...)"

    .line 123
    .line 124
    invoke-static {v1, p1, v4, p0}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    iput-object p2, v0, LFb/m;->a:Ljava/lang/Object;

    .line 129
    .line 130
    iput-object v2, v0, LFb/m;->b:Ljava/lang/String;

    .line 131
    .line 132
    iput-object v2, v0, LFb/m;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse$Companion;

    .line 133
    .line 134
    iput v3, v0, LFb/m;->f:I

    .line 135
    .line 136
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-ne p0, p3, :cond_5

    .line 141
    .line 142
    :goto_3
    return-object p3

    .line 143
    :cond_5
    move-object p1, p2

    .line 144
    :goto_4
    check-cast p0, Ltb/f;

    .line 145
    .line 146
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse$Companion;->toParentConsentTermsConditionsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ParentConsentTermsConditionsResponse;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    return-object p0
.end method

.method public final n(Ljava/lang/String;JZLjava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p6, LFb/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p6

    .line 6
    check-cast v0, LFb/n;

    .line 7
    .line 8
    iget v1, v0, LFb/n;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/n;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/n;

    .line 21
    .line 22
    invoke-direct {v0, p0, p6}, LFb/n;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p6, v0, LFb/n;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LFb/n;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LFb/n;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse$Companion;

    .line 43
    .line 44
    invoke-static {p6}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LFb/n;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse$Companion;

    .line 58
    .line 59
    iget-object p1, v0, LFb/n;->c:Ljava/util/LinkedHashMap;

    .line 60
    .line 61
    iget-object p2, v0, LFb/n;->b:Ljava/lang/String;

    .line 62
    .line 63
    iget-object p3, v0, LFb/n;->a:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p3, LFb/v;

    .line 66
    .line 67
    invoke-static {p6}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object v6, p2

    .line 71
    move-object p2, p0

    .line 72
    move-object p0, p3

    .line 73
    move-object p3, p6

    .line 74
    move-object p6, p1

    .line 75
    move-object p1, v6

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    invoke-static {p6}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance p6, Ljava/util/LinkedHashMap;

    .line 81
    .line 82
    invoke-direct {p6}, Ljava/util/LinkedHashMap;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v2, "organizerDSID"

    .line 86
    .line 87
    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-interface {p6, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    invoke-static {p4}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object p2

    .line 98
    const-string p3, "hasSharableMusicSub"

    .line 99
    .line 100
    invoke-interface {p6, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    if-eqz p5, :cond_4

    .line 104
    .line 105
    const-string p2, "userAction"

    .line 106
    .line 107
    invoke-interface {p6, p2, p5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    :cond_4
    sget-object p2, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse$Companion;

    .line 111
    .line 112
    new-instance p3, Ltb/c$a;

    .line 113
    .line 114
    invoke-direct {p3}, Ltb/c$a;-><init>()V

    .line 115
    .line 116
    .line 117
    iput-object p0, v0, LFb/n;->a:Ljava/lang/Object;

    .line 118
    .line 119
    iput-object p1, v0, LFb/n;->b:Ljava/lang/String;

    .line 120
    .line 121
    iput-object p6, v0, LFb/n;->c:Ljava/util/LinkedHashMap;

    .line 122
    .line 123
    iput-object p2, v0, LFb/n;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse$Companion;

    .line 124
    .line 125
    iput v5, v0, LFb/n;->g:I

    .line 126
    .line 127
    const-string p4, "getiTunesAccountPaymentInfo"

    .line 128
    .line 129
    invoke-static {p3, p4, v3, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object p3

    .line 133
    if-ne p3, v1, :cond_5

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_5
    :goto_1
    check-cast p3, Ltb/c$a;

    .line 137
    .line 138
    sget-object p4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 139
    .line 140
    invoke-virtual {p3, p4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 141
    .line 142
    .line 143
    invoke-static {p3, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    const-string p1, "Content-Type"

    .line 147
    .line 148
    const-string p4, "application/json"

    .line 149
    .line 150
    invoke-virtual {p3, p1, p4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 154
    .line 155
    .line 156
    invoke-static {p6}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 161
    .line 162
    const-string p4, "getBytes(...)"

    .line 163
    .line 164
    invoke-static {p0, p1, p4, p3}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 165
    .line 166
    .line 167
    move-result-object p0

    .line 168
    iput-object p2, v0, LFb/n;->a:Ljava/lang/Object;

    .line 169
    .line 170
    iput-object v3, v0, LFb/n;->b:Ljava/lang/String;

    .line 171
    .line 172
    iput-object v3, v0, LFb/n;->c:Ljava/util/LinkedHashMap;

    .line 173
    .line 174
    iput-object v3, v0, LFb/n;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse$Companion;

    .line 175
    .line 176
    iput v4, v0, LFb/n;->g:I

    .line 177
    .line 178
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 179
    .line 180
    .line 181
    move-result-object p6

    .line 182
    if-ne p6, v1, :cond_6

    .line 183
    .line 184
    :goto_2
    return-object v1

    .line 185
    :cond_6
    move-object p0, p2

    .line 186
    :goto_3
    check-cast p6, Ltb/f;

    .line 187
    .line 188
    invoke-static {p6}, LH1/n;->i(Ltb/f;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p0, p6}, Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse$Companion;->toITunesAccountPaymentInfoResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ITunesAccountPaymentInfoResponse;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    return-object p0
.end method

.method public final o(Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p2, LFb/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, LFb/o;

    .line 7
    .line 8
    iget v1, v0, LFb/o;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/o;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, LFb/o;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/o;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/o;->e:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/o;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_3

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/o;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse$Companion;

    .line 57
    .line 58
    iget-object v1, v0, LFb/o;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v1, Ljava/lang/String;

    .line 61
    .line 62
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    move-object v5, v1

    .line 66
    move-object v1, p1

    .line 67
    move-object p1, v5

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse$Companion;

    .line 73
    .line 74
    new-instance v1, Ltb/c$a;

    .line 75
    .line 76
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 77
    .line 78
    .line 79
    iput-object p1, v0, LFb/o;->a:Ljava/lang/Object;

    .line 80
    .line 81
    iput-object p0, v0, LFb/o;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse$Companion;

    .line 82
    .line 83
    iput v4, v0, LFb/o;->e:I

    .line 84
    .line 85
    const-string v4, "leaveFamily"

    .line 86
    .line 87
    invoke-static {v1, v4, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    if-ne v1, p2, :cond_4

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_4
    move-object v5, v1

    .line 95
    move-object v1, p0

    .line 96
    move-object p0, v5

    .line 97
    :goto_1
    check-cast p0, Ltb/c$a;

    .line 98
    .line 99
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->GET:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 100
    .line 101
    invoke-virtual {p0, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 102
    .line 103
    .line 104
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Ltb/c$a;->a()Ltb/b;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    iput-object v1, v0, LFb/o;->a:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object v2, v0, LFb/o;->b:Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse$Companion;

    .line 114
    .line 115
    iput v3, v0, LFb/o;->e:I

    .line 116
    .line 117
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    if-ne p0, p2, :cond_5

    .line 122
    .line 123
    :goto_2
    return-object p2

    .line 124
    :cond_5
    move-object p1, v1

    .line 125
    :goto_3
    check-cast p0, Ltb/f;

    .line 126
    .line 127
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse$Companion;->toLeaveFamilyResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/LeaveFamilyResponse;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    return-object p0
.end method

.method public final q(JLgi/c;Ljava/lang/String;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LFb/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LFb/p;

    .line 7
    .line 8
    iget v1, v0, LFb/p;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/p;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/p;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LFb/p;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p3, v0, LFb/p;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LFb/p;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LFb/p;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 43
    .line 44
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LFb/p;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 58
    .line 59
    iget-object p1, v0, LFb/p;->c:Ljava/util/Map;

    .line 60
    .line 61
    check-cast p1, Ljava/util/Map;

    .line 62
    .line 63
    iget-object p4, v0, LFb/p;->b:Ljava/lang/String;

    .line 64
    .line 65
    iget-object p2, v0, LFb/p;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p2, LFb/v;

    .line 68
    .line 69
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object v6, p2

    .line 73
    move-object p2, p0

    .line 74
    move-object p0, v6

    .line 75
    goto :goto_1

    .line 76
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    const-string p2, "dsid"

    .line 84
    .line 85
    invoke-static {p2, p1}, LF9/d;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    sget-object p2, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 90
    .line 91
    new-instance p3, Ltb/c$a;

    .line 92
    .line 93
    invoke-direct {p3}, Ltb/c$a;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-object p0, v0, LFb/p;->a:Ljava/lang/Object;

    .line 97
    .line 98
    iput-object p4, v0, LFb/p;->b:Ljava/lang/String;

    .line 99
    .line 100
    move-object v2, p1

    .line 101
    check-cast v2, Ljava/util/Map;

    .line 102
    .line 103
    iput-object v2, v0, LFb/p;->c:Ljava/util/Map;

    .line 104
    .line 105
    iput-object p2, v0, LFb/p;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 106
    .line 107
    iput v5, v0, LFb/p;->g:I

    .line 108
    .line 109
    const-string v2, "removeFamilyMember"

    .line 110
    .line 111
    invoke-static {p3, v2, v3, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    if-ne p3, v1, :cond_4

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_4
    :goto_1
    check-cast p3, Ltb/c$a;

    .line 119
    .line 120
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 121
    .line 122
    invoke-virtual {p3, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 123
    .line 124
    .line 125
    invoke-static {p3, p4}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    const-string p4, "Content-Type"

    .line 129
    .line 130
    const-string v2, "application/json"

    .line 131
    .line 132
    invoke-virtual {p3, p4, v2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    invoke-static {p1}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 143
    .line 144
    const-string p4, "getBytes(...)"

    .line 145
    .line 146
    invoke-static {p0, p1, p4, p3}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    iput-object p2, v0, LFb/p;->a:Ljava/lang/Object;

    .line 151
    .line 152
    iput-object v3, v0, LFb/p;->b:Ljava/lang/String;

    .line 153
    .line 154
    iput-object v3, v0, LFb/p;->c:Ljava/util/Map;

    .line 155
    .line 156
    iput-object v3, v0, LFb/p;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 157
    .line 158
    iput v4, v0, LFb/p;->g:I

    .line 159
    .line 160
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 161
    .line 162
    .line 163
    move-result-object p3

    .line 164
    if-ne p3, v1, :cond_5

    .line 165
    .line 166
    :goto_2
    return-object v1

    .line 167
    :cond_5
    move-object p0, p2

    .line 168
    :goto_3
    check-cast p3, Ltb/f;

    .line 169
    .line 170
    invoke-static {p3}, LH1/n;->i(Ltb/f;)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p0, p3}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;->toFamilyMemberDetailsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 174
    .line 175
    .line 176
    move-result-object p0

    .line 177
    return-object p0
.end method

.method public final r(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p7, LFb/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p7

    .line 6
    check-cast v0, LFb/q;

    .line 7
    .line 8
    iget v1, v0, LFb/q;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/q;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/q;

    .line 21
    .line 22
    invoke-direct {v0, p0, p7}, LFb/q;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p7, v0, LFb/q;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LFb/q;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LFb/q;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 43
    .line 44
    invoke-static {p7}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LFb/q;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 58
    .line 59
    iget-object p1, v0, LFb/q;->c:Ljava/util/LinkedHashMap;

    .line 60
    .line 61
    iget-object p2, v0, LFb/q;->b:Ljava/lang/String;

    .line 62
    .line 63
    iget-object p3, v0, LFb/q;->a:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p3, LFb/v;

    .line 66
    .line 67
    invoke-static {p7}, Lai/r;->b(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    move-object v6, p2

    .line 71
    move-object p2, p0

    .line 72
    move-object p0, p3

    .line 73
    move-object p3, p7

    .line 74
    move-object p7, p1

    .line 75
    move-object p1, v6

    .line 76
    goto :goto_2

    .line 77
    :cond_3
    invoke-static {p7}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    new-instance p7, Ljava/util/LinkedHashMap;

    .line 81
    .line 82
    invoke-direct {p7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 83
    .line 84
    .line 85
    const-string v2, "email"

    .line 86
    .line 87
    invoke-interface {p7, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    if-nez p5, :cond_4

    .line 91
    .line 92
    if-eqz p3, :cond_6

    .line 93
    .line 94
    const-string p2, "verificationToken"

    .line 95
    .line 96
    invoke-interface {p7, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_4
    if-eqz p6, :cond_5

    .line 101
    .line 102
    const-string p2, "membershipStatus"

    .line 103
    .line 104
    invoke-interface {p7, p2, p6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    :cond_5
    const-string p2, "isResend"

    .line 108
    .line 109
    const-string p3, "true"

    .line 110
    .line 111
    invoke-interface {p7, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    :cond_6
    :goto_1
    invoke-static {p4}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p2

    .line 118
    const-string p3, "hasAskToBuyEnabled"

    .line 119
    .line 120
    invoke-interface {p7, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    sget-object p2, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 124
    .line 125
    new-instance p3, Ltb/c$a;

    .line 126
    .line 127
    invoke-direct {p3}, Ltb/c$a;-><init>()V

    .line 128
    .line 129
    .line 130
    iput-object p0, v0, LFb/q;->a:Ljava/lang/Object;

    .line 131
    .line 132
    iput-object p1, v0, LFb/q;->b:Ljava/lang/String;

    .line 133
    .line 134
    iput-object p7, v0, LFb/q;->c:Ljava/util/LinkedHashMap;

    .line 135
    .line 136
    iput-object p2, v0, LFb/q;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 137
    .line 138
    iput v5, v0, LFb/q;->g:I

    .line 139
    .line 140
    const-string p4, "sendInvitation"

    .line 141
    .line 142
    invoke-static {p3, p4, v3, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p3

    .line 146
    if-ne p3, v1, :cond_7

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_7
    :goto_2
    check-cast p3, Ltb/c$a;

    .line 150
    .line 151
    sget-object p4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 152
    .line 153
    invoke-virtual {p3, p4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 154
    .line 155
    .line 156
    invoke-static {p3, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    const-string p1, "Content-Type"

    .line 160
    .line 161
    const-string p4, "application/json"

    .line 162
    .line 163
    invoke-virtual {p3, p1, p4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-static {p7}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 174
    .line 175
    const-string p4, "getBytes(...)"

    .line 176
    .line 177
    invoke-static {p0, p1, p4, p3}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 178
    .line 179
    .line 180
    move-result-object p0

    .line 181
    iput-object p2, v0, LFb/q;->a:Ljava/lang/Object;

    .line 182
    .line 183
    iput-object v3, v0, LFb/q;->b:Ljava/lang/String;

    .line 184
    .line 185
    iput-object v3, v0, LFb/q;->c:Ljava/util/LinkedHashMap;

    .line 186
    .line 187
    iput-object v3, v0, LFb/q;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 188
    .line 189
    iput v4, v0, LFb/q;->g:I

    .line 190
    .line 191
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p7

    .line 195
    if-ne p7, v1, :cond_8

    .line 196
    .line 197
    :goto_3
    return-object v1

    .line 198
    :cond_8
    move-object p0, p2

    .line 199
    :goto_4
    check-cast p7, Ltb/f;

    .line 200
    .line 201
    invoke-static {p7}, LH1/n;->i(Ltb/f;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {p0, p7}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;->toFamilyMemberDetailsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    return-object p0
.end method

.method public final s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p5, LFb/r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, LFb/r;

    .line 7
    .line 8
    iget v1, v0, LFb/r;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/r;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/r;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, LFb/r;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, LFb/r;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LFb/r;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LFb/r;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 43
    .line 44
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LFb/r;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 58
    .line 59
    iget-object p1, v0, LFb/r;->c:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Ljava/util/Map;

    .line 62
    .line 63
    iget-object p2, v0, LFb/r;->b:Ljava/lang/String;

    .line 64
    .line 65
    iget-object p3, v0, LFb/r;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p3, LFb/v;

    .line 68
    .line 69
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object v6, p3

    .line 73
    move-object p3, p0

    .line 74
    move-object p0, v6

    .line 75
    move-object v6, p2

    .line 76
    move-object p2, p1

    .line 77
    move-object p1, v6

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance p5, Lkotlin/Pair;

    .line 83
    .line 84
    const-string v2, "tc-email"

    .line 85
    .line 86
    invoke-direct {p5, v2, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    new-instance p2, Lkotlin/Pair;

    .line 90
    .line 91
    const-string v2, "tos-versions"

    .line 92
    .line 93
    invoke-direct {p2, v2, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    new-instance p3, Lkotlin/Pair;

    .line 97
    .line 98
    const-string v2, "organizer-storefront"

    .line 99
    .line 100
    invoke-direct {p3, v2, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    filled-new-array {p5, p2, p3}, [Lkotlin/Pair;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    invoke-static {p2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 108
    .line 109
    .line 110
    move-result-object p2

    .line 111
    sget-object p3, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 112
    .line 113
    new-instance p4, Ltb/c$a;

    .line 114
    .line 115
    invoke-direct {p4}, Ltb/c$a;-><init>()V

    .line 116
    .line 117
    .line 118
    iput-object p0, v0, LFb/r;->a:Ljava/lang/Object;

    .line 119
    .line 120
    iput-object p1, v0, LFb/r;->b:Ljava/lang/String;

    .line 121
    .line 122
    iput-object p2, v0, LFb/r;->c:Ljava/lang/Object;

    .line 123
    .line 124
    iput-object p3, v0, LFb/r;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 125
    .line 126
    iput v5, v0, LFb/r;->g:I

    .line 127
    .line 128
    const-string p5, "sendTOS"

    .line 129
    .line 130
    invoke-static {p4, p5, v3, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p5

    .line 134
    if-ne p5, v1, :cond_4

    .line 135
    .line 136
    goto :goto_2

    .line 137
    :cond_4
    :goto_1
    check-cast p5, Ltb/c$a;

    .line 138
    .line 139
    sget-object p4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 140
    .line 141
    invoke-virtual {p5, p4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 142
    .line 143
    .line 144
    invoke-static {p5, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    const-string p1, "Content-Type"

    .line 148
    .line 149
    const-string p4, "application/json"

    .line 150
    .line 151
    invoke-virtual {p5, p1, p4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 155
    .line 156
    .line 157
    invoke-static {p2}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 162
    .line 163
    const-string p2, "getBytes(...)"

    .line 164
    .line 165
    invoke-static {p0, p1, p2, p5}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    iput-object p3, v0, LFb/r;->a:Ljava/lang/Object;

    .line 170
    .line 171
    iput-object v3, v0, LFb/r;->b:Ljava/lang/String;

    .line 172
    .line 173
    iput-object v3, v0, LFb/r;->c:Ljava/lang/Object;

    .line 174
    .line 175
    iput-object v3, v0, LFb/r;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;

    .line 176
    .line 177
    iput v4, v0, LFb/r;->g:I

    .line 178
    .line 179
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p5

    .line 183
    if-ne p5, v1, :cond_5

    .line 184
    .line 185
    :goto_2
    return-object v1

    .line 186
    :cond_5
    move-object p0, p3

    .line 187
    :goto_3
    check-cast p5, Ltb/f;

    .line 188
    .line 189
    invoke-static {p5}, LH1/n;->i(Ltb/f;)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p0, p5}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;->toICloudBaseResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;

    .line 193
    .line 194
    .line 195
    move-result-object p0

    .line 196
    return-object p0
.end method

.method public final t(Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p3, LFb/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, LFb/s;

    .line 7
    .line 8
    iget v1, v0, LFb/s;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/s;->f:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/s;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, LFb/s;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, LFb/s;->d:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, LFb/s;->f:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x2

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v4, :cond_2

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, LFb/s;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 43
    .line 44
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_4

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    iget-object p1, v0, LFb/s;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 57
    .line 58
    iget-object p2, v0, LFb/s;->b:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v1, v0, LFb/s;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Ljava/lang/String;

    .line 63
    .line 64
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    move-object v5, p2

    .line 68
    move-object p2, p1

    .line 69
    move-object p1, v1

    .line 70
    :goto_1
    move-object v1, v5

    .line 71
    goto :goto_2

    .line 72
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 76
    .line 77
    new-instance v1, Ltb/c$a;

    .line 78
    .line 79
    invoke-direct {v1}, Ltb/c$a;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object p1, v0, LFb/s;->a:Ljava/lang/Object;

    .line 83
    .line 84
    iput-object p2, v0, LFb/s;->b:Ljava/lang/String;

    .line 85
    .line 86
    iput-object p0, v0, LFb/s;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 87
    .line 88
    iput v4, v0, LFb/s;->f:I

    .line 89
    .line 90
    const-string v4, "updateFamilyMember"

    .line 91
    .line 92
    invoke-static {v1, v4, v2, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-ne v1, p3, :cond_4

    .line 97
    .line 98
    goto :goto_3

    .line 99
    :cond_4
    move-object v5, p2

    .line 100
    move-object p2, p0

    .line 101
    move-object p0, v1

    .line 102
    goto :goto_1

    .line 103
    :goto_2
    check-cast p0, Ltb/c$a;

    .line 104
    .line 105
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 106
    .line 107
    invoke-virtual {p0, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p0, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    const-string p1, "Content-Type"

    .line 114
    .line 115
    const-string v4, "application/json"

    .line 116
    .line 117
    invoke-virtual {p0, p1, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 121
    .line 122
    const-string v4, "getBytes(...)"

    .line 123
    .line 124
    invoke-static {v1, p1, v4, p0}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    iput-object p2, v0, LFb/s;->a:Ljava/lang/Object;

    .line 129
    .line 130
    iput-object v2, v0, LFb/s;->b:Ljava/lang/String;

    .line 131
    .line 132
    iput-object v2, v0, LFb/s;->c:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 133
    .line 134
    iput v3, v0, LFb/s;->f:I

    .line 135
    .line 136
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    if-ne p0, p3, :cond_5

    .line 141
    .line 142
    :goto_3
    return-object p3

    .line 143
    :cond_5
    move-object p1, p2

    .line 144
    :goto_4
    check-cast p0, Ltb/f;

    .line 145
    .line 146
    invoke-static {p0}, LH1/n;->i(Ltb/f;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;->toFamilyMemberDetailsResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    return-object p0
.end method

.method public final u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    instance-of v0, p4, LFb/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, LFb/t;

    .line 7
    .line 8
    iget v1, v0, LFb/t;->g:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LFb/t;->g:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LFb/t;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, LFb/t;-><init>(LFb/v;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p4, v0, LFb/t;->e:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, LFb/t;->g:I

    .line 30
    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v4, 0x2

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 35
    .line 36
    if-eq v2, v5, :cond_2

    .line 37
    .line 38
    if-ne v2, v4, :cond_1

    .line 39
    .line 40
    iget-object p0, v0, LFb/t;->a:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast p0, Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse$Companion;

    .line 43
    .line 44
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw p0

    .line 57
    :cond_2
    iget-object p0, v0, LFb/t;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse$Companion;

    .line 58
    .line 59
    iget-object p1, v0, LFb/t;->c:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast p1, Ljava/util/Map;

    .line 62
    .line 63
    iget-object p2, v0, LFb/t;->b:Ljava/lang/String;

    .line 64
    .line 65
    iget-object p3, v0, LFb/t;->a:Ljava/lang/Object;

    .line 66
    .line 67
    check-cast p3, LFb/v;

    .line 68
    .line 69
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    move-object v6, p3

    .line 73
    move-object p3, p0

    .line 74
    move-object p0, v6

    .line 75
    move-object v6, p2

    .line 76
    move-object p2, p1

    .line 77
    move-object p1, v6

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    new-instance p4, Lkotlin/Pair;

    .line 83
    .line 84
    const-string v2, "appleId"

    .line 85
    .line 86
    invoke-direct {p4, v2, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    new-instance p2, Lkotlin/Pair;

    .line 90
    .line 91
    const-string v2, "password"

    .line 92
    .line 93
    invoke-direct {p2, v2, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    filled-new-array {p4, p2}, [Lkotlin/Pair;

    .line 97
    .line 98
    .line 99
    move-result-object p2

    .line 100
    invoke-static {p2}, Lbi/H;->s([Lkotlin/Pair;)Ljava/util/Map;

    .line 101
    .line 102
    .line 103
    move-result-object p2

    .line 104
    sget-object p3, Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse$Companion;

    .line 105
    .line 106
    new-instance p4, Ltb/c$a;

    .line 107
    .line 108
    invoke-direct {p4}, Ltb/c$a;-><init>()V

    .line 109
    .line 110
    .line 111
    iput-object p0, v0, LFb/t;->a:Ljava/lang/Object;

    .line 112
    .line 113
    iput-object p1, v0, LFb/t;->b:Ljava/lang/String;

    .line 114
    .line 115
    iput-object p2, v0, LFb/t;->c:Ljava/lang/Object;

    .line 116
    .line 117
    iput-object p3, v0, LFb/t;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse$Companion;

    .line 118
    .line 119
    iput v5, v0, LFb/t;->g:I

    .line 120
    .line 121
    const-string v2, "validateAppleID"

    .line 122
    .line 123
    invoke-static {p4, v2, v3, v0}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 124
    .line 125
    .line 126
    move-result-object p4

    .line 127
    if-ne p4, v1, :cond_4

    .line 128
    .line 129
    goto :goto_2

    .line 130
    :cond_4
    :goto_1
    check-cast p4, Ltb/c$a;

    .line 131
    .line 132
    sget-object v2, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 133
    .line 134
    invoke-virtual {p4, v2}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 135
    .line 136
    .line 137
    invoke-static {p4, p1}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    const-string p1, "Content-Type"

    .line 141
    .line 142
    const-string v2, "application/json"

    .line 143
    .line 144
    invoke-virtual {p4, p1, v2}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 148
    .line 149
    .line 150
    invoke-static {p2}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 155
    .line 156
    const-string p2, "getBytes(...)"

    .line 157
    .line 158
    invoke-static {p0, p1, p2, p4}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 159
    .line 160
    .line 161
    move-result-object p0

    .line 162
    iput-object p3, v0, LFb/t;->a:Ljava/lang/Object;

    .line 163
    .line 164
    iput-object v3, v0, LFb/t;->b:Ljava/lang/String;

    .line 165
    .line 166
    iput-object v3, v0, LFb/t;->c:Ljava/lang/Object;

    .line 167
    .line 168
    iput-object v3, v0, LFb/t;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse$Companion;

    .line 169
    .line 170
    iput v4, v0, LFb/t;->g:I

    .line 171
    .line 172
    invoke-static {p0, v0}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object p4

    .line 176
    if-ne p4, v1, :cond_5

    .line 177
    .line 178
    :goto_2
    return-object v1

    .line 179
    :cond_5
    move-object p0, p3

    .line 180
    :goto_3
    check-cast p4, Ltb/f;

    .line 181
    .line 182
    invoke-static {p4}, LH1/n;->i(Ltb/f;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, p4}, Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse$Companion;->toAppleIdValidityResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    return-object p0
.end method

.method public final v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-object/from16 v3, p4

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    move-object/from16 v5, p6

    .line 12
    .line 13
    move-object/from16 v6, p7

    .line 14
    .line 15
    move-object/from16 v7, p8

    .line 16
    .line 17
    move-object/from16 v8, p9

    .line 18
    .line 19
    instance-of v9, v8, LFb/u;

    .line 20
    .line 21
    if-eqz v9, :cond_0

    .line 22
    .line 23
    move-object v9, v8

    .line 24
    check-cast v9, LFb/u;

    .line 25
    .line 26
    iget v10, v9, LFb/u;->g:I

    .line 27
    .line 28
    const/high16 v11, -0x80000000

    .line 29
    .line 30
    and-int v12, v10, v11

    .line 31
    .line 32
    if-eqz v12, :cond_0

    .line 33
    .line 34
    sub-int/2addr v10, v11

    .line 35
    iput v10, v9, LFb/u;->g:I

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    new-instance v9, LFb/u;

    .line 39
    .line 40
    invoke-direct {v9, v0, v8}, LFb/u;-><init>(LFb/v;Lgi/c;)V

    .line 41
    .line 42
    .line 43
    :goto_0
    iget-object v8, v9, LFb/u;->e:Ljava/lang/Object;

    .line 44
    .line 45
    sget-object v10, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 46
    .line 47
    iget v11, v9, LFb/u;->g:I

    .line 48
    .line 49
    const/4 v12, 0x0

    .line 50
    const/4 v13, 0x2

    .line 51
    const/4 v14, 0x1

    .line 52
    if-eqz v11, :cond_3

    .line 53
    .line 54
    if-eq v11, v14, :cond_2

    .line 55
    .line 56
    if-ne v11, v13, :cond_1

    .line 57
    .line 58
    iget-object v0, v9, LFb/u;->a:Ljava/lang/Object;

    .line 59
    .line 60
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse$Companion;

    .line 61
    .line 62
    invoke-static {v8}, Lai/r;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_3

    .line 66
    .line 67
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 68
    .line 69
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 70
    .line 71
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw v0

    .line 75
    :cond_2
    iget-object v0, v9, LFb/u;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse$Companion;

    .line 76
    .line 77
    iget-object v1, v9, LFb/u;->c:Ljava/util/LinkedHashMap;

    .line 78
    .line 79
    iget-object v2, v9, LFb/u;->b:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v3, v9, LFb/u;->a:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v3, LFb/v;

    .line 84
    .line 85
    invoke-static {v8}, Lai/r;->b(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    move-object v15, v1

    .line 89
    move-object v1, v0

    .line 90
    move-object v0, v3

    .line 91
    move-object v3, v8

    .line 92
    move-object v8, v15

    .line 93
    goto :goto_1

    .line 94
    :cond_3
    invoke-static {v8}, Lai/r;->b(Ljava/lang/Object;)V

    .line 95
    .line 96
    .line 97
    new-instance v8, Ljava/util/LinkedHashMap;

    .line 98
    .line 99
    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    .line 100
    .line 101
    .line 102
    if-eqz v1, :cond_4

    .line 103
    .line 104
    const-string v11, "creditCardId"

    .line 105
    .line 106
    invoke-interface {v8, v11, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    :cond_4
    if-eqz v2, :cond_5

    .line 110
    .line 111
    const-string v1, "creditCardLastFourDigits"

    .line 112
    .line 113
    invoke-interface {v8, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    :cond_5
    if-eqz v3, :cond_6

    .line 117
    .line 118
    const-string v1, "securityCode"

    .line 119
    .line 120
    invoke-interface {v8, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    :cond_6
    if-eqz v4, :cond_7

    .line 124
    .line 125
    const-string v1, "billingType"

    .line 126
    .line 127
    invoke-interface {v8, v1, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    :cond_7
    if-eqz v5, :cond_8

    .line 131
    .line 132
    const-string v1, "verificationType"

    .line 133
    .line 134
    invoke-interface {v8, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    :cond_8
    if-eqz v6, :cond_9

    .line 138
    .line 139
    const-string v1, "smsSessionID"

    .line 140
    .line 141
    invoke-interface {v8, v1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    :cond_9
    if-eqz v7, :cond_a

    .line 145
    .line 146
    const-string v1, "liteSMSSessionID"

    .line 147
    .line 148
    invoke-interface {v8, v1, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    :cond_a
    sget-object v1, Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse$Companion;

    .line 152
    .line 153
    new-instance v2, Ltb/c$a;

    .line 154
    .line 155
    invoke-direct {v2}, Ltb/c$a;-><init>()V

    .line 156
    .line 157
    .line 158
    iput-object v0, v9, LFb/u;->a:Ljava/lang/Object;

    .line 159
    .line 160
    move-object/from16 v3, p1

    .line 161
    .line 162
    iput-object v3, v9, LFb/u;->b:Ljava/lang/String;

    .line 163
    .line 164
    iput-object v8, v9, LFb/u;->c:Ljava/util/LinkedHashMap;

    .line 165
    .line 166
    iput-object v1, v9, LFb/u;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse$Companion;

    .line 167
    .line 168
    iput v14, v9, LFb/u;->g:I

    .line 169
    .line 170
    const-string v4, "verifyCVV"

    .line 171
    .line 172
    invoke-static {v2, v4, v12, v9}, Lvb/e;->a(Ltb/c$a;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v2

    .line 176
    if-ne v2, v10, :cond_b

    .line 177
    .line 178
    goto :goto_2

    .line 179
    :cond_b
    move-object v15, v3

    .line 180
    move-object v3, v2

    .line 181
    move-object v2, v15

    .line 182
    :goto_1
    check-cast v3, Ltb/c$a;

    .line 183
    .line 184
    sget-object v4, Lcom/apple/android/music/storeapi/modelprivate/Request$Method;->POST:Lcom/apple/android/music/storeapi/modelprivate/Request$Method;

    .line 185
    .line 186
    invoke-virtual {v3, v4}, Ltb/c$a;->e(Lcom/apple/android/music/storeapi/modelprivate/Request$Method;)V

    .line 187
    .line 188
    .line 189
    invoke-static {v3, v2}, Lvb/e;->d(Ltb/c$a;Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    const-string v2, "Content-Type"

    .line 193
    .line 194
    const-string v4, "application/json"

    .line 195
    .line 196
    invoke-virtual {v3, v2, v4}, Ltb/c$a;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    invoke-static {v8}, LFb/v;->p(Ljava/util/Map;)Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    sget-object v2, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 207
    .line 208
    const-string v4, "getBytes(...)"

    .line 209
    .line 210
    invoke-static {v0, v2, v4, v3}, LG4/c;->d(Ljava/lang/String;Ljava/nio/charset/Charset;Ljava/lang/String;Ltb/c$a;)Ltb/b;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    iput-object v1, v9, LFb/u;->a:Ljava/lang/Object;

    .line 215
    .line 216
    iput-object v12, v9, LFb/u;->b:Ljava/lang/String;

    .line 217
    .line 218
    iput-object v12, v9, LFb/u;->c:Ljava/util/LinkedHashMap;

    .line 219
    .line 220
    iput-object v12, v9, LFb/u;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse$Companion;

    .line 221
    .line 222
    iput v13, v9, LFb/u;->g:I

    .line 223
    .line 224
    invoke-static {v0, v9}, Ltb/c;->a(Ltb/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v8

    .line 228
    if-ne v8, v10, :cond_c

    .line 229
    .line 230
    :goto_2
    return-object v10

    .line 231
    :cond_c
    move-object v0, v1

    .line 232
    :goto_3
    check-cast v8, Ltb/f;

    .line 233
    .line 234
    invoke-static {v8}, LH1/n;->i(Ltb/f;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v0, v8}, Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse$Companion;->toVerifyCVVResponse(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/VerifyCVVResponse;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    return-object v0
.end method
