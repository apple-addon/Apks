.class public final Lcom/apple/android/medialibrary/library/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/medialibrary/library/MediaLibrary;
.implements LG6/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/medialibrary/library/a$b;
    }
.end annotation


# static fields
.field public static E:Lcom/apple/android/medialibrary/library/a;

.field public static final F:LXh/c;


# instance fields
.field public final A:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;

.field public final B:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;

.field public final C:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

.field public final D:Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

.field public final a:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;

.field public final b:Lcom/apple/android/music/AppleMusicApplication$d;

.field public final c:Landroid/content/Context;

.field public final d:LE6/a;

.field public final e:LE5/b;

.field public final f:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;

.field public g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

.field public final i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "LJ6/f;",
            ">;"
        }
    .end annotation
.end field

.field public final j:LO6/a;

.field public k:Lcom/apple/android/medialibrary/results/SVMediaError;

.field public final l:Ljava/util/concurrent/atomic/AtomicLong;

.field public final m:Ljava/util/concurrent/atomic/AtomicLong;

.field public final n:Z

.field public final o:Lcom/apple/android/music/download/b;

.field public final p:LXh/c;

.field public final q:LXh/c;

.field public final r:LXh/b;

.field public final s:LXh/b;

.field public final t:LXh/b;

.field public final u:Z

.field public v:Lcom/apple/android/medialibrary/results/h;

.field public final w:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;

.field public final x:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;

.field public final y:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;

