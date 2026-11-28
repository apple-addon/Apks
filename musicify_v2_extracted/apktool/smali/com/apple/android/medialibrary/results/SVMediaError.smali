.class public Lcom/apple/android/medialibrary/results/SVMediaError;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/medialibrary/results/SVMediaError$a;
    }
.end annotation


# instance fields
.field private errorCode:Lcom/apple/android/medialibrary/results/SVMediaError$a;

.field private nativeError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    iput-object v0, p0, Lcom/apple/android/medialibrary/results/SVMediaError;->errorCode:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    return-void
.end method

.method public constructor <init>(I)V
    .locals 5

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->values()[Lcom/apple/android/medialibrary/results/SVMediaError$a;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    .line 5
    iget v4, v3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->errorType:I

    if-ne v4, p1, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 6
    :cond_1
    sget-object v3, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 7
    :goto_1
    iput-object v3, p0, Lcom/apple/android/medialibrary/results/SVMediaError;->errorCode:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;)V
    .locals 6

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_3

    .line 11
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    move-result v0

    .line 12
    invoke-static {}, Lcom/apple/android/medialibrary/results/SVMediaError$a;->values()[Lcom/apple/android/medialibrary/results/SVMediaError$a;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, v1, v3

    .line 13
    iget v5, v4, Lcom/apple/android/medialibrary/results/SVMediaError$a;->errorType:I

    if-ne v5, v0, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 14
    :cond_1
    sget-object v4, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 15
    :goto_1
    iput-object v4, p0, Lcom/apple/android/medialibrary/results/SVMediaError;->errorCode:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 16
    iput-object p1, p0, Lcom/apple/android/medialibrary/results/SVMediaError;->nativeError:Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;

    .line 17
    sget-object v0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Platform:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    if-ne v4, v0, :cond_2

    .line 18
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->platformErrorCondition()Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->parserPlatformError(Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;)Lcom/apple/android/medialibrary/results/SVMediaError$a;

    move-result-object p1

    iput-object p1, p0, Lcom/apple/android/medialibrary/results/SVMediaError;->errorCode:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    :cond_2
    return-void

    .line 19
    :cond_3
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Unknown:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    iput-object p1, p0, Lcom/apple/android/medialibrary/results/SVMediaError;->errorCode:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    return-void
.end method

.method public constructor <init>(Lcom/apple/android/medialibrary/results/SVMediaError$a;)V
    .locals 0

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lcom/apple/android/medialibrary/results/SVMediaError;->errorCode:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    return-void
.end method

.method private parserPlatformError(Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;)Lcom/apple/android/medialibrary/results/SVMediaError$a;
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->Platform:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 2
    .line 3
    if-eqz p1, :cond_1

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$ErrorCondition;->getMediaErrorCode()Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseDiskFull:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    sget-object v0, Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;->DatabaseOutOfMemory:Lcom/apple/android/mediaservices/javanative/common/MediaPlatformError$a;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-eqz p1, :cond_1

    .line 27
    .line 28
    :cond_0
    sget-object p0, Lcom/apple/android/medialibrary/results/SVMediaError$a;->DeviceOutOfMemory:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 29
    .line 30
    :cond_1
    return-object p0
.end method


# virtual methods
.method public code()Lcom/apple/android/medialibrary/results/SVMediaError$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/medialibrary/results/SVMediaError;->errorCode:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 2
    .line 3
    return-object p0
.end method
