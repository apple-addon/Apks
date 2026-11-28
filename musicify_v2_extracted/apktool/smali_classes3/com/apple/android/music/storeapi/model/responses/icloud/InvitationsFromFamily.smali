.class public final Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily$$serializer;,
        Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\r\u0008\u0087\u0008\u0018\u0000 .2\u00020\u0001:\u0002/.B+\u0012\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B9\u0008\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\u0008\u0007\u0010\rJ\'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u001b\u0010\u0018J4\u0010\u001c\u001a\u00020\u00002\n\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u00c6\u0001\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\tH\u00d6\u0001\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\u0008\u0010\"\u001a\u0004\u0018\u00010!H\u00d6\u0003\u00a2\u0006\u0004\u0008$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010&\u001a\u0004\u0008\'\u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010(\u0012\u0004\u0008*\u0010+\u001a\u0004\u0008)\u0010\u001aR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0006\u0010&\u0012\u0004\u0008-\u0010+\u001a\u0004\u0008,\u0010\u0018\u00a8\u00060"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
        "Ljava/io/Serializable;",
        "",
        "familyId",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;",
        "membershipStatus",
        "email",
        "<init>",
        "(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;)V",
        "",
        "seen0",
        "Lfk/k0;",
        "serializationConstructorMarker",
        "(ILjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;Lfk/k0;)V",
        "self",
        "Lek/b;",
        "output",
        "Ldk/e;",
        "serialDesc",
        "",
        "write$Self$StoreApi_musicRelease",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;Lek/b;Ldk/e;)V",
        "write$Self",
        "component1",
        "()Ljava/lang/String;",
        "component2",
        "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;",
        "component3",
        "copy",
        "(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
        "toString",
        "hashCode",
        "()I",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Ljava/lang/String;",
        "getFamilyId",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;",
        "getMembershipStatus",
        "getMembershipStatus$annotations",
        "()V",
        "getEmail",
        "getEmail$annotations",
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

.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily$Companion;


# instance fields
.field private final email:Ljava/lang/String;

.field private final familyId:Ljava/lang/String;

.field private final membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily$Companion;

    .line 8
    .line 9
    const-string v0, "com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberStatus"

    .line 10
    .line 11
    invoke-static {}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;->values()[Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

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
    const/4 v2, 0x3

    .line 20
    new-array v2, v2, [Lbk/c;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-object v1, v2, v3

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    aput-object v0, v2, v3

    .line 27
    .line 28
    const/4 v0, 0x2

    .line 29
    aput-object v1, v2, v0

    .line 30
    .line 31
    sput-object v2, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->$childSerializers:[Lbk/c;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;-><init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;Lfk/k0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    and-int/lit8 p5, p1, 0x1

    const/4 v0, 0x0

    if-nez p5, :cond_0

    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

    :goto_0
    and-int/lit8 p2, p1, 0x2

    if-nez p2, :cond_1

    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    goto :goto_1

    :cond_1
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    :goto_1
    and-int/lit8 p1, p1, 0x4

    if-nez p1, :cond_2

    iput-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    return-void

    :cond_2
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;ILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    .line 7
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;-><init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;)V

    return-void
.end method

.method public static final synthetic access$get$childSerializers$cp()[Lbk/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->$childSerializers:[Lbk/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;ILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->copy(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static synthetic getEmail$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic getMembershipStatus$annotations()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic write$Self$StoreApi_musicRelease(Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;Lek/b;Ldk/e;)V
    .locals 4

    .line 1
    sget-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->$childSerializers:[Lbk/c;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    :goto_0
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 15
    .line 16
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 30
    .line 31
    if-eqz v1, :cond_3

    .line 32
    .line 33
    :goto_1
    const/4 v1, 0x1

    .line 34
    aget-object v0, v0, v1

    .line 35
    .line 36
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 37
    .line 38
    invoke-interface {p1, p2, v1, v0, v2}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_3
    invoke-interface {p1, p2}, Lek/b;->u0(Ldk/e;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    .line 49
    .line 50
    if-eqz v0, :cond_5

    .line 51
    .line 52
    :goto_2
    sget-object v0, Lfk/o0;->a:Lfk/o0;

    .line 53
    .line 54
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    .line 55
    .line 56
    const/4 v1, 0x2

    .line 57
    invoke-interface {p1, p2, v1, v0, p0}, Lek/b;->Z(Ldk/e;ILbk/j;Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    :cond_5
    return-void
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final copy(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;-><init>(Ljava/lang/String;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 25
    .line 26
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 27
    .line 28
    if-eq v1, v3, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    .line 32
    .line 33
    iget-object p1, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    return v0
.end method

.method public final getEmail()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFamilyId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMembershipStatus()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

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
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    move v2, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    :goto_1
    add-int/2addr v0, v2

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    .line 28
    .line 29
    if-nez p0, :cond_2

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    :goto_2
    add-int/2addr v0, v1

    .line 37
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->familyId:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->membershipStatus:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudMemberStatus;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;->email:Ljava/lang/String;

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v3, "InvitationsFromFamily(familyId="

    .line 10
    .line 11
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, ", membershipStatus="

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", email="

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, ")"

    .line 31
    .line 32
    invoke-static {v2, p0, v0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method
