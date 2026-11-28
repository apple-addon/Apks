.class public final Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$j;
.super Lei/a;
.source "MusicApp"

# interfaces
.implements LNj/D;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;-><init>(Lcom/apple/android/music/figarometrics/events/PageRenderEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)V
    .locals 1

    .line 1
    sget-object v0, LNj/D$a;->a:LNj/D$a;

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$j;->a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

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
    new-instance p1, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$n;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$j;->a:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;

    .line 4
    .line 5
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$n;-><init>(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p0, p1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->access$get_userProfile$p(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;)Landroidx/lifecycle/MutableLiveData;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    new-instance p1, Lcom/apple/android/music/common/T0;

    .line 16
    .line 17
    sget-object v0, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel;->Companion:Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$a;

    .line 18
    .line 19
    invoke-static {v0, p2}, Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$a;->a(Lcom/apple/android/music/social/viewmodel/SocialProfileViewModel$a;Ljava/lang/Throwable;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    sget-object v0, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 29
    .line 30
    :goto_0
    const/4 v1, 0x0

    .line 31
    invoke-direct {p1, v0, v1, p2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
