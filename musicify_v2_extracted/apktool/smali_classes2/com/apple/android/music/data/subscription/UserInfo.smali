.class public final Lcom/apple/android/music/data/subscription/UserInfo;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/os/Parcelable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/subscription/UserInfo$$serializer;,
        Lcom/apple/android/music/data/subscription/UserInfo$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0007\u0018\u0000 &2\u00020\u0001:\u0002\'&B1\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tB=\u0008\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c\u00a2\u0006\u0004\u0008\u0008\u0010\u000eJ\'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u001f\u001a\u0004\u0008\u0003\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\u001f\u001a\u0004\u0008\u0004\u0010 R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u001f\u001a\u0004\u0008\u0005\u0010 R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0007\u0010!\u0012\u0004\u0008$\u0010%\u001a\u0004\u0008\"\u0010#\u00a8\u0006("
    }
    d2 = {
        "Lcom/apple/android/music/data/subscription/UserInfo;",
        "Landroid/os/Parcelable;",
        "",
        "isEligibleForFreeTrial",
        "isStudent",
        "isValidStudent",
        "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;",
        "partnerSubscriptionInfo",
        "<init>",
        "(ZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(IZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$SV_DataModel_release",
        "(Lcom/apple/android/music/data/subscription/UserInfo;Lek/b;Ldk/e;)V",
        "write$Self",
        "Landroid/os/Parcel;",
        "dest",
        "flags",
        "writeToParcel",
        "(Landroid/os/Parcel;I)V",
        "describeContents",
        "()I",
        "Z",
        "()Z",
        "Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;",
        "getPartnerSubscriptionInfo",
        "()Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;",
        "getPartnerSubscriptionInfo$annotations",
        "()V",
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
            "Lcom/apple/android/music/data/subscription/UserInfo;",
            ">;"
        }
    .end annotation
.end field

.field public static final Companion:Lcom/apple/android/music/data/subscription/UserInfo$Companion;


# instance fields
.field private final isEligibleForFreeTrial:Z

.field private final isStudent:Z

.field private final isValidStudent:Z

.field private final partnerSubscriptionInfo:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/subscription/UserInfo$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/subscription/UserInfo$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/subscription/UserInfo;->Companion:Lcom/apple/android/music/data/subscription/UserInfo$Companion;

    .line 8
    .line 9
    new-instance v0, Lcom/apple/android/music/data/subscription/UserInfo$Creator;

    .line 10
    .line 11
    invoke-direct {v0}, Lcom/apple/android/music/data/subscription/UserInfo$Creator;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/apple/android/music/data/subscription/UserInfo;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 15
    .line 16
    return-void
.end method

.method public constructor <init>()V
    .locals 7

    .line 1
    const/16 v5, 0xf

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lcom/apple/android/music/data/subscription/UserInfo;-><init>(ZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(IZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p6, p1, 0x1

    const/4 v0, 0x0

    if-nez p6, :cond_0

    iput-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isEligibleForFreeTrial:Z

    goto :goto_0

    :cond_0
    iput-boolean p2, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isEligibleForFreeTrial:Z

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isStudent:Z

    goto :goto_1

    :cond_1
    iput-boolean p3, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isStudent:Z

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isValidStudent:Z

    goto :goto_2

    :cond_2
    iput-boolean p4, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isValidStudent:Z

    :goto_2
    and-int/lit8 p1, p1, 0x8

    if-nez p1, :cond_3

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/apple/android/music/data/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    return-void

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/data/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    return-void
.end method

.method public constructor <init>(ZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 5
    iput-boolean p2, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isStudent:Z

    .line 6
    iput-boolean p3, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isValidStudent:Z

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/data/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    return-void
.end method

.method public synthetic constructor <init>(ZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p6, p5, 0x1

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    move p2, v0

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    move p3, v0

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    const/4 p4, 0x0

    .line 8
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/android/music/data/subscription/UserInfo;-><init>(ZZZLcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;)V

    return-void
.end method

.method public static synthetic getPartnerSubscriptionInfo$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$SV_DataModel_release(Lcom/apple/android/music/data/subscription/UserInfo;Lek/b;Ldk/e;)V
    .locals 2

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
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_2
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isStudent:Z

    .line 26
    .line 27
    if-eqz v0, :cond_3

    .line 28
    .line 29
    :goto_1
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isStudent:Z

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 33
    .line 34
    .line 35
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_4
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isValidStudent:Z

    .line 43
    .line 44
    if-eqz v0, :cond_5

    .line 45
    .line 46
    :goto_2
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isValidStudent:Z

    .line 47
    .line 48
    const/4 v1, 0x2

    .line 49
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 50
    .line 51
    .line 52
    :cond_5
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_6

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_6
    iget-object v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    .line 60
    .line 61
    if-eqz v0, :cond_7

    .line 62
    .line 63
    :goto_3
    sget-object v0, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$$serializer;->INSTANCE:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo$$serializer;

    .line 64
    .line 65
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    .line 66
    .line 67
    const/4 v1, 0x3

    .line 68
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_7
    return-void
.end method


# virtual methods
.method public final describeContents()I
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final getPartnerSubscriptionInfo()Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isEligibleForFreeTrial()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isStudent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isValidStudent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isValidStudent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 1

    .line 1
    const-string v0, "dest"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isEligibleForFreeTrial:Z

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 9
    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isStudent:Z

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    .line 15
    .line 16
    iget-boolean v0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->isValidStudent:Z

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lcom/apple/android/music/data/subscription/UserInfo;->partnerSubscriptionInfo:Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;

    .line 22
    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    const/4 p0, 0x0

    .line 26
    invoke-virtual {p1, p0}, Landroid/os/Parcel;->writeInt(I)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_0
    const/4 v0, 0x1

    .line 31
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/data/subscription/PartnerSubscriptionInfo;->writeToParcel(Landroid/os/Parcel;I)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
