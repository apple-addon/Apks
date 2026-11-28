.class public final Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;
.super Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0013\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0086\u0008\u0018\u0000 %2\u00020\u0001:\u0001%BU\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007\u0012\u0010\u0008\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u000c\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007H\u00c6\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\rH\u00c6\u0003JW\u0010\u001e\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\n\u0008\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\u0008\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u00072\u0010\u0008\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u000c\u001a\u00020\rH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020\u00032\u0008\u0010 \u001a\u0004\u0018\u00010!H\u00d6\u0003J\t\u0010\"\u001a\u00020\rH\u00d6\u0001J\t\u0010#\u001a\u00020$H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0002\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0008\u0018\u00010\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0015\u0010\u0014R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000b\u0010\u0010R\u0011\u0010\u000c\u001a\u00020\r\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006&"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;",
        "isMemberOfFamily",
        "",
        "family",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;",
        "familyInvitations",
        "",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
        "familyMembers",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
        "isShowAddMemberButton",
        "maximumChildAccountAge",
        "",
        "<init>",
        "(ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZI)V",
        "()Z",
        "getFamily",
        "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;",
        "getFamilyInvitations",
        "()Ljava/util/List;",
        "getFamilyMembers",
        "getMaximumChildAccountAge",
        "()I",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "component6",
        "copy",
        "equals",
        "other",
        "",
        "hashCode",
        "toString",
        "",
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;


# instance fields
.field private final family:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "family"
    .end annotation
.end field

.field private final familyInvitations:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
            ">;"
        }
    .end annotation
.end field

.field private final familyMembers:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            ">;"
        }
    .end annotation
.end field

.field private final isMemberOfFamily:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "isMemberOfFamily"
    .end annotation
.end field

.field private final isShowAddMemberButton:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "showAddMemberButton"
    .end annotation
.end field

.field private final maximumChildAccountAge:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 9

    .line 1
    const/16 v7, 0x3f

    const/4 v8, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;-><init>(ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZIILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            ">;ZI)V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;-><init>()V

    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isMemberOfFamily:Z

    .line 5
    iput-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->family:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

    .line 6
    iput-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyInvitations:Ljava/util/List;

    .line 7
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyMembers:Ljava/util/List;

    .line 8
    iput-boolean p5, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isShowAddMemberButton:Z

    .line 9
    iput p6, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->maximumChildAccountAge:I

    return-void
.end method

.method public synthetic constructor <init>(ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZIILkotlin/jvm/internal/g;)V
    .locals 2

    and-int/lit8 p8, p7, 0x1

    const/4 v0, 0x0

    if-eqz p8, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p8, p7, 0x2

    const/4 v1, 0x0

    if-eqz p8, :cond_1

    move-object p2, v1

    :cond_1
    and-int/lit8 p8, p7, 0x4

    if-eqz p8, :cond_2

    move-object p3, v1

    :cond_2
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_3

    move-object p4, v1

    :cond_3
    and-int/lit8 p8, p7, 0x10

    if-eqz p8, :cond_4

    move p5, v0

    :cond_4
    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_5

    move p6, v0

    .line 2
    :cond_5
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;-><init>(ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZI)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZIILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;
    .locals 0

    .line 1
    and-int/lit8 p8, p7, 0x1

    .line 2
    .line 3
    if-eqz p8, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isMemberOfFamily:Z

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p8, p7, 0x2

    .line 8
    .line 9
    if-eqz p8, :cond_1

    .line 10
    .line 11
    iget-object p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->family:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p8, p7, 0x4

    .line 14
    .line 15
    if-eqz p8, :cond_2

    .line 16
    .line 17
    iget-object p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyInvitations:Ljava/util/List;

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p8, p7, 0x8

    .line 20
    .line 21
    if-eqz p8, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyMembers:Ljava/util/List;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p8, p7, 0x10

    .line 26
    .line 27
    if-eqz p8, :cond_4

    .line 28
    .line 29
    iget-boolean p5, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isShowAddMemberButton:Z

    .line 30
    .line 31
    :cond_4
    and-int/lit8 p7, p7, 0x20

    .line 32
    .line 33
    if-eqz p7, :cond_5

    .line 34
    .line 35
    iget p6, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->maximumChildAccountAge:I

    .line 36
    .line 37
    :cond_5
    move p7, p5

    .line 38
    move p8, p6

    .line 39
    move-object p5, p3

    .line 40
    move-object p6, p4

    .line 41
    move p3, p1

    .line 42
    move-object p4, p2

    .line 43
    move-object p2, p0

    .line 44
    invoke-virtual/range {p2 .. p8}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->copy(ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZI)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method


# virtual methods
.method public final component1()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isMemberOfFamily:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component2()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->family:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component3()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyInvitations:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component4()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyMembers:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isShowAddMemberButton:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component6()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->maximumChildAccountAge:I

    .line 2
    .line 3
    return p0
.end method

.method public final copy(ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZI)Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            ">;ZI)",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p6}, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;-><init>(ZLcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;Ljava/util/List;Ljava/util/List;ZI)V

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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isMemberOfFamily:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isMemberOfFamily:Z

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->family:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

    .line 21
    .line 22
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->family:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyInvitations:Ljava/util/List;

    .line 32
    .line 33
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyInvitations:Ljava/util/List;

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
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyMembers:Ljava/util/List;

    .line 43
    .line 44
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyMembers:Ljava/util/List;

    .line 45
    .line 46
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 51
    .line 52
    return v2

    .line 53
    :cond_5
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isShowAddMemberButton:Z

    .line 54
    .line 55
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isShowAddMemberButton:Z

    .line 56
    .line 57
    if-eq v1, v3, :cond_6

    .line 58
    .line 59
    return v2

    .line 60
    :cond_6
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->maximumChildAccountAge:I

    .line 61
    .line 62
    iget p1, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->maximumChildAccountAge:I

    .line 63
    .line 64
    if-eq p0, p1, :cond_7

    .line 65
    .line 66
    return v2

    .line 67
    :cond_7
    return v0
