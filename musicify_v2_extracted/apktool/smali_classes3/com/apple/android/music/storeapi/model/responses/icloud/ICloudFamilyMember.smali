.class public final Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$$serializer;,
        Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u001f\u0008\u0087\u0008\u0018\u0000 \\2\u00020\u0001:\u0002]\\B\u00b5\u0001\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u0012\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e\u0012\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000e\u0012\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u000e\u0012\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0010\u0008\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015\u00a2\u0006\u0004\u0008\u0017\u0010\u0018B\u00ab\u0001\u0008\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0013\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u000e\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u0017\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008!\u0010 J\u0010\u0010\"\u001a\u00020\u0007H\u00c6\u0003\u00a2\u0006\u0004\u0008\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008$\u0010 J\u0012\u0010%\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008%\u0010 J\u0012\u0010&\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008&\u0010 J\u0012\u0010\'\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\'\u0010 J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008(\u0010 J\u0010\u0010)\u001a\u00020\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008)\u0010*J\u0010\u0010+\u001a\u00020\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008+\u0010*J\u0010\u0010,\u001a\u00020\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008,\u0010*J\u0010\u0010-\u001a\u00020\u000eH\u00c6\u0003\u00a2\u0006\u0004\u0008-\u0010*J\u0010\u0010.\u001a\u00020\u0013H\u00c6\u0003\u00a2\u0006\u0004\u0008.\u0010/J\u0018\u00100\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015H\u00c6\u0003\u00a2\u0006\u0004\u00080\u00101J\u00be\u0001\u00102\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\n\u0008\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u000c\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0012\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u00132\u0010\u0008\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015H\u00c6\u0001\u00a2\u0006\u0004\u00082\u00103J\u0010\u00104\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\u00084\u0010 J\u0010\u00105\u001a\u00020\u0013H\u00d6\u0001\u00a2\u0006\u0004\u00085\u0010/J\u001a\u00108\u001a\u00020\u000e2\u0008\u00107\u001a\u0004\u0018\u000106H\u00d6\u0003\u00a2\u0006\u0004\u00088\u00109J\'\u0010B\u001a\u00020?2\u0006\u0010:\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=H\u0001\u00a2\u0006\u0004\u0008@\u0010AR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010C\u001a\u0004\u0008D\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010E\u001a\u0004\u0008F\u0010 R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010E\u001a\u0004\u0008G\u0010 R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010H\u001a\u0004\u0008I\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010E\u001a\u0004\u0008J\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010E\u001a\u0004\u0008K\u0010 R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010E\u001a\u0004\u0008L\u0010 R\u0019\u0010\u000c\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010E\u001a\u0004\u0008M\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010E\u001a\u0004\u0008N\u0010 R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010O\u001a\u0004\u0008P\u0010*\"\u0004\u0008Q\u0010RR\"\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010O\u001a\u0004\u0008S\u0010*\"\u0004\u0008T\u0010RR\u0017\u0010\u0011\u001a\u00020\u000e8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010O\u001a\u0004\u0008U\u0010*R\"\u0010\u0012\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010O\u001a\u0004\u0008V\u0010*\"\u0004\u0008W\u0010RR\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010X\u001a\u0004\u0008Y\u0010/R\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00158\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010Z\u001a\u0004\u0008[\u00101\u00a8\u0006^"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
        "Ljava/io/Serializable;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;",
        "ageClassification",
        "",
        "appleId",
        "appleIdForPurchases",
        "",
        "dsid",
        "dsidForPurchases",
        "familyId",
        "firstName",
        "lastName",
        "originalInvitationEmail",
        "",
        "hasParentalPrivileges",
        "hasAskToBuyEnabled",
        "hasShareMyLocationEnabled",
        "hasSharePurchasesEnabled",
        "",
        "age",
        "",
        "shareMyLocationEnabledFamilyMembers",
        "<init>",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)V",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;Lfk/k0;)V",
        "component1",
        "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;",
        "component2",
        "()Ljava/lang/String;",
        "component3",
        "component4",
        "()J",
        "component5",
        "component6",
        "component7",
        "component8",
        "component9",
        "component10",
        "()Z",
        "component11",
        "component12",
        "component13",
        "component14",
        "()I",
        "component15",
        "()Ljava/util/List;",
        "copy",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
        "toString",
        "hashCode",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$StoreApi_musicRelease",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lek/b;Ldk/e;)V",
        "write$Self",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;",
        "getAgeClassification",
        "Ljava/lang/String;",
        "getAppleId",
        "getAppleIdForPurchases",
        "J",
        "getDsid",
        "getDsidForPurchases",
        "getFamilyId",
        "getFirstName",
        "getLastName",
        "getOriginalInvitationEmail",
        "Z",
        "getHasParentalPrivileges",
        "setHasParentalPrivileges",
        "(Z)V",
        "getHasAskToBuyEnabled",
        "setHasAskToBuyEnabled",
        "getHasShareMyLocationEnabled",
        "getHasSharePurchasesEnabled",
        "setHasSharePurchasesEnabled",
        "I",
        "getAge",
        "Ljava/util/List;",
        "getShareMyLocationEnabledFamilyMembers",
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

