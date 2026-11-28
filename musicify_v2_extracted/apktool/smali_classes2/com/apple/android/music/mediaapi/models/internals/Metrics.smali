.class public final Lcom/apple/android/music/mediaapi/models/internals/Metrics;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/Metrics$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008A\u0008\u0007\u0018\u0000 j2\u00020\u0001:\u0002kjB\u00cb\u0002\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008 \u0010!B\u00a9\u0002\u0008\u0010\u0012\u0006\u0010\"\u001a\u00020\n\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010$\u001a\u0004\u0018\u00010#\u00a2\u0006\u0004\u0008 \u0010%J\'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)H\u0001\u00a2\u0006\u0004\u0008,\u0010-R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010/\u0012\u0004\u00082\u00103\u001a\u0004\u00080\u00101R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010/\u0012\u0004\u00085\u00103\u001a\u0004\u00084\u00101R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010/\u0012\u0004\u00087\u00103\u001a\u0004\u00086\u00101R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010/\u0012\u0004\u00089\u00103\u001a\u0004\u00088\u00101R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010/\u0012\u0004\u0008;\u00103\u001a\u0004\u0008:\u00101R\"\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\t\u0010<\u0012\u0004\u0008?\u00103\u001a\u0004\u0008=\u0010>R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010@\u001a\u0004\u0008A\u0010BR\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010/\u001a\u0004\u0008C\u00101R\"\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\r\u0010/\u0012\u0004\u0008E\u00103\u001a\u0004\u0008D\u00101R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010/\u0012\u0004\u0008G\u00103\u001a\u0004\u0008F\u00101R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010/\u0012\u0004\u0008I\u00103\u001a\u0004\u0008H\u00101R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010/\u0012\u0004\u0008K\u00103\u001a\u0004\u0008J\u00101R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010/\u0012\u0004\u0008M\u00103\u001a\u0004\u0008L\u00101R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010/\u0012\u0004\u0008O\u00103\u001a\u0004\u0008N\u00101R\"\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010/\u0012\u0004\u0008Q\u00103\u001a\u0004\u0008P\u00101R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0014\u0010/\u0012\u0004\u0008S\u00103\u001a\u0004\u0008R\u00101R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010/\u0012\u0004\u0008U\u00103\u001a\u0004\u0008T\u00101R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010/\u0012\u0004\u0008W\u00103\u001a\u0004\u0008V\u00101R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010/\u0012\u0004\u0008Y\u00103\u001a\u0004\u0008X\u00101R\"\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010/\u0012\u0004\u0008[\u00103\u001a\u0004\u0008Z\u00101R\"\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010/\u0012\u0004\u0008]\u00103\u001a\u0004\u0008\\\u00101R\"\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010/\u0012\u0004\u0008_\u00103\u001a\u0004\u0008^\u00101R\"\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u001b\u0010/\u0012\u0004\u0008a\u00103\u001a\u0004\u0008`\u00101R\"\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010/\u0012\u0004\u0008c\u00103\u001a\u0004\u0008b\u00101R\"\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010/\u0012\u0004\u0008e\u00103\u001a\u0004\u0008d\u00101R\"\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010/\u0012\u0004\u0008g\u00103\u001a\u0004\u0008f\u00101R\"\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010/\u0012\u0004\u0008i\u00103\u001a\u0004\u0008h\u00101\u00a8\u0006l"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/Metrics;",
        "",
        "",
        "recoAdditionalData",
        "platform",
        "recoEligible",
        "recoId",
        "recoAlgoId",
        "",
        "recoTimeStamp",
        "",
        "moduleType",
        "dataSetId",
        "targetId",
        "marketingItemId",
        "messageId",
        "offerDecisionId",
        "notificationId",
        "itemId",
        "eligibilityType",
        "placementType",
        "placement",
        "channelPartner",
        "idType",
        "locationId",
        "locationName",
        "offerType",
        "locationIdType",
        "name",
        "offerTrialPeriod",
        "id",
        "adamId",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getRecoAdditionalData",
        "()Ljava/lang/String;",
        "getRecoAdditionalData$annotations",
        "()V",
        "getPlatform",
        "getPlatform$annotations",
        "getRecoEligible",
        "getRecoEligible$annotations",
        "getRecoId",
        "getRecoId$annotations",
        "getRecoAlgoId",
        "getRecoAlgoId$annotations",
        "Ljava/lang/Long;",
        "getRecoTimeStamp",
        "()Ljava/lang/Long;",
        "getRecoTimeStamp$annotations",
        "Ljava/lang/Integer;",
        "getModuleType",
        "()Ljava/lang/Integer;",
        "getDataSetId",
        "getTargetId",
        "getTargetId$annotations",
        "getMarketingItemId",
        "getMarketingItemId$annotations",
        "getMessageId",
        "getMessageId$annotations",
        "getOfferDecisionId",
        "getOfferDecisionId$annotations",
        "getNotificationId",
        "getNotificationId$annotations",
        "getItemId",
        "getItemId$annotations",
        "getEligibilityType",
        "getEligibilityType$annotations",
        "getPlacementType",
        "getPlacementType$annotations",
        "getPlacement",
        "getPlacement$annotations",
        "getChannelPartner",
        "getChannelPartner$annotations",
        "getIdType",
        "getIdType$annotations",
        "getLocationId",
        "getLocationId$annotations",
        "getLocationName",
        "getLocationName$annotations",
        "getOfferType",
        "getOfferType$annotations",
        "getLocationIdType",
        "getLocationIdType$annotations",
        "getName",
        "getName$annotations",
        "getOfferTrialPeriod",
        "getOfferTrialPeriod$annotations",
        "getId",
        "getId$annotations",
        "getAdamId",
        "getAdamId$annotations",
        "Companion",
        "$serializer",
        "SV_MediaApi_release"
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
.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/Metrics$Companion;


