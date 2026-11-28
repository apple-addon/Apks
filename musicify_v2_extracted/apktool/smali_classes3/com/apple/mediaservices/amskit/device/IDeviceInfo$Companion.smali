.class public final Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/device/IDeviceInfo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0018B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\u0008\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005J\u0017\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\u000bH\u0000\u00a2\u0006\u0002\u0008\u000cJ\u0017\u0010\t\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\u000bH\u0000\u00a2\u0006\u0002\u0008\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\u0008\u000fJ\u0017\u0010\u0010\u001a\u00020\u00052\u0008\u0008\u0002\u0010\n\u001a\u00020\u000bH\u0000\u00a2\u0006\u0002\u0008\u0011J\r\u0010\u0012\u001a\u00020\u0013H\u0000\u00a2\u0006\u0002\u0008\u0014J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u00a2\u0006\u0002\u0008\u0016J\u0006\u0010\u0017\u001a\u00020\u0005\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;",
        "",
        "<init>",
        "()V",
        "getBuildVersion",
        "",
        "context",
        "Landroid/content/Context;",
        "getHardwareType",
        "getManufacturer",
        "build",
        "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;",
        "getHardwareType$AMSKit_fullRelease",
        "getManufacturer$AMSKit_fullRelease",
        "getMachineName",
        "getMachineName$AMSKit_fullRelease",
        "getModel",
        "getModel$AMSKit_fullRelease",
        "getBuildType",
        "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;",
        "getBuildType$AMSKit_fullRelease",
        "getStableIdentifier",
        "getStableIdentifier$AMSKit_fullRelease",
        "getLanguageCode",
        "IBuild",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;-><init>()V

    return-void
.end method

.method public static synthetic getHardwareType$AMSKit_fullRelease$default(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->Companion:Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;->getHardwareType$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic getManufacturer$AMSKit_fullRelease$default(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->Companion:Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;->getManufacturer$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static synthetic getModel$AMSKit_fullRelease$default(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->Companion:Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;->getModel$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final getBuildType$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;->Customer:Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getBuildVersion(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string p0, "context"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, p1, v0}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string p1, "getPackageInfo(...)"

    .line 20
    .line 21
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 25
    .line 26
    .line 27
    move-result-wide p0

    .line 28
    invoke-static {p0, p1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method

.method public final getHardwareType()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->Companion:Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;->getHardwareType$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getHardwareType$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string p0, "build"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->getManufacturer()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->getModel()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-static {p1, p0, v0}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    :goto_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 27
    .line 28
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    :goto_1
    if-ge v0, v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    invoke-static {v2}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_1

    .line 46
    .line 47
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 48
    .line 49
    .line 50
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :cond_2
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    return-object p0
.end method

.method public final getLanguageCode()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const-string v0, "toLanguageTag(...)"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method public final getMachineName$AMSKit_fullRelease(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "context"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    const-string p1, "device_name"

    .line 11
    .line 12
    invoke-static {p0, p1}, Landroid/provider/Settings$Global;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public final getManufacturer()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->Companion:Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;->getManufacturer$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getManufacturer$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string p0, "build"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->getManufacturer()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance p1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    :goto_0
    if-ge v1, v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-static {v2}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 33
    .line 34
    .line 35
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public final getModel$AMSKit_fullRelease(Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;)Ljava/lang/String;
    .locals 4

    .line 1
    const-string p0, "build"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;->getModel()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance p1, Ljava/lang/StringBuilder;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v1, 0x0

    .line 20
    :goto_0
    if-ge v1, v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-static {v2}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 33
    .line 34
    .line 35
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method public final getStableIdentifier$AMSKit_fullRelease(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "context"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/device/AMSStableIdentifierKt;->getAppleStableIdentifier(Landroid/content/Context;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
