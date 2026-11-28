.class public final Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Color;,
        Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;,
        Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Companion;,
        Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;,
        Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format;,
        Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Quality;,
        Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u0000 \"2\u00020\u0001:\u0007\u001c\u001d\u001e\u001f !\"B\u0011\u0008\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0014\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u000cJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J3\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006#"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;",
        "",
        "internal",
        "Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;",
        "<init>",
        "(Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;)V",
        "getInternal$AMSKit_fullRelease",
        "()Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;",
        "getColor",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Color;",
        "colorKind",
        "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;",
        "getMap",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getSize",
        "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;",
        "getUrl",
        "Ljava/net/URL;",
        "size",
        "cropStyle",
        "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$CropStyle;",
        "format",
        "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Format;",
        "quality",
        "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Quality;",
        "getUrl-CeU-rY8",
        "(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;Ljava/lang/String;Ljava/lang/String;B)Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Color",
        "ColorKind",
        "CropStyle",
        "Format",
        "Size",
        "Quality",
        "Companion",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Companion;


# instance fields
.field private final internal:Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;->Companion:Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;)V
    .locals 1

    .line 1
    const-string v0, "internal"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;->internal:Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getColor(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;",
            ")",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Color;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "colorKind"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StringView;->Companion:Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$ColorKind;->getValue()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v0, Lorg/bytedeco/javacpp/BytePointer;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    :try_start_0
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-direct {v1, v0, p1, v2}, Lcom/apple/mediaservices/amskit/bindings/StringView;-><init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 25
    .line 26
    .line 27
    :try_start_1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;->internal:Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;

    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;->getColor(Lcom/apple/mediaservices/amskit/bindings/StringView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaArtworkColor;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 34
    .line 35
    .line 36
    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    :try_start_2
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 38
    .line 39
    .line 40
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 41
    .line 42
    .line 43
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 44
    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Color;

    .line 54
    .line 55
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 56
    .line 57
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Color;->Red()B

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Color;->Blue()B

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Color;->Green()B

    .line 66
    .line 67
    .line 68
    move-result p0

    .line 69
    new-instance v2, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Color;

    .line 70
    .line 71
    invoke-direct {v2, v0, p0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Color;-><init>(BBB)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v2}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 80
    .line 81
    if-eqz p1, :cond_1

    .line 82
    .line 83
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 90
    .line 91
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    return-object p0

    .line 96
    :cond_1
    new-instance p0, Lai/n;

    .line 97
    .line 98
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 99
    .line 100
    .line 101
    throw p0

    .line 102
    :catchall_0
    move-exception p0

    .line 103
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 104
    :catchall_1
    move-exception p1

    .line 105
    :try_start_4
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 106
    .line 107
    .line 108
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 109
    :catchall_2
    move-exception p0

    .line 110
    :try_start_5
    throw p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 111
    :catchall_3
    move-exception p1

    .line 112
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    throw p1
.end method

.method public final getInternal$AMSKit_fullRelease()Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;->internal:Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;->internal:Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;->getMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->wrap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final getSize()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;->internal:Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;->getSize()Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;->PixelWidth()D

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;->PixelHeight()D

    .line 12
    .line 13
    .line 14
    move-result-wide v2

    .line 15
    new-instance p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;

    .line 16
    .line 17
    invoke-direct {p0, v2, v3, v0, v1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;-><init>(DD)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final getUrl-CeU-rY8(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;Ljava/lang/String;Ljava/lang/String;B)Lcom/apple/mediaservices/amskit/bindings/Expected;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "B)",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Ljava/net/URL;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "size"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "cropStyle"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "format"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StringView;->Companion:Lcom/apple/mediaservices/amskit/bindings/StringView$Companion;

    .line 17
    .line 18
    new-instance v0, Lorg/bytedeco/javacpp/BytePointer;

    .line 19
    .line 20
    invoke-direct {v0, p2}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    :try_start_0
    new-instance v1, Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 24
    .line 25
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-direct {v1, v0, p2, v2}, Lcom/apple/mediaservices/amskit/bindings/StringView;-><init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_6

    .line 31
    .line 32
    .line 33
    :try_start_1
    new-instance p2, Lorg/bytedeco/javacpp/BytePointer;

    .line 34
    .line 35
    invoke-direct {p2, p3}, Lorg/bytedeco/javacpp/BytePointer;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 36
    .line 37
    .line 38
    :try_start_2
    new-instance v3, Lcom/apple/mediaservices/amskit/bindings/StringView;

    .line 39
    .line 40
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result p3

    .line 44
    invoke-direct {v3, p2, p3, v2}, Lcom/apple/mediaservices/amskit/bindings/StringView;-><init>(Lorg/bytedeco/javacpp/BytePointer;ILkotlin/jvm/internal/g;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 45
    .line 46
    .line 47
    :try_start_3
    iget-object p0, p0, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;->internal:Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;

    .line 48
    .line 49
    new-instance p3, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;

    .line 50
    .line 51
    invoke-direct {p3}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;->getPixelWidth()D

    .line 55
    .line 56
    .line 57
    move-result-wide v4

    .line 58
    invoke-virtual {p3, v4, v5}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;->PixelWidth(D)Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/marketing/MediaArtwork$Size;->getPixelHeight()D

    .line 62
    .line 63
    .line 64
    move-result-wide v4

    .line 65
    invoke-virtual {p3, v4, v5}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;->PixelHeight(D)Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p3, v1, v3, p4}, Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;->getURL(Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;Lcom/apple/mediaservices/amskit/bindings/StringView;Lcom/apple/mediaservices/amskit/bindings/StringView;B)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/NativeExpected;->toExpected()Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 73
    .line 74
    .line 75
    move-result-object p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 76
    :try_start_4
    invoke-interface {v3}, Ljava/lang/AutoCloseable;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 77
    .line 78
    .line 79
    :try_start_5
    invoke-interface {p2}, Ljava/lang/AutoCloseable;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 80
    .line 81
    .line 82
    :try_start_6
    invoke-interface {v1}, Ljava/lang/AutoCloseable;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 83
    .line 84
    .line 85
    invoke-interface {v0}, Ljava/lang/AutoCloseable;->close()V

    .line 86
    .line 87
    .line 88
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 89
    .line 90
    if-eqz p1, :cond_0

    .line 91
    .line 92
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;

    .line 93
    .line 94
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Success;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/AMSURL;

    .line 99
    .line 100
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 101
    .line 102
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/AMSURL;->toURL$AMSKit_fullRelease()Ljava/net/URL;

    .line 103
    .line 104
    .line 105
    move-result-object p0

    .line 106
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->success(Ljava/lang/Object;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    return-object p0

    .line 111
    :cond_0
    instance-of p1, p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 112
    .line 113
    if-eqz p1, :cond_1

    .line 114
    .line 115
    check-cast p0, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;

    .line 116
    .line 117
    invoke-virtual {p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Failure;->getException()Lcom/apple/mediaservices/amskit/AMSException;

    .line 118
    .line 119
    .line 120
    move-result-object p0

    .line 121
    sget-object p1, Lcom/apple/mediaservices/amskit/bindings/Expected;->Companion:Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;

    .line 122
    .line 123
    invoke-virtual {p1, p0}, Lcom/apple/mediaservices/amskit/bindings/Expected$Companion;->failure(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/Expected;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    return-object p0

    .line 128
    :cond_1
    new-instance p0, Lai/n;

    .line 129
    .line 130
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 131
    .line 132
    .line 133
    throw p0

    .line 134
    :catchall_0
    move-exception p0

    .line 135
    :try_start_7
    throw p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 136
    :catchall_1
    move-exception p1

    .line 137
    :try_start_8
    invoke-static {v3, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 138
    .line 139
    .line 140
    throw p1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 141
    :catchall_2
    move-exception p0

    .line 142
    :try_start_9
    throw p0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 143
    :catchall_3
    move-exception p1

    .line 144
    :try_start_a
    invoke-static {p2, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 145
    .line 146
    .line 147
    throw p1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 148
    :catchall_4
    move-exception p0

    .line 149
    :try_start_b
    throw p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 150
    :catchall_5
    move-exception p1

    .line 151
    :try_start_c
    invoke-static {v1, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 152
    .line 153
    .line 154
    throw p1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 155
    :catchall_6
    move-exception p0

    .line 156
    :try_start_d
    throw p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 157
    :catchall_7
    move-exception p1

    .line 158
    invoke-static {v0, p0}, LN5/b0;->b(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 159
    .line 160
    .line 161
    throw p1
.end method
