.class public final Lcom/apple/android/music/social/lightidentity/a$b;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/lightidentity/a;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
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
    c = "com.apple.android.music.social.lightidentity.JoinSocialSessionFragment$onCreateView$3$1"
    f = "JoinSocialSessionFragment.kt"
    l = {
        0xf1,
        0xf4
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/apple/android/music/social/lightidentity/a;

.field public final synthetic d:Lkotlin/jvm/internal/B;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/lightidentity/a;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/lightidentity/a;",
            "Lkotlin/jvm/internal/B;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/lightidentity/a$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/a$b;->c:Lcom/apple/android/music/social/lightidentity/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/social/lightidentity/a$b;->d:Lkotlin/jvm/internal/B;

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
    new-instance v0, Lcom/apple/android/music/social/lightidentity/a$b;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/social/lightidentity/a$b;->c:Lcom/apple/android/music/social/lightidentity/a;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/a$b;->d:Lkotlin/jvm/internal/B;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Lcom/apple/android/music/social/lightidentity/a$b;-><init>(Lcom/apple/android/music/social/lightidentity/a;Lkotlin/jvm/internal/B;Lkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lcom/apple/android/music/social/lightidentity/a$b;->b:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/lightidentity/a$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/lightidentity/a$b;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/lightidentity/a$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/social/lightidentity/a$b;->a:I

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/social/lightidentity/a$b;->d:Lkotlin/jvm/internal/B;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/social/lightidentity/a$b;->c:Lcom/apple/android/music/social/lightidentity/a;

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x0

    .line 11
    const/4 v6, 0x1

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    if-eq v1, v6, :cond_1

    .line 15
    .line 16
    if-ne v1, v4, :cond_0

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/a$b;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, LNj/G;

    .line 21
    .line 22
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    goto/16 :goto_3

    .line 26
    .line 27
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    .line 31
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/social/lightidentity/a$b;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, LNj/G;

    .line 38
    .line 39
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lcom/apple/android/music/social/lightidentity/a$b;->b:Ljava/lang/Object;

    .line 47
    .line 48
    move-object v1, p1

    .line 49
    check-cast v1, LNj/G;

    .line 50
    .line 51
    iput-object v1, p0, Lcom/apple/android/music/social/lightidentity/a$b;->b:Ljava/lang/Object;

    .line 52
    .line 53
    iput v6, p0, Lcom/apple/android/music/social/lightidentity/a$b;->a:I

    .line 54
    .line 55
    invoke-static {p0}, Lja/T0;->f(Lgi/i;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    if-ne p1, v0, :cond_3

    .line 60
    .line 61
    goto :goto_2

    .line 62
    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 63
    .line 64
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 65
    .line 66
    .line 67
    move-result p1

    .line 68
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 69
    .line 70
    .line 71
    move-result-object v7

    .line 72
    invoke-virtual {v7}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getHasAcceptedTerms()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 77
    .line 78
    .line 79
    if-eqz p1, :cond_7

    .line 80
    .line 81
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    invoke-virtual {p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getHasAcceptedTerms()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-nez p1, :cond_4

    .line 94
    .line 95
    goto :goto_1

    .line 96
    :cond_4
    iget-boolean p0, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 97
    .line 98
    if-eqz p0, :cond_5

    .line 99
    .line 100
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->createLiteProfile()V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_7

    .line 108
    .line 109
    :cond_5
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getUserName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    if-eqz v0, :cond_6

    .line 130
    .line 131
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object v5

    .line 135
    :cond_6
    invoke-virtual {p0, p1, v5}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V

    .line 136
    .line 137
    .line 138
    goto/16 :goto_7

    .line 139
    .line 140
    :cond_7
    :goto_1
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    iput-object v1, p0, Lcom/apple/android/music/social/lightidentity/a$b;->b:Ljava/lang/Object;

    .line 145
    .line 146
    iput v4, p0, Lcom/apple/android/music/social/lightidentity/a$b;->a:I

    .line 147
    .line 148
    invoke-virtual {p1, p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->checkSocialProfile(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    if-ne p1, v0, :cond_8

    .line 153
    .line 154
    :goto_2
    return-object v0

    .line 155
    :cond_8
    :goto_3
    check-cast p1, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 156
    .line 157
    if-eqz p1, :cond_e

    .line 158
    .line 159
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 160
    .line 161
    .line 162
    move-result-object p0

    .line 163
    if-eqz p0, :cond_9

    .line 164
    .line 165
    goto :goto_4

    .line 166
    :cond_9
    const/4 v6, 0x0

    .line 167
    :goto_4
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getHasAcceptedTerms()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-static {p1}, Lcom/apple/android/music/social/lightidentity/a;->g1(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;)Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 180
    .line 181
    .line 182
    invoke-static {v6}, Lja/T0;->l(Z)V

    .line 183
    .line 184
    .line 185
    iget-boolean v0, v2, Lkotlin/jvm/internal/B;->a:Z

    .line 186
    .line 187
    if-nez v0, :cond_d

    .line 188
    .line 189
    if-eqz v6, :cond_d

    .line 190
    .line 191
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getHasAcceptedTerms()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-nez v0, :cond_a

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_a
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    if-eqz p1, :cond_b

    .line 215
    .line 216
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getName()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    goto :goto_5

    .line 221
    :cond_b
    move-object p1, v5

    .line 222
    :goto_5
    if-eqz p0, :cond_c

    .line 223
    .line 224
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    :cond_c
    invoke-virtual {v0, p1, v5}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->proceedWithSession(Ljava/lang/String;Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    goto :goto_7

    .line 232
    :cond_d
    :goto_6
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 233
    .line 234
    .line 235
    move-result-object p0

    .line 236
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->createLiteProfile()V

    .line 237
    .line 238
    .line 239
    goto :goto_7

    .line 240
    :cond_e
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->createLiteProfile()V

    .line 245
    .line 246
    .line 247
    :goto_7
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 248
    .line 249
    return-object p0
.end method
