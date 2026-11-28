.class public final Lcom/apple/android/music/social/lightidentity/a$a;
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
    c = "com.apple.android.music.social.lightidentity.JoinSocialSessionFragment$onCreateView$2"
    f = "JoinSocialSessionFragment.kt"
    l = {
        0x92,
        0x99,
        0x9a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/social/lightidentity/a;

.field public b:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

.field public c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

.field public d:I

.field public e:I

.field public final synthetic f:Lcom/apple/android/music/social/lightidentity/a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/lightidentity/a;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/lightidentity/a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/lightidentity/a$a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/lightidentity/a$a;->f:Lcom/apple/android/music/social/lightidentity/a;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 0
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
    new-instance p1, Lcom/apple/android/music/social/lightidentity/a$a;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/social/lightidentity/a$a;->f:Lcom/apple/android/music/social/lightidentity/a;

    .line 4
    .line 5
    invoke-direct {p1, p0, p2}, Lcom/apple/android/music/social/lightidentity/a$a;-><init>(Lcom/apple/android/music/social/lightidentity/a;Lkotlin/coroutines/Continuation;)V

    .line 6
    .line 7
    .line 8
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/social/lightidentity/a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/social/lightidentity/a$a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/lightidentity/a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    .line 1
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v2, p0, Lcom/apple/android/music/social/lightidentity/a$a;->e:I

    .line 4
    .line 5
    iget-object v3, p0, Lcom/apple/android/music/social/lightidentity/a$a;->f:Lcom/apple/android/music/social/lightidentity/a;

    .line 6
    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v7, 0x1

    .line 11
    if-eqz v2, :cond_3

    .line 12
    .line 13
    if-eq v2, v7, :cond_2

    .line 14
    .line 15
    if-eq v2, v5, :cond_1

    .line 16
    .line 17
    if-ne v2, v4, :cond_0

    .line 18
    .line 19
    iget v1, p0, Lcom/apple/android/music/social/lightidentity/a$a;->d:I

    .line 20
    .line 21
    iget-object v2, p0, Lcom/apple/android/music/social/lightidentity/a$a;->c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/apple/android/music/social/lightidentity/a$a;->b:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 24
    .line 25
    iget-object v0, p0, Lcom/apple/android/music/social/lightidentity/a$a;->a:Lcom/apple/android/music/social/lightidentity/a;

    .line 26
    .line 27
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    move-object v8, v0

    .line 31
    move-object/from16 v0, p1

    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_1
    iget v2, p0, Lcom/apple/android/music/social/lightidentity/a$a;->d:I

    .line 44
    .line 45
    iget-object v3, p0, Lcom/apple/android/music/social/lightidentity/a$a;->c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 46
    .line 47
    iget-object v5, p0, Lcom/apple/android/music/social/lightidentity/a$a;->b:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 48
    .line 49
    iget-object v8, p0, Lcom/apple/android/music/social/lightidentity/a$a;->a:Lcom/apple/android/music/social/lightidentity/a;

    .line 50
    .line 51
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 52
    .line 53
    .line 54
    move-object v9, v5

    .line 55
    move-object/from16 v5, p1

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    move-object/from16 v2, p1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_3
    invoke-static/range {p1 .. p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    iput v7, p0, Lcom/apple/android/music/social/lightidentity/a$a;->e:I

    .line 72
    .line 73
    invoke-virtual {v2, p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->checkSocialProfile(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    if-ne v2, v1, :cond_4

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_4
    :goto_0
    check-cast v2, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 81
    .line 82
    if-eqz v2, :cond_b

    .line 83
    .line 84
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 85
    .line 86
    .line 87
    move-result-object v8

    .line 88
    invoke-virtual {v8}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getHasAcceptedTerms()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 89
    .line 90
    .line 91
    move-result-object v8

    .line 92
    invoke-static {v2}, Lcom/apple/android/music/social/lightidentity/a;->g1(Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;)Z

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    invoke-virtual {v8, v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 100
    .line 101
    .line 102
    move-result-object v8

    .line 103
    if-eqz v8, :cond_5

    .line 104
    .line 105
    invoke-virtual {v3}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 106
    .line 107
    .line 108
    move-result-object v9

    .line 109
    invoke-virtual {v9}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getHasAcceptedTerms()Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 110
    .line 111
    .line 112
    move-result-object v9

    .line 113
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    if-eqz v9, :cond_5

    .line 118
    .line 119
    move v9, v7

    .line 120
    goto :goto_1

    .line 121
    :cond_5
    move v9, v6

    .line 122
    :goto_1
    iput-object v3, p0, Lcom/apple/android/music/social/lightidentity/a$a;->a:Lcom/apple/android/music/social/lightidentity/a;

    .line 123
    .line 124
    iput-object v2, p0, Lcom/apple/android/music/social/lightidentity/a$a;->b:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 125
    .line 126
    iput-object v8, p0, Lcom/apple/android/music/social/lightidentity/a$a;->c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 127
    .line 128
    iput v9, p0, Lcom/apple/android/music/social/lightidentity/a$a;->d:I

    .line 129
    .line 130
    iput v5, p0, Lcom/apple/android/music/social/lightidentity/a$a;->e:I

    .line 131
    .line 132
    invoke-static {p0}, Lja/T0;->f(Lgi/i;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    if-ne v5, v1, :cond_6

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_6
    move v14, v9

    .line 140
    move-object v9, v2

    .line 141
    move v2, v14

    .line 142
    move-object v14, v8

    .line 143
    move-object v8, v3

    .line 144
    move-object v3, v14

    .line 145
    :goto_2
    check-cast v5, Ljava/lang/Boolean;

    .line 146
    .line 147
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 148
    .line 149
    .line 150
    move-result v5

    .line 151
    if-nez v5, :cond_9

    .line 152
    .line 153
    iput-object v8, p0, Lcom/apple/android/music/social/lightidentity/a$a;->a:Lcom/apple/android/music/social/lightidentity/a;

    .line 154
    .line 155
    iput-object v9, p0, Lcom/apple/android/music/social/lightidentity/a$a;->b:Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;

    .line 156
    .line 157
    iput-object v3, p0, Lcom/apple/android/music/social/lightidentity/a$a;->c:Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 158
    .line 159
    iput v2, p0, Lcom/apple/android/music/social/lightidentity/a$a;->d:I

    .line 160
    .line 161
    iput v4, p0, Lcom/apple/android/music/social/lightidentity/a$a;->e:I

    .line 162
    .line 163
    invoke-static {p0}, Lja/T0;->g(Lgi/c;)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    if-ne v0, v1, :cond_7

    .line 168
    .line 169
    :goto_3
    return-object v1

    .line 170
    :cond_7
    move v1, v2

    .line 171
    move-object v2, v3

    .line 172
    move-object v3, v9

    .line 173
    :goto_4
    check-cast v0, Ljava/lang/Boolean;

    .line 174
    .line 175
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_8

    .line 180
    .line 181
    move-object v9, v3

    .line 182
    move-object v3, v2

    .line 183
    move v2, v1

    .line 184
    goto :goto_6

    .line 185
    :cond_8
    move-object v13, v2

    .line 186
    move-object v11, v3

    .line 187
    move v12, v6

    .line 188
    :goto_5
    move-object v9, v8

    .line 189
    goto :goto_7

    .line 190
    :cond_9
    :goto_6
    move v1, v2

    .line 191
    move-object v13, v3

    .line 192
    move v12, v7

    .line 193
    move-object v11, v9

    .line 194
    goto :goto_5

    .line 195
    :goto_7
    invoke-virtual {v9}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 196
    .line 197
    .line 198
    move-result-object v0

    .line 199
    if-eqz v0, :cond_b

    .line 200
    .line 201
    if-eqz v1, :cond_a

    .line 202
    .line 203
    move v10, v7

    .line 204
    goto :goto_8

    .line 205
    :cond_a
    move v10, v6

    .line 206
    :goto_8
    new-instance v8, Lbb/e;

    .line 207
    .line 208
    invoke-direct/range {v8 .. v13}, Lbb/e;-><init>(Lcom/apple/android/music/social/lightidentity/a;ZLcom/apple/android/music/mediaapi/models/PersonalSocialProfile;ZLcom/apple/android/music/mediaapi/models/SocialProfile;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v8}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 212
    .line 213
    .line 214
    :cond_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    .line 216
    return-object v0
.end method
