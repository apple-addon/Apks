.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/r;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/r;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/r;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/r;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->c0(Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->Companion:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;

    .line 15
    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getKEY_UPSELL_API_RESULT$cp()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;

    .line 24
    .line 25
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    const-string v1, "action_approve_collaborator"

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    iget-object v1, v0, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 39
    .line 40
    if-eqz v1, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;->getInviteeSocialProfileId()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    const/4 v1, 0x0

    .line 48
    :goto_0
    const-string v2, "key_profile_id"

    .line 49
    .line 50
    invoke-virtual {p1, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 54
    .line 55
    .line 56
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 57
    .line 58
    invoke-static {p1, v0, p0}, Lk8/V;->d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
