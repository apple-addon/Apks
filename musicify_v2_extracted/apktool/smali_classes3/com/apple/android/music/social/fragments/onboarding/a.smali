.class public final synthetic Lcom/apple/android/music/social/fragments/onboarding/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lz0/t0;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;Lz0/t0;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/a;->a:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/a;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/a;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/social/fragments/onboarding/a;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/a;->a:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v1, v2}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->setContactsPageData(Lcom/apple/android/music/model/social/ContactsPageData;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/a;->b:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    iget-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/a;->c:Lz0/t0;

    .line 37
    .line 38
    const/4 v0, 0x0

    .line 39
    invoke-static {p1, v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->g1(Lz0/t0;Z)V

    .line 40
    .line 41
    .line 42
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->getContactsPageData()Lcom/apple/android/music/model/social/ContactsPageData;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    if-nez v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {v0, p1}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->loadListOfContacts(Z)V

    .line 52
    .line 53
    .line 54
    :cond_1
    :goto_0
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/a;->d:Lz0/t0;

    .line 57
    .line 58
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0
.end method
