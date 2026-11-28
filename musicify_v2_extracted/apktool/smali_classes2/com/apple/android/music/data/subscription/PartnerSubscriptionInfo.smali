.class public final Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$$serializer;,
        Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0013\n\u0002\u0010\u0000\n\u0002\u0008\u000c\u0008\u0087\u0008\u0018\u0000 92\u00020\u0001:\u0002:9BG\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cBO\u0008\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0004\u0008\u000b\u0010\u0011J\'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\r\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\r\u00a2\u0006\u0004\u0008 \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008$\u0010#J\u0010\u0010%\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008%\u0010&J\u0010\u0010\'\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\'\u0010&J\u0010\u0010(\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010&J\u0010\u0010)\u001a\u00020\tH\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010*JP\u0010+\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\tH\u00c6\u0001\u00a2\u0006\u0004\u0008+\u0010,J\u0010\u0010-\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008-\u0010#J\u0010\u0010.\u001a\u00020\rH\u00d6\u0001\u00a2\u0006\u0004\u0008.\u0010!J\u001a\u00101\u001a\u00020\u00052\u0008\u00100\u001a\u0004\u0018\u00010/H\u00d6\u0003\u00a2\u0006\u0004\u00081\u00102R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u00103\u001a\u0004\u00084\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u00103\u001a\u0004\u00085\u0010#R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u00106\u001a\u0004\u0008\u0006\u0010&R\u0017\u0010\u0007\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0007\u00106\u001a\u0004\u0008\u0007\u0010&R\u0017\u0010\u0008\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u00106\u001a\u0004\u0008\u0008\u0010&R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u00107\u001a\u0004\u00088\u0010*\u00a8\u0006;"
    }
    d2 = {
        "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;",
        "Landroid/os/Parcelable;",
        "",
        "currentSkuId",
        "renewingSkuId",
        "",
        "isAutoRenewing",
        "isActive",
        "isOnFreeTrial",
        "",
        "expireDateMillis",
        "<init>",
        "(Ljava/lang/String;Ljava/lang/String;ZZZJ)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;ZZZJLfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_DataModel_release",
        "(Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;Lek/b;Ldk/e;)V",
        "write$Self",
        "Landroid/os/Parcel;",
        "dest",
        "flags",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "describeContents",
        "()I",
        "component1",
        "()Ljava/lang/String;",
        "component2",
        "component3",
        "()Z",
        "component4",
        "component5",
        "component6",
        "()J",
        "copy",
        "(Ljava/lang/String;Ljava/lang/String;ZZZJ)Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;",
        "toString",
        "hashCode",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/String;",
        "getCurrentSkuId",
        "getRenewingSkuId",
        "Z",
        "J",
        "getExpireDateMillis",
        "Companion",
        "$serializer",
        "SV_DataModel_release"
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
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$Companion;


# instance fields
.field private final currentSkuId:Ljava/lang/String;

.field private final expireDateMillis:J

.field private final isActive:Z

.field private final isAutoRenewing:Z

.field private final isOnFreeTrial:Z

.field private final renewingSkuId:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->Companion:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$Companion;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$Creator;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$Creator;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 10

    .line 1
    const/16 v8, 0x3f

    const/4 v9, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v9}, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZJILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;ZZZJLfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p9, p1, 0x1

    const/4 v0, 0x0

    if-nez p9, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    const/4 p3, 0x0

    if-nez p2, :cond_2

    iput-boolean p3, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    goto :goto_2

    :cond_2
    iput-boolean p4, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-boolean p3, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    goto :goto_3

    :cond_3
    iput-boolean p5, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-boolean p3, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    goto :goto_4

    :cond_4
    iput-boolean p6, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    :goto_4
    and-int/lit8 p1, p1, 0x20

    if-nez p1, :cond_5

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    return-void

    :cond_5
    iput-wide p7, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ZZZJ)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 6
    iput-boolean p3, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 7
    iput-boolean p4, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 8
    iput-boolean p5, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 9
    iput-wide p6, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;ZZZJILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p9, p8, 0x1

    const/4 v0, 0x0

    if-eqz p9, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p9, p8, 0x4

    const/4 v0, 0x0

    if-eqz p9, :cond_2

    move p3, v0

    :cond_2
    and-int/lit8 p9, p8, 0x8

    if-eqz p9, :cond_3

    move p4, v0

    :cond_3
    and-int/lit8 p9, p8, 0x10

    if-eqz p9, :cond_4

    move p5, v0

    :cond_4
    and-int/lit8 p8, p8, 0x20

    if-eqz p8, :cond_5

    const-wide/16 p6, 0x0

    .line 10
    :cond_5
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZJ)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;Ljava/lang/String;Ljava/lang/String;ZZZJILjava/lang/Object;)Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;
    .locals 0

    .line 1
    and-int/lit8 p9, p8, 0x1

    .line 2
    .line 3
    if-eqz p9, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x2

    .line 8
    .line 9
    if-eqz p9, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x4

    .line 14
    .line 15
    if-eqz p9, :cond_2

    .line 16
    .line 17
    iget-boolean p3, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p9, p8, 0x8

    .line 20
    .line 21
    if-eqz p9, :cond_3

    .line 22
    .line 23
    iget-boolean p4, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p9, p8, 0x10

    .line 26
    .line 27
    if-eqz p9, :cond_4

    .line 28
    .line 29
    iget-boolean p5, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p8, p8, 0x20

    .line 32
    .line 33
    if-eqz p8, :cond_5

    .line 34
    .line 35
    iget-wide p6, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 36
    .line 37
    :cond_5
    move-wide p8, p6

    .line 38
    move p6, p4

    .line 39
    move p7, p5

    .line 40
    move-object p4, p2

    .line 41
    move p5, p3

    .line 42
    move-object p2, p0

    .line 43
    move-object p3, p1

    .line 44
    invoke-virtual/range {p2 .. p9}, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->copy(Ljava/lang/String;Ljava/lang/String;ZZZJ)Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public static final synthetic write$Self$SV_DataModel_release(Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;Lek/b;Ldk/e;)V
    .locals 4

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
    iget-object v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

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
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 47
    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    :goto_2
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 51
    .line 52
    const/4 v1, 0x2

    .line 53
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 54
    .line 55
    .line 56
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_6

    .line 61
    .line 62
    goto :goto_3

    .line 63
    :cond_6
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 64
    .line 65
    if-eqz v0, :cond_7

    .line 66
    .line 67
    :goto_3
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 68
    .line 69
    const/4 v1, 0x3

    .line 70
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 71
    .line 72
    .line 73
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_8

    .line 78
    .line 79
    goto :goto_4

    .line 80
    :cond_8
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 81
    .line 82
    if-eqz v0, :cond_9

    .line 83
    .line 84
    :goto_4
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 85
    .line 86
    const/4 v1, 0x4

    .line 87
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 88
    .line 89
    .line 90
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_a

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_a
    iget-wide v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 98
    .line 99
    const-wide/16 v2, 0x0

    .line 100
    .line 101
    cmp-long v0, v0, v2

    .line 102
    .line 103
    if-eqz v0, :cond_b

    .line 104
    .line 105
    :goto_5
    iget-wide v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 106
    .line 107
    const/4 p0, 0x5

    .line 108
    invoke-interface {p1, p2, p0, v0, v1}, Lek/b;->S(Ldk/e;IJ)V

    .line 109
    .line 110
    .line 111
    :cond_b
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component4()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component5()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component6()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final copy(Ljava/lang/String;Ljava/lang/String;ZZZJ)Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p7}, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZJ)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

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
    check-cast p1, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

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
    iget-boolean v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 36
    .line 37
    iget-boolean v3, p1, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 38
    .line 39
    if-eq v1, v3, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 43
    .line 44
    iget-boolean v3, p1, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 45
    .line 46
    if-eq v1, v3, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    iget-boolean v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 50
    .line 51
    iget-boolean v3, p1, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 52
    .line 53
    if-eq v1, v3, :cond_6

    .line 54
    .line 55
    return v2

    .line 56
    :cond_6
    iget-wide v3, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 57
    .line 58
    iget-wide p0, p1, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 59
    .line 60
    cmp-long p0, v3, p0

    .line 61
    .line 62
    if-eqz p0, :cond_7

    .line 63
    .line 64
    return v2

    .line 65
    :cond_7
    return v0
