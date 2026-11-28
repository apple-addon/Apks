.class public Lcom/apple/android/music/model/AcknowledgementResponse;
.super LZ6/c;
.source "MusicApp"


# instance fields
.field appleMusicAppId:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "com.apple.onboarding.applemusic"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/apple/android/music/model/AcknowledgementResponse;->appleMusicAppId:Ljava/lang/Integer;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getAppleMusicAppIdValue()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/AcknowledgementResponse;->appleMusicAppId:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method
