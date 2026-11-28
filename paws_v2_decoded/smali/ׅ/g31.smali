.class public final Lׅ/g31;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final B:Lׅ/s21;

.field public В:I


# direct methods
.method public constructor <init>(Lcom/maxmpz/app/base/BaseApplication;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 5
    .line 6
    const-string v1, "samsung"

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 16
    .line 17
    const/16 v2, 0x1f

    .line 18
    .line 19
    if-lt v0, v2, :cond_0

    .line 20
    .line 21
    new-instance v0, Lׅ/f31;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    new-instance v2, Lׅ/e31;

    .line 28
    .line 29
    invoke-direct {v2}, Lׅ/e31;-><init>()V

    .line 30
    .line 31
    .line 32
    const/16 v3, 0x18

    .line 33
    .line 34
    if-lt v0, v3, :cond_1

    .line 35
    .line 36
    :try_start_0
    const-string v0, "com.samsung.android.os.SemPerfManager"

    .line 37
    .line 38
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v3, "onSmoothScrollEvent"

    .line 43
    .line 44
    const/4 v4, 0x1

    .line 45
    new-array v4, v4, [Ljava/lang/Class;

    .line 46
    .line 47
    sget-object v5, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 48
    .line 49
    const/4 v6, 0x0

    .line 50
    aput-object v5, v4, v6

    .line 51
    .line 52
    invoke-virtual {v0, v3, v4}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    iput-object v0, v2, Lׅ/e31;->b:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    const-string v3, "PerfBoost"

    .line 61
    .line 62
    const-string v4, ""

    .line 63
    .line 64
    invoke-static {v3, v4, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 65
    .line 66
    .line 67
    :cond_1
    :goto_0
    move-object v0, v2

    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move-object v0, v1

    .line 70
    :goto_1
    if-eqz v0, :cond_3

    .line 71
    .line 72
    invoke-virtual {v0}, Lׅ/s21;->n()Z

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    if-nez v2, :cond_3

    .line 77
    .line 78
    goto :goto_2

    .line 79
    :cond_3
    move-object v1, v0

    .line 80
    :goto_2
    if-nez v1, :cond_4

    .line 81
    .line 82
    new-instance v1, Lׅ/e31;

    .line 83
    .line 84
    invoke-direct {v1, p1}, Lׅ/e31;-><init>(Lcom/maxmpz/app/base/BaseApplication;)V

    .line 85
    .line 86
    .line 87
    :cond_4
    iput-object v1, p0, Lׅ/g31;->B:Lׅ/s21;

    .line 88
    .line 89
    return-void
.end method

.method public static B(Landroid/content/Context;)Lׅ/g31;
    .locals 1

    .line 1
    instance-of v0, p0, Landroid/app/Application;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    :cond_0
    const-string v0, "__PerfBoost"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lׅ/g31;

    .line 16
    .line 17
    return-object p0
.end method


# virtual methods
.method public final А()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/g31;->В:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lׅ/g31;->B:Lׅ/s21;

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/s21;->V()Z

    .line 8
    .line 9
    .line 10
    :cond_0
    iget v0, p0, Lׅ/g31;->В:I

    .line 11
    .line 12
    add-int/lit8 v0, v0, 0x1

    .line 13
    .line 14
    iput v0, p0, Lׅ/g31;->В:I

    .line 15
    .line 16
    return-void
.end method

.method public final В()V
    .locals 1

    .line 1
    iget v0, p0, Lׅ/g31;->В:I

    .line 2
    .line 3
    if-lez v0, :cond_0

    .line 4
    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    iput v0, p0, Lׅ/g31;->В:I

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lׅ/g31;->B:Lׅ/s21;

    .line 12
    .line 13
    invoke-virtual {v0}, Lׅ/s21;->W()Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
