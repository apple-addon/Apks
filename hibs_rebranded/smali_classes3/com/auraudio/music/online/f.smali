.class public abstract Lcom/auraudio/music/online/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/online/k;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/online/f$a;
    }
.end annotation


# static fields
.field private static final ALBUM:I = 0x3

.field public static final ALBUM_BUY_STATE:I = 0x16

.field private static final ALBUM_ID:I = 0x4

.field private static final ARTIST:I = 0x5

.field private static final ARTIST_ALBUM_LIST:I = 0x13

.field private static final ARTIST_GROUP:I = 0x11

.field private static final ARTIST_GROUP_ID:I = 0x12

.field private static final ARTIST_ID:I = 0x6

.field private static final BUY_PRODUCT:I = 0x12c

.field private static final CONTENT:I = 0x1

.field private static final CONTENT_ID:I = 0x2

.field public static final CONTENT_MENU_ID:I = 0x14

.field public static final CONTENT_MENU_PLAYLIST_ID:I = 0x19

.field private static final FAV_ALBUM:I = 0xb

.field private static final FAV_ALBUM_ID:I = 0xc

.field private static final FAV_TRACK:I = 0xd

.field private static final FAV_TRACK_ID:I = 0xe

.field public static final HIBY_AUTHORITY:Ljava/lang/String; = "hibymusic"

.field public static final HIBY_CP_MSG_REQUEST_DONE:I = 0x1

.field public static final HIBY_URI_SCHEME:Ljava/lang/String; = "hiby://"

.field private static final HOTSPOT:I = 0xf

.field public static final KEY_ALBUM_ID:Ljava/lang/String; = "albumId"

.field public static final KEY_ARTIST_ID:Ljava/lang/String; = "artistId"

.field public static final KEY_ITEM_START:Ljava/lang/String; = "startIndex"

.field public static final KEY_MAX_COUNT:Ljava/lang/String; = "maxCount"

.field public static final KEY_MENU_ID:Ljava/lang/String; = "menuId"

.field public static final KEY_PLAYLIST_ID:Ljava/lang/String; = "playlistId"

.field public static final KEY_PRODUCT:Ljava/lang/String; = "product"

.field public static final KEY_PRODUCT_ID:Ljava/lang/String; = "productId"

.field public static final KEY_SEARCH_CONTENT:Ljava/lang/String; = "searchContent"

.field public static final KEY_TRACK_ID:Ljava/lang/String; = "trackId"

.field public static final KEY_USER_ID:Ljava/lang/String; = "userId"

.field public static final MUSICLIST_BUY_STATE:I = 0x17

.field private static final PLAYLIST:I = 0x7

.field private static final PLAYLIST_ID:I = 0x8

.field private static final SEARCH:I = 0x10

.field public static final STREAM_INFO:I = 0x18

.field private static final TRACK:I = 0x9

.field public static final TRACK_BUY_STATE:I = 0x15

.field private static final TRACK_ID:I = 0xa

.field protected static final URI_MATCHER:Landroid/content/UriMatcher;

.field private static final USERID:I = 0x64

.field private static final USERINFO:I = 0x65

.field private static final USER_ACTIVE:I = 0x6a

.field private static final USER_ORDER_PLANLIST:I = 0x68

.field private static final USER_PROFILE:I = 0x66

.field private static final USER_PROFILE_PLANTYPE:I = 0x67

.field private static final USER_TRIAL:I = 0x69

.field private static final logger:Lorg/apache/log4j/Logger;

.field private static sTransactionId:I


