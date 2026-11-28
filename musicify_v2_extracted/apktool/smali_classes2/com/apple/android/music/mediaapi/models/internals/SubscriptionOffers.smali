.class public final Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008(\u0008\u0087\u0008\u0018\u0000 _2\u00020\u0001:\u0002_`B\u00a5\u0001\u0012\u0010\u0008\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0014\u0010\u0015B\u008f\u0001\u0008\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0010\u0010\u0004\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\u0008\u0014\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008 \u0010\u001eJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008!\u0010\u001eJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010\u001eJ\u0012\u0010#\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0004\u0008#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008%\u0010\u001eJ\u0010\u0010&\u001a\u00020\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008&\u0010\'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010\u001eJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010\u001eJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008*\u0010\u001eJ\u0010\u0010+\u001a\u00020\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008+\u0010\'J\u00ae\u0001\u0010,\u001a\u00020\u00002\u0010\u0008\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u000eH\u00c6\u0001\u00a2\u0006\u0004\u0008,\u0010-J\u0010\u0010.\u001a\u00020\u0005H\u00d6\u0001\u00a2\u0006\u0004\u0008.\u0010\u001eJ\u0010\u0010/\u001a\u00020\u0016H\u00d6\u0001\u00a2\u0006\u0004\u0008/\u00100J\u001a\u00102\u001a\u00020\u000e2\u0008\u00101\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u00082\u00103J\'\u0010<\u001a\u0002092\u0006\u00104\u001a\u00020\u00002\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0001\u00a2\u0006\u0004\u0008:\u0010;R*\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0004\u0010=\u001a\u0004\u0008>\u0010\u001c\"\u0004\u0008?\u0010@R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010A\u001a\u0004\u0008B\u0010\u001e\"\u0004\u0008C\u0010DR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010A\u001a\u0004\u0008E\u0010\u001e\"\u0004\u0008F\u0010DR$\u0010\u0008\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010A\u001a\u0004\u0008G\u0010\u001e\"\u0004\u0008H\u0010DR$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010A\u001a\u0004\u0008I\u0010\u001e\"\u0004\u0008J\u0010DR$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010A\u001a\u0004\u0008K\u0010\u001e\"\u0004\u0008L\u0010DR*\u0010\u000c\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u000c\u0010M\u0012\u0004\u0008Q\u0010R\u001a\u0004\u0008N\u0010$\"\u0004\u0008O\u0010PR$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010A\u001a\u0004\u0008S\u0010\u001e\"\u0004\u0008T\u0010DR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010U\u001a\u0004\u0008\u000f\u0010\'\"\u0004\u0008V\u0010WR$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010A\u001a\u0004\u0008X\u0010\u001e\"\u0004\u0008Y\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010A\u001a\u0004\u0008Z\u0010\u001e\"\u0004\u0008[\u0010DR$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010A\u001a\u0004\u0008\\\u0010\u001e\"\u0004\u0008]\u0010DR \u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010U\u0012\u0004\u0008^\u0010R\u001a\u0004\u0008\u0013\u0010\'\u00a8\u0006a"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
        "",
        "",
        "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
        "offers",
        "",
        "detailText",
        "buttonText",
        "promoText",
        "freeTrialPeriodUnit",
        "freeTrialPeriod",
        "Lcom/apple/android/music/commerce/model/UserInfo;",
        "userInfo",
        "studentPriceForDisplay",
        "",
        "isStudentOfferIsYearly",
        "studentVerificationUrl",
        "eligibleOffer",
        "formattedPriceDiff",
        "isEligibleForFreeTrial",
        "<init>",
        "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V",
        "component1",
        "()Ljava/util/List;",
        "component2",
        "()Ljava/lang/String;",
        "component3",
        "component4",
        "component5",
        "component6",
        "component7",
        "()Lcom/apple/android/music/commerce/model/UserInfo;",
        "component8",
        "component9",
        "()Z",
        "component10",
        "component11",
        "component12",
        "component13",
        "copy",
        "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;",
        "toString",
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
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/util/List;",
        "getOffers",
        "setOffers",
        "(Ljava/util/List;)V",
        "Ljava/lang/String;",
        "getDetailText",
        "setDetailText",
        "(Ljava/lang/String;)V",
        "getButtonText",
        "setButtonText",
        "getPromoText",
        "setPromoText",
        "getFreeTrialPeriodUnit",
        "setFreeTrialPeriodUnit",
        "getFreeTrialPeriod",
        "setFreeTrialPeriod",
        "Lcom/apple/android/music/commerce/model/UserInfo;",
        "getUserInfo",
        "setUserInfo",
        "(Lcom/apple/android/music/commerce/model/UserInfo;)V",
        "getUserInfo$annotations",
        "()V",
        "getStudentPriceForDisplay",
        "setStudentPriceForDisplay",
        "Z",
        "setStudentOfferIsYearly",
        "(Z)V",
        "getStudentVerificationUrl",
        "setStudentVerificationUrl",
        "getEligibleOffer",
        "setEligibleOffer",
        "getFormattedPriceDiff",
        "setFormattedPriceDiff",
        "isEligibleForFreeTrial$annotations",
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
.field private static final $childSerializers:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;

.field private static final json:Lgk/c;


# instance fields
.field private buttonText:Ljava/lang/String;

.field private detailText:Ljava/lang/String;

.field private eligibleOffer:Ljava/lang/String;

.field private formattedPriceDiff:Ljava/lang/String;

.field private freeTrialPeriod:Ljava/lang/String;

.field private freeTrialPeriodUnit:Ljava/lang/String;

.field private final isEligibleForFreeTrial:Z

.field private isStudentOfferIsYearly:Z

.field private offers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
            ">;"
        }
    .end annotation
.end field

.field private promoText:Ljava/lang/String;

.field private studentPriceForDisplay:Ljava/lang/String;

.field private studentVerificationUrl:Ljava/lang/String;

.field private userInfo:Lcom/apple/android/music/commerce/model/UserInfo;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->Companion:Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/e;

    .line 10
    .line 11
    sget-object v2, Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;

    .line 12
    .line 13
    invoke-static {v2}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-direct {v0, v2}, Lfk/e;-><init>(Lbk/c;)V

    .line 18
    .line 19
    .line 20
    const/16 v2, 0xb

    .line 21
    .line 22
    new-array v2, v2, [Lbk/c;

    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    aput-object v0, v2, v3

    .line 26
    .line 27
    const/4 v0, 0x1

    .line 28
    aput-object v1, v2, v0

    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    aput-object v1, v2, v0

    .line 32
    .line 33
    const/4 v0, 0x3

    .line 34
    aput-object v1, v2, v0

    .line 35
    .line 36
    const/4 v0, 0x4

    .line 37
    aput-object v1, v2, v0

    .line 38
    .line 39
    const/4 v0, 0x5

    .line 40
    aput-object v1, v2, v0

    .line 41
    .line 42
    const/4 v0, 0x6

    .line 43
    aput-object v1, v2, v0

    .line 44
    .line 45
    const/4 v0, 0x7

    .line 46
    aput-object v1, v2, v0

    .line 47
    .line 48
    const/16 v0, 0x8

    .line 49
    .line 50
    aput-object v1, v2, v0

    .line 51
    .line 52
    const/16 v0, 0x9

    .line 53
    .line 54
    aput-object v1, v2, v0

    .line 55
    .line 56
    const/16 v0, 0xa

    .line 57
    .line 58
    aput-object v1, v2, v0

    .line 59
    .line 60
    sput-object v2, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->$childSerializers:[Lbk/c;

    .line 61
    .line 62
    new-instance v1, LBc/b;

    .line 63
    .line 64
    invoke-direct {v1, v0}, LBc/b;-><init>(I)V

    .line 65
    .line 66
    .line 67
    invoke-static {v1}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->json:Lgk/c;

    .line 72
    .line 73
    return-void
.end method

.method public constructor <init>()V
    .locals 16

    .line 1
    const/16 v14, 0x1fff

    const/4 v15, 0x0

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

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v15}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;-><init>(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p13, p1, 0x1

    if-nez p13, :cond_0

    .line 3
    sget-object p2, Lbi/x;->a:Lbi/x;

    .line 4
    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    and-int/lit8 p2, p1, 0x2

    const/4 p13, 0x0

    if-nez p2, :cond_1

    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    goto :goto_0

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    goto :goto_1

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    goto :goto_2

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    goto :goto_3

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    goto :goto_4

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    :goto_4
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    goto :goto_5

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    :goto_5
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    const/4 p2, 0x0

    iput-boolean p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    goto :goto_6

    :cond_7
    iput-boolean p9, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    :goto_6
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    goto :goto_7

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    goto :goto_8

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    :goto_8
    and-int/lit16 p1, p1, 0x400

    if-nez p1, :cond_a

    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    goto :goto_9

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    :goto_9
    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial:Z

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/commerce/model/UserInfo;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    const-string v0, "offers"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 7
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 9
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 10
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 11
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 12
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

    .line 13
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 14
    iput-boolean p9, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 15
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 16
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 17
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 18
    iput-boolean p13, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILkotlin/jvm/internal/g;)V
    .locals 13

    move/from16 v0, p14

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 19
    sget-object p1, Lbi/x;->a:Lbi/x;

    :cond_0
    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    move-object v1, v2

    goto :goto_0

    :cond_1
    move-object v1, p2

    :goto_0
    and-int/lit8 v3, v0, 0x4

    if-eqz v3, :cond_2

    move-object v3, v2

    goto :goto_1

    :cond_2
    move-object/from16 v3, p3

    :goto_1
    and-int/lit8 v4, v0, 0x8

    if-eqz v4, :cond_3

    move-object v4, v2

    goto :goto_2

    :cond_3
    move-object/from16 v4, p4

    :goto_2
    and-int/lit8 v5, v0, 0x10

    if-eqz v5, :cond_4

    move-object v5, v2

    goto :goto_3

    :cond_4
    move-object/from16 v5, p5

    :goto_3
    and-int/lit8 v6, v0, 0x20

    if-eqz v6, :cond_5

    move-object v6, v2

    goto :goto_4

    :cond_5
    move-object/from16 v6, p6

    :goto_4
    and-int/lit8 v7, v0, 0x40

    if-eqz v7, :cond_6

    move-object v7, v2

    goto :goto_5

    :cond_6
    move-object/from16 v7, p7

    :goto_5
    and-int/lit16 v8, v0, 0x80

    if-eqz v8, :cond_7

    move-object v8, v2

    goto :goto_6

    :cond_7
    move-object/from16 v8, p8

    :goto_6
    and-int/lit16 v9, v0, 0x100

    if-eqz v9, :cond_8

    const/4 v9, 0x0

    goto :goto_7

    :cond_8
    move/from16 v9, p9

    :goto_7
    and-int/lit16 v10, v0, 0x200

    if-eqz v10, :cond_9

    move-object v10, v2

    goto :goto_8

    :cond_9
    move-object/from16 v10, p10

    :goto_8
    and-int/lit16 v11, v0, 0x400

    if-eqz v11, :cond_a

    move-object v11, v2

    goto :goto_9

    :cond_a
    move-object/from16 v11, p11

    :goto_9
    and-int/lit16 v12, v0, 0x800

    if-eqz v12, :cond_b

    goto :goto_a

    :cond_b
    move-object/from16 v2, p12

    :goto_a
    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_d

    if-eqz v7, :cond_c

    .line 20
    invoke-virtual {v7}, Lcom/apple/android/music/commerce/model/UserInfo;->isEligibleForFreeTrial()Z

    move-result v0

    goto :goto_b

    :cond_c
    const/4 v0, 0x1

    :goto_b
    move/from16 p15, v0

    :goto_c
    move-object p2, p0

    move-object/from16 p3, p1

    move-object/from16 p4, v1

    move-object/from16 p14, v2

    move-object/from16 p5, v3

    move-object/from16 p6, v4

    move-object/from16 p7, v5

    move-object/from16 p8, v6

    move-object/from16 p9, v7

    move-object/from16 p10, v8

    move/from16 p11, v9

    move-object/from16 p12, v10

    move-object/from16 p13, v11

    goto :goto_d

    :cond_d
    move/from16 p15, p13

    goto :goto_c

    .line 21
    :goto_d
    invoke-direct/range {p2 .. p15}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;-><init>(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public static synthetic a(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->json$lambda$0(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$getJson$cp()Lgk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->json:Lgk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;
    .locals 12

    .line 1
    move/from16 v0, p14

    .line 2
    .line 3
    and-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 8
    .line 9
    :cond_0
    and-int/lit8 v1, v0, 0x2

    .line 10
    .line 11
    if-eqz v1, :cond_1

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move-object v1, p2

    .line 17
    :goto_0
    and-int/lit8 v2, v0, 0x4

    .line 18
    .line 19
    if-eqz v2, :cond_2

    .line 20
    .line 21
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    move-object v2, p3

    .line 25
    :goto_1
    and-int/lit8 v3, v0, 0x8

    .line 26
    .line 27
    if-eqz v3, :cond_3

    .line 28
    .line 29
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_3
    move-object/from16 v3, p4

    .line 33
    .line 34
    :goto_2
    and-int/lit8 v4, v0, 0x10

    .line 35
    .line 36
    if-eqz v4, :cond_4

    .line 37
    .line 38
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 39
    .line 40
    goto :goto_3

    .line 41
    :cond_4
    move-object/from16 v4, p5

    .line 42
    .line 43
    :goto_3
    and-int/lit8 v5, v0, 0x20

    .line 44
    .line 45
    if-eqz v5, :cond_5

    .line 46
    .line 47
    iget-object v5, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 48
    .line 49
    goto :goto_4

    .line 50
    :cond_5
    move-object/from16 v5, p6

    .line 51
    .line 52
    :goto_4
    and-int/lit8 v6, v0, 0x40

    .line 53
    .line 54
    if-eqz v6, :cond_6

    .line 55
    .line 56
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

    .line 57
    .line 58
    goto :goto_5

    .line 59
    :cond_6
    move-object/from16 v6, p7

    .line 60
    .line 61
    :goto_5
    and-int/lit16 v7, v0, 0x80

    .line 62
    .line 63
    if-eqz v7, :cond_7

    .line 64
    .line 65
    iget-object v7, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 66
    .line 67
    goto :goto_6

    .line 68
    :cond_7
    move-object/from16 v7, p8

    .line 69
    .line 70
    :goto_6
    and-int/lit16 v8, v0, 0x100

    .line 71
    .line 72
    if-eqz v8, :cond_8

    .line 73
    .line 74
    iget-boolean v8, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 75
    .line 76
    goto :goto_7

    .line 77
    :cond_8
    move/from16 v8, p9

    .line 78
    .line 79
    :goto_7
    and-int/lit16 v9, v0, 0x200

    .line 80
    .line 81
    if-eqz v9, :cond_9

    .line 82
    .line 83
    iget-object v9, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 84
    .line 85
    goto :goto_8

    .line 86
    :cond_9
    move-object/from16 v9, p10

    .line 87
    .line 88
    :goto_8
    and-int/lit16 v10, v0, 0x400

    .line 89
    .line 90
    if-eqz v10, :cond_a

    .line 91
    .line 92
    iget-object v10, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 93
    .line 94
    goto :goto_9

    .line 95
    :cond_a
    move-object/from16 v10, p11

    .line 96
    .line 97
    :goto_9
    and-int/lit16 v11, v0, 0x800

    .line 98
    .line 99
    if-eqz v11, :cond_b

    .line 100
    .line 101
    iget-object v11, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 102
    .line 103
    goto :goto_a

    .line 104
    :cond_b
    move-object/from16 v11, p12

    .line 105
    .line 106
    :goto_a
    and-int/lit16 v0, v0, 0x1000

    .line 107
    .line 108
    if-eqz v0, :cond_c

    .line 109
    .line 110
    iget-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial:Z

    .line 111
    .line 112
    move/from16 p15, v0

    .line 113
    .line 114
    :goto_b
    move-object p2, p0

    .line 115
    move-object p3, p1

    .line 116
    move-object/from16 p4, v1

    .line 117
    .line 118
    move-object/from16 p5, v2

    .line 119
    .line 120
    move-object/from16 p6, v3

    .line 121
    .line 122
    move-object/from16 p7, v4

    .line 123
    .line 124
    move-object/from16 p8, v5

    .line 125
    .line 126
    move-object/from16 p9, v6

    .line 127
    .line 128
    move-object/from16 p10, v7

    .line 129
    .line 130
    move/from16 p11, v8

    .line 131
    .line 132
    move-object/from16 p12, v9

    .line 133
    .line 134
    move-object/from16 p13, v10

    .line 135
    .line 136
    move-object/from16 p14, v11

    .line 137
    .line 138
    goto :goto_c

    .line 139
    :cond_c
    move/from16 p15, p13

    .line 140
    .line 141
    goto :goto_b

    .line 142
    :goto_c
    invoke-virtual/range {p2 .. p15}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->copy(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    return-object p0
.end method

.method public static synthetic getUserInfo$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isEligibleForFreeTrial$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static final json$lambda$0(Lgk/g;)Lkotlin/Unit;
    .locals 1

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lgk/g;->g:Z

    .line 10
    .line 11
    iput-boolean v0, p0, Lgk/g;->d:Z

    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;Lek/b;Ldk/e;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 11
    .line 12
    sget-object v2, Lbi/x;->a:Lbi/x;

    .line 13
    .line 14
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 19
    .line 20
    :goto_0
    const/4 v1, 0x0

    .line 21
    aget-object v0, v0, v1

    .line 22
    .line 23
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->v(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 40
    .line 41
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 42
    .line 43
    const/4 v2, 0x1

    .line 44
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_4

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 55
    .line 56
    if-eqz v0, :cond_5

    .line 57
    .line 58
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 59
    .line 60
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 61
    .line 62
    const/4 v2, 0x2

    .line 63
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_6

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 74
    .line 75
    if-eqz v0, :cond_7

    .line 76
    .line 77
    :goto_3
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 78
    .line 79
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 80
    .line 81
    const/4 v2, 0x3

    .line 82
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 86
    .line 87
    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_8

    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 93
    .line 94
    if-eqz v0, :cond_9

    .line 95
    .line 96
    :goto_4
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 97
    .line 98
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 99
    .line 100
    const/4 v2, 0x4

    .line 101
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 105
    .line 106
    .line 107
    move-result v0

    .line 108
    if-eqz v0, :cond_a

    .line 109
    .line 110
    goto :goto_5

    .line 111
    :cond_a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 112
    .line 113
    if-eqz v0, :cond_b

    .line 114
    .line 115
    :goto_5
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 116
    .line 117
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 118
    .line 119
    const/4 v2, 0x5

    .line 120
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    if-eqz v0, :cond_c

    .line 128
    .line 129
    goto :goto_6

    .line 130
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 131
    .line 132
    if-eqz v0, :cond_d

    .line 133
    .line 134
    :goto_6
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 135
    .line 136
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 137
    .line 138
    const/4 v2, 0x6

    .line 139
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-eqz v0, :cond_e

    .line 147
    .line 148
    goto :goto_7

    .line 149
    :cond_e
    iget-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 150
    .line 151
    if-eqz v0, :cond_f

    .line 152
    .line 153
    :goto_7
    iget-boolean v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 154
    .line 155
    const/4 v1, 0x7

    .line 156
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 157
    .line 158
    .line 159
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 160
    .line 161
    .line 162
    move-result v0

    .line 163
    if-eqz v0, :cond_10

    .line 164
    .line 165
    goto :goto_8

    .line 166
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 167
    .line 168
    if-eqz v0, :cond_11

    .line 169
    .line 170
    :goto_8
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 171
    .line 172
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 173
    .line 174
    const/16 v2, 0x8

    .line 175
    .line 176
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 177
    .line 178
    .line 179
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-eqz v0, :cond_12

    .line 184
    .line 185
    goto :goto_9

    .line 186
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 187
    .line 188
    if-eqz v0, :cond_13

    .line 189
    .line 190
    :goto_9
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 191
    .line 192
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 193
    .line 194
    const/16 v2, 0x9

    .line 195
    .line 196
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_14

    .line 204
    .line 205
    goto :goto_a

    .line 206
    :cond_14
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 207
    .line 208
    if-eqz v0, :cond_15

    .line 209
    .line 210
    :goto_a
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 211
    .line 212
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 213
    .line 214
    const/16 v1, 0xa

    .line 215
    .line 216
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    :cond_15
    return-void
.end method


# virtual methods
.method public final component1()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component10()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component11()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component12()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component13()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Lcom/apple/android/music/commerce/model/UserInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component8()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component9()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 2
    .line 3
    return p0
.end method

.method public final copy(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/apple/android/music/commerce/model/UserInfo;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z)",
            "Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;"
        }
    .end annotation

    .line 1
    const-string p0, "offers"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 7
    .line 8
    move-object v1, p1

    .line 9
    move-object/from16 v2, p2

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    move-object/from16 v4, p4

    .line 14
    .line 15
    move-object/from16 v5, p5

    .line 16
    .line 17
    move-object/from16 v6, p6

    .line 18
    .line 19
    move-object/from16 v7, p7

    .line 20
    .line 21
    move-object/from16 v8, p8

    .line 22
    .line 23
    move/from16 v9, p9

    .line 24
    .line 25
    move-object/from16 v10, p10

    .line 26
    .line 27
    move-object/from16 v11, p11

    .line 28
    .line 29
    move-object/from16 v12, p12

    .line 30
    .line 31
    move/from16 v13, p13

    .line 32
    .line 33
    invoke-direct/range {v0 .. v13}, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;-><init>(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/commerce/model/UserInfo;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 34
    .line 35
    .line 36
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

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
    check-cast p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 36
    .line 37
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

    .line 80
    .line 81
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 91
    .line 92
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 93
    .line 94
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-nez v1, :cond_9

    .line 99
    .line 100
    return v2

    .line 101
    :cond_9
    iget-boolean v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 102
    .line 103
    iget-boolean v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 104
    .line 105
    if-eq v1, v3, :cond_a

    .line 106
    .line 107
    return v2

    .line 108
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 109
    .line 110
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 111
    .line 112
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-nez v1, :cond_b

    .line 117
    .line 118
    return v2

    .line 119
    :cond_b
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 120
    .line 121
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 122
    .line 123
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-nez v1, :cond_c

    .line 128
    .line 129
    return v2

    .line 130
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 131
    .line 132
    iget-object v3, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-nez v1, :cond_d

    .line 139
    .line 140
    return v2

    .line 141
    :cond_d
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial:Z

    .line 142
    .line 143
    iget-boolean p1, p1, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial:Z

    .line 144
    .line 145
    if-eq p0, p1, :cond_e

    .line 146
    .line 147
    return v2

    .line 148
    :cond_e
    return v0
.end method

.method public final getButtonText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDetailText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getEligibleOffer()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFormattedPriceDiff()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFreeTrialPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFreeTrialPeriodUnit()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOffers()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPromoText()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStudentPriceForDisplay()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStudentVerificationUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserInfo()Lcom/apple/android/music/commerce/model/UserInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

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
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v3, 0x0

    .line 13
    if-nez v2, :cond_0

    .line 14
    .line 15
    move v2, v3

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    :goto_0
    add-int/2addr v0, v2

    .line 22
    mul-int/2addr v0, v1

    .line 23
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 24
    .line 25
    if-nez v2, :cond_1

    .line 26
    .line 27
    move v2, v3

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    :goto_1
    add-int/2addr v0, v2

    .line 34
    mul-int/2addr v0, v1

    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 36
    .line 37
    if-nez v2, :cond_2

    .line 38
    .line 39
    move v2, v3

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    :goto_2
    add-int/2addr v0, v2

    .line 46
    mul-int/2addr v0, v1

    .line 47
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 48
    .line 49
    if-nez v2, :cond_3

    .line 50
    .line 51
    move v2, v3

    .line 52
    goto :goto_3

    .line 53
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    :goto_3
    add-int/2addr v0, v2

    .line 58
    mul-int/2addr v0, v1

    .line 59
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 60
    .line 61
    if-nez v2, :cond_4

    .line 62
    .line 63
    move v2, v3

    .line 64
    goto :goto_4

    .line 65
    :cond_4
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    :goto_4
    add-int/2addr v0, v2

    .line 70
    mul-int/2addr v0, v1

    .line 71
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

    .line 72
    .line 73
    if-nez v2, :cond_5

    .line 74
    .line 75
    move v2, v3

    .line 76
    goto :goto_5

    .line 77
    :cond_5
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    :goto_5
    add-int/2addr v0, v2

    .line 82
    mul-int/2addr v0, v1

    .line 83
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 84
    .line 85
    if-nez v2, :cond_6

    .line 86
    .line 87
    move v2, v3

    .line 88
    goto :goto_6

    .line 89
    :cond_6
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    :goto_6
    add-int/2addr v0, v2

    .line 94
    mul-int/2addr v0, v1

    .line 95
    iget-boolean v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 96
    .line 97
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 102
    .line 103
    if-nez v2, :cond_7

    .line 104
    .line 105
    move v2, v3

    .line 106
    goto :goto_7

    .line 107
    :cond_7
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    :goto_7
    add-int/2addr v0, v2

    .line 112
    mul-int/2addr v0, v1

    .line 113
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 114
    .line 115
    if-nez v2, :cond_8

    .line 116
    .line 117
    move v2, v3

    .line 118
    goto :goto_8

    .line 119
    :cond_8
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    :goto_8
    add-int/2addr v0, v2

    .line 124
    mul-int/2addr v0, v1

    .line 125
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 126
    .line 127
    if-nez v2, :cond_9

    .line 128
    .line 129
    goto :goto_9

    .line 130
    :cond_9
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 131
    .line 132
    .line 133
    move-result v3

    .line 134
    :goto_9
    add-int/2addr v0, v3

    .line 135
    mul-int/2addr v0, v1

    .line 136
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial:Z

    .line 137
    .line 138
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    add-int/2addr p0, v0

    .line 143
    return p0
.end method

.method public final isEligibleForFreeTrial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isStudentOfferIsYearly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setButtonText(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setDetailText(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setEligibleOffer(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setFormattedPriceDiff(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setFreeTrialPeriod(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setFreeTrialPeriodUnit(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setOffers(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final setPromoText(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setStudentOfferIsYearly(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setStudentPriceForDisplay(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setStudentVerificationUrl(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setUserInfo(Lcom/apple/android/music/commerce/model/UserInfo;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->offers:Ljava/util/List;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->detailText:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->buttonText:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->promoText:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriodUnit:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->freeTrialPeriod:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->userInfo:Lcom/apple/android/music/commerce/model/UserInfo;

    .line 14
    .line 15
    iget-object v7, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentPriceForDisplay:Ljava/lang/String;

    .line 16
    .line 17
    iget-boolean v8, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isStudentOfferIsYearly:Z

    .line 18
    .line 19
    iget-object v9, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->studentVerificationUrl:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->eligibleOffer:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->formattedPriceDiff:Ljava/lang/String;

    .line 24
    .line 25
    iget-boolean p0, p0, Lcom/apple/android/music/mediaapi/models/internals/SubscriptionOffers;->isEligibleForFreeTrial:Z

    .line 26
    .line 27
    new-instance v12, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    const-string v13, "SubscriptionOffers(offers="

    .line 30
    .line 31
    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, ", detailText="

    .line 38
    .line 39
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, ", buttonText="

    .line 46
    .line 47
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v0, ", promoText="

    .line 51
    .line 52
    const-string v1, ", freeTrialPeriodUnit="

    .line 53
    .line 54
    invoke-static {v12, v2, v0, v3, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    const-string v0, ", freeTrialPeriod="

    .line 58
    .line 59
    const-string v1, ", userInfo="

    .line 60
    .line 61
    invoke-static {v12, v4, v0, v5, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v12, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v0, ", studentPriceForDisplay="

    .line 68
    .line 69
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v0, ", isStudentOfferIsYearly="

    .line 76
    .line 77
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v0, ", studentVerificationUrl="

    .line 84
    .line 85
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v12, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v0, ", eligibleOffer="

    .line 92
    .line 93
    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v0, ", formattedPriceDiff="

    .line 97
    .line 98
    const-string v1, ", isEligibleForFreeTrial="

    .line 99
    .line 100
    invoke-static {v12, v10, v0, v11, v1}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    const-string v0, ")"

    .line 104
    .line 105
    invoke-static {v12, p0, v0}, LJ3/h;->b(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    return-object p0
.end method
