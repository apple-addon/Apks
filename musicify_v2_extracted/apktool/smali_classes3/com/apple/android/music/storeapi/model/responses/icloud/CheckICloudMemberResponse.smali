.class public final Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0011\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\u0086\u0008\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB=\u0012\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0008\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0008H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J?\u0010\u0016\u001a\u00020\u00002\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00082\u0008\u0008\u0002\u0010\t\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00052\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0008H\u00d6\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0004\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00088\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000f\u0010\u0010R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\t\u0010\u000e\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;",
        "",
        "accountType",
        "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;",
        "isValidICloudAccount",
        "",
        "isSendInvitationOnly",
        "statusMessage",
        "",
        "isTermsAccepted",
        "<init>",
        "(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;Z)V",
        "getAccountType",
        "()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;",
        "()Z",
        "getStatusMessage",
        "()Ljava/lang/String;",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;


# instance fields
.field private final accountType:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "account-type"
    .end annotation
.end field

.field private final isSendInvitationOnly:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "send-invitation-only"
    .end annotation
.end field

.field private final isTermsAccepted:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "terms-accepted"
    .end annotation
.end field

.field private final isValidICloudAccount:Z
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "is-valid-icloud-account"
    .end annotation
.end field

.field private final statusMessage:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "status-message"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 8

    .line 1
    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;-><init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;ZILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->accountType:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isValidICloudAccount:Z

    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly:Z

    .line 6
    iput-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->statusMessage:Ljava/lang/String;

    .line 7
    iput-boolean p5, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isTermsAccepted:Z

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;ZILkotlin/jvm/internal/g;)V
    .locals 2

    and-int/lit8 p7, p6, 0x1

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p7, p6, 0x2

    const/4 v1, 0x0

    if-eqz p7, :cond_1

    move p2, v1

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    move p3, v1

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    move-object p4, v0

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    move p5, v1

    .line 8
    :cond_4
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;-><init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;Z)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;ZILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;
    .locals 0

    .line 1
    and-int/lit8 p7, p6, 0x1

    .line 2
    .line 3
    if-eqz p7, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->accountType:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p7, p6, 0x2

    .line 8
    .line 9
    if-eqz p7, :cond_1

    .line 10
    .line 11
    iget-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isValidICloudAccount:Z

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p7, p6, 0x4

    .line 14
    .line 15
    if-eqz p7, :cond_2

    .line 16
    .line 17
    iget-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly:Z

    .line 18
    .line 19
    :cond_2
    and-int/lit8 p7, p6, 0x8

    .line 20
    .line 21
    if-eqz p7, :cond_3

    .line 22
    .line 23
    iget-object p4, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->statusMessage:Ljava/lang/String;

    .line 24
    .line 25
    :cond_3
    and-int/lit8 p6, p6, 0x10

    .line 26
    .line 27
    if-eqz p6, :cond_4

    .line 28
    .line 29
    iget-boolean p5, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isTermsAccepted:Z

    .line 30
    .line 31
    :cond_4
    move-object p6, p4

    .line 32
    move p7, p5

    .line 33
    move p4, p2

    .line 34
    move p5, p3

    .line 35
    move-object p2, p0

    .line 36
    move-object p3, p1

    .line 37
    invoke-virtual/range {p2 .. p7}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->copy(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;Z)Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->accountType:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component2()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isValidICloudAccount:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component4()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->statusMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final component5()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isTermsAccepted:Z

    .line 2
    .line 3
    return p0
.end method

.method public final copy(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;Z)Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;-><init>(Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;ZZLjava/lang/String;Z)V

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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->accountType:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 14
    .line 15
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->accountType:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isValidICloudAccount:Z

    .line 21
    .line 22
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isValidICloudAccount:Z

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly:Z

    .line 28
    .line 29
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly:Z

    .line 30
    .line 31
    if-eq v1, v3, :cond_4

    .line 32
    .line 33
    return v2

    .line 34
    :cond_4
    iget-object v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->statusMessage:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v3, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->statusMessage:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_5

    .line 43
    .line 44
    return v2

    .line 45
    :cond_5
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isTermsAccepted:Z

    .line 46
    .line 47
    iget-boolean p1, p1, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isTermsAccepted:Z

    .line 48
    .line 49
    if-eq p0, p1, :cond_6

    .line 50
    .line 51
    return v2

    .line 52
    :cond_6
    return v0
.end method

.method public final getAccountType()Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->accountType:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getStatusMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->statusMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->accountType:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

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
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isValidICloudAccount:Z

    .line 16
    .line 17
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    iget-boolean v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly:Z

    .line 22
    .line 23
    invoke-static {v0, v2, v3}, LF9/j;->b(IIZ)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->statusMessage:Ljava/lang/String;

    .line 28
    .line 29
    if-nez v3, :cond_1

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    :goto_1
    add-int/2addr v0, v1

    .line 37
    mul-int/2addr v0, v2

    .line 38
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isTermsAccepted:Z

    .line 39
    .line 40
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    add-int/2addr p0, v0

    .line 45
    return p0
.end method

.method public final isSendInvitationOnly()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isTermsAccepted()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isTermsAccepted:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isValidICloudAccount()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isValidICloudAccount:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->accountType:Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudAccountType;

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isValidICloudAccount:Z

    .line 4
    .line 5
    iget-boolean v2, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isSendInvitationOnly:Z

    .line 6
    .line 7
    iget-object v3, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->statusMessage:Ljava/lang/String;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/icloud/CheckICloudMemberResponse;->isTermsAccepted:Z

    .line 10
    .line 11
    new-instance v4, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v5, "CheckICloudMemberResponse(accountType="

    .line 14
    .line 15
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, ", isValidICloudAccount="

    .line 22
    .line 23
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v0, ", isSendInvitationOnly="

    .line 30
    .line 31
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, ", statusMessage="

    .line 38
    .line 39
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, ", isTermsAccepted="

    .line 46
    .line 47
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v0, ")"

    .line 51
    .line 52
    invoke-static {v4, p0, v0}, LJ3/h;->b(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
.end method
