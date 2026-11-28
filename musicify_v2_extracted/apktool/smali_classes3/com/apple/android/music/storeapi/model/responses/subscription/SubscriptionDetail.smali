.class public final Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u00081\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0086\u0008\u0018\u0000 M2\u00020\u0001:\u0001MB\u00d5\u0001\u0012\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0008\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014\u0012\u0010\u0008\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014\u0012\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n\u0012\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014J\u0008\u00101\u001a\u0004\u0018\u00010\u0016J\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u0005J\u0006\u00104\u001a\u00020\u0005J\u0008\u00105\u001a\u0004\u0018\u00010\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003J\t\u00108\u001a\u00020\u0005H\u00c6\u0003J\t\u00109\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u0010<\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010@\u001a\u00020\u0010H\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014H\u00c6\u0003J\u0011\u0010D\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014H\u00c6\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0019H\u00c6\u0003J\u00d7\u0001\u0010G\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00052\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00052\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u00102\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0010\u0008\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00142\u0010\u0008\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00142\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\n2\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u00c6\u0001J\u0013\u0010H\u001a\u00020\u00052\u0008\u0010I\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010J\u001a\u00020KH\u00d6\u0001J\t\u0010L\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0004\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u001eR\u0013\u0010\u0008\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u001f\u0010\u001dR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008 \u0010!R\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\"\u0010\u001eR\u0013\u0010\u000c\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008#\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008$\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008%\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008&\u0010\'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008(\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008)\u0010\u001dR\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008*\u0010+R\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0014\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008,\u0010+R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008-\u0010!R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008.\u0010/\u00a8\u0006N"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
        "",
        "serviceType",
        "",
        "isAutoRenewEnabled",
        "",
        "isEligibleForTrialCancellation",
        "isInFreeTrialPeriod",
        "subscriptionId",
        "latestPlan",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;",
        "showFamilyName",
        "familyName",
        "publicationName",
        "expirationDate",
        "expirationTimestamp",
        "",
        "status",
        "dayBefore",
        "childSubscriptions",
        "",
        "renewalOptions",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;",
        "nextPlan",
        "channelInfo",
        "Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;",
        "<init>",
        "(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;)V",
        "getServiceType",
        "()Ljava/lang/String;",
        "()Z",
        "getSubscriptionId",
        "getLatestPlan",
        "()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;",
        "getShowFamilyName",
        "getFamilyName",
        "getPublicationName",
        "getExpirationDate",
        "getExpirationTimestamp",
        "()J",
        "getStatus",
        "getDayBefore",
        "getChildSubscriptions",
        "()Ljava/util/List;",
        "getRenewalOptions",
        "getNextPlan",
        "getChannelInfo",
        "()Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;",
        "getRenewalOptionsFiltered",
        "getCurrentRenewalOptions",
        "isServiceTypeMusic",
        "isServiceTypeBundle",
        "isServiceTypeAppleCare",
        "getExpirationDateValue",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "component10",
        "component11",
        "component12",
        "component13",
        "component14",
        "component15",
        "component16",
        "component17",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail$Companion;

.field public static final SERVICETYPE_APPLECARE:Ljava/lang/String; = "AppleCare"

.field public static final SERVICETYPE_BUNDLE:Ljava/lang/String; = "bundle"

.field public static final SERVICETYPE_MUSIC:Ljava/lang/String; = "music"

.field public static final SERVICETYPE_MUSIC_V3:Ljava/lang/String; = "AppleMusic"


# instance fields
.field private final channelInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

.field private final childSubscriptions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation
.end field

.field private final dayBefore:Ljava/lang/String;

.field private final expirationDate:Ljava/lang/String;

.field private final expirationTimestamp:J

.field private final familyName:Ljava/lang/String;

.field private final isAutoRenewEnabled:Z

.field private final isEligibleForTrialCancellation:Z

.field private final isInFreeTrialPeriod:Z

.field private final latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

.field private final nextPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

.field private final publicationName:Ljava/lang/String;

.field private final renewalOptions:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;",
            ">;"
        }
    .end annotation
.end field

.field private final serviceType:Ljava/lang/String;

.field private final showFamilyName:Z

.field private final status:Ljava/lang/String;