.field public final z:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, LXh/c;->p()LXh/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 6
    .line 7
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;ZLcom/apple/android/music/AppleMusicApplication$d;Lcom/apple/android/music/X0;Lcom/apple/android/music/V0;Lcom/apple/android/music/U0;Lcom/apple/android/music/W0;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 7
    .line 8
    const-string v0, "playlistDialogConnector"

    .line 9
    .line 10
    invoke-static {p11, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    iput-object p11, p0, Lcom/apple/android/medialibrary/library/a;->C:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;

    .line 14
    .line 15
    invoke-static {}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;->create()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lcom/apple/android/medialibrary/library/a;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v2}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-interface {v2}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 34
    .line 35
    .line 36
    move-result-wide v2

    .line 37
    invoke-virtual {v1, v2, v3}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;->setPreferredAccountDSID(J)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-static {}, Lla/f0;->z()LP8/a;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, LP8/a;->a()Lcom/apple/android/music/foothill/impl/d;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v2}, Lcom/apple/android/music/foothill/impl/d;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;->setDeviceFPGUID(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-virtual {v2}, Llb/b;->k()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;->setStoreFrontIdentifier(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {v0, p11}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/RequestContextKotlin$RequestContextKotlinNative;->setShowDuplicatesDialog(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    .line 82
    .line 83
    .line 84
    move-result-object p11

    .line 85
    iget-object p11, p11, Landroid/content/pm/ApplicationInfo;->name:Ljava/lang/String;

    .line 86
    .line 87
    if-eqz p11, :cond_0

    .line 88
    .line 89
    const-string v0, "SVMediaLibraryApplication"

    .line 90
    .line 91
    invoke-virtual {p11, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 92
    .line 93
    .line 94
    move-result p11

    .line 95
    :cond_0
    new-instance p11, LA6/d;

    .line 96
    .line 97
    invoke-direct {p11, p0}, LA6/d;-><init>(Lcom/apple/android/medialibrary/library/a;)V

    .line 98
    .line 99
    .line 100
    const/4 v0, 0x0

    .line 101
    invoke-static {v0, p11}, Ljava/util/Objects;->requireNonNullElseGet(Ljava/lang/Object;Ljava/util/function/Supplier;)Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object p11

    .line 105
    check-cast p11, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;

    .line 106
    .line 107
    iput-object p11, p0, Lcom/apple/android/medialibrary/library/a;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/CloudServiceNotificationCallback;

    .line 108
    .line 109
    new-instance p11, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;

    .line 110
    .line 111
    new-instance v0, LA6/e;

    .line 112
    .line 113
    const/4 v1, 0x0

    .line 114
    invoke-direct {v0, p0, v1}, LA6/e;-><init>(Ljava/lang/Object;I)V

    .line 115
    .line 116
    .line 117
    invoke-direct {p11, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;-><init>(LG6/d;)V

    .line 118
    .line 119
    .line 120
    iput-object p11, p0, Lcom/apple/android/medialibrary/library/a;->x:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/LibraryEntityChangedCallback;

    .line 121
    .line 122
    new-instance p11, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;

    .line 123
    .line 124
    invoke-direct {p11, p7}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/c;)V

    .line 125
    .line 126
    .line 127
    iput-object p11, p0, Lcom/apple/android/medialibrary/library/a;->y:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSNetworkJNIConnectorKotlin;

    .line 128
    .line 129
    new-instance p7, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;

    .line 130
    .line 131
    invoke-direct {p7, p8}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;-><init>(Lz6/d;)V

    .line 132
    .line 133
    .line 134
    iput-object p7, p0, Lcom/apple/android/medialibrary/library/a;->z:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSBagJNIConnectorKotlin;

    .line 135
    .line 136
    new-instance p7, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;

    .line 137
    .line 138
    invoke-direct {p7, p9}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;-><init>(Lz6/c;)V

    .line 139
    .line 140
    .line 141
    iput-object p7, p0, Lcom/apple/android/medialibrary/library/a;->A:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSAccountJNIConnectorKotlin;

    .line 142
    .line 143
    new-instance p7, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;

    .line 144
    .line 145
    invoke-direct {p7, p10}, Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/b;)V

    .line 146
    .line 147
    .line 148
    iput-object p7, p0, Lcom/apple/android/medialibrary/library/a;->B:Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/SSLookupJNIConnectorKotlin;

    .line 149
    .line 150
    new-instance p7, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;

    .line 151
    .line 152
    invoke-direct {p7, p6}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;-><init>(Lv6/f;)V

    .line 153
    .line 154
    .line 155
    iput-object p7, p0, Lcom/apple/android/medialibrary/library/a;->w:Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/DownloaderServiceCallback;

    .line 156
    .line 157
    iput-object p1, p0, Lcom/apple/android/medialibrary/library/a;->c:Landroid/content/Context;

    .line 158
    .line 159
    new-instance p7, Ljava/util/HashMap;

    .line 160
    .line 161
    invoke-direct {p7}, Ljava/util/HashMap;-><init>()V

    .line 162
    .line 163
    .line 164
    iput-object p7, p0, Lcom/apple/android/medialibrary/library/a;->i:Ljava/util/HashMap;

    .line 165
    .line 166
    new-instance p7, LE6/a;

    .line 167
    .line 168
    invoke-direct {p7}, Ljava/lang/Object;-><init>()V

    .line 169
    .line 170
    .line 171
    new-instance p8, Ljava/util/HashSet;

    .line 172
    .line 173
    invoke-direct {p8}, Ljava/util/HashSet;-><init>()V

    .line 174
    .line 175
    .line 176
    iput-object p8, p7, LE6/a;->a:Ljava/lang/Object;

    .line 177
    .line 178
    iput-object p7, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 179
    .line 180
    new-instance p7, LE5/b;

    .line 181
    .line 182
    invoke-direct {p7}, Ljava/lang/Object;-><init>()V

    .line 183
    .line 184
    .line 185
    new-instance p8, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 186
    .line 187
    const/4 p9, 0x0

    .line 188
    invoke-direct {p8, p9}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 189
    .line 190
    .line 191
    iput-object p8, p7, LE5/b;->a:Ljava/lang/Object;

    .line 192
    .line 193
    iput-object p7, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 194
    .line 195
    new-instance p7, LO6/a;

    .line 196
    .line 197
    invoke-direct {p7}, Ljava/lang/Object;-><init>()V

    .line 198
    .line 199
    .line 200
    new-instance p8, Ljava/util/concurrent/ConcurrentHashMap;

    .line 201
    .line 202
    const/4 p9, 0x7

    .line 203
    invoke-direct {p8, p9}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    .line 204
    .line 205
    .line 206
    iput-object p8, p7, LO6/a;->a:Ljava/lang/Object;

    .line 207
    .line 208
    iput-object p7, p0, Lcom/apple/android/medialibrary/library/a;->j:LO6/a;

    .line 209
    .line 210
    new-instance p7, Ljava/util/concurrent/atomic/AtomicLong;

    .line 211
    .line 212
    invoke-static {p1}, LL6/a;->d(Landroid/content/Context;)LL6/a;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    iget-object p1, p1, LL6/a;->a:Landroid/content/SharedPreferences;

    .line 217
    .line 218
    const-string p8, "cloud_revision"

    .line 219
    .line 220
    const-wide/16 p9, 0x0

    .line 221
    .line 222
    invoke-interface {p1, p8, p9, p10}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 223
    .line 224
    .line 225
    move-result-wide p8

    .line 226
    invoke-direct {p7, p8, p9}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    .line 227
    .line 228
    .line 229
    iput-object p7, p0, Lcom/apple/android/medialibrary/library/a;->l:Ljava/util/concurrent/atomic/AtomicLong;

    .line 230
    .line 231
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 232
    .line 233
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 234
    .line 235
    .line 236
    iput-object p1, p0, Lcom/apple/android/medialibrary/library/a;->m:Ljava/util/concurrent/atomic/AtomicLong;

    .line 237
    .line 238
    iput-object p2, p0, Lcom/apple/android/medialibrary/library/a;->o:Lcom/apple/android/music/download/b;

    .line 239
    .line 240
    iput-boolean p3, p0, Lcom/apple/android/medialibrary/library/a;->n:Z

    .line 241
    .line 242
    invoke-static {}, LXh/c;->p()LXh/c;

    .line 243
    .line 244
    .line 245
    move-result-object p1

    .line 246
    iput-object p1, p0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 247
    .line 248
    invoke-static {}, LXh/c;->p()LXh/c;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    iput-object p1, p0, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 253
    .line 254
    new-instance p1, LXh/b;

    .line 255
    .line 256
    invoke-direct {p1}, LXh/b;-><init>()V

    .line 257
    .line 258
    .line 259
    iput-object p1, p0, Lcom/apple/android/medialibrary/library/a;->r:LXh/b;

    .line 260
    .line 261
    new-instance p1, LXh/b;

    .line 262
    .line 263
    invoke-direct {p1}, LXh/b;-><init>()V

    .line 264
    .line 265
    .line 266
    iput-object p1, p0, Lcom/apple/android/medialibrary/library/a;->s:LXh/b;

    .line 267
    .line 268
    new-instance p1, LXh/b;

    .line 269
    .line 270
    invoke-direct {p1}, LXh/b;-><init>()V

    .line 271
    .line 272
    .line 273
    iput-object p1, p0, Lcom/apple/android/medialibrary/library/a;->t:LXh/b;

    .line 274
    .line 275
    iput-boolean p5, p0, Lcom/apple/android/medialibrary/library/a;->u:Z

    .line 276
    .line 277
    iput-object p6, p0, Lcom/apple/android/medialibrary/library/a;->b:Lcom/apple/android/music/AppleMusicApplication$d;

    .line 278
    .line 279
    iput-object p4, p0, Lcom/apple/android/medialibrary/library/a;->D:Lcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;

    .line 280
    .line 281
    invoke-static {p7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    return-void
.end method

.method public static declared-synchronized Y(Landroid/content/Context;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/apple/android/medialibrary/library/a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;

    .line 5
    .line 6
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1, p0}, Lcom/apple/android/medialibrary/library/a;->o0(Landroid/content/Context;)Lzh/m;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    new-instance v1, LA6/f;

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-direct {v1, v2}, LA6/f;-><init>(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0, v1}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    goto :goto_0

    .line 28
    :catchall_0
    move-exception p0

    .line 29
    goto :goto_1

    .line 30
    :cond_0
    new-instance p0, LA6/b;

    .line 31
    .line 32
    const-string v1, "ERROR invalid instance"

    .line 33
    .line 34
    invoke-direct {p0, v1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 38
    .line 39
    .line 40
    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 41
    :goto_0
    monitor-exit v0

    .line 42
    return-object p0

    .line 43
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 44
    throw p0
.end method

.method public static declared-synchronized Z(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;ZLcom/apple/android/music/AppleMusicApplication$d;Lcom/apple/android/music/X0;Lcom/apple/android/music/V0;Lcom/apple/android/music/U0;Lcom/apple/android/music/W0;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)Lcom/apple/android/medialibrary/library/MediaLibrary;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LA6/b;
        }
    .end annotation

    .line 1
    const-class v1, Lcom/apple/android/medialibrary/library/a;

    .line 2
    .line 3
    monitor-enter v1

    .line 4
    :try_start_0
    sget-object v0, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    :try_start_1
    new-instance v2, Lcom/apple/android/medialibrary/library/a;

    .line 9
    .line 10
    move-object v3, p0

    .line 11
    move-object v4, p1

    .line 12
    move/from16 v5, p2

    .line 13
    .line 14
    move-object/from16 v6, p3

    .line 15
    .line 16
    move/from16 v7, p4

    .line 17
    .line 18
    move-object/from16 v8, p5

    .line 19
    .line 20
    move-object/from16 v9, p6

    .line 21
    .line 22
    move-object/from16 v10, p7

    .line 23
    .line 24
    move-object/from16 v11, p8

    .line 25
    .line 26
    move-object/from16 v12, p9

    .line 27
    .line 28
    move-object/from16 v13, p10

    .line 29
    .line 30
    invoke-direct/range {v2 .. v13}, Lcom/apple/android/medialibrary/library/a;-><init>(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLcom/apple/android/mediaservices/javanative/utils/SVErrorReporter$SVErrorReporterPtr;ZLcom/apple/android/music/AppleMusicApplication$d;Lcom/apple/android/music/X0;Lcom/apple/android/music/V0;Lcom/apple/android/music/U0;Lcom/apple/android/music/W0;Lcom/apple/android/medialibrary/javanative/medialibrary/ssnetwork/PlaylistDialogJNIConnectorKotlin;)V

    .line 31
    .line 32
    .line 33
    sput-object v2, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;

    .line 34
    .line 35
    sget-object p0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 36
    .line 37
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, LXh/c;->c(Ljava/lang/Object;)V
    :try_end_1
    .catch LA6/b; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    move-object p0, v0

    .line 45
    goto :goto_1

    .line 46
    :catch_0
    move-exception v0

    .line 47
    move-object p0, v0

    .line 48
    :try_start_2
    sget-object p1, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 49
    .line 50
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 51
    .line 52
    invoke-virtual {p1, v0}, LXh/c;->c(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_0
    :goto_0
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    sget-object p0, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 64
    .line 65
    monitor-exit v1

    .line 66
    return-object p0

    .line 67
    :goto_1
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 68
    throw p0
.end method

.method public static declared-synchronized d0()Lcom/apple/android/medialibrary/library/MediaLibrary;
    .locals 2

    .line 1
    const-class v0, Lcom/apple/android/medialibrary/library/a;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    monitor-exit v0

    .line 7
    return-object v1

    .line 8
    :catchall_0
    move-exception v1

    .line 9
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    throw v1
.end method


# virtual methods
.method public final A()LXh/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->r:LXh/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final B(Lcom/apple/android/medialibrary/library/MediaLibrary$a;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$a;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget v0, LI6/G;->h:I

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 10
    .line 11
    const-string v1, "library"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 17
    .line 18
    const-string v2, "operationManager"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 24
    .line 25
    const-string v3, "idGenerator"

    .line 26
    .line 27
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v3, LI6/G;

    .line 31
    .line 32
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-direct {v3, v0, p1, p0, v2}, LI6/G;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/MediaLibrary$a;Lcom/apple/android/medialibrary/library/a;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 44
    .line 45
    sget-object p1, LWh/a;->a:LOh/o;

    .line 46
    .line 47
    new-instance p1, LOh/d;

    .line 48
    .line 49
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance p1, LG6/i;

    .line 57
    .line 58
    invoke-direct {p1, v3, v1}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, LMh/f;

    .line 62
    .line 63
    invoke-direct {v0, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 64
    .line 65
    .line 66
    new-instance p0, LG6/h;

    .line 67
    .line 68
    invoke-direct {p0, v3, v1}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 69
    .line 70
    .line 71
    new-instance p1, LMh/d;

    .line 72
    .line 73
    invoke-direct {p1, v0, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 74
    .line 75
    .line 76
    new-instance p0, LG6/j;

    .line 77
    .line 78
    invoke-direct {p0, v3, v1}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, LMh/g;

    .line 82
    .line 83
    invoke-direct {v0, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 84
    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_0
    new-instance p1, LA6/b;

    .line 88
    .line 89
    new-instance v0, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    const-string v1, "setAddToFavoritesBehavior error, state = "

    .line 92
    .line 93
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 97
    .line 98
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0
.end method

.method public final C(LM6/d;LN6/g;)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/LinkedList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0, p2}, Lcom/apple/android/medialibrary/library/a;->D(Ljava/util/List;LN6/g;)Lzh/m;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public final D(Ljava/util/List;LN6/g;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LM6/d;",
            ">;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LF6/k;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "k"

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, v1, LF6/k;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 27
    .line 28
    iput-object p1, v1, LF6/k;->g:Ljava/util/List;

    .line 29
    .line 30
    iput-object p2, v1, LF6/k;->h:LN6/g;

    .line 31
    .line 32
    sget-object p1, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 33
    .line 34
    sget-object p2, LWh/a;->a:LOh/o;

    .line 35
    .line 36
    new-instance p2, LOh/d;

    .line 37
    .line 38
    invoke-direct {p2, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, LG6/i;

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 48
    .line 49
    invoke-direct {p2, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 50
    .line 51
    .line 52
    new-instance v0, LMh/f;

    .line 53
    .line 54
    invoke-direct {v0, p1, p2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 55
    .line 56
    .line 57
    new-instance p1, LG6/h;

    .line 58
    .line 59
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 60
    .line 61
    .line 62
    new-instance p2, LMh/d;

    .line 63
    .line 64
    invoke-direct {p2, v0, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, LG6/j;

    .line 68
    .line 69
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 70
    .line 71
    .line 72
    new-instance p0, LMh/g;

    .line 73
    .line 74
    invoke-direct {p0, p2, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 75
    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_0
    new-instance p1, LA6/b;

    .line 79
    .line 80
    new-instance p2, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v0, "queryEntitiesMetadata error, state = "

    .line 83
    .line 84
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 88
    .line 89
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0
.end method

.method public final E()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 6
    .line 7
    if-ne p0, v1, :cond_1

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sget-object p0, Lcom/apple/android/medialibrary/library/a$a;->a:[I

    .line 12
    .line 13
    iget-object v0, v0, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    aget p0, p0, v0

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    if-eq p0, v0, :cond_0

    .line 23
    .line 24
    const/4 v1, 0x2

    .line 25
    if-eq p0, v1, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x3

    .line 28
    if-eq p0, v1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return v0

    .line 32
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 33
    return p0
.end method

.method public final F(LM6/d;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, LN6/h;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/h$b;->TVSEASONS_FROM_SHOW:LN6/h$b;

    .line 22
    .line 23
    iput-object v0, p1, LN6/h;->o:LN6/h$b;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, LA6/b;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "queryTVSeasonsFromShow error, state = "

    .line 41
    .line 42
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final G(LN6/g;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LN6/h;

    .line 9
    .line 10
    sget-object v1, LN6/h$b;->TVSEASONS_FROM_LIBRARY:LN6/h$b;

    .line 11
    .line 12
    iput-object v1, v0, LN6/h;->o:LN6/h$b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    invoke-static {v0, p1, v1, p0, v2}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p1, LA6/b;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v1, "queryTVSeasonsFromLibrary error, state = "

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final H(LM6/d;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, LN6/h;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/h$b;->ALBUMS_FROM_COMPOSER:LN6/h$b;

    .line 22
    .line 23
    iput-object v0, p1, LN6/h;->o:LN6/h$b;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, LA6/b;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "queryAlbumsFromComposer error, state = "

    .line 41
    .line 42
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final I(Lcom/apple/android/medialibrary/library/MediaLibrary$b;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$b;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LI6/H;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "H"

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, v1, LI6/H;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 27
    .line 28
    iput-object p1, v1, LI6/H;->g:Lcom/apple/android/medialibrary/library/MediaLibrary$b;

    .line 29
    .line 30
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 31
    .line 32
    sget-object v0, LWh/a;->a:LOh/o;

    .line 33
    .line 34
    new-instance v0, LOh/d;

    .line 35
    .line 36
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance v0, LG6/i;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 46
    .line 47
    invoke-direct {v0, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 48
    .line 49
    .line 50
    new-instance v2, LMh/f;

    .line 51
    .line 52
    invoke-direct {v2, p1, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, LG6/h;

    .line 56
    .line 57
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 58
    .line 59
    .line 60
    new-instance v0, LMh/d;

    .line 61
    .line 62
    invoke-direct {v0, v2, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 63
    .line 64
    .line 65
    new-instance p1, LG6/j;

    .line 66
    .line 67
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, LMh/g;

    .line 71
    .line 72
    invoke-direct {p0, v0, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 73
    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_0
    new-instance p1, LA6/b;

    .line 77
    .line 78
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v1, "setAddToPlaylistBehavior error, state = "

    .line 81
    .line 82
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 86
    .line 87
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0
.end method

.method public final J()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final K(LN6/g;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LN6/h;

    .line 9
    .line 10
    sget-object v1, LN6/h$b;->TVSHOWS_FROM_LIBRARY:LN6/h$b;

    .line 11
    .line 12
    iput-object v1, v0, LN6/h;->o:LN6/h$b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    invoke-static {v0, p1, v1, p0, v2}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p1, LA6/b;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v1, "queryTVShowsFromLibrary error, state = "

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final L(LN6/g;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LN6/h;

    .line 9
    .line 10
    sget-object v1, LN6/h$b;->COMPOSERS_FROM_LIBRARY:LN6/h$b;

    .line 11
    .line 12
    iput-object v1, v0, LN6/h;->o:LN6/h$b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    invoke-static {v0, p1, v1, p0, v2}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p1, LA6/b;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v1, "queryComposersFromLibrary error, state = "

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final M(LM6/d;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, LN6/h;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/h$b;->ALBUMS_FROM_GENRE:LN6/h$b;

    .line 22
    .line 23
    iput-object v0, p1, LN6/h;->o:LN6/h$b;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, LA6/b;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "queryAlbumsFromGenre error, state = "

    .line 41
    .line 42
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final N(LM6/d;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, LN6/h;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/h$b;->ITEMS_FROM_COMPOSER:LN6/h$b;

    .line 22
    .line 23
    iput-object v0, p1, LN6/h;->o:LN6/h$b;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, LA6/b;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "queryItemsFromComposer error, state = "

    .line 41
    .line 42
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final O(LN6/g;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LN6/h;

    .line 9
    .line 10
    sget-object v1, LN6/h$b;->GENRES_FROM_LIBRARY:LN6/h$b;

    .line 11
    .line 12
    iput-object v1, v0, LN6/h;->o:LN6/h$b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    invoke-static {v0, p1, v1, p0, v2}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p1, LA6/b;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v1, "queryGenresFromLibrary error, state = "

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final P(LM6/d;)Lzh/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 3
    .line 4
    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public final Q(LM6/d;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, LN6/h;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/h$b;->TVEPISODES_FROM_SEASON:LN6/h$b;

    .line 22
    .line 23
    iput-object v0, p1, LN6/h;->o:LN6/h$b;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, LA6/b;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "queryTVEpisodesFromSeason error, state = "

    .line 41
    .line 42
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final R(LN6/g;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LN6/h;

    .line 9
    .line 10
    sget-object v1, LN6/h$b;->PLAYLISTS_FROM_LIBRARY:LN6/h$b;

    .line 11
    .line 12
    iput-object v1, v0, LN6/h;->o:LN6/h$b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    invoke-static {v0, p1, v1, p0, v2}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p1, LA6/b;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v1, "queryPlaylistsFromLibrary error, state = "

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final S()LXh/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->t:LXh/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final T(LM6/d;Lcom/apple/android/music/model/CollectionItemView;Ljava/lang/String;Z)Lzh/m;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Lcom/apple/android/music/model/CollectionItemView;",
            "Ljava/lang/String;",
            "Z)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget v0, LI6/d;->k:I

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 10
    .line 11
    const-string v0, "library"

    .line 12
    .line 13
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "sourceCollectionItemView"

    .line 17
    .line 18
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 22
    .line 23
    const-string v1, "operationManager"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 29
    .line 30
    const-string v3, "idGenerator"

    .line 31
    .line 32
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object v3, v1

    .line 36
    new-instance v1, LI6/d;

    .line 37
    .line 38
    iget-object v3, v3, LE5/b;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    move-object v6, p0

    .line 47
    move-object v3, p1

    .line 48
    move-object v5, p2

    .line 49
    move-object v8, p3

    .line 50
    move v4, p4

    .line 51
    invoke-direct/range {v1 .. v8}, LI6/d;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;ZLcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/medialibrary/library/a;ILjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 55
    .line 56
    sget-object p1, LWh/a;->a:LOh/o;

    .line 57
    .line 58
    new-instance p1, LOh/d;

    .line 59
    .line 60
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    new-instance p1, LG6/i;

    .line 68
    .line 69
    invoke-direct {p1, v1, v0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 70
    .line 71
    .line 72
    new-instance p2, LMh/f;

    .line 73
    .line 74
    invoke-direct {p2, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 75
    .line 76
    .line 77
    new-instance p0, LG6/h;

    .line 78
    .line 79
    invoke-direct {p0, v1, v0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 80
    .line 81
    .line 82
    new-instance p1, LMh/d;

    .line 83
    .line 84
    invoke-direct {p1, p2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 85
    .line 86
    .line 87
    new-instance p0, LG6/j;

    .line 88
    .line 89
    invoke-direct {p0, v1, v0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 90
    .line 91
    .line 92
    new-instance p2, LMh/g;

    .line 93
    .line 94
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 95
    .line 96
    .line 97
    return-object p2

    .line 98
    :cond_0
    move-object v6, p0

    .line 99
    new-instance p0, LA6/b;

    .line 100
    .line 101
    new-instance p1, Ljava/lang/StringBuilder;

    .line 102
    .line 103
    const-string p2, "addItemToPlaylist error, state = "

    .line 104
    .line 105
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    iget-object p2, v6, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 109
    .line 110
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    return-object p0
.end method

.method public final U(LM6/d;[Lkotlin/Pair;)Lzh/m;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "[",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Lzh/m<",
            "Lx6/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget-object v0, LI6/h;->i:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 12
    .line 13
    const-string v1, "operationManager"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    const-string v2, "idGenerator"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v2, "library"

    .line 26
    .line 27
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v2, "approvalActionData"

    .line 31
    .line 32
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object v2, v1

    .line 36
    new-instance v1, LI6/h;

    .line 37
    .line 38
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    move-object v3, p0

    .line 47
    move-object v5, p1

    .line 48
    move-object v6, p2

    .line 49
    invoke-direct/range {v1 .. v6}, LI6/h;-><init>(ILcom/apple/android/medialibrary/library/a;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;[Lkotlin/Pair;)V

    .line 50
    .line 51
    .line 52
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 53
    .line 54
    sget-object p1, LWh/a;->a:LOh/o;

    .line 55
    .line 56
    new-instance p1, LOh/d;

    .line 57
    .line 58
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    new-instance p1, LG6/i;

    .line 66
    .line 67
    invoke-direct {p1, v1, v0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 68
    .line 69
    .line 70
    new-instance p2, LMh/f;

    .line 71
    .line 72
    invoke-direct {p2, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 73
    .line 74
    .line 75
    new-instance p0, LG6/h;

    .line 76
    .line 77
    invoke-direct {p0, v1, v0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 78
    .line 79
    .line 80
    new-instance p1, LMh/d;

    .line 81
    .line 82
    invoke-direct {p1, p2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 83
    .line 84
    .line 85
    new-instance p0, LG6/j;

    .line 86
    .line 87
    invoke-direct {p0, v1, v0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 88
    .line 89
    .line 90
    new-instance p2, LMh/g;

    .line 91
    .line 92
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 93
    .line 94
    .line 95
    return-object p2

    .line 96
    :cond_0
    move-object v3, p0

    .line 97
    new-instance p0, LA6/b;

    .line 98
    .line 99
    new-instance p1, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string p2, "approveCollaboration error, state = "

    .line 102
    .line 103
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object p2, v3, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0
.end method

.method public final V(LM6/d;Z)Lzh/m;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Z)",
            "Lzh/m<",
            "Lx6/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget-object v0, LI6/i;->i:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 12
    .line 13
    const-string v1, "operationManager"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    const-string v2, "idGenerator"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v2, "library"

    .line 26
    .line 27
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    move-object v2, v1

    .line 31
    new-instance v1, LI6/i;

    .line 32
    .line 33
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    move-object v3, p0

    .line 42
    move-object v5, p1

    .line 43
    move v6, p2

    .line 44
    invoke-direct/range {v1 .. v6}, LI6/i;-><init>(ILcom/apple/android/medialibrary/library/a;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;Z)V

    .line 45
    .line 46
    .line 47
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 48
    .line 49
    sget-object p1, LWh/a;->a:LOh/o;

    .line 50
    .line 51
    new-instance p1, LOh/d;

    .line 52
    .line 53
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    new-instance p1, LG6/i;

    .line 61
    .line 62
    invoke-direct {p1, v1, v0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 63
    .line 64
    .line 65
    new-instance p2, LMh/f;

    .line 66
    .line 67
    invoke-direct {p2, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, LG6/h;

    .line 71
    .line 72
    invoke-direct {p0, v1, v0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 73
    .line 74
    .line 75
    new-instance p1, LMh/d;

    .line 76
    .line 77
    invoke-direct {p1, p2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 78
    .line 79
    .line 80
    new-instance p0, LG6/j;

    .line 81
    .line 82
    invoke-direct {p0, v1, v0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 83
    .line 84
    .line 85
    new-instance p2, LMh/g;

    .line 86
    .line 87
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 88
    .line 89
    .line 90
    return-object p2

    .line 91
    :cond_0
    move-object v3, p0

    .line 92
    new-instance p0, LA6/b;

    .line 93
    .line 94
    new-instance p1, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string p2, "changeCollaborationInviteType error, state = "

    .line 97
    .line 98
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget-object p2, v3, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 102
    .line 103
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0
.end method

.method public final W()Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    iget-object v3, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 13
    .line 14
    invoke-static {v0, v2, p0, v3, v1}, LI6/m;->v(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/a;LE6/a;LE5/b;)LMh/g;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_0
    new-instance v0, LA6/b;

    .line 20
    .line 21
    new-instance v1, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v2, "clearDownloadedItems error, state = "

    .line 24
    .line 25
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 29
    .line 30
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-direct {v0, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-static {v0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public final X(Ljava/util/ArrayList;)Lzh/m;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    invoke-static {v0, p1, p0, v1, v2}, LI6/m;->v(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/util/ArrayList;Lcom/apple/android/medialibrary/library/a;LE6/a;LE5/b;)LMh/g;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p1, LA6/b;

    .line 19
    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v1, "clearDownloadedItems error, state = "

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public final a(Ljava/util/ArrayList;)Lzh/m;
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LI6/c;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "c"

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, v1, LI6/c;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 27
    .line 28
    iput-object p1, v1, LI6/c;->g:Ljava/util/ArrayList;

    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    iput-boolean p1, v1, LI6/c;->h:Z

    .line 32
    .line 33
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 34
    .line 35
    sget-object v0, LWh/a;->a:LOh/o;

    .line 36
    .line 37
    new-instance v0, LOh/d;

    .line 38
    .line 39
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v0, LG6/i;

    .line 47
    .line 48
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 49
    .line 50
    invoke-direct {v0, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 51
    .line 52
    .line 53
    new-instance v2, LMh/f;

    .line 54
    .line 55
    invoke-direct {v2, p1, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 56
    .line 57
    .line 58
    new-instance p1, LG6/h;

    .line 59
    .line 60
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 61
    .line 62
    .line 63
    new-instance v0, LMh/d;

    .line 64
    .line 65
    invoke-direct {v0, v2, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 66
    .line 67
    .line 68
    new-instance p1, LG6/j;

    .line 69
    .line 70
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 71
    .line 72
    .line 73
    new-instance p0, LMh/g;

    .line 74
    .line 75
    invoke-direct {p0, v0, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 76
    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_0
    new-instance p1, LA6/b;

    .line 80
    .line 81
    new-instance v0, Ljava/lang/StringBuilder;

    .line 82
    .line 83
    const-string v1, "addToLibrary error, state = "

    .line 84
    .line 85
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 89
    .line 90
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    return-object p0
.end method

.method public final a0()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->libraryDownloadRevisionNumber()I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    int-to-long v0, p0

    .line 18
    return-wide v0

    .line 19
    :cond_0
    const-wide/16 v0, -0x1

    .line 20
    .line 21
    return-wide v0
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)Lzh/m;
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget v0, LI6/L;->j:I

    .line 10
    .line 11
    const-string v0, "library"

    .line 12
    .line 13
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "entities"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "looksUps"

    .line 22
    .line 23
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 27
    .line 28
    const-string v1, "idGenerator"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, LI6/L;

    .line 34
    .line 35
    iget-object v0, v0, LE5/b;->a:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    move-object v5, p0

    .line 44
    move-object v3, p1

    .line 45
    move-object v4, p2

    .line 46
    invoke-direct/range {v1 .. v6}, LI6/L;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/util/List;Ljava/util/List;Lcom/apple/android/medialibrary/library/a;I)V

    .line 47
    .line 48
    .line 49
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 50
    .line 51
    sget-object p1, LWh/a;->a:LOh/o;

    .line 52
    .line 53
    new-instance p1, LOh/d;

    .line 54
    .line 55
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    new-instance p1, LG6/i;

    .line 63
    .line 64
    iget-object p2, v5, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 65
    .line 66
    invoke-direct {p1, v1, p2}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 67
    .line 68
    .line 69
    new-instance v0, LMh/f;

    .line 70
    .line 71
    invoke-direct {v0, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 72
    .line 73
    .line 74
    new-instance p0, LG6/h;

    .line 75
    .line 76
    invoke-direct {p0, v1, p2}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 77
    .line 78
    .line 79
    new-instance p1, LMh/d;

    .line 80
    .line 81
    invoke-direct {p1, v0, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 82
    .line 83
    .line 84
    new-instance p0, LG6/j;

    .line 85
    .line 86
    invoke-direct {p0, v1, p2}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 87
    .line 88
    .line 89
    new-instance p2, LMh/g;

    .line 90
    .line 91
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 92
    .line 93
    .line 94
    return-object p2

    .line 95
    :cond_0
    move-object v5, p0

    .line 96
    new-instance p0, LA6/b;

    .line 97
    .line 98
    new-instance p1, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string p2, "setItemLikeState error, state = "

    .line 101
    .line 102
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object p2, v5, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 106
    .line 107
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0
.end method

.method public final b0(LM6/d;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            ")",
            "Lzh/m<",
            "Lx6/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget-object v1, LI6/r;->h:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 12
    .line 13
    const-string v2, "operationManager"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    const-string v3, "idGenerator"

    .line 21
    .line 22
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v3, "library"

    .line 26
    .line 27
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v3, LI6/r;

    .line 31
    .line 32
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-direct {v3, v2, p1, v0, p0}, LI6/r;-><init>(ILM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 44
    .line 45
    sget-object p1, LWh/a;->a:LOh/o;

    .line 46
    .line 47
    new-instance p1, LOh/d;

    .line 48
    .line 49
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance p1, LG6/i;

    .line 57
    .line 58
    invoke-direct {p1, v3, v1}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, LMh/f;

    .line 62
    .line 63
    invoke-direct {v0, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 64
    .line 65
    .line 66
    new-instance p0, LG6/h;

    .line 67
    .line 68
    invoke-direct {p0, v3, v1}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 69
    .line 70
    .line 71
    new-instance p1, LMh/d;

    .line 72
    .line 73
    invoke-direct {p1, v0, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 74
    .line 75
    .line 76
    new-instance p0, LG6/j;

    .line 77
    .line 78
    invoke-direct {p0, v3, v1}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, LMh/g;

    .line 82
    .line 83
    invoke-direct {v0, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 84
    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_0
    new-instance p1, LA6/b;

    .line 88
    .line 89
    new-instance v0, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    const-string v1, "endCollaboration error, state = "

    .line 92
    .line 93
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 97
    .line 98
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0
.end method

.method public final c()Lcom/apple/android/medialibrary/results/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c0(Landroid/content/Context;)Lzh/m;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->E()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    new-instance v7, Lcom/apple/android/medialibrary/library/a$b;

    .line 6
    .line 7
    invoke-direct {v7, p0}, Lcom/apple/android/medialibrary/library/a$b;-><init>(Lcom/apple/android/medialibrary/library/a;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 11
    .line 12
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 16
    .line 17
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 21
    .line 22
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 23
    .line 24
    if-ne v1, v2, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 27
    .line 28
    if-eqz v1, :cond_0

    .line 29
    .line 30
    iget-object v1, v1, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 31
    .line 32
    if-eqz v1, :cond_0

    .line 33
    .line 34
    sget-object v2, Lcom/apple/android/medialibrary/results/h$a;->ResourcesFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 35
    .line 36
    if-ne v1, v2, :cond_0

    .line 37
    .line 38
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 39
    .line 40
    iput-object v1, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 41
    .line 42
    :cond_0
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 43
    .line 44
    sget-object v2, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 45
    .line 46
    if-eq v1, v2, :cond_3

    .line 47
    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    const-string v0, "ML trying to initialize in an invalid state "

    .line 54
    .line 55
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-eqz p1, :cond_2

    .line 68
    .line 69
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->log(Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    new-instance p1, LA6/b;

    .line 83
    .line 84
    new-instance v0, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string v1, "initialize error, state = "

    .line 87
    .line 88
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 92
    .line 93
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    new-instance v0, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 101
    .line 102
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->InvalidState:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 103
    .line 104
    invoke-direct {v0, v1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V

    .line 105
    .line 106
    .line 107
    invoke-direct {p1, p0, v0}, LA6/b;-><init>(Ljava/lang/String;Lcom/apple/android/medialibrary/results/SVMediaError;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0

    .line 115
    :cond_3
    :goto_0
    new-instance v1, LI6/u;

    .line 116
    .line 117
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 118
    .line 119
    iget-object v0, v0, LE5/b;->a:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 122
    .line 123
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 124
    .line 125
    .line 126
    move-result v9

    .line 127
    iget-boolean v4, p0, Lcom/apple/android/medialibrary/library/a;->n:Z

    .line 128
    .line 129
    iget-boolean v11, p0, Lcom/apple/android/medialibrary/library/a;->u:Z

    .line 130
    .line 131
    iget-object v3, p0, Lcom/apple/android/medialibrary/library/a;->o:Lcom/apple/android/music/download/b;

    .line 132
    .line 133
    iget-object v5, p0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 134
    .line 135
    iget-object v6, p0, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 136
    .line 137
    move-object v10, p0

    .line 138
    move-object v8, p0

    .line 139
    move-object v2, p1

    .line 140
    invoke-direct/range {v1 .. v11}, LI6/u;-><init>(Landroid/content/Context;Lcom/apple/android/music/download/b;ZLXh/c;LXh/c;Lcom/apple/android/medialibrary/library/a$b;Lcom/apple/android/medialibrary/library/a;ILcom/apple/android/medialibrary/library/a;Z)V

    .line 141
    .line 142
    .line 143
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 144
    .line 145
    sget-object p1, LWh/a;->a:LOh/o;

    .line 146
    .line 147
    new-instance p1, LOh/d;

    .line 148
    .line 149
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    new-instance p1, LG6/i;

    .line 157
    .line 158
    iget-object v0, v8, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 159
    .line 160
    invoke-direct {p1, v1, v0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 161
    .line 162
    .line 163
    new-instance v2, LMh/f;

    .line 164
    .line 165
    invoke-direct {v2, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 166
    .line 167
    .line 168
    new-instance p0, LG6/h;

    .line 169
    .line 170
    invoke-direct {p0, v1, v0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 171
    .line 172
    .line 173
    new-instance p1, LMh/d;

    .line 174
    .line 175
    invoke-direct {p1, v2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 176
    .line 177
    .line 178
    new-instance p0, LG6/j;

    .line 179
    .line 180
    invoke-direct {p0, v1, v0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 181
    .line 182
    .line 183
    new-instance v0, LMh/g;

    .line 184
    .line 185
    invoke-direct {v0, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 186
    .line 187
    .line 188
    return-object v0
.end method

.method public final d(LM6/d;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, LN6/h;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/h$b;->ITEMS_FROM_ALBUM:LN6/h$b;

    .line 22
    .line 23
    iput-object v0, p1, LN6/h;->o:LN6/h$b;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, LA6/b;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "queryItemsFromAlbum error, state = "

    .line 41
    .line 42
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final e(LM6/d;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, LN6/h;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/h$b;->ITEMS_FROM_PLAYLIST:LN6/h$b;

    .line 22
    .line 23
    iput-object v0, p1, LN6/h;->o:LN6/h$b;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, LA6/b;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "queryItemsFromPlaylist error, state = "

    .line 41
    .line 42
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final e0()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 4
    .line 5
    if-eq p0, v0, :cond_1

    .line 6
    .line 7
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->RESET_SYNC_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 8
    .line 9
    if-eq p0, v0, :cond_1

    .line 10
    .line 11
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIAL_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 12
    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->VALIDATING:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 16
    .line 17
    if-ne p0, v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0
.end method

.method public final f()LXh/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f0()Z
    .locals 1

    .line 1
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 14
    .line 15
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ITEMS_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 16
    .line 17
    if-eq p0, v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->CONTAINERS_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 20
    .line 21
    if-eq p0, v0, :cond_0

    .line 22
    .line 23
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->LYRICS_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 24
    .line 25
    if-eq p0, v0, :cond_0

    .line 26
    .line 27
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->TASTES_INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 28
    .line 29
    if-ne p0, v0, :cond_1

    .line 30
    .line 31
    :cond_0
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_1
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public final g(LN6/g;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LN6/h;

    .line 9
    .line 10
    sget-object v1, LN6/h$b;->ITEMS_FROM_LIBRARY:LN6/h$b;

    .line 11
    .line 12
    iput-object v1, v0, LN6/h;->o:LN6/h$b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    invoke-static {v0, p1, v1, p0, v2}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p1, LA6/b;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v1, "queryItemsFromLibrary error, state = "

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final g0(Ljava/lang/String;Ljava/lang/String;)Lzh/m;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lzh/m<",
            "Lx6/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget-object v0, LI6/v;->i:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 12
    .line 13
    const-string v1, "operationManager"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    const-string v2, "idGenerator"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v2, "library"

    .line 26
    .line 27
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v2, "playlistGlobalId"

    .line 31
    .line 32
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    const-string v2, "inviteUrl"

    .line 36
    .line 37
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    move-object v2, v1

    .line 41
    new-instance v1, LI6/v;

    .line 42
    .line 43
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    move-object v3, p0

    .line 52
    move-object v5, p1

    .line 53
    move-object v6, p2

    .line 54
    invoke-direct/range {v1 .. v6}, LI6/v;-><init>(ILcom/apple/android/medialibrary/library/a;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 58
    .line 59
    sget-object p1, LWh/a;->a:LOh/o;

    .line 60
    .line 61
    new-instance p1, LOh/d;

    .line 62
    .line 63
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    new-instance p1, LG6/i;

    .line 71
    .line 72
    invoke-direct {p1, v1, v0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 73
    .line 74
    .line 75
    new-instance p2, LMh/f;

    .line 76
    .line 77
    invoke-direct {p2, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 78
    .line 79
    .line 80
    new-instance p0, LG6/h;

    .line 81
    .line 82
    invoke-direct {p0, v1, v0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 83
    .line 84
    .line 85
    new-instance p1, LMh/d;

    .line 86
    .line 87
    invoke-direct {p1, p2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 88
    .line 89
    .line 90
    new-instance p0, LG6/j;

    .line 91
    .line 92
    invoke-direct {p0, v1, v0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 93
    .line 94
    .line 95
    new-instance p2, LMh/g;

    .line 96
    .line 97
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 98
    .line 99
    .line 100
    return-object p2

    .line 101
    :cond_0
    move-object v3, p0

    .line 102
    new-instance p0, LA6/b;

    .line 103
    .line 104
    new-instance p1, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string p2, "joinCollaboration error, state = "

    .line 107
    .line 108
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    iget-object p2, v3, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 112
    .line 113
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    return-object p0
.end method

.method public final h(LN6/g;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LN6/h;

    .line 9
    .line 10
    sget-object v1, LN6/h$b;->ARTISTS_FROM_LIBRARY:LN6/h$b;

    .line 11
    .line 12
    iput-object v1, v0, LN6/h;->o:LN6/h$b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    invoke-static {v0, p1, v1, p0, v2}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p1, LA6/b;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v1, "queryArtistsFromLibrary error, state = "

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final h0()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->m:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0
.end method

.method public final i()LXh/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final i0(LM6/d;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            ")",
            "Lzh/m<",
            "Lx6/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget-object v1, LI6/w;->h:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 12
    .line 13
    const-string v2, "operationManager"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    const-string v3, "idGenerator"

    .line 21
    .line 22
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v3, "library"

    .line 26
    .line 27
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v3, LI6/w;

    .line 31
    .line 32
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-direct {v3, v2, p1, v0, p0}, LI6/w;-><init>(ILM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 44
    .line 45
    sget-object p1, LWh/a;->a:LOh/o;

    .line 46
    .line 47
    new-instance p1, LOh/d;

    .line 48
    .line 49
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance p1, LG6/i;

    .line 57
    .line 58
    invoke-direct {p1, v3, v1}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, LMh/f;

    .line 62
    .line 63
    invoke-direct {v0, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 64
    .line 65
    .line 66
    new-instance p0, LG6/h;

    .line 67
    .line 68
    invoke-direct {p0, v3, v1}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 69
    .line 70
    .line 71
    new-instance p1, LMh/d;

    .line 72
    .line 73
    invoke-direct {p1, v0, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 74
    .line 75
    .line 76
    new-instance p0, LG6/j;

    .line 77
    .line 78
    invoke-direct {p0, v3, v1}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, LMh/g;

    .line 82
    .line 83
    invoke-direct {v0, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 84
    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_0
    new-instance p1, LA6/b;

    .line 88
    .line 89
    new-instance v0, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    const-string v1, "leaveCollaboration error, state = "

    .line 92
    .line 93
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 97
    .line 98
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0
.end method

.method public final isReady()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->INITIALIZED:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 6
    .line 7
    if-ne p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final j(Ljava/util/Map;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$e;",
            "LN6/g;",
            ">;)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    invoke-static {v0, p1, v1, p0, v2}, LF6/c;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/util/Map;LE6/a;Lcom/apple/android/medialibrary/library/a;LE5/b;)LMh/g;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    new-instance p1, LA6/b;

    .line 19
    .line 20
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v1, "queryEntitiesFromLibrary error, state = "

    .line 23
    .line 24
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
.end method

.method public final j0(Ljava/util/List;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LM6/d;",
            ">;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p2

    .line 8
    check-cast v0, LN6/h;

    .line 9
    .line 10
    sget-object v1, LN6/h$b;->ITEMS_METADATA:LN6/h$b;

    .line 11
    .line 12
    iput-object v1, v0, LN6/h;->o:LN6/h$b;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, LN6/h;->l(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 22
    .line 23
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    new-instance p1, LA6/b;

    .line 29
    .line 30
    new-instance p2, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    const-string v0, "queryItemsFromEntities error, state = "

    .line 33
    .line 34
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 38
    .line 39
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
.end method

.method public final k(LM6/d;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, LN6/h;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/h$b;->ITEMS_FROM_ARTIST:LN6/h$b;

    .line 22
    .line 23
    iput-object v0, p1, LN6/h;->o:LN6/h$b;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, LA6/b;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "queryItemsFromArtist error, state = "

    .line 41
    .line 42
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final k0()Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LF6/e;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    sget-object v3, LF6/e;->g:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, v1, LF6/e;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 27
    .line 28
    sget-object v0, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 29
    .line 30
    sget-object v2, LWh/a;->a:LOh/o;

    .line 31
    .line 32
    new-instance v2, LOh/d;

    .line 33
    .line 34
    invoke-direct {v2, v0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    new-instance v2, LG6/i;

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 44
    .line 45
    invoke-direct {v2, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 46
    .line 47
    .line 48
    new-instance v3, LMh/f;

    .line 49
    .line 50
    invoke-direct {v3, v0, v2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, LG6/h;

    .line 54
    .line 55
    invoke-direct {v0, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 56
    .line 57
    .line 58
    new-instance v2, LMh/d;

    .line 59
    .line 60
    invoke-direct {v2, v3, v0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 61
    .line 62
    .line 63
    new-instance v0, LG6/j;

    .line 64
    .line 65
    invoke-direct {v0, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 66
    .line 67
    .line 68
    new-instance p0, LMh/g;

    .line 69
    .line 70
    invoke-direct {p0, v2, v0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 71
    .line 72
    .line 73
    return-object p0

    .line 74
    :cond_0
    new-instance v0, LA6/b;

    .line 75
    .line 76
    new-instance v1, Ljava/lang/StringBuilder;

    .line 77
    .line 78
    const-string v2, "queryItemsFromHistoryPlaylist error, state = "

    .line 79
    .line 80
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 84
    .line 85
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    invoke-direct {v0, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 93
    .line 94
    .line 95
    invoke-static {v0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0
.end method

.method public final l()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final l0(Z)Lzh/m;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    sget v0, LF6/m;->f:I

    .line 8
    .line 9
    new-instance v0, LN6/a$b;

    .line 10
    .line 11
    invoke-direct {v0}, LN6/a$b;-><init>()V

    .line 12
    .line 13
    .line 14
    sget-object v1, LN6/a$a;->ALBUM:LN6/a$a;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 17
    .line 18
    .line 19
    sget-object v1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 20
    .line 21
    invoke-virtual {v0, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 22
    .line 23
    .line 24
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, LN6/a$b;->e(LN6/g$c;)V

    .line 27
    .line 28
    .line 29
    sget-object v2, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 30
    .line 31
    invoke-virtual {v0, v2}, LN6/a$b;->c(LN6/g$c;)V

    .line 32
    .line 33
    .line 34
    sget-object v3, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 35
    .line 36
    invoke-virtual {v0, v3}, LN6/a$b;->c(LN6/g$c;)V

    .line 37
    .line 38
    .line 39
    sget-object v3, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 40
    .line 41
    invoke-virtual {v0, v3}, LN6/a$b;->c(LN6/g$c;)V

    .line 42
    .line 43
    .line 44
    const/4 v3, 0x1

    .line 45
    iput-boolean v3, v0, LN6/h$a;->k:Z

    .line 46
    .line 47
    sget-object v4, LN6/l$a;->BY_PIN_POSITION:LN6/l$a;

    .line 48
    .line 49
    sget-object v5, LN6/l$b;->ASCENDING_ORDER:LN6/l$b;

    .line 50
    .line 51
    new-instance v6, LN6/l;

    .line 52
    .line 53
    invoke-direct {v6, v4, v5}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 54
    .line 55
    .line 56
    iput-object v6, v0, LN6/h$a;->a:LN6/l;

    .line 57
    .line 58
    if-eqz p1, :cond_0

    .line 59
    .line 60
    sget-object v6, LN6/g$a;->Downloaded:LN6/g$a;

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    sget-object v6, LN6/g$a;->None:LN6/g$a;

    .line 64
    .line 65
    :goto_0
    iput-object v6, v0, LN6/a$b;->o:LN6/g$a;

    .line 66
    .line 67
    new-instance v6, LN6/i$a;

    .line 68
    .line 69
    invoke-direct {v6}, LN6/i$a;-><init>()V

    .line 70
    .line 71
    .line 72
    const/4 v7, 0x0

    .line 73
    iput-boolean v7, v6, LN6/i$a;->p:Z

    .line 74
    .line 75
    iput-boolean v3, v6, LN6/i$a;->n:Z

    .line 76
    .line 77
    iput-boolean v7, v6, LN6/i$a;->r:Z

    .line 78
    .line 79
    iput-boolean v3, v6, LN6/h$a;->k:Z

    .line 80
    .line 81
    new-instance v8, LN6/l;

    .line 82
    .line 83
    invoke-direct {v8, v4, v5}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 84
    .line 85
    .line 86
    iput-object v8, v6, LN6/h$a;->a:LN6/l;

    .line 87
    .line 88
    if-eqz p1, :cond_1

    .line 89
    .line 90
    sget-object v8, LN6/g$a;->Downloaded:LN6/g$a;

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_1
    sget-object v8, LN6/g$a;->None:LN6/g$a;

    .line 94
    .line 95
    :goto_1
    iput-object v8, v6, LN6/h$a;->c:LN6/g$a;

    .line 96
    .line 97
    new-instance v8, LN6/f$a;

    .line 98
    .line 99
    invoke-direct {v8}, LN6/f$a;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-boolean v3, v8, LN6/h$a;->f:Z

    .line 103
    .line 104
    iput-boolean v3, v8, LN6/h$a;->k:Z

    .line 105
    .line 106
    invoke-virtual {v8, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v8, v2}, LN6/f$a;->b(LN6/g$c;)V

    .line 110
    .line 111
    .line 112
    new-instance v9, LN6/l;

    .line 113
    .line 114
    invoke-direct {v9, v4, v5}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 115
    .line 116
    .line 117
    iput-object v9, v8, LN6/h$a;->a:LN6/l;

    .line 118
    .line 119
    if-eqz p1, :cond_2

    .line 120
    .line 121
    sget-object v9, LN6/g$a;->Downloaded:LN6/g$a;

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_2
    sget-object v9, LN6/g$a;->None:LN6/g$a;

    .line 125
    .line 126
    :goto_2
    iput-object v9, v8, LN6/h$a;->c:LN6/g$a;

    .line 127
    .line 128
    new-instance v9, LN6/b$a;

    .line 129
    .line 130
    invoke-direct {v9}, LN6/b$a;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v1}, LN6/g$c;->a()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    iput v1, v9, LN6/b$a;->m:I

    .line 138
    .line 139
    invoke-virtual {v2}, LN6/g$c;->a()I

    .line 140
    .line 141
    .line 142
    move-result v2

    .line 143
    or-int/2addr v1, v2

    .line 144
    iput v1, v9, LN6/b$a;->m:I

    .line 145
    .line 146
    iput-boolean v7, v9, LN6/b$a;->n:Z

    .line 147
    .line 148
    iput-boolean v3, v9, LN6/h$a;->k:Z

    .line 149
    .line 150
    new-instance v1, LN6/l;

    .line 151
    .line 152
    invoke-direct {v1, v4, v5}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 153
    .line 154
    .line 155
    iput-object v1, v9, LN6/h$a;->a:LN6/l;

    .line 156
    .line 157
    if-eqz p1, :cond_3

    .line 158
    .line 159
    sget-object p1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_3
    sget-object p1, LN6/g$a;->None:LN6/g$a;

    .line 163
    .line 164
    :goto_3
    iput-object p1, v9, LN6/h$a;->c:LN6/g$a;

    .line 165
    .line 166
    new-instance p1, Ljava/util/HashMap;

    .line 167
    .line 168
    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 169
    .line 170
    .line 171
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 172
    .line 173
    invoke-virtual {v0}, LN6/a$b;->a()LN6/g;

    .line 174
    .line 175
    .line 176
    move-result-object v0

    .line 177
    invoke-virtual {p1, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 181
    .line 182
    invoke-virtual {v6}, LN6/i$a;->a()LN6/g;

    .line 183
    .line 184
    .line 185
    move-result-object v1

    .line 186
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeTrack:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 190
    .line 191
    new-instance v1, LN6/f;

    .line 192
    .line 193
    invoke-direct {v1, v8}, LN6/f;-><init>(LN6/f$a;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbumArtist:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 200
    .line 201
    new-instance v1, LN6/b;

    .line 202
    .line 203
    invoke-direct {v1, v9}, LN6/b;-><init>(LN6/b$a;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 210
    .line 211
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 212
    .line 213
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 214
    .line 215
    invoke-static {v0, p1, v1, p0, v2}, LF6/c;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/util/Map;LE6/a;Lcom/apple/android/medialibrary/library/a;LE5/b;)LMh/g;

    .line 216
    .line 217
    .line 218
    move-result-object p0

    .line 219
    return-object p0

    .line 220
    :cond_4
    new-instance p1, LA6/b;

    .line 221
    .line 222
    new-instance v0, Ljava/lang/StringBuilder;

    .line 223
    .line 224
    const-string v1, "queryPinsFromLibrary error, state = "

    .line 225
    .line 226
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 230
    .line 231
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object p0

    .line 238
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 242
    .line 243
    .line 244
    move-result-object p0

    .line 245
    return-object p0
.end method

.method public final m(LM6/d;Z)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Z)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LI6/o;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "o"

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, v1, LI6/o;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 27
    .line 28
    iput-object p1, v1, LI6/o;->g:LM6/d;

    .line 29
    .line 30
    iput-boolean p2, v1, LI6/o;->h:Z

    .line 31
    .line 32
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 33
    .line 34
    sget-object p2, LWh/a;->a:LOh/o;

    .line 35
    .line 36
    new-instance p2, LOh/d;

    .line 37
    .line 38
    invoke-direct {p2, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance p2, LG6/i;

    .line 46
    .line 47
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 48
    .line 49
    invoke-direct {p2, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 50
    .line 51
    .line 52
    new-instance v0, LMh/f;

    .line 53
    .line 54
    invoke-direct {v0, p1, p2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 55
    .line 56
    .line 57
    new-instance p1, LG6/h;

    .line 58
    .line 59
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 60
    .line 61
    .line 62
    new-instance p2, LMh/d;

    .line 63
    .line 64
    invoke-direct {p2, v0, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 65
    .line 66
    .line 67
    new-instance p1, LG6/j;

    .line 68
    .line 69
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 70
    .line 71
    .line 72
    new-instance p0, LMh/g;

    .line 73
    .line 74
    invoke-direct {p0, p2, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 75
    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_0
    new-instance p1, LA6/b;

    .line 79
    .line 80
    new-instance p2, Ljava/lang/StringBuilder;

    .line 81
    .line 82
    const-string v0, "deleteFromLibrary error, state = "

    .line 83
    .line 84
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 88
    .line 89
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0
.end method

.method public final m0(LM6/d;Z)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Z)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LN6/f$a;

    .line 8
    .line 9
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, LN6/f;

    .line 13
    .line 14
    invoke-direct {v1, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    xor-int/lit8 p1, p2, 0x1

    .line 26
    .line 27
    iput-boolean p1, v1, LN6/h;->f:Z

    .line 28
    .line 29
    invoke-virtual {v1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 30
    .line 31
    .line 32
    sget-object p1, LN6/h$b;->COLLABORATORS_FROM_PLAYLIST:LN6/h$b;

    .line 33
    .line 34
    iput-object p1, v1, LN6/h;->o:LN6/h$b;

    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 37
    .line 38
    iget-object p2, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 39
    .line 40
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 41
    .line 42
    invoke-static {p1, v1, p2, p0, v0}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_0
    new-instance p1, LA6/b;

    .line 48
    .line 49
    new-instance p2, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v0, "queryItemsFromPlaylist error, state = "

    .line 52
    .line 53
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 57
    .line 58
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public final n()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 2
    .line 3
    return-object p0
.end method

.method public final n0(LM6/d;Ljava/lang/String;)Lzh/m;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Ljava/lang/String;",
            ")",
            "Lzh/m<",
            "Lx6/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget-object v0, LI6/A;->i:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 12
    .line 13
    const-string v1, "operationManager"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    const-string v2, "idGenerator"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v2, "library"

    .line 26
    .line 27
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const-string v2, "socialProfileId"

    .line 31
    .line 32
    invoke-static {p2, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    move-object v2, v1

    .line 36
    new-instance v1, LI6/A;

    .line 37
    .line 38
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 41
    .line 42
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    move-object v5, p0

    .line 47
    move-object v3, p1

    .line 48
    move-object v6, p2

    .line 49
    invoke-direct/range {v1 .. v6}, LI6/A;-><init>(ILM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 53
    .line 54
    sget-object p1, LWh/a;->a:LOh/o;

    .line 55
    .line 56
    new-instance p1, LOh/d;

    .line 57
    .line 58
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    new-instance p1, LG6/i;

    .line 66
    .line 67
    invoke-direct {p1, v1, v0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 68
    .line 69
    .line 70
    new-instance p2, LMh/f;

    .line 71
    .line 72
    invoke-direct {p2, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 73
    .line 74
    .line 75
    new-instance p0, LG6/h;

    .line 76
    .line 77
    invoke-direct {p0, v1, v0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 78
    .line 79
    .line 80
    new-instance p1, LMh/d;

    .line 81
    .line 82
    invoke-direct {p1, p2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 83
    .line 84
    .line 85
    new-instance p0, LG6/j;

    .line 86
    .line 87
    invoke-direct {p0, v1, v0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 88
    .line 89
    .line 90
    new-instance p2, LMh/g;

    .line 91
    .line 92
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 93
    .line 94
    .line 95
    return-object p2

    .line 96
    :cond_0
    move-object v5, p0

    .line 97
    new-instance p0, LA6/b;

    .line 98
    .line 99
    new-instance p1, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string p2, "removeCollaboration error, state = "

    .line 102
    .line 103
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget-object p2, v5, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    return-object p0
.end method

.method public final o(Z)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LI6/q;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    sget-object v3, LI6/q;->h:Ljava/lang/String;

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, v1, LI6/q;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 27
    .line 28
    iput-boolean p1, v1, LI6/q;->g:Z

    .line 29
    .line 30
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 31
    .line 32
    sget-object v0, LWh/a;->a:LOh/o;

    .line 33
    .line 34
    new-instance v0, LOh/d;

    .line 35
    .line 36
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance v0, LG6/i;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 46
    .line 47
    invoke-direct {v0, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 48
    .line 49
    .line 50
    new-instance v2, LMh/f;

    .line 51
    .line 52
    invoke-direct {v2, p1, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, LG6/h;

    .line 56
    .line 57
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 58
    .line 59
    .line 60
    new-instance v0, LMh/d;

    .line 61
    .line 62
    invoke-direct {v0, v2, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 63
    .line 64
    .line 65
    new-instance p1, LG6/j;

    .line 66
    .line 67
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, LMh/g;

    .line 71
    .line 72
    invoke-direct {p0, v0, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 73
    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_0
    new-instance p1, LA6/b;

    .line 77
    .line 78
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v1, "enablePrivateListening error, state = "

    .line 81
    .line 82
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 86
    .line 87
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0
.end method

.method public final o0(Landroid/content/Context;)Lzh/m;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 3
    .line 4
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 5
    .line 6
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 10
    .line 11
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IDLE:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 12
    .line 13
    if-eq v0, v1, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/medialibrary/library/a$b;

    .line 18
    .line 19
    invoke-direct {v1, p0}, Lcom/apple/android/medialibrary/library/a$b;-><init>(Lcom/apple/android/medialibrary/library/a;)V

    .line 20
    .line 21
    .line 22
    new-instance v2, LI6/D;

    .line 23
    .line 24
    iget-object v3, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 25
    .line 26
    iget-object v3, v3, LE5/b;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v3, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const-string v4, "D"

    .line 35
    .line 36
    invoke-direct {v2, v3, v4, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 37
    .line 38
    .line 39
    iput-object p1, v2, LI6/D;->f:Landroid/content/Context;

    .line 40
    .line 41
    iput-object v0, v2, LI6/D;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 42
    .line 43
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->p:LXh/c;

    .line 44
    .line 45
    iput-object v0, v2, LI6/D;->h:LXh/c;

    .line 46
    .line 47
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 48
    .line 49
    iput-object v0, v2, LI6/D;->i:LXh/c;

    .line 50
    .line 51
    iput-object v1, v2, LI6/D;->j:Lcom/apple/android/medialibrary/library/a$b;

    .line 52
    .line 53
    sget v0, Lu6/a;->b:I

    .line 54
    .line 55
    const-string v0, "MediaLibrary.sqlitedb"

    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    const-string v1, ""

    .line 66
    .line 67
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    iput-object p1, v2, LI6/D;->k:Ljava/lang/String;

    .line 72
    .line 73
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 74
    .line 75
    sget-object v0, LWh/a;->a:LOh/o;

    .line 76
    .line 77
    new-instance v0, LOh/d;

    .line 78
    .line 79
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {v2, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    new-instance v0, LG6/i;

    .line 87
    .line 88
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 89
    .line 90
    invoke-direct {v0, v2, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 91
    .line 92
    .line 93
    new-instance v1, LMh/f;

    .line 94
    .line 95
    invoke-direct {v1, p1, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 96
    .line 97
    .line 98
    new-instance p1, LG6/h;

    .line 99
    .line 100
    invoke-direct {p1, v2, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 101
    .line 102
    .line 103
    new-instance v0, LMh/d;

    .line 104
    .line 105
    invoke-direct {v0, v1, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 106
    .line 107
    .line 108
    new-instance p1, LG6/j;

    .line 109
    .line 110
    invoke-direct {p1, v2, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 111
    .line 112
    .line 113
    new-instance p0, LMh/g;

    .line 114
    .line 115
    invoke-direct {p0, v0, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 116
    .line 117
    .line 118
    return-object p0

    .line 119
    :cond_0
    new-instance p1, LA6/b;

    .line 120
    .line 121
    new-instance v0, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string v1, "reset error, state = "

    .line 124
    .line 125
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 129
    .line 130
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 134
    .line 135
    .line 136
    move-result-object p0

    .line 137
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 138
    .line 139
    .line 140
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    return-object p0
.end method

.method public final p(LN6/g;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LF6/b;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "b"

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, v1, LF6/b;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 27
    .line 28
    iput-object p1, v1, LF6/b;->f:LN6/g;

    .line 29
    .line 30
    sget-object p1, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 31
    .line 32
    sget-object v0, LWh/a;->a:LOh/o;

    .line 33
    .line 34
    new-instance v0, LOh/d;

    .line 35
    .line 36
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    new-instance v0, LG6/i;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 46
    .line 47
    invoke-direct {v0, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 48
    .line 49
    .line 50
    new-instance v2, LMh/f;

    .line 51
    .line 52
    invoke-direct {v2, p1, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, LG6/h;

    .line 56
    .line 57
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 58
    .line 59
    .line 60
    new-instance v0, LMh/d;

    .line 61
    .line 62
    invoke-direct {v0, v2, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 63
    .line 64
    .line 65
    new-instance p1, LG6/j;

    .line 66
    .line 67
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, LMh/g;

    .line 71
    .line 72
    invoke-direct {p0, v0, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 73
    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_0
    new-instance p1, LA6/b;

    .line 77
    .line 78
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    .line 80
    const-string v1, "isEmpty error, state = "

    .line 81
    .line 82
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 86
    .line 87
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    return-object p0
.end method

.method public final p0(LM6/d;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            ")",
            "Lzh/m<",
            "Lx6/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget-object v1, LI6/C;->h:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 12
    .line 13
    const-string v2, "operationManager"

    .line 14
    .line 15
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    const-string v3, "idGenerator"

    .line 21
    .line 22
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v3, "library"

    .line 26
    .line 27
    invoke-static {v0, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance v3, LI6/C;

    .line 31
    .line 32
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-direct {v3, v2, p1, v0, p0}, LI6/C;-><init>(ILM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 44
    .line 45
    sget-object p1, LWh/a;->a:LOh/o;

    .line 46
    .line 47
    new-instance p1, LOh/d;

    .line 48
    .line 49
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v3, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    new-instance p1, LG6/i;

    .line 57
    .line 58
    invoke-direct {p1, v3, v1}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 59
    .line 60
    .line 61
    new-instance v0, LMh/f;

    .line 62
    .line 63
    invoke-direct {v0, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 64
    .line 65
    .line 66
    new-instance p0, LG6/h;

    .line 67
    .line 68
    invoke-direct {p0, v3, v1}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 69
    .line 70
    .line 71
    new-instance p1, LMh/d;

    .line 72
    .line 73
    invoke-direct {p1, v0, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 74
    .line 75
    .line 76
    new-instance p0, LG6/j;

    .line 77
    .line 78
    invoke-direct {p0, v3, v1}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 79
    .line 80
    .line 81
    new-instance v0, LMh/g;

    .line 82
    .line 83
    invoke-direct {v0, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 84
    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_0
    new-instance p1, LA6/b;

    .line 88
    .line 89
    new-instance v0, Ljava/lang/StringBuilder;

    .line 90
    .line 91
    const-string v1, "endCollaboration error, state = "

    .line 92
    .line 93
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 97
    .line 98
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0
.end method

.method public final q(Ljava/util/List;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LM6/d;",
            ">;)",
            "Lzh/m<",
            "Lv6/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/library/MediaLibrary$c;->Unknown:Lcom/apple/android/medialibrary/library/MediaLibrary$c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, p1, v0, v1}, Lcom/apple/android/medialibrary/library/a;->w(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;Z)Lzh/m;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final q0()J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->l:Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    .line 9
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0

    .line 14
    :cond_0
    const-wide/16 v0, -0x1

    .line 15
    .line 16
    return-wide v0
.end method

.method public final r()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->RESET_SYNC_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v3

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    move v1, v2

    .line 17
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    if-nez v4, :cond_3

    .line 22
    .line 23
    if-nez v1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->f0()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_3

    .line 30
    .line 31
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->ERROR:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 32
    .line 33
    if-ne v0, v1, :cond_2

    .line 34
    .line 35
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->v:Lcom/apple/android/medialibrary/results/h;

    .line 36
    .line 37
    if-eqz p0, :cond_2

    .line 38
    .line 39
    iget-object p0, p0, Lcom/apple/android/medialibrary/results/h;->a:Lcom/apple/android/medialibrary/results/h$a;

    .line 40
    .line 41
    sget-object v0, Lcom/apple/android/medialibrary/results/h$a;->InitialLoadItemsFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 42
    .line 43
    if-eq p0, v0, :cond_2

    .line 44
    .line 45
    sget-object v0, Lcom/apple/android/medialibrary/results/h$a;->ValidationFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 46
    .line 47
    if-eq p0, v0, :cond_2

    .line 48
    .line 49
    sget-object v0, Lcom/apple/android/medialibrary/results/h$a;->ResourcesFailed:Lcom/apple/android/medialibrary/results/h$a;

    .line 50
    .line 51
    if-eq p0, v0, :cond_2

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_2
    return v3

    .line 55
    :cond_3
    :goto_2
    return v2
.end method

.method public final r0(Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;Ljava/util/ArrayList;)LMh/g;
    .locals 2

    .line 1
    sget-object v0, LI6/F;->g:Ljava/util/ArrayList;

    .line 2
    .line 3
    const-string v0, "playlistSessionSRef"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 9
    .line 10
    const-string v1, "idGenerator"

    .line 11
    .line 12
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, LI6/F;

    .line 16
    .line 17
    iget-object v0, v0, LE5/b;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-direct {v1, p1, p0, v0, p2}, LI6/F;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/playlist/SVPlaylistSessionNative$SVPlaylistSessionSRef;Lcom/apple/android/medialibrary/library/a;ILjava/util/ArrayList;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 29
    .line 30
    sget-object p2, LWh/a;->a:LOh/o;

    .line 31
    .line 32
    new-instance p2, LOh/d;

    .line 33
    .line 34
    invoke-direct {p2, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance p2, LG6/i;

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 44
    .line 45
    invoke-direct {p2, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 46
    .line 47
    .line 48
    new-instance v0, LMh/f;

    .line 49
    .line 50
    invoke-direct {v0, p1, p2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 51
    .line 52
    .line 53
    new-instance p1, LG6/h;

    .line 54
    .line 55
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 56
    .line 57
    .line 58
    new-instance p2, LMh/d;

    .line 59
    .line 60
    invoke-direct {p2, v0, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 61
    .line 62
    .line 63
    new-instance p1, LG6/j;

    .line 64
    .line 65
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 66
    .line 67
    .line 68
    new-instance p0, LMh/g;

    .line 69
    .line 70
    invoke-direct {p0, p2, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 71
    .line 72
    .line 73
    return-object p0
.end method

.method public final s(Ljava/util/List;Ljava/util/List;)Lzh/m;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LM6/d;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;)",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/c;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget v0, LI6/M;->i:I

    .line 10
    .line 11
    const-string v0, "library"

    .line 12
    .line 13
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "entities"

    .line 17
    .line 18
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "collectionItemViews"

    .line 22
    .line 23
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 27
    .line 28
    const-string v1, "idGenerator"

    .line 29
    .line 30
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance v1, LI6/M;

    .line 34
    .line 35
    iget-object v0, v0, LE5/b;->a:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    move-object v5, p0

    .line 44
    move-object v3, p1

    .line 45
    move-object v4, p2

    .line 46
    invoke-direct/range {v1 .. v6}, LI6/M;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Ljava/util/List;Ljava/util/List;Lcom/apple/android/medialibrary/library/a;I)V

    .line 47
    .line 48
    .line 49
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 50
    .line 51
    sget-object p1, LWh/a;->a:LOh/o;

    .line 52
    .line 53
    new-instance p1, LOh/d;

    .line 54
    .line 55
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    new-instance p1, LG6/i;

    .line 63
    .line 64
    iget-object p2, v5, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 65
    .line 66
    invoke-direct {p1, v1, p2}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 67
    .line 68
    .line 69
    new-instance v0, LMh/f;

    .line 70
    .line 71
    invoke-direct {v0, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 72
    .line 73
    .line 74
    new-instance p0, LG6/h;

    .line 75
    .line 76
    invoke-direct {p0, v1, p2}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 77
    .line 78
    .line 79
    new-instance p1, LMh/d;

    .line 80
    .line 81
    invoke-direct {p1, v0, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 82
    .line 83
    .line 84
    new-instance p0, LG6/j;

    .line 85
    .line 86
    invoke-direct {p0, v1, p2}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 87
    .line 88
    .line 89
    new-instance p2, LMh/g;

    .line 90
    .line 91
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 92
    .line 93
    .line 94
    return-object p2

    .line 95
    :cond_0
    move-object v5, p0

    .line 96
    new-instance p0, LA6/b;

    .line 97
    .line 98
    new-instance p1, Ljava/lang/StringBuilder;

    .line 99
    .line 100
    const-string p2, "setItemLikeState error, state = "

    .line 101
    .line 102
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    iget-object p2, v5, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 106
    .line 107
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    return-object p0
.end method

.method public final s0(LM6/a;)Lzh/m;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/a;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget-object v3, Lcom/apple/android/medialibrary/library/MediaLibrary$d;->SourceLibraryPage:Lcom/apple/android/medialibrary/library/MediaLibrary$d;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 14
    .line 15
    move-object v4, p0

    .line 16
    move-object v2, p1

    .line 17
    invoke-static/range {v1 .. v6}, LI6/j;->v(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/a;Lcom/apple/android/medialibrary/library/MediaLibrary$d;Lcom/apple/android/medialibrary/library/a;LE6/a;LE5/b;)LMh/g;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    move-object v4, p0

    .line 23
    new-instance p0, LA6/b;

    .line 24
    .line 25
    new-instance p1, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v0, "setItemDownloaded error, state = "

    .line 28
    .line 29
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v4, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 33
    .line 34
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public final state()Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    return-object p0
.end method

.method public final t(LM6/d;LN6/g;)Lzh/m;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-object p1, p2

    .line 16
    check-cast p1, LN6/h;

    .line 17
    .line 18
    invoke-virtual {p1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 19
    .line 20
    .line 21
    sget-object v0, LN6/h$b;->ALBUMS_FROM_ARTIST:LN6/h$b;

    .line 22
    .line 23
    iput-object v0, p1, LN6/h;->o:LN6/h$b;

    .line 24
    .line 25
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 26
    .line 27
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 30
    .line 31
    invoke-static {p1, p2, v0, p0, v1}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, LA6/b;

    .line 37
    .line 38
    new-instance p2, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    const-string v0, "queryAlbumsFromArtist error, state = "

    .line 41
    .line 42
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 46
    .line 47
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p0

    .line 54
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0
.end method

.method public final t0(LM6/d;Z)Lzh/m;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Z)",
            "Lzh/m<",
            "Lx6/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v4, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget-object v0, LI6/I;->i:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 12
    .line 13
    const-string v1, "operationManager"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    const-string v2, "idGenerator"

    .line 21
    .line 22
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const-string v2, "library"

    .line 26
    .line 27
    invoke-static {v4, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    move-object v2, v1

    .line 31
    new-instance v1, LI6/I;

    .line 32
    .line 33
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 36
    .line 37
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    move-object v3, p0

    .line 42
    move-object v5, p1

    .line 43
    move v6, p2

    .line 44
    invoke-direct/range {v1 .. v6}, LI6/I;-><init>(ILcom/apple/android/medialibrary/library/a;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;Z)V

    .line 45
    .line 46
    .line 47
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 48
    .line 49
    sget-object p1, LWh/a;->a:LOh/o;

    .line 50
    .line 51
    new-instance p1, LOh/d;

    .line 52
    .line 53
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    new-instance p1, LG6/i;

    .line 61
    .line 62
    invoke-direct {p1, v1, v0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 63
    .line 64
    .line 65
    new-instance p2, LMh/f;

    .line 66
    .line 67
    invoke-direct {p2, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 68
    .line 69
    .line 70
    new-instance p0, LG6/h;

    .line 71
    .line 72
    invoke-direct {p0, v1, v0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 73
    .line 74
    .line 75
    new-instance p1, LMh/d;

    .line 76
    .line 77
    invoke-direct {p1, p2, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 78
    .line 79
    .line 80
    new-instance p0, LG6/j;

    .line 81
    .line 82
    invoke-direct {p0, v1, v0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 83
    .line 84
    .line 85
    new-instance p2, LMh/g;

    .line 86
    .line 87
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 88
    .line 89
    .line 90
    return-object p2

    .line 91
    :cond_0
    move-object v3, p0

    .line 92
    new-instance p0, LA6/b;

    .line 93
    .line 94
    new-instance p1, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string p2, "startCollaboration error, state = "

    .line 97
    .line 98
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget-object p2, v3, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 102
    .line 103
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0
.end method

.method public final u(LM6/d;Lcom/apple/android/medialibrary/library/MediaLibrary$d;)Lzh/m;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$d;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LI6/j;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v0, v0, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v7

    .line 21
    const/4 v4, 0x0

    .line 22
    move-object v6, p0

    .line 23
    move-object v3, p1

    .line 24
    move-object v5, p2

    .line 25
    invoke-direct/range {v1 .. v7}, LI6/j;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;ILcom/apple/android/medialibrary/library/MediaLibrary$d;Lcom/apple/android/medialibrary/library/a;I)V

    .line 26
    .line 27
    .line 28
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 29
    .line 30
    sget-object p1, LWh/a;->a:LOh/o;

    .line 31
    .line 32
    new-instance p1, LOh/d;

    .line 33
    .line 34
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance p1, LG6/i;

    .line 42
    .line 43
    iget-object p2, v6, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 44
    .line 45
    invoke-direct {p1, v1, p2}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 46
    .line 47
    .line 48
    new-instance v0, LMh/f;

    .line 49
    .line 50
    invoke-direct {v0, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 51
    .line 52
    .line 53
    new-instance p0, LG6/h;

    .line 54
    .line 55
    invoke-direct {p0, v1, p2}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 56
    .line 57
    .line 58
    new-instance p1, LMh/d;

    .line 59
    .line 60
    invoke-direct {p1, v0, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 61
    .line 62
    .line 63
    new-instance p0, LG6/j;

    .line 64
    .line 65
    invoke-direct {p0, v1, p2}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 66
    .line 67
    .line 68
    new-instance p2, LMh/g;

    .line 69
    .line 70
    invoke-direct {p2, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 71
    .line 72
    .line 73
    return-object p2

    .line 74
    :cond_0
    move-object v6, p0

    .line 75
    new-instance p0, LA6/b;

    .line 76
    .line 77
    new-instance p1, Ljava/lang/StringBuilder;

    .line 78
    .line 79
    const-string p2, "clearItemDownloadState error, state = "

    .line 80
    .line 81
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    iget-object p2, v6, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 85
    .line 86
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    invoke-direct {p0, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-static {p0}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    return-object p0
.end method

.method public final u0(LM6/d;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    sget v1, LI6/K;->h:I

    .line 10
    .line 11
    const-string v1, "library"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v1, "albumInfo"

    .line 17
    .line 18
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 22
    .line 23
    const-string v2, "operationManager"

    .line 24
    .line 25
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 29
    .line 30
    const-string v3, "idGenerator"

    .line 31
    .line 32
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v3, LI6/K;

    .line 36
    .line 37
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 40
    .line 41
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    invoke-direct {v3, v2, p1, v0, p0}, LI6/K;-><init>(ILM6/d;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;)V

    .line 46
    .line 47
    .line 48
    sget-object p0, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 49
    .line 50
    sget-object p1, LWh/a;->a:LOh/o;

    .line 51
    .line 52
    new-instance p1, LOh/d;

    .line 53
    .line 54
    invoke-direct {p1, p0}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3, p1}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    new-instance p1, LG6/i;

    .line 62
    .line 63
    invoke-direct {p1, v3, v1}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 64
    .line 65
    .line 66
    new-instance v0, LMh/f;

    .line 67
    .line 68
    invoke-direct {v0, p0, p1}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 69
    .line 70
    .line 71
    new-instance p0, LG6/h;

    .line 72
    .line 73
    invoke-direct {p0, v3, v1}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 74
    .line 75
    .line 76
    new-instance p1, LMh/d;

    .line 77
    .line 78
    invoke-direct {p1, v0, p0}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 79
    .line 80
    .line 81
    new-instance p0, LG6/j;

    .line 82
    .line 83
    invoke-direct {p0, v3, v1}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 84
    .line 85
    .line 86
    new-instance v0, LMh/g;

    .line 87
    .line 88
    invoke-direct {v0, p1, p0}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 89
    .line 90
    .line 91
    return-object v0

    .line 92
    :cond_0
    new-instance p1, LA6/b;

    .line 93
    .line 94
    new-instance v0, Ljava/lang/StringBuilder;

    .line 95
    .line 96
    const-string v1, "updateAlbumItemsAvailability error, state = "

    .line 97
    .line 98
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 102
    .line 103
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 111
    .line 112
    .line 113
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    return-object p0
.end method

.method public final v(LN6/g;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN6/g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, LN6/h;

    .line 9
    .line 10
    sget-object v1, LN6/h$b;->ALBUMS_FROM_LIBRARY:LN6/h$b;

    .line 11
    .line 12
    iput-object v1, v0, LN6/h;->o:LN6/h$b;

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 19
    .line 20
    invoke-static {v0, p1, v1, p0, v2}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :cond_0
    new-instance p1, LA6/b;

    .line 26
    .line 27
    new-instance v0, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v1, "queryAlbumsFromLibrary error, state = "

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 35
    .line 36
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final v0(Lcom/apple/android/medialibrary/library/MediaLibrary$g;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/SVMediaError;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LI6/Q;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "Q"

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->c:Landroid/content/Context;

    .line 27
    .line 28
    iput-object v2, v1, LI6/Q;->f:Landroid/content/Context;

    .line 29
    .line 30
    iput-object v0, v1, LI6/Q;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 31
    .line 32
    iput-object p1, v1, LI6/Q;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 33
    .line 34
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->q:LXh/c;

    .line 35
    .line 36
    iput-object p1, v1, LI6/Q;->i:LXh/c;

    .line 37
    .line 38
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 39
    .line 40
    sget-object v0, LWh/a;->a:LOh/o;

    .line 41
    .line 42
    new-instance v0, LOh/d;

    .line 43
    .line 44
    invoke-direct {v0, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1, v0}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance v0, LG6/i;

    .line 52
    .line 53
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 54
    .line 55
    invoke-direct {v0, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 56
    .line 57
    .line 58
    new-instance v2, LMh/f;

    .line 59
    .line 60
    invoke-direct {v2, p1, v0}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 61
    .line 62
    .line 63
    new-instance p1, LG6/h;

    .line 64
    .line 65
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 66
    .line 67
    .line 68
    new-instance v0, LMh/d;

    .line 69
    .line 70
    invoke-direct {v0, v2, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 71
    .line 72
    .line 73
    new-instance p1, LG6/j;

    .line 74
    .line 75
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 76
    .line 77
    .line 78
    new-instance p0, LMh/g;

    .line 79
    .line 80
    invoke-direct {p0, v0, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 81
    .line 82
    .line 83
    return-object p0

    .line 84
    :cond_0
    new-instance p1, LA6/b;

    .line 85
    .line 86
    new-instance v0, Ljava/lang/StringBuilder;

    .line 87
    .line 88
    const-string v1, "updateLibrary error, state = "

    .line 89
    .line 90
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 94
    .line 95
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0
.end method

.method public final w(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$c;Z)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LM6/d;",
            ">;",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$c;",
            "Z)",
            "Lzh/m<",
            "Lv6/a;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LF6/a;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "a"

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LF6/n;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->c:Landroid/content/Context;

    .line 27
    .line 28
    iput-object v2, v1, LF6/a;->f:Landroid/content/Context;

    .line 29
    .line 30
    iput-object v0, v1, LF6/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 31
    .line 32
    new-instance v0, Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 35
    .line 36
    .line 37
    iput-object v0, v1, LF6/a;->h:Ljava/util/ArrayList;

    .line 38
    .line 39
    iput-object p2, v1, LF6/a;->i:Lcom/apple/android/medialibrary/library/MediaLibrary$c;

    .line 40
    .line 41
    iput-boolean p3, v1, LF6/a;->j:Z

    .line 42
    .line 43
    sget-object p1, LF6/a;->k:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 44
    .line 45
    sget-object p2, LWh/a;->a:LOh/o;

    .line 46
    .line 47
    new-instance p2, LOh/d;

    .line 48
    .line 49
    invoke-direct {p2, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1, p2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    new-instance p2, LG6/i;

    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 59
    .line 60
    invoke-direct {p2, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 61
    .line 62
    .line 63
    new-instance p3, LMh/f;

    .line 64
    .line 65
    invoke-direct {p3, p1, p2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 66
    .line 67
    .line 68
    new-instance p1, LG6/h;

    .line 69
    .line 70
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 71
    .line 72
    .line 73
    new-instance p2, LMh/d;

    .line 74
    .line 75
    invoke-direct {p2, p3, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 76
    .line 77
    .line 78
    new-instance p1, LG6/j;

    .line 79
    .line 80
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 81
    .line 82
    .line 83
    new-instance p0, LMh/g;

    .line 84
    .line 85
    invoke-direct {p0, p2, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 86
    .line 87
    .line 88
    return-object p0

    .line 89
    :cond_0
    new-instance p1, LA6/b;

    .line 90
    .line 91
    new-instance p2, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    const-string p3, "queryArtworkForItems error, state = "

    .line 94
    .line 95
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 99
    .line 100
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 108
    .line 109
    .line 110
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 111
    .line 112
    .line 113
    move-result-object p0

    .line 114
    return-object p0
.end method

.method public final w0(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary$g;)Lzh/m;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LM6/d;",
            ">;",
            "Lcom/apple/android/medialibrary/library/MediaLibrary$g;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/j;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 8
    .line 9
    new-instance v1, LI6/T;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 12
    .line 13
    iget-object v2, v2, LE5/b;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    .line 17
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const-string v3, "T"

    .line 22
    .line 23
    invoke-direct {v1, v2, v3, p0}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->c:Landroid/content/Context;

    .line 27
    .line 28
    iput-object v2, v1, LI6/T;->f:Landroid/content/Context;

    .line 29
    .line 30
    iput-object v0, v1, LI6/T;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 31
    .line 32
    iput-object p1, v1, LI6/T;->h:Ljava/util/List;

    .line 33
    .line 34
    iput-object p2, v1, LI6/T;->i:Lcom/apple/android/medialibrary/library/MediaLibrary$g;

    .line 35
    .line 36
    sget-object p1, LI6/V;->e:Ljava/util/concurrent/ExecutorService;

    .line 37
    .line 38
    sget-object p2, LWh/a;->a:LOh/o;

    .line 39
    .line 40
    new-instance p2, LOh/d;

    .line 41
    .line 42
    invoke-direct {p2, p1}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v1, p2}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    new-instance p2, LG6/i;

    .line 50
    .line 51
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 52
    .line 53
    invoke-direct {p2, v1, p0}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 54
    .line 55
    .line 56
    new-instance v0, LMh/f;

    .line 57
    .line 58
    invoke-direct {v0, p1, p2}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 59
    .line 60
    .line 61
    new-instance p1, LG6/h;

    .line 62
    .line 63
    invoke-direct {p1, v1, p0}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 64
    .line 65
    .line 66
    new-instance p2, LMh/d;

    .line 67
    .line 68
    invoke-direct {p2, v0, p1}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 69
    .line 70
    .line 71
    new-instance p1, LG6/j;

    .line 72
    .line 73
    invoke-direct {p1, v1, p0}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 74
    .line 75
    .line 76
    new-instance p0, LMh/g;

    .line 77
    .line 78
    invoke-direct {p0, p2, p1}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 79
    .line 80
    .line 81
    return-object p0

    .line 82
    :cond_0
    new-instance p1, LA6/b;

    .line 83
    .line 84
    new-instance p2, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    const-string v0, "updateSubscribedPlaylist error, state = "

    .line 87
    .line 88
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 92
    .line 93
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0
.end method

.method public final x(LM6/d;)Lzh/m;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM6/d;",
            ")",
            "Lzh/m<",
            "Lcom/apple/android/medialibrary/results/l;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LN6/f$a;

    .line 8
    .line 9
    invoke-direct {v0}, LN6/f$a;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, LN6/f;

    .line 13
    .line 14
    invoke-direct {v1, v0}, LN6/f;-><init>(LN6/f$a;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1, v0}, LN6/h;->l(Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    sget-object p1, LN6/h$b;->REACTIONS_FROM_PLAYLIST_ITEM:LN6/h$b;

    .line 29
    .line 30
    iput-object p1, v1, LN6/h;->o:LN6/h$b;

    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 33
    .line 34
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 37
    .line 38
    invoke-static {p1, v1, v0, p0, v2}, LF6/g;->u(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LN6/g;LE6/a;LG6/g;LE5/b;)LMh/g;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_0
    new-instance p1, LA6/b;

    .line 44
    .line 45
    new-instance v0, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    const-string v1, "queryPlaylistItemReactions error, state = "

    .line 48
    .line 49
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 53
    .line 54
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    invoke-direct {p1, p0}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-static {p1}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    return-object p0
.end method

.method public final y()LXh/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/library/a;->s:LXh/b;

    .line 2
    .line 3
    return-object p0
.end method

.method public final z()Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eq v0, v1, :cond_1

    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;->RESET_SYNC_IMPORT_IN_PROGRESS:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v0, v3

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    move v0, v2

    .line 17
    :goto_1
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->isReady()Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_3

    .line 22
    .line 23
    if-nez v0, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->f0()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-eqz p0, :cond_2

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    return v3

    .line 33
    :cond_3
    :goto_2
    return v2
.end method
