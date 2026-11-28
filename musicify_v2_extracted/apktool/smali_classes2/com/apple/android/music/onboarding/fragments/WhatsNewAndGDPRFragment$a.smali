.class public final Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$a;->a:Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onStart(Landroidx/lifecycle/C;)V
    .locals 1

    .line 1
    const-string v0, "owner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$a;->a:Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;

    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;->b:Landroidx/lifecycle/d0;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->onPrivacyPageStarted()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final onStop(Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment$a;->a:Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/onboarding/fragments/WhatsNewAndGDPRFragment;->b:Landroidx/lifecycle/d0;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/OffersOrStorePageVisibilityViewModel;->onPrivacyPageStopped()V

    .line 12
    .line 13
    .line 14
    return-void
.end method
