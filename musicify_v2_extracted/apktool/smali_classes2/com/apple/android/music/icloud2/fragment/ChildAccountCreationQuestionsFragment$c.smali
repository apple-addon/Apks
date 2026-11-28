.class public final Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$c;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$c;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$FlowScaffold"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto/16 :goto_6

    .line 34
    .line 35
    :cond_1
    :goto_0
    const p1, 0x7f140171

    .line 36
    .line 37
    .line 38
    invoke-static {v4, p1}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const/4 p2, 0x0

    .line 43
    const/4 p3, 0x0

    .line 44
    invoke-static {p3, p2, p1, v4}, La9/u;->a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 45
    .line 46
    .line 47
    :goto_1
    const/4 p1, 0x3

    .line 48
    if-ge p3, p1, :cond_d

    .line 49
    .line 50
    sget p1, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;->f:I

    .line 51
    .line 52
    iget-object p1, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$c;->b:Lz0/t0;

    .line 53
    .line 54
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 59
    .line 60
    iget-object v0, v0, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->a:Ljava/util/List;

    .line 61
    .line 62
    invoke-static {p3, v0}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Ljava/util/List;

    .line 67
    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    sget-object v0, Lbi/x;->a:Lbi/x;

    .line 71
    .line 72
    :cond_2
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    check-cast v1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 77
    .line 78
    iget-object v1, v1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->b:Ljava/util/List;

    .line 79
    .line 80
    invoke-static {p3, v1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    check-cast v1, Ljava/lang/Integer;

    .line 85
    .line 86
    move-object v2, v0

    .line 87
    check-cast v2, Ljava/lang/Iterable;

    .line 88
    .line 89
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 90
    .line 91
    .line 92
    move-result-object v2

    .line 93
    :cond_3
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    if-eqz v3, :cond_5

    .line 98
    .line 99
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3

    .line 103
    move-object v5, v3

    .line 104
    check-cast v5, Lcom/apple/android/music/storeapi/model/responses/icloud/Question;

    .line 105
    .line 106
    invoke-virtual {v5}, Lcom/apple/android/music/storeapi/model/responses/icloud/Question;->getId()I

    .line 107
    .line 108
    .line 109
    move-result v5

    .line 110
    if-nez v1, :cond_4

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    if-ne v5, v6, :cond_3

    .line 118
    .line 119
    goto :goto_3

    .line 120
    :cond_5
    move-object v3, p2

    .line 121
    :goto_3
    check-cast v3, Lcom/apple/android/music/storeapi/model/responses/icloud/Question;

    .line 122
    .line 123
    if-eqz v3, :cond_6

    .line 124
    .line 125
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/icloud/Question;->getValue()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    goto :goto_4

    .line 130
    :cond_6
    move-object v1, p2

    .line 131
    :goto_4
    invoke-interface {p1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    check-cast p1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;

    .line 136
    .line 137
    iget-object p1, p1, Lcom/apple/android/music/icloud2/model/ChildAccountQuestionsViewModel$b;->c:Ljava/util/List;

    .line 138
    .line 139
    invoke-static {p3, p1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    check-cast p1, Ljava/lang/String;

    .line 144
    .line 145
    if-nez p1, :cond_7

    .line 146
    .line 147
    const-string p1, ""

    .line 148
    .line 149
    :cond_7
    const v2, -0x12cf0f22

    .line 150
    .line 151
    .line 152
    invoke-interface {v4, v2}, Lz0/n;->P(I)V

    .line 153
    .line 154
    .line 155
    iget-object v2, p0, Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment$c;->a:Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;

    .line 156
    .line 157
    invoke-interface {v4, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v3

    .line 161
    invoke-interface {v4, p3}, Lz0/n;->e(I)Z

    .line 162
    .line 163
    .line 164
    move-result v5

    .line 165
    or-int/2addr v3, v5

    .line 166
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    sget-object v6, Lz0/n$a;->a:Lz0/n$a$a;

    .line 171
    .line 172
    if-nez v3, :cond_8

    .line 173
    .line 174
    if-ne v5, v6, :cond_9

    .line 175
    .line 176
    :cond_8
    new-instance v5, Lb9/t;

    .line 177
    .line 178
    invoke-direct {v5, v2, p3}, Lb9/t;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;I)V

    .line 179
    .line 180
    .line 181
    invoke-interface {v4, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    :cond_9
    check-cast v5, Loi/l;

    .line 185
    .line 186
    invoke-interface {v4}, Lz0/n;->J()V

    .line 187
    .line 188
    .line 189
    const v3, -0x13f0de3c

    .line 190
    .line 191
    .line 192
    invoke-interface {v4, v3}, Lz0/n;->P(I)V

    .line 193
    .line 194
    .line 195
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 196
    .line 197
    .line 198
    move-result v3

    .line 199
    if-eqz v3, :cond_a

    .line 200
    .line 201
    move-object v3, p2

    .line 202
    goto :goto_5

    .line 203
    :cond_a
    const v3, -0x12ceec5e

    .line 204
    .line 205
    .line 206
    invoke-interface {v4, v3}, Lz0/n;->P(I)V

    .line 207
    .line 208
    .line 209
    invoke-interface {v4, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v3

    .line 213
    invoke-interface {v4, p3}, Lz0/n;->e(I)Z

    .line 214
    .line 215
    .line 216
    move-result v7

    .line 217
    or-int/2addr v3, v7

    .line 218
    invoke-interface {v4, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result v7

    .line 222
    or-int/2addr v3, v7

    .line 223
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v7

    .line 227
    if-nez v3, :cond_b

    .line 228
    .line 229
    if-ne v7, v6, :cond_c

    .line 230
    .line 231
    :cond_b
    new-instance v7, Lb9/u;

    .line 232
    .line 233
    invoke-direct {v7, v2, p3, v0}, Lb9/u;-><init>(Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationQuestionsFragment;ILjava/util/List;)V

    .line 234
    .line 235
    .line 236
    invoke-interface {v4, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    :cond_c
    check-cast v7, Loi/a;

    .line 240
    .line 241
    invoke-interface {v4}, Lz0/n;->J()V

    .line 242
    .line 243
    .line 244
    move-object v3, v7

    .line 245
    :goto_5
    invoke-interface {v4}, Lz0/n;->J()V

    .line 246
    .line 247
    .line 248
    move-object v2, v5

    .line 249
    const/4 v5, 0x0

    .line 250
    move-object v0, v1

    .line 251
    move-object v1, p1

    .line 252
    invoke-static/range {v0 .. v5}, Lb9/w;->a(Ljava/lang/String;Ljava/lang/String;Loi/l;Loi/a;Lz0/n;I)V

    .line 253
    .line 254
    .line 255
    add-int/lit8 p3, p3, 0x1

    .line 256
    .line 257
    goto/16 :goto_1

    .line 258
    .line 259
    :cond_d
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 260
    .line 261
    return-object p0
.end method
