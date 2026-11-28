.class public final Lcom/apple/android/music/mediaapi/models/internals/Offer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/mediaapi/models/internals/Offer$$serializer;,
        Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008*\u0008\u0007\u0018\u0000 S2\u00020\u0001:\u0002STB\u00a1\u0002\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\u0008\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u0010\u0008\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\n\u0008\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\u0008\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\u0008\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\n\u0008\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0008\u0012\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u001f\u0010 B\u0087\u0002\u0008\u0010\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u000e\u0012\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010$\u001a\u0004\u0018\u00010#\u00a2\u0006\u0004\u0008\u001f\u0010%J\'\u0010.\u001a\u00020+2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)H\u0001\u00a2\u0006\u0004\u0008,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010/\u001a\u0004\u00080\u00101R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010/\u001a\u0004\u00082\u00101R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010/\u001a\u0004\u00083\u00101R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010/\u001a\u0004\u00084\u00101R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010/\u001a\u0004\u00085\u00101R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u00106\u001a\u0004\u00087\u00108R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010/\u001a\u0004\u00089\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010/\u001a\u0004\u0008:\u00101R\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010/\u001a\u0004\u0008;\u00101R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010/\u001a\u0004\u0008<\u00101R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010=\u001a\u0004\u0008\u000f\u0010>R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010=\u001a\u0004\u0008\u0010\u0010>R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010?\u001a\u0004\u0008@\u0010AR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010B\u001a\u0004\u0008C\u0010DR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010/\u001a\u0004\u0008E\u00101\"\u0004\u0008F\u0010GR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010H\u001a\u0004\u0008I\u0010JR$\u0010\u0018\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0018\u0010=\u001a\u0004\u0008\u0018\u0010>\"\u0004\u0008K\u0010LR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u00106\u001a\u0004\u0008M\u00108R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010/\u001a\u0004\u0008N\u00101R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010/\u001a\u0004\u0008O\u00101R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010/\u001a\u0004\u0008P\u00101R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010/\u001a\u0004\u0008Q\u00101R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010/\u001a\u0004\u0008R\u00101\u00a8\u0006U"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/Offer;",
        "Ljava/io/Serializable;",
        "",
        "id",
        "buyParams",
        "type",
        "title",
        "kind",
        "",
        "price",
        "priceFormatted",
        "callToActionLabel",
        "url",
        "period",
        "",
        "isFamily",
        "isStudent",
        "",
        "serviceTypes",
        "",
        "durationInMilliseconds",
        "productCode",
        "Lcom/apple/android/music/mediaapi/models/internals/Metrics;",
        "metrics",
        "isYearly",
        "introOfferPrice",
        "priceForDisplay",
        "freeTrialPeriod",
        "introOfferPriceForDisplay",
        "introOfferPeriod",
        "renewalPeriod",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_MediaApi_release",
        "(Lcom/apple/android/music/mediaapi/models/internals/Offer;Lek/b;Ldk/e;)V",
        "write$Self",
        "Ljava/lang/String;",
        "getId",
        "()Ljava/lang/String;",
        "getBuyParams",
        "getType",
        "getTitle",
        "getKind",
        "Ljava/lang/Float;",
        "getPrice",
        "()Ljava/lang/Float;",
        "getPriceFormatted",
        "getCallToActionLabel",
        "getUrl",
        "getPeriod",
        "Ljava/lang/Boolean;",
        "()Ljava/lang/Boolean;",
        "[Ljava/lang/String;",
        "getServiceTypes",
        "()[Ljava/lang/String;",
        "Ljava/lang/Long;",
        "getDurationInMilliseconds",
        "()Ljava/lang/Long;",
        "getProductCode",
        "setProductCode",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/mediaapi/models/internals/Metrics;",
        "getMetrics",
        "()Lcom/apple/android/music/mediaapi/models/internals/Metrics;",
        "setYearly",
        "(Ljava/lang/Boolean;)V",
        "getIntroOfferPrice",
        "getPriceForDisplay",
        "getFreeTrialPeriod",
        "getIntroOfferPriceForDisplay",
        "getIntroOfferPeriod",
        "getRenewalPeriod",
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

.field public static final Companion:Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;


# instance fields
.field private final buyParams:Ljava/lang/String;

.field private final callToActionLabel:Ljava/lang/String;

.field private final durationInMilliseconds:Ljava/lang/Long;

