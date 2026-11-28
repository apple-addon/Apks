.class public final Lcom/apple/android/music/playback/model/DrmException;
.super Ljava/lang/Exception;
.source "MusicApp"


# static fields
.field public static final ERROR_CODE_DRM_SINF_FORMAT:I = -0xa421

.field public static final ERROR_CODE_ITEM_REVOKED:I = -0xa658

.field public static final ERROR_CODE_SUBSCRIPTION_EXPIRED:I = -0xa65b

.field public static final ERROR_CODE_SUBSCRIPTION_KEY_MISSING:I = -0xa659


# instance fields
.field private final componentErrorCode:I

.field private final errorCode:I

.field private final errorMessage:Ljava/lang/String;

.field private itemPersistentId:J


# direct methods
.method public constructor <init>(IILjava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "DRM ErrorCode: "

    .line 2
    .line 3
    const-string v1, " componentCode "

    .line 4
    .line 5
    const-string v2, " message "

    .line 6
    .line 7
    invoke-static {v0, p1, v1, p2, v2}, LA/e;->d(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iput p1, p0, Lcom/apple/android/music/playback/model/DrmException;->errorCode:I

    .line 22
    .line 23
    iput p2, p0, Lcom/apple/android/music/playback/model/DrmException;->componentErrorCode:I

    .line 24
    .line 25
    iput-object p3, p0, Lcom/apple/android/music/playback/model/DrmException;->errorMessage:Ljava/lang/String;

    .line 26
    .line 27
    const-wide/16 p1, 0x0

    .line 28
    .line 29
    iput-wide p1, p0, Lcom/apple/android/music/playback/model/DrmException;->itemPersistentId:J

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public getComponentErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/DrmException;->componentErrorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public getErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/DrmException;->errorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public getItemPersistentId()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/playback/model/DrmException;->itemPersistentId:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public setItemPersistentId(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/apple/android/music/playback/model/DrmException;->itemPersistentId:J

    .line 2
    .line 3
    return-void
.end method