.end method

.method public final getCurrentSkuId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getExpireDateMillis()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getRenewingSkuId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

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
    iget-object v3, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    :goto_1
    add-int/2addr v0, v1

    .line 25
    mul-int/2addr v0, v2

    .line 26
    iget-boolean v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 27
    .line 28
    invoke-static {v0, v2, v1}, LF9/j;->b(IIZ)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget-boolean v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 33
    .line 34
    invoke-static {v0, v2, v1}, LF9/j;->b(IIZ)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget-boolean v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 39
    .line 40
    invoke-static {v0, v2, v1}, LF9/j;->b(IIZ)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    iget-wide v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 45
    .line 46
    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    add-int/2addr p0, v0

    .line 51
    return p0
.end method

.method public final isActive()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isAutoRenewing()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isOnFreeTrial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 8
    .line 9
    iget-boolean v4, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 10
    .line 11
    iget-wide v5, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 12
    .line 13
    const-string p0, "PartnerSubscriptionInfo(currentSkuId="

    .line 14
    .line 15
    const-string v7, ", renewingSkuId="

    .line 16
    .line 17
    const-string v8, ", isAutoRenewing="

    .line 18
    .line 19
    invoke-static {p0, v0, v7, v1, v8}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, ", isActive="

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, ", isOnFreeTrial="

    .line 35
    .line 36
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v0, ", expireDateMillis="

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v0, ")"

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 2

    .line 1
    const-string p2, "dest"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->currentSkuId:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->renewingSkuId:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-boolean p2, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isAutoRenewing:Z

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget-boolean p2, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isActive:Z

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 24
    .line 25
    .line 26
    iget-boolean p2, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->isOnFreeTrial:Z

    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 29
    .line 30
    .line 31
    iget-wide v0, p0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->expireDateMillis:J

    .line 32
    .line 33
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
