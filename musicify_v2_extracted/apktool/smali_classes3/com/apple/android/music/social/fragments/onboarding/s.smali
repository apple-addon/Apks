.class public final synthetic Lcom/apple/android/music/social/fragments/onboarding/s;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/s;->a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/s;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/s;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/s;->b:Lz0/t0;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/s;->a:Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/onboarding/SharePlaylistStepFragment;->i1()Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/s;->c:Lz0/t0;

    .line 15
    .line 16
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    check-cast p0, Ljava/util/Set;

    .line 21
    .line 22
    const-string v1, "SheetContent$lambda$3(...)"

    .line 23
    .line 24
    invoke-static {p0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, Lcom/apple/android/music/social/viewmodel/SocialSharePlaylistViewModel;->postPlaylists(Ljava/util/Set;)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0
.end method
