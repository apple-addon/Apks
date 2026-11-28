.class public final Lcom/apple/android/music/playback/model/MediaAssetInfo;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/util/Persistable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;
    }
.end annotation


# static fields
.field private static final CURRENT_PERSISTABLE_VERSION:I = 0x1

.field private static final DEFAULT_DRM_DATA:[B

.field public static final FILE_EXTENSION:Ljava/lang/String; = ".m4p"

.field private static final PERSISTABLE_ENDPOINT_TYPE:Ljava/lang/String; = "endpoint-type"

.field private static final PERSISTABLE_KEY_ADAM_ID:Ljava/lang/String; = "adam-id"

.field private static final PERSISTABLE_KEY_DP_INFO_PREFIX:Ljava/lang/String; = "dp-"

.field private static final PERSISTABLE_KEY_FILE_EXTENSION:Ljava/lang/String; = "file-extension"

.field private static final PERSISTABLE_KEY_FILE_SIZE:Ljava/lang/String; = "file-size"

.field private static final PERSISTABLE_KEY_FLAVOR:Ljava/lang/String; = "flavor"

.field private static final PERSISTABLE_KEY_PROTECTION_TYPE:Ljava/lang/String; = "protection-type"

.field private static final PERSISTABLE_KEY_SINF1_PREFIX:Ljava/lang/String; = "s1-"

.field private static final PERSISTABLE_KEY_SINF2_PREFIX:Ljava/lang/String; = "s2-"

.field private static final PERSISTABLE_KEY_STORE_ID:Ljava/lang/String; = "store-id"

.field private static final PERSISTABLE_KEY_TYPE:Ljava/lang/String; = "asset-type"

.field private static final PERSISTABLE_KEY_VERSION:Ljava/lang/String; = "version"


# instance fields
.field private adamId:J

.field private assetDownloadName:Ljava/lang/String;

.field private checkSum:Ljava/lang/String;

.field private downloadKey:Ljava/lang/String;

.field private downloadUrl:Ljava/lang/String;

.field private dpInfos:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "[B>;"
        }
    .end annotation
.end field

.field private endpointType:I

.field private fileExtension:Ljava/lang/String;

.field private fileSize:J

.field private flavor:Ljava/lang/String;

.field private keyCertUrl:Ljava/lang/String;

.field private keyServerProtocolType:Ljava/lang/String;

.field private keyServerUrl:Ljava/lang/String;

.field private miniSinf:[B

.field private periodId:J

.field private protectionType:I

.field private sinfs1:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "[B>;"
        }
    .end annotation
.end field

.field private sinfs2:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "[B>;"
        }
    .end annotation
.end field

.field private storeId:J

