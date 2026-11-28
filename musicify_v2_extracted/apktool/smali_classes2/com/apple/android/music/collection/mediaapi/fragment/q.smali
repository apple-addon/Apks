.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewStub$OnInflateListener;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q;->b:Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onInflate(Landroid/view/ViewStub;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {p2}, Landroidx/databinding/g;->a(Landroid/view/View;)Landroidx/databinding/ViewDataBinding;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q;->a:Lkotlin/jvm/internal/F;

    .line 6
    .line 7
    iput-object p1, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p1, Lq8/I1;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/q;->b:Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/SocialProfile;->getTitle()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v1, v0

    .line 32
    :goto_0
    invoke-virtual {p1, v1}, Lq8/I1;->setTitle(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object p1, p2, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p1, Lq8/I1;

    .line 38
    .line 39
    if-eqz p1, :cond_3

    .line 40
    .line 41
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 42
    .line 43
    if-eqz p0, :cond_2

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->getSocialProfile()Lcom/apple/android/music/mediaapi/models/SocialProfile;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    if-eqz p0, :cond_2

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getImageUrl()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :cond_2
    invoke-virtual {p1, v0}, Lq8/I1;->setImageUrl(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    :cond_3
    return-void
.end method