.field private final subscriptionId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->Companion:Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 21

    .line 1
    const v19, 0x1ffff

    const/16 v20, 0x0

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

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v20}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;-><init>(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "ZZZ",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;",
            ">;",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled:Z

    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation:Z

    .line 6
    iput-boolean p4, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod:Z

    .line 7
    iput-object p5, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->subscriptionId:Ljava/lang/String;

    .line 8
    iput-object p6, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 9
    iput-boolean p7, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->showFamilyName:Z

    .line 10
    iput-object p8, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->familyName:Ljava/lang/String;

    .line 11
    iput-object p9, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->publicationName:Ljava/lang/String;

    .line 12
    iput-object p10, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationDate:Ljava/lang/String;

    .line 13
    iput-wide p11, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationTimestamp:J

    .line 14
    iput-object p13, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->status:Ljava/lang/String;

    .line 15
    iput-object p14, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->dayBefore:Ljava/lang/String;

    .line 16
    iput-object p15, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->childSubscriptions:Ljava/util/List;

    move-object/from16 p1, p16

    .line 17
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    move-object/from16 p1, p17

    .line 18
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->nextPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    move-object/from16 p1, p18

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->channelInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;ILkotlin/jvm/internal/g;)V
    .locals 18

    move/from16 v0, p19

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v3, v0, 0x2

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    move v3, v4

    goto :goto_1

    :cond_1
    move/from16 v3, p2

    :goto_1
    and-int/lit8 v5, v0, 0x4

    if-eqz v5, :cond_2

    move v5, v4

    goto :goto_2

    :cond_2
    move/from16 v5, p3

    :goto_2
    and-int/lit8 v6, v0, 0x8

    if-eqz v6, :cond_3

    move v6, v4

    goto :goto_3

    :cond_3
    move/from16 v6, p4

    :goto_3
    and-int/lit8 v7, v0, 0x10

    if-eqz v7, :cond_4

    const/4 v7, 0x0

    goto :goto_4

    :cond_4
    move-object/from16 v7, p5

    :goto_4
    and-int/lit8 v8, v0, 0x20

    if-eqz v8, :cond_5

    const/4 v8, 0x0

    goto :goto_5

    :cond_5
    move-object/from16 v8, p6

    :goto_5
    and-int/lit8 v9, v0, 0x40

    if-eqz v9, :cond_6

    goto :goto_6

    :cond_6
    move/from16 v4, p7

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

    const-wide/16 v12, 0x0

    goto :goto_a

    :cond_a
    move-wide/from16 v12, p11

    :goto_a
    and-int/lit16 v14, v0, 0x800

    if-eqz v14, :cond_b

    const/4 v14, 0x0

    goto :goto_b

    :cond_b
    move-object/from16 v14, p13

    :goto_b
    and-int/lit16 v15, v0, 0x1000

    if-eqz v15, :cond_c

    const/4 v15, 0x0

    goto :goto_c

    :cond_c
    move-object/from16 v15, p14

    :goto_c
    and-int/lit16 v2, v0, 0x2000

    if-eqz v2, :cond_d

    const/4 v2, 0x0

    goto :goto_d

    :cond_d
    move-object/from16 v2, p15

    :goto_d
    move-object/from16 p1, v1

    and-int/lit16 v1, v0, 0x4000

    if-eqz v1, :cond_e

    const/4 v1, 0x0

    goto :goto_e

    :cond_e
    move-object/from16 v1, p16

    :goto_e
    const v16, 0x8000

    and-int v16, v0, v16

    if-eqz v16, :cond_f

    const/16 v16, 0x0

    goto :goto_f

    :cond_f
    move-object/from16 v16, p17

    :goto_f
    const/high16 v17, 0x10000

    and-int v0, v0, v17

    if-eqz v0, :cond_10

    const/16 p19, 0x0

    :goto_10
    move-object/from16 p2, p1

    move-object/from16 p17, v1

    move-object/from16 p16, v2

    move/from16 p3, v3

    move/from16 p8, v4

    move/from16 p4, v5

    move/from16 p5, v6

    move-object/from16 p6, v7

    move-object/from16 p7, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-wide/from16 p12, v12

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    move-object/from16 p18, v16

    move-object/from16 p1, p0

    goto :goto_11

    :cond_10
    move-object/from16 p19, p18

    goto :goto_10

    .line 20
    :goto_11
    invoke-direct/range {p1 .. p19}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;-><init>(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    move/from16 v1, p19

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-boolean v3, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled:Z

    goto :goto_1

    :cond_1
    move/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-boolean v4, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation:Z

    goto :goto_2

    :cond_2
    move/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-boolean v5, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod:Z

    goto :goto_3

    :cond_3
    move/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->subscriptionId:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-boolean v8, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->showFamilyName:Z

    goto :goto_6

    :cond_6
    move/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-object v9, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->familyName:Ljava/lang/String;

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-object v10, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->publicationName:Ljava/lang/String;

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-object v11, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationDate:Ljava/lang/String;

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    iget-wide v12, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationTimestamp:J

    goto :goto_a

    :cond_a
    move-wide/from16 v12, p11

    :goto_a
    and-int/lit16 v14, v1, 0x800

    if-eqz v14, :cond_b

    iget-object v14, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->status:Ljava/lang/String;

    goto :goto_b

    :cond_b
    move-object/from16 v14, p13

    :goto_b
    and-int/lit16 v15, v1, 0x1000

    if-eqz v15, :cond_c

    iget-object v15, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->dayBefore:Ljava/lang/String;

    goto :goto_c

    :cond_c
    move-object/from16 v15, p14

    :goto_c
    move-object/from16 p1, v2

    and-int/lit16 v2, v1, 0x2000

    if-eqz v2, :cond_d

    iget-object v2, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->childSubscriptions:Ljava/util/List;

    goto :goto_d

    :cond_d
    move-object/from16 v2, p15

    :goto_d
    move-object/from16 p2, v2

    and-int/lit16 v2, v1, 0x4000

    if-eqz v2, :cond_e

    iget-object v2, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    goto :goto_e

    :cond_e
    move-object/from16 v2, p16

    :goto_e
    const v16, 0x8000

    and-int v16, v1, v16

    if-eqz v16, :cond_f

    iget-object v1, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->nextPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    goto :goto_f

    :cond_f
    move-object/from16 v1, p17

    :goto_f
    const/high16 v16, 0x10000

    and-int v16, p19, v16

    if-eqz v16, :cond_10

    move-object/from16 p3, v1

    iget-object v1, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->channelInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    move-object/from16 p18, p3

    move-object/from16 p19, v1

    :goto_10
    move-object/from16 p16, p2

    move-object/from16 p17, v2

    move/from16 p3, v3

    move/from16 p4, v4

    move/from16 p5, v5

    move-object/from16 p6, v6

    move-object/from16 p7, v7

    move/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move-wide/from16 p12, v12

    move-object/from16 p14, v14

    move-object/from16 p15, v15

    move-object/from16 p2, p1

    move-object/from16 p1, v0

    goto :goto_11

    :cond_10
    move-object/from16 p19, p18

    move-object/from16 p18, v1

    goto :goto_10

    :goto_11
    invoke-virtual/range {p1 .. p19}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->copy(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;)Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component10()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component11()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationTimestamp:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component12()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component13()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->dayBefore:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component14()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->childSubscriptions:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component15()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component16()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->nextPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component17()Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->channelInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component4()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->subscriptionId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->showFamilyName:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component8()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->familyName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component9()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->publicationName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;)Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "ZZZ",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;",
            ">;",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;",
            ")",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v5, p5

    .line 12
    .line 13
    move-object/from16 v6, p6

    .line 14
    .line 15
    move/from16 v7, p7

    .line 16
    .line 17
    move-object/from16 v8, p8

    .line 18
    .line 19
    move-object/from16 v9, p9

    .line 20
    .line 21
    move-object/from16 v10, p10

    .line 22
    .line 23
    move-wide/from16 v11, p11

    .line 24
    .line 25
    move-object/from16 v13, p13

    .line 26
    .line 27
    move-object/from16 v14, p14

    .line 28
    .line 29
    move-object/from16 v15, p15

    .line 30
    .line 31
    move-object/from16 v16, p16

    .line 32
    .line 33
    move-object/from16 v17, p17

    .line 34
    .line 35
    move-object/from16 v18, p18

    .line 36
    .line 37
    invoke-direct/range {v0 .. v18}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;-><init>(Ljava/lang/String;ZZZLjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;)V

    .line 38
    .line 39
    .line 40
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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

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
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled:Z

    .line 25
    .line 26
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled:Z

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation:Z

    .line 32
    .line 33
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation:Z

    .line 34
    .line 35
    if-eq v1, v3, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod:Z

    .line 39
    .line 40
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod:Z

    .line 41
    .line 42
    if-eq v1, v3, :cond_5

    .line 43
    .line 44
    return v2

    .line 45
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->subscriptionId:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->subscriptionId:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-nez v1, :cond_6

    .line 54
    .line 55
    return v2

    .line 56
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 57
    .line 58
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 59
    .line 60
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-nez v1, :cond_7

    .line 65
    .line 66
    return v2

    .line 67
    :cond_7
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->showFamilyName:Z

    .line 68
    .line 69
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->showFamilyName:Z

    .line 70
    .line 71
    if-eq v1, v3, :cond_8

    .line 72
    .line 73
    return v2

    .line 74
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->familyName:Ljava/lang/String;

    .line 75
    .line 76
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->familyName:Ljava/lang/String;

    .line 77
    .line 78
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v1

    .line 82
    if-nez v1, :cond_9

    .line 83
    .line 84
    return v2

    .line 85
    :cond_9
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->publicationName:Ljava/lang/String;

    .line 86
    .line 87
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->publicationName:Ljava/lang/String;

    .line 88
    .line 89
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v1

    .line 93
    if-nez v1, :cond_a

    .line 94
    .line 95
    return v2

    .line 96
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationDate:Ljava/lang/String;

    .line 97
    .line 98
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationDate:Ljava/lang/String;

    .line 99
    .line 100
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-nez v1, :cond_b

    .line 105
    .line 106
    return v2

    .line 107
    :cond_b
    iget-wide v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationTimestamp:J

    .line 108
    .line 109
    iget-wide v5, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationTimestamp:J

    .line 110
    .line 111
    cmp-long v1, v3, v5

    .line 112
    .line 113
    if-eqz v1, :cond_c

    .line 114
    .line 115
    return v2

    .line 116
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->status:Ljava/lang/String;

    .line 117
    .line 118
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->status:Ljava/lang/String;

    .line 119
    .line 120
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v1

    .line 124
    if-nez v1, :cond_d

    .line 125
    .line 126
    return v2

    .line 127
    :cond_d
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->dayBefore:Ljava/lang/String;

    .line 128
    .line 129
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->dayBefore:Ljava/lang/String;

    .line 130
    .line 131
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    move-result v1

    .line 135
    if-nez v1, :cond_e

    .line 136
    .line 137
    return v2

    .line 138
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->childSubscriptions:Ljava/util/List;

    .line 139
    .line 140
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->childSubscriptions:Ljava/util/List;

    .line 141
    .line 142
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-nez v1, :cond_f

    .line 147
    .line 148
    return v2

    .line 149
    :cond_f
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 150
    .line 151
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 152
    .line 153
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    if-nez v1, :cond_10

    .line 158
    .line 159
    return v2

    .line 160
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->nextPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 161
    .line 162
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->nextPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 163
    .line 164
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v1

    .line 168
    if-nez v1, :cond_11

    .line 169
    .line 170
    return v2

    .line 171
    :cond_11
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->channelInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 172
    .line 173
    iget-object p1, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->channelInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 174
    .line 175
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result p0

    .line 179
    if-nez p0, :cond_12

    .line 180
    .line 181
    return v2

    .line 182
    :cond_12
    return v0
