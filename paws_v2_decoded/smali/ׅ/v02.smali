.class public abstract Lׅ/v02;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final В:Lcom/maxmpz/audioplayer/Application;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/v02;->В:Lcom/maxmpz/audioplayer/Application;

    .line 5
    .line 6
    return-void
.end method

.method public static В(Landroid/content/Context;)Lׅ/v02;
    .locals 3

    .line 1
    instance-of v0, p0, Lׅ/u02;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lׅ/u02;

    .line 6
    .line 7
    check-cast p0, Lcom/maxmpz/app/base/BaseApplication;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    instance-of v1, v0, Lׅ/u02;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    check-cast v0, Lׅ/u02;

    .line 21
    .line 22
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 23
    .line 24
    iget-object p0, v0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 25
    .line 26
    return-object p0

    .line 27
    :cond_1
    const-class v0, Lׅ/u02;

    .line 28
    .line 29
    invoke-static {p0, v0}, Lcom/maxmpz/utils/AUtils;->a(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Context;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lׅ/u02;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    check-cast v0, Lcom/maxmpz/app/base/BaseApplication;

    .line 38
    .line 39
    iget-object p0, v0, Lcom/maxmpz/app/base/BaseApplication;->d:Lׅ/sv1;

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-string v1, "__ThemeManager"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Lׅ/v02;

    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    return-object v0

    .line 57
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 58
    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    .line 60
    .line 61
    const-string v2, "context="

    .line 62
    .line 63
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    throw v0
.end method


# virtual methods
.method public abstract A(Ljava/lang/Throwable;Landroid/app/Activity;)V
.end method

.method public abstract B(IF)F
.end method

.method public final А(Landroid/content/res/TypedArray;IF)F
    .locals 2

    .line 1
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getType(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const/16 v1, 0x12

    .line 9
    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {p0, v0, p3}, Lׅ/v02;->B(IF)F

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    return p1

    .line 24
    :cond_1
    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    return p1
.end method

.method public abstract х()V
.end method