.field private type:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [B

    .line 3
    .line 4
    sput-object v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 9

    const/4 v7, 0x1

    .line 1
    sget-object v8, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->UNKNOWN:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    const-wide/16 v1, 0x0

    const-wide/16 v3, 0x0

    const-string v5, "HQ"

    const/4 v6, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/model/MediaAssetInfo;-><init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V

    return-void
.end method

.method public constructor <init>(JJLjava/lang/String;IILcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 3
    iput-wide v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileSize:J

    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->storeId:J

    .line 5
    iput-wide p3, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->adamId:J

    .line 6
    iput-object p5, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->flavor:Ljava/lang/String;

    .line 7
    iput p6, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->endpointType:I

    .line 8
    iput p7, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->protectionType:I

    .line 9
    iput-object p8, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->type:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 10
    const-string p1, ".m4p"

    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileExtension:Ljava/lang/String;

    .line 11
    new-instance p1, Landroid/util/SparseArray;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Landroid/util/SparseArray;-><init>(I)V

    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs1:Landroid/util/SparseArray;

    .line 12
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1, p2}, Landroid/util/SparseArray;-><init>(I)V

    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs2:Landroid/util/SparseArray;

    .line 13
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1, p2}, Landroid/util/SparseArray;-><init>(I)V

    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->dpInfos:Landroid/util/SparseArray;

    .line 14
    const-string p1, ""

    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->keyServerUrl:Ljava/lang/String;

    .line 15
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->keyCertUrl:Ljava/lang/String;

    .line 16
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->keyServerProtocolType:Ljava/lang/String;

    .line 17
    sget-object p1, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->miniSinf:[B

    return-void
.end method


# virtual methods
.method public addDpInfo(I[B)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->dpInfos:Landroid/util/SparseArray;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public addSinf(I[B[B)V
    .locals 1

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    sget-object p2, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs1:Landroid/util/SparseArray;

    .line 6
    .line 7
    invoke-virtual {v0, p1, p2}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    if-nez p3, :cond_1

    .line 11
    .line 12
    sget-object p3, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 13
    .line 14
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs2:Landroid/util/SparseArray;

    .line 15
    .line 16
    invoke-virtual {p0, p1, p3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public getAdamId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->adamId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getAssetDownloadName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->assetDownloadName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getCheckSum()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->checkSum:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDownloadKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->downloadKey:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDownloadUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->downloadUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getDpInfo(I)[B
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->dpInfos:Landroid/util/SparseArray;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 4
    .line 5
    invoke-virtual {p0, p1, v0}, Landroid/util/SparseArray;->get(ILjava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, [B

    .line 10
    .line 11
    return-object p0
.end method

.method public getEndpointType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->endpointType:I

    .line 2
    .line 3
    return p0
.end method

.method public getFileExtension()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileExtension:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getFileSize()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileSize:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getFlavor()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->flavor:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getKeyCertUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->keyCertUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getKeyServerProtocolType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->keyServerProtocolType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getKeyServerUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->keyServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getPeriodId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->periodId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getProtectionType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->protectionType:I

    .line 2
    .line 3
    return p0
.end method

.method public getSinf1(I)[B
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->type:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD_WITH_MINISINF:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->CACHE_WITH_MINISINF:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs1:Landroid/util/SparseArray;

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Landroid/util/SparseArray;->get(ILjava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, [B

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->miniSinf:[B

    .line 24
    .line 25
    return-object p0
.end method

.method public getSinf2(I)[B
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->type:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD_WITH_MINISINF:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    sget-object v1, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->CACHE_WITH_MINISINF:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 8
    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs2:Landroid/util/SparseArray;

    .line 13
    .line 14
    sget-object v0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Landroid/util/SparseArray;->get(ILjava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, [B

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    :goto_0
    sget-object p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 24
    .line 25
    return-object p0
.end method

.method public getStoreId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->storeId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getType()Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->type:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 2
    .line 3
    return-object p0
.end method

.method public readFromByteArray([B)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->readFromInputStream(Ljava/io/InputStream;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public readFromInputStream(Ljava/io/InputStream;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/android/music/playback/util/PersistableMap;->createFromInputStream(Ljava/io/InputStream;)Lcom/apple/android/music/playback/util/PersistableMap;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "store-id"

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/util/PersistableMap;->getLong(Ljava/lang/String;)J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    iput-wide v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->storeId:J

    .line 12
    .line 13
    const-string v0, "adam-id"

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/util/PersistableMap;->getLong(Ljava/lang/String;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iput-wide v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->adamId:J

    .line 20
    .line 21
    const-string v0, "endpoint-type"

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/util/PersistableMap;->getInt(Ljava/lang/String;I)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iput v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->endpointType:I

    .line 29
    .line 30
    const-string v0, "protection-type"

    .line 31
    .line 32
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/playback/util/PersistableMap;->getInt(Ljava/lang/String;I)I

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    iput v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->protectionType:I

    .line 37
    .line 38
    invoke-static {}, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->values()[Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sget-object v1, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->UNKNOWN:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 43
    .line 44
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    const-string v2, "asset-type"

    .line 49
    .line 50
    invoke-virtual {p1, v2, v1}, Lcom/apple/android/music/playback/util/PersistableMap;->getInt(Ljava/lang/String;I)I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    aget-object v0, v0, v1

    .line 55
    .line 56
    iput-object v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->type:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 57
    .line 58
    const-string v0, "flavor"

    .line 59
    .line 60
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/util/PersistableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iput-object v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->flavor:Ljava/lang/String;

    .line 65
    .line 66
    const-string v0, "file-size"

    .line 67
    .line 68
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/util/PersistableMap;->getLong(Ljava/lang/String;)J

    .line 69
    .line 70
    .line 71
    move-result-wide v0

    .line 72
    iput-wide v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileSize:J

    .line 73
    .line 74
    const-string v0, "file-extension"

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Lcom/apple/android/music/playback/util/PersistableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    iput-object v0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileExtension:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {p1}, Lcom/apple/android/music/playback/util/PersistableMap;->keySet()Ljava/util/Set;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_3

    .line 95
    .line 96
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    check-cast v1, Ljava/lang/String;

    .line 101
    .line 102
    const-string v2, "s1-"

    .line 103
    .line 104
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 105
    .line 106
    .line 107
    move-result v2

    .line 108
    const/4 v3, 0x3

    .line 109
    if-eqz v2, :cond_1

    .line 110
    .line 111
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 116
    .line 117
    .line 118
    move-result v2

    .line 119
    iget-object v3, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs1:Landroid/util/SparseArray;

    .line 120
    .line 121
    sget-object v4, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 122
    .line 123
    invoke-virtual {p1, v1, v4}, Lcom/apple/android/music/playback/util/PersistableMap;->getByteArray(Ljava/lang/String;[B)[B

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    invoke-virtual {v3, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_1
    const-string v2, "s2-"

    .line 132
    .line 133
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 134
    .line 135
    .line 136
    move-result v2

    .line 137
    if-eqz v2, :cond_2

    .line 138
    .line 139
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 144
    .line 145
    .line 146
    move-result v2

    .line 147
    iget-object v3, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs2:Landroid/util/SparseArray;

    .line 148
    .line 149
    sget-object v4, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 150
    .line 151
    invoke-virtual {p1, v1, v4}, Lcom/apple/android/music/playback/util/PersistableMap;->getByteArray(Ljava/lang/String;[B)[B

    .line 152
    .line 153
    .line 154
    move-result-object v1

    .line 155
    invoke-virtual {v3, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 156
    .line 157
    .line 158
    goto :goto_0

    .line 159
    :cond_2
    const-string v2, "dp-"

    .line 160
    .line 161
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 162
    .line 163
    .line 164
    move-result v2

    .line 165
    if-eqz v2, :cond_0

    .line 166
    .line 167
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 172
    .line 173
    .line 174
    move-result v2

    .line 175
    iget-object v3, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->dpInfos:Landroid/util/SparseArray;

    .line 176
    .line 177
    invoke-virtual {p1, v1}, Lcom/apple/android/music/playback/util/PersistableMap;->getByteArray(Ljava/lang/String;)[B

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-virtual {v3, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 182
    .line 183
    .line 184
    goto :goto_0

    .line 185
    :cond_3
    return-void
.end method

.method public setAssetDownloadName(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->assetDownloadName:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setCheckSum(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->checkSum:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->downloadKey:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setDownloadUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->downloadUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setEndpointType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->endpointType:I

    .line 2
    .line 3
    return-void
.end method

.method public setFileExtension(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileExtension:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setFileSize(J)V
    .locals 2

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-lez v0, :cond_0

    .line 6
    .line 7
    iput-wide p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileSize:J

    .line 8
    .line 9
    :cond_0
    return-void
.end method

.method public setKeyCertUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->keyCertUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setKeyServerProtocolType(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->keyServerProtocolType:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setKeyServerUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->keyServerUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public setMiniSinf([B)V
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lcom/apple/android/music/playback/model/MediaAssetInfo;->DEFAULT_DRM_DATA:[B

    .line 4
    .line 5
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->miniSinf:[B

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iput-object p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->miniSinf:[B

    .line 9
    .line 10
    return-void
.end method

.method public setPeriodId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->periodId:J

    .line 2
    .line 3
    return-void
.end method

.method public setProtectionType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->protectionType:I

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "MediaAssetInfo(storeId="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-wide v1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->storeId:J

    .line 9
    .line 10
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", adamId="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->adamId:J

    .line 19
    .line 20
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", flavor="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->flavor:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", endpointType="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->endpointType:I

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", protectionType="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget v1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->protectionType:I

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", type="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->type:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string p0, ")"

    .line 64
    .line 65
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method

.method public writeToByteArray()[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lcom/apple/android/music/playback/model/MediaAssetInfo;->writeToOutputStream(Ljava/io/OutputStream;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public writeToOutputStream(Ljava/io/OutputStream;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/util/PersistableMap;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/util/PersistableMap;-><init>(I)V

    .line 6
    .line 7
    .line 8
    const-string v1, "version"

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/playback/util/PersistableMap;->putInt(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    const-string v1, "store-id"

    .line 15
    .line 16
    iget-wide v2, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->storeId:J

    .line 17
    .line 18
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/playback/util/PersistableMap;->putLong(Ljava/lang/String;J)V

    .line 19
    .line 20
    .line 21
    const-string v1, "adam-id"

    .line 22
    .line 23
    iget-wide v2, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->adamId:J

    .line 24
    .line 25
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/playback/util/PersistableMap;->putLong(Ljava/lang/String;J)V

    .line 26
    .line 27
    .line 28
    const-string v1, "endpoint-type"

    .line 29
    .line 30
    iget v2, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->endpointType:I

    .line 31
    .line 32
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/playback/util/PersistableMap;->putInt(Ljava/lang/String;I)V

    .line 33
    .line 34
    .line 35
    const-string v1, "protection-type"

    .line 36
    .line 37
    iget v2, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->protectionType:I

    .line 38
    .line 39
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/playback/util/PersistableMap;->putInt(Ljava/lang/String;I)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->type:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 43
    .line 44
    sget-object v2, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->PROGRESSIVE_DOWNLOAD:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 45
    .line 46
    if-ne v1, v2, :cond_0

    .line 47
    .line 48
    sget-object v1, Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;->CACHED:Lcom/apple/android/music/playback/model/MediaAssetInfo$MediaAssetInfoType;

    .line 49
    .line 50
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    const-string v2, "asset-type"

    .line 55
    .line 56
    invoke-virtual {v0, v2, v1}, Lcom/apple/android/music/playback/util/PersistableMap;->putInt(Ljava/lang/String;I)V

    .line 57
    .line 58
    .line 59
    const-string v1, "flavor"

    .line 60
    .line 61
    iget-object v2, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->flavor:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/playback/util/PersistableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v1, "file-size"

    .line 67
    .line 68
    iget-wide v2, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileSize:J

    .line 69
    .line 70
    invoke-virtual {v0, v1, v2, v3}, Lcom/apple/android/music/playback/util/PersistableMap;->putLong(Ljava/lang/String;J)V

    .line 71
    .line 72
    .line 73
    const-string v1, "file-extension"

    .line 74
    .line 75
    iget-object v2, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->fileExtension:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v0, v1, v2}, Lcom/apple/android/music/playback/util/PersistableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    iget-object v1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs1:Landroid/util/SparseArray;

    .line 81
    .line 82
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    const/4 v2, 0x0

    .line 87
    move v3, v2

    .line 88
    :goto_0
    if-ge v3, v1, :cond_1

    .line 89
    .line 90
    iget-object v4, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs1:Landroid/util/SparseArray;

    .line 91
    .line 92
    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->keyAt(I)I

    .line 93
    .line 94
    .line 95
    move-result v4

    .line 96
    iget-object v5, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs1:Landroid/util/SparseArray;

    .line 97
    .line 98
    invoke-virtual {v5, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    check-cast v5, [B

    .line 103
    .line 104
    new-instance v6, Ljava/lang/StringBuilder;

    .line 105
    .line 106
    const-string v7, "s1-"

    .line 107
    .line 108
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/playback/util/PersistableMap;->putByteArray(Ljava/lang/String;[B)V

    .line 119
    .line 120
    .line 121
    add-int/lit8 v3, v3, 0x1

    .line 122
    .line 123
    goto :goto_0

    .line 124
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs1:Landroid/util/SparseArray;

    .line 125
    .line 126
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 127
    .line 128
    .line 129
    move-result v1

    .line 130
    move v3, v2

    .line 131
    :goto_1
    if-ge v3, v1, :cond_2

    .line 132
    .line 133
    iget-object v4, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs2:Landroid/util/SparseArray;

    .line 134
    .line 135
    invoke-virtual {v4, v3}, Landroid/util/SparseArray;->keyAt(I)I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    iget-object v5, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->sinfs2:Landroid/util/SparseArray;

    .line 140
    .line 141
    invoke-virtual {v5, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v5

    .line 145
    check-cast v5, [B

    .line 146
    .line 147
    new-instance v6, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    const-string v7, "s2-"

    .line 150
    .line 151
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v4

    .line 161
    invoke-virtual {v0, v4, v5}, Lcom/apple/android/music/playback/util/PersistableMap;->putByteArray(Ljava/lang/String;[B)V

    .line 162
    .line 163
    .line 164
    add-int/lit8 v3, v3, 0x1

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->dpInfos:Landroid/util/SparseArray;

    .line 168
    .line 169
    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    .line 170
    .line 171
    .line 172
    move-result v1

    .line 173
    :goto_2
    if-ge v2, v1, :cond_3

    .line 174
    .line 175
    iget-object v3, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->dpInfos:Landroid/util/SparseArray;

    .line 176
    .line 177
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->keyAt(I)I

    .line 178
    .line 179
    .line 180
    move-result v3

    .line 181
    iget-object v4, p0, Lcom/apple/android/music/playback/model/MediaAssetInfo;->dpInfos:Landroid/util/SparseArray;

    .line 182
    .line 183
    invoke-virtual {v4, v2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    move-result-object v4

    .line 187
    check-cast v4, [B

    .line 188
    .line 189
    new-instance v5, Ljava/lang/StringBuilder;

    .line 190
    .line 191
    const-string v6, "dp-"

    .line 192
    .line 193
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    invoke-virtual {v0, v3, v4}, Lcom/apple/android/music/playback/util/PersistableMap;->putByteArray(Ljava/lang/String;[B)V

    .line 204
    .line 205
    .line 206
    add-int/lit8 v2, v2, 0x1

    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_3
    invoke-static {v0, p1}, Lcom/apple/android/music/playback/util/PersistableMap;->writeToOutputStream(Lcom/apple/android/music/playback/util/PersistableMap;Ljava/io/OutputStream;)V

    .line 210
    .line 211
    .line 212
    return-void
.end method
