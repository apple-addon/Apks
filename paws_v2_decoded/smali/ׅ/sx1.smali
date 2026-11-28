.class public final Lׅ/sx1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/dd;


# instance fields
.field public final A:Ljava/lang/Object;

.field public B:Z

.field public K:Ljava/lang/Object;

.field public X:Ljava/lang/Object;

.field public x:Ljava/lang/Object;

.field public y:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Handler;Lׅ/e11;)V
    .locals 0

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    iput-object p1, p0, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 13
    iput-object p2, p0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 14
    iput-object p3, p0, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 15
    const-string p2, "usb"

    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type android.hardware.usb.UsbManager"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Landroid/hardware/usb/UsbManager;

    iput-object p1, p0, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 16
    new-instance p1, Lׅ/j52;

    const/4 p2, 0x0

    invoke-direct {p1, p2, p0}, Lׅ/j52;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, Lׅ/sx1;->K:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/Application;)V
    .locals 0

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 18
    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    iput-object p1, p0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 19
    new-instance p1, Lׅ/l42;

    .line 20
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 21
    iput-object p1, p0, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 22
    new-instance p1, Lׅ/l42;

    .line 23
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, Lׅ/sx1;->y:Ljava/lang/Object;

    const/4 p1, 0x1

    .line 25
    iput-boolean p1, p0, Lׅ/sx1;->B:Z

    return-void
.end method