# instance fields
.field protected mId2Transaction:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lcom/auraudio/music/online/f$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-class v0, Lcom/auraudio/music/online/f;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/apache/log4j/Logger;->getLogger(Ljava/lang/Class;)Lorg/apache/log4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/auraudio/music/online/f;->logger:Lorg/apache/log4j/Logger;

    .line 8
    .line 9
    new-instance v0, Landroid/content/UriMatcher;

    .line 10
    .line 11
    const/4 v1, -0x1

    .line 12
    invoke-direct {v0, v1}, Landroid/content/UriMatcher;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lcom/auraudio/music/online/f;->URI_MATCHER:Landroid/content/UriMatcher;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    sput v1, Lcom/auraudio/music/online/f;->sTransactionId:I

    .line 19
    .line 20
    const-string v2, "content"

    .line 21
    .line 22
    const-string v3, "hibymusic"

    .line 23
    .line 24
    invoke-virtual {v0, v3, v2, v1}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 25
    .line 26
    .line 27
    const-string v1, "content/#"

    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 31
    .line 32
    .line 33
    const-string v1, "content/album/#"

    .line 34
    .line 35
    const/4 v2, 0x4

    .line 36
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    const-string v1, "content/artist/#"

    .line 40
    .line 41
    const/4 v2, 0x6

    .line 42
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    const-string v1, "content/artist/#/album"

    .line 46
    .line 47
    const/16 v2, 0x13

    .line 48
    .line 49
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 50
    .line 51
    .line 52
    const-string v1, "content/artist/group"

    .line 53
    .line 54
    const/16 v2, 0x11

    .line 55
    .line 56
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    const-string v1, "content/artist/group/#"

    .line 60
    .line 61
    const/16 v2, 0x12

    .line 62
    .line 63
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 64
    .line 65
    .line 66
    const-string v1, "content/track/#"

    .line 67
    .line 68
    const/16 v2, 0xa

    .line 69
    .line 70
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 71
    .line 72
    .line 73
    const-string v1, "content/playlist/#"

    .line 74
    .line 75
    const/16 v2, 0x8

    .line 76
    .line 77
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 78
    .line 79
    .line 80
    const-string v1, "content/fav/album/#"

    .line 81
    .line 82
    const/16 v2, 0xc

    .line 83
    .line 84
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 85
    .line 86
    .line 87
    const-string v1, "content/fav/track/#"

    .line 88
    .line 89
    const/16 v2, 0xe

    .line 90
    .line 91
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 92
    .line 93
    .line 94
    const-string v1, "content/hotspot"

    .line 95
    .line 96
    const/16 v2, 0xf

    .line 97
    .line 98
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 99
    .line 100
    .line 101
    const-string v1, "content/search"

    .line 102
    .line 103
    const/16 v2, 0x10

    .line 104
    .line 105
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 106
    .line 107
    .line 108
    const-string v1, "content/menu/id/#"

    .line 109
    .line 110
    const/16 v2, 0x14

    .line 111
    .line 112
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    const-string v1, "content/menu/playlist/id/#"

    .line 116
    .line 117
    const/16 v2, 0x19

    .line 118
    .line 119
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 120
    .line 121
    .line 122
    const-string v1, "user/#/track/#/buystate"

    .line 123
    .line 124
    const/16 v2, 0x15

    .line 125
    .line 126
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 127
    .line 128
    .line 129
    const-string v1, "user/#/album/#/buystate"

    .line 130
    .line 131
    const/16 v2, 0x16

    .line 132
    .line 133
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 134
    .line 135
    .line 136
    const-string v1, "user/#/musiclist/#/buystate"

    .line 137
    .line 138
    const/16 v2, 0x17

    .line 139
    .line 140
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 141
    .line 142
    .line 143
    const-string v1, "user/#/track/#/stream_info"

    .line 144
    .line 145
    const/16 v2, 0x18

    .line 146
    .line 147
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 148
    .line 149
    .line 150
    const-string v1, "user/id"

    .line 151
    .line 152
    const/16 v2, 0x64

    .line 153
    .line 154
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 155
    .line 156
    .line 157
    const-string v1, "user/#/info"

    .line 158
    .line 159
    const/16 v2, 0x65

    .line 160
    .line 161
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 162
    .line 163
    .line 164
    const-string v1, "user/#/profile"

    .line 165
    .line 166
    const/16 v2, 0x66

    .line 167
    .line 168
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 169
    .line 170
    .line 171
    const-string v1, "user/#/profile/plantype/#"

    .line 172
    .line 173
    const/16 v2, 0x67

    .line 174
    .line 175
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 176
    .line 177
    .line 178
    const-string v1, "user/#/order/plantype/#"

    .line 179
    .line 180
    const/16 v2, 0x68

    .line 181
    .line 182
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 183
    .line 184
    .line 185
    const-string v1, "user/#/order/trial"

    .line 186
    .line 187
    const/16 v2, 0x69

    .line 188
    .line 189
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 190
    .line 191
    .line 192
    const-string v1, "user/#/order/buy"

    .line 193
    .line 194
    const/16 v2, 0x12c

    .line 195
    .line 196
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 197
    .line 198
    .line 199
    const-string v1, "user/#/active"

    .line 200
    .line 201
    const/16 v2, 0x6a

    .line 202
    .line 203
    invoke-virtual {v0, v3, v1, v2}, Landroid/content/UriMatcher;->addURI(Ljava/lang/String;Ljava/lang/String;I)V

    .line 204
    .line 205
    .line 206
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/util/SparseArray;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/auraudio/music/online/f;->mId2Transaction:Landroid/util/SparseArray;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    sget v0, Lcom/auraudio/music/online/f;->sTransactionId:I

    .line 3
    .line 4
    add-int/lit8 v1, v0, 0x1

    .line 5
    .line 6
    sput v1, Lcom/auraudio/music/online/f;->sTransactionId:I

    .line 7
    .line 8
    monitor-exit p0

    .line 9
    return v0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    throw v0
