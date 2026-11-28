.class public Lcom/apple/android/music/commerce/model/CommerceOffer;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/model/CommerceOffer$$serializer;,
        Lcom/apple/android/music/commerce/model/CommerceOffer$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008%\u0008\u0017\u0018\u0000 ?2\u00020\u0001:\u0002@?B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u0089\u0001\u0008\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u000c\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0013\u001a\u00020\u0004\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\u0008\u0002\u0010\u0016J\'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010!\u001a\u0004\u0008\"\u0010 \"\u0004\u0008#\u0010$R$\u0010\u0008\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010!\u001a\u0004\u0008%\u0010 \"\u0004\u0008&\u0010$R$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\t\u0010!\u001a\u0004\u0008\'\u0010 \"\u0004\u0008(\u0010$R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000b\u0010)\u001a\u0004\u0008\u000b\u0010*\"\u0004\u0008+\u0010,R\"\u0010\u000c\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010)\u001a\u0004\u0008\u000c\u0010*\"\u0004\u0008-\u0010,R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010.\u001a\u0004\u0008/\u00100\"\u0004\u00081\u00102R$\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010!\u001a\u0004\u00083\u0010 \"\u0004\u00084\u0010$R$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010!\u001a\u0004\u00085\u0010 \"\u0004\u00086\u0010$R$\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010!\u001a\u0004\u00087\u0010 \"\u0004\u00088\u0010$R$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0011\u0010!\u001a\u0004\u00089\u0010 \"\u0004\u0008:\u0010$R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010.\u001a\u0004\u0008;\u00100\"\u0004\u0008<\u00102R\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010.\u001a\u0004\u0008=\u00100\"\u0004\u0008>\u00102\u00a8\u0006A"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/CommerceOffer;",
        "",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "title",
        "skuId",
        "priceForDisplay",
        "",
        "isFamily",
        "isStudent",
        "prorationMode",
        "localizedIntroOfferPeriod",
        "priceForDisplayTemplate",
        "id",
        "buyParams",
        "offerType",
        "replacementMode",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self",
        "(Lcom/apple/android/music/commerce/model/CommerceOffer;Lek/b;Ldk/e;)V",
        "toString",
        "()Ljava/lang/String;",
        "Ljava/lang/String;",
        "getTitle",
        "setTitle",
        "(Ljava/lang/String;)V",
        "getSkuId",
        "setSkuId",
        "getPriceForDisplay",
        "setPriceForDisplay",
        "Z",
        "()Z",
        "setFamily",
        "(Z)V",
        "setStudent",
        "I",
        "getProrationMode",
        "()I",
        "setProrationMode",
        "(I)V",
        "getLocalizedIntroOfferPeriod",
        "setLocalizedIntroOfferPeriod",
        "getPriceForDisplayTemplate",
        "setPriceForDisplayTemplate",
        "getId",
        "setId",
        "getBuyParams",
        "setBuyParams",
        "getOfferType",
        "setOfferType",
        "getReplacementMode",
        "setReplacementMode",
        "Companion",
        "$serializer",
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
.field public static final Companion:Lcom/apple/android/music/commerce/model/CommerceOffer$Companion;


# instance fields
.field private buyParams:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private isFamily:Z

.field private isStudent:Z

.field private localizedIntroOfferPeriod:Ljava/lang/String;

.field private offerType:I

.field private priceForDisplay:Ljava/lang/String;

.field private priceForDisplayTemplate:Ljava/lang/String;

.field private prorationMode:I

.field private replacementMode:I

.field private skuId:Ljava/lang/String;

.field private title:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/model/CommerceOffer$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/model/CommerceOffer$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/model/CommerceOffer;->Companion:Lcom/apple/android/music/commerce/model/CommerceOffer$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p14, p1, 0x1

    const/4 v0, 0x0

    if-nez p14, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->title:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->title:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->skuId:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->skuId:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplay:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplay:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    const/4 p3, 0x0

    if-nez p2, :cond_3

    iput-boolean p3, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isFamily:Z

    goto :goto_3

    :cond_3
    iput-boolean p5, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isFamily:Z

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-boolean p3, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent:Z

    goto :goto_4

    :cond_4
    iput-boolean p6, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent:Z

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput p3, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->prorationMode:I

    goto :goto_5

    :cond_5
    iput p7, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->prorationMode:I

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->localizedIntroOfferPeriod:Ljava/lang/String;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->localizedIntroOfferPeriod:Ljava/lang/String;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplayTemplate:Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplayTemplate:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->id:Ljava/lang/String;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->id:Ljava/lang/String;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->buyParams:Ljava/lang/String;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->buyParams:Ljava/lang/String;

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput p3, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->offerType:I

    goto :goto_a

    :cond_a
    iput p12, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->offerType:I

    :goto_a
    and-int/lit16 p1, p1, 0x800

    if-nez p1, :cond_b

    iput p3, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->replacementMode:I

    return-void

    :cond_b
    iput p13, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->replacementMode:I

    return-void
.end method