.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;


# instance fields
.field private final age:I

.field private final ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

.field private final appleId:Ljava/lang/String;

.field private final appleIdForPurchases:Ljava/lang/String;

.field private final dsid:J

.field private final dsidForPurchases:Ljava/lang/String;

.field private final familyId:Ljava/lang/String;

.field private final firstName:Ljava/lang/String;

.field private hasAskToBuyEnabled:Z

.field private hasParentalPrivileges:Z

.field private final hasShareMyLocationEnabled:Z

.field private hasSharePurchasesEnabled:Z

.field private final lastName:Ljava/lang/String;

.field private final originalInvitationEmail:Ljava/lang/String;

.field private final shareMyLocationEnabledFamilyMembers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember$Companion;

    .line 8
    .line 9
    const-string v0, "com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType"

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;->values()[Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-static {v0, v2}, LL0/a;->k(Ljava/lang/String;[Ljava/lang/Enum;)Lfk/y;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v2, Lfk/e;

    .line 20
    .line 21
    sget-object v3, Lfk/S;->a:Lfk/S;

    .line 22
    .line 23
    invoke-direct {v2, v3}, Lfk/e;-><init>(Lbk/c;)V

    .line 24
    .line 25
    .line 26
    const/16 v3, 0xf

    .line 27
    .line 28
    new-array v3, v3, [Lbk/c;

    .line 29
    .line 30
    const/4 v4, 0x0

    .line 31
    aput-object v0, v3, v4

    .line 32
    .line 33
    const/4 v0, 0x1

    .line 34
    aput-object v1, v3, v0

    .line 35
    .line 36
    const/4 v0, 0x2

    .line 37
    aput-object v1, v3, v0

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    aput-object v1, v3, v0

    .line 41
    .line 42
    const/4 v0, 0x4

    .line 43
    aput-object v1, v3, v0

    .line 44
    .line 45
    const/4 v0, 0x5

    .line 46
    aput-object v1, v3, v0

    .line 47
    .line 48
    const/4 v0, 0x6

    .line 49
    aput-object v1, v3, v0

    .line 50
    .line 51
    const/4 v0, 0x7

    .line 52
    aput-object v1, v3, v0

    .line 53
    .line 54
    const/16 v0, 0x8

    .line 55
    .line 56
    aput-object v1, v3, v0

    .line 57
    .line 58
    const/16 v0, 0x9

    .line 59
    .line 60
    aput-object v1, v3, v0

    .line 61
    .line 62
    const/16 v0, 0xa

    .line 63
    .line 64
    aput-object v1, v3, v0

    .line 65
    .line 66
    const/16 v0, 0xb

    .line 67
    .line 68
    aput-object v1, v3, v0

    .line 69
    .line 70
    const/16 v0, 0xc

    .line 71
    .line 72
    aput-object v1, v3, v0

    .line 73
    .line 74
    const/16 v0, 0xd

    .line 75
    .line 76
    aput-object v1, v3, v0

    .line 77
    .line 78
    const/16 v0, 0xe

    .line 79
    .line 80
    aput-object v2, v3, v0

    .line 81
    .line 82
    sput-object v3, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->$childSerializers:[Lbk/c;

    .line 83
    .line 84
    return-void
.end method

.method public constructor <init>()V
    .locals 19

    .line 1
    const/16 v17, 0x7fff

    const/16 v18, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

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

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v18}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;-><init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;Lfk/k0;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    const-wide/16 p2, 0x0

    iput-wide p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    goto :goto_3

    :cond_3
    iput-wide p5, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p7, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    goto :goto_5

    :cond_5
    iput-object p8, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    goto :goto_6

    :cond_6
    iput-object p9, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p10, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    goto :goto_8

    :cond_8
    iput-object p11, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    const/4 p3, 0x0

    if-nez p2, :cond_9

    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    goto :goto_9

    :cond_9
    iput-boolean p12, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    goto :goto_a

    :cond_a
    iput-boolean p13, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    :goto_a
    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    goto :goto_b

    :cond_b
    move/from16 p2, p14

    iput-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    :goto_b
    and-int/lit16 p2, p1, 0x1000

    if-nez p2, :cond_c

    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    goto :goto_c

    :cond_c
    move/from16 p2, p15

    iput-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    :goto_c
    and-int/lit16 p2, p1, 0x2000

    if-nez p2, :cond_d

    iput p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    goto :goto_d

    :cond_d
    move/from16 p2, p16

    iput p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    :goto_d
    and-int/lit16 p1, p1, 0x4000

    if-nez p1, :cond_e

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    return-void

    :cond_e
    move-object/from16 p1, p17

    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "ZZZZI",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    .line 7
    iput-wide p4, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    .line 8
    iput-object p6, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    .line 9
    iput-object p7, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    .line 10
    iput-object p8, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    .line 11
    iput-object p9, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    .line 12
    iput-object p10, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    .line 13
    iput-boolean p11, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 14
    iput-boolean p12, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 15
    iput-boolean p13, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    .line 16
    iput-boolean p14, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 17
    iput p15, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    move-object/from16 p1, p16

    .line 18
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;ILkotlin/jvm/internal/g;)V
    .locals 16

    move/from16 v0, p17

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

    const-wide/16 v5, 0x0

    goto :goto_3

    :cond_3
    move-wide/from16 v5, p4

    :goto_3
    and-int/lit8 v7, v0, 0x10

    if-eqz v7, :cond_4

    const/4 v7, 0x0

    goto :goto_4

    :cond_4
    move-object/from16 v7, p6

    :goto_4
    and-int/lit8 v8, v0, 0x20

    if-eqz v8, :cond_5

    const/4 v8, 0x0

    goto :goto_5

    :cond_5
    move-object/from16 v8, p7

    :goto_5
    and-int/lit8 v9, v0, 0x40

    if-eqz v9, :cond_6

    const/4 v9, 0x0

    goto :goto_6

    :cond_6
    move-object/from16 v9, p8

    :goto_6
    and-int/lit16 v10, v0, 0x80

    if-eqz v10, :cond_7

    const/4 v10, 0x0

    goto :goto_7

    :cond_7
    move-object/from16 v10, p9

    :goto_7
    and-int/lit16 v11, v0, 0x100

    if-eqz v11, :cond_8

    const/4 v11, 0x0

    goto :goto_8

    :cond_8
    move-object/from16 v11, p10

    :goto_8
    and-int/lit16 v12, v0, 0x200

    if-eqz v12, :cond_9

    const/4 v12, 0x0

    goto :goto_9

    :cond_9
    move/from16 v12, p11

    :goto_9
    and-int/lit16 v14, v0, 0x400

    if-eqz v14, :cond_a

    const/4 v14, 0x0

    goto :goto_a

    :cond_a
    move/from16 v14, p12

    :goto_a
    and-int/lit16 v15, v0, 0x800

    if-eqz v15, :cond_b

    const/4 v15, 0x0

    goto :goto_b

    :cond_b
    move/from16 v15, p13

    :goto_b
    and-int/lit16 v2, v0, 0x1000

    if-eqz v2, :cond_c

    const/4 v2, 0x0

    goto :goto_c

    :cond_c
    move/from16 v2, p14

    :goto_c
    and-int/lit16 v13, v0, 0x2000

    if-eqz v13, :cond_d

    const/4 v13, 0x0

    goto :goto_d

    :cond_d
    move/from16 v13, p15

    :goto_d
    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_e

    const/16 p17, 0x0

    :goto_e
    move-object/from16 p1, p0

    move-object/from16 p2, v1

    move/from16 p15, v2

    move-object/from16 p3, v3

    move-object/from16 p4, v4

    move-wide/from16 p5, v5

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move/from16 p12, v12

    move/from16 p16, v13

    move/from16 p13, v14

    move/from16 p14, v15

    goto :goto_f

    :cond_e
    move-object/from16 p17, p16

    goto :goto_e

    .line 19
    :goto_f
    invoke-direct/range {p1 .. p17}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;-><init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    move/from16 v1, p17

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-wide v5, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    goto :goto_3

    :cond_3
    move-wide/from16 v5, p4

    :goto_3
    and-int/lit8 v7, v1, 0x10

    if-eqz v7, :cond_4

    iget-object v7, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object/from16 v7, p6

    :goto_4
    and-int/lit8 v8, v1, 0x20

    if-eqz v8, :cond_5

    iget-object v8, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    goto :goto_5

    :cond_5
    move-object/from16 v8, p7

    :goto_5
    and-int/lit8 v9, v1, 0x40

    if-eqz v9, :cond_6

    iget-object v9, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    goto :goto_6

    :cond_6
    move-object/from16 v9, p8

    :goto_6
    and-int/lit16 v10, v1, 0x80

    if-eqz v10, :cond_7

    iget-object v10, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    goto :goto_7

    :cond_7
    move-object/from16 v10, p9

    :goto_7
    and-int/lit16 v11, v1, 0x100

    if-eqz v11, :cond_8

    iget-object v11, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    goto :goto_8

    :cond_8
    move-object/from16 v11, p10

    :goto_8
    and-int/lit16 v12, v1, 0x200

    if-eqz v12, :cond_9

    iget-boolean v12, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    goto :goto_9

    :cond_9
    move/from16 v12, p11

    :goto_9
    and-int/lit16 v13, v1, 0x400

    if-eqz v13, :cond_a

    iget-boolean v13, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    goto :goto_a

    :cond_a
    move/from16 v13, p12

    :goto_a
    and-int/lit16 v14, v1, 0x800

    if-eqz v14, :cond_b

    iget-boolean v14, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    goto :goto_b

    :cond_b
    move/from16 v14, p13

    :goto_b
    and-int/lit16 v15, v1, 0x1000

    if-eqz v15, :cond_c

    iget-boolean v15, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    goto :goto_c

    :cond_c
    move/from16 v15, p14

    :goto_c
    move-object/from16 p1, v2

    and-int/lit16 v2, v1, 0x2000

    if-eqz v2, :cond_d

    iget v2, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    goto :goto_d

    :cond_d
    move/from16 v2, p15

    :goto_d
    and-int/lit16 v1, v1, 0x4000

    if-eqz v1, :cond_e

    iget-object v1, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    move-object/from16 p17, v1

    :goto_e
    move-object/from16 p2, p1

    move-object/from16 p1, v0

    move/from16 p16, v2

    move-object/from16 p3, v3

    move-object/from16 p4, v4

    move-wide/from16 p5, v5

    move-object/from16 p7, v7

    move-object/from16 p8, v8

    move-object/from16 p9, v9

    move-object/from16 p10, v10

    move-object/from16 p11, v11

    move/from16 p12, v12

    move/from16 p13, v13

    move/from16 p14, v14

    move/from16 p15, v15

    goto :goto_f

    :cond_e
    move-object/from16 p17, p16

    goto :goto_e

    :goto_f
    invoke-virtual/range {p1 .. p17}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->copy(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic write$Self$StoreApi_musicRelease(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;Lek/b;Ldk/e;)V
    .locals 5

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    const/4 v1, 0x0

    .line 15
    aget-object v2, v0, v1

    .line 16
    .line 17
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 18
    .line 19
    invoke-interface {p1, p2, v1, v2, v3}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v1, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 53
    .line 54
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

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
    iget-wide v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    .line 68
    .line 69
    const-wide/16 v3, 0x0

    .line 70
    .line 71
    cmp-long v1, v1, v3

    .line 72
    .line 73
    if-eqz v1, :cond_7

    .line 74
    .line 75
    :goto_3
    iget-wide v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    .line 76
    .line 77
    const/4 v3, 0x3

    .line 78
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->S(Ldk/e;IJ)V

    .line 79
    .line 80
    .line 81
    :cond_7
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 82
    .line 83
    .line 84
    move-result v1

    .line 85
    if-eqz v1, :cond_8

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    .line 89
    .line 90
    if-eqz v1, :cond_9

    .line 91
    .line 92
    :goto_4
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 93
    .line 94
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    .line 95
    .line 96
    const/4 v3, 0x4

    .line 97
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    :cond_9
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    if-eqz v1, :cond_a

    .line 105
    .line 106
    goto :goto_5

    .line 107
    :cond_a
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v1, :cond_b

    .line 110
    .line 111
    :goto_5
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 112
    .line 113
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    .line 114
    .line 115
    const/4 v3, 0x5

    .line 116
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    :cond_b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_c

    .line 124
    .line 125
    goto :goto_6

    .line 126
    :cond_c
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    .line 127
    .line 128
    if-eqz v1, :cond_d

    .line 129
    .line 130
    :goto_6
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 131
    .line 132
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    .line 133
    .line 134
    const/4 v3, 0x6

    .line 135
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    :cond_d
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 139
    .line 140
    .line 141
    move-result v1

    .line 142
    if-eqz v1, :cond_e

    .line 143
    .line 144
    goto :goto_7

    .line 145
    :cond_e
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    .line 146
    .line 147
    if-eqz v1, :cond_f

    .line 148
    .line 149
    :goto_7
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 150
    .line 151
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    .line 152
    .line 153
    const/4 v3, 0x7

    .line 154
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 155
    .line 156
    .line 157
    :cond_f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_10

    .line 162
    .line 163
    goto :goto_8

    .line 164
    :cond_10
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    .line 165
    .line 166
    if-eqz v1, :cond_11

    .line 167
    .line 168
    :goto_8
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 169
    .line 170
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    .line 171
    .line 172
    const/16 v3, 0x8

    .line 173
    .line 174
    invoke-interface {p1, p2, v3, v1, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 175
    .line 176
    .line 177
    :cond_11
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    if-eqz v1, :cond_12

    .line 182
    .line 183
    goto :goto_9

    .line 184
    :cond_12
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 185
    .line 186
    if-eqz v1, :cond_13

    .line 187
    .line 188
    :goto_9
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 189
    .line 190
    const/16 v2, 0x9

    .line 191
    .line 192
    invoke-interface {p1, p2, v2, v1}, Lek/b;->y(Ldk/e;IZ)V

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
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 203
    .line 204
    if-eqz v1, :cond_15

    .line 205
    .line 206
    :goto_a
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 207
    .line 208
    const/16 v2, 0xa

    .line 209
    .line 210
    invoke-interface {p1, p2, v2, v1}, Lek/b;->y(Ldk/e;IZ)V

    .line 211
    .line 212
    .line 213
    :cond_15
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    if-eqz v1, :cond_16

    .line 218
    .line 219
    goto :goto_b

    .line 220
    :cond_16
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    .line 221
    .line 222
    if-eqz v1, :cond_17

    .line 223
    .line 224
    :goto_b
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    .line 225
    .line 226
    const/16 v2, 0xb

    .line 227
    .line 228
    invoke-interface {p1, p2, v2, v1}, Lek/b;->y(Ldk/e;IZ)V

    .line 229
    .line 230
    .line 231
    :cond_17
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    if-eqz v1, :cond_18

    .line 236
    .line 237
    goto :goto_c

    .line 238
    :cond_18
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 239
    .line 240
    if-eqz v1, :cond_19

    .line 241
    .line 242
    :goto_c
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 243
    .line 244
    const/16 v2, 0xc

    .line 245
    .line 246
    invoke-interface {p1, p2, v2, v1}, Lek/b;->y(Ldk/e;IZ)V

    .line 247
    .line 248
    .line 249
    :cond_19
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    if-eqz v1, :cond_1a

    .line 254
    .line 255
    goto :goto_d

    .line 256
    :cond_1a
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    .line 257
    .line 258
    if-eqz v1, :cond_1b

    .line 259
    .line 260
    :goto_d
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    .line 261
    .line 262
    const/16 v2, 0xd

    .line 263
    .line 264
    invoke-interface {p1, v2, v1, p2}, Lek/b;->Y(IILdk/e;)V

    .line 265
    .line 266
    .line 267
    :cond_1b
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 268
    .line 269
    .line 270
    move-result v1

    .line 271
    if-eqz v1, :cond_1c

    .line 272
    .line 273
    goto :goto_e

    .line 274
    :cond_1c
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    .line 275
    .line 276
    if-eqz v1, :cond_1d

    .line 277
    .line 278
    :goto_e
    const/16 v1, 0xe

    .line 279
    .line 280
    aget-object v0, v0, v1

    .line 281
    .line 282
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    .line 283
    .line 284
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 285
    .line 286
    .line 287
    :cond_1d
    return-void
.end method


# virtual methods
.method public final component1()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component10()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component11()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component12()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component13()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component14()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    .line 2
    .line 3
    return p0
.end method

.method public final component15()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component6()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component7()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component8()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component9()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "ZZZZI",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    move-wide/from16 v4, p4

    .line 10
    .line 11
    move-object/from16 v6, p6

    .line 12
    .line 13
    move-object/from16 v7, p7

    .line 14
    .line 15
    move-object/from16 v8, p8

    .line 16
    .line 17
    move-object/from16 v9, p9

    .line 18
    .line 19
    move-object/from16 v10, p10

    .line 20
    .line 21
    move/from16 v11, p11

    .line 22
    .line 23
    move/from16 v12, p12

    .line 24
    .line 25
    move/from16 v13, p13

    .line 26
    .line 27
    move/from16 v14, p14

    .line 28
    .line 29
    move/from16 v15, p15

    .line 30
    .line 31
    move-object/from16 v16, p16

    .line 32
    .line 33
    invoke-direct/range {v0 .. v16}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;-><init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZILjava/util/List;)V

    .line 34
    .line 35
    .line 36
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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-wide v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    .line 43
    .line 44
    iget-wide v5, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    .line 45
    .line 46
    cmp-long v1, v3, v5

    .line 47
    .line 48
    if-eqz v1, :cond_5

    .line 49
    .line 50
    return v2

    .line 51
    :cond_5
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    .line 52
    .line 53
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-nez v1, :cond_6

    .line 60
    .line 61
    return v2

    .line 62
    :cond_6
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    .line 65
    .line 66
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-nez v1, :cond_7

    .line 71
    .line 72
    return v2

    .line 73
    :cond_7
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    .line 74
    .line 75
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    .line 76
    .line 77
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-nez v1, :cond_8

    .line 82
    .line 83
    return v2

    .line 84
    :cond_8
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    .line 85
    .line 86
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    .line 87
    .line 88
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    if-nez v1, :cond_9

    .line 93
    .line 94
    return v2

    .line 95
    :cond_9
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    .line 96
    .line 97
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    .line 98
    .line 99
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    if-nez v1, :cond_a

    .line 104
    .line 105
    return v2

    .line 106
    :cond_a
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 107
    .line 108
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 109
    .line 110
    if-eq v1, v3, :cond_b

    .line 111
    .line 112
    return v2

    .line 113
    :cond_b
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 114
    .line 115
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 116
    .line 117
    if-eq v1, v3, :cond_c

    .line 118
    .line 119
    return v2

    .line 120
    :cond_c
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    .line 121
    .line 122
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    .line 123
    .line 124
    if-eq v1, v3, :cond_d

    .line 125
    .line 126
    return v2

    .line 127
    :cond_d
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 128
    .line 129
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 130
    .line 131
    if-eq v1, v3, :cond_e

    .line 132
    .line 133
    return v2

    .line 134
    :cond_e
    iget v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    .line 135
    .line 136
    iget v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    .line 137
    .line 138
    if-eq v1, v3, :cond_f

    .line 139
    .line 140
    return v2

    .line 141
    :cond_f
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    .line 142
    .line 143
    iget-object p1, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    .line 144
    .line 145
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-nez p0, :cond_10

    .line 150
    .line 151
    return v2

    .line 152
    :cond_10
    return v0
.end method

.method public final getAge()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    .line 2
    .line 3
    return p0
.end method

.method public final getAgeClassification()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAppleId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getAppleIdForPurchases()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDsid()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final getDsidForPurchases()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFamilyId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFirstName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getHasAskToBuyEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHasParentalPrivileges()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHasShareMyLocationEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getHasSharePurchasesEnabled()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getLastName()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getOriginalInvitationEmail()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getShareMyLocationEnabledFamilyMembers()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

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
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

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
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    move v3, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    :goto_1
    add-int/2addr v0, v3

    .line 26
    mul-int/2addr v0, v2

    .line 27
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    .line 28
    .line 29
    if-nez v3, :cond_2

    .line 30
    .line 31
    move v3, v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    :goto_2
    add-int/2addr v0, v3

    .line 38
    mul-int/2addr v0, v2

    .line 39
    iget-wide v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    .line 40
    .line 41
    invoke-static {v0, v2, v3, v4}, LF9/h;->b(IIJ)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    .line 46
    .line 47
    if-nez v3, :cond_3

    .line 48
    .line 49
    move v3, v1

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    :goto_3
    add-int/2addr v0, v3

    .line 56
    mul-int/2addr v0, v2

    .line 57
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    .line 58
    .line 59
    if-nez v3, :cond_4

    .line 60
    .line 61
    move v3, v1

    .line 62
    goto :goto_4

    .line 63
    :cond_4
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    :goto_4
    add-int/2addr v0, v3

    .line 68
    mul-int/2addr v0, v2

    .line 69
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    .line 70
    .line 71
    if-nez v3, :cond_5

    .line 72
    .line 73
    move v3, v1

    .line 74
    goto :goto_5

    .line 75
    :cond_5
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    :goto_5
    add-int/2addr v0, v3

    .line 80
    mul-int/2addr v0, v2

    .line 81
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    .line 82
    .line 83
    if-nez v3, :cond_6

    .line 84
    .line 85
    move v3, v1

    .line 86
    goto :goto_6

    .line 87
    :cond_6
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    :goto_6
    add-int/2addr v0, v3

    .line 92
    mul-int/2addr v0, v2

    .line 93
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    .line 94
    .line 95
    if-nez v3, :cond_7

    .line 96
    .line 97
    move v3, v1

    .line 98
    goto :goto_7

    .line 99
    :cond_7
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 100
    .line 101
    .line 102
    move-result v3

    .line 103
    :goto_7
    add-int/2addr v0, v3

    .line 104
    mul-int/2addr v0, v2

    .line 105
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 106
    .line 107
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 108
    .line 109
    .line 110
    move-result v0

    .line 111
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 112
    .line 113
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    .line 118
    .line 119
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 124
    .line 125
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    iget v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    .line 130
    .line 131
    invoke-static {v3, v0, v2}, LI/W;->a(III)I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    .line 136
    .line 137
    if-nez p0, :cond_8

    .line 138
    .line 139
    goto :goto_8

    .line 140
    :cond_8
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    :goto_8
    add-int/2addr v0, v1

    .line 145
    return v0
.end method

.method public final setHasAskToBuyEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHasParentalPrivileges(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setHasSharePurchasesEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->ageClassification:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberType;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleId:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->appleIdForPurchases:Ljava/lang/String;

    .line 8
    .line 9
    iget-wide v4, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsid:J

    .line 10
    .line 11
    iget-object v6, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->dsidForPurchases:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v7, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->familyId:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v8, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->firstName:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v9, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->lastName:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v10, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->originalInvitationEmail:Ljava/lang/String;

    .line 20
    .line 21
    iget-boolean v11, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasParentalPrivileges:Z

    .line 22
    .line 23
    iget-boolean v12, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasAskToBuyEnabled:Z

    .line 24
    .line 25
    iget-boolean v13, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasShareMyLocationEnabled:Z

    .line 26
    .line 27
    iget-boolean v14, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->hasSharePurchasesEnabled:Z

    .line 28
    .line 29
    iget v15, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->age:I

    .line 30
    .line 31
    iget-object v0, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;->shareMyLocationEnabledFamilyMembers:Ljava/util/List;

    .line 32
    .line 33
    move-object/from16 p0, v0

    .line 34
    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    move/from16 v16, v15

    .line 38
    .line 39
    const-string v15, "ICloudFamilyMember(ageClassification="

    .line 40
    .line 41
    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v1, ", appleId="

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v1, ", appleIdForPurchases="

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", dsid="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    const-string v1, ", dsidForPurchases="

    .line 72
    .line 73
    const-string v2, ", familyId="

    .line 74
    .line 75
    invoke-static {v0, v1, v6, v2, v7}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v1, ", firstName="

    .line 79
    .line 80
    const-string v2, ", lastName="

    .line 81
    .line 82
    invoke-static {v0, v1, v8, v2, v9}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    const-string v1, ", originalInvitationEmail="

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", hasParentalPrivileges="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    const-string v1, ", hasAskToBuyEnabled="

    .line 102
    .line 103
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v1, ", hasShareMyLocationEnabled="

    .line 110
    .line 111
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v1, ", hasSharePurchasesEnabled="

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    const-string v1, ", age="

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 128
    .line 129
    .line 130
    move/from16 v1, v16

    .line 131
    .line 132
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v1, ", shareMyLocationEnabledFamilyMembers="

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    move-object/from16 v1, p0

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 143
    .line 144
    .line 145
    const-string v1, ")"

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    return-object v0
.end method
