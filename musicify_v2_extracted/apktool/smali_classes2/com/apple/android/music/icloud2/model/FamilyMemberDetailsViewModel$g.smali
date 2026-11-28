.class public final Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->performAction(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$e;
    }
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
    c = "com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$performAction$2"
    f = "FamilyMemberDetailsViewModel.kt"
    l = {
        0x1df,
        0x1e4,
        0x1ec,
        0x1fa
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public final synthetic b:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

.field public final synthetic c:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

.field public final synthetic d:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;",
            "Lcom/apple/android/music/common/viewmodel/FamilyViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->b:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->c:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->d:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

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
    new-instance p1, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->c:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->d:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->b:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 4
    .line 5
    iget v2, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->a:I

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->c:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 8
    .line 9
    const/4 v4, 0x4

    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x2

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x1

    .line 14
    const/4 v9, 0x0

    .line 15
    if-eqz v2, :cond_2

    .line 16
    .line 17
    if-eq v2, v8, :cond_0

    .line 18
    .line 19
    if-eq v2, v6, :cond_0

    .line 20
    .line 21
    if-eq v2, v5, :cond_0

    .line 22
    .line 23
    if-ne v2, v4, :cond_1

    .line 24
    .line 25
    :cond_0
    :try_start_0
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    goto/16 :goto_5

    .line 29
    .line 30
    :catchall_0
    move-exception v0

    .line 31
    goto/16 :goto_6

    .line 32
    .line 33
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 34
    .line 35
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 36
    .line 37
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0

    .line 41
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :try_start_1
    iget-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->b:Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 45
    .line 46
    sget-object v10, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$e;->a:[I

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    aget v2, v10, v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 53
    .line 54
    iget-object v10, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->d:Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 55
    .line 56
    if-eq v2, v8, :cond_d

    .line 57
    .line 58
    if-eq v2, v6, :cond_c

    .line 59
    .line 60
    if-eq v2, v5, :cond_c

    .line 61
    .line 62
    if-eq v2, v4, :cond_8

    .line 63
    .line 64
    const/4 v5, 0x5

    .line 65
    if-ne v2, v5, :cond_7

    .line 66
    .line 67
    :try_start_2
    invoke-static {v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$getInvitation$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    if-eqz v2, :cond_3

    .line 72
    .line 73
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->getEmail()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v5

    .line 77
    move-object v11, v5

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    move-object v11, v9

    .line 80
    :goto_0
    if-nez v11, :cond_5

    .line 81
    .line 82
    invoke-static {}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 86
    .line 87
    invoke-static {v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)LQj/j0;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    :cond_4
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    move-object v3, v2

    .line 96
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 97
    .line 98
    invoke-static {v3, v9, v7, v8}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 99
    .line 100
    .line 101
    move-result-object v3

    .line 102
    invoke-interface {v1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_4

    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_5
    :try_start_3
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->getMembershipStatus()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    if-eqz v2, :cond_6

    .line 114
    .line 115
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    move-object v14, v2

    .line 120
    goto :goto_1

    .line 121
    :cond_6
    move-object v14, v9

    .line 122
    :goto_1
    const/4 v13, 0x0

    .line 123
    const/4 v15, 0x0

    .line 124
    const/16 v16, 0x14

    .line 125
    .line 126
    const/16 v17, 0x0

    .line 127
    .line 128
    const/4 v12, 0x1

    .line 129
    invoke-static/range {v10 .. v17}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->sendInvitation$default(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;ILjava/lang/Object;)LQj/g;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    new-instance v5, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$d;

    .line 134
    .line 135
    invoke-direct {v5, v3, v10}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$d;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 136
    .line 137
    .line 138
    iput v4, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->a:I

    .line 139
    .line 140
    invoke-interface {v2, v5, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    if-ne v0, v1, :cond_11

    .line 145
    .line 146
    goto/16 :goto_4

    .line 147
    .line 148
    :cond_7
    new-instance v0, Lai/n;

    .line 149
    .line 150
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 151
    .line 152
    .line 153
    throw v0

    .line 154
    :cond_8
    invoke-static {v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$getInvitation$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    if-eqz v2, :cond_9

    .line 159
    .line 160
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->getEmail()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    goto :goto_2

    .line 165
    :cond_9
    move-object v2, v9

    .line 166
    :goto_2
    if-nez v2, :cond_b

    .line 167
    .line 168
    invoke-static {}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 172
    .line 173
    invoke-static {v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)LQj/j0;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    :cond_a
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v2

    .line 181
    move-object v3, v2

    .line 182
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 183
    .line 184
    invoke-static {v3, v9, v7, v8}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 185
    .line 186
    .line 187
    move-result-object v3

    .line 188
    invoke-interface {v1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 189
    .line 190
    .line 191
    move-result v2

    .line 192
    if-eqz v2, :cond_a

    .line 193
    .line 194
    return-object v0

    .line 195
    :cond_b
    :try_start_4
    invoke-virtual {v10, v2}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->cancelFamilyInvitation(Ljava/lang/String;)LQj/g;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    new-instance v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$c;

    .line 200
    .line 201
    invoke-direct {v4, v3, v10}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$c;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 202
    .line 203
    .line 204
    iput v5, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->a:I

    .line 205
    .line 206
    invoke-interface {v2, v4, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    if-ne v0, v1, :cond_11

    .line 211
    .line 212
    goto :goto_4

    .line 213
    :cond_c
    invoke-virtual {v10}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->leaveFamily()LQj/g;

    .line 214
    .line 215
    .line 216
    move-result-object v2

    .line 217
    new-instance v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$b;

    .line 218
    .line 219
    invoke-direct {v4, v3, v10}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$b;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 220
    .line 221
    .line 222
    iput v6, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->a:I

    .line 223
    .line 224
    invoke-interface {v2, v4, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0

    .line 228
    if-ne v0, v1, :cond_11

    .line 229
    .line 230
    goto :goto_4

    .line 231
    :cond_d
    invoke-static {v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$getMember$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    if-eqz v2, :cond_e

    .line 236
    .line 237
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->getDsid()J

    .line 238
    .line 239
    .line 240
    move-result-wide v4

    .line 241
    new-instance v2, Ljava/lang/Long;

    .line 242
    .line 243
    invoke-direct {v2, v4, v5}, Ljava/lang/Long;-><init>(J)V

    .line 244
    .line 245
    .line 246
    goto :goto_3

    .line 247
    :cond_e
    move-object v2, v9

    .line 248
    :goto_3
    if-nez v2, :cond_10

    .line 249
    .line 250
    invoke-static {}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 254
    .line 255
    invoke-static {v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)LQj/j0;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    :cond_f
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    move-object v3, v2

    .line 264
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 265
    .line 266
    invoke-static {v3, v9, v7, v8}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 267
    .line 268
    .line 269
    move-result-object v3

    .line 270
    invoke-interface {v1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    if-eqz v2, :cond_f

    .line 275
    .line 276
    return-object v0

    .line 277
    :cond_10
    :try_start_5
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 278
    .line 279
    .line 280
    move-result-wide v4

    .line 281
    invoke-virtual {v10, v4, v5}, Lcom/apple/android/music/common/viewmodel/FamilyViewModel;->removeMemberFromFamily(J)LQj/g;

    .line 282
    .line 283
    .line 284
    move-result-object v2

    .line 285
    new-instance v4, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$a;

    .line 286
    .line 287
    invoke-direct {v4, v3, v10}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g$a;-><init>(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 288
    .line 289
    .line 290
    iput v8, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$g;->a:I

    .line 291
    .line 292
    invoke-interface {v2, v4, v0}, LQj/g;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 296
    if-ne v0, v1, :cond_11

    .line 297
    .line 298
    :goto_4
    return-object v1

    .line 299
    :cond_11
    :goto_5
    invoke-static {v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)LQj/j0;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    :cond_12
    invoke-interface {v0}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    move-object v2, v1

    .line 308
    check-cast v2, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 309
    .line 310
    invoke-static {v2, v9, v7, v8}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 311
    .line 312
    .line 313
    move-result-object v2

    .line 314
    invoke-interface {v0, v1, v2}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    if-eqz v1, :cond_12

    .line 319
    .line 320
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 321
    .line 322
    return-object v0

    .line 323
    :goto_6
    invoke-static {v3}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->access$get_state$p(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;)LQj/j0;

    .line 324
    .line 325
    .line 326
    move-result-object v1

    .line 327
    :goto_7
    invoke-interface {v1}, LQj/j0;->getValue()Ljava/lang/Object;

    .line 328
    .line 329
    .line 330
    move-result-object v2

    .line 331
    move-object v3, v2

    .line 332
    check-cast v3, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 333
    .line 334
    invoke-static {v3, v9, v7, v8}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;Ljava/util/List;ZI)Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    invoke-interface {v1, v2, v3}, LQj/j0;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v2

    .line 342
    if-nez v2, :cond_13

    .line 343
    .line 344
    goto :goto_7

    .line 345
    :cond_13
    throw v0
.end method