.field private final freeTrialPeriod:Ljava/lang/String;

.field private final id:Ljava/lang/String;

.field private final introOfferPeriod:Ljava/lang/String;

.field private final introOfferPrice:Ljava/lang/Float;

.field private final introOfferPriceForDisplay:Ljava/lang/String;

.field private final isFamily:Ljava/lang/Boolean;

.field private final isStudent:Ljava/lang/Boolean;

.field private isYearly:Ljava/lang/Boolean;

.field private final kind:Ljava/lang/String;

.field private final metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

.field private final period:Ljava/lang/String;

.field private final price:Ljava/lang/Float;

.field private final priceForDisplay:Ljava/lang/String;

.field private final priceFormatted:Ljava/lang/String;

.field private productCode:Ljava/lang/String;

.field private final renewalPeriod:Ljava/lang/String;

.field private final serviceTypes:[Ljava/lang/String;

.field private final title:Ljava/lang/String;

.field private final type:Ljava/lang/String;

.field private final url:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Offer$Companion;

    .line 8
    .line 9
    new-instance v0, Lfk/i0;

    .line 10
    .line 11
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v3, Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    .line 20
    .line 21
    invoke-direct {v0, v2, v3}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 22
    .line 23
    .line 24
    const/16 v2, 0x17

    .line 25
    .line 26
    new-array v2, v2, [Lbk/c;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    aput-object v1, v2, v3

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    aput-object v1, v2, v3

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    aput-object v1, v2, v3

    .line 36
    .line 37
    const/4 v3, 0x3

    .line 38
    aput-object v1, v2, v3

    .line 39
    .line 40
    const/4 v3, 0x4

    .line 41
    aput-object v1, v2, v3

    .line 42
    .line 43
    const/4 v3, 0x5

    .line 44
    aput-object v1, v2, v3

    .line 45
    .line 46
    const/4 v3, 0x6

    .line 47
    aput-object v1, v2, v3

    .line 48
    .line 49
    const/4 v3, 0x7

    .line 50
    aput-object v1, v2, v3

    .line 51
    .line 52
    const/16 v3, 0x8

    .line 53
    .line 54
    aput-object v1, v2, v3

    .line 55
    .line 56
    const/16 v3, 0x9

    .line 57
    .line 58
    aput-object v1, v2, v3

    .line 59
    .line 60
    const/16 v3, 0xa

    .line 61
    .line 62
    aput-object v1, v2, v3

    .line 63
    .line 64
    const/16 v3, 0xb

    .line 65
    .line 66
    aput-object v1, v2, v3

    .line 67
    .line 68
    const/16 v3, 0xc

    .line 69
    .line 70
    aput-object v0, v2, v3

    .line 71
    .line 72
    const/16 v0, 0xd

    .line 73
    .line 74
    aput-object v1, v2, v0

    .line 75
    .line 76
    const/16 v0, 0xe

    .line 77
    .line 78
    aput-object v1, v2, v0

    .line 79
    .line 80
    const/16 v0, 0xf

    .line 81
    .line 82
    aput-object v1, v2, v0

    .line 83
    .line 84
    const/16 v0, 0x10

    .line 85
    .line 86
    aput-object v1, v2, v0

    .line 87
    .line 88
    const/16 v0, 0x11

    .line 89
    .line 90
    aput-object v1, v2, v0

    .line 91
    .line 92
    const/16 v0, 0x12

    .line 93
    .line 94
    aput-object v1, v2, v0

    .line 95
    .line 96
    const/16 v0, 0x13

    .line 97
    .line 98
    aput-object v1, v2, v0

    .line 99
    .line 100
    const/16 v0, 0x14

    .line 101
    .line 102
    aput-object v1, v2, v0

    .line 103
    .line 104
    const/16 v0, 0x15

    .line 105
    .line 106
    aput-object v1, v2, v0

    .line 107
    .line 108
    const/16 v0, 0x16

    .line 109
    .line 110
    aput-object v1, v2, v0

    .line 111
    .line 112
    sput-object v2, Lcom/apple/android/music/mediaapi/models/internals/Offer;->$childSerializers:[Lbk/c;

    .line 113
    .line 114
    return-void
.end method

.method public constructor <init>()V
    .locals 26

    .line 1
    const v24, 0x7fffff

    const/16 v25, 0x0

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

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v25}, Lcom/apple/android/music/mediaapi/models/internals/Offer;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->id:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->id:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->buyParams:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->buyParams:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->type:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->type:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->title:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->title:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->kind:Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->kind:Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->price:Ljava/lang/Float;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->price:Ljava/lang/Float;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceFormatted:Ljava/lang/String;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceFormatted:Ljava/lang/String;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->callToActionLabel:Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->callToActionLabel:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->url:Ljava/lang/String;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->url:Ljava/lang/String;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->period:Ljava/lang/String;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->period:Ljava/lang/String;

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isFamily:Ljava/lang/Boolean;

    goto :goto_a

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isFamily:Ljava/lang/Boolean;

    :goto_a
    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isStudent:Ljava/lang/Boolean;

    goto :goto_b

    :cond_b
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isStudent:Ljava/lang/Boolean;

    :goto_b
    and-int/lit16 p2, p1, 0x1000

    if-nez p2, :cond_c

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->serviceTypes:[Ljava/lang/String;

    goto :goto_c

    :cond_c
    move-object/from16 p2, p14

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->serviceTypes:[Ljava/lang/String;

    :goto_c
    and-int/lit16 p2, p1, 0x2000

    if-nez p2, :cond_d

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->durationInMilliseconds:Ljava/lang/Long;

    goto :goto_d

    :cond_d
    move-object/from16 p2, p15

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->durationInMilliseconds:Ljava/lang/Long;

    :goto_d
    and-int/lit16 p2, p1, 0x4000

    if-nez p2, :cond_e

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->productCode:Ljava/lang/String;

    goto :goto_e

    :cond_e
    move-object/from16 p2, p16

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->productCode:Ljava/lang/String;

    :goto_e
    const p2, 0x8000

    and-int/2addr p2, p1

    if-nez p2, :cond_f

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    goto :goto_f

    :cond_f
    move-object/from16 p2, p17

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    :goto_f
    const/high16 p2, 0x10000

    and-int/2addr p2, p1

    if-nez p2, :cond_10

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isYearly:Ljava/lang/Boolean;

    goto :goto_10

    :cond_10
    move-object/from16 p2, p18

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isYearly:Ljava/lang/Boolean;

    :goto_10
    const/high16 p2, 0x20000

    and-int/2addr p2, p1

    if-nez p2, :cond_11

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPrice:Ljava/lang/Float;

    goto :goto_11

    :cond_11
    move-object/from16 p2, p19

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPrice:Ljava/lang/Float;

    :goto_11
    const/high16 p2, 0x40000

    and-int/2addr p2, p1

    if-nez p2, :cond_12

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceForDisplay:Ljava/lang/String;

    goto :goto_12

    :cond_12
    move-object/from16 p2, p20

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceForDisplay:Ljava/lang/String;

    :goto_12
    const/high16 p2, 0x80000

    and-int/2addr p2, p1

    if-nez p2, :cond_13

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->freeTrialPeriod:Ljava/lang/String;

    goto :goto_13

    :cond_13
    move-object/from16 p2, p21

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->freeTrialPeriod:Ljava/lang/String;

    :goto_13
    const/high16 p2, 0x100000

    and-int/2addr p2, p1

    if-nez p2, :cond_14

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPriceForDisplay:Ljava/lang/String;

    goto :goto_14

    :cond_14
    move-object/from16 p2, p22

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPriceForDisplay:Ljava/lang/String;

    :goto_14
    const/high16 p2, 0x200000

    and-int/2addr p2, p1

    if-nez p2, :cond_15

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPeriod:Ljava/lang/String;

    goto :goto_15

    :cond_15
    move-object/from16 p2, p23

    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPeriod:Ljava/lang/String;

    :goto_15
    const/high16 p2, 0x400000

    and-int/2addr p1, p2

    if-nez p1, :cond_16

    iput-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->renewalPeriod:Ljava/lang/String;

    return-void

    :cond_16
    move-object/from16 p1, p24

    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->renewalPeriod:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->id:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->buyParams:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->type:Ljava/lang/String;

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->title:Ljava/lang/String;

    .line 8
    iput-object p5, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->kind:Ljava/lang/String;

    .line 9
    iput-object p6, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->price:Ljava/lang/Float;

    .line 10
    iput-object p7, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceFormatted:Ljava/lang/String;

    .line 11
    iput-object p8, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->callToActionLabel:Ljava/lang/String;

    .line 12
    iput-object p9, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->url:Ljava/lang/String;

    .line 13
    iput-object p10, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->period:Ljava/lang/String;

    .line 14
    iput-object p11, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isFamily:Ljava/lang/Boolean;

    .line 15
    iput-object p12, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isStudent:Ljava/lang/Boolean;

    .line 16
    iput-object p13, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->serviceTypes:[Ljava/lang/String;

    .line 17
    iput-object p14, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->durationInMilliseconds:Ljava/lang/Long;

    .line 18
    iput-object p15, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->productCode:Ljava/lang/String;

    move-object/from16 p1, p16

    .line 19
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    move-object/from16 p1, p17

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isYearly:Ljava/lang/Boolean;

    move-object/from16 p1, p18

    .line 21
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPrice:Ljava/lang/Float;

    move-object/from16 p1, p19

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceForDisplay:Ljava/lang/String;

    move-object/from16 p1, p20

    .line 23
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->freeTrialPeriod:Ljava/lang/String;

    move-object/from16 p1, p21

    .line 24
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPriceForDisplay:Ljava/lang/String;

    move-object/from16 p1, p22

    .line 25
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPeriod:Ljava/lang/String;

    move-object/from16 p1, p23

    .line 26
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->renewalPeriod:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 24

    move/from16 v0, p24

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

    and-int v0, v0, v23

    if-eqz v0, :cond_16

    const/16 p24, 0x0

    :goto_16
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

    goto :goto_17

    :cond_16
    move-object/from16 p24, p23

    goto :goto_16

    .line 27
    :goto_17
    invoke-direct/range {p1 .. p24}, Lcom/apple/android/music/mediaapi/models/internals/Offer;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;[Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Metrics;Ljava/lang/Boolean;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/internals/Offer;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->id:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->id:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->buyParams:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->buyParams:Ljava/lang/String;

    .line 36
    .line 37
    const/4 v3, 0x1

    .line 38
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->type:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->type:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v3, 0x2

    .line 57
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_6

    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->title:Ljava/lang/String;

    .line 68
    .line 69
    if-eqz v1, :cond_7

    .line 70
    .line 71
    :goto_3
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 72
    .line 73
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->title:Ljava/lang/String;

    .line 74
    .line 75
    const/4 v3, 0x3

    .line 76
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_8

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->kind:Ljava/lang/String;

    .line 87
    .line 88
    if-eqz v1, :cond_9

    .line 89
    .line 90
    :goto_4
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 91
    .line 92
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->kind:Ljava/lang/String;

    .line 93
    .line 94
    const/4 v3, 0x4

    .line 95
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 96
    .line 97
    .line 98
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 99
    .line 100
    .line 101
    move-result v1

    .line 102
    if-eqz v1, :cond_a

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->price:Ljava/lang/Float;

    .line 106
    .line 107
    if-eqz v1, :cond_b

    .line 108
    .line 109
    :goto_5
    sget-object v1, Lfk/B;->a:Lfk/B;

    .line 110
    .line 111
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->price:Ljava/lang/Float;

    .line 112
    .line 113
    const/4 v3, 0x5

    .line 114
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_c

    .line 122
    .line 123
    goto :goto_6

    .line 124
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceFormatted:Ljava/lang/String;

    .line 125
    .line 126
    if-eqz v1, :cond_d

    .line 127
    .line 128
    :goto_6
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 129
    .line 130
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceFormatted:Ljava/lang/String;

    .line 131
    .line 132
    const/4 v3, 0x6

    .line 133
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_e

    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->callToActionLabel:Ljava/lang/String;

    .line 144
    .line 145
    if-eqz v1, :cond_f

    .line 146
    .line 147
    :goto_7
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 148
    .line 149
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->callToActionLabel:Ljava/lang/String;

    .line 150
    .line 151
    const/4 v3, 0x7

    .line 152
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-eqz v1, :cond_10

    .line 160
    .line 161
    goto :goto_8

    .line 162
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->url:Ljava/lang/String;

    .line 163
    .line 164
    if-eqz v1, :cond_11

    .line 165
    .line 166
    :goto_8
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 167
    .line 168
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->url:Ljava/lang/String;

    .line 169
    .line 170
    const/16 v3, 0x8

    .line 171
    .line 172
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 173
    .line 174
    .line 175
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_12

    .line 180
    .line 181
    goto :goto_9

    .line 182
    :cond_12
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->period:Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v1, :cond_13

    .line 185
    .line 186
    :goto_9
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 187
    .line 188
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->period:Ljava/lang/String;

    .line 189
    .line 190
    const/16 v3, 0x9

    .line 191
    .line 192
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-eqz v1, :cond_14

    .line 200
    .line 201
    goto :goto_a

    .line 202
    :cond_14
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isFamily:Ljava/lang/Boolean;

    .line 203
    .line 204
    if-eqz v1, :cond_15

    .line 205
    .line 206
    :goto_a
    sget-object v1, Lfk/h;->a:Lfk/h;

    .line 207
    .line 208
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isFamily:Ljava/lang/Boolean;

    .line 209
    .line 210
    const/16 v3, 0xa

    .line 211
    .line 212
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :cond_15
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 216
    .line 217
    .line 218
    move-result v1

    .line 219
    if-eqz v1, :cond_16

    .line 220
    .line 221
    goto :goto_b

    .line 222
    :cond_16
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isStudent:Ljava/lang/Boolean;

    .line 223
    .line 224
    if-eqz v1, :cond_17

    .line 225
    .line 226
    :goto_b
    sget-object v1, Lfk/h;->a:Lfk/h;

    .line 227
    .line 228
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isStudent:Ljava/lang/Boolean;

    .line 229
    .line 230
    const/16 v3, 0xb

    .line 231
    .line 232
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 233
    .line 234
    .line 235
    :cond_17
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    if-eqz v1, :cond_18

    .line 240
    .line 241
    goto :goto_c

    .line 242
    :cond_18
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->serviceTypes:[Ljava/lang/String;

    .line 243
    .line 244
    if-eqz v1, :cond_19

    .line 245
    .line 246
    :goto_c
    const/16 v1, 0xc

    .line 247
    .line 248
    aget-object v0, v0, v1

    .line 249
    .line 250
    iget-object v2, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->serviceTypes:[Ljava/lang/String;

    .line 251
    .line 252
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 253
    .line 254
    .line 255
    :cond_19
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_1a

    .line 260
    .line 261
    goto :goto_d

    .line 262
    :cond_1a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->durationInMilliseconds:Ljava/lang/Long;

    .line 263
    .line 264
    if-eqz v0, :cond_1b

    .line 265
    .line 266
    :goto_d
    sget-object v0, Lfk/S;->a:Lfk/S;

    .line 267
    .line 268
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->durationInMilliseconds:Ljava/lang/Long;

    .line 269
    .line 270
    const/16 v2, 0xd

    .line 271
    .line 272
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    :cond_1b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_1c

    .line 280
    .line 281
    goto :goto_e

    .line 282
    :cond_1c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->productCode:Ljava/lang/String;

    .line 283
    .line 284
    if-eqz v0, :cond_1d

    .line 285
    .line 286
    :goto_e
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 287
    .line 288
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->productCode:Ljava/lang/String;

    .line 289
    .line 290
    const/16 v2, 0xe

    .line 291
    .line 292
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 293
    .line 294
    .line 295
    :cond_1d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 296
    .line 297
    .line 298
    move-result v0

    .line 299
    if-eqz v0, :cond_1e

    .line 300
    .line 301
    goto :goto_f

    .line 302
    :cond_1e
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 303
    .line 304
    if-eqz v0, :cond_1f

    .line 305
    .line 306
    :goto_f
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Metrics$$serializer;

    .line 307
    .line 308
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 309
    .line 310
    const/16 v2, 0xf

    .line 311
    .line 312
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 313
    .line 314
    .line 315
    :cond_1f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-eqz v0, :cond_20

    .line 320
    .line 321
    goto :goto_10

    .line 322
    :cond_20
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isYearly:Ljava/lang/Boolean;

    .line 323
    .line 324
    if-eqz v0, :cond_21

    .line 325
    .line 326
    :goto_10
    sget-object v0, Lfk/h;->a:Lfk/h;

    .line 327
    .line 328
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isYearly:Ljava/lang/Boolean;

    .line 329
    .line 330
    const/16 v2, 0x10

    .line 331
    .line 332
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 333
    .line 334
    .line 335
    :cond_21
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    if-eqz v0, :cond_22

    .line 340
    .line 341
    goto :goto_11

    .line 342
    :cond_22
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPrice:Ljava/lang/Float;

    .line 343
    .line 344
    if-eqz v0, :cond_23

    .line 345
    .line 346
    :goto_11
    sget-object v0, Lfk/B;->a:Lfk/B;

    .line 347
    .line 348
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPrice:Ljava/lang/Float;

    .line 349
    .line 350
    const/16 v2, 0x11

    .line 351
    .line 352
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 353
    .line 354
    .line 355
    :cond_23
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 356
    .line 357
    .line 358
    move-result v0

    .line 359
    if-eqz v0, :cond_24

    .line 360
    .line 361
    goto :goto_12

    .line 362
    :cond_24
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceForDisplay:Ljava/lang/String;

    .line 363
    .line 364
    if-eqz v0, :cond_25

    .line 365
    .line 366
    :goto_12
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 367
    .line 368
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceForDisplay:Ljava/lang/String;

    .line 369
    .line 370
    const/16 v2, 0x12

    .line 371
    .line 372
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 373
    .line 374
    .line 375
    :cond_25
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 376
    .line 377
    .line 378
    move-result v0

    .line 379
    if-eqz v0, :cond_26

    .line 380
    .line 381
    goto :goto_13

    .line 382
    :cond_26
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->freeTrialPeriod:Ljava/lang/String;

    .line 383
    .line 384
    if-eqz v0, :cond_27

    .line 385
    .line 386
    :goto_13
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 387
    .line 388
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->freeTrialPeriod:Ljava/lang/String;

    .line 389
    .line 390
    const/16 v2, 0x13

    .line 391
    .line 392
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    :cond_27
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    if-eqz v0, :cond_28

    .line 400
    .line 401
    goto :goto_14

    .line 402
    :cond_28
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPriceForDisplay:Ljava/lang/String;

    .line 403
    .line 404
    if-eqz v0, :cond_29

    .line 405
    .line 406
    :goto_14
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 407
    .line 408
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPriceForDisplay:Ljava/lang/String;

    .line 409
    .line 410
    const/16 v2, 0x14

    .line 411
    .line 412
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 413
    .line 414
    .line 415
    :cond_29
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 416
    .line 417
    .line 418
    move-result v0

    .line 419
    if-eqz v0, :cond_2a

    .line 420
    .line 421
    goto :goto_15

    .line 422
    :cond_2a
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPeriod:Ljava/lang/String;

    .line 423
    .line 424
    if-eqz v0, :cond_2b

    .line 425
    .line 426
    :goto_15
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 427
    .line 428
    iget-object v1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPeriod:Ljava/lang/String;

    .line 429
    .line 430
    const/16 v2, 0x15

    .line 431
    .line 432
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 433
    .line 434
    .line 435
    :cond_2b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 436
    .line 437
    .line 438
    move-result v0

    .line 439
    if-eqz v0, :cond_2c

    .line 440
    .line 441
    goto :goto_16

    .line 442
    :cond_2c
    iget-object v0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->renewalPeriod:Ljava/lang/String;

    .line 443
    .line 444
    if-eqz v0, :cond_2d

    .line 445
    .line 446
    :goto_16
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 447
    .line 448
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->renewalPeriod:Ljava/lang/String;

    .line 449
    .line 450
    const/16 v1, 0x16

    .line 451
    .line 452
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 453
    .line 454
    .line 455
    :cond_2d
    return-void
.end method


# virtual methods
.method public final getBuyParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->buyParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCallToActionLabel()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->callToActionLabel:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDurationInMilliseconds()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->durationInMilliseconds:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFreeTrialPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->freeTrialPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIntroOfferPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIntroOfferPrice()Ljava/lang/Float;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPrice:Ljava/lang/Float;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getIntroOfferPriceForDisplay()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->introOfferPriceForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getKind()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->kind:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->metrics:Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->period:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPrice()Ljava/lang/Float;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->price:Ljava/lang/Float;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPriceForDisplay()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPriceFormatted()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->priceFormatted:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getProductCode()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->productCode:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getRenewalPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->renewalPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getServiceTypes()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->serviceTypes:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getType()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->type:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUrl()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->url:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isFamily()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isFamily:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isStudent()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isStudent:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isYearly()Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isYearly:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setProductCode(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->productCode:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setYearly(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mediaapi/models/internals/Offer;->isYearly:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-void
.end method
