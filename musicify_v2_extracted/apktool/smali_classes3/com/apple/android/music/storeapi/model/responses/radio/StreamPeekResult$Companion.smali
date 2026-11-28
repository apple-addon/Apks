.class public final Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u0008*\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;",
        "",
        "<init>",
        "()V",
        "Ltb/f;",
        "Lcom/apple/android/music/storeapi/modelprivate/Response;",
        "",
        "peekLength",
        "Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;",
        "toStreamPeekResult",
        "(Ltb/f;I)Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;",
        "",
        "TAG",
        "Ljava/lang/String;",
        "StoreApi_musicRelease"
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
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final toStreamPeekResult(Ltb/f;I)Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltb/f<",
            "+",
            "Lcom/apple/android/music/storeapi/modelprivate/Response;",
            ">;I)",
            "Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;"
        }
    .end annotation

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;->access$getTAG$cp()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object p0, p1, Ltb/f;->b:Lcom/apple/android/music/storeapi/modelprivate/Response;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const-string v0, "content-type"

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    if-nez p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->getHeaders()Lcom/apple/android/music/storeapi/modelprivate/Headers;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    const-string v0, "Content-Type"

    .line 28
    .line 29
    invoke-virtual {p1, v0}, Lcom/apple/android/music/storeapi/modelprivate/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_0

    .line 34
    .line 35
    const-string p1, ""

    .line 36
    .line 37
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/modelprivate/Response;->bodyAsInputStream()Ljava/io/InputStream;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    :try_start_0
    new-array v0, p2, [B

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    :goto_0
    if-ge v1, p2, :cond_1

    .line 45
    .line 46
    sub-int v2, p2, v1

    .line 47
    .line 48
    invoke-virtual {p0, v0, v1, v2}, Ljava/io/InputStream;->read([BII)I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const/4 v3, -0x1

    .line 53
    if-eq v2, v3, :cond_1

    .line 54
    .line 55
    add-int/2addr v1, v2

    .line 56
    goto :goto_0

    .line 57
    :catchall_0
    move-exception p1

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    const-string v0, "copyOf(...)"

    .line 64
    .line 65
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 66
    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    invoke-static {p0, v0}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 70
    .line 71
    .line 72
    new-instance p0, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;

    .line 73
    .line 74
    new-instance v0, Ljava/lang/String;

    .line 75
    .line 76
    sget-object v1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 77
    .line 78
    invoke-direct {v0, p2, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 79
    .line 80
    .line 81
    invoke-direct {p0, v0, p1}, Lcom/apple/android/music/storeapi/model/responses/radio/StreamPeekResult;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-object p0

    .line 85
    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 86
    :catchall_1
    move-exception p2

    .line 87
    invoke-static {p0, p1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 88
    .line 89
    .line 90
    throw p2
.end method