# instance fields
.field private final adamId:Ljava/lang/String;

.field private final channelPartner:Ljava/lang/String;

.field private final dataSetId:Ljava/lang/String;

.field private final eligibilityType:Ljava/lang/String;

.field private final id:Ljava/lang/String;

.field private final idType:Ljava/lang/String;

.field private final itemId:Ljava/lang/String;

.field private final locationId:Ljava/lang/String;

.field private final locationIdType:Ljava/lang/String;

.field private final locationName:Ljava/lang/String;

.field private final marketingItemId:Ljava/lang/String;

.field private final messageId:Ljava/lang/String;

.field private final moduleType:Ljava/lang/Integer;

.field private final name:Ljava/lang/String;

.field private final notificationId:Ljava/lang/String;

.field private final offerDecisionId:Ljava/lang/String;

.field private final offerTrialPeriod:Ljava/lang/String;

.field private final offerType:Ljava/lang/String;

.field private final placement:Ljava/lang/String;

.field private final placementType:Ljava/lang/String;

.field private final platform:Ljava/lang/String;

.field private final recoAdditionalData:Ljava/lang/String;

.field private final recoAlgoId:Ljava/lang/String;

.field private final recoEligible:Ljava/lang/String;

.field private final recoId:Ljava/lang/String;

.field private final recoTimeStamp:Ljava/lang/Long;

