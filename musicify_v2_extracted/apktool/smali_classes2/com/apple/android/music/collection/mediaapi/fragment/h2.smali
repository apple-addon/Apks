.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/h2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/ViewStub$OnInflateListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;

.field public final synthetic b:Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h2;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h2;->b:Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onInflate(Landroid/view/ViewStub;Landroid/view/View;)V
    .locals 2

    .line 1
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;->h:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const p1, 0x7f0a0a8f

    .line 6
    .line 7
    .line 8
    invoke-virtual {p2, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/appcompat/widget/SwitchCompat;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    const/4 p2, 0x0

    .line 17
    if-eqz p1, :cond_2

    .line 18
    .line 19
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h2;->a:Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->isUserUnder18()Landroidx/lifecycle/MutableLiveData;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/Boolean;

    .line 34
    .line 35
    if-eqz v0, :cond_1

    .line 36
    .line 37
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    move v0, p2

    .line 43
    :goto_1
    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/SwitchCompat;->setChecked(Z)V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/h2;->b:Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/apple/android/music/social/lightidentity/a;->f1()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v1, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel"

    .line 53
    .line 54
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;

    .line 58
    .line 59
    if-eqz p1, :cond_3

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    :cond_3
    invoke-virtual {v0, p2}, Lcom/apple/android/music/collection/mediaapi/viewmodel/CollabJoinSessionViewModel;->setApproveCollabChecked(Z)V

    .line 66
    .line 67
    .line 68
    if-eqz p1, :cond_4

    .line 69
    .line 70
    new-instance p2, Lcom/apple/android/music/collection/mediaapi/fragment/k2;

    .line 71
    .line 72
    invoke-direct {p2, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/k2;-><init>(Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p1, p2}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 76
    .line 77
    .line 78
    :cond_4
    return-void
.end method
