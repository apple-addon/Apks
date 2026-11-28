.class public final synthetic Lcom/apple/android/music/common/n;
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
    iput-object p1, p0, Lcom/apple/android/music/common/n;->a:Lcom/apple/android/music/common/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/n;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/n;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    .line 1
    check-cast p1, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/n;->a:Lcom/apple/android/music/common/r;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 13
    .line 14
    sget-object v3, Lja/T0;->m:LO2/e$a;

    .line 15
    .line 16
    invoke-virtual {v1, v3, v2}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/apple/android/music/common/n;->b:Lcom/apple/android/music/model/CollectionItemView;

    .line 22
    .line 23
    if-eq p1, v1, :cond_0

    .line 24
    .line 25
    invoke-interface {v2, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    iget p0, p0, Lcom/apple/android/music/common/n;->c:I

    .line 29
    .line 30
    invoke-virtual {v0, p0, v2}, Lcom/apple/android/music/common/r;->o(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    new-instance p1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 38
    .line 39
    sget-object v0, LW7/d$c;->PROFILE_UNFOLLOW:LW7/d$c;

    .line 40
    .line 41
    invoke-interface {v2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-direct {p1, v0, v1}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    return-void
.end method