.end method

.method public auth(Ljava/util/Map;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    const/4 p1, 0x0

    return p1
.end method

.method public authAsync(Ljava/util/Map;Landroid/os/Handler;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Landroid/os/Handler;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return-object p1
.end method

.method public authAsync(Ljava/util/Map;Lcom/auraudio/music/online/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/e;",
            ")V"
        }
    .end annotation

    .line 2
    return-void
.end method

.method public getProviderId()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "www.dfim.com"

    .line 2
    .line 3
    return-object v0
.end method

.method public getReceiptByTransactionId(I)Lcom/auraudio/music/online/q;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/online/f;->mId2Transaction:Landroid/util/SparseArray;

    .line 3
    .line 4
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/auraudio/music/online/f$a;

    .line 9
    .line 10
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/auraudio/music/online/f$a;->d()Lcom/auraudio/music/online/q;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return-object p1

    .line 20
    :catchall_0
    move-exception p1

    .line 21
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public abstract onRequestActiveUser(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestAlbumBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestAlbumByArtistId(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestArtist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestArtistGroup(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestArtistGroupById(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestBuyProduct(ILjava/util/Map;Lcom/auraudio/music/online/p;)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/p;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestFavAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestFavTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestHotspot(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestMenuContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestMenuPlaylistContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestMusicListBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestOrderPlanListByPlanTyep(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;JI)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestPlaylist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestSearch(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestTrackBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "JJ)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestTrialInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestUserId(ILjava/util/Map;)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestUserInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestUserProfile(ILjava/util/Map;J)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;J)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public abstract onRequestUserProfileByPlanType(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;JI)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation
.end method

.method public query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 11
    sget-object v0, Lcom/auraudio/music/online/f;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "query uri : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p0}, Lcom/auraudio/music/online/f;->a()I

    move-result v1

    .line 13
    sget-object v2, Lcom/auraudio/music/online/f;->URI_MATCHER:Landroid/content/UriMatcher;

    invoke-virtual {v2, p1}, Landroid/content/UriMatcher;->match(Landroid/net/Uri;)I

    move-result v2

    const/16 v3, 0xc

    const-wide/16 v6, -0x1

    if-eq v2, v3, :cond_0

    packed-switch v2, :pswitch_data_0

    const/4 v3, 0x3

    const/4 v4, 0x1

    packed-switch v2, :pswitch_data_1

    const/4 p3, 0x4

    packed-switch v2, :pswitch_data_2

    .line 14
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "query unknow uri : "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    goto/16 :goto_0

    .line 15
    :pswitch_0
    invoke-virtual {p0, v1, p2, v6, v7}, Lcom/auraudio/music/online/f;->onRequestTrialInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 16
    :pswitch_1
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    move-result-object p1

    .line 17
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v5

    .line 18
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v7

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    .line 19
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestOrderPlanListByPlanTyep(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 20
    :pswitch_2
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    move-result-object p1

    .line 21
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v5

    .line 22
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v7

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    .line 23
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestUserProfileByPlanType(ILjava/util/Map;JI)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 24
    :pswitch_3
    invoke-virtual {p0, v1, p2, v6, v7}, Lcom/auraudio/music/online/f;->onRequestUserProfile(ILjava/util/Map;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 25
    :pswitch_4
    invoke-virtual {p0, v1, p2, v6, v7}, Lcom/auraudio/music/online/f;->onRequestUserInfo(ILjava/util/Map;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 26
    :pswitch_5
    invoke-virtual {p0, v1, p2}, Lcom/auraudio/music/online/f;->onRequestUserId(ILjava/util/Map;)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 27
    :pswitch_6
    invoke-static {p1}, Landroid/content/ContentUris;->parseId(Landroid/net/Uri;)J

    move-result-wide v6

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 28
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestMenuPlaylistContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    :goto_0
    :pswitch_7
    const/4 p1, 0x0

    goto/16 :goto_1

    .line 29
    :pswitch_8
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    move-result-object p1

    .line 30
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v6

    .line 31
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v8

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 32
    invoke-virtual/range {v2 .. v9}, Lcom/auraudio/music/online/f;->onRequestMusicListBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 33
    :pswitch_9
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    move-result-object p1

    .line 34
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v6

    .line 35
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v8

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 36
    invoke-virtual/range {v2 .. v9}, Lcom/auraudio/music/online/f;->onRequestAlbumBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 37
    :pswitch_a
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    move-result-object p1

    .line 38
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v6

    .line 39
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v8

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 40
    invoke-virtual/range {v2 .. v9}, Lcom/auraudio/music/online/f;->onRequestTrackBuyState(ILjava/util/Map;Ljava/lang/String;JJ)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 41
    :pswitch_b
    invoke-static {p1}, Landroid/content/ContentUris;->parseId(Landroid/net/Uri;)J

    move-result-wide v6

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 42
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestMenuContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 43
    :pswitch_c
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    move-result-object p1

    const/4 v0, 0x2

    .line 44
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v6

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 45
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestAlbumByArtistId(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 46
    :pswitch_d
    invoke-static {p1}, Landroid/content/ContentUris;->parseId(Landroid/net/Uri;)J

    move-result-wide v6

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 47
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestArtistGroupById(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 48
    :pswitch_e
    invoke-virtual {p0, v1, p2, p3}, Lcom/auraudio/music/online/f;->onRequestArtistGroup(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 49
    :pswitch_f
    invoke-virtual {p0, v1, p2, p3}, Lcom/auraudio/music/online/f;->onRequestSearch(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 50
    :pswitch_10
    invoke-virtual {p0, v1, p2, p3}, Lcom/auraudio/music/online/f;->onRequestHotspot(ILjava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    :pswitch_11
    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 51
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestFavTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto/16 :goto_1

    .line 52
    :pswitch_12
    invoke-static {p1}, Landroid/content/ContentUris;->parseId(Landroid/net/Uri;)J

    move-result-wide v6

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 53
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestTrack(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto :goto_1

    .line 54
    :pswitch_13
    invoke-static {p1}, Landroid/content/ContentUris;->parseId(Landroid/net/Uri;)J

    move-result-wide v6

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 55
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestPlaylist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto :goto_1

    .line 56
    :pswitch_14
    invoke-static {p1}, Landroid/content/ContentUris;->parseId(Landroid/net/Uri;)J

    move-result-wide v6

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 57
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestArtist(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto :goto_1

    .line 58
    :pswitch_15
    invoke-static {p1}, Landroid/content/ContentUris;->parseId(Landroid/net/Uri;)J

    move-result-wide v6

    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 59
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto :goto_1

    :pswitch_16
    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 60
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestContent(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    goto :goto_1

    :cond_0
    move-object v2, p0

    move v3, v1

    move-object v4, p2

    move-object v5, p3

    .line 61
    invoke-virtual/range {v2 .. v7}, Lcom/auraudio/music/online/f;->onRequestFavAlbum(ILjava/util/Map;Ljava/lang/String;J)Lcom/auraudio/music/online/q;

    move-result-object p1

    :goto_1
    if-eqz p1, :cond_1

    .line 62
    move-object p2, p1

    check-cast p2, Lcom/auraudio/music/online/r;

    .line 63
    invoke-virtual {p2, v1}, Lcom/auraudio/music/online/r;->setId(I)V

    :cond_1
    return-object p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_16
        :pswitch_16
        :pswitch_15
        :pswitch_15
        :pswitch_14
        :pswitch_14
        :pswitch_13
        :pswitch_13
        :pswitch_12
        :pswitch_12
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0xe
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x64
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Landroid/os/Handler;)Lcom/auraudio/music/online/q;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Landroid/os/Handler;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 6
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 7
    :cond_0
    new-instance p2, Lcom/auraudio/music/online/f$a;

    invoke-virtual {p1}, Lcom/auraudio/music/online/q;->id()I

    move-result p3

    int-to-long v3, p3

    const/4 v5, 0x0

    move-object v0, p2

    move-object v1, p0

    move-object v2, p1

    move-object v6, p4

    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/online/f$a;-><init>(Lcom/auraudio/music/online/f;Lcom/auraudio/music/online/q;JLcom/auraudio/music/online/e;Landroid/os/Handler;)V

    .line 8
    monitor-enter p0

    .line 9
    :try_start_0
    iget-object p3, p0, Lcom/auraudio/music/online/f;->mId2Transaction:Landroid/util/SparseArray;

    invoke-virtual {p1}, Lcom/auraudio/music/online/q;->id()I

    move-result p4

    invoke-virtual {p3, p4, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 10
    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;Lcom/auraudio/music/online/e;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/auraudio/music/online/e;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/online/f;->query(Landroid/net/Uri;Ljava/util/Map;Ljava/lang/String;)Lcom/auraudio/music/online/q;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance p2, Lcom/auraudio/music/online/f$a;

    invoke-virtual {p1}, Lcom/auraudio/music/online/q;->id()I

    move-result p3

    int-to-long v3, p3

    const/4 v6, 0x0

    move-object v0, p2

    move-object v1, p0

    move-object v2, p1

    move-object v5, p4

    invoke-direct/range {v0 .. v6}, Lcom/auraudio/music/online/f$a;-><init>(Lcom/auraudio/music/online/f;Lcom/auraudio/music/online/q;JLcom/auraudio/music/online/e;Landroid/os/Handler;)V

    .line 3
    monitor-enter p0

    .line 4
    :try_start_0
    iget-object p3, p0, Lcom/auraudio/music/online/f;->mId2Transaction:Landroid/util/SparseArray;

    invoke-virtual {p1}, Lcom/auraudio/music/online/q;->id()I

    move-result p1

    invoke-virtual {p3, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 5
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public requestPermission(Landroid/net/Uri;Ljava/util/Map;)Lcom/auraudio/music/online/q;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 8
    sget-object v0, Lcom/auraudio/music/online/f;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "requestPermission uri : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 9
    invoke-virtual {p0}, Lcom/auraudio/music/online/f;->a()I

    move-result v1

    .line 10
    sget-object v2, Lcom/auraudio/music/online/f;->URI_MATCHER:Landroid/content/UriMatcher;

    invoke-virtual {v2, p1}, Landroid/content/UriMatcher;->match(Landroid/net/Uri;)I

    move-result v2

    const/16 v3, 0x6a

    if-eq v2, v3, :cond_2

    const/16 v3, 0x12c

    const/4 v4, 0x0

    if-eq v2, v3, :cond_0

    .line 11
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "requestPermission unknow uri : "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    if-nez p2, :cond_1

    .line 12
    const-string p1, "requestPermission have no params"

    invoke-virtual {v0, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    return-object v4

    .line 13
    :cond_1
    const-string p1, "product"

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/auraudio/music/online/p;

    .line 14
    invoke-virtual {p0, v1, p2, p1}, Lcom/auraudio/music/online/f;->onRequestBuyProduct(ILjava/util/Map;Lcom/auraudio/music/online/p;)Lcom/auraudio/music/online/q;

    move-result-object v4

    goto :goto_0

    .line 15
    :cond_2
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    move-result-object p1

    const/4 v0, 0x1

    .line 16
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v2

    .line 17
    invoke-virtual {p0, v1, p2, v2, v3}, Lcom/auraudio/music/online/f;->onRequestActiveUser(ILjava/util/Map;J)Lcom/auraudio/music/online/q;

    move-result-object v4

    :goto_0
    if-eqz v4, :cond_3

    .line 18
    move-object p1, v4

    check-cast p1, Lcom/auraudio/music/online/r;

    .line 19
    invoke-virtual {p1, v1}, Lcom/auraudio/music/online/r;->setId(I)V

    :cond_3
    return-object v4
.end method

.method public requestPermission(Landroid/net/Uri;Ljava/util/Map;Lcom/auraudio/music/online/c;Landroid/os/Handler;)Lcom/auraudio/music/online/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/c;",
            "Landroid/os/Handler;",
            ")",
            "Lcom/auraudio/music/online/q;"
        }
    .end annotation

    .line 1
    const/4 p1, 0x0

    return-object p1
.end method

.method public requestPermission(Landroid/net/Uri;Ljava/util/Map;Lcom/auraudio/music/online/e;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/auraudio/music/online/e;",
            ")V"
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/auraudio/music/online/f;->logger:Lorg/apache/log4j/Logger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "requestPermission uri : "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/apache/log4j/Category;->debug(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/online/f;->requestPermission(Landroid/net/Uri;Ljava/util/Map;)Lcom/auraudio/music/online/q;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    .line 4
    :cond_0
    new-instance p2, Lcom/auraudio/music/online/f$a;

    invoke-virtual {p1}, Lcom/auraudio/music/online/q;->id()I

    move-result v0

    int-to-long v5, v0

    const/4 v8, 0x0

    move-object v2, p2

    move-object v3, p0

    move-object v4, p1

    move-object v7, p3

    invoke-direct/range {v2 .. v8}, Lcom/auraudio/music/online/f$a;-><init>(Lcom/auraudio/music/online/f;Lcom/auraudio/music/online/q;JLcom/auraudio/music/online/e;Landroid/os/Handler;)V

    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    iget-object p3, p0, Lcom/auraudio/music/online/f;->mId2Transaction:Landroid/util/SparseArray;

    invoke-virtual {p1}, Lcom/auraudio/music/online/q;->id()I

    move-result p1

    invoke-virtual {p3, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 7
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public transactionAccomplish(IILjava/lang/Object;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/online/f;->getReceiptByTransactionId(I)Lcom/auraudio/music/online/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/online/r;

    .line 6
    .line 7
    invoke-virtual {v0, p3}, Lcom/auraudio/music/online/r;->setResponseData(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p2}, Lcom/auraudio/music/online/r;->setResultCode(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/auraudio/music/online/r;->setComplete()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/online/f;->mId2Transaction:Landroid/util/SparseArray;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/auraudio/music/online/f$a;

    .line 23
    .line 24
    if-nez v0, :cond_0

    .line 25
    .line 26
    sget-object p2, Lcom/auraudio/music/online/f;->logger:Lorg/apache/log4j/Logger;

    .line 27
    .line 28
    new-instance p3, Ljava/lang/StringBuilder;

    .line 29
    .line 30
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v0, "!!! transactionAcomplish get tr "

    .line 34
    .line 35
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string p1, " failed !!!"

    .line 42
    .line 43
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p2, p1}, Lorg/apache/log4j/Category;->error(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    iget-object v1, v0, Lcom/auraudio/music/online/f$a;->c:Lcom/auraudio/music/online/e;

    .line 55
    .line 56
    if-eqz v1, :cond_1

    .line 57
    .line 58
    invoke-interface {v1, p2, p3}, Lcom/auraudio/music/online/e;->onResult(ILjava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    iget-object p2, v0, Lcom/auraudio/music/online/f$a;->d:Landroid/os/Handler;

    .line 62
    .line 63
    if-eqz p2, :cond_2

    .line 64
    .line 65
    const/4 p3, 0x1

    .line 66
    const/4 v0, 0x0

    .line 67
    invoke-virtual {p2, p3, p1, v0}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-virtual {p2}, Landroid/os/Message;->sendToTarget()V

    .line 72
    .line 73
    .line 74
    :cond_2
    monitor-enter p0

    .line 75
    :try_start_0
    iget-object p2, p0, Lcom/auraudio/music/online/f;->mId2Transaction:Landroid/util/SparseArray;

    .line 76
    .line 77
    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->remove(I)V

    .line 78
    .line 79
    .line 80
    monitor-exit p0

    .line 81
    return-void

    .line 82
    :catchall_0
    move-exception p1

    .line 83
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    throw p1
.end method
