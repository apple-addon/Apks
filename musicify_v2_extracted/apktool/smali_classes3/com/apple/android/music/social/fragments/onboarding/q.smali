.class public final synthetic Lcom/apple/android/music/social/fragments/onboarding/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

.field public final synthetic b:Z

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;ZLz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/q;->a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/apple/android/music/social/fragments/onboarding/q;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/q;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/q;->a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->i1()Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->getSelectedPlaylistIds()Landroidx/lifecycle/MutableLiveData;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-boolean v1, p0, Lcom/apple/android/music/social/fragments/onboarding/q;->b:Z

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    sget-object p0, Lbi/z;->a:Lbi/z;

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/q;->c:Lz0/t0;

    .line 19
    .line 20
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Ljava/util/List;

    .line 25
    .line 26
    check-cast p0, Ljava/lang/Iterable;

    .line 27
    .line 28
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    .line 30
    const/16 v2, 0xa

    .line 31
    .line 32
    invoke-static {p0, v2}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 37
    .line 38
    .line 39
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Lab/b;

    .line 54
    .line 55
    iget-object v2, v2, Lab/b;->a:Ljava/lang/String;

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    invoke-static {v1}, Lbi/v;->R0(Ljava/lang/Iterable;)Ljava/util/Set;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    :goto_1
    invoke-virtual {v0, p0}, Landroidx/lifecycle/MutableLiveData;->setValue(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 69
    .line 70
    return-object p0
.end method