.method public static final synthetic write$Self(Lcom/apple/android/music/commerce/model/CommerceOffer;Lek/b;Ldk/e;)V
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
    iget-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->title:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->title:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->skuId:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->skuId:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplay:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplay:Ljava/lang/String;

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
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isFamily:Z

    .line 66
    .line 67
    if-eqz v0, :cond_7

    .line 68
    .line 69
    :goto_3
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isFamily:Z

    .line 70
    .line 71
    const/4 v1, 0x3

    .line 72
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 73
    .line 74
    .line 75
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_8

    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_8
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent:Z

    .line 83
    .line 84
    if-eqz v0, :cond_9

    .line 85
    .line 86
    :goto_4
    iget-boolean v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent:Z

    .line 87
    .line 88
    const/4 v1, 0x4

    .line 89
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 90
    .line 91
    .line 92
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    if-eqz v0, :cond_a

    .line 97
    .line 98
    goto :goto_5

    .line 99
    :cond_a
    iget v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->prorationMode:I

    .line 100
    .line 101
    if-eqz v0, :cond_b

    .line 102
    .line 103
    :goto_5
    iget v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->prorationMode:I

    .line 104
    .line 105
    const/4 v1, 0x5

    .line 106
    invoke-interface {p1, v1, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 107
    .line 108
    .line 109
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-eqz v0, :cond_c

    .line 114
    .line 115
    goto :goto_6

    .line 116
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->localizedIntroOfferPeriod:Ljava/lang/String;

    .line 117
    .line 118
    if-eqz v0, :cond_d

    .line 119
    .line 120
    :goto_6
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 121
    .line 122
    iget-object v1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->localizedIntroOfferPeriod:Ljava/lang/String;

    .line 123
    .line 124
    const/4 v2, 0x6

    .line 125
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-eqz v0, :cond_e

    .line 133
    .line 134
    goto :goto_7

    .line 135
    :cond_e
    iget-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplayTemplate:Ljava/lang/String;

    .line 136
    .line 137
    if-eqz v0, :cond_f

    .line 138
    .line 139
    :goto_7
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 140
    .line 141
    iget-object v1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplayTemplate:Ljava/lang/String;

    .line 142
    .line 143
    const/4 v2, 0x7

    .line 144
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-eqz v0, :cond_10

    .line 152
    .line 153
    goto :goto_8

    .line 154
    :cond_10
    iget-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->id:Ljava/lang/String;

    .line 155
    .line 156
    if-eqz v0, :cond_11

    .line 157
    .line 158
    :goto_8
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 159
    .line 160
    iget-object v1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->id:Ljava/lang/String;

    .line 161
    .line 162
    const/16 v2, 0x8

    .line 163
    .line 164
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    if-eqz v0, :cond_12

    .line 172
    .line 173
    goto :goto_9

    .line 174
    :cond_12
    iget-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->buyParams:Ljava/lang/String;

    .line 175
    .line 176
    if-eqz v0, :cond_13

    .line 177
    .line 178
    :goto_9
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 179
    .line 180
    iget-object v1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->buyParams:Ljava/lang/String;

    .line 181
    .line 182
    const/16 v2, 0x9

    .line 183
    .line 184
    invoke-interface {p1, p2, v2, v0, v1}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 185
    .line 186
    .line 187
    :cond_13
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_14

    .line 192
    .line 193
    goto :goto_a

    .line 194
    :cond_14
    iget v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->offerType:I

    .line 195
    .line 196
    if-eqz v0, :cond_15

    .line 197
    .line 198
    :goto_a
    iget v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->offerType:I

    .line 199
    .line 200
    const/16 v1, 0xa

    .line 201
    .line 202
    invoke-interface {p1, v1, v0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 203
    .line 204
    .line 205
    :cond_15
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_16

    .line 210
    .line 211
    goto :goto_b

    .line 212
    :cond_16
    iget v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->replacementMode:I

    .line 213
    .line 214
    if-eqz v0, :cond_17

    .line 215
    .line 216
    :goto_b
    iget p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->replacementMode:I

    .line 217
    .line 218
    const/16 v0, 0xb

    .line 219
    .line 220
    invoke-interface {p1, v0, p0, p2}, Lek/b;->Y(IILdk/e;)V

    .line 221
    .line 222
    .line 223
    :cond_17
    return-void
.end method


# virtual methods
.method public final getBuyParams()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->buyParams:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getLocalizedIntroOfferPeriod()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->localizedIntroOfferPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOfferType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->offerType:I

    .line 2
    .line 3
    return p0
.end method

.method public final getPriceForDisplay()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPriceForDisplayTemplate()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplayTemplate:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getProrationMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->prorationMode:I

    .line 2
    .line 3
    return p0
.end method

.method public final getReplacementMode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->replacementMode:I

    .line 2
    .line 3
    return p0
.end method

.method public final getSkuId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->skuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isFamily()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isFamily:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isStudent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final setBuyParams(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->buyParams:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setFamily(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isFamily:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->id:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setLocalizedIntroOfferPeriod(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->localizedIntroOfferPeriod:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setOfferType(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->offerType:I

    .line 2
    .line 3
    return-void
.end method

.method public final setPriceForDisplay(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplay:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setPriceForDisplayTemplate(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplayTemplate:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setProrationMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->prorationMode:I

    .line 2
    .line 3
    return-void
.end method

.method public final setReplacementMode(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->replacementMode:I

    .line 2
    .line 3
    return-void
.end method

.method public final setSkuId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->skuId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setStudent(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setTitle(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->title:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->title:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->skuId:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->priceForDisplay:Ljava/lang/String;

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isFamily:Z

    .line 8
    .line 9
    iget-boolean v4, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->isStudent:Z

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceOffer;->buyParams:Ljava/lang/String;

    .line 12
    .line 13
    const-string v5, "CommerceOffer(title="

    .line 14
    .line 15
    const-string v6, ", skuId="

    .line 16
    .line 17
    const-string v7, ", priceForDisplay="

    .line 18
    .line 19
    invoke-static {v5, v0, v6, v1, v7}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v1, ", isFamily="

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v1, ", isStudent="

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v1, ", buyParams="

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string p0, ")"

    .line 51
    .line 52
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method