.end method

.method public final getChannelInfo()Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->channelInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getChildSubscriptions()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->childSubscriptions:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCurrentRenewalOptions()Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p0, :cond_2

    .line 5
    .line 6
    check-cast p0, Ljava/lang/Iterable;

    .line 7
    .line 8
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    move-object v2, v1

    .line 23
    check-cast v2, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;

    .line 24
    .line 25
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isSalableSelected()Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    move-object v0, v1

    .line 32
    :cond_1
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;

    .line 33
    .line 34
    :cond_2
    return-object v0
.end method

.method public final getDayBefore()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->dayBefore:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExpirationDate()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationDate:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExpirationDateValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationDate:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 6
    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->getExpirationDateFormattedInShortMonthDayYear()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0

    .line 16
    :cond_1
    return-object v0
.end method

.method public final getExpirationTimestamp()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationTimestamp:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getFamilyName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->familyName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLatestPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getNextPlan()Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->nextPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPublicationName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->publicationName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRenewalOptions()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRenewalOptionsFiltered()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isServiceTypeBundle()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 8
    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Iterable;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/subscription/RenewalOptions;->isSalableSelected()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_0

    .line 34
    .line 35
    invoke-static {v0}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_1
    const/4 p0, 0x0

    .line 41
    return-object p0

    .line 42
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 43
    .line 44
    return-object p0
