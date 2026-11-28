.class public final Li7/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static b:Li7/h;


# instance fields
.field public final a:Ljava/util/concurrent/ExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Li7/h;->a:Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    return-void
.end method

.method public static a(IILjava/lang/String;)Ljava/io/File;
    .locals 6

    .line 1
    sget-object v0, Li7/a;->a:Ljava/io/File;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const-wide/16 v1, 0x0

    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const-string v3, ":"

    .line 10
    .line 11
    invoke-virtual {p2, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    invoke-virtual {p2, v0, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    const-string v5, "offline:"

    .line 22
    .line 23
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    :try_start_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    invoke-virtual {p2, v3, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-static {p2}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 42
    .line 43
    .line 44
    move-result-wide v1
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 45
    :catch_0
    :cond_1
    :goto_0
    invoke-static {v1, v2}, Li7/a;->i(J)Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-eqz p2, :cond_4

    .line 50
    .line 51
    invoke-static {v1, v2}, Li7/a;->d(J)Ljava/io/File;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    invoke-virtual {p2}, Ljava/io/File;->listFiles()[Ljava/io/File;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    new-instance v1, Ljava/util/HashMap;

    .line 60
    .line 61
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 62
    .line 63
    .line 64
    if-eqz p2, :cond_4

    .line 65
    .line 66
    array-length v2, p2

    .line 67
    if-eqz v2, :cond_4

    .line 68
    .line 69
    new-instance v2, Li7/i;

    .line 70
    .line 71
    invoke-direct {v2}, Li7/i;-><init>()V

    .line 72
    .line 73
    .line 74
    iput p0, v2, Li7/i;->a:I

    .line 75
    .line 76
    iput p1, v2, Li7/i;->b:I

    .line 77
    .line 78
    array-length p1, p2

    .line 79
    new-array v2, p1, [Li7/i;

    .line 80
    .line 81
    move v3, v0

    .line 82
    :goto_1
    if-ge v3, p1, :cond_2

    .line 83
    .line 84
    new-instance v4, Li7/i;

    .line 85
    .line 86
    invoke-direct {v4}, Li7/i;-><init>()V

    .line 87
    .line 88
    .line 89
    aget-object v5, p2, v3

    .line 90
    .line 91
    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    invoke-static {v4, v5}, Li7/a;->l(Li7/i;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    aput-object v4, v2, v3

    .line 99
    .line 100
    aget-object v5, p2, v3

    .line 101
    .line 102
    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    add-int/lit8 v3, v3, 0x1

    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_2
    new-instance p2, Li7/h$a;

    .line 109
    .line 110
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 111
    .line 112
    .line 113
    invoke-static {v2, p2}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    .line 114
    .line 115
    .line 116
    aget-object p2, v2, v0

    .line 117
    .line 118
    :goto_2
    if-ge v0, p1, :cond_3

    .line 119
    .line 120
    aget-object v3, v2, v0

    .line 121
    .line 122
    iget v4, v3, Li7/i;->a:I

    .line 123
    .line 124
    if-le v4, p0, :cond_3

    .line 125
    .line 126
    add-int/lit8 v0, v0, 0x1

    .line 127
    .line 128
    move-object p2, v3

    .line 129
    goto :goto_2

    .line 130
    :cond_3
    invoke-virtual {v1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    check-cast p0, Ljava/io/File;

    .line 135
    .line 136
    return-object p0

    .line 137
    :cond_4
    const/4 p0, 0x0

    .line 138
    return-object p0
.end method

.method public static b()Li7/h;
    .locals 2

    .line 1
    sget-object v0, Li7/h;->b:Li7/h;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const-class v0, Li7/h;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, Li7/h;->b:Li7/h;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, Li7/h;

    .line 13
    .line 14
    invoke-direct {v1}, Li7/h;-><init>()V

    .line 15
    .line 16
    .line 17
    sput-object v1, Li7/h;->b:Li7/h;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    :goto_0
    monitor-exit v0

    .line 23
    goto :goto_2

    .line 24
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 25
    throw v1

    .line 26
    :cond_1
    :goto_2
    sget-object v0, Li7/h;->b:Li7/h;

    .line 27
    .line 28
    return-object v0
.end method
