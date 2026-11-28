.class public final synthetic Lcom/apple/android/music/common/actionsheet/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/l;

.field public final synthetic b:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/l;Lcom/apple/android/music/model/BaseContentItem;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/k;->a:Lcom/apple/android/music/common/actionsheet/l;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/k;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/common/actionsheet/k;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p1, Lcom/apple/android/music/model/SocialProfileStatus;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/k;->a:Lcom/apple/android/music/common/actionsheet/l;

    .line 4
    .line 5
    invoke-static {}, Llh/b;->b()Llh/b;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    new-instance v2, Lcom/apple/android/music/events/SnackBarEvent;

    .line 10
    .line 11
    sget-object v3, LW7/d$c;->PROFILE_BLOCK:LW7/d$c;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/k;->b:Lcom/apple/android/music/model/BaseContentItem;

    .line 14
    .line 15
    invoke-virtual {v4}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    invoke-direct {v2, v3, v5}, Lcom/apple/android/music/events/SnackBarEvent;-><init>(LW7/d$c;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v2}, Llh/b;->f(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    sget-object v1, Lcom/apple/android/music/model/SocialProfileStatus;->PROFILE_NONE:Lcom/apple/android/music/model/SocialProfileStatus;

    .line 30
    .line 31
    if-eq p1, v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {v4, p1}, Lcom/apple/android/music/model/BaseContentItem;->setSocialProfileFollowStatus(Lcom/apple/android/music/model/SocialProfileStatus;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 41
    .line 42
    sget-object v2, Lja/T0;->m:LO2/e$a;

    .line 43
    .line 44
    invoke-virtual {p1, v2, v1}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    iget-object p1, v0, Lcom/apple/android/music/common/actionsheet/l;->c:Lcom/apple/android/music/common/actionsheet/e;

    .line 48
    .line 49
    iget p0, p0, Lcom/apple/android/music/common/actionsheet/k;->c:I

    .line 50
    .line 51
    invoke-virtual {p1, p0, v4}, Lcom/apple/android/music/common/r;->o(ILcom/apple/android/music/model/CollectionItemView;)V

    .line 52
    .line 53
    .line 54
    new-instance p0, LP9/a;

    .line 55
    .line 56
    sget-object p1, Lcom/apple/android/music/viewmodel/e;->SOCIAL_PROFILE_BLOCK_STATUS_CHANGED:Lcom/apple/android/music/viewmodel/e;

    .line 57
    .line 58
    invoke-direct {p0, p1}, LP9/a;-><init>(Lcom/apple/android/music/viewmodel/e;)V

    .line 59
    .line 60
    .line 61
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 62
    .line 63
    .line 64
    return-void
.end method
