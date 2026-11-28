.class public final Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000c\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\u0008\u0086\u0008\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B%\u0012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\'\u0010\u000c\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u00032\u0008\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0002\u0010\u0008R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0004\u0010\u0008R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0005\u0010\u0008\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;",
        "",
        "isU18OrCountrysEquivalent",
        "",
        "isRestrictedAccount",
        "isUnderThirteen",
        "<init>",
        "(ZZZ)V",
        "()Z",
        "component1",
        "component2",
        "component3",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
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
.field public static final Companion:Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;


# instance fields
.field private final isRestrictedAccount:Z

.field private final isU18OrCountrysEquivalent:Z

.field private final isUnderThirteen:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->Companion:Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse$Companion;

    .line 8
    .line 9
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

    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;-><init>(ZZZILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(ZZZ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isU18OrCountrysEquivalent:Z

    .line 4
    iput-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isRestrictedAccount:Z

    .line 5
    iput-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isUnderThirteen:Z

    return-void
.end method

.method public synthetic constructor <init>(ZZZILkotlin/jvm/internal/g;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    move p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move p3, v0

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;-><init>(ZZZ)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;ZZZILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;
    .locals 0

    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isU18OrCountrysEquivalent:Z

    .line 6
    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    .line 9
    if-eqz p5, :cond_1

    .line 10
    .line 11
    iget-boolean p2, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isRestrictedAccount:Z

    .line 12
    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 14
    .line 15
    if-eqz p4, :cond_2

    .line 16
    .line 17
    iget-boolean p3, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isUnderThirteen:Z

    .line 18
    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->copy(ZZZ)Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final component1()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isU18OrCountrysEquivalent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component2()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isRestrictedAccount:Z

    .line 2
    .line 3
    return p0
.end method

.method public final component3()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isUnderThirteen:Z

    .line 2
    .line 3
    return p0
.end method

.method public final copy(ZZZ)Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;-><init>(ZZZ)V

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
    instance-of v1, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;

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
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;

    .line 12
    .line 13
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isU18OrCountrysEquivalent:Z

    .line 14
    .line 15
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isU18OrCountrysEquivalent:Z

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isRestrictedAccount:Z

    .line 21
    .line 22
    iget-boolean v3, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isRestrictedAccount:Z

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isUnderThirteen:Z

    .line 28
    .line 29
    iget-boolean p1, p1, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isUnderThirteen:Z

    .line 30
    .line 31
    if-eq p0, p1, :cond_4

    .line 32
    .line 33
    return v2

    .line 34
    :cond_4
    return v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isU18OrCountrysEquivalent:Z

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
    iget-boolean v2, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isRestrictedAccount:Z

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isUnderThirteen:Z

    .line 17
    .line 18
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    add-int/2addr p0, v0

    .line 23
    return p0
.end method

.method public final isRestrictedAccount()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isRestrictedAccount:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isU18OrCountrysEquivalent()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isU18OrCountrysEquivalent:Z

    .line 2
    .line 3
    return p0
.end method

.method public final isUnderThirteen()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isUnderThirteen:Z

    .line 2
    .line 3
    return p0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isU18OrCountrysEquivalent:Z

    .line 2
    .line 3
    iget-boolean v1, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isRestrictedAccount:Z

    .line 4
    .line 5
    iget-boolean p0, p0, Lcom/apple/android/music/storeapi/model/responses/subscription/AccountDataResponse;->isUnderThirteen:Z

    .line 6
    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v3, "AccountDataResponse(isU18OrCountrysEquivalent="

    .line 10
    .line 11
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v0, ", isRestrictedAccount="

    .line 18
    .line 19
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v0, ", isUnderThirteen="

    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v0, ")"

    .line 31
    .line 32
    invoke-static {v2, p0, v0}, LJ3/h;->b(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method
