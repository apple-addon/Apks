.class public Lcom/google/firebase/FirebaseCommonRegistrar;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/firebase/components/ComponentRegistrar;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    const/16 v1, 0x5f

    .line 4
    .line 5
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/16 v0, 0x2f

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method


# virtual methods
.method public final getComponents()Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lpg/a<",
            "*>;>;"
        }
    .end annotation

    .line 1
    new-instance p0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const-class v0, LXg/g;

    .line 7
    .line 8
    invoke-static {v0}, Lpg/a;->a(Ljava/lang/Class;)Lpg/a$a;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    new-instance v2, Lpg/k;

    .line 13
    .line 14
    const-class v3, LXg/d;

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    const/4 v5, 0x0

    .line 18
    invoke-direct {v2, v4, v5, v3}, Lpg/k;-><init>(IILjava/lang/Class;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 22
    .line 23
    .line 24
    new-instance v2, LJ3/z;

    .line 25
    .line 26
    const/4 v3, 0x2

    .line 27
    invoke-direct {v2, v3}, LJ3/z;-><init>(I)V

    .line 28
    .line 29
    .line 30
    iput-object v2, v1, Lpg/a$a;->f:Lpg/d;

    .line 31
    .line 32
    invoke-virtual {v1}, Lpg/a$a;->b()Lpg/a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    new-instance v1, Lpg/u;

    .line 40
    .line 41
    const-class v2, Log/a;

    .line 42
    .line 43
    const-class v3, Ljava/util/concurrent/Executor;

    .line 44
    .line 45
    invoke-direct {v1, v2, v3}, Lpg/u;-><init>(Ljava/lang/Class;Ljava/lang/Class;)V

    .line 46
    .line 47
    .line 48
    const-class v2, LNg/g;

    .line 49
    .line 50
    const-class v3, LNg/h;

    .line 51
    .line 52
    filled-new-array {v2, v3}, [Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    new-instance v3, Lpg/a$a;

    .line 57
    .line 58
    const-class v6, LNg/e;

    .line 59
    .line 60
    invoke-direct {v3, v6, v2}, Lpg/a$a;-><init>(Ljava/lang/Class;[Ljava/lang/Class;)V

    .line 61
    .line 62
    .line 63
    const-class v2, Landroid/content/Context;

    .line 64
    .line 65
    invoke-static {v2}, Lpg/k;->a(Ljava/lang/Class;)Lpg/k;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v3, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 70
    .line 71
    .line 72
    const-class v2, Lkg/f;

    .line 73
    .line 74
    invoke-static {v2}, Lpg/k;->a(Ljava/lang/Class;)Lpg/k;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-virtual {v3, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 79
    .line 80
    .line 81
    new-instance v2, Lpg/k;

    .line 82
    .line 83
    const-class v6, LNg/f;

    .line 84
    .line 85
    invoke-direct {v2, v4, v5, v6}, Lpg/k;-><init>(IILjava/lang/Class;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v3, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 89
    .line 90
    .line 91
    new-instance v2, Lpg/k;

    .line 92
    .line 93
    const/4 v4, 0x1

    .line 94
    invoke-direct {v2, v4, v4, v0}, Lpg/k;-><init>(IILjava/lang/Class;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v3, v2}, Lpg/a$a;->a(Lpg/k;)V

    .line 98
    .line 99
    .line 100
    new-instance v0, Lpg/k;

    .line 101
    .line 102
    invoke-direct {v0, v1, v4, v5}, Lpg/k;-><init>(Lpg/u;II)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3, v0}, Lpg/a$a;->a(Lpg/k;)V

    .line 106
    .line 107
    .line 108
    new-instance v0, LJ4/S;

    .line 109
    .line 110
    const/4 v2, 0x3

    .line 111
    invoke-direct {v0, v1, v2}, LJ4/S;-><init>(Ljava/lang/Object;I)V

    .line 112
    .line 113
    .line 114
    iput-object v0, v3, Lpg/a$a;->f:Lpg/d;

    .line 115
    .line 116
    invoke-virtual {v3}, Lpg/a$a;->b()Lpg/a;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 124
    .line 125
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    const-string v1, "fire-android"

    .line 130
    .line 131
    invoke-static {v1, v0}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    const-string v0, "fire-core"

    .line 139
    .line 140
    const-string v1, "21.0.0"

    .line 141
    .line 142
    invoke-static {v0, v1}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    sget-object v0, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 150
    .line 151
    invoke-static {v0}, Lcom/google/firebase/FirebaseCommonRegistrar;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    const-string v1, "device-name"

    .line 156
    .line 157
    invoke-static {v1, v0}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    .line 165
    .line 166
    invoke-static {v0}, Lcom/google/firebase/FirebaseCommonRegistrar;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    const-string v1, "device-model"

    .line 171
    .line 172
    invoke-static {v1, v0}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 180
    .line 181
    invoke-static {v0}, Lcom/google/firebase/FirebaseCommonRegistrar;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    const-string v1, "device-brand"

    .line 186
    .line 187
    invoke-static {v1, v0}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    new-instance v0, LH6/c;

    .line 195
    .line 196
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 197
    .line 198
    .line 199
    const-string v1, "android-target-sdk"

    .line 200
    .line 201
    invoke-static {v1, v0}, LXg/f;->b(Ljava/lang/String;LXg/f$a;)Lpg/a;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 206
    .line 207
    .line 208
    new-instance v0, LH6/d;

    .line 209
    .line 210
    const/4 v1, 0x3

    .line 211
    invoke-direct {v0, v1}, LH6/d;-><init>(I)V

    .line 212
    .line 213
    .line 214
    const-string v1, "android-min-sdk"

    .line 215
    .line 216
    invoke-static {v1, v0}, LXg/f;->b(Ljava/lang/String;LXg/f$a;)Lpg/a;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 221
    .line 222
    .line 223
    new-instance v0, LI6/P;

    .line 224
    .line 225
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 226
    .line 227
    .line 228
    const-string v1, "android-platform"

    .line 229
    .line 230
    invoke-static {v1, v0}, LXg/f;->b(Ljava/lang/String;LXg/f$a;)Lpg/a;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    new-instance v0, LJ3/x;

    .line 238
    .line 239
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 240
    .line 241
    .line 242
    const-string v1, "android-installer"

    .line 243
    .line 244
    invoke-static {v1, v0}, LXg/f;->b(Ljava/lang/String;LXg/f$a;)Lpg/a;

    .line 245
    .line 246
    .line 247
    move-result-object v0

    .line 248
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    :try_start_0
    sget-object v0, Lai/j;->e:Lai/j;

    .line 252
    .line 253
    invoke-virtual {v0}, Lai/j;->toString()Ljava/lang/String;

    .line 254
    .line 255
    .line 256
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    .line 257
    goto :goto_0

    .line 258
    :catch_0
    const/4 v0, 0x0

    .line 259
    :goto_0
    if-eqz v0, :cond_0

    .line 260
    .line 261
    const-string v1, "kotlin"

    .line 262
    .line 263
    invoke-static {v1, v0}, LXg/f;->a(Ljava/lang/String;Ljava/lang/String;)Lpg/a;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    :cond_0
    return-object p0
.end method
