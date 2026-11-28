.class public final enum Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/utils/HibyDownloader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "HibyScheme"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

.field public static final enum AUDIO_META_FILE:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

.field public static final enum HIBY_URI:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

.field public static final enum UNKNOWN:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;


# instance fields
.field private scheme:Ljava/lang/String;

.field private uriPrefix:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;
    .locals 3

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v0, v0, [Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 3
    .line 4
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->AUDIO_META_FILE:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v1, v0, v2

    .line 8
    .line 9
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->HIBY_URI:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    aput-object v1, v0, v2

    .line 13
    .line 14
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->UNKNOWN:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    aput-object v1, v0, v2

    .line 18
    .line 19
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "audio-meta-file"

    .line 5
    .line 6
    const-string v3, "AUDIO_META_FILE"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->AUDIO_META_FILE:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 12
    .line 13
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "hiby"

    .line 17
    .line 18
    const-string v3, "HIBY_URI"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->HIBY_URI:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 24
    .line 25
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, ""

    .line 29
    .line 30
    const-string v3, "UNKNOWN"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->UNKNOWN:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 36
    .line 37
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->$values()[Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->$VALUES:[Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 42
    .line 43
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->scheme:Ljava/lang/String;

    .line 5
    .line 6
    const-string p1, "hiby"

    .line 7
    .line 8
    invoke-virtual {p3, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    new-instance p1, Ljava/lang/StringBuilder;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    const-string p2, ":?"

    .line 23
    .line 24
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->uriPrefix:Ljava/lang/String;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string p2, "://"

    .line 43
    .line 44
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    iput-object p1, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->uriPrefix:Ljava/lang/String;

    .line 52
    .line 53
    :goto_0
    return-void
.end method

.method private belongsTo(Ljava/lang/String;)Z
    .locals 1

    .line 1
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->uriPrefix:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public static ofUri(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;
    .locals 5

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->values()[Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    array-length v1, v0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    if-ge v2, v1, :cond_1

    .line 10
    .line 11
    aget-object v3, v0, v2

    .line 12
    .line 13
    invoke-direct {v3, p0}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->belongsTo(Ljava/lang/String;)Z

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    return-object v3

    .line 20
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    sget-object p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->UNKNOWN:Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 24
    .line 25
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;
    .locals 1

    .line 1
    const-class v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->$VALUES:[Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public crop(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->belongsTo(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->uriPrefix:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->scheme:Ljava/lang/String;

    .line 21
    .line 22
    const/4 v2, 0x2

    .line 23
    new-array v2, v2, [Ljava/lang/Object;

    .line 24
    .line 25
    const/4 v3, 0x0

    .line 26
    aput-object p1, v2, v3

    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    aput-object v1, v2, p1

    .line 30
    .line 31
    const-string p1, "URI [%1$s] doesn\'t have expected scheme [%2$s]"

    .line 32
    .line 33
    invoke-static {p1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    throw v0
.end method

.method public wrap(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/auraudio/music/smartplayer/utils/HibyDownloader$HibyScheme;->uriPrefix:Ljava/lang/String;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
