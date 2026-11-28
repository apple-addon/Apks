.class public final Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$f;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;-><init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$f;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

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
    sget-object p1, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$i;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$i;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$f;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 4
    .line 5
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 10
    .line 11
    .line 12
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->access$get_updateSocialProfileResult$p(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 17
    .line 18
    invoke-virtual {p0, p2}, Lcom/apple/android/music/social/viewmodel/SocialViewModel;->isNetworkError(Ljava/lang/Throwable;)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    sget-object p0, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    sget-object p0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 28
    .line 29
    :goto_0
    const/4 v1, 0x0

    .line 30
    invoke-direct {v0, p0, v1, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