.method public constructor <init>(Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;Z[Ljava/lang/String;[Ljava/lang/String;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 4
    iput-boolean p2, p0, Lׅ/sx1;->B:Z

    .line 5
    iput-object p3, p0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 6
    iput-object p4, p0, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 7
    new-instance p2, Ljava/util/concurrent/ConcurrentSkipListMap;

    invoke-direct {p2}, Ljava/util/concurrent/ConcurrentSkipListMap;-><init>()V

    iput-object p2, p0, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    sget-object p2, Landroid/os/Environment;->DIRECTORY_MUSIC:Ljava/lang/String;

    const-string p3, "Android/data/"

    const-string p4, "/files/"

    .line 9
    invoke-static {p3, p1, p4, p2}, Lׅ/hw1;->Р(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 10
    iput-object p1, p0, Lׅ/sx1;->K:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lׅ/a90;Lׅ/v5;Lׅ/y5;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lׅ/sx1;->K:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-object p1, p0, Lׅ/sx1;->x:Ljava/lang/Object;

    iput-object p1, p0, Lׅ/sx1;->y:Ljava/lang/Object;

    const/4 p1, 0x0

    iput-boolean p1, p0, Lׅ/sx1;->B:Z

    iput-object p2, p0, Lׅ/sx1;->A:Ljava/lang/Object;

    iput-object p3, p0, Lׅ/sx1;->X:Ljava/lang/Object;

    return-void
.end method

.method public static А(ILjava/lang/String;Ljava/lang/String;)Z
    .locals 2

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/2addr v0, p0

    .line 6
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eq v1, v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-le v1, v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    const/16 v1, 0x2f

    .line 23
    .line 24
    if-ne v0, v1, :cond_1

    .line 25
    .line 26
    :cond_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-static {p0, p1, v0, p2}, Lkotlin/text/StringsKt;->o(ILjava/lang/String;ILjava/lang/String;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_1

    .line 35
    .line 36
    const/4 p0, 0x1

    .line 37
    return p0

    .line 38
    :cond_1
    const/4 p0, 0x0

    .line 39
    return p0
.end method


# virtual methods
.method public A(Ljava/lang/String;Lׅ/gk1;J)Z
    .locals 11

    .line 1
    iget-boolean v0, p0, Lׅ/sx1;->B:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    goto/16 :goto_4

    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, [Ljava/lang/String;

    .line 11
    .line 12
    array-length v2, v0

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    const/4 v4, 0x1

    .line 15
    if-ge v3, v2, :cond_2

    .line 16
    .line 17
    aget-object v5, v0, v3

    .line 18
    .line 19
    invoke-static {p1, v5}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-eqz v5, :cond_1

    .line 24
    .line 25
    iget-object v0, p0, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v5, v0

    .line 28
    check-cast v5, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;

    .line 29
    .line 30
    iget-object v0, p0, Lׅ/sx1;->y:Ljava/lang/Object;

    .line 31
    .line 32
    move-object v7, v0

    .line 33
    check-cast v7, Ljava/util/concurrent/ConcurrentSkipListMap;

    .line 34
    .line 35
    move-object v6, p1

    .line 36
    move-object v8, p2

    .line 37
    move-wide v9, p3

    .line 38
    invoke-static/range {v5 .. v10}, Lׅ/pl2;->a(Landroid/content/Context;Ljava/lang/String;Ljava/util/concurrent/ConcurrentSkipListMap;Lׅ/gk1;J)Lׅ/j1;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    sget-object p2, Lׅ/j1;->B:Lׅ/j1;

    .line 43
    .line 44
    if-eq p1, p2, :cond_8

    .line 45
    .line 46
    goto :goto_3

    .line 47
    :cond_1
    move-object v6, p1

    .line 48
    move-object v8, p2

    .line 49
    move-wide v9, p3

    .line 50
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    move-object v6, p1

    .line 54
    iget-object p1, p0, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p1, [Ljava/lang/String;

    .line 57
    .line 58
    if-eqz p1, :cond_8

    .line 59
    .line 60
    const-string p2, "/storage/"

    .line 61
    .line 62
    invoke-static {v6, p2}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 63
    .line 64
    .line 65
    move-result p2

    .line 66
    if-eqz p2, :cond_8

    .line 67
    .line 68
    const-string p2, "emulated/"

    .line 69
    .line 70
    const/16 p3, 0x9

    .line 71
    .line 72
    invoke-static {p3, v6, p2}, Lkotlin/text/StringsKt;->k(ILjava/lang/String;Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-eqz p2, :cond_3

    .line 77
    .line 78
    goto :goto_4

    .line 79
    :cond_3
    const/16 p2, 0x2f

    .line 80
    .line 81
    const/4 p4, 0x4

    .line 82
    invoke-static {v6, p2, p3, p4}, Lkotlin/text/StringsKt;->P(Ljava/lang/CharSequence;CII)I

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    if-ltz p2, :cond_8

    .line 87
    .line 88
    array-length p3, p1

    .line 89
    const/4 p4, 0x0

    .line 90
    :goto_1
    if-ge p4, p3, :cond_5

    .line 91
    .line 92
    aget-object v0, p1, p4

    .line 93
    .line 94
    invoke-static {v6, v0}, Lkotlin/text/StringsKt;->j(Ljava/lang/String;Ljava/lang/String;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_4

    .line 99
    .line 100
    goto :goto_4

    .line 101
    :cond_4
    add-int/lit8 p4, p4, 0x1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_5
    add-int/2addr p2, v4

    .line 105
    iget-object p1, p0, Lׅ/sx1;->K:Ljava/lang/Object;

    .line 106
    .line 107
    check-cast p1, Ljava/lang/String;

    .line 108
    .line 109
    invoke-static {p2, v6, p1}, Lׅ/sx1;->А(ILjava/lang/String;Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result p1

    .line 113
    if-nez p1, :cond_7

    .line 114
    .line 115
    const/4 p1, 0x0

    .line 116
    :goto_2
    const/4 p3, 0x7

    .line 117
    if-ge p1, p3, :cond_8

    .line 118
    .line 119
    sget-object p3, Lׅ/ei1;->y:[Ljava/lang/String;

    .line 120
    .line 121
    aget-object p3, p3, p1

    .line 122
    .line 123
    invoke-static {p2, v6, p3}, Lׅ/sx1;->А(ILjava/lang/String;Ljava/lang/String;)Z

    .line 124
    .line 125
    .line 126
    move-result p3

    .line 127
    if-eqz p3, :cond_6

    .line 128
    .line 129
    goto :goto_3

    .line 130
    :cond_6
    add-int/lit8 p1, p1, 0x1

    .line 131
    .line 132
    goto :goto_2

    .line 133
    :cond_7
    :goto_3
    return v4

    .line 134
    :cond_8
    :goto_4
    return v1
.end method

.method public B(Lׅ/l42;)V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lׅ/sx1;->B:Z

    .line 2
    .line 3
    const/16 v1, 0x64

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lׅ/my1;->X()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/16 v0, 0x64

    .line 13
    .line 14
    :goto_0
    const/4 v2, 0x0

    .line 15
    iput v2, p1, Lׅ/l42;->В:I

    .line 16
    .line 17
    iget v2, p1, Lׅ/l42;->X:I

    .line 18
    .line 19
    int-to-long v2, v2

    .line 20
    iget v4, p1, Lׅ/l42;->у:I

    .line 21
    .line 22
    if-eq v0, v1, :cond_7

    .line 23
    .line 24
    const-wide/16 v5, 0x0

    .line 25
    .line 26
    cmp-long v7, v2, v5

    .line 27
    .line 28
    if-lez v7, :cond_7

    .line 29
    .line 30
    if-gtz v4, :cond_1

    .line 31
    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/16 v5, 0x140

    .line 34
    .line 35
    if-le v0, v1, :cond_3

    .line 36
    .line 37
    mul-int/lit8 v6, v4, 0x64

    .line 38
    .line 39
    div-int/2addr v6, v5

    .line 40
    if-ge v6, v1, :cond_2

    .line 41
    .line 42
    const/16 v6, 0x64

    .line 43
    .line 44
    :cond_2
    if-le v0, v6, :cond_3

    .line 45
    .line 46
    move v0, v6

    .line 47
    :cond_3
    int-to-long v6, v0

    .line 48
    mul-long v6, v6, v2

    .line 49
    .line 50
    const/16 v8, 0x32

    .line 51
    .line 52
    int-to-long v8, v8

    .line 53
    add-long/2addr v6, v8

    .line 54
    int-to-long v8, v1

    .line 55
    div-long/2addr v6, v8

    .line 56
    if-le v0, v1, :cond_5

    .line 57
    .line 58
    int-to-long v0, v4

    .line 59
    mul-long v0, v0, v2

    .line 60
    .line 61
    int-to-long v8, v5

    .line 62
    div-long/2addr v0, v8

    .line 63
    cmp-long v5, v0, v2

    .line 64
    .line 65
    if-gez v5, :cond_4

    .line 66
    .line 67
    move-wide v0, v2

    .line 68
    :cond_4
    cmp-long v5, v6, v0

    .line 69
    .line 70
    if-lez v5, :cond_5

    .line 71
    .line 72
    move-wide v6, v0

    .line 73
    :cond_5
    cmp-long v0, v6, v2

    .line 74
    .line 75
    if-nez v0, :cond_6

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_6
    long-to-int v0, v6

    .line 79
    iput v0, p1, Lׅ/l42;->В:I

    .line 80
    .line 81
    iget v1, p1, Lׅ/l42;->x:I

    .line 82
    .line 83
    int-to-long v5, v1

    .line 84
    mul-long v5, v5, v2

    .line 85
    .line 86
    int-to-long v7, v0

    .line 87
    div-long/2addr v5, v7

    .line 88
    long-to-int v1, v5

    .line 89
    iput v1, p1, Lׅ/l42;->B:I

    .line 90
    .line 91
    iget v1, p1, Lׅ/l42;->y:I

    .line 92
    .line 93
    int-to-long v5, v1

    .line 94
    mul-long v5, v5, v2

    .line 95
    .line 96
    div-long/2addr v5, v7

    .line 97
    long-to-int v1, v5

    .line 98
    iput v1, p1, Lׅ/l42;->А:I

    .line 99
    .line 100
    int-to-long v4, v4

    .line 101
    mul-long v4, v4, v2

    .line 102
    .line 103
    div-long/2addr v4, v7

    .line 104
    long-to-int v1, v4

    .line 105
    iput v1, p1, Lׅ/l42;->A:I

    .line 106
    .line 107
    iget v1, p1, Lׅ/l42;->К:I

    .line 108
    .line 109
    iput v1, p1, Lׅ/l42;->х:I

    .line 110
    .line 111
    int-to-float v0, v0

    .line 112
    const/high16 v1, 0x42c80000    # 100.0f

    .line 113
    .line 114
    mul-float v0, v0, v1

    .line 115
    .line 116
    long-to-float v1, v2

    .line 117
    div-float/2addr v0, v1

    .line 118
    invoke-static {v0}, Lkotlin/math/MathKt;->А(F)I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    iput v0, p1, Lׅ/l42;->Х:I

    .line 123
    .line 124
    :cond_7
    :goto_1
    return-void
.end method

.method public X(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/sx1;->K:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/a90;

    .line 4
    .line 5
    iget-object v0, v0, Lׅ/a90;->у:Lj$/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    iget-object v1, p0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v1, Lׅ/y5;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lׅ/oc2;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Lׅ/oc2;->К(Lcom/google/android/gms/common/ConnectionResult;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public В(Lcom/google/android/gms/common/ConnectionResult;)V
    .locals 3

    .line 1
    new-instance v0, Lׅ/xj2;

    .line 2
    .line 3
    const/16 v1, 0x10

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, p0, p1, v1, v2}, Lׅ/xj2;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lׅ/sx1;->K:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p1, Lׅ/a90;

    .line 12
    .line 13
    iget-object p1, p1, Lׅ/a90;->Н:Lׅ/fd;

    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public Х(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;Landroid/content/res/Resources;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lׅ/l42;

    .line 4
    .line 5
    invoke-virtual {v0}, Lׅ/l42;->B()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 10
    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    :cond_0
    invoke-virtual {p3, p1, p2}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object v1, p0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, Landroid/content/res/Resources;

    .line 24
    .line 25
    iget-object v2, p0, Lׅ/sx1;->K:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v2, Landroid/content/res/Configuration;

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    new-instance v2, Landroid/content/res/Configuration;

    .line 32
    .line 33
    invoke-direct {v2}, Landroid/content/res/Configuration;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v2, p0, Lׅ/sx1;->K:Ljava/lang/Object;

    .line 37
    .line 38
    :cond_2
    invoke-virtual {v2, p1}, Landroid/content/res/Configuration;->setTo(Landroid/content/res/Configuration;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v2}, Lׅ/l42;->В(Landroid/content/res/Configuration;)V

    .line 42
    .line 43
    .line 44
    if-ne p3, v1, :cond_4

    .line 45
    .line 46
    iget-object p3, p0, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p3, Lcom/maxmpz/audioplayer/Application;

    .line 49
    .line 50
    invoke-virtual {p3}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p3

    .line 54
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object p3

    .line 58
    if-nez p2, :cond_3

    .line 59
    .line 60
    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    goto :goto_0

    .line 65
    :cond_3
    move-object v0, p2

    .line 66
    :goto_0
    invoke-virtual {p3, p1, v0}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 67
    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_4
    if-nez p2, :cond_5

    .line 71
    .line 72
    invoke-virtual {p3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    goto :goto_1

    .line 77
    :cond_5
    move-object p1, p2

    .line 78
    :goto_1
    invoke-virtual {p3, v2, p1}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 79
    .line 80
    .line 81
    :goto_2
    if-nez p2, :cond_6

    .line 82
    .line 83
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 84
    .line 85
    .line 86
    move-result-object p2

    .line 87
    :cond_6
    invoke-virtual {v1, v2, p2}, Landroid/content/res/Resources;->updateConfiguration(Landroid/content/res/Configuration;Landroid/util/DisplayMetrics;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method

.method public х(Lׅ/l42;Z)Landroid/content/res/Resources;
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/sx1;->A:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/maxmpz/audioplayer/Application;

    .line 4
    .line 5
    iget-object v1, p0, Lׅ/sx1;->x:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, Lׅ/l42;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-virtual {p1, v1, v2}, Lׅ/l42;->А(Lׅ/l42;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    iget v3, p1, Lׅ/l42;->В:I

    .line 15
    .line 16
    iput v3, v1, Lׅ/l42;->В:I

    .line 17
    .line 18
    iget v3, p1, Lׅ/l42;->B:I

    .line 19
    .line 20
    iput v3, v1, Lׅ/l42;->B:I

    .line 21
    .line 22
    iget v3, p1, Lׅ/l42;->А:I

    .line 23
    .line 24
    iput v3, v1, Lׅ/l42;->А:I

    .line 25
    .line 26
    iget v3, p1, Lׅ/l42;->A:I

    .line 27
    .line 28
    iput v3, v1, Lׅ/l42;->A:I

    .line 29
    .line 30
    iget v3, p1, Lׅ/l42;->х:I

    .line 31
    .line 32
    iput v3, v1, Lׅ/l42;->х:I

    .line 33
    .line 34
    iget v3, p1, Lׅ/l42;->Х:I

    .line 35
    .line 36
    iput v3, v1, Lׅ/l42;->Х:I

    .line 37
    .line 38
    iget v3, p1, Lׅ/l42;->X:I

    .line 39
    .line 40
    iput v3, v1, Lׅ/l42;->X:I

    .line 41
    .line 42
    iget v3, p1, Lׅ/l42;->x:I

    .line 43
    .line 44
    iput v3, v1, Lׅ/l42;->x:I

    .line 45
    .line 46
    iget v3, p1, Lׅ/l42;->y:I

    .line 47
    .line 48
    iput v3, v1, Lׅ/l42;->y:I

    .line 49
    .line 50
    iget v3, p1, Lׅ/l42;->у:I

    .line 51
    .line 52
    iput v3, v1, Lׅ/l42;->у:I

    .line 53
    .line 54
    iget v3, p1, Lׅ/l42;->К:I

    .line 55
    .line 56
    iput v3, v1, Lׅ/l42;->К:I

    .line 57
    .line 58
    if-eqz v2, :cond_0

    .line 59
    .line 60
    if-nez p2, :cond_0

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_0
    iget-object p2, p0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p2, Landroid/content/res/Resources;

    .line 66
    .line 67
    invoke-virtual {p1}, Lׅ/l42;->B()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_1

    .line 72
    .line 73
    new-instance v1, Landroid/content/res/Configuration;

    .line 74
    .line 75
    invoke-direct {v1}, Landroid/content/res/Configuration;-><init>()V

    .line 76
    .line 77
    .line 78
    const/4 v2, 0x0

    .line 79
    iput v2, v1, Landroid/content/res/Configuration;->fontScale:F

    .line 80
    .line 81
    invoke-virtual {p1, v1}, Lׅ/l42;->В(Landroid/content/res/Configuration;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    goto :goto_0

    .line 93
    :cond_1
    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    :goto_0
    if-ne p1, p2, :cond_2

    .line 102
    .line 103
    :goto_1
    const/4 p1, 0x0

    .line 104
    return-object p1

    .line 105
    :cond_2
    iput-object p1, p0, Lׅ/sx1;->X:Ljava/lang/Object;

    .line 106
    .line 107
    return-object p2
.end method
