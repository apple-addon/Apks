.class public final Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$$serializer;,
        Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008&\u0008\u0007\u0018\u0000 F2\u00020\u0001:\u0002GFB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003B\u00c1\u0001\u0008\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0004\u0008\u0002\u0010\u001cJ\'\u0010%\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020\"2\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008*\u0010+R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0007\u0010,\u0012\u0004\u0008-\u0010\u0003R\u001e\u0010\u0008\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010,\u0012\u0004\u0008.\u0010\u0003R\u001e\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\t\u0010,\u0012\u0004\u0008/\u0010\u0003R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\n\u0010,\u0012\u0004\u00080\u0010\u0003R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010,\u0012\u0004\u00081\u0010\u0003R\u001e\u0010\u000c\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010,\u0012\u0004\u00082\u0010\u0003R\u001e\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\r\u0010,\u0012\u0004\u00083\u0010\u0003R\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010,\u0012\u0004\u00084\u0010\u0003R\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010,\u0012\u0004\u00085\u0010\u0003R\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010,\u0012\u0004\u00086\u0010\u0003R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010,\u0012\u0004\u00087\u0010\u0003R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010,\u0012\u0004\u00088\u0010\u0003R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0083\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0014\u00109\u0012\u0004\u0008:\u0010\u0003R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0015\u00109\u0012\u0004\u0008;\u0010\u0003R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010,\u0012\u0004\u0008<\u0010\u0003R(\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0018\u0010=\u0012\u0004\u0008B\u0010\u0003\u001a\u0004\u0008>\u0010?\"\u0004\u0008@\u0010AR(\u0010\u0019\u001a\u00020\u00178\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0018\n\u0004\u0008\u0019\u0010=\u0012\u0004\u0008D\u0010\u0003\u001a\u0004\u0008\u0019\u0010?\"\u0004\u0008C\u0010AR\u0011\u0010E\u001a\u00020\u00178F\u00a2\u0006\u0006\u001a\u0004\u0008E\u0010?\u00a8\u0006H"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;",
        "Ljava/io/Serializable;",
        "<init>",
        "()V",
        "",
        "seen0",
        "",
        "appleId",
        "password",
        "firstName",
        "lastName",
        "birthday",
        "securityQuestionSelector1",
        "securityAnswerField1",
        "securityQuestionSelector2",
        "securityAnswerField2",
        "securityQuestionSelector3",
        "securityAnswerField3",
        "tosVersion",
        "",
        "iTunesTosVersion",
        "parentalConsentTermsVersion",
        "securityToken",
        "",
        "shareMyLocationEnabledDefault",
        "isAskToBuy",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZZLfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$StoreApi_musicRelease",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lek/b;Ldk/e;)V",
        "write$Self",
        "setiTunesTosVersion",
        "(Ljava/lang/Long;)V",
        "getiTunesTosVersion",
        "()Ljava/lang/Long;",
        "toString",
        "()Ljava/lang/String;",
        "Ljava/lang/String;",
        "getAppleId$annotations",
        "getPassword$annotations",
        "getFirstName$annotations",
        "getLastName$annotations",
        "getBirthday$annotations",
        "getSecurityQuestionSelector1$annotations",
        "getSecurityAnswerField1$annotations",
        "getSecurityQuestionSelector2$annotations",
        "getSecurityAnswerField2$annotations",
        "getSecurityQuestionSelector3$annotations",
        "getSecurityAnswerField3$annotations",
        "getTosVersion$annotations",
        "Ljava/lang/Long;",
        "getITunesTosVersion$annotations",
        "getParentalConsentTermsVersion$annotations",
        "getSecurityToken$annotations",
        "Z",
        "getShareMyLocationEnabledDefault",
        "()Z",
        "setShareMyLocationEnabledDefault",
        "(Z)V",
        "getShareMyLocationEnabledDefault$annotations",
        "setAskToBuy",
        "isAskToBuy$annotations",
        "isUnder13",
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;


# instance fields
.field public appleId:Ljava/lang/String;

.field public birthday:Ljava/lang/String;

.field public firstName:Ljava/lang/String;

.field private iTunesTosVersion:Ljava/lang/Long;

.field private isAskToBuy:Z

.field public lastName:Ljava/lang/String;

.field public parentalConsentTermsVersion:Ljava/lang/Long;

.field public password:Ljava/lang/String;

