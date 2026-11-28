.class public final Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$$serializer;,
        Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0006\n\u0002\u0008$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u001a\u0008\u0087\u0008\u0018\u0000 _2\u00020\u0001:\u0002_`Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000e\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000c\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000c\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u00a2\u0006\u0004\u0008\u0012\u0010\u0013B\u00a3\u0001\u0008\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000e\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000c\u0012\u0006\u0010\u0010\u001a\u00020\u000c\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\n\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\u0008\u0012\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001d\u0010\u001cJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0004\u0008 \u0010!J-\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000c\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010%\u001a\u00020\u00002\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u00a2\u0006\u0004\u0008%\u0010&J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010\'\u001a\u00020\u000c\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u0010\u0010,\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008,\u0010+J\u0010\u0010-\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008-\u0010+J\u0010\u0010.\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008.\u0010+J\u0010\u0010/\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008/\u0010+J\u0010\u00100\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u00080\u0010+J\u0010\u00101\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u00081\u0010+J\u0010\u00102\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u00082\u0010+J\u0010\u00103\u001a\u00020\nH\u00c6\u0003\u00a2\u0006\u0004\u00083\u0010\u001cJ\u0010\u00104\u001a\u00020\u000cH\u00c6\u0003\u00a2\u0006\u0004\u00084\u00105J\u0010\u00106\u001a\u00020\u000cH\u00c6\u0003\u00a2\u0006\u0004\u00086\u00105J\u0010\u00107\u001a\u00020\u000cH\u00c6\u0003\u00a2\u0006\u0004\u00087\u00105J\u0010\u00108\u001a\u00020\u000cH\u00c6\u0003\u00a2\u0006\u0004\u00088\u00105J\u0012\u00109\u001a\u0004\u0018\u00010\u0000H\u00c6\u0003\u00a2\u0006\u0004\u00089\u0010:J\u0094\u0001\u0010;\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00022\u0008\u0008\u0002\u0010\t\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000c2\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0000H\u00c6\u0001\u00a2\u0006\u0004\u0008;\u0010<J\u0010\u0010=\u001a\u00020\u0014H\u00d6\u0001\u00a2\u0006\u0004\u0008=\u0010>J\u001a\u0010@\u001a\u00020\n2\u0008\u0010?\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008@\u0010AJ\'\u0010J\u001a\u00020G2\u0006\u0010B\u001a\u00020\u00002\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0001\u00a2\u0006\u0004\u0008H\u0010IR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010K\u001a\u0004\u0008L\u0010+R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010K\u001a\u0004\u0008M\u0010+R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010K\u001a\u0004\u0008N\u0010+R\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010K\u001a\u0004\u0008O\u0010+R\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010K\u001a\u0004\u0008P\u0010+R\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010K\u001a\u0004\u0008Q\u0010+R\u0017\u0010\t\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010K\u001a\u0004\u0008R\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010S\u001a\u0004\u0008\u000b\u0010\u001cR\u0017\u0010\r\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010T\u001a\u0004\u0008U\u00105R\u0017\u0010\u000e\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010T\u001a\u0004\u0008V\u00105R\u0017\u0010\u000f\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010T\u001a\u0004\u0008W\u00105R\u0017\u0010\u0010\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010T\u001a\u0004\u0008X\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010Y\u001a\u0004\u0008Z\u0010:R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010[R\"\u0010\u0017\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010S\u001a\u0004\u0008\\\u0010\u001c\"\u0004\u0008]\u0010^\u00a8\u0006a"
    }
    d2 = {
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "",
        "",
        "assetId",
        "serverUrl",
        "keyUri",
        "key",
        "keyServerProtocol",
        "keyFormatVersion",
        "certificateUrl",
        "",
        "isOffline",
        "",
        "renewAfterInSecs",
        "creationTimeInMillis",
        "expiryTimeInMillis",
        "sourceReleasedTimeMillis",
        "previousLicenseKeyData",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V",
        "",
        "seen0",
        "MAX_LICENSE_DURATION_TO_RENEW_MILLIS",
        "usedForRendering",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;IZLfk/k0;)V",
        "requiresRefresh",
        "()Z",
        "isUpForDailyUpdate",
        "",
        "timeInHrs",
        "isSourceReleasedTimeAfterHrs",
        "(D)Z",
        "decryptionKey",
        "copyWithNewDecryptionKey",
        "(Ljava/lang/String;JJJ)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "copyWithPreviousLicenseKeyData",
        "(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "sourceReleaseTimeInMillis",
        "copyWithSourceReleaseTime",
        "(J)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "toString",
        "()Ljava/lang/String;",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "()J",
        "component10",
        "component11",
        "component12",
        "component13",
        "()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "copy",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$ExoPlayerCore_release",
        "(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getAssetId",
        "getServerUrl",
        "getKeyUri",
        "getKey",
        "getKeyServerProtocol",
        "getKeyFormatVersion",
        "getCertificateUrl",
        "Z",
        "J",
        "getRenewAfterInSecs",
        "getCreationTimeInMillis",
        "getExpiryTimeInMillis",
        "getSourceReleasedTimeMillis",
        "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;",
        "getPreviousLicenseKeyData",
        "I",
        "getUsedForRendering",
        "setUsedForRendering",
        "(Z)V",
        "Companion",
        "$serializer",
        "ExoPlayerCore_release"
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
.field public static final Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

.field public static final DEFAULT_SHARED_LICENSE_KEY_URI:Ljava/lang/String; = "skd://itunes.apple.com/P000000000/s1/e1"

.field private static final EMPTY_LICENSE_KEY_DATA:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;


# instance fields
.field private final MAX_LICENSE_DURATION_TO_RENEW_MILLIS:I

.field private final assetId:Ljava/lang/String;

.field private final certificateUrl:Ljava/lang/String;

.field private final creationTimeInMillis:J

.field private final expiryTimeInMillis:J

.field private final isOffline:Z

.field private final key:Ljava/lang/String;

.field private final keyFormatVersion:Ljava/lang/String;

.field private final keyServerProtocol:Ljava/lang/String;

.field private final keyUri:Ljava/lang/String;

.field private final previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

.field private final renewAfterInSecs:J

.field private final serverUrl:Ljava/lang/String;

.field private final sourceReleasedTimeMillis:J

.field private volatile usedForRendering:Z


# direct methods
.method static constructor <clinit>()V
    .locals 22

    .line 1
    new-instance v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->Companion:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;

    .line 8
    .line 9
    new-instance v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 10
    .line 11
    const/16 v20, 0x1800

    .line 12
    .line 13
    const/16 v21, 0x0

    .line 14
    .line 15
    const-string v3, ""

    .line 16
    .line 17
    const-string v4, ""

    .line 18
    .line 19
    const-string v5, ""

    .line 20
    .line 21
    const-string v6, ""

    .line 22
    .line 23
    const-string v7, ""

    .line 24
    .line 25
    const-string v8, ""

    .line 26
    .line 27
    const-string v9, ""

    .line 28
    .line 29
    const/4 v10, 0x0

    .line 30
    const-wide/16 v11, 0x0

    .line 31
    .line 32
    const-wide/16 v13, 0x0

    .line 33
    .line 34
    const-wide/16 v15, 0x0

    .line 35
    .line 36
    const-wide/16 v17, 0x0

    .line 37
    .line 38
    const/16 v19, 0x0

    .line 39
    .line 40
    invoke-direct/range {v2 .. v21}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;ILkotlin/jvm/internal/g;)V

    .line 41
    .line 42
    .line 43
    sput-object v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->EMPTY_LICENSE_KEY_DATA:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 44
    .line 45
    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;IZLfk/k0;)V
    .locals 3

    and-int/lit16 v0, p1, 0x7ff

    const/4 v1, 0x0

    const/16 v2, 0x7ff

    if-ne v2, v0, :cond_4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    iput-object p3, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    iput-object p4, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    iput-object p5, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    iput-object p6, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    iput-object p7, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    iput-object p8, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    iput-boolean p9, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    iput-wide p10, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    move-wide p2, p12

    iput-wide p2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    move-wide/from16 p2, p14

    iput-wide p2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_0

    const-wide/16 p2, 0x0

    :goto_0
    iput-wide p2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    goto :goto_1

    :cond_0
    move-wide/from16 p2, p16

    goto :goto_0

    :goto_1
    and-int/lit16 p2, p1, 0x1000

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    goto :goto_2

    :cond_1
    move-object/from16 p2, p18

    iput-object p2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    :goto_2
    and-int/lit16 p2, p1, 0x2000

    if-nez p2, :cond_2

    const p2, 0xea60

    :goto_3
    iput p2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->MAX_LICENSE_DURATION_TO_RENEW_MILLIS:I

    goto :goto_4

    :cond_2
    move/from16 p2, p19

    goto :goto_3

    :goto_4
    and-int/lit16 p1, p1, 0x4000

    if-nez p1, :cond_3

    const/4 p1, 0x1

    :goto_5
    iput-boolean p1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->usedForRendering:Z

    return-void

    :cond_3
    move/from16 p1, p20

    goto :goto_5

    :cond_4
    sget-object p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$$serializer;->INSTANCE:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$$serializer;

    invoke-virtual {p0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$$serializer;->getDescriptor()Ldk/e;

    move-result-object p0

    invoke-static {p1, v2, p0}, LJi/e;->h(IILdk/e;)V

    throw v1
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V
    .locals 1

    const-string v0, "assetId"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serverUrl"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "keyUri"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "key"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "keyServerProtocol"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "keyFormatVersion"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "certificateUrl"

    invoke-static {p7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 6
    iput-object p4, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 7
    iput-object p5, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 8
    iput-object p6, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 9
    iput-object p7, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 10
    iput-boolean p8, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 11
    iput-wide p9, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 12
    iput-wide p11, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 13
    iput-wide p13, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    move-wide/from16 p1, p15

    .line 14
    iput-wide p1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    move-object/from16 p1, p17

    .line 15
    iput-object p1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    const p1, 0xea60

    .line 16
    iput p1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->MAX_LICENSE_DURATION_TO_RENEW_MILLIS:I

    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->usedForRendering:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;ILkotlin/jvm/internal/g;)V
    .locals 21

    move/from16 v0, p18

    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_0

    const-wide/16 v1, 0x0

    move-wide/from16 v18, v1

    goto :goto_0

    :cond_0
    move-wide/from16 v18, p15

    :goto_0
    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    move-object/from16 v20, v0

    :goto_1
    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    move-object/from16 v7, p4

    move-object/from16 v8, p5

    move-object/from16 v9, p6

    move-object/from16 v10, p7

    move/from16 v11, p8

    move-wide/from16 v12, p9

    move-wide/from16 v14, p11

    move-wide/from16 v16, p13

    goto :goto_2

    :cond_1
    move-object/from16 v20, p17

    goto :goto_1

    .line 18
    :goto_2
    invoke-direct/range {v3 .. v20}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    return-void
.end method

.method public static final synthetic access$getEMPTY_LICENSE_KEY_DATA$cp()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->EMPTY_LICENSE_KEY_DATA:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic copy$default(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;ILjava/lang/Object;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    move/from16 v1, p18

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-object v8, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-boolean v9, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    goto :goto_7

    :cond_7
    move/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-wide v10, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    goto :goto_8

    :cond_8
    move-wide/from16 v10, p9

    :goto_8
    and-int/lit16 v12, v1, 0x200

    if-eqz v12, :cond_9

    iget-wide v12, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    goto :goto_9

    :cond_9
    move-wide/from16 v12, p11

    :goto_9
    and-int/lit16 v14, v1, 0x400

    if-eqz v14, :cond_a

    iget-wide v14, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    goto :goto_a

    :cond_a
    move-wide/from16 v14, p13

    :goto_a
    move-object/from16 p1, v2

    and-int/lit16 v2, v1, 0x800

    move-object/from16 p2, v3

    if-eqz v2, :cond_b

    iget-wide v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    goto :goto_b

    :cond_b
    move-wide/from16 v2, p15

    :goto_b
    and-int/lit16 v1, v1, 0x1000

    if-eqz v1, :cond_c

    iget-object v1, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    move-object/from16 p18, v1

    :goto_c
    move-object/from16 p3, p2

    move-wide/from16 p16, v2

    move-object/from16 p4, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move/from16 p9, v9

    move-wide/from16 p10, v10

    move-wide/from16 p12, v12

    move-wide/from16 p14, v14

    move-object/from16 p2, p1

    move-object/from16 p1, v0

    goto :goto_d

    :cond_c
    move-object/from16 p18, p17

    goto :goto_c

    :goto_d
    invoke-virtual/range {p1 .. p18}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic write$Self$ExoPlayerCore_release(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Lek/b;Ldk/e;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {p1, p2, v1, v0}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-interface {p1, p2, v1, v0}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x2

    .line 14
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {p1, p2, v0, v2}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x3

    .line 20
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {p1, p2, v0, v2}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x4

    .line 26
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {p1, p2, v0, v2}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x5

    .line 32
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 33
    .line 34
    invoke-interface {p1, p2, v0, v2}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 35
    .line 36
    .line 37
    const/4 v0, 0x6

    .line 38
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 39
    .line 40
    invoke-interface {p1, p2, v0, v2}, Lek/b;->w0(Ldk/e;ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const/4 v0, 0x7

    .line 44
    iget-boolean v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 45
    .line 46
    invoke-interface {p1, p2, v0, v2}, Lek/b;->y(Ldk/e;IZ)V

    .line 47
    .line 48
    .line 49
    const/16 v0, 0x8

    .line 50
    .line 51
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 52
    .line 53
    invoke-interface {p1, p2, v0, v2, v3}, Lek/b;->S(Ldk/e;IJ)V

    .line 54
    .line 55
    .line 56
    const/16 v0, 0x9

    .line 57
    .line 58
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 59
    .line 60
    invoke-interface {p1, p2, v0, v2, v3}, Lek/b;->S(Ldk/e;IJ)V

    .line 61
    .line 62
    .line 63
    const/16 v0, 0xa

    .line 64
    .line 65
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 66
    .line 67
    invoke-interface {p1, p2, v0, v2, v3}, Lek/b;->S(Ldk/e;IJ)V

    .line 68
    .line 69
    .line 70
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    if-eqz v0, :cond_0

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 78
    .line 79
    const-wide/16 v4, 0x0

    .line 80
    .line 81
    cmp-long v0, v2, v4

    .line 82
    .line 83
    if-eqz v0, :cond_1

    .line 84
    .line 85
    :goto_0
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 86
    .line 87
    const/16 v0, 0xb

    .line 88
    .line 89
    invoke-interface {p1, p2, v0, v2, v3}, Lek/b;->S(Ldk/e;IJ)V

    .line 90
    .line 91
    .line 92
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_2

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_2
    iget-object v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 100
    .line 101
    if-eqz v0, :cond_3

    .line 102
    .line 103
    :goto_1
    sget-object v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$$serializer;->INSTANCE:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$$serializer;

    .line 104
    .line 105
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 106
    .line 107
    const/16 v3, 0xc

    .line 108
    .line 109
    invoke-interface {p1, p2, v3, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_4

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_4
    iget v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->MAX_LICENSE_DURATION_TO_RENEW_MILLIS:I

    .line 120
    .line 121
    const v2, 0xea60

    .line 122
    .line 123
    .line 124
    if-eq v0, v2, :cond_5

    .line 125
    .line 126
    :goto_2
    iget v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->MAX_LICENSE_DURATION_TO_RENEW_MILLIS:I

    .line 127
    .line 128
    const/16 v2, 0xd

    .line 129
    .line 130
    invoke-interface {p1, v2, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 131
    .line 132
    .line 133
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    goto :goto_3

    .line 140
    :cond_6
    iget-boolean v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->usedForRendering:Z

    .line 141
    .line 142
    if-eq v0, v1, :cond_7

    .line 143
    .line 144
    :goto_3
    iget-boolean p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->usedForRendering:Z

    .line 145
    .line 146
    const/16 v0, 0xe

    .line 147
    .line 148
    invoke-interface {p1, p2, v0, p0}, Lek/b;->y(Ldk/e;IZ)V

    .line 149
    .line 150
    .line 151
    :cond_7
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component10()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component11()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component12()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component13()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component8()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component9()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 19

    .line 1
    const-string v0, "assetId"

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    invoke-static {v2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v0, "serverUrl"

    .line 9
    .line 10
    move-object/from16 v3, p2

    .line 11
    .line 12
    invoke-static {v3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string v0, "keyUri"

    .line 16
    .line 17
    move-object/from16 v4, p3

    .line 18
    .line 19
    invoke-static {v4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-string v0, "key"

    .line 23
    .line 24
    move-object/from16 v5, p4

    .line 25
    .line 26
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    const-string v0, "keyServerProtocol"

    .line 30
    .line 31
    move-object/from16 v6, p5

    .line 32
    .line 33
    invoke-static {v6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const-string v0, "keyFormatVersion"

    .line 37
    .line 38
    move-object/from16 v7, p6

    .line 39
    .line 40
    invoke-static {v7, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    const-string v0, "certificateUrl"

    .line 44
    .line 45
    move-object/from16 v8, p7

    .line 46
    .line 47
    invoke-static {v8, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 51
    .line 52
    move/from16 v9, p8

    .line 53
    .line 54
    move-wide/from16 v10, p9

    .line 55
    .line 56
    move-wide/from16 v12, p11

    .line 57
    .line 58
    move-wide/from16 v14, p13

    .line 59
    .line 60
    move-wide/from16 v16, p15

    .line 61
    .line 62
    move-object/from16 v18, p17

    .line 63
    .line 64
    invoke-direct/range {v1 .. v18}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V

    .line 65
    .line 66
    .line 67
    return-object v1
.end method

.method public final copyWithNewDecryptionKey(Ljava/lang/String;JJJ)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v0, "decryptionKey"

    .line 4
    .line 5
    move-object/from16 v5, p1

    .line 6
    .line 7
    invoke-static {v5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v3, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v4, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v6, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 17
    .line 18
    iget-object v7, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v8, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 21
    .line 22
    iget-boolean v9, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 23
    .line 24
    iget-wide v10, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 25
    .line 26
    iget-object v0, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 27
    .line 28
    move-wide/from16 v12, p4

    .line 29
    .line 30
    move-wide/from16 v14, p6

    .line 31
    .line 32
    move-object/from16 v18, v0

    .line 33
    .line 34
    move-wide/from16 v16, v10

    .line 35
    .line 36
    move-wide/from16 v10, p2

    .line 37
    .line 38
    invoke-virtual/range {v1 .. v18}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method

.method public final copyWithPreviousLicenseKeyData(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v3, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v4, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v6, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v7, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v8, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v9, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 18
    .line 19
    iget-wide v10, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 20
    .line 21
    iget-wide v12, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 22
    .line 23
    iget-wide v14, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 24
    .line 25
    move-object v0, v2

    .line 26
    move-object/from16 v16, v3

    .line 27
    .line 28
    iget-wide v2, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 29
    .line 30
    move-wide/from16 v19, v2

    .line 31
    .line 32
    move-object/from16 v3, v16

    .line 33
    .line 34
    move-wide/from16 v16, v19

    .line 35
    .line 36
    move-object/from16 v18, p1

    .line 37
    .line 38
    move-object v2, v0

    .line 39
    invoke-virtual/range {v1 .. v18}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    return-object v0
.end method

.method public final copyWithSourceReleaseTime(J)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v3, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v4, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v5, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v6, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v7, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v8, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v9, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 18
    .line 19
    iget-wide v10, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 20
    .line 21
    iget-wide v12, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 22
    .line 23
    iget-wide v14, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 24
    .line 25
    iget-object v0, v1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 26
    .line 27
    move-wide/from16 v16, p1

    .line 28
    .line 29
    move-object/from16 v18, v0

    .line 30
    .line 31
    invoke-virtual/range {v1 .. v18}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->copy(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    iget-object v1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v3, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 71
    .line 72
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_7

    .line 77
    .line 78
    return v2

    .line 79
    :cond_7
    iget-object v1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 80
    .line 81
    iget-object v3, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 82
    .line 83
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    if-nez v1, :cond_8

    .line 88
    .line 89
    return v2

    .line 90
    :cond_8
    iget-boolean v1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 91
    .line 92
    iget-boolean v3, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 93
    .line 94
    if-eq v1, v3, :cond_9

    .line 95
    .line 96
    return v2

    .line 97
    :cond_9
    iget-wide v3, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 98
    .line 99
    iget-wide v5, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 100
    .line 101
    cmp-long v1, v3, v5

    .line 102
    .line 103
    if-eqz v1, :cond_a

    .line 104
    .line 105
    return v2

    .line 106
    :cond_a
    iget-wide v3, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 107
    .line 108
    iget-wide v5, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 109
    .line 110
    cmp-long v1, v3, v5

    .line 111
    .line 112
    if-eqz v1, :cond_b

    .line 113
    .line 114
    return v2

    .line 115
    :cond_b
    iget-wide v3, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 116
    .line 117
    iget-wide v5, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 118
    .line 119
    cmp-long v1, v3, v5

    .line 120
    .line 121
    if-eqz v1, :cond_c

    .line 122
    .line 123
    return v2

    .line 124
    :cond_c
    iget-wide v3, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 125
    .line 126
    iget-wide v5, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 127
    .line 128
    cmp-long v1, v3, v5

    .line 129
    .line 130
    if-eqz v1, :cond_d

    .line 131
    .line 132
    return v2

    .line 133
    :cond_d
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 134
    .line 135
    iget-object p1, p1, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 136
    .line 137
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result p0

    .line 141
    if-nez p0, :cond_e

    .line 142
    .line 143
    return v2

    .line 144
    :cond_e
    return v0
.end method

.method public final getAssetId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCertificateUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCreationTimeInMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getExpiryTimeInMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getKey()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeyFormatVersion()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeyServerProtocol()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKeyUri()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPreviousLicenseKeyData()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRenewAfterInSecs()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getServerUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSourceReleasedTimeMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getUsedForRendering()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->usedForRendering:Z

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    iget-object v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v0, v1, v2}, LJ3/C;->a(IILjava/lang/String;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-boolean v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 47
    .line 48
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 53
    .line 54
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 59
    .line 60
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 65
    .line 66
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 71
    .line 72
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    iget-object p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 77
    .line 78
    if-nez p0, :cond_0

    .line 79
    .line 80
    const/4 p0, 0x0

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->hashCode()I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    :goto_0
    add-int/2addr v0, p0

    .line 87
    return v0
.end method

.method public final isOffline()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isSourceReleasedTimeAfterHrs(D)Z
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v0, v0, v2

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    long-to-double v0, v0

    .line 14
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 15
    .line 16
    long-to-double v2, v2

    .line 17
    const/16 p0, 0x3c

    .line 18
    .line 19
    int-to-double v4, p0

    .line 20
    mul-double/2addr p1, v4

    .line 21
    mul-double/2addr p1, v4

    .line 22
    const/16 p0, 0x3e8

    .line 23
    .line 24
    int-to-double v4, p0

    .line 25
    mul-double/2addr p1, v4

    .line 26
    add-double/2addr p1, v2

    .line 27
    cmpl-double p0, v0, p1

    .line 28
    .line 29
    if-lez p0, :cond_0

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    return p0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    return p0
.end method

.method public final isUpForDailyUpdate()Z
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    iget-wide v2, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 10
    .line 11
    const p0, 0x5265c00

    .line 12
    .line 13
    .line 14
    int-to-long v4, p0

    .line 15
    add-long/2addr v2, v4

    .line 16
    cmp-long p0, v0, v2

    .line 17
    .line 18
    if-lez p0, :cond_0

    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    return p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0
.end method

.method public final requiresRefresh()Z
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 7
    .line 8
    const-string v2, "skd://itunes.apple.com/P000000000/s1/e1"

    .line 9
    .line 10
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    return v1

    .line 17
    :cond_0
    iget-object v0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 18
    .line 19
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-lez v0, :cond_1

    .line 24
    .line 25
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 26
    .line 27
    .line 28
    move-result-wide v2

    .line 29
    iget-wide v4, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 30
    .line 31
    iget p0, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->MAX_LICENSE_DURATION_TO_RENEW_MILLIS:I

    .line 32
    .line 33
    int-to-long v6, p0

    .line 34
    sub-long/2addr v4, v6

    .line 35
    cmp-long p0, v2, v4

    .line 36
    .line 37
    if-lez p0, :cond_1

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_1
    return v1
.end method

.method public final setUsedForRendering(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->usedForRendering:Z

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const-string v2, "LicenseKeyData(assetId="

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, ", serverUrl="

    .line 16
    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget-object v3, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v3, ", keyUri="

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v4, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 31
    .line 32
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v4, ", keyHash="

    .line 36
    .line 37
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-object v5, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v5, ", keyServerProtocol="

    .line 50
    .line 51
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-object v6, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v6, ", keyFormatVersion="

    .line 60
    .line 61
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    iget-object v7, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v7, ", certificateUrl="

    .line 70
    .line 71
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    iget-object v8, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 75
    .line 76
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v8, ", isOffline="

    .line 80
    .line 81
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    iget-boolean v9, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 85
    .line 86
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 87
    .line 88
    .line 89
    const-string v9, ", renewAfterInSecs="

    .line 90
    .line 91
    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    iget-wide v10, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 95
    .line 96
    invoke-virtual {v1, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v10, ", creationTimeInMillis="

    .line 100
    .line 101
    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    iget-wide v11, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 105
    .line 106
    invoke-virtual {v1, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v11, ", expiryTimeInMillis="

    .line 110
    .line 111
    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    iget-wide v12, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 115
    .line 116
    invoke-virtual {v1, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v12, ", sourceReleasedTimeMillis="

    .line 120
    .line 121
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    iget-wide v13, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 125
    .line 126
    invoke-virtual {v1, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v13, ", usedForRendering="

    .line 130
    .line 131
    invoke-virtual {v1, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    iget-boolean v14, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->usedForRendering:Z

    .line 135
    .line 136
    const-string v15, ", "

    .line 137
    .line 138
    invoke-static {v1, v14, v15}, LJ3/h;->b(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    iget-object v14, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 143
    .line 144
    if-nez v14, :cond_0

    .line 145
    .line 146
    const-string v0, "previousLicenseKeyData = null"

    .line 147
    .line 148
    const/16 v2, 0x29

    .line 149
    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_0
    new-instance v14, Ljava/lang/StringBuilder;

    .line 153
    .line 154
    const-string v15, "previousLicenseKeyData = LicenseKeyData(assetId="

    .line 155
    .line 156
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    iget-object v15, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 160
    .line 161
    iget-object v15, v15, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->assetId:Ljava/lang/String;

    .line 162
    .line 163
    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 170
    .line 171
    iget-object v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->serverUrl:Ljava/lang/String;

    .line 172
    .line 173
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v14, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 180
    .line 181
    iget-object v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyUri:Ljava/lang/String;

    .line 182
    .line 183
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    invoke-virtual {v14, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 190
    .line 191
    iget-object v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->key:Ljava/lang/String;

    .line 192
    .line 193
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    .line 202
    .line 203
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 204
    .line 205
    iget-object v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyServerProtocol:Ljava/lang/String;

    .line 206
    .line 207
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 208
    .line 209
    .line 210
    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 214
    .line 215
    iget-object v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->keyFormatVersion:Ljava/lang/String;

    .line 216
    .line 217
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 224
    .line 225
    iget-object v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->certificateUrl:Ljava/lang/String;

    .line 226
    .line 227
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 234
    .line 235
    iget-boolean v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->isOffline:Z

    .line 236
    .line 237
    invoke-virtual {v14, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 244
    .line 245
    iget-wide v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->renewAfterInSecs:J

    .line 246
    .line 247
    invoke-virtual {v14, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 254
    .line 255
    iget-wide v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->creationTimeInMillis:J

    .line 256
    .line 257
    invoke-virtual {v14, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 258
    .line 259
    .line 260
    invoke-virtual {v14, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 264
    .line 265
    iget-wide v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->expiryTimeInMillis:J

    .line 266
    .line 267
    invoke-virtual {v14, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    iget-object v2, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 274
    .line 275
    iget-wide v2, v2, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->sourceReleasedTimeMillis:J

    .line 276
    .line 277
    invoke-virtual {v14, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    iget-object v0, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->previousLicenseKeyData:Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;

    .line 284
    .line 285
    iget-boolean v0, v0, Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;->usedForRendering:Z

    .line 286
    .line 287
    const/16 v2, 0x29

    .line 288
    .line 289
    invoke-static {v14, v0, v2}, LI8/a;->a(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 294
    .line 295
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 296
    .line 297
    .line 298
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    .line 303
    .line 304
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v0

    .line 311
    return-object v0
.end method