.end method

.method public final getFamily()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->family:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFamilyInvitations()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyInvitations:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFamilyMembers()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamilyMember;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyMembers:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMaximumChildAccountAge()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->maximumChildAccountAge:I

    .line 2
    .line 3
    return p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isMemberOfFamily:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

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
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->family:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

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
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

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
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyInvitations:Ljava/util/List;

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
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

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
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyMembers:Ljava/util/List;

    .line 36
    .line 37
    if-nez v2, :cond_2

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    :goto_2
    add-int/2addr v0, v3

    .line 45
    mul-int/2addr v0, v1

    .line 46
    iget-boolean v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isShowAddMemberButton:Z

    .line 47
    .line 48
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->maximumChildAccountAge:I

    .line 53
    .line 54
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    add-int/2addr p0, v0

    .line 59
    return p0
.end method

.method public final isMemberOfFamily()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isMemberOfFamily:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isShowAddMemberButton()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isShowAddMemberButton:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isMemberOfFamily:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->family:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudFamily;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyInvitations:Ljava/util/List;

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->familyMembers:Ljava/util/List;

    .line 8
    .line 9
    iget-boolean v4, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->isShowAddMemberButton:Z

    .line 10
    .line 11
    iget p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse;->maximumChildAccountAge:I

    .line 12
    .line 13
    new-instance v5, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v6, "FamilyMemberDetailsResponse(isMemberOfFamily="

    .line 16
    .line 17
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v0, ", family="

    .line 24
    .line 25
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, ", familyInvitations="

    .line 32
    .line 33
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v0, ", familyMembers="

    .line 40
    .line 41
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v0, ", isShowAddMemberButton="

    .line 48
    .line 49
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v0, ", maximumChildAccountAge="

    .line 56
    .line 57
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string p0, ")"

    .line 64
    .line 65
    invoke-virtual {v5, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method
