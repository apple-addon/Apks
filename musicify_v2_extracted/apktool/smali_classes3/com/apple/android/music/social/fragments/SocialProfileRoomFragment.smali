.class public final Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;
.super LYb/i;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006\u00b2\u0006\u000c\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;",
        "LYb/i;",
        "<init>",
        "()V",
        "Lcom/apple/android/music/social/viewmodel/c;",
        "uiState",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:Landroidx/lifecycle/d0;

.field public final b:LZb/f;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, LYb/i;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LAa/e;

    .line 5
    .line 6
    const/16 v1, 0x9

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, LAa/e;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$b;

    .line 12
    .line 13
    invoke-direct {v1, p0}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$b;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;)V

    .line 14
    .line 15
    .line 16
    sget-object v2, Lai/m;->NONE:Lai/m;

    .line 17
    .line 18
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$c;

    .line 19
    .line 20
    invoke-direct {v3, v1}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$c;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$b;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v2, v3}, Lai/l;->a(Lai/m;Loi/a;)Lai/k;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 28
    .line 29
    const-class v3, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 30
    .line 31
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    new-instance v3, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$d;

    .line 36
    .line 37
    invoke-direct {v3, v1}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$d;-><init>(Lai/k;)V

    .line 38
    .line 39
    .line 40
    new-instance v4, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$e;

    .line 41
    .line 42
    invoke-direct {v4, v1}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$e;-><init>(Lai/k;)V

    .line 43
    .line 44
    .line 45
    invoke-static {p0, v2, v3, v4, v0}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->a:Landroidx/lifecycle/d0;

    .line 50
    .line 51
    new-instance v0, LZb/f;

    .line 52
    .line 53
    invoke-direct {v0}, LZb/f;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->b:LZb/f;

    .line 57
    .line 58
    return-void
.end method


# virtual methods
.method public final PageContent(Lz0/n;I)V
    .locals 2

    .line 1
    const p2, 0x748377a9

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object p2, LRb/n;->h:Lz0/E1;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->b:LZb/f;

    .line 10
    .line 11
    invoke-virtual {p2, v0}, Lz0/E1;->b(Ljava/lang/Object;)Lz0/P0;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    new-instance v0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$a;

    .line 16
    .line 17
    invoke-direct {v0, p0}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment$a;-><init>(Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;)V

    .line 18
    .line 19
    .line 20
    const p0, 0x502e0ae9

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    invoke-static {p0, v1, v0, p1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const/16 v0, 0x38

    .line 29
    .line 30
    invoke-static {p2, p0, p1, v0}, Lz0/F;->a(Lz0/P0;Loi/p;Lz0/n;I)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1}, Lz0/n;->J()V

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public final getLockupFactory()LZb/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->b:LZb/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageContext()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Profile"

    .line 2
    .line 3
    return-object p0
.end method

.method public final getMetricPageId()Ljava/lang/String;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getMetricPageType()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Profile"

    .line 2
    .line 3
    return-object p0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lcom/apple/android/music/common/BaseActivityFragment;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    const-string v2, "KEY_SOCIAL_PROFILE_MODULE_TYPE"

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, v1

    .line 23
    :goto_0
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    const-string v1, "key_profile_id"

    .line 30
    .line 31
    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    :cond_1
    invoke-virtual {p1, v0, v1}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->init(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string v0, "view"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1, p2}, Lcom/apple/android/music/common/BaseActivityFragment;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-static {p1, p2}, Lx2/T;->a(Landroid/view/Window;Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->t1()Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->load()V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public final t1()Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/fragments/SocialProfileRoomFragment;->a:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;

    .line 8
    .line 9
    return-object p0
.end method
