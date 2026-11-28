.class public abstract Lׅ/jv1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static B:Ljava/lang/Boolean;

.field public static final В:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "parametric"

    .line 2
    .line 3
    const-string v1, "bands"

    .line 4
    .line 5
    const-string v2, "name"

    .line 6
    .line 7
    const-string v3, "preamp"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lׅ/jv1;->В:[Ljava/lang/String;

    .line 14
    .line 15
    return-void
.end method

.method public static A(Landroid/content/pm/PackageInfo;)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static B(Landroid/os/Looper;)Landroid/os/Handler;
    .locals 0

    .line 1
    invoke-static {p0}, Landroid/os/Handler;->createAsync(Landroid/os/Looper;)Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final C(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget v0, p1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const-string v0, "/"

    .line 22
    .line 23
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    return-object p0

    .line 34
    :catch_0
    move-exception p0

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    .line 36
    .line 37
    const-string v1, "skinStyleNameOf FAIL skinInfo="

    .line 38
    .line 39
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    const-string v0, "SkinSettingsJson"

    .line 50
    .line 51
    invoke-static {v0, p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 52
    .line 53
    .line 54
    const/4 p0, 0x0

    .line 55
    return-object p0
.end method

.method public static final H(Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "format"

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v1, "poweramp-skin-settings"

    .line 13
    .line 14
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    if-nez p0, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string p0, "formatVersion"

    .line 22
    .line 23
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    if-nez p0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return-object v0

    .line 40
    :catch_0
    :goto_0
    const/4 p0, 0x0

    .line 41
    return-object p0
.end method

.method public static final K(Ljava/lang/Object;)Ljava/lang/Long;
    .locals 7

    .line 1
    instance-of v0, p0, Ljava/lang/Integer;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    int-to-long v0, p0

    .line 12
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0

    .line 17
    :cond_0
    instance-of v0, p0, Ljava/lang/Long;

    .line 18
    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    check-cast p0, Ljava/lang/Long;

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_1
    instance-of v0, p0, Ljava/lang/Double;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    move-object v0, p0

    .line 30
    check-cast v0, Ljava/lang/Number;

    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 33
    .line 34
    .line 35
    move-result-wide v2

    .line 36
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    .line 37
    .line 38
    .line 39
    move-result-wide v2

    .line 40
    const-wide v4, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    cmpg-double v6, v2, v4

    .line 46
    .line 47
    if-gtz v6, :cond_2

    .line 48
    .line 49
    check-cast p0, Ljava/lang/Double;

    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 52
    .line 53
    .line 54
    move-result-wide v2

    .line 55
    invoke-static {v2, v3}, Ljava/lang/Math;->floor(D)D

    .line 56
    .line 57
    .line 58
    move-result-wide v2

    .line 59
    invoke-static {p0, v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Double;D)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-eqz p0, :cond_2

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 66
    .line 67
    .line 68
    move-result-wide v2

    .line 69
    invoke-static {v2, v3}, Ljava/lang/Math;->abs(D)D

    .line 70
    .line 71
    .line 72
    move-result-wide v2

    .line 73
    const-wide v4, 0x433ff973cafa8000L    # 9.0E15

    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    cmpg-double p0, v2, v4

    .line 79
    .line 80
    if-gez p0, :cond_2

    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/Number;->doubleValue()D

    .line 83
    .line 84
    .line 85
    move-result-wide v0

    .line 86
    double-to-long v0, v0

    .line 87
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    return-object p0

    .line 92
    :cond_2
    return-object v1
.end method

.method public static O(Landroid/app/Notification$Action$Builder;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/app/Notification$Action$Builder;->setSemanticAction(I)Landroid/app/Notification$Action$Builder;

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public static final P(Lorg/json/JSONObject;)Lׅ/lc0;
    .locals 9

    .line 1
    const-string v0, "package"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v1, v0, Ljava/lang/String;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    move-object v4, v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move-object v4, v2

    .line 17
    :goto_0
    if-eqz v4, :cond_5

    .line 18
    .line 19
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    const-string v0, "skinBuild"

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-static {v0}, Lׅ/jv1;->K(Ljava/lang/Object;)Ljava/lang/Long;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_5

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 39
    .line 40
    .line 41
    move-result-wide v7

    .line 42
    const-string v0, "settings"

    .line 43
    .line 44
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    instance-of v0, v0, Lorg/json/JSONObject;

    .line 49
    .line 50
    if-nez v0, :cond_2

    .line 51
    .line 52
    goto :goto_2

    .line 53
    :cond_2
    new-instance v3, Lׅ/lc0;

    .line 54
    .line 55
    const-string v0, "skin"

    .line 56
    .line 57
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    instance-of v1, v0, Ljava/lang/String;

    .line 62
    .line 63
    if-eqz v1, :cond_3

    .line 64
    .line 65
    check-cast v0, Ljava/lang/String;

    .line 66
    .line 67
    move-object v5, v0

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    move-object v5, v2

    .line 70
    :goto_1
    const-string v0, "skinName"

    .line 71
    .line 72
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    instance-of v0, p0, Ljava/lang/String;

    .line 77
    .line 78
    if-eqz v0, :cond_4

    .line 79
    .line 80
    move-object v2, p0

    .line 81
    check-cast v2, Ljava/lang/String;

    .line 82
    .line 83
    :cond_4
    move-object v6, v2

    .line 84
    invoke-direct/range {v3 .. v8}, Lׅ/lc0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 85
    .line 86
    .line 87
    return-object v3

    .line 88
    :cond_5
    :goto_2
    return-object v2
.end method

.method public static X(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p0, Landroid/graphics/drawable/Icon;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Icon;->getResId()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static c()Z
    .locals 5

    .line 1
    sget-object v0, Lׅ/jv1;->B:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 6
    .line 7
    const/16 v1, 0x1c

    .line 8
    .line 9
    if-lt v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {}, Landroid/os/Process;->isIsolated()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    :try_start_0
    const-class v0, Landroid/os/Process;

    .line 21
    .line 22
    const-string v1, "isIsolated"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    new-array v3, v2, [Ljava/lang/Class;

    .line 26
    .line 27
    new-array v4, v2, [Ljava/lang/Object;

    .line 28
    .line 29
    invoke-virtual {v0, v1, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const/4 v1, 0x0

    .line 34
    invoke-virtual {v0, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    new-array v1, v2, [Ljava/lang/Object;

    .line 39
    .line 40
    const-string v2, "expected a non-null reference"

    .line 41
    .line 42
    if-eqz v0, :cond_1

    .line 43
    .line 44
    check-cast v0, Ljava/lang/Boolean;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    new-instance v0, Lׅ/zm;

    .line 48
    .line 49
    invoke-static {v2, v1}, Lׅ/yy1;->c(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0
    :try_end_0
    .catch Ljava/lang/ReflectiveOperationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    :catch_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 58
    .line 59
    :goto_0
    sput-object v0, Lׅ/jv1;->B:Ljava/lang/Boolean;

    .line 60
    .line 61
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    return v0
.end method

.method public static final o(Landroid/content/pm/PackageInfo;)J
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0

    .line 12
    :cond_0
    iget p0, p0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 13
    .line 14
    int-to-long v0, p0

    .line 15
    return-wide v0
.end method

.method public static final p(IILandroid/content/res/Resources;Landroid/content/res/Resources;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "host:"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    ushr-int/lit8 v2, p0, 0x18

    .line 8
    .line 9
    if-ne v2, p1, :cond_1

    .line 10
    .line 11
    :try_start_0
    invoke-virtual {p2, p0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_1
    const/4 p1, 0x1

    .line 17
    if-ne v2, p1, :cond_2

    .line 18
    .line 19
    invoke-virtual {p3, p0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0

    .line 24
    :cond_2
    invoke-virtual {p3, p0}, Landroid/content/res/Resources;->getResourceTypeName(I)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p3, p0}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    new-instance p2, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    const-string p1, "/"

    .line 41
    .line 42
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p0
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    return-object p0

    .line 53
    :catch_0
    return-object v1
.end method

.method public static x(Ljava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 1
    check-cast p0, Landroid/graphics/drawable/Icon;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Icon;->getResPackage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static y(Landroid/view/ViewConfiguration;)I
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewConfiguration;->getScaledHoverSlop()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static А(Landroid/os/Looper;)Landroid/os/Handler;
    .locals 0

    .line 1
    invoke-static {p0}, Landroid/os/Handler;->createAsync(Landroid/os/Looper;)Landroid/os/Handler;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final В(Ljava/util/List;Ljava/util/ArrayList;Ljava/util/HashSet;)V
    .locals 2

    .line 1
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 16
    .line 17
    instance-of v1, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    check-cast v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;

    .line 22
    .line 23
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-static {v0, p1, p2}, Lׅ/jv1;->В(Ljava/util/List;Ljava/util/ArrayList;Ljava/util/HashSet;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    if-eqz v0, :cond_0

    .line 30
    .line 31
    instance-of v1, v0, Lcom/maxmpz/audioplayer/plugin/SkinMsg;

    .line 32
    .line 33
    if-nez v1, :cond_0

    .line 34
    .line 35
    iget-object v1, v0, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {p2, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-eqz v1, :cond_0

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    return-void
.end method

.method public static К(Ljava/lang/Object;)Landroid/net/Uri;
    .locals 0

    .line 1
    check-cast p0, Landroid/graphics/drawable/Icon;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Icon;->getUri()Landroid/net/Uri;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final Н(Ljava/io/InputStreamReader;)Z
    .locals 4

    .line 1
    new-instance v0, Landroid/util/JsonReader;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroid/util/JsonReader;-><init>(Ljava/io/Reader;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object v1, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    if-eq p0, v1, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {v0}, Landroid/util/JsonReader;->beginObject()V

    .line 17
    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    :goto_0
    const/4 v1, 0x4

    .line 21
    if-ge p0, v1, :cond_3

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/util/JsonReader;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v3, "format"

    .line 34
    .line 35
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    sget-object v1, Landroid/util/JsonToken;->STRING:Landroid/util/JsonToken;

    .line 46
    .line 47
    if-ne p0, v1, :cond_3

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    const-string v0, "poweramp-skin-settings"

    .line 54
    .line 55
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_3

    .line 60
    .line 61
    const/4 p0, 0x1

    .line 62
    return p0

    .line 63
    :cond_1
    sget-object v3, Lׅ/jv1;->В:[Ljava/lang/String;

    .line 64
    .line 65
    invoke-static {v3, v1}, Lkotlin/collections/ArraysKt;->х([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-eqz v1, :cond_2

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    invoke-virtual {v0}, Landroid/util/JsonReader;->skipValue()V

    .line 73
    .line 74
    .line 75
    add-int/lit8 p0, p0, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    :goto_1
    return v2
.end method

.method public static О(Landroid/widget/TextView;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setFirstBaselineToTopHeight(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final Р(Ljava/lang/String;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Landroid/content/res/Resources;Landroid/content/res/Resources;J)Lׅ/vp0;
    .locals 25

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    sget-object v1, Lׅ/mv1;->о:Lׅ/mv1;

    .line 4
    .line 5
    invoke-static/range {p0 .. p0}, Lׅ/jv1;->H(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {v2}, Lׅ/jv1;->P(Lorg/json/JSONObject;)Lׅ/lc0;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    :goto_0
    return-object v1

    .line 19
    :cond_1
    iget-object v1, v3, Lׅ/lc0;->В:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Ljava/lang/String;

    .line 22
    .line 23
    iget-object v4, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-nez v4, :cond_2

    .line 30
    .line 31
    new-instance v0, Lׅ/ov1;

    .line 32
    .line 33
    invoke-direct {v0, v1}, Lׅ/ov1;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    const-string v1, "settings"

    .line 38
    .line 39
    invoke-virtual {v2, v1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    iget v2, v0, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 44
    .line 45
    ushr-int/lit8 v2, v2, 0x18

    .line 46
    .line 47
    iget-wide v4, v3, Lׅ/lc0;->А:J

    .line 48
    .line 49
    cmp-long v8, v4, p4

    .line 50
    .line 51
    if-nez v8, :cond_3

    .line 52
    .line 53
    const/4 v4, 0x1

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 v4, 0x0

    .line 56
    :goto_1
    new-instance v9, Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 59
    .line 60
    .line 61
    new-instance v5, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    iget-object v0, v0, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 67
    .line 68
    new-instance v8, Ljava/util/HashSet;

    .line 69
    .line 70
    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    .line 71
    .line 72
    .line 73
    invoke-static {v0, v5, v8}, Lׅ/jv1;->В(Ljava/util/List;Ljava/util/ArrayList;Ljava/util/HashSet;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    const/4 v8, 0x0

    .line 81
    const/4 v10, 0x0

    .line 82
    const/4 v11, 0x0

    .line 83
    :goto_2
    if-ge v11, v0, :cond_19

    .line 84
    .line 85
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v12

    .line 89
    add-int/lit8 v11, v11, 0x1

    .line 90
    .line 91
    check-cast v12, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 92
    .line 93
    iget-object v13, v12, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v1, v13}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result v14

    .line 99
    if-eqz v14, :cond_18

    .line 100
    .line 101
    add-int/lit8 v10, v10, 0x1

    .line 102
    .line 103
    invoke-virtual {v1, v13}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v14

    .line 107
    instance-of v15, v12, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 108
    .line 109
    const/16 v16, 0x0

    .line 110
    .line 111
    if-eqz v15, :cond_13

    .line 112
    .line 113
    sget-object v15, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 114
    .line 115
    invoke-static {v14, v15}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result v15

    .line 119
    if-eqz v15, :cond_9

    .line 120
    .line 121
    check-cast v12, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 122
    .line 123
    iget-object v12, v12, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 124
    .line 125
    if-eqz v12, :cond_5

    .line 126
    .line 127
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 128
    .line 129
    .line 130
    move-result v14

    .line 131
    if-eqz v14, :cond_5

    .line 132
    .line 133
    :cond_4
    const/16 p0, 0x0

    .line 134
    .line 135
    goto :goto_4

    .line 136
    :cond_5
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 137
    .line 138
    .line 139
    move-result v14

    .line 140
    const/4 v15, 0x0

    .line 141
    :cond_6
    if-ge v15, v14, :cond_4

    .line 142
    .line 143
    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v17

    .line 147
    add-int/lit8 v15, v15, 0x1

    .line 148
    .line 149
    const/16 p0, 0x0

    .line 150
    .line 151
    move-object/from16 v6, v17

    .line 152
    .line 153
    check-cast v6, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 154
    .line 155
    iget v7, v6, Lcom/maxmpz/audioplayer/plugin/SkinOption;->Х:I

    .line 156
    .line 157
    if-eqz v7, :cond_7

    .line 158
    .line 159
    goto :goto_3

    .line 160
    :cond_7
    iget v7, v6, Lcom/maxmpz/audioplayer/plugin/SkinOption;->х:I

    .line 161
    .line 162
    :goto_3
    if-nez v7, :cond_6

    .line 163
    .line 164
    invoke-static/range {p0 .. p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v16

    .line 168
    :goto_4
    move-object/from16 v15, p2

    .line 169
    .line 170
    move/from16 p1, v0

    .line 171
    .line 172
    move-object/from16 v18, v1

    .line 173
    .line 174
    move/from16 p4, v4

    .line 175
    .line 176
    :cond_8
    :goto_5
    move-object/from16 v0, v16

    .line 177
    .line 178
    goto/16 :goto_b

    .line 179
    .line 180
    :cond_9
    const/16 p0, 0x0

    .line 181
    .line 182
    instance-of v6, v14, Ljava/lang/String;

    .line 183
    .line 184
    if-eqz v6, :cond_e

    .line 185
    .line 186
    check-cast v12, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 187
    .line 188
    iget-object v6, v12, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 189
    .line 190
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 191
    .line 192
    .line 193
    move-result v7

    .line 194
    const/4 v12, 0x0

    .line 195
    :goto_6
    if-ge v12, v7, :cond_d

    .line 196
    .line 197
    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object v15

    .line 201
    add-int/lit8 v12, v12, 0x1

    .line 202
    .line 203
    check-cast v15, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 204
    .line 205
    move/from16 p1, v0

    .line 206
    .line 207
    iget v0, v15, Lcom/maxmpz/audioplayer/plugin/SkinOption;->Х:I

    .line 208
    .line 209
    if-eqz v0, :cond_a

    .line 210
    .line 211
    goto :goto_7

    .line 212
    :cond_a
    iget v0, v15, Lcom/maxmpz/audioplayer/plugin/SkinOption;->х:I

    .line 213
    .line 214
    :goto_7
    move-object/from16 v15, p2

    .line 215
    .line 216
    move-object/from16 v18, v1

    .line 217
    .line 218
    if-eqz v0, :cond_c

    .line 219
    .line 220
    move/from16 p4, v4

    .line 221
    .line 222
    move-object/from16 v1, p3

    .line 223
    .line 224
    invoke-static {v0, v2, v15, v1}, Lׅ/jv1;->p(IILandroid/content/res/Resources;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    invoke-static {v4, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 229
    .line 230
    .line 231
    move-result v4

    .line 232
    if-eqz v4, :cond_b

    .line 233
    .line 234
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 235
    .line 236
    .line 237
    move-result-object v16

    .line 238
    goto :goto_5

    .line 239
    :cond_b
    move/from16 v0, p1

    .line 240
    .line 241
    move/from16 v4, p4

    .line 242
    .line 243
    :goto_8
    move-object/from16 v1, v18

    .line 244
    .line 245
    goto :goto_6

    .line 246
    :cond_c
    move-object/from16 v1, p3

    .line 247
    .line 248
    move/from16 v0, p1

    .line 249
    .line 250
    goto :goto_8

    .line 251
    :cond_d
    move-object/from16 v15, p2

    .line 252
    .line 253
    move/from16 p1, v0

    .line 254
    .line 255
    move-object/from16 v18, v1

    .line 256
    .line 257
    move/from16 p4, v4

    .line 258
    .line 259
    move-object/from16 v1, p3

    .line 260
    .line 261
    goto :goto_5

    .line 262
    :cond_e
    move-object/from16 v15, p2

    .line 263
    .line 264
    move/from16 p1, v0

    .line 265
    .line 266
    move-object/from16 v18, v1

    .line 267
    .line 268
    move/from16 p4, v4

    .line 269
    .line 270
    move-object/from16 v1, p3

    .line 271
    .line 272
    invoke-static {v14}, Lׅ/jv1;->K(Ljava/lang/Object;)Ljava/lang/Long;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    if-eqz v0, :cond_8

    .line 277
    .line 278
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 279
    .line 280
    .line 281
    move-result-wide v6

    .line 282
    if-eqz p4, :cond_8

    .line 283
    .line 284
    const-wide/32 v19, -0x80000000

    .line 285
    .line 286
    .line 287
    cmp-long v0, v6, v19

    .line 288
    .line 289
    if-ltz v0, :cond_8

    .line 290
    .line 291
    const-wide/32 v19, 0x7fffffff

    .line 292
    .line 293
    .line 294
    cmp-long v0, v6, v19

    .line 295
    .line 296
    if-lez v0, :cond_f

    .line 297
    .line 298
    goto :goto_5

    .line 299
    :cond_f
    check-cast v12, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 300
    .line 301
    iget-object v0, v12, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;->р:Ljava/util/ArrayList;

    .line 302
    .line 303
    if-eqz v0, :cond_10

    .line 304
    .line 305
    const/4 v4, 0x1

    .line 306
    goto :goto_9

    .line 307
    :cond_10
    const/4 v4, 0x0

    .line 308
    :goto_9
    if-eqz v4, :cond_11

    .line 309
    .line 310
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 311
    .line 312
    .line 313
    move-result v4

    .line 314
    if-eqz v4, :cond_11

    .line 315
    .line 316
    goto/16 :goto_5

    .line 317
    .line 318
    :cond_11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 319
    .line 320
    .line 321
    move-result v4

    .line 322
    const/4 v12, 0x0

    .line 323
    :goto_a
    if-ge v12, v4, :cond_8

    .line 324
    .line 325
    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object v14

    .line 329
    add-int/lit8 v12, v12, 0x1

    .line 330
    .line 331
    check-cast v14, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 332
    .line 333
    move-object/from16 v19, v0

    .line 334
    .line 335
    long-to-int v0, v6

    .line 336
    invoke-virtual {v14, v0}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A(I)Z

    .line 337
    .line 338
    .line 339
    move-result v14

    .line 340
    if-eqz v14, :cond_12

    .line 341
    .line 342
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 343
    .line 344
    .line 345
    move-result-object v16

    .line 346
    goto/16 :goto_5

    .line 347
    .line 348
    :cond_12
    move-object/from16 v0, v19

    .line 349
    .line 350
    goto :goto_a

    .line 351
    :cond_13
    move-object/from16 v15, p2

    .line 352
    .line 353
    move/from16 p1, v0

    .line 354
    .line 355
    move-object/from16 v18, v1

    .line 356
    .line 357
    move/from16 p4, v4

    .line 358
    .line 359
    const/16 p0, 0x0

    .line 360
    .line 361
    move-object/from16 v1, p3

    .line 362
    .line 363
    instance-of v0, v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 364
    .line 365
    if-eqz v0, :cond_16

    .line 366
    .line 367
    check-cast v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 368
    .line 369
    iget v0, v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Н:F

    .line 370
    .line 371
    const/4 v4, 0x0

    .line 372
    cmpg-float v0, v0, v4

    .line 373
    .line 374
    if-nez v0, :cond_14

    .line 375
    .line 376
    invoke-static {v14}, Lׅ/jv1;->K(Ljava/lang/Object;)Ljava/lang/Long;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    if-eqz v0, :cond_8

    .line 381
    .line 382
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 383
    .line 384
    .line 385
    move-result-wide v19

    .line 386
    iget v0, v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Р:I

    .line 387
    .line 388
    iget v4, v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->H:I

    .line 389
    .line 390
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    .line 391
    .line 392
    .line 393
    move-result v0

    .line 394
    int-to-long v6, v0

    .line 395
    iget v0, v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Р:I

    .line 396
    .line 397
    iget v4, v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->H:I

    .line 398
    .line 399
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    int-to-long v0, v0

    .line 404
    move-wide/from16 v23, v0

    .line 405
    .line 406
    move-wide/from16 v21, v6

    .line 407
    .line 408
    invoke-static/range {v19 .. v24}, Lkotlin/text/CharsKt;->A(JJJ)J

    .line 409
    .line 410
    .line 411
    move-result-wide v0

    .line 412
    long-to-int v1, v0

    .line 413
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 414
    .line 415
    .line 416
    move-result-object v16

    .line 417
    goto/16 :goto_5

    .line 418
    .line 419
    :cond_14
    instance-of v0, v14, Ljava/lang/Number;

    .line 420
    .line 421
    if-nez v0, :cond_15

    .line 422
    .line 423
    goto/16 :goto_5

    .line 424
    .line 425
    :cond_15
    check-cast v14, Ljava/lang/Number;

    .line 426
    .line 427
    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 428
    .line 429
    .line 430
    move-result-object v0

    .line 431
    invoke-static {v0}, Lkotlin/text/StringsKt;->toFloatOrNull(Ljava/lang/String;)Ljava/lang/Float;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    if-eqz v0, :cond_8

    .line 436
    .line 437
    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    .line 438
    .line 439
    .line 440
    move-result v0

    .line 441
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 442
    .line 443
    .line 444
    move-result v1

    .line 445
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    .line 446
    .line 447
    .line 448
    cmpg-float v1, v1, v4

    .line 449
    .line 450
    if-gtz v1, :cond_8

    .line 451
    .line 452
    iget v1, v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Р:I

    .line 453
    .line 454
    int-to-float v1, v1

    .line 455
    iget v4, v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Н:F

    .line 456
    .line 457
    div-float/2addr v1, v4

    .line 458
    iget v6, v12, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->H:I

    .line 459
    .line 460
    int-to-float v6, v6

    .line 461
    div-float/2addr v6, v4

    .line 462
    invoke-static {v1, v6}, Ljava/lang/Math;->min(FF)F

    .line 463
    .line 464
    .line 465
    move-result v4

    .line 466
    invoke-static {v1, v6}, Ljava/lang/Math;->max(FF)F

    .line 467
    .line 468
    .line 469
    move-result v1

    .line 470
    invoke-static {v0, v4, v1}, Lkotlin/text/CharsKt;->B(FFF)F

    .line 471
    .line 472
    .line 473
    move-result v0

    .line 474
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 475
    .line 476
    .line 477
    move-result-object v16

    .line 478
    goto/16 :goto_5

    .line 479
    .line 480
    :cond_16
    instance-of v0, v14, Ljava/lang/Boolean;

    .line 481
    .line 482
    if-eqz v0, :cond_8

    .line 483
    .line 484
    move-object/from16 v16, v14

    .line 485
    .line 486
    check-cast v16, Ljava/lang/Boolean;

    .line 487
    .line 488
    goto/16 :goto_5

    .line 489
    .line 490
    :goto_b
    if-eqz v0, :cond_17

    .line 491
    .line 492
    invoke-virtual {v9, v13, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 493
    .line 494
    .line 495
    :goto_c
    move/from16 v0, p1

    .line 496
    .line 497
    move/from16 v4, p4

    .line 498
    .line 499
    move-object/from16 v1, v18

    .line 500
    .line 501
    goto/16 :goto_2

    .line 502
    .line 503
    :cond_17
    add-int/lit8 v8, v8, 0x1

    .line 504
    .line 505
    goto :goto_c

    .line 506
    :cond_18
    move-object/from16 v15, p2

    .line 507
    .line 508
    goto/16 :goto_2

    .line 509
    .line 510
    :cond_19
    move-object/from16 v18, v1

    .line 511
    .line 512
    invoke-virtual/range {v18 .. v18}, Lorg/json/JSONObject;->length()I

    .line 513
    .line 514
    .line 515
    move-result v0

    .line 516
    sub-int/2addr v0, v10

    .line 517
    add-int v10, v0, v8

    .line 518
    .line 519
    new-instance v8, Lׅ/nv1;

    .line 520
    .line 521
    iget-wide v11, v3, Lׅ/lc0;->А:J

    .line 522
    .line 523
    iget-object v0, v3, Lׅ/lc0;->B:Ljava/lang/Object;

    .line 524
    .line 525
    move-object v13, v0

    .line 526
    check-cast v13, Ljava/lang/String;

    .line 527
    .line 528
    iget-object v0, v3, Lׅ/lc0;->A:Ljava/lang/Object;

    .line 529
    .line 530
    move-object v14, v0

    .line 531
    check-cast v14, Ljava/lang/String;

    .line 532
    .line 533
    invoke-direct/range {v8 .. v14}, Lׅ/nv1;-><init>(Ljava/util/HashMap;IJLjava/lang/String;Ljava/lang/String;)V

    .line 534
    .line 535
    .line 536
    return-object v8
.end method

.method public static final С(Landroid/util/JsonWriter;Lcom/maxmpz/audioplayer/plugin/SkinInfo;Landroid/content/res/Resources;Landroid/content/res/Resources;JLjava/lang/String;Ljava/util/HashMap;)V
    .locals 7

    .line 1
    iget v0, p1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->O:I

    .line 2
    .line 3
    ushr-int/lit8 v0, v0, 0x18

    .line 4
    .line 5
    const-string v1, "  "

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Landroid/util/JsonWriter;->setIndent(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/util/JsonWriter;->beginObject()Landroid/util/JsonWriter;

    .line 11
    .line 12
    .line 13
    const-string v1, "format"

    .line 14
    .line 15
    invoke-virtual {p0, v1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const-string v2, "poweramp-skin-settings"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 22
    .line 23
    .line 24
    const-string v1, "formatVersion"

    .line 25
    .line 26
    invoke-virtual {p0, v1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    const-wide/16 v2, 0x1

    .line 31
    .line 32
    invoke-virtual {v1, v2, v3}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 33
    .line 34
    .line 35
    const-string v1, "package"

    .line 36
    .line 37
    invoke-virtual {p0, v1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iget-object v2, p1, Lcom/maxmpz/audioplayer/plugin/SkinInfo;->C:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 44
    .line 45
    .line 46
    const-string v1, "skin"

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-static {p2, p1}, Lׅ/jv1;->C(Landroid/content/res/Resources;Lcom/maxmpz/audioplayer/plugin/SkinInfo;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v1, v2}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 57
    .line 58
    .line 59
    const-string v1, "skinName"

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    iget-object v2, p1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->В:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 68
    .line 69
    .line 70
    const-string v1, "skinBuild"

    .line 71
    .line 72
    invoke-virtual {p0, v1}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    invoke-virtual {v1, p4, p5}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 77
    .line 78
    .line 79
    const-string p4, "skinVersion"

    .line 80
    .line 81
    invoke-virtual {p0, p4}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 82
    .line 83
    .line 84
    move-result-object p4

    .line 85
    invoke-virtual {p4, p6}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 86
    .line 87
    .line 88
    const-string p4, "settings"

    .line 89
    .line 90
    invoke-virtual {p0, p4}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 91
    .line 92
    .line 93
    move-result-object p4

    .line 94
    invoke-virtual {p4}, Landroid/util/JsonWriter;->beginObject()Landroid/util/JsonWriter;

    .line 95
    .line 96
    .line 97
    new-instance p4, Ljava/util/ArrayList;

    .line 98
    .line 99
    invoke-direct {p4}, Ljava/util/ArrayList;-><init>()V

    .line 100
    .line 101
    .line 102
    iget-object p1, p1, Lcom/maxmpz/audioplayer/plugin/SkinBaseSubCatOptions;->К:Ljava/util/ArrayList;

    .line 103
    .line 104
    new-instance p5, Ljava/util/HashSet;

    .line 105
    .line 106
    invoke-direct {p5}, Ljava/util/HashSet;-><init>()V

    .line 107
    .line 108
    .line 109
    invoke-static {p1, p4, p5}, Lׅ/jv1;->В(Ljava/util/List;Ljava/util/ArrayList;Ljava/util/HashSet;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p4}, Ljava/util/ArrayList;->size()I

    .line 113
    .line 114
    .line 115
    move-result p1

    .line 116
    const/4 p5, 0x0

    .line 117
    const/4 p6, 0x0

    .line 118
    :goto_0
    if-ge p6, p1, :cond_7

    .line 119
    .line 120
    invoke-virtual {p4, p6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    add-int/lit8 p6, p6, 0x1

    .line 125
    .line 126
    check-cast v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;

    .line 127
    .line 128
    iget-object v2, v1, Lcom/maxmpz/audioplayer/plugin/SkinOption;->A:Ljava/lang/String;

    .line 129
    .line 130
    invoke-virtual {p7, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    if-nez v3, :cond_0

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_0
    instance-of v4, v1, Lcom/maxmpz/audioplayer/plugin/SkinSelectableSkinOptions;

    .line 138
    .line 139
    if-eqz v4, :cond_3

    .line 140
    .line 141
    instance-of v4, v3, Ljava/lang/Integer;

    .line 142
    .line 143
    if-eqz v4, :cond_6

    .line 144
    .line 145
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    if-eqz v1, :cond_1

    .line 154
    .line 155
    invoke-virtual {p0, v2}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    invoke-virtual {v1}, Landroid/util/JsonWriter;->nullValue()Landroid/util/JsonWriter;

    .line 160
    .line 161
    .line 162
    goto :goto_0

    .line 163
    :cond_1
    check-cast v3, Ljava/lang/Number;

    .line 164
    .line 165
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 166
    .line 167
    .line 168
    move-result v1

    .line 169
    invoke-static {v1, v0, p2, p3}, Lׅ/jv1;->p(IILandroid/content/res/Resources;Landroid/content/res/Resources;)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    if-eqz v1, :cond_2

    .line 174
    .line 175
    invoke-virtual {p0, v2}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 176
    .line 177
    .line 178
    move-result-object v2

    .line 179
    invoke-virtual {v2, v1}, Landroid/util/JsonWriter;->value(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 180
    .line 181
    .line 182
    goto :goto_0

    .line 183
    :cond_2
    invoke-virtual {p0, v2}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 184
    .line 185
    .line 186
    move-result-object v1

    .line 187
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    int-to-long v2, v2

    .line 192
    invoke-virtual {v1, v2, v3}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 193
    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_3
    instance-of v4, v1, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 197
    .line 198
    if-eqz v4, :cond_5

    .line 199
    .line 200
    move-object v4, v1

    .line 201
    check-cast v4, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;

    .line 202
    .line 203
    iget v4, v4, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->Н:F

    .line 204
    .line 205
    const/4 v5, 0x0

    .line 206
    cmpg-float v4, v4, v5

    .line 207
    .line 208
    if-nez v4, :cond_4

    .line 209
    .line 210
    instance-of v4, v3, Ljava/lang/Integer;

    .line 211
    .line 212
    if-eqz v4, :cond_6

    .line 213
    .line 214
    invoke-virtual {p0, v2}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    check-cast v3, Ljava/lang/Number;

    .line 219
    .line 220
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 221
    .line 222
    .line 223
    move-result v2

    .line 224
    int-to-long v2, v2

    .line 225
    invoke-virtual {v1, v2, v3}, Landroid/util/JsonWriter;->value(J)Landroid/util/JsonWriter;

    .line 226
    .line 227
    .line 228
    goto :goto_0

    .line 229
    :cond_4
    instance-of v4, v3, Ljava/lang/Float;

    .line 230
    .line 231
    if-eqz v4, :cond_6

    .line 232
    .line 233
    move-object v4, v3

    .line 234
    check-cast v4, Ljava/lang/Number;

    .line 235
    .line 236
    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    .line 237
    .line 238
    .line 239
    move-result v5

    .line 240
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 241
    .line 242
    .line 243
    move-result v5

    .line 244
    const v6, 0x7f7fffff    # Float.MAX_VALUE

    .line 245
    .line 246
    .line 247
    cmpg-float v5, v5, v6

    .line 248
    .line 249
    if-gtz v5, :cond_6

    .line 250
    .line 251
    invoke-virtual {p0, v2}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-virtual {v1, v4}, Landroid/util/JsonWriter;->value(Ljava/lang/Number;)Landroid/util/JsonWriter;

    .line 256
    .line 257
    .line 258
    goto/16 :goto_0

    .line 259
    .line 260
    :cond_5
    instance-of v4, v3, Ljava/lang/Boolean;

    .line 261
    .line 262
    if-eqz v4, :cond_6

    .line 263
    .line 264
    invoke-virtual {p0, v2}, Landroid/util/JsonWriter;->name(Ljava/lang/String;)Landroid/util/JsonWriter;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    check-cast v3, Ljava/lang/Boolean;

    .line 269
    .line 270
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 271
    .line 272
    .line 273
    move-result v2

    .line 274
    invoke-virtual {v1, v2}, Landroid/util/JsonWriter;->value(Z)Landroid/util/JsonWriter;

    .line 275
    .line 276
    .line 277
    goto/16 :goto_0

    .line 278
    .line 279
    :cond_6
    new-instance v4, Ljava/lang/StringBuilder;

    .line 280
    .line 281
    const-string v5, "writeSkinSettingsJson SKIP bad stored value key="

    .line 282
    .line 283
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 284
    .line 285
    .line 286
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 287
    .line 288
    .line 289
    const-string v2, " value="

    .line 290
    .line 291
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 295
    .line 296
    .line 297
    const-string v2, " option="

    .line 298
    .line 299
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 300
    .line 301
    .line 302
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 303
    .line 304
    .line 305
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 306
    .line 307
    .line 308
    move-result-object v1

    .line 309
    const-string v2, "SkinSettingsJson"

    .line 310
    .line 311
    invoke-static {v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 312
    .line 313
    .line 314
    goto/16 :goto_0

    .line 315
    .line 316
    :cond_7
    invoke-virtual {p0}, Landroid/util/JsonWriter;->endObject()Landroid/util/JsonWriter;

    .line 317
    .line 318
    .line 319
    invoke-virtual {p0}, Landroid/util/JsonWriter;->endObject()Landroid/util/JsonWriter;

    .line 320
    .line 321
    .line 322
    invoke-virtual {p0}, Landroid/util/JsonWriter;->flush()V

    .line 323
    .line 324
    .line 325
    return-void
.end method

.method public static Х(Landroid/content/Context;)Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getMainExecutor()Ljava/util/concurrent/Executor;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static о(Landroid/view/ViewConfiguration;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewConfiguration;->shouldShowMenuShortcutsWhenKeyboardPresent()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final р(Ljava/io/InputStream;)Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Lׅ/ci;

    .line 2
    .line 3
    const-wide/32 v1, 0x40001

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p0, v1, v2}, Lׅ/ci;-><init>(Ljava/io/InputStream;J)V

    .line 7
    .line 8
    .line 9
    :try_start_0
    new-instance p0, Ljava/io/ByteArrayOutputStream;

    .line 10
    .line 11
    const/16 v1, 0x2000

    .line 12
    .line 13
    invoke-direct {p0, v1}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, p0}, Lkotlin/io/CloseableKt;->copyTo$default(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/io/ByteArrayOutputStream;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/high16 v2, 0x40000

    .line 24
    .line 25
    if-le v1, v2, :cond_0

    .line 26
    .line 27
    const-string p0, "SkinSettingsJson"

    .line 28
    .line 29
    const-string v1, "readSkinSettingsText FAIL file is too large"

    .line 30
    .line 31
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/io/FilterInputStream;->close()V

    .line 35
    .line 36
    .line 37
    const/4 p0, 0x0

    .line 38
    return-object p0

    .line 39
    :catchall_0
    move-exception p0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    :try_start_1
    const-string v1, "UTF-8"

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    invoke-virtual {v0}, Ljava/io/FilterInputStream;->close()V

    .line 48
    .line 49
    .line 50
    return-object p0

    .line 51
    :goto_0
    :try_start_2
    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 52
    :catchall_1
    move-exception v1

    .line 53
    invoke-static {v0, p0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 54
    .line 55
    .line 56
    throw v1
.end method

.method public static у(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p0, Landroid/graphics/drawable/Icon;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/drawable/Icon;->getType()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final х(Landroid/content/pm/PackageInfo;)J
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1c

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0

    .line 12
    :cond_0
    iget p0, p0, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 13
    .line 14
    int-to-long v0, p0

    .line 15
    return-wide v0
.end method
