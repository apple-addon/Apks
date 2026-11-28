.class public final Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$a;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto/16 :goto_3

    .line 25
    .line 26
    :cond_1
    :goto_0
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    sget-object v0, LS/e;->c:LS/e$l;

    .line 29
    .line 30
    sget-object v1, LO0/c$a;->m:LO0/e$a;

    .line 31
    .line 32
    const/4 v2, 0x0

    .line 33
    invoke-static {v0, v1, p1, v2}, LS/x;->a(LS/e$m;LO0/e$a;Lz0/n;I)LS/z;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-interface {p1}, Lz0/n;->m()J

    .line 38
    .line 39
    .line 40
    move-result-wide v3

    .line 41
    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    invoke-interface {p1}, Lz0/n;->q()Lz0/J0;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    invoke-static {p2, p1}, LO0/h;->c(LO0/i;Lz0/n;)LO0/i;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    sget-object v4, Lo1/g;->I:Lo1/g$a;

    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    sget-object v4, Lo1/g$a;->b:Lo1/E$a;

    .line 59
    .line 60
    invoke-interface {p1}, Lz0/n;->k()Lz0/c;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    if-eqz v5, :cond_9

    .line 65
    .line 66
    invoke-interface {p1}, Lz0/n;->G()V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, Lz0/n;->g()Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_2

    .line 74
    .line 75
    invoke-interface {p1, v4}, Lz0/n;->H(Loi/a;)V

    .line 76
    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_2
    invoke-interface {p1}, Lz0/n;->r()V

    .line 80
    .line 81
    .line 82
    :goto_1
    sget-object v4, Lo1/g$a;->f:Lo1/g$a$c;

    .line 83
    .line 84
    invoke-static {v0, v4, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 85
    .line 86
    .line 87
    sget-object v0, Lo1/g$a;->e:Lo1/g$a$e;

    .line 88
    .line 89
    invoke-static {v3, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 90
    .line 91
    .line 92
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    sget-object v1, Lo1/g$a;->g:Lo1/g$a$b;

    .line 97
    .line 98
    invoke-static {p1, v0, v1}, Lz0/H1;->a(Lz0/n;Ljava/lang/Integer;Lo1/g$a$b;)V

    .line 99
    .line 100
    .line 101
    sget-object v0, Lo1/g$a;->h:Lo1/g$a$a;

    .line 102
    .line 103
    invoke-static {p1, v0}, Lz0/H1;->b(Lz0/n;Lo1/g$a$a;)V

    .line 104
    .line 105
    .line 106
    sget-object v0, Lo1/g$a;->d:Lo1/g$a$d;

    .line 107
    .line 108
    invoke-static {p2, v0, p1}, Lz0/H1;->c(Ljava/lang/Object;Loi/p;Lz0/n;)V

    .line 109
    .line 110
    .line 111
    sget p2, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->e:I

    .line 112
    .line 113
    iget-object p2, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$a;->b:Lz0/t0;

    .line 114
    .line 115
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 120
    .line 121
    iget-object v0, v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->b:Lc9/e;

    .line 122
    .line 123
    const v1, 0x19d81a19

    .line 124
    .line 125
    .line 126
    invoke-interface {p1, v1}, Lz0/n;->P(I)V

    .line 127
    .line 128
    .line 129
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 130
    .line 131
    iget-object v5, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$a;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 132
    .line 133
    if-nez v0, :cond_3

    .line 134
    .line 135
    goto :goto_2

    .line 136
    :cond_3
    invoke-interface {p2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    check-cast p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 141
    .line 142
    iget-boolean p0, p0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;->g:Z

    .line 143
    .line 144
    const p2, 0x73125562

    .line 145
    .line 146
    .line 147
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 148
    .line 149
    .line 150
    invoke-interface {p1, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result p2

    .line 154
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    if-nez p2, :cond_4

    .line 159
    .line 160
    if-ne v3, v1, :cond_5

    .line 161
    .line 162
    :cond_4
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/h;

    .line 163
    .line 164
    const-string v8, "showPaymentInformation()V"

    .line 165
    .line 166
    const/4 v9, 0x0

    .line 167
    const/4 v4, 0x0

    .line 168
    const-class v6, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 169
    .line 170
    const-string v7, "showPaymentInformation"

    .line 171
    .line 172
    invoke-direct/range {v3 .. v9}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 173
    .line 174
    .line 175
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    :cond_5
    check-cast v3, Lvi/g;

    .line 179
    .line 180
    invoke-interface {p1}, Lz0/n;->J()V

    .line 181
    .line 182
    .line 183
    check-cast v3, Loi/a;

    .line 184
    .line 185
    invoke-static {v0, p0, v3, p1, v2}, Lb9/L;->b(Lc9/e;ZLoi/a;Lz0/n;I)V

    .line 186
    .line 187
    .line 188
    :goto_2
    invoke-interface {p1}, Lz0/n;->J()V

    .line 189
    .line 190
    .line 191
    const p0, 0x19d85972    # 2.2370003E-23f

    .line 192
    .line 193
    .line 194
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    if-eqz p0, :cond_8

    .line 202
    .line 203
    sget-object p2, Lcom/apple/android/music/utils/G;->e:Ljava/lang/String;

    .line 204
    .line 205
    invoke-virtual {p0, p2, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 206
    .line 207
    .line 208
    move-result p0

    .line 209
    const/4 p2, 0x1

    .line 210
    if-ne p0, p2, :cond_8

    .line 211
    .line 212
    const p0, 0x19d86193

    .line 213
    .line 214
    .line 215
    invoke-interface {p1, p0}, Lz0/n;->P(I)V

    .line 216
    .line 217
    .line 218
    invoke-interface {p1, v5}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 219
    .line 220
    .line 221
    move-result p0

    .line 222
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object p2

    .line 226
    if-nez p0, :cond_6

    .line 227
    .line 228
    if-ne p2, v1, :cond_7

    .line 229
    .line 230
    :cond_6
    new-instance v3, Lcom/apple/android/music/icloud2/fragment/i;

    .line 231
    .line 232
    const-string v8, "finish()V"

    .line 233
    .line 234
    const/4 v9, 0x0

    .line 235
    const/4 v4, 0x0

    .line 236
    const-class v6, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 237
    .line 238
    const-string v7, "finish"

    .line 239
    .line 240
    invoke-direct/range {v3 .. v9}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 241
    .line 242
    .line 243
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    move-object p2, v3

    .line 247
    :cond_7
    check-cast p2, Lvi/g;

    .line 248
    .line 249
    invoke-interface {p1}, Lz0/n;->J()V

    .line 250
    .line 251
    .line 252
    check-cast p2, Loi/a;

    .line 253
    .line 254
    invoke-static {p2, p1, v2}, Lb9/L;->a(Loi/a;Lz0/n;I)V

    .line 255
    .line 256
    .line 257
    :cond_8
    invoke-interface {p1}, Lz0/n;->J()V

    .line 258
    .line 259
    .line 260
    invoke-interface {p1}, Lz0/n;->u()V

    .line 261
    .line 262
    .line 263
    :goto_3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 264
    .line 265
    return-object p0

    .line 266
    :cond_9
    invoke-static {}, LNj/K;->g()V

    .line 267
    .line 268
    .line 269
    const/4 p0, 0x0

    .line 270
    throw p0
.end method