.field public securityAnswerField1:Ljava/lang/String;

.field public securityAnswerField2:Ljava/lang/String;

.field public securityAnswerField3:Ljava/lang/String;

.field public securityQuestionSelector1:Ljava/lang/String;

.field public securityQuestionSelector2:Ljava/lang/String;

.field public securityQuestionSelector3:Ljava/lang/String;

.field public securityToken:Ljava/lang/String;

.field private shareMyLocationEnabledDefault:Z

.field public tosVersion:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount$Companion;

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

.method public synthetic constructor <init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;ZZLfk/k0;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    if-nez v0, :cond_0

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->appleId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->appleId:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->password:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->password:Ljava/lang/String;

    :goto_1
    and-int/lit8 p2, p1, 0x4

    if-nez p2, :cond_2

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->firstName:Ljava/lang/String;

    goto :goto_2

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->firstName:Ljava/lang/String;

    :goto_2
    and-int/lit8 p2, p1, 0x8

    if-nez p2, :cond_3

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->lastName:Ljava/lang/String;

    goto :goto_3

    :cond_3
    iput-object p5, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->lastName:Ljava/lang/String;

    :goto_3
    and-int/lit8 p2, p1, 0x10

    if-nez p2, :cond_4

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->birthday:Ljava/lang/String;

    goto :goto_4

    :cond_4
    iput-object p6, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->birthday:Ljava/lang/String;

    :goto_4
    and-int/lit8 p2, p1, 0x20

    if-nez p2, :cond_5

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector1:Ljava/lang/String;

    goto :goto_5

    :cond_5
    iput-object p7, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector1:Ljava/lang/String;

    :goto_5
    and-int/lit8 p2, p1, 0x40

    if-nez p2, :cond_6

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField1:Ljava/lang/String;

    goto :goto_6

    :cond_6
    iput-object p8, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField1:Ljava/lang/String;

    :goto_6
    and-int/lit16 p2, p1, 0x80

    if-nez p2, :cond_7

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector2:Ljava/lang/String;

    goto :goto_7

    :cond_7
    iput-object p9, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector2:Ljava/lang/String;

    :goto_7
    and-int/lit16 p2, p1, 0x100

    if-nez p2, :cond_8

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField2:Ljava/lang/String;

    goto :goto_8

    :cond_8
    iput-object p10, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField2:Ljava/lang/String;

    :goto_8
    and-int/lit16 p2, p1, 0x200

    if-nez p2, :cond_9

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector3:Ljava/lang/String;

    goto :goto_9

    :cond_9
    iput-object p11, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector3:Ljava/lang/String;

    :goto_9
    and-int/lit16 p2, p1, 0x400

    if-nez p2, :cond_a

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField3:Ljava/lang/String;

    goto :goto_a

    :cond_a
    iput-object p12, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField3:Ljava/lang/String;

    :goto_a
    and-int/lit16 p2, p1, 0x800

    if-nez p2, :cond_b

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->tosVersion:Ljava/lang/String;

    goto :goto_b

    :cond_b
    iput-object p13, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->tosVersion:Ljava/lang/String;

    :goto_b
    and-int/lit16 p2, p1, 0x1000

    if-nez p2, :cond_c

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->iTunesTosVersion:Ljava/lang/Long;

    goto :goto_c

    :cond_c
    move-object/from16 p2, p14

    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->iTunesTosVersion:Ljava/lang/Long;

    :goto_c
    and-int/lit16 p2, p1, 0x2000

    if-nez p2, :cond_d

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->parentalConsentTermsVersion:Ljava/lang/Long;

    goto :goto_d

    :cond_d
    move-object/from16 p2, p15

    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->parentalConsentTermsVersion:Ljava/lang/Long;

    :goto_d
    and-int/lit16 p2, p1, 0x4000

    if-nez p2, :cond_e

    iput-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityToken:Ljava/lang/String;

    goto :goto_e

    :cond_e
    move-object/from16 p2, p16

    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityToken:Ljava/lang/String;

    :goto_e
    const p2, 0x8000

    and-int/2addr p2, p1

    const/4 p3, 0x0

    if-nez p2, :cond_f

    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->shareMyLocationEnabledDefault:Z

    goto :goto_f

    :cond_f
    move/from16 p2, p17

    iput-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->shareMyLocationEnabledDefault:Z

    :goto_f
    const/high16 p2, 0x10000

    and-int/2addr p1, p2

    if-nez p1, :cond_10

    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->isAskToBuy:Z

    return-void

    :cond_10
    move/from16 p1, p18

    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->isAskToBuy:Z

    return-void
