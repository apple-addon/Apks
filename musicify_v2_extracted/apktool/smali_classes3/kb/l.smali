.class public final Lkb/l;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final a(Ljava/lang/String;)Lcom/google/gson/Gson;
    .locals 2

    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, -0x4169cafa

    .line 6
    .line 7
    .line 8
    if-eq v0, v1, :cond_3

    .line 9
    .line 10
    const v1, -0x12723311

    .line 11
    .line 12
    .line 13
    if-eq v0, v1, :cond_1

    .line 14
    .line 15
    const v1, 0x563b3ff4

    .line 16
    .line 17
    .line 18
    if-eq v0, v1, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-string v0, "playlist-product"

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-nez p0, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-string v0, "product"

    .line 31
    .line 32
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    invoke-static {}, Lcom/apple/android/music/model/serialization/GsonFactory;->createProductGson()Lcom/google/gson/Gson;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string v0, "createProductGson(...)"

    .line 44
    .line 45
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    return-object p0

    .line 49
    :cond_3
    const-string v0, "lockup"

    .line 50
    .line 51
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    if-nez p0, :cond_4

    .line 56
    .line 57
    :goto_0
    invoke-static {}, Lcom/apple/android/music/model/serialization/GsonFactory;->createGson()Lcom/google/gson/Gson;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-string v0, "createGson(...)"

    .line 62
    .line 63
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_4
    invoke-static {}, Lcom/apple/android/music/model/serialization/GsonFactory;->createLockupGson()Lcom/google/gson/Gson;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    const-string v0, "createLockupGson(...)"

    .line 72
    .line 73
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    return-object p0
.end method

.method public static final b(Ljava/util/Collection;)LMh/a;
    .locals 2

    .line 1
    const-string v0, "itemIds"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x6

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {p0, v1, v0}, Lkb/l;->c(Ljava/util/Collection;Ljava/lang/String;I)LMh/a;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static c(Ljava/util/Collection;Ljava/lang/String;I)LMh/a;
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x2

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const-string p1, "lockup"

    .line 6
    .line 7
    :cond_0
    new-instance p2, Lcom/apple/android/music/library2/j;

    .line 8
    .line 9
    invoke-direct {p2, p0, p1}, Lcom/apple/android/music/library2/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    new-instance p0, LMh/a;

    .line 13
    .line 14
    invoke-direct {p0, p2}, LMh/a;-><init>(Lzh/p;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method