.end method

.method public final getServiceType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShowFamilyName()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->showFamilyName:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getStatus()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->status:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSubscriptionId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->subscriptionId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    move v0, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    mul-int/2addr v0, v2

    .line 15
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled:Z

    .line 16
    .line 17
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation:Z

    .line 22
    .line 23
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod:Z

    .line 28
    .line 29
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->subscriptionId:Ljava/lang/String;

    .line 34
    .line 35
    if-nez v3, :cond_1

    .line 36
    .line 37
    move v3, v1

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    :goto_1
    add-int/2addr v0, v3

    .line 44
    mul-int/2addr v0, v2

    .line 45
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 46
    .line 47
    if-nez v3, :cond_2

    .line 48
    .line 49
    move v3, v1

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    :goto_2
    add-int/2addr v0, v3

    .line 56
    mul-int/2addr v0, v2

    .line 57
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->showFamilyName:Z

    .line 58
    .line 59
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->familyName:Ljava/lang/String;

    .line 64
    .line 65
    if-nez v3, :cond_3

    .line 66
    .line 67
    move v3, v1

    .line 68
    goto :goto_3

    .line 69
    :cond_3
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 70
    .line 71
    .line 72
    move-result v3

    .line 73
    :goto_3
    add-int/2addr v0, v3

    .line 74
    mul-int/2addr v0, v2

    .line 75
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->publicationName:Ljava/lang/String;

    .line 76
    .line 77
    if-nez v3, :cond_4

    .line 78
    .line 79
    move v3, v1

    .line 80
    goto :goto_4

    .line 81
    :cond_4
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    :goto_4
    add-int/2addr v0, v3

    .line 86
    mul-int/2addr v0, v2

    .line 87
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationDate:Ljava/lang/String;

    .line 88
    .line 89
    if-nez v3, :cond_5

    .line 90
    .line 91
    move v3, v1

    .line 92
    goto :goto_5

    .line 93
    :cond_5
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    :goto_5
    add-int/2addr v0, v3

    .line 98
    mul-int/2addr v0, v2

    .line 99
    iget-wide v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationTimestamp:J

    .line 100
    .line 101
    invoke-static {v0, v2, v3, v4}, LF9/h;->b(IIJ)I

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->status:Ljava/lang/String;

    .line 106
    .line 107
    if-nez v3, :cond_6

    .line 108
    .line 109
    move v3, v1

    .line 110
    goto :goto_6

    .line 111
    :cond_6
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    :goto_6
    add-int/2addr v0, v3

    .line 116
    mul-int/2addr v0, v2

    .line 117
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->dayBefore:Ljava/lang/String;

    .line 118
    .line 119
    if-nez v3, :cond_7

    .line 120
    .line 121
    move v3, v1

    .line 122
    goto :goto_7

    .line 123
    :cond_7
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 124
    .line 125
    .line 126
    move-result v3

    .line 127
    :goto_7
    add-int/2addr v0, v3

    .line 128
    mul-int/2addr v0, v2

    .line 129
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->childSubscriptions:Ljava/util/List;

    .line 130
    .line 131
    if-nez v3, :cond_8

    .line 132
    .line 133
    move v3, v1

    .line 134
    goto :goto_8

    .line 135
    :cond_8
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    :goto_8
    add-int/2addr v0, v3

    .line 140
    mul-int/2addr v0, v2

    .line 141
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 142
    .line 143
    if-nez v3, :cond_9

    .line 144
    .line 145
    move v3, v1

    .line 146
    goto :goto_9

    .line 147
    :cond_9
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 148
    .line 149
    .line 150
    move-result v3

    .line 151
    :goto_9
    add-int/2addr v0, v3

    .line 152
    mul-int/2addr v0, v2

    .line 153
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->nextPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 154
    .line 155
    if-nez v3, :cond_a

    .line 156
    .line 157
    move v3, v1

    .line 158
    goto :goto_a

    .line 159
    :cond_a
    invoke-virtual {v3}, Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;->hashCode()I

    .line 160
    .line 161
    .line 162
    move-result v3

    .line 163
    :goto_a
    add-int/2addr v0, v3

    .line 164
    mul-int/2addr v0, v2

    .line 165
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->channelInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 166
    .line 167
    if-nez p0, :cond_b

    .line 168
    .line 169
    goto :goto_b

    .line 170
    :cond_b
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;->hashCode()I

    .line 171
    .line 172
    .line 173
    move-result v1

    .line 174
    :goto_b
    add-int/2addr v0, v1

    .line 175
    return v0