.field private final targetId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Metrics$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Metrics$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Metrics$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 30

    .line 1
    const v28, 0x7ffffff

    const/16 v29, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v29}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAdditionalData:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAdditionalData:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->platform:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->platform:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoEligible:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoEligible:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoId:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoId:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAlgoId:Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAlgoId:Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoTimeStamp:Ljava/lang/Long;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoTimeStamp:Ljava/lang/Long;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->moduleType:Ljava/lang/Integer;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->moduleType:Ljava/lang/Integer;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->dataSetId:Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->dataSetId:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->targetId:Ljava/lang/String;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->targetId:Ljava/lang/String;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->marketingItemId:Ljava/lang/String;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->marketingItemId:Ljava/lang/String;

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->messageId:Ljava/lang/String;

    goto :goto_a

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->messageId:Ljava/lang/String;

    :goto_a
    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerDecisionId:Ljava/lang/String;

    goto :goto_b

    :cond_b
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerDecisionId:Ljava/lang/String;

    :goto_b
    and-int/lit16 p2, p1, 0x1000

    if-nez p2, :cond_c

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->notificationId:Ljava/lang/String;

    goto :goto_c

    :cond_c
    move-object/from16 p2, p14

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->notificationId:Ljava/lang/String;

    :goto_c
    and-int/lit16 p2, p1, 0x2000

    if-nez p2, :cond_d

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->itemId:Ljava/lang/String;

    goto :goto_d

    :cond_d
    move-object/from16 p2, p15

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->itemId:Ljava/lang/String;

    :goto_d
    and-int/lit16 p2, p1, 0x4000

    if-nez p2, :cond_e

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->eligibilityType:Ljava/lang/String;

    goto :goto_e

    :cond_e
    move-object/from16 p2, p16

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->eligibilityType:Ljava/lang/String;

    :goto_e
    const p2, 0x8000

    and-int/2addr p2, p1

    if-nez p2, :cond_f

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placementType:Ljava/lang/String;

    goto :goto_f

    :cond_f
    move-object/from16 p2, p17

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placementType:Ljava/lang/String;

    :goto_f
    const/high16 p2, 0x10000

    and-int/2addr p2, p1

    if-nez p2, :cond_10

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placement:Ljava/lang/String;

    goto :goto_10

    :cond_10
    move-object/from16 p2, p18

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placement:Ljava/lang/String;

    :goto_10
    const/high16 p2, 0x20000

    and-int/2addr p2, p1

    if-nez p2, :cond_11

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->channelPartner:Ljava/lang/String;

    goto :goto_11

    :cond_11
    move-object/from16 p2, p19

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->channelPartner:Ljava/lang/String;

    :goto_11
    const/high16 p2, 0x40000

    and-int/2addr p2, p1

    if-nez p2, :cond_12

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->idType:Ljava/lang/String;

    goto :goto_12

    :cond_12
    move-object/from16 p2, p20

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->idType:Ljava/lang/String;

    :goto_12
    const/high16 p2, 0x80000

    and-int/2addr p2, p1

    if-nez p2, :cond_13

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationId:Ljava/lang/String;

    goto :goto_13

    :cond_13
    move-object/from16 p2, p21

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationId:Ljava/lang/String;

    :goto_13
    const/high16 p2, 0x100000

    and-int/2addr p2, p1

    if-nez p2, :cond_14

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationName:Ljava/lang/String;

    goto :goto_14

    :cond_14
    move-object/from16 p2, p22

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationName:Ljava/lang/String;

    :goto_14
    const/high16 p2, 0x200000

    and-int/2addr p2, p1

    if-nez p2, :cond_15

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerType:Ljava/lang/String;

    goto :goto_15

    :cond_15
    move-object/from16 p2, p23

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerType:Ljava/lang/String;

    :goto_15
    const/high16 p2, 0x400000

    and-int/2addr p2, p1

    if-nez p2, :cond_16

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationIdType:Ljava/lang/String;

    goto :goto_16

    :cond_16
    move-object/from16 p2, p24

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationIdType:Ljava/lang/String;

    :goto_16
    const/high16 p2, 0x800000

    and-int/2addr p2, p1

    if-nez p2, :cond_17

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->name:Ljava/lang/String;

    goto :goto_17

    :cond_17
    move-object/from16 p2, p25

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->name:Ljava/lang/String;

    :goto_17
    const/high16 p2, 0x1000000

    and-int/2addr p2, p1

    if-nez p2, :cond_18

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerTrialPeriod:Ljava/lang/String;

    goto :goto_18

    :cond_18
    move-object/from16 p2, p26

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerTrialPeriod:Ljava/lang/String;

    :goto_18
    const/high16 p2, 0x2000000

    and-int/2addr p2, p1

    if-nez p2, :cond_19

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->id:Ljava/lang/String;

    goto :goto_19

    :cond_19
    move-object/from16 p2, p27

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->id:Ljava/lang/String;

    :goto_19
    const/high16 p2, 0x4000000

    and-int/2addr p1, p2

    if-nez p1, :cond_1a

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->adamId:Ljava/lang/String;

    return-void

    :cond_1a
    move-object/from16 p1, p28

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->adamId:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAdditionalData:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->platform:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoEligible:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoId:Ljava/lang/String;

    .line 8
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAlgoId:Ljava/lang/String;

    .line 9
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoTimeStamp:Ljava/lang/Long;

    .line 10
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->moduleType:Ljava/lang/Integer;

    .line 11
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->dataSetId:Ljava/lang/String;

    .line 12
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->targetId:Ljava/lang/String;

    .line 13
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->marketingItemId:Ljava/lang/String;

    .line 14
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->messageId:Ljava/lang/String;

    .line 15
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerDecisionId:Ljava/lang/String;

    .line 16
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->notificationId:Ljava/lang/String;

    .line 17
    iput-object p14, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->itemId:Ljava/lang/String;

    .line 18
    iput-object p15, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->eligibilityType:Ljava/lang/String;

    move-object/from16 p1, p16

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placementType:Ljava/lang/String;

    move-object/from16 p1, p17

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placement:Ljava/lang/String;

    move-object/from16 p1, p18

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->channelPartner:Ljava/lang/String;

    move-object/from16 p1, p19

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->idType:Ljava/lang/String;

    move-object/from16 p1, p20

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationId:Ljava/lang/String;

    move-object/from16 p1, p21

    .line 24
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationName:Ljava/lang/String;

    move-object/from16 p1, p22

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerType:Ljava/lang/String;

    move-object/from16 p1, p23

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationIdType:Ljava/lang/String;

    move-object/from16 p1, p24

    .line 27
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->name:Ljava/lang/String;

    move-object/from16 p1, p25

    .line 28
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerTrialPeriod:Ljava/lang/String;

    move-object/from16 p1, p26

    .line 29
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->id:Ljava/lang/String;

    move-object/from16 p1, p27

    .line 30
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->adamId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 28

    move/from16 v0, p28

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    if-eqz v3, :cond_1

    const/4 v3, 0x0

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v0, 0x4

    if-eqz v4, :cond_2

    const/4 v4, 0x0

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v0, 0x8

    if-eqz v5, :cond_3

    const/4 v5, 0x0

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v0, 0x10

    if-eqz v6, :cond_4

    const/4 v6, 0x0

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v0, 0x20

    if-eqz v7, :cond_5

    const/4 v7, 0x0

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v0, 0x40

    if-eqz v8, :cond_6

    const/4 v8, 0x0

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v0, 0x80

    if-eqz v9, :cond_7

    const/4 v9, 0x0

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v0, 0x100

    if-eqz v10, :cond_8

    const/4 v10, 0x0

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v0, 0x200

    if-eqz v11, :cond_9

    const/4 v11, 0x0

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v0, 0x400

    if-eqz v12, :cond_a

    const/4 v12, 0x0

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v0, 0x800

    if-eqz v13, :cond_b

    const/4 v13, 0x0

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v0, 0x1000

    if-eqz v14, :cond_c

    const/4 v14, 0x0

    goto :goto_c

    :cond_c
    move-object/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v0, 0x2000

    if-eqz v15, :cond_d

    const/4 v15, 0x0

    goto :goto_d

    :cond_d
    move-object/from16 v15, p14

    :goto_d
    and-int/lit16 v2, v0, 0x4000

    if-eqz v2, :cond_e

    const/4 v2, 0x0

    goto :goto_e

    :cond_e
    move-object/from16 v2, p15

    :goto_e
    const v16, 0x8000

    and-int v16, v0, v16

    if-eqz v16, :cond_f

    const/16 v16, 0x0

    goto :goto_f

    :cond_f
    move-object/from16 v16, p16

    :goto_f
    const/high16 v17, 0x10000

    and-int v17, v0, v17

    if-eqz v17, :cond_10

    const/16 v17, 0x0

    goto :goto_10

    :cond_10
    move-object/from16 v17, p17

    :goto_10
    const/high16 v18, 0x20000

    and-int v18, v0, v18

    if-eqz v18, :cond_11

    const/16 v18, 0x0

    goto :goto_11

    :cond_11
    move-object/from16 v18, p18

    :goto_11
    const/high16 v19, 0x40000

    and-int v19, v0, v19

    if-eqz v19, :cond_12

    const/16 v19, 0x0

    goto :goto_12

    :cond_12
    move-object/from16 v19, p19

    :goto_12
    const/high16 v20, 0x80000

    and-int v20, v0, v20

    if-eqz v20, :cond_13

    const/16 v20, 0x0

    goto :goto_13

    :cond_13
    move-object/from16 v20, p20

    :goto_13
    const/high16 v21, 0x100000

    and-int v21, v0, v21

    if-eqz v21, :cond_14

    const/16 v21, 0x0

    goto :goto_14

    :cond_14
    move-object/from16 v21, p21

    :goto_14
    const/high16 v22, 0x200000

    and-int v22, v0, v22

    if-eqz v22, :cond_15

    const/16 v22, 0x0

    goto :goto_15

    :cond_15
    move-object/from16 v22, p22

    :goto_15
    const/high16 v23, 0x400000

    and-int v23, v0, v23

    if-eqz v23, :cond_16

    const/16 v23, 0x0

    goto :goto_16

    :cond_16
    move-object/from16 v23, p23

    :goto_16
    const/high16 v24, 0x800000

    and-int v24, v0, v24

    if-eqz v24, :cond_17

    const/16 v24, 0x0

    goto :goto_17

    :cond_17
    move-object/from16 v24, p24

    :goto_17
    const/high16 v25, 0x1000000

    and-int v25, v0, v25

    if-eqz v25, :cond_18

    const/16 v25, 0x0

    goto :goto_18

    :cond_18
    move-object/from16 v25, p25

    :goto_18
    const/high16 v26, 0x2000000

    and-int v26, v0, v26

    if-eqz v26, :cond_19

    const/16 v26, 0x0

    goto :goto_19

    :cond_19
    move-object/from16 v26, p26

    :goto_19
    const/high16 v27, 0x4000000

    and-int v0, v0, v27

    if-eqz v0, :cond_1a

    const/16 p28, 0x0

    :goto_1a
    move-object/from16 p1, p0

    move-object/from16 p2, v1

    move-object/from16 p16, v2

    move-object/from16 p3, v3

    move-object/from16 p4, v4

    move-object/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-object/from16 p12, v12

    move-object/from16 p13, v13

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    move-object/from16 p17, v16

    move-object/from16 p18, v17

    move-object/from16 p19, v18

    move-object/from16 p20, v19

    move-object/from16 p21, v20

    move-object/from16 p22, v21

    move-object/from16 p23, v22

    move-object/from16 p24, v23

    move-object/from16 p25, v24

    move-object/from16 p26, v25

    move-object/from16 p27, v26

    goto :goto_1b

    :cond_1a
    move-object/from16 p28, p27

    goto :goto_1a

    .line 31
    :goto_1b
    invoke-direct/range {p1 .. p28}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic getAdamId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getChannelPartner$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getEligibilityType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getIdType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getItemId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getLocationId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getLocationIdType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getLocationName$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMarketingItemId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMessageId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getName$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getNotificationId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getOfferDecisionId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getOfferTrialPeriod$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getOfferType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getPlacement$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getPlacementType$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getPlatform$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getRecoAdditionalData$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getRecoAlgoId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getRecoEligible$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getRecoId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getRecoTimeStamp$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getTargetId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Metrics;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAdditionalData:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAdditionalData:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->platform:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->platform:Ljava/lang/String;

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoEligible:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoEligible:Ljava/lang/String;

    .line 53
    .line 54
    const/4 v2, 0x2

    .line 55
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    goto :goto_3

    .line 65
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoId:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v0, :cond_7

    .line 68
    .line 69
    :goto_3
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoId:Ljava/lang/String;

    .line 72
    .line 73
    const/4 v2, 0x3

    .line 74
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_8

    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAlgoId:Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v0, :cond_9

    .line 87
    .line 88
    :goto_4
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAlgoId:Ljava/lang/String;

    .line 91
    .line 92
    const/4 v2, 0x4

    .line 93
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_a

    .line 101
    .line 102
    goto :goto_5

    .line 103
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoTimeStamp:Ljava/lang/Long;

    .line 104
    .line 105
    if-eqz v0, :cond_b

    .line 106
    .line 107
    :goto_5
    sget-object v0, Lfk/S;->a:Lfk/S;

    .line 108
    .line 109
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoTimeStamp:Ljava/lang/Long;

    .line 110
    .line 111
    const/4 v2, 0x5

    .line 112
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-eqz v0, :cond_c

    .line 120
    .line 121
    goto :goto_6

    .line 122
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->moduleType:Ljava/lang/Integer;

    .line 123
    .line 124
    if-eqz v0, :cond_d

    .line 125
    .line 126
    :goto_6
    sget-object v0, Lfk/J;->a:Lfk/J;

    .line 127
    .line 128
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->moduleType:Ljava/lang/Integer;

    .line 129
    .line 130
    const/4 v2, 0x6

    .line 131
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 132
    .line 133
    .line 134
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_e

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->dataSetId:Ljava/lang/String;

    .line 142
    .line 143
    if-eqz v0, :cond_f

    .line 144
    .line 145
    :goto_7
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 146
    .line 147
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->dataSetId:Ljava/lang/String;

    .line 148
    .line 149
    const/4 v2, 0x7

    .line 150
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 154
    .line 155
    .line 156
    move-result v0

    .line 157
    if-eqz v0, :cond_10

    .line 158
    .line 159
    goto :goto_8

    .line 160
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->targetId:Ljava/lang/String;

    .line 161
    .line 162
    if-eqz v0, :cond_11

    .line 163
    .line 164
    :goto_8
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->targetId:Ljava/lang/String;

    .line 167
    .line 168
    const/16 v2, 0x8

    .line 169
    .line 170
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_12

    .line 178
    .line 179
    goto :goto_9

    .line 180
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->marketingItemId:Ljava/lang/String;

    .line 181
    .line 182
    if-eqz v0, :cond_13

    .line 183
    .line 184
    :goto_9
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 185
    .line 186
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->marketingItemId:Ljava/lang/String;

    .line 187
    .line 188
    const/16 v2, 0x9

    .line 189
    .line 190
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-eqz v0, :cond_14

    .line 198
    .line 199
    goto :goto_a

    .line 200
    :cond_14
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->messageId:Ljava/lang/String;

    .line 201
    .line 202
    if-eqz v0, :cond_15

    .line 203
    .line 204
    :goto_a
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 205
    .line 206
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->messageId:Ljava/lang/String;

    .line 207
    .line 208
    const/16 v2, 0xa

    .line 209
    .line 210
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :cond_15
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_16

    .line 218
    .line 219
    goto :goto_b

    .line 220
    :cond_16
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerDecisionId:Ljava/lang/String;

    .line 221
    .line 222
    if-eqz v0, :cond_17

    .line 223
    .line 224
    :goto_b
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 225
    .line 226
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerDecisionId:Ljava/lang/String;

    .line 227
    .line 228
    const/16 v2, 0xb

    .line 229
    .line 230
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    :cond_17
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 234
    .line 235
    .line 236
    move-result v0

    .line 237
    if-eqz v0, :cond_18

    .line 238
    .line 239
    goto :goto_c

    .line 240
    :cond_18
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->notificationId:Ljava/lang/String;

    .line 241
    .line 242
    if-eqz v0, :cond_19

    .line 243
    .line 244
    :goto_c
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 245
    .line 246
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->notificationId:Ljava/lang/String;

    .line 247
    .line 248
    const/16 v2, 0xc

    .line 249
    .line 250
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 251
    .line 252
    .line 253
    :cond_19
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 254
    .line 255
    .line 256
    move-result v0

    .line 257
    if-eqz v0, :cond_1a

    .line 258
    .line 259
    goto :goto_d

    .line 260
    :cond_1a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->itemId:Ljava/lang/String;

    .line 261
    .line 262
    if-eqz v0, :cond_1b

    .line 263
    .line 264
    :goto_d
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 265
    .line 266
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->itemId:Ljava/lang/String;

    .line 267
    .line 268
    const/16 v2, 0xd

    .line 269
    .line 270
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 271
    .line 272
    .line 273
    :cond_1b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-eqz v0, :cond_1c

    .line 278
    .line 279
    goto :goto_e

    .line 280
    :cond_1c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->eligibilityType:Ljava/lang/String;

    .line 281
    .line 282
    if-eqz v0, :cond_1d

    .line 283
    .line 284
    :goto_e
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 285
    .line 286
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->eligibilityType:Ljava/lang/String;

    .line 287
    .line 288
    const/16 v2, 0xe

    .line 289
    .line 290
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 291
    .line 292
    .line 293
    :cond_1d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 294
    .line 295
    .line 296
    move-result v0

    .line 297
    if-eqz v0, :cond_1e

    .line 298
    .line 299
    goto :goto_f

    .line 300
    :cond_1e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placementType:Ljava/lang/String;

    .line 301
    .line 302
    if-eqz v0, :cond_1f

    .line 303
    .line 304
    :goto_f
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 305
    .line 306
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placementType:Ljava/lang/String;

    .line 307
    .line 308
    const/16 v2, 0xf

    .line 309
    .line 310
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 311
    .line 312
    .line 313
    :cond_1f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 314
    .line 315
    .line 316
    move-result v0

    .line 317
    if-eqz v0, :cond_20

    .line 318
    .line 319
    goto :goto_10

    .line 320
    :cond_20
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placement:Ljava/lang/String;

    .line 321
    .line 322
    if-eqz v0, :cond_21

    .line 323
    .line 324
    :goto_10
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 325
    .line 326
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placement:Ljava/lang/String;

    .line 327
    .line 328
    const/16 v2, 0x10

    .line 329
    .line 330
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 331
    .line 332
    .line 333
    :cond_21
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 334
    .line 335
    .line 336
    move-result v0

    .line 337
    if-eqz v0, :cond_22

    .line 338
    .line 339
    goto :goto_11

    .line 340
    :cond_22
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->channelPartner:Ljava/lang/String;

    .line 341
    .line 342
    if-eqz v0, :cond_23

    .line 343
    .line 344
    :goto_11
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 345
    .line 346
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->channelPartner:Ljava/lang/String;

    .line 347
    .line 348
    const/16 v2, 0x11

    .line 349
    .line 350
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    :cond_23
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    if-eqz v0, :cond_24

    .line 358
    .line 359
    goto :goto_12

    .line 360
    :cond_24
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->idType:Ljava/lang/String;

    .line 361
    .line 362
    if-eqz v0, :cond_25

    .line 363
    .line 364
    :goto_12
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 365
    .line 366
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->idType:Ljava/lang/String;

    .line 367
    .line 368
    const/16 v2, 0x12

    .line 369
    .line 370
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 371
    .line 372
    .line 373
    :cond_25
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 374
    .line 375
    .line 376
    move-result v0

    .line 377
    if-eqz v0, :cond_26

    .line 378
    .line 379
    goto :goto_13

    .line 380
    :cond_26
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationId:Ljava/lang/String;

    .line 381
    .line 382
    if-eqz v0, :cond_27

    .line 383
    .line 384
    :goto_13
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 385
    .line 386
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationId:Ljava/lang/String;

    .line 387
    .line 388
    const/16 v2, 0x13

    .line 389
    .line 390
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    :cond_27
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    if-eqz v0, :cond_28

    .line 398
    .line 399
    goto :goto_14

    .line 400
    :cond_28
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationName:Ljava/lang/String;

    .line 401
    .line 402
    if-eqz v0, :cond_29

    .line 403
    .line 404
    :goto_14
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 405
    .line 406
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationName:Ljava/lang/String;

    .line 407
    .line 408
    const/16 v2, 0x14

    .line 409
    .line 410
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 411
    .line 412
    .line 413
    :cond_29
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 414
    .line 415
    .line 416
    move-result v0

    .line 417
    if-eqz v0, :cond_2a

    .line 418
    .line 419
    goto :goto_15

    .line 420
    :cond_2a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerType:Ljava/lang/String;

    .line 421
    .line 422
    if-eqz v0, :cond_2b

    .line 423
    .line 424
    :goto_15
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 425
    .line 426
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerType:Ljava/lang/String;

    .line 427
    .line 428
    const/16 v2, 0x15

    .line 429
    .line 430
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 431
    .line 432
    .line 433
    :cond_2b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 434
    .line 435
    .line 436
    move-result v0

    .line 437
    if-eqz v0, :cond_2c

    .line 438
    .line 439
    goto :goto_16

    .line 440
    :cond_2c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationIdType:Ljava/lang/String;

    .line 441
    .line 442
    if-eqz v0, :cond_2d

    .line 443
    .line 444
    :goto_16
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 445
    .line 446
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationIdType:Ljava/lang/String;

    .line 447
    .line 448
    const/16 v2, 0x16

    .line 449
    .line 450
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    :cond_2d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 454
    .line 455
    .line 456
    move-result v0

    .line 457
    if-eqz v0, :cond_2e

    .line 458
    .line 459
    goto :goto_17

    .line 460
    :cond_2e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->name:Ljava/lang/String;

    .line 461
    .line 462
    if-eqz v0, :cond_2f

    .line 463
    .line 464
    :goto_17
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 465
    .line 466
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->name:Ljava/lang/String;

    .line 467
    .line 468
    const/16 v2, 0x17

    .line 469
    .line 470
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    :cond_2f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 474
    .line 475
    .line 476
    move-result v0

    .line 477
    if-eqz v0, :cond_30

    .line 478
    .line 479
    goto :goto_18

    .line 480
    :cond_30
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerTrialPeriod:Ljava/lang/String;

    .line 481
    .line 482
    if-eqz v0, :cond_31

    .line 483
    .line 484
    :goto_18
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 485
    .line 486
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerTrialPeriod:Ljava/lang/String;

    .line 487
    .line 488
    const/16 v2, 0x18

    .line 489
    .line 490
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 491
    .line 492
    .line 493
    :cond_31
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    if-eqz v0, :cond_32

    .line 498
    .line 499
    goto :goto_19

    .line 500
    :cond_32
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->id:Ljava/lang/String;

    .line 501
    .line 502
    if-eqz v0, :cond_33

    .line 503
    .line 504
    :goto_19
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 505
    .line 506
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->id:Ljava/lang/String;

    .line 507
    .line 508
    const/16 v2, 0x19

    .line 509
    .line 510
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 511
    .line 512
    .line 513
    :cond_33
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 514
    .line 515
    .line 516
    move-result v0

    .line 517
    if-eqz v0, :cond_34

    .line 518
    .line 519
    goto :goto_1a

    .line 520
    :cond_34
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->adamId:Ljava/lang/String;

    .line 521
    .line 522
    if-eqz v0, :cond_35

    .line 523
    .line 524
    :goto_1a
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 525
    .line 526
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->adamId:Ljava/lang/String;

    .line 527
    .line 528
    const/16 v1, 0x1a

    .line 529
    .line 530
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 531
    .line 532
    .line 533
    :cond_35
    return-void
.end method


# virtual methods
.method public final getAdamId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->adamId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getChannelPartner()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->channelPartner:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDataSetId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->dataSetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEligibilityType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->eligibilityType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIdType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->idType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->itemId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLocationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLocationIdType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationIdType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLocationName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->locationName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMarketingItemId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->marketingItemId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMessageId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->messageId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getModuleType()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->moduleType:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->name:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNotificationId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->notificationId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOfferDecisionId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerDecisionId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOfferTrialPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerTrialPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOfferType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->offerType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlacement()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placement:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlacementType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->placementType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPlatform()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->platform:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecoAdditionalData()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAdditionalData:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecoAlgoId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoAlgoId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecoEligible()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoEligible:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecoId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRecoTimeStamp()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->recoTimeStamp:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTargetId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->targetId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
