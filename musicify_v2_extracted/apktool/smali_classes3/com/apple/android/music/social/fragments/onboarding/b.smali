.class public final synthetic Lcom/apple/android/music/social/fragments/onboarding/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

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
    iput-object p1, p0, Lcom/apple/android/music/social/fragments/onboarding/b;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/social/fragments/onboarding/b;->b:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/social/fragments/onboarding/b;->c:Lz0/t0;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/social/fragments/onboarding/b;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/b;->c:Lz0/t0;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/onboarding/b;->b:Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->h1()Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-object v1, p0, Lcom/apple/android/music/social/fragments/onboarding/b;->a:Landroid/content/Context;

    .line 15
    .line 16
    const-string v2, "android.permission.READ_CONTACTS"

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    const/4 v3, 0x0

    .line 23
    if-nez v2, :cond_0

    .line 24
    .line 25
    const/4 v2, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v2, v3

    .line 28
    :goto_0
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/onboarding/b;->d:Lz0/t0;

    .line 29
    .line 30
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    invoke-static {v1}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-nez v1, :cond_1

    .line 42
    .line 43
    invoke-static {p0, v3}, Lcom/apple/android/music/social/fragments/onboarding/FollowFriendsStepFragment;->g1(Lz0/t0;Z)V

    .line 44
    .line 45
    .line 46
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-virtual {v0}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->getContactsPageData()Lcom/apple/android/music/model/social/ContactsPageData;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    if-nez p0, :cond_2

    .line 54
    .line 55
    invoke-virtual {v0, v2}, Lcom/apple/android/music/social/viewmodel/SocialImportContactsViewModel;->loadListOfContacts(Z)V

    .line 56
    .line 57
    .line 58
    :cond_2
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    .line 60
    return-object p0
.end method
