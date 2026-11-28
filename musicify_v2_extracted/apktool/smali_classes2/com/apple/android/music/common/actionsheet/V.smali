.class public final Lcom/apple/android/music/common/actionsheet/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ6/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/common/actionsheet/V$a;
    }
.end annotation


# static fields
.field public static final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/common/actionsheet/V$a;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 15

    .line 1
    new-instance v0, Lcom/apple/android/music/common/actionsheet/V$a;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 4
    .line 5
    const v1, 0x7f1407c6

    .line 6
    .line 7
    .line 8
    const-string v7, "getString(...)"

    .line 9
    .line 10
    invoke-static {v1, v7}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v4

    .line 14
    const-string v3, "messages"

    .line 15
    .line 16
    const-string v5, "com.google.android.apps.messaging"

    .line 17
    .line 18
    const-string v6, "incomingRefApp=com.google.android.apps.messaging"

    .line 19
    .line 20
    const-wide/16 v1, 0x0

    .line 21
    .line 22
    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/common/actionsheet/V$a;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    new-instance v1, Lcom/apple/android/music/common/actionsheet/V$a;

    .line 26
    .line 27
    const v2, 0x7f1407cf

    .line 28
    .line 29
    .line 30
    invoke-static {v2, v7}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v12

    .line 34
    const-string v11, "whatsapp"

    .line 35
    .line 36
    const-string v13, "com.whatsapp"

    .line 37
    .line 38
    const-string v14, "incomingRefApp=com.whatsapp"

    .line 39
    .line 40
    const-wide/16 v9, 0x0

    .line 41
    .line 42
    move-object v8, v1

    .line 43
    invoke-direct/range {v8 .. v14}, Lcom/apple/android/music/common/actionsheet/V$a;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    new-instance v2, Lcom/apple/android/music/common/actionsheet/V$a;

    .line 47
    .line 48
    const v3, 0x7f1407d0

    .line 49
    .line 50
    .line 51
    invoke-static {v3, v7}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v12

    .line 55
    const-string v11, "whatsapp_status"

    .line 56
    .line 57
    const-string v13, "com.whatsapp"

    .line 58
    .line 59
    const-string v14, "incomingRefApp=com.whatsapp"

    .line 60
    .line 61
    move-object v8, v2

    .line 62
    invoke-direct/range {v8 .. v14}, Lcom/apple/android/music/common/actionsheet/V$a;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    new-instance v3, Lcom/apple/android/music/common/actionsheet/V$a;

    .line 66
    .line 67
    const v4, 0x7f1407ca

    .line 68
    .line 69
    .line 70
    invoke-static {v4, v7}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v12

    .line 74
    const-string v11, "instagram"

    .line 75
    .line 76
    const-string v13, "com.instagram.android"

    .line 77
    .line 78
    const-string v14, "app=music&itscg=50400&itsct=sharing_ig"

    .line 79
    .line 80
    const-wide/16 v9, 0x3a98

    .line 81
    .line 82
    move-object v8, v3

    .line 83
    invoke-direct/range {v8 .. v14}, Lcom/apple/android/music/common/actionsheet/V$a;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    new-instance v4, Lcom/apple/android/music/common/actionsheet/V$a;

    .line 87
    .line 88
    const v5, 0x7f1407c7

    .line 89
    .line 90
    .line 91
    invoke-static {v5, v7}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v12

    .line 95
    const-string v11, "facebook"

    .line 96
    .line 97
    const-string v13, "com.facebook.katana"

    .line 98
    .line 99
    const-string v14, "app=music&itscg=50400&itsct=sharing_fb"

    .line 100
    .line 101
    const-wide/16 v9, 0x4e20

    .line 102
    .line 103
    move-object v8, v4

    .line 104
    invoke-direct/range {v8 .. v14}, Lcom/apple/android/music/common/actionsheet/V$a;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    new-instance v5, Lcom/apple/android/music/common/actionsheet/V$a;

    .line 108
    .line 109
    const v6, 0x7f1407cd

    .line 110
    .line 111
    .line 112
    invoke-static {v6, v7}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v12

    .line 116
    const-string v11, "snapchat"

    .line 117
    .line 118
    const-string v13, "com.snapchat.android"

    .line 119
    .line 120
    const-string v14, "app=music&itscg=50400&itsct=sharing_sc"

    .line 121
    .line 122
    const-wide/16 v9, 0x2af8

    .line 123
    .line 124
    move-object v8, v5

    .line 125
    invoke-direct/range {v8 .. v14}, Lcom/apple/android/music/common/actionsheet/V$a;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    filled-new-array/range {v0 .. v5}, [Lcom/apple/android/music/common/actionsheet/V$a;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    invoke-static {v0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    sput-object v0, Lcom/apple/android/music/common/actionsheet/V;->b:Ljava/util/ArrayList;

    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    check-cast v1, Lcom/apple/android/music/common/actionsheet/V$a;

    .line 144
    .line 145
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->c()Lcom/apple/android/music/AppleMusicApplication;

    .line 146
    .line 147
    .line 148
    move-result-object v2

    .line 149
    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 150
    .line 151
    .line 152
    move-result-object v2

    .line 153
    const-string v3, "getPackageManager(...)"

    .line 154
    .line 155
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v1, v2}, Lcom/apple/android/music/common/actionsheet/V$a;->k(Landroid/content/pm/PackageManager;)Z

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    if-nez v1, :cond_0

    .line 163
    .line 164
    sget-object v13, Lcom/apple/android/music/utils/G;->a:Ljava/lang/String;

    .line 165
    .line 166
    if-eqz v13, :cond_0

    .line 167
    .line 168
    new-instance v8, Lcom/apple/android/music/common/actionsheet/V$a;

    .line 169
    .line 170
    const v1, 0x7f1407cc

    .line 171
    .line 172
    .line 173
    invoke-static {v1, v7}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    move-result-object v12

    .line 177
    const-wide/16 v9, 0x0

    .line 178
    .line 179
    const-string v11, "default.sms"

    .line 180
    .line 181
    const-string v14, "incomingRefApp=com.google.android.apps.messaging"

    .line 182
    .line 183
    invoke-direct/range {v8 .. v14}, Lcom/apple/android/music/common/actionsheet/V$a;-><init>(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 187
    .line 188
    .line 189
    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/util/HashSet;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 10
    .line 11
    if-eqz p1, :cond_7

    .line 12
    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    sget-object v1, Lcom/apple/android/music/utils/G;->b:Ljava/lang/String;

    .line 16
    .line 17
    const-string v2, "SHARE_SHEET_TITLE_ID"

    .line 18
    .line 19
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, Lcom/apple/android/music/common/actionsheet/W;

    .line 23
    .line 24
    invoke-direct {v2, p2, v1}, Lcom/apple/android/music/common/actionsheet/W;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    const-string v0, "getPackageManager(...)"

    .line 35
    .line 36
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sget-object v0, Lcom/apple/android/music/common/actionsheet/V;->b:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    const/4 v2, 0x1

    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lcom/apple/android/music/common/actionsheet/V$a;

    .line 57
    .line 58
    iget-object v3, v1, Lcom/apple/android/music/common/actionsheet/V$a;->c:Ljava/lang/String;

    .line 59
    .line 60
    invoke-virtual {v1, p2}, Lcom/apple/android/music/common/actionsheet/V$a;->k(Landroid/content/pm/PackageManager;)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-eqz v3, :cond_1

    .line 65
    .line 66
    if-eqz p3, :cond_2

    .line 67
    .line 68
    iget-object v3, v1, Lcom/apple/android/music/common/actionsheet/V$a;->c:Ljava/lang/String;

    .line 69
    .line 70
    invoke-interface {p3, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v3

    .line 74
    if-nez v3, :cond_2

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    const-string v3, "facebook"

    .line 78
    .line 79
    iget-object v4, v1, Lcom/apple/android/music/common/actionsheet/V$a;->b:Ljava/lang/String;

    .line 80
    .line 81
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_3

    .line 86
    .line 87
    new-instance v3, Landroid/content/Intent;

    .line 88
    .line 89
    const-string v4, "com.facebook.stories.ADD_TO_STORY"

    .line 90
    .line 91
    invoke-direct {v3, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    const v4, 0x7f14055b

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    const-string v5, "com.facebook.platform.extra.APPLICATION_ID"

    .line 102
    .line 103
    invoke-virtual {v3, v5, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 104
    .line 105
    .line 106
    const-string v4, "interactive_asset_uri"

    .line 107
    .line 108
    const-string v5, "content://com.apple.android.music.provider/external_files/Android/data/com.apple.android.music/files/dummy.png"

    .line 109
    .line 110
    invoke-virtual {v3, v4, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 111
    .line 112
    .line 113
    const-string v4, "image/png"

    .line 114
    .line 115
    invoke-virtual {v3, v4}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 116
    .line 117
    .line 118
    invoke-static {v5}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    const-string v5, "com.facebook.katana"

    .line 123
    .line 124
    invoke-virtual {p1, v5, v4, v2}, Landroid/content/Context;->grantUriPermission(Ljava/lang/String;Landroid/net/Uri;I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v3, p2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 128
    .line 129
    .line 130
    move-result-object v2

    .line 131
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v3, p2}, Landroid/content/Intent;->resolveActivity(Landroid/content/pm/PackageManager;)Landroid/content/ComponentName;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    if-eqz v2, :cond_1

    .line 139
    .line 140
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    goto :goto_0

    .line 146
    :cond_3
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 147
    .line 148
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_4
    const-string p1, "getString(...)"

    .line 153
    .line 154
    if-eqz p3, :cond_5

    .line 155
    .line 156
    const-string p2, "com.apple.android.music.link.copy"

    .line 157
    .line 158
    invoke-interface {p3, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result p2

    .line 162
    if-nez p2, :cond_5

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_5
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 166
    .line 167
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 168
    .line 169
    const v0, 0x7f1403a1

    .line 170
    .line 171
    .line 172
    invoke-static {v0, p1}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    new-instance v1, Lcom/apple/android/music/common/actionsheet/W;

    .line 177
    .line 178
    const-string v3, "copyLink"

    .line 179
    .line 180
    invoke-direct {v1, v0, v3}, Lcom/apple/android/music/common/actionsheet/W;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    :goto_1
    if-eqz p3, :cond_6

    .line 187
    .line 188
    const-string p2, "com.apple.android.music.link.basic"

    .line 189
    .line 190
    invoke-interface {p3, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result p2

    .line 194
    if-nez p2, :cond_6

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :cond_6
    iget-object p2, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 198
    .line 199
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 200
    .line 201
    const v0, 0x7f1406fa

    .line 202
    .line 203
    .line 204
    invoke-static {v0, p1}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    new-instance v1, Lcom/apple/android/music/common/actionsheet/W;

    .line 209
    .line 210
    const-string v3, "moreOptions"

    .line 211
    .line 212
    invoke-direct {v1, v0, v3}, Lcom/apple/android/music/common/actionsheet/W;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    :goto_2
    if-eqz p3, :cond_7

    .line 219
    .line 220
    const-string p2, "com.apple.android.music.report.concern"

    .line 221
    .line 222
    invoke-interface {p3, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result p2

    .line 226
    if-ne p2, v2, :cond_7

    .line 227
    .line 228
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 229
    .line 230
    sget-object p2, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 231
    .line 232
    const p2, 0x7f1408aa

    .line 233
    .line 234
    .line 235
    invoke-static {p2, p1}, LJ3/r;->e(ILjava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    new-instance p2, Lcom/apple/android/music/common/actionsheet/W;

    .line 240
    .line 241
    const-string p3, "reportConcern"

    .line 242
    .line 243
    invoke-direct {p2, p1, p3}, Lcom/apple/android/music/common/actionsheet/W;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    :cond_7
    return-void
.end method


# virtual methods
.method public final addObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final clone()Lcom/apple/android/music/model/CollectionItemView;
    .locals 1

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    return-object p0
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/V;->clone()Lcom/apple/android/music/model/CollectionItemView;

    move-result-object p0

    return-object p0
.end method

.method public final getGroupedCollectionItemAtIndex(I)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final getItemPosition(Lcom/apple/android/music/model/CollectionItemView;)I
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/V;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    const-string v0, "<this>"

    .line 4
    .line 5
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public final isGroupedCollectionItemDataSource()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final removeItemAt(I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final removeObserver(LZ6/f$a;)V
    .locals 0

    .line 1
    return-void
.end method
