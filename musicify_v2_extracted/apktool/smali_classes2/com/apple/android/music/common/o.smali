.class public final synthetic Lcom/apple/android/music/common/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/r;

.field public final synthetic b:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/o;->a:Lcom/apple/android/music/common/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/o;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/o;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/o;->a:Lcom/apple/android/music/common/r;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/common/o;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    if-eq p1, v1, :cond_0

    .line 13
    .line 14
    invoke-interface {v2, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget p0, p0, Lcom/apple/android/music/common/o;->c:I

    .line 18
    .line 19
    invoke-virtual {v0, p0, v2}, Lcom/apple/android/music/common/r;->o(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    new-instance p1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 27
    .line 28
    sget-object v0, LW7/d$c;->PROFILE_UNBLOCK:LW7/d$c;

    .line 29
    .line 30
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    new-instance p0, LP9/a;

    .line 45
    .line 46
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->SOCIAL_PROFILE_BLOCK_STATUS_CHANGED:Lcom/apple/android/music/viewmodel/e;

    .line 47
    .line 48
    invoke-direct {p0, p1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 52
    .line 53
    .line 54
    return-void
.end method