.end method

.method public static synthetic getAppleId$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getBirthday$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getFirstName$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method private static synthetic getITunesTosVersion$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getLastName$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getParentalConsentTermsVersion$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getPassword$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSecurityAnswerField1$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSecurityAnswerField2$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSecurityAnswerField3$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSecurityQuestionSelector1$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSecurityQuestionSelector2$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSecurityQuestionSelector3$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getSecurityToken$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getShareMyLocationEnabledDefault$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getTosVersion$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic isAskToBuy$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$StoreApi_musicRelease(Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;Lek/b;Ldk/e;)V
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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->appleId:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    :goto_0
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 13
    .line 14
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->appleId:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->password:Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :goto_1
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 32
    .line 33
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->password:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->firstName:Ljava/lang/String;

    .line 47
    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->firstName:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->lastName:Ljava/lang/String;

    .line 66
    .line 67
    if-eqz v0, :cond_7

    .line 68
    .line 69
    :goto_3
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 70
    .line 71
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->lastName:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->birthday:Ljava/lang/String;

    .line 85
    .line 86
    if-eqz v0, :cond_9

    .line 87
    .line 88
    :goto_4
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 89
    .line 90
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->birthday:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector1:Ljava/lang/String;

    .line 104
    .line 105
    if-eqz v0, :cond_b

    .line 106
    .line 107
    :goto_5
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 108
    .line 109
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector1:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField1:Ljava/lang/String;

    .line 123
    .line 124
    if-eqz v0, :cond_d

    .line 125
    .line 126
    :goto_6
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 127
    .line 128
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField1:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector2:Ljava/lang/String;

    .line 142
    .line 143
    if-eqz v0, :cond_f

    .line 144
    .line 145
    :goto_7
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 146
    .line 147
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector2:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField2:Ljava/lang/String;

    .line 161
    .line 162
    if-eqz v0, :cond_11

    .line 163
    .line 164
    :goto_8
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 165
    .line 166
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField2:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector3:Ljava/lang/String;

    .line 181
    .line 182
    if-eqz v0, :cond_13

    .line 183
    .line 184
    :goto_9
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 185
    .line 186
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector3:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField3:Ljava/lang/String;

    .line 201
    .line 202
    if-eqz v0, :cond_15

    .line 203
    .line 204
    :goto_a
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 205
    .line 206
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField3:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->tosVersion:Ljava/lang/String;

    .line 221
    .line 222
    if-eqz v0, :cond_17

    .line 223
    .line 224
    :goto_b
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 225
    .line 226
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->tosVersion:Ljava/lang/String;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->iTunesTosVersion:Ljava/lang/Long;

    .line 241
    .line 242
    if-eqz v0, :cond_19

    .line 243
    .line 244
    :goto_c
    sget-object v0, Lfk/S;->a:Lfk/S;

    .line 245
    .line 246
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->iTunesTosVersion:Ljava/lang/Long;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->parentalConsentTermsVersion:Ljava/lang/Long;

    .line 261
    .line 262
    if-eqz v0, :cond_1b

    .line 263
    .line 264
    :goto_d
    sget-object v0, Lfk/S;->a:Lfk/S;

    .line 265
    .line 266
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->parentalConsentTermsVersion:Ljava/lang/Long;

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
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityToken:Ljava/lang/String;

    .line 281
    .line 282
    if-eqz v0, :cond_1d

    .line 283
    .line 284
    :goto_e
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 285
    .line 286
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityToken:Ljava/lang/String;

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
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->shareMyLocationEnabledDefault:Z

    .line 301
    .line 302
    if-eqz v0, :cond_1f

    .line 303
    .line 304
    :goto_f
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->shareMyLocationEnabledDefault:Z

    .line 305
    .line 306
    const/16 v1, 0xf

    .line 307
    .line 308
    invoke-interface {p1, p2, v1, v0}, Lek/b;->y(Ldk/e;IZ)V

    .line 309
    .line 310
    .line 311
    :cond_1f
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 312
    .line 313
    .line 314
    move-result v0

    .line 315
    if-eqz v0, :cond_20

    .line 316
    .line 317
    goto :goto_10

    .line 318
    :cond_20
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->isAskToBuy:Z

    .line 319
    .line 320
    if-eqz v0, :cond_21

    .line 321
    .line 322
    :goto_10
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->isAskToBuy:Z

    .line 323
    .line 324
    const/16 v0, 0x10

    .line 325
    .line 326
    invoke-interface {p1, p2, v0, p0}, Lek/b;->y(Ldk/e;IZ)V

    .line 327
    .line 328
    .line 329
    :cond_21
    return-void
