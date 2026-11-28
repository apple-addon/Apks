.class public final Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;
.super Lgk/D;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgk/D<",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014\u00a2\u0006\u0004\u0008\t\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;",
        "Lgk/D;",
        "Lcom/apple/android/music/mediaapi/models/internals/Artwork;",
        "<init>",
        "()V",
        "Lgk/l;",
        "element",
        "transformDeserialize",
        "(Lgk/l;)Lgk/l;",
        "transformSerialize",
        "SV_MediaApi_release"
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
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/UberArtworkSerializer;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/mediaapi/models/internals/Artwork;->Companion:Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/mediaapi/models/internals/Artwork$Companion;->serializer()Lbk/c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Lgk/D;-><init>(Lbk/c;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public transformDeserialize(Lgk/l;)Lgk/l;
    .locals 2

    .line 1
    const-string p0, "element"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p0, p1, Lgk/y;

    .line 7
    .line 8
    if-nez p0, :cond_0

    .line 9
    .line 10
    instance-of v0, p1, Lgk/d;

    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const-string v0, "masterArt"

    .line 18
    .line 19
    if-eqz p0, :cond_2

    .line 20
    .line 21
    check-cast p1, Lgk/y;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, Lgk/l;

    .line 28
    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 32
    .line 33
    :cond_1
    return-object p0

    .line 34
    :cond_2
    instance-of p0, p1, Lgk/d;

    .line 35
    .line 36
    if-eqz p0, :cond_5

    .line 37
    .line 38
    check-cast p1, Lgk/d;

    .line 39
    .line 40
    iget-object p0, p1, Lgk/d;->a:Ljava/util/List;

    .line 41
    .line 42
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_5

    .line 51
    .line 52
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    check-cast p1, Lgk/l;

    .line 57
    .line 58
    instance-of v1, p1, Lgk/y;

    .line 59
    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    check-cast p1, Lgk/y;

    .line 63
    .line 64
    invoke-virtual {p1, v0}, Lgk/y;->containsKey(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1, v0}, Lgk/y;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    check-cast p0, Lgk/l;

    .line 75
    .line 76
    if-nez p0, :cond_4

    .line 77
    .line 78
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 79
    .line 80
    :cond_4
    return-object p0

    .line 81
    :cond_5
    sget-object p0, Lgk/w;->INSTANCE:Lgk/w;

    .line 82
    .line 83
    return-object p0
.end method

.method public transformSerialize(Lgk/l;)Lgk/l;
    .locals 1

    .line 1
    const-string p0, "element"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lgk/z;

    .line 7
    .line 8
    invoke-direct {p0}, Lgk/z;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v0, "masterArt"

    .line 12
    .line 13
    invoke-virtual {p0, p1, v0}, Lgk/z;->b(Lgk/l;Ljava/lang/String;)Lgk/l;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lgk/z;->a()Lgk/y;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
