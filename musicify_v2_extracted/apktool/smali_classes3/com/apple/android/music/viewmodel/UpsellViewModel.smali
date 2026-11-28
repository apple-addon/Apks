.class public Lcom/apple/android/music/viewmodel/UpsellViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# instance fields
.field private bannerDS:Lcom/apple/android/music/common/O0;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getBannerDS()Lcom/apple/android/music/common/O0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/UpsellViewModel;->bannerDS:Lcom/apple/android/music/common/O0;

    .line 2
    .line 3
    return-object p0
.end method

.method public invalidateResponse()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/viewmodel/UpsellViewModel;->bannerDS:Lcom/apple/android/music/common/O0;

    .line 3
    .line 4
    return-void
.end method

.method public setBannerDS(Lcom/apple/android/music/common/O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/UpsellViewModel;->bannerDS:Lcom/apple/android/music/common/O0;

    .line 2
    .line 3
    return-void
.end method