.end method

.method public final isAutoRenewEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isEligibleForTrialCancellation()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isInFreeTrialPeriod()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isServiceTypeAppleCare()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, "AppleCare"

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final isServiceTypeBundle()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "bundle"

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "AppleOne"

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method public final isServiceTypeMusic()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "music"

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "AppleMusic"

    .line 14
    .line 15
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return p0

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 25
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->serviceType:Ljava/lang/String;

    .line 4
    .line 5
    iget-boolean v2, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isAutoRenewEnabled:Z

    .line 6
    .line 7
    iget-boolean v3, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isEligibleForTrialCancellation:Z

    .line 8
    .line 9
    iget-boolean v4, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->isInFreeTrialPeriod:Z

    .line 10
    .line 11
    iget-object v5, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->subscriptionId:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->latestPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 14
    .line 15
    iget-boolean v7, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->showFamilyName:Z

    .line 16
    .line 17
    iget-object v8, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->familyName:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->publicationName:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationDate:Ljava/lang/String;

    .line 22
    .line 23
    iget-wide v11, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->expirationTimestamp:J

    .line 24
    .line 25
    iget-object v13, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->status:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v14, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->dayBefore:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v15, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->childSubscriptions:Ljava/util/List;

    .line 30
    .line 31
    move-object/from16 v16, v15

    .line 32
    .line 33
    iget-object v15, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->renewalOptions:Ljava/util/List;

    .line 34
    .line 35
    move-object/from16 v17, v15

    .line 36
    .line 37
    iget-object v15, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->nextPlan:Lcom/apple/android/music/storeapi/model/responses/subscription/Plan;

    .line 38
    .line 39
    iget-object v0, v0, Lcom/apple/android/music/storeapi/model/responses/subscription/SubscriptionDetail;->channelInfo:Lcom/apple/android/music/storeapi/model/responses/subscription/ChannelInfo;

    .line 40
    .line 41
    move-object/from16 p0, v0

    .line 42
    .line 43
    new-instance v0, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    move-object/from16 v18, v15

    .line 46
    .line 47
    const-string v15, "SubscriptionDetail(serviceType="

    .line 48
    .line 49
    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v1, ", isAutoRenewEnabled="

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", isEligibleForTrialCancellation="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v1, ", isInFreeTrialPeriod="

    .line 72
    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v1, ", subscriptionId="

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v1, ", latestPlan="

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    const-string v1, ", showFamilyName="

    .line 96
    .line 97
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", familyName="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    const-string v1, ", publicationName="

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v1, ", expirationDate="

    .line 117
    .line 118
    const-string v2, ", expirationTimestamp="

    .line 119
    .line 120
    invoke-static {v0, v9, v1, v10, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v1, ", status="

    .line 127
    .line 128
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    const-string v1, ", dayBefore="

    .line 135
    .line 136
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    const-string v1, ", childSubscriptions="

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    move-object/from16 v1, v16

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string v1, ", renewalOptions="

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    move-object/from16 v1, v17

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 160
    .line 161
    .line 162
    const-string v1, ", nextPlan="

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 165
    .line 166
    .line 167
    move-object/from16 v1, v18

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    const-string v1, ", channelInfo="

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    move-object/from16 v1, p0

    .line 178
    .line 179
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 180
    .line 181
    .line 182
    const-string v1, ")"

    .line 183
    .line 184
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 185
    .line 186
    .line 187
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    return-object v0
.end method