.end method


# virtual methods
.method public final getShareMyLocationEnabledDefault()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->shareMyLocationEnabledDefault:Z

    .line 2
    .line 3
    return p0
.end method

.method public final getiTunesTosVersion()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->iTunesTosVersion:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isAskToBuy()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->isAskToBuy:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isUnder13()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final setAskToBuy(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->isAskToBuy:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setShareMyLocationEnabledDefault(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->shareMyLocationEnabledDefault:Z

    .line 2
    .line 3
    return-void
.end method

.method public final setiTunesTosVersion(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->iTunesTosVersion:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->appleId:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v2, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->password:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->firstName:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v4, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->lastName:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->birthday:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v6, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector1:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v7, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField1:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v8, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector2:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v9, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField2:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v10, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityQuestionSelector3:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v11, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityAnswerField3:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v12, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->tosVersion:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v13, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->iTunesTosVersion:Ljava/lang/Long;

    .line 28
    .line 29
    iget-object v14, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->parentalConsentTermsVersion:Ljava/lang/Long;

    .line 30
    .line 31
    iget-object v15, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->securityToken:Ljava/lang/String;

    .line 32
    .line 33
    move-object/from16 v16, v15

    .line 34
    .line 35
    iget-boolean v15, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->shareMyLocationEnabledDefault:Z

    .line 36
    .line 37
    move/from16 v17, v15

    .line 38
    .line 39
    iget-boolean v15, v0, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->isAskToBuy:Z

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ChildAccount;->isUnder13()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    move/from16 p0, v0

    .line 46
    .line 47
    const-string v0, "ChildAccount(appleId="

    .line 48
    .line 49
    move/from16 v18, v15

    .line 50
    .line 51
    const-string v15, ", password="

    .line 52
    .line 53
    move-object/from16 v19, v14

    .line 54
    .line 55
    const-string v14, ", firstName="

    .line 56
    .line 57
    invoke-static {v0, v1, v15, v2, v14}, LA6/m;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const-string v1, ", lastName="

    .line 62
    .line 63
    const-string v2, ", birthday="

    .line 64
    .line 65
    invoke-static {v0, v3, v1, v4, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v1, ", securityQuestionSelector1="

    .line 69
    .line 70
    const-string v2, ", securityAnswerField1="

    .line 71
    .line 72
    invoke-static {v0, v5, v1, v6, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    const-string v1, ", securityQuestionSelector2="

    .line 76
    .line 77
    const-string v2, ", securityAnswerField2="

    .line 78
    .line 79
    invoke-static {v0, v7, v1, v8, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    const-string v1, ", securityQuestionSelector3="

    .line 83
    .line 84
    const-string v2, ", securityAnswerField3="

    .line 85
    .line 86
    invoke-static {v0, v9, v1, v10, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    const-string v1, ", tosVersion="

    .line 90
    .line 91
    const-string v2, ", iTunesTosVersion="

    .line 92
    .line 93
    invoke-static {v0, v11, v1, v12, v2}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v1, ", parentalConsentTermsVersion="

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    move-object/from16 v1, v19

    .line 105
    .line 106
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 107
    .line 108
    .line 109
    const-string v1, ", securityToken="

    .line 110
    .line 111
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    .line 113
    .line 114
    move-object/from16 v1, v16

    .line 115
    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string v1, ", shareMyLocationEnabledDefault="

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    move/from16 v1, v17

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    const-string v1, ", isAskToBuy="

    .line 130
    .line 131
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    move/from16 v1, v18

    .line 135
    .line 136
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v1, ", isUnder13="

    .line 140
    .line 141
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    move/from16 v1, p0

    .line 145
    .line 146
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    const-string v1, ")"

    .line 150
    .line 151
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    return-object v0
.end method
