.class public final Lcom/apple/android/music/storeapi/modelprivate/AppleHeaderName;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/modelprivate/AppleHeaderName$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/modelprivate/AppleHeaderName;",
        "",
        "<init>",
        "()V",
        "Companion",
        "StoreApi_musicRelease"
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
.field public static final AcceptEncoding:Ljava/lang/String; = "accept-encoding"

.field public static final AcceptLanguage:Ljava/lang/String; = "Accept-Language"

.field public static final Companion:Lcom/apple/android/music/storeapi/modelprivate/AppleHeaderName$Companion;

.field public static final ContentEncoding:Ljava/lang/String; = "content-encoding"

.field public static final ContentType:Ljava/lang/String; = "content-type"

.field public static final ContentTypeApplicationJson:Ljava/lang/String; = "application/json"

.field public static final ContentTypeForm:Ljava/lang/String; = "application/x-www-form-urlencoded"

.field public static final ContentTypeGzip:Ljava/lang/String; = "gzip"

.field public static final ContentTypePlainText:Ljava/lang/String; = "text/plain"

.field public static final ContentTypePlist:Ljava/lang/String; = "application/x-apple-plist"

.field public static final ContentTypeTextXml:Ljava/lang/String; = "text/xml"

.field public static final ContentTypeXml:Ljava/lang/String; = "application/xml"

.field public static final Cookie:Ljava/lang/String; = "Cookie"

.field public static final UserAgent:Ljava/lang/String; = "User-Agent"

.field public static final Vary:Ljava/lang/String; = "vary"

.field public static final XAppleAMD:Ljava/lang/String; = "X-Apple-AMD"

.field public static final XAppleAMDM:Ljava/lang/String; = "X-Apple-AMD-M"

.field public static final XAppleActionSignature:Ljava/lang/String; = "X-Apple-ActionSignature"

.field public static final XAppleAllowAuthTypes:Ljava/lang/String; = "X-Apple-Allow-Auth-Types"

.field public static final XAppleAmdAction:Ljava/lang/String; = "X-Apple-AMD-Action"

.field public static final XAppleAmdData:Ljava/lang/String; = "X-Apple-AMD-Data"

.field public static final XAppleAnisetteRetry:Ljava/lang/String; = "X-APPLE-ANISETTE-RETRY"

.field public static final XAppleFPDIAction:Ljava/lang/String; = "x-apple-fpdiaction"

.field public static final XAppleFPDIRetryCount:Ljava/lang/String; = "X-Apple-FPDIRetryCount"

.field public static final XAppleFPDISignature:Ljava/lang/String; = "X-Apple-FPDISignature"

.field public static final XAppleIMD:Ljava/lang/String; = "X-Apple-I-MD"

.field public static final XAppleIMDM:Ljava/lang/String; = "X-Apple-I-MD-M"

.field public static final XAppleMD:Ljava/lang/String; = "X-Apple-MD"

.field public static final XAppleMDM:Ljava/lang/String; = "X-Apple-MD-M"

.field public static final XAppleMaxAge:Ljava/lang/String; = "x-apple-max-age"

.field public static final XAppleMdAction:Ljava/lang/String; = "X-Apple-MD-Action"

.field public static final XAppleMdData:Ljava/lang/String; = "X-Apple-MD-Data"

.field public static final XAppleRequestStoreFront:Ljava/lang/String; = "X-Apple-Request-Store-Front"

.field public static final XAppleStoreFront:Ljava/lang/String; = "X-Apple-Store-Front"

.field public static final XDsid:Ljava/lang/String; = "X-Dsid"

.field public static final XRequestTimeStamp:Ljava/lang/String; = "X-Request-TimeStamp"

.field public static final XSetAppleStoreFront:Ljava/lang/String; = "X-Set-Apple-Store-Front"

.field public static final XToken:Ljava/lang/String; = "X-Token"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/modelprivate/AppleHeaderName$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/modelprivate/AppleHeaderName$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/modelprivate/AppleHeaderName;->Companion:Lcom/apple/android/music/storeapi/modelprivate/AppleHeaderName$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
