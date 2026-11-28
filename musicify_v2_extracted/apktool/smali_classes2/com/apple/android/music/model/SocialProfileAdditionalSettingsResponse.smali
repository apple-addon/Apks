.class public Lcom/apple/android/music/model/SocialProfileAdditionalSettingsResponse;
.super LZ6/c;
.source "MusicApp"


# instance fields
.field public additionalSettings:Lcom/apple/android/music/model/SocialProfileAdditionalSettings;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "listeningToSettings"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LZ6/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getAdditionalSettings()Lcom/apple/android/music/model/SocialProfileAdditionalSettings;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialProfileAdditionalSettingsResponse;->additionalSettings:Lcom/apple/android/music/model/SocialProfileAdditionalSettings;

    .line 2
    .line 3
    return-object p0
.end method

.method public setAdditionalSettings(Lcom/apple/android/music/model/SocialProfileAdditionalSettings;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/model/SocialProfileAdditionalSettingsResponse;->additionalSettings:Lcom/apple/android/music/model/SocialProfileAdditionalSettings;

    .line 2
    .line 3
    return-void
.end method
