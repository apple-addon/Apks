.class public final Lcom/maxmpz/audioplayer/player/AudioPlatform;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;
    }
.end annotation


# static fields
.field public static final B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

.field public static А:J


# instance fields
.field public final В:Ljava/lang/StringBuilder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/maxmpz/audioplayer/player/AudioPlatform;->B:Lcom/maxmpz/audioplayer/player/AudioPlatform$Companion;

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
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/maxmpz/audioplayer/player/AudioPlatform;->В:Ljava/lang/StringBuilder;

    .line 10
    .line 11
    return-void
.end method

.method private final log(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/player/AudioPlatform;->В:Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    .line 5
    .line 6
    const/16 p1, 0xa

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private final native native_detect()V
.end method


# virtual methods
.method public final В()Ljava/lang/String;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/maxmpz/audioplayer/player/AudioPlatform;->В:Ljava/lang/StringBuilder;

    .line 3
    .line 4
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/player/AudioPlatform;->native_detect()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method
