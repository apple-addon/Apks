.class public final Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;
.super Ljava/lang/RuntimeException;
.source "MusicApp"


# static fields
.field public static final ERROR_CODE_CONTENT_NOT_AVAILABLE_IN_COUNTRY_OR_REGION:I = 0x8d

.field public static final ERROR_CODE_CONTENT_RESTRICTIONS:I = 0x7d

.field public static final ERROR_CODE_SUBSCRIPTION_REQUIRED:I = 0x8c


# instance fields
.field private errorCode:I

.field private final radioStation:Lcom/apple/android/music/model/RadioStation;


# direct methods
.method public constructor <init>(ILcom/apple/android/music/model/RadioStation;)V
    .locals 1

    .line 1
    const-string v0, "Error playing radio: "

    .line 2
    .line 3
    invoke-static {p1, v0}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;->errorCode:I

    .line 11
    .line 12
    iput-object p2, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;->radioStation:Lcom/apple/android/music/model/RadioStation;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public getErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;->errorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public getRadioStation()Lcom/apple/android/music/model/RadioStation;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/queue/RadioPlaybackQueueException;->radioStation:Lcom/apple/android/music/model/RadioStation;

    .line 2
    .line 3
    return-object p0
.end method
