.class public final Lvg/B;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final f:Ljava/util/HashMap;

.field public static final g:Ljava/lang/String;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lvg/K;

.field public final c:Lvg/a;

.field public final d:LEg/a;

.field public final e:LDg/h;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lvg/B;->f:Ljava/util/HashMap;

    .line 7
    .line 8
    const/4 v1, 0x5

    .line 9
    const-string v2, "armeabi"

    .line 10
    .line 11
    const/4 v3, 0x6

    .line 12
    const-string v4, "armeabi-v7a"

    .line 13
    .line 14
    invoke-static {v1, v0, v2, v3, v4}, LA/b;->f(ILjava/util/HashMap;Ljava/lang/String;ILjava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const/16 v1, 0x9

    .line 18
    .line 19
    const-string v2, "arm64-v8a"

    .line 20
    .line 21
    const/4 v3, 0x0

    .line 22
    const-string v4, "x86"

    .line 23
    .line 24
    invoke-static {v1, v0, v2, v3, v4}, LA/b;->f(ILjava/util/HashMap;Ljava/lang/String;ILjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    const-string v2, "x86_64"

    .line 33
    .line 34
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 38
    .line 39
    const-string v0, "Crashlytics Android SDK/19.4.1"

    .line 40
    .line 41
    sput-object v0, Lvg/B;->g:Ljava/lang/String;

    .line 42
    .line 43
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lvg/K;Lvg/a;LEg/a;LDg/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lvg/B;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lvg/B;->b:Lvg/K;

    .line 7
    .line 8
    iput-object p3, p0, Lvg/B;->c:Lvg/a;

    .line 9
    .line 10
    iput-object p4, p0, Lvg/B;->d:LEg/a;

    .line 11
    .line 12
    iput-object p5, p0, Lvg/B;->e:LDg/h;

    .line 13
    .line 14
    return-void
.end method

.method public static c(LEg/d;I)Lyg/p;
    .locals 7

    .line 1
    iget-object v1, p0, LEg/d;->b:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iget-object v2, p0, LEg/d;->c:[Ljava/lang/StackTraceElement;

    .line 5
    .line 6
    if-eqz v2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    new-array v2, v0, [Ljava/lang/StackTraceElement;

    .line 10
    .line 11
    :goto_0
    const/16 v3, 0x8

    .line 12
    .line 13
    iget-object v4, p0, LEg/d;->d:LEg/d;

    .line 14
    .line 15
    if-lt p1, v3, :cond_1

    .line 16
    .line 17
    move-object v3, v4

    .line 18
    :goto_1
    if-eqz v3, :cond_1

    .line 19
    .line 20
    add-int/lit8 v0, v0, 0x1

    .line 21
    .line 22
    iget-object v3, v3, LEg/d;->d:LEg/d;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move v5, v0

    .line 26
    const/4 v0, 0x4

    .line 27
    invoke-static {v2, v0}, Lvg/B;->d([Ljava/lang/StackTraceElement;I)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    if-eqz v3, :cond_5

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    const/4 v2, 0x1

    .line 35
    or-int/2addr v0, v2

    .line 36
    int-to-byte v0, v0

    .line 37
    const/4 v6, 0x0

    .line 38
    if-eqz v4, :cond_2

    .line 39
    .line 40
    if-nez v5, :cond_2

    .line 41
    .line 42
    add-int/2addr p1, v2

    .line 43
    invoke-static {v4, p1}, Lvg/B;->c(LEg/d;I)Lyg/p;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    :cond_2
    move-object v4, v6

    .line 48
    if-ne v0, v2, :cond_3

    .line 49
    .line 50
    new-instance v0, Lyg/p;

    .line 51
    .line 52
    iget-object v2, p0, LEg/d;->a:Ljava/lang/String;

    .line 53
    .line 54
    invoke-direct/range {v0 .. v5}, Lyg/p;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lyg/F$e$d$a$b$b;I)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_3
    new-instance p0, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 61
    .line 62
    .line 63
    and-int/lit8 p1, v0, 0x1

    .line 64
    .line 65
    if-nez p1, :cond_4

    .line 66
    .line 67
    const-string p1, " overflowCount"

    .line 68
    .line 69
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 73
    .line 74
    const-string v0, "Missing required properties:"

    .line 75
    .line 76
    invoke-static {v0, p0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    throw p1

    .line 84
    :cond_5
    new-instance p0, Ljava/lang/NullPointerException;

    .line 85
    .line 86
    const-string p1, "Null frames"

    .line 87
    .line 88
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    throw p0
.end method

.method public static d([Ljava/lang/StackTraceElement;I)Ljava/util/List;
    .locals 12

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    array-length v1, p0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_3

    .line 9
    .line 10
    aget-object v3, p0, v2

    .line 11
    .line 12
    new-instance v4, Lyg/s$a;

    .line 13
    .line 14
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput p1, v4, Lyg/s$a;->e:I

    .line 18
    .line 19
    iget-byte v5, v4, Lyg/s$a;->f:B

    .line 20
    .line 21
    or-int/lit8 v5, v5, 0x4

    .line 22
    .line 23
    int-to-byte v5, v5

    .line 24
    iput-byte v5, v4, Lyg/s$a;->f:B

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->isNativeMethod()Z

    .line 27
    .line 28
    .line 29
    move-result v5

    .line 30
    const-wide/16 v6, 0x0

    .line 31
    .line 32
    if-eqz v5, :cond_0

    .line 33
    .line 34
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    int-to-long v8, v5

    .line 39
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 40
    .line 41
    .line 42
    move-result-wide v8

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    move-wide v8, v6

    .line 45
    :goto_1
    new-instance v5, Ljava/lang/StringBuilder;

    .line 46
    .line 47
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v10

    .line 54
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v10, "."

    .line 58
    .line 59
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v10

    .line 66
    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v5

    .line 73
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getFileName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->isNativeMethod()Z

    .line 78
    .line 79
    .line 80
    move-result v11

    .line 81
    if-nez v11, :cond_1

    .line 82
    .line 83
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    if-lez v11, :cond_1

    .line 88
    .line 89
    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getLineNumber()I

    .line 90
    .line 91
    .line 92
    move-result v3

    .line 93
    int-to-long v6, v3

    .line 94
    :cond_1
    iput-wide v8, v4, Lyg/s$a;->a:J

    .line 95
    .line 96
    iget-byte v3, v4, Lyg/s$a;->f:B

    .line 97
    .line 98
    or-int/lit8 v3, v3, 0x1

    .line 99
    .line 100
    int-to-byte v3, v3

    .line 101
    iput-byte v3, v4, Lyg/s$a;->f:B

    .line 102
    .line 103
    if-eqz v5, :cond_2

    .line 104
    .line 105
    iput-object v5, v4, Lyg/s$a;->b:Ljava/lang/String;

    .line 106
    .line 107
    iput-object v10, v4, Lyg/s$a;->c:Ljava/lang/String;

    .line 108
    .line 109
    iput-wide v6, v4, Lyg/s$a;->d:J

    .line 110
    .line 111
    or-int/lit8 v3, v3, 0x2

    .line 112
    .line 113
    int-to-byte v3, v3

    .line 114
    iput-byte v3, v4, Lyg/s$a;->f:B

    .line 115
    .line 116
    invoke-virtual {v4}, Lyg/s$a;->a()Lyg/s;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    add-int/lit8 v2, v2, 0x1

    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    new-instance p0, Ljava/lang/NullPointerException;

    .line 127
    .line 128
    const-string p1, "Null symbol"

    .line 129
    .line 130
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw p0

    .line 134
    :cond_3
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 135
    .line 136
    .line 137
    move-result-object p0

    .line 138
    return-object p0
.end method

.method public static e()Lyg/q;
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-byte v1, v0

    .line 3
    if-ne v1, v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lyg/q;

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    const-string v3, "0"

    .line 10
    .line 11
    invoke-direct {v0, v3, v3, v1, v2}, Lyg/q;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    .line 12
    .line 13
    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    const-string v1, " address"

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string v2, "Missing required properties:"

    .line 30
    .line 31
    invoke-static {v2, v0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw v1
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lyg/F$e$d$a$b$a;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    or-int/lit8 v0, v0, 0x1

    .line 3
    .line 4
    int-to-byte v0, v0

    .line 5
    or-int/lit8 v0, v0, 0x2

    .line 6
    .line 7
    int-to-byte v0, v0

    .line 8
    iget-object p0, p0, Lvg/B;->c:Lvg/a;

    .line 9
    .line 10
    iget-object v2, p0, Lvg/a;->e:Ljava/lang/String;

    .line 11
    .line 12
    if-eqz v2, :cond_3

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    new-instance v1, Lyg/o;

    .line 18
    .line 19
    const-wide/16 v3, 0x0

    .line 20
    .line 21
    iget-object v7, p0, Lvg/a;->b:Ljava/lang/String;

    .line 22
    .line 23
    move-wide v5, v3

    .line 24
    invoke-direct/range {v1 .. v7}, Lyg/o;-><init>(Ljava/lang/String;JJLjava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 35
    .line 36
    .line 37
    and-int/lit8 v1, v0, 0x1

    .line 38
    .line 39
    if-nez v1, :cond_1

    .line 40
    .line 41
    const-string v1, " baseAddress"

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    :cond_1
    and-int/lit8 v0, v0, 0x2

    .line 47
    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    const-string v0, " size"

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    .line 57
    const-string v1, "Missing required properties:"

    .line 58
    .line 59
    invoke-static {v1, p0}, LA3/f;->d(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v0

    .line 67
    :cond_3
    new-instance p0, Ljava/lang/NullPointerException;

    .line 68
    .line 69
    const-string v0, "Null name"

    .line 70
    .line 71
    invoke-direct {p0, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    throw p0
.end method

.method public final b(I)Lyg/u;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v0, v0, Lvg/B;->a:Landroid/content/Context;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const/4 v2, 0x2

    .line 7
    const/4 v3, 0x0

    .line 8
    const/4 v4, 0x0

    .line 9
    :try_start_0
    new-instance v5, Landroid/content/IntentFilter;

    .line 10
    .line 11
    const-string v6, "android.intent.action.BATTERY_CHANGED"

    .line 12
    .line 13
    invoke-direct {v5, v6}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v3, v5}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    if-eqz v5, :cond_4

    .line 21
    .line 22
    const-string v6, "status"

    .line 23
    .line 24
    const/4 v7, -0x1

    .line 25
    invoke-virtual {v5, v6, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result v6
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    if-ne v6, v7, :cond_1

    .line 30
    .line 31
    :cond_0
    move v6, v4

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    if-eq v6, v2, :cond_2

    .line 34
    .line 35
    const/4 v8, 0x5

    .line 36
    if-ne v6, v8, :cond_0

    .line 37
    .line 38
    :cond_2
    move v6, v1

    .line 39
    :goto_0
    :try_start_1
    const-string v8, "level"

    .line 40
    .line 41
    invoke-virtual {v5, v8, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 42
    .line 43
    .line 44
    move-result v8

    .line 45
    const-string v9, "scale"

    .line 46
    .line 47
    invoke-virtual {v5, v9, v7}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    if-eq v8, v7, :cond_5

    .line 52
    .line 53
    if-ne v5, v7, :cond_3

    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    int-to-float v7, v8

    .line 57
    int-to-float v5, v5

    .line 58
    div-float/2addr v7, v5

    .line 59
    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 60
    .line 61
    .line 62
    move-result-object v5
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    .line 63
    goto :goto_2

    .line 64
    :catch_0
    move v6, v4

    .line 65
    goto :goto_1

    .line 66
    :cond_4
    move-object v5, v3

    .line 67
    move v6, v4

    .line 68
    goto :goto_2

    .line 69
    :catch_1
    :cond_5
    :goto_1
    move-object v5, v3

    .line 70
    :goto_2
    if-eqz v5, :cond_6

    .line 71
    .line 72
    invoke-virtual {v5}, Ljava/lang/Float;->doubleValue()D

    .line 73
    .line 74
    .line 75
    move-result-wide v7

    .line 76
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    :cond_6
    if-eqz v6, :cond_9

    .line 81
    .line 82
    if-nez v5, :cond_7

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_7
    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    float-to-double v5, v5

    .line 90
    const-wide v7, 0x3fefae147ae147aeL    # 0.99

    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    cmpg-double v5, v5, v7

    .line 96
    .line 97
    if-gez v5, :cond_8

    .line 98
    .line 99
    move v5, v2

    .line 100
    goto :goto_4

    .line 101
    :cond_8
    const/4 v5, 0x3

    .line 102
    goto :goto_4

    .line 103
    :cond_9
    :goto_3
    move v5, v1

    .line 104
    :goto_4
    invoke-static {}, Lvg/h;->g()Z

    .line 105
    .line 106
    .line 107
    move-result v6

    .line 108
    const/16 v7, 0x8

    .line 109
    .line 110
    if-eqz v6, :cond_a

    .line 111
    .line 112
    goto :goto_5

    .line 113
    :cond_a
    const-string v6, "sensor"

    .line 114
    .line 115
    invoke-virtual {v0, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    check-cast v6, Landroid/hardware/SensorManager;

    .line 120
    .line 121
    invoke-virtual {v6, v7}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    .line 122
    .line 123
    .line 124
    move-result-object v6

    .line 125
    if-eqz v6, :cond_b

    .line 126
    .line 127
    move v4, v1

    .line 128
    :cond_b
    :goto_5
    invoke-static {v0}, Lvg/h;->a(Landroid/content/Context;)J

    .line 129
    .line 130
    .line 131
    move-result-wide v8

    .line 132
    new-instance v6, Landroid/app/ActivityManager$MemoryInfo;

    .line 133
    .line 134
    invoke-direct {v6}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    .line 135
    .line 136
    .line 137
    const-string v10, "activity"

    .line 138
    .line 139
    invoke-virtual {v0, v10}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Landroid/app/ActivityManager;

    .line 144
    .line 145
    invoke-virtual {v0, v6}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    .line 146
    .line 147
    .line 148
    iget-wide v10, v6, Landroid/app/ActivityManager$MemoryInfo;->availMem:J

    .line 149
    .line 150
    sub-long/2addr v8, v10

    .line 151
    const-wide/16 v10, 0x0

    .line 152
    .line 153
    cmp-long v0, v8, v10

    .line 154
    .line 155
    if-lez v0, :cond_c

    .line 156
    .line 157
    goto :goto_6

    .line 158
    :cond_c
    move-wide v8, v10

    .line 159
    :goto_6
    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    new-instance v6, Landroid/os/StatFs;

    .line 168
    .line 169
    invoke-direct {v6, v0}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v6}, Landroid/os/StatFs;->getBlockSize()I

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    int-to-long v10, v0

    .line 177
    invoke-virtual {v6}, Landroid/os/StatFs;->getBlockCount()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    int-to-long v12, v0

    .line 182
    mul-long/2addr v12, v10

    .line 183
    invoke-virtual {v6}, Landroid/os/StatFs;->getAvailableBlocks()I

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    int-to-long v14, v0

    .line 188
    mul-long/2addr v10, v14

    .line 189
    sub-long/2addr v12, v10

    .line 190
    new-instance v0, Lyg/u$a;

    .line 191
    .line 192
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 193
    .line 194
    .line 195
    iput-object v3, v0, Lyg/u$a;->a:Ljava/lang/Double;

    .line 196
    .line 197
    iput v5, v0, Lyg/u$a;->b:I

    .line 198
    .line 199
    iget-byte v3, v0, Lyg/u$a;->g:B

    .line 200
    .line 201
    or-int/2addr v1, v3

    .line 202
    int-to-byte v1, v1

    .line 203
    iput-boolean v4, v0, Lyg/u$a;->c:Z

    .line 204
    .line 205
    or-int/2addr v1, v2

    .line 206
    int-to-byte v1, v1

    .line 207
    move/from16 v2, p1

    .line 208
    .line 209
    iput v2, v0, Lyg/u$a;->d:I

    .line 210
    .line 211
    or-int/lit8 v1, v1, 0x4

    .line 212
    .line 213
    int-to-byte v1, v1

    .line 214
    iput-wide v8, v0, Lyg/u$a;->e:J

    .line 215
    .line 216
    or-int/2addr v1, v7

    .line 217
    int-to-byte v1, v1

    .line 218
    iput-wide v12, v0, Lyg/u$a;->f:J

    .line 219
    .line 220
    or-int/lit8 v1, v1, 0x10

    .line 221
    .line 222
    int-to-byte v1, v1

    .line 223
    iput-byte v1, v0, Lyg/u$a;->g:B

    .line 224
    .line 225
    invoke-virtual {v0}, Lyg/u$a;->a()Lyg/u;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    return-object v0
.end method
