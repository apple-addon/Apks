.class public final Lcom/google/android/gms/internal/cast/o7;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final c:Lcom/google/android/gms/internal/cast/o7;


# instance fields
.field public final a:Lcom/google/android/gms/internal/cast/b7;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/o7;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/o7;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/o7;->c:Lcom/google/android/gms/internal/cast/o7;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/o7;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 10
    .line 11
    new-instance v0, Lcom/google/android/gms/internal/cast/b7;

    .line 12
    .line 13
    invoke-direct {v0}, Lcom/google/android/gms/internal/cast/b7;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/google/android/gms/internal/cast/o7;->a:Lcom/google/android/gms/internal/cast/b7;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)Lcom/google/android/gms/internal/cast/r7;
    .locals 4

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/cast/Q6;->a:Ljava/nio/charset/Charset;

    .line 2
    .line 3
    if-eqz p1, :cond_5

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/gms/internal/cast/o7;->b:Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lcom/google/android/gms/internal/cast/r7;

    .line 12
    .line 13
    if-nez v1, :cond_4

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/o7;->a:Lcom/google/android/gms/internal/cast/b7;

    .line 16
    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    sget-object v1, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 21
    .line 22
    const-class v1, Lcom/google/android/gms/internal/cast/K6;

    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 29
    .line 30
    sget v1, Lcom/google/android/gms/internal/cast/m6;->a:I

    .line 31
    .line 32
    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/cast/b7;->a:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Lcom/google/android/gms/internal/cast/a7;

    .line 35
    .line 36
    invoke-virtual {p0, p1}, Lcom/google/android/gms/internal/cast/a7;->c(Ljava/lang/Class;)Lcom/google/android/gms/internal/cast/g7;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-interface {p0}, Lcom/google/android/gms/internal/cast/g7;->a()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-nez v1, :cond_2

    .line 45
    .line 46
    sget v1, Lcom/google/android/gms/internal/cast/m6;->a:I

    .line 47
    .line 48
    sget v1, Lcom/google/android/gms/internal/cast/n7;->a:I

    .line 49
    .line 50
    sget v1, Lcom/google/android/gms/internal/cast/Y6;->a:I

    .line 51
    .line 52
    sget-object v1, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 53
    .line 54
    invoke-interface {p0}, Lcom/google/android/gms/internal/cast/g7;->c()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    add-int/lit8 v2, v2, -0x1

    .line 59
    .line 60
    const/4 v3, 0x1

    .line 61
    if-eq v2, v3, :cond_1

    .line 62
    .line 63
    sget-object v2, Lcom/google/android/gms/internal/cast/A6;->a:Lcom/google/android/gms/internal/cast/z6;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const/4 v2, 0x0

    .line 67
    :goto_0
    sget v3, Lcom/google/android/gms/internal/cast/f7;->a:I

    .line 68
    .line 69
    invoke-static {p0, v1, v2}, Lcom/google/android/gms/internal/cast/l7;->l(Lcom/google/android/gms/internal/cast/g7;Lcom/google/android/gms/internal/cast/B1;Lcom/google/android/gms/internal/cast/z6;)Lcom/google/android/gms/internal/cast/l7;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    sget v1, Lcom/google/android/gms/internal/cast/m6;->a:I

    .line 75
    .line 76
    sget-object v1, Lcom/google/android/gms/internal/cast/s7;->a:Lcom/google/android/gms/internal/cast/B1;

    .line 77
    .line 78
    sget-object v2, Lcom/google/android/gms/internal/cast/A6;->a:Lcom/google/android/gms/internal/cast/z6;

    .line 79
    .line 80
    invoke-interface {p0}, Lcom/google/android/gms/internal/cast/g7;->b()Lcom/google/android/gms/internal/cast/i7;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    new-instance v2, Lcom/google/android/gms/internal/cast/m7;

    .line 85
    .line 86
    invoke-direct {v2, v1, p0}, Lcom/google/android/gms/internal/cast/m7;-><init>(Lcom/google/android/gms/internal/cast/B1;Lcom/google/android/gms/internal/cast/i7;)V

    .line 87
    .line 88
    .line 89
    move-object p0, v2

    .line 90
    :goto_1
    invoke-virtual {v0, p1, p0}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lcom/google/android/gms/internal/cast/r7;

    .line 95
    .line 96
    if-eqz p1, :cond_3

    .line 97
    .line 98
    return-object p1

    .line 99
    :cond_3
    return-object p0

    .line 100
    :cond_4
    return-object v1

    .line 101
    :cond_5
    new-instance p0, Ljava/lang/NullPointerException;

    .line 102
    .line 103
    const-string p1, "messageType"

    .line 104
    .line 105
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw p0
.end method
