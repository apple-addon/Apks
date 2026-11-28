.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/s;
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
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s;->b:Ljava/lang/Object;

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
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/s;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/player/viewmodel/EmojiBar;

    .line 9
    .line 10
    iget-object p0, p1, Lcom/apple/android/music/player/viewmodel/EmojiBar;->h:Landroidx/lifecycle/MutableLiveData;

    .line 11
    .line 12
    const-string p1, "MORE_EMOJIS_ICON"

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    sget-object p0, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->Companion:Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$b;

    .line 19
    .line 20
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    .line 22
    .line 23
    invoke-static {}, Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;->access$getKEY_UPSELL_API_RESULT$cp()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p1, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroidx/fragment/app/o;->getArguments()Landroid/os/Bundle;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-static {v0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "action_approve_collaborator"

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 40
    .line 41
    .line 42
    iget-object v1, p1, Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;->h:Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;

    .line 43
    .line 44
    if-eqz v1, :cond_0

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;->getInviteeSocialProfileId()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const/4 v1, 0x0

    .line 52
    :goto_0
    const-string v2, "key_profile_id"

    .line 53
    .line 54
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-static {p1}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 58
    .line 59
    .line 60
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    .line 62
    invoke-static {v0, p1, p0}, Lk8/V;->d(Landroid/os/Bundle;Landroidx/fragment/app/o;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
