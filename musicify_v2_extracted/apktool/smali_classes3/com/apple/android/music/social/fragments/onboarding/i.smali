.class public final synthetic Lcom/apple/android/music/social/fragments/onboarding/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;

.field public final synthetic e:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;Lz0/t0;Lz0/t0;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->a:Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->e:Lz0/t0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->b:Lz0/t0;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->a:Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;

    .line 9
    .line 10
    iget-object v0, v0, Lcom/apple/android/music/social/fragments/onboarding/PrivacySetupStepFragment;->e:Landroidx/lifecycle/d0;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->c:Lz0/t0;

    .line 19
    .line 20
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/lang/Boolean;

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iget-object v2, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->d:Lz0/t0;

    .line 31
    .line 32
    invoke-interface {v2}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    check-cast v2, Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/i;->e:Lz0/t0;

    .line 43
    .line 44
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    invoke-virtual {v0, v1, v2, p0}, Lcom/apple/android/music/social/viewmodel/SocialProfilePrivacySetupViewModel;->commitPrivacyAndOnboard(ZZZ)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0
.end method
