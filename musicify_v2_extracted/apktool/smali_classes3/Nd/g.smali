.class public final synthetic LNd/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPd/b$a;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LNd/g;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p3, p0, LNd/g;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p2, p0, LNd/g;->a:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    iget-object v0, p0, LNd/g;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Lcom/apple/android/music/common/r;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-static {v1}, Lja/T0;->n(Z)V

    .line 12
    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 15
    .line 16
    iget-object v2, p0, LNd/g;->c:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v2, Lcom/apple/android/music/model/CollectionItemView;

    .line 19
    .line 20
    if-eq p1, v1, :cond_0

    .line 21
    .line 22
    invoke-interface {v2, p1}, Lcom/apple/android/music/model/CollectionItemView;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget p0, p0, LNd/g;->a:I

    .line 26
    .line 27
    invoke-virtual {v0, p0, v2}, Lcom/apple/android/music/common/r;->o(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 28
    .line 29
    .line 30
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance p1, Lcom/apple/android/music/events/SnackBarEvent;

    .line 35
    .line 36
    sget-object v0, LW7/d$c;->PROFILE_FOLLOW_REQUESTCANCEL:LW7/d$c;

    .line 37
    .line 38
    invoke-direct {p1, v0}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, p1}, Llh/b;->f(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public d()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LNd/g;->a:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget-object v1, p0, LNd/g;->b:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v1, LNd/l;

    .line 8
    .line 9
    iget-object v1, v1, LNd/l;->d:LNd/q;

    .line 10
    .line 11
    iget-object p0, p0, LNd/g;->c:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, LHd/l;

    .line 14
    .line 15
    invoke-interface {v1, p0, v0}, LNd/q;->b(LHd/u;I)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method
