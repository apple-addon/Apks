.class public final Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$e;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->lookupSocialProfiles(Ljava/util/Collection;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$e;->a:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lei/a;-><init>(Lei/e$b;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final handleException(Lei/e;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel$e;->a:Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;

    .line 5
    .line 6
    invoke-static {p0}, Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;->access$getMSocialBadgingResult(Lcom/apple/android/music/viewmodel/SocialBadgingViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 11
    .line 12
    sget-object v0, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 13
    .line 14
    sget-object v1, Lbi/y;->a:Lbi/y;

    .line 15
    .line 16
    invoke-direct {p1, v0, v1, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
