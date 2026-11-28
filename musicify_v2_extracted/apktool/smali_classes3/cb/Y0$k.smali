.class public final Lcb/Y0$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/Y0;->e(Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/c;Loi/a;Loi/l;Loi/p;Loi/l;Loi/q;Loi/p;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LU/d;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lcom/apple/android/music/social/viewmodel/c;

.field public final synthetic c:Loi/l;

.field public final synthetic d:Loi/p;

.field public final synthetic e:Loi/l;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/apple/android/music/social/viewmodel/c;Loi/l;Loi/p;Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/Y0$k;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/Y0$k;->b:Lcom/apple/android/music/social/viewmodel/c;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/Y0$k;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/Y0$k;->d:Loi/p;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/Y0$k;->e:Loi/l;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    check-cast p1, LU/d;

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
    move-object v5, p3

    .line 10
    check-cast v5, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p3

    .line 18
    and-int/lit8 p4, p3, 0x6

    .line 19
    .line 20
    if-nez p4, :cond_1

    .line 21
    .line 22
    invoke-interface {v5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    const/4 p1, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p1, 0x2

    .line 31
    :goto_0
    or-int/2addr p1, p3

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    move p1, p3

    .line 34
    :goto_1
    and-int/lit8 p3, p3, 0x30

    .line 35
    .line 36
    const/16 p4, 0x20

    .line 37
    .line 38
    if-nez p3, :cond_3

    .line 39
    .line 40
    invoke-interface {v5, p2}, Lz0/n;->e(I)Z

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    if-eqz p3, :cond_2

    .line 45
    .line 46
    move p3, p4

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/16 p3, 0x10

    .line 49
    .line 50
    :goto_2
    or-int/2addr p1, p3

    .line 51
    :cond_3
    and-int/lit16 p3, p1, 0x93

    .line 52
    .line 53
    const/4 v0, 0x1

    .line 54
    const/16 v1, 0x92

    .line 55
    .line 56
    const/4 v2, 0x0

    .line 57
    if-eq p3, v1, :cond_4

    .line 58
    .line 59
    move p3, v0

    .line 60
    goto :goto_3

    .line 61
    :cond_4
    move p3, v2

    .line 62
    :goto_3
    and-int/lit8 v1, p1, 0x1

    .line 63
    .line 64
    invoke-interface {v5, v1, p3}, Lz0/n;->s(IZ)Z

    .line 65
    .line 66
    .line 67
    move-result p3

    .line 68
    if-eqz p3, :cond_f

    .line 69
    .line 70
    iget-object p3, p0, Lcb/Y0$k;->a:Ljava/util/List;

    .line 71
    .line 72
    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    check-cast p3, Ldb/g;

    .line 77
    .line 78
    const v1, -0x1a45473

    .line 79
    .line 80
    .line 81
    invoke-interface {v5, v1}, Lz0/n;->P(I)V

    .line 82
    .line 83
    .line 84
    iget-object v1, p0, Lcb/Y0$k;->b:Lcom/apple/android/music/social/viewmodel/c;

    .line 85
    .line 86
    move-object v3, v1

    .line 87
    check-cast v3, Lcom/apple/android/music/social/viewmodel/c$e;

    .line 88
    .line 89
    iget-object v3, v3, Lcom/apple/android/music/social/viewmodel/c$e;->a:Ljava/util/List;

    .line 90
    .line 91
    invoke-static {v3}, Lbi/o;->s(Ljava/util/List;)I

    .line 92
    .line 93
    .line 94
    move-result v3

    .line 95
    if-ge p2, v3, :cond_5

    .line 96
    .line 97
    move-object v3, v1

    .line 98
    move v1, v0

    .line 99
    goto :goto_4

    .line 100
    :cond_5
    move-object v3, v1

    .line 101
    move v1, v2

    .line 102
    :goto_4
    const v4, -0x5ae43075

    .line 103
    .line 104
    .line 105
    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    .line 106
    .line 107
    .line 108
    iget-object v4, p0, Lcb/Y0$k;->c:Loi/l;

    .line 109
    .line 110
    invoke-interface {v5, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 111
    .line 112
    .line 113
    move-result v6

    .line 114
    invoke-interface {v5, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v7

    .line 118
    or-int/2addr v6, v7

    .line 119
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v7

    .line 123
    sget-object v8, Lz0/n$a;->a:Lz0/n$a$a;

    .line 124
    .line 125
    if-nez v6, :cond_6

    .line 126
    .line 127
    if-ne v7, v8, :cond_7

    .line 128
    .line 129
    :cond_6
    new-instance v7, Lcb/Y0$c;

    .line 130
    .line 131
    invoke-direct {v7, v4, p3}, Lcb/Y0$c;-><init>(Loi/l;Ldb/g;)V

    .line 132
    .line 133
    .line 134
    invoke-interface {v5, v7}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    :cond_7
    check-cast v7, Loi/a;

    .line 138
    .line 139
    invoke-interface {v5}, Lz0/n;->J()V

    .line 140
    .line 141
    .line 142
    const v4, -0x5ae42763

    .line 143
    .line 144
    .line 145
    invoke-interface {v5, v4}, Lz0/n;->P(I)V

    .line 146
    .line 147
    .line 148
    iget-object v4, p0, Lcb/Y0$k;->d:Loi/p;

    .line 149
    .line 150
    invoke-interface {v5, v4}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    and-int/lit8 v9, p1, 0x70

    .line 155
    .line 156
    xor-int/lit8 v9, v9, 0x30

    .line 157
    .line 158
    if-le v9, p4, :cond_8

    .line 159
    .line 160
    invoke-interface {v5, p2}, Lz0/n;->e(I)Z

    .line 161
    .line 162
    .line 163
    move-result v9

    .line 164
    if-nez v9, :cond_a

    .line 165
    .line 166
    :cond_8
    and-int/lit8 p1, p1, 0x30

    .line 167
    .line 168
    if-ne p1, p4, :cond_9

    .line 169
    .line 170
    goto :goto_5

    .line 171
    :cond_9
    move v0, v2

    .line 172
    :cond_a
    :goto_5
    or-int p1, v6, v0

    .line 173
    .line 174
    invoke-interface {v5, v3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result p4

    .line 178
    or-int/2addr p1, p4

    .line 179
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p4

    .line 183
    if-nez p1, :cond_b

    .line 184
    .line 185
    if-ne p4, v8, :cond_c

    .line 186
    .line 187
    :cond_b
    new-instance p4, Lcb/Y0$d;

    .line 188
    .line 189
    invoke-direct {p4, v4, p2, v3}, Lcb/Y0$d;-><init>(Loi/p;ILcom/apple/android/music/social/viewmodel/c;)V

    .line 190
    .line 191
    .line 192
    invoke-interface {v5, p4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_c
    move-object v3, p4

    .line 196
    check-cast v3, Loi/a;

    .line 197
    .line 198
    invoke-interface {v5}, Lz0/n;->J()V

    .line 199
    .line 200
    .line 201
    const p1, -0x5ae41bd7

    .line 202
    .line 203
    .line 204
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 205
    .line 206
    .line 207
    iget-object p0, p0, Lcb/Y0$k;->e:Loi/l;

    .line 208
    .line 209
    invoke-interface {v5, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    invoke-interface {v5, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result p2

    .line 217
    or-int/2addr p1, p2

    .line 218
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    move-result-object p2

    .line 222
    if-nez p1, :cond_d

    .line 223
    .line 224
    if-ne p2, v8, :cond_e

    .line 225
    .line 226
    :cond_d
    new-instance p2, Lcb/Y0$e;

    .line 227
    .line 228
    invoke-direct {p2, p0, p3}, Lcb/Y0$e;-><init>(Loi/l;Ldb/g;)V

    .line 229
    .line 230
    .line 231
    invoke-interface {v5, p2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 232
    .line 233
    .line 234
    :cond_e
    move-object v4, p2

    .line 235
    check-cast v4, Loi/a;

    .line 236
    .line 237
    invoke-interface {v5}, Lz0/n;->J()V

    .line 238
    .line 239
    .line 240
    const/4 v6, 0x0

    .line 241
    move-object v0, p3

    .line 242
    move-object v2, v7

    .line 243
    invoke-static/range {v0 .. v6}, Lcb/Y0;->d(Ldb/g;ZLoi/a;Loi/a;Loi/a;Lz0/n;I)V

    .line 244
    .line 245
    .line 246
    invoke-interface {v5}, Lz0/n;->J()V

    .line 247
    .line 248
    .line 249
    goto :goto_6

    .line 250
    :cond_f
    invoke-interface {v5}, Lz0/n;->I()V

    .line 251
    .line 252
    .line 253
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 254
    .line 255
    return-object p0
.end method
