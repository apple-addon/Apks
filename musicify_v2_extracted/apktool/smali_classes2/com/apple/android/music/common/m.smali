.class public final synthetic Lcom/apple/android/music/common/m;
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
    iput-object p1, p0, Lcom/apple/android/music/common/m;->a:Lcom/apple/android/music/common/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/m;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/m;->c:I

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
    iget-object v0, p0, Lcom/apple/android/music/common/m;->a:Lcom/apple/android/music/common/r;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/apple/android/music/common/m;->b:Lcom/apple/android/music/model/CollectionItemView;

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
    iget p0, p0, Lcom/apple/android/music/common/m;->c:I

    .line 18
    .line 19
    invoke-virtual {v0, p0, v2}, Lcom/apple/android/music/common/r;->o(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 20
    .line 21
    .line 22
    sget-object p0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOWING:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 23
    .line 24
    if-ne p1, p0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance p1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 31
    .line 32
    sget-object v0, LW7/d$c;->PROFILE_FOLLOW:LW7/d$c;

    .line 33
    .line 34
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_1
    sget-object p0, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_FOLLOW_REQUESTED:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 50
    .line 51
    if-ne p1, p0, :cond_2

    .line 52
    .line 53
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    new-instance p1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 58
    .line 59
    sget-object v0, LW7/d$c;->PROFILE_FOLLOW_REQUESTED:LW7/d$c;

    .line 60
    .line 61
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    return-void
.end method
