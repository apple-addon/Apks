.class public final Lcom/google/android/gms/internal/cast/r2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEd/g;


# static fields
.field public static final a:Lcom/google/android/gms/internal/cast/r2;

.field public static final synthetic b:Lcom/google/android/gms/internal/cast/r2;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/cast/r2;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/google/android/gms/internal/cast/r2;->a:Lcom/google/android/gms/internal/cast/r2;

    .line 7
    .line 8
    new-instance v0, Lcom/google/android/gms/internal/cast/r2;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/google/android/gms/internal/cast/r2;->b:Lcom/google/android/gms/internal/cast/r2;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lcom/google/android/gms/internal/cast/j6;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    :try_start_0
    move-object p0, p1

    .line 7
    check-cast p0, Lcom/google/android/gms/internal/cast/K6;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/gms/internal/cast/K6;->a()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    new-array v1, v0, [B

    .line 14
    .line 15
    sget-object v2, Lcom/google/android/gms/internal/cast/v6;->d:Ljava/util/logging/Logger;

    .line 16
    .line 17
    new-instance v2, Lcom/google/android/gms/internal/cast/t6;

    .line 18
    .line 19
    invoke-direct {v2, v1, v0}, Lcom/google/android/gms/internal/cast/t6;-><init>([BI)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v2}, Lcom/google/android/gms/internal/cast/K6;->h(Lcom/google/android/gms/internal/cast/t6;)V

    .line 23
    .line 24
    .line 25
    iget p0, v2, Lcom/google/android/gms/internal/cast/t6;->h:I

    .line 26
    .line 27
    sub-int/2addr v0, p0

    .line 28
    if-nez v0, :cond_0

    .line 29
    .line 30
    return-object v1

    .line 31
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 32
    .line 33
    const-string v0, "Did not write as much data as expected."

    .line 34
    .line 35
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    throw p0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 39
    :catch_0
    move-exception p0

    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v0, Ljava/lang/RuntimeException;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    new-instance v2, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    add-int/lit8 v1, v1, 0x48

    .line 57
    .line 58
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 59
    .line 60
    .line 61
    const-string v1, "Serializing "

    .line 62
    .line 63
    const-string v3, " to a byte array threw an IOException (should never happen)."

    .line 64
    .line 65
    invoke-static {v2, v1, p1, v3}, LF9/k;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-direct {v0, p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    throw v0
.end method
