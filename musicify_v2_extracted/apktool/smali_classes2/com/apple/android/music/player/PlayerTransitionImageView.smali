.class public Lcom/apple/android/music/player/PlayerTransitionImageView;
.super Lcom/apple/android/music/common/CustomImageView;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/PlayerTransitionImageView$b;,
        Lcom/apple/android/music/player/PlayerTransitionImageView$a;,
        Lcom/apple/android/music/player/PlayerTransitionImageView$c;
    }
.end annotation


# instance fields
.field public f0:Lcom/apple/android/music/player/PlayerTransitionImageView$b;

.field public g0:Lcom/apple/android/music/player/PlayerTransitionImageView$a;

.field public final h0:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/android/music/common/CustomImageView;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/player/PlayerTransitionImageView;->h0:Landroidx/lifecycle/MutableLiveData;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/CustomImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 4
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/player/PlayerTransitionImageView;->h0:Landroidx/lifecycle/MutableLiveData;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/common/CustomImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 6
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/player/PlayerTransitionImageView;->h0:Landroidx/lifecycle/MutableLiveData;

    return-void
.end method


# virtual methods
.method public getImageViewTarget()Lcom/apple/android/music/common/CustomImageView$c;
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/player/PlayerTransitionImageView$c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p0}, Lcom/apple/android/music/player/PlayerTransitionImageView$c;-><init>(Lcom/apple/android/music/player/PlayerTransitionImageView;Lcom/apple/android/music/player/PlayerTransitionImageView;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public setOnLoadFailedAction(Lcom/apple/android/music/player/PlayerTransitionImageView$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/PlayerTransitionImageView;->g0:Lcom/apple/android/music/player/PlayerTransitionImageView$a;

    .line 2
    .line 3
    return-void
.end method

.method public setOnResourceAction(Lcom/apple/android/music/player/PlayerTransitionImageView$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/PlayerTransitionImageView;->f0:Lcom/apple/android/music/player/PlayerTransitionImageView$b;

    .line 2
    .line 3
    return-void
.end method

.method public setVisibility(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/apple/android/music/player/PlayerTransitionImageView;->h0:Landroidx/lifecycle/MutableLiveData;

    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
