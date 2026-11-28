.class public final Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;
.super Lb9/Z;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$e;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0008\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;",
        "Lb9/Z;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;",
        "state",
        "",
        "finished",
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
.field public static final synthetic e:I


# instance fields
.field public final d:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lb9/Z;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$f;

    .line 5
    .line 6
    invoke-direct {v0, p0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$f;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lai/m;->NONE:Lai/m;

    .line 10
    .line 11
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$g;

    .line 12
    .line 13
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$g;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$f;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 21
    .line 22
    const-class v2, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$h;

    .line 29
    .line 30
    invoke-direct {v2, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$h;-><init>(Lai/k;)V

    .line 31
    .line 32
    .line 33
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$i;

    .line 34
    .line 35
    invoke-direct {v3, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$i;-><init>(Lai/k;)V

    .line 36
    .line 37
    .line 38
    new-instance v4, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$j;

    .line 39
    .line 40
    invoke-direct {v4, p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$j;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;Lai/k;)V

    .line 41
    .line 42
    .line 43
    invoke-static {p0, v1, v2, v3, v4}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    iput-object v0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->d:Landroidx/lifecycle/d0;

    .line 48
    .line 49
    return-void
.end method


# virtual methods
.method public final e1()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->initialize(Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public final s1(Lz0/n;I)V
    .locals 15

    .line 1
    move-object/from16 v9, p1

    .line 2
    .line 3
    const v0, 0x2b10bb02

    .line 4
    .line 5
    .line 6
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->getState()LQj/x0;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0, v9}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 18
    .line 19
    .line 20
    move-result-object v12

    .line 21
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->getFinished()LQj/x0;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0, v9}, Lq3/b;->c(LQj/x0;Lz0/n;)Lz0/t0;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    check-cast v1, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 40
    .line 41
    .line 42
    const v3, -0x53f825a0

    .line 43
    .line 44
    .line 45
    invoke-interface {v9, v3}, Lz0/n;->P(I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v9, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-interface {v9, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v4

    .line 56
    or-int/2addr v3, v4

    .line 57
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    sget-object v5, Lz0/n$a;->a:Lz0/n$a$a;

    .line 62
    .line 63
    const/4 v13, 0x0

    .line 64
    if-nez v3, :cond_0

    .line 65
    .line 66
    if-ne v4, v5, :cond_1

    .line 67
    .line 68
    :cond_0
    new-instance v4, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;

    .line 69
    .line 70
    invoke-direct {v4, p0, v0, v13}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$a;-><init>(Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;Lz0/t0;Lkotlin/coroutines/Continuation;)V

    .line 71
    .line 72
    .line 73
    invoke-interface {v9, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    check-cast v4, Loi/p;

    .line 77
    .line 78
    invoke-interface {v9}, Lz0/n;->J()V

    .line 79
    .line 80
    .line 81
    invoke-static {v1, v4, v9}, Lz0/V;->g(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 89
    .line 90
    iget-object v0, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a:Ljava/util/List;

    .line 91
    .line 92
    const v1, -0x53f805e9

    .line 93
    .line 94
    .line 95
    invoke-interface {v9, v1}, Lz0/n;->P(I)V

    .line 96
    .line 97
    .line 98
    invoke-interface {v9, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    if-nez v0, :cond_2

    .line 107
    .line 108
    if-ne v1, v5, :cond_3

    .line 109
    .line 110
    :cond_2
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 119
    .line 120
    iget-object v8, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->a:Ljava/util/List;

    .line 121
    .line 122
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$b;

    .line 123
    .line 124
    const-string v5, "onToggleChanged(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$MemberToggle;Z)V"

    .line 125
    .line 126
    const/4 v6, 0x0

    .line 127
    const/4 v1, 0x2

    .line 128
    const-class v3, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 129
    .line 130
    const-string v4, "onToggleChanged"

    .line 131
    .line 132
    move-object v2, p0

    .line 133
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 134
    .line 135
    .line 136
    move-object v10, v0

    .line 137
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$c;

    .line 138
    .line 139
    const-string v5, "confirmAction(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$MemberAction;)V"

    .line 140
    .line 141
    const/4 v6, 0x0

    .line 142
    const/4 v1, 0x1

    .line 143
    const-class v3, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 144
    .line 145
    const-string v4, "confirmAction"

    .line 146
    .line 147
    move-object v2, p0

    .line 148
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 149
    .line 150
    .line 151
    move-object v11, v0

    .line 152
    new-instance v0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment$d;

    .line 153
    .line 154
    const-string v5, "showChildTransferLearnMore()V"

    .line 155
    .line 156
    const/4 v6, 0x0

    .line 157
    const/4 v1, 0x0

    .line 158
    const-class v3, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 159
    .line 160
    const-string v4, "showChildTransferLearnMore"

    .line 161
    .line 162
    move-object v2, p0

    .line 163
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v7, v8, v10, v11, v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->getPreferenceItems(Ljava/util/List;Loi/p;Loi/l;Loi/a;)Ljava/util/List;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    invoke-interface {v9, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    :cond_3
    move-object v0, v1

    .line 174
    check-cast v0, Ljava/util/List;

    .line 175
    .line 176
    invoke-interface {v9}, Lz0/n;->J()V

    .line 177
    .line 178
    .line 179
    sget-object v1, LO0/i$a;->a:LO0/i$a;

    .line 180
    .line 181
    const/high16 v3, 0x3f800000    # 1.0f

    .line 182
    .line 183
    invoke-static {v1, v3}, LS/f1;->d(LO0/i;F)LO0/i;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    sget-object v3, LO0/c$a;->a:LO0/e;

    .line 188
    .line 189
    const/4 v14, 0x0

    .line 190
    invoke-static {v3, v14}, LS/l;->d(LO0/c;Z)Lm1/a0;

    .line 191
    .line 192
    .line 193
    move-result-object v3

    .line 194
    invoke-interface {v9}, Lz0/n;->m()J

    .line 195
    .line 196
    .line 197
    move-result-wide v4

    .line 198
    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    invoke-interface {v9}, Lz0/n;->q()Lz0/J0;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    invoke-static {v1, v9}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    sget-object v6, Lo1/g;->I:Lo1/g$a;

    .line 211
    .line 212
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    sget-object v6, Lo1/g$a;->b:Lo1/E$a;

    .line 216
    .line 217
    invoke-interface {v9}, Lz0/n;->k()Lz0/c;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    if-eqz v7, :cond_9

    .line 222
    .line 223
    invoke-interface {v9}, Lz0/n;->G()V

    .line 224
    .line 225
    .line 226
    invoke-interface {v9}, Lz0/n;->g()Z

    .line 227
    .line 228
    .line 229
    move-result v7

    .line 230
    if-eqz v7, :cond_4

    .line 231
    .line 232
    invoke-interface {v9, v6}, Lz0/n;->H(Loi/a;)V

    .line 233
    .line 234
    .line 235
    goto :goto_0

    .line 236
    :cond_4
    invoke-interface {v9}, Lz0/n;->r()V

    .line 237
    .line 238
    .line 239
    :goto_0
    sget-object v6, Lo1/g$a;->f:Lo1/g$a$c;

    .line 240
    .line 241
    invoke-static {v3, v6, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 242
    .line 243
    .line 244
    sget-object v3, Lo1/g$a;->e:Lo1/g$a$e;

    .line 245
    .line 246
    invoke-static {v5, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 247
    .line 248
    .line 249
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 250
    .line 251
    .line 252
    move-result-object v3

    .line 253
    sget-object v4, Lo1/g$a;->g:Lo1/g$a$b;

    .line 254
    .line 255
    invoke-static {v9, v3, v4}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 256
    .line 257
    .line 258
    sget-object v3, Lo1/g$a;->h:Lo1/g$a$a;

    .line 259
    .line 260
    invoke-static {v9, v3}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 261
    .line 262
    .line 263
    sget-object v3, Lo1/g$a;->d:Lo1/g$a$d;

    .line 264
    .line 265
    invoke-static {v1, v3, v9}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    invoke-virtual {v1}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->getSettingsManager()Lja/E0;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 277
    .line 278
    .line 279
    move-result-object v3

    .line 280
    if-eqz v3, :cond_5

    .line 281
    .line 282
    const-string v4, "key_family_member_details"

    .line 283
    .line 284
    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;

    .line 285
    .line 286
    .line 287
    move-result-object v3

    .line 288
    goto :goto_1

    .line 289
    :cond_5
    move-object v3, v13

    .line 290
    :goto_1
    instance-of v4, v3, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 291
    .line 292
    if-eqz v4, :cond_6

    .line 293
    .line 294
    check-cast v3, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 295
    .line 296
    goto :goto_2

    .line 297
    :cond_6
    move-object v3, v13

    .line 298
    :goto_2
    if-eqz v3, :cond_7

    .line 299
    .line 300
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 301
    .line 302
    .line 303
    move-result-object v2

    .line 304
    invoke-virtual {v2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 305
    .line 306
    .line 307
    move-result-object v2

    .line 308
    invoke-interface {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->shouldSwapNameOrder()Z

    .line 309
    .line 310
    .line 311
    move-result v2

    .line 312
    invoke-static {v3, v2}, Lc9/c;->a(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Z)Ljava/lang/String;

    .line 313
    .line 314
    .line 315
    move-result-object v2

    .line 316
    :goto_3
    move-object v4, v2

    .line 317
    goto :goto_4

    .line 318
    :cond_7
    const v3, 0x7f140178

    .line 319
    .line 320
    .line 321
    invoke-virtual {p0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v2

    .line 325
    const-string v3, "getString(...)"

    .line 326
    .line 327
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    goto :goto_3

    .line 331
    :goto_4
    const/4 v7, 0x0

    .line 332
    const/4 v8, 0x0

    .line 333
    const/4 v2, 0x0

    .line 334
    const/4 v3, 0x0

    .line 335
    const/4 v5, 0x0

    .line 336
    const/4 v6, 0x0

    .line 337
    const/4 v10, 0x0

    .line 338
    const/16 v11, 0x1ec

    .line 339
    .line 340
    invoke-static/range {v0 .. v11}, LSb/o2;->a(Ljava/util/List;Lja/E0;LO0/i;LO2/e;Ljava/lang/String;FLjava/util/List;LH0/h;LH0/h;Lz0/n;II)V

    .line 341
    .line 342
    .line 343
    const v0, -0x1fbccc8e

    .line 344
    .line 345
    .line 346
    invoke-interface {v9, v0}, Lz0/n;->P(I)V

    .line 347
    .line 348
    .line 349
    invoke-interface {v12}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;

    .line 354
    .line 355
    iget-boolean v0, v0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;->b:Z

    .line 356
    .line 357
    if-eqz v0, :cond_8

    .line 358
    .line 359
    const/4 v0, 0x1

    .line 360
    invoke-static {v13, v9, v14, v0}, LSb/E1;->a(LO0/i;Lz0/n;II)V

    .line 361
    .line 362
    .line 363
    :cond_8
    invoke-interface {v9}, Lz0/n;->J()V

    .line 364
    .line 365
    .line 366
    invoke-interface {v9}, Lz0/n;->u()V

    .line 367
    .line 368
    .line 369
    invoke-interface {v9}, Lz0/n;->J()V

    .line 370
    .line 371
    .line 372
    return-void

    .line 373
    :cond_9
    invoke-static {}, LNj/K;->g()V

    .line 374
    .line 375
    .line 376
    throw v13
.end method

.method public final u1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->onRequestFailed()V

    .line 11
    .line 12
    .line 13
    invoke-super {p0, p1}, Lb9/Z;->u1(Lcom/apple/android/music/common/viewmodel/a;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final v1(Lcom/apple/android/music/common/viewmodel/a;)V
    .locals 1

    .line 1
    const-string v0, "error"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->onRequestFailed()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->d:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 8
    .line 9
    return-object p0
.end method
