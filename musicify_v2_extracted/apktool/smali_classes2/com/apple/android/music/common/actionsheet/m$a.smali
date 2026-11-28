.class public final Lcom/apple/android/music/common/actionsheet/m$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/m;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/model/SocialProfileFollowResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/m;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/actionsheet/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/m$a;->a:Lcom/apple/android/music/common/actionsheet/m;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/SocialProfileFollowResponse;

    .line 2
    .line 3
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    new-instance v0, Lcom/apple/android/music/events/SnackBarEvent;

    .line 8
    .line 9
    sget-object v1, LW7/d$c;->PROFILE_REMOVE:LW7/d$c;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/m$a;->a:Lcom/apple/android/music/common/actionsheet/m;

    .line 12
    .line 13
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/m;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 14
    .line 15
    invoke-virtual {v2}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-direct {v0, v1, v2}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Llh/b;->f(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/m;->a:Lcom/apple/android/music/model/BaseContentItem;

    .line 30
    .line 31
    check-cast p0, Lcom/apple/android/music/model/SocialProfile;

    .line 32
    .line 33
    sget-object p1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NOT_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Lcom/apple/android/music/model/SocialProfile;->setReverseFollowState(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 36
    .line 37
    .line 38
    new-instance p0, LP9/a;

    .line 39
    .line 40
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->SOCIAL_PROFILE_FOLLOWER_REMOVED:Lcom/apple/android/music/viewmodel/e;

    .line 41
    .line 42
    invoke-direct {p0, p1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method
