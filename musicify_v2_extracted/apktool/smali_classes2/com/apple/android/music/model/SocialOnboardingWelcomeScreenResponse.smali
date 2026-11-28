.class public Lcom/apple/android/music/model/SocialOnboardingWelcomeScreenResponse;
.super Lcom/apple/android/music/model/BaseResponse;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/model/MetricsBaseResponse;


# instance fields
.field public metrics:Lcom/apple/android/music/model/MetricsBase;

.field public welcomeScreen:Lcom/apple/android/music/model/SocialOnboardingWelcomeScreen;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/BaseResponse;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getResponseMetricBase()Lcom/apple/android/music/model/MetricsBase;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/model/SocialOnboardingWelcomeScreenResponse;->metrics:Lcom/apple/android/music/model/MetricsBase;

    .line 2
    .line 3
    return-object p0
.end method
