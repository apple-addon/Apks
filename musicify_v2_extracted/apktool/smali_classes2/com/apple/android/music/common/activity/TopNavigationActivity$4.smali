.class Lcom/apple/android/music/common/activity/TopNavigationActivity$4;
.super Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/activity/TopNavigationActivity;->L0()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/activity/TopNavigationActivity;Landroidx/lifecycle/C;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$4;->this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lcom/apple/android/music/viewmodel/BasePropertiesChangeViewModelObserver;-><init>(Landroidx/lifecycle/C;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onUpdate(Ljava/lang/Integer;)V
    .locals 6

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity$4;->this$0:Lcom/apple/android/music/common/activity/TopNavigationActivity;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/activity/BaseActivity;->J0:Lcom/apple/android/music/common/ActivityViewModel;

    const/16 v2, 0x20

    .line 4
    const-class v3, LJ9/a;

    invoke-interface {v1, v2, v3}, Lcom/apple/android/music/viewmodel/a;->getAttributeValue(ILjava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJ9/a;

    if-eqz v1, :cond_5

    .line 5
    sget-object v2, LJ6/f$a;->PLAYLIST_NAME:LJ6/f$a;

    invoke-interface {v1, v2}, LJ9/a;->getPlaylistProperty(LJ6/f$a;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    if-lez v0, :cond_2

    if-eqz v1, :cond_1

    .line 6
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    :goto_0
    if-ge v2, v3, :cond_1

    invoke-virtual {v1, v2}, Ljava/lang/String;->codePointAt(I)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Character;->isWhitespace(I)Z

    move-result v5

    if-nez v5, :cond_0

    .line 7
    iget-object v2, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->X0:Lcom/apple/android/music/collection/DialogFlowViewModel;

    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    .line 8
    filled-new-array {p1, v1}, [Ljava/lang/Object;

    move-result-object p1

    const v1, 0x7f120020

    .line 9
    invoke-virtual {p0, v1, v0, p1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    return-void

    .line 10
    :cond_0
    invoke-static {v4}, Ljava/lang/Character;->charCount(I)I

    move-result v4

    add-int/2addr v2, v4

    goto :goto_0

    .line 11
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->X0:Lcom/apple/android/music/collection/DialogFlowViewModel;

    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    .line 12
    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const v2, 0x7f120021

    .line 13
    invoke-virtual {p0, v2, v0, p1}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    return-void

    :cond_2
    if-eqz v1, :cond_4

    .line 14
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result p1

    :goto_1
    if-ge v2, p1, :cond_4

    invoke-virtual {v1, v2}, Ljava/lang/String;->codePointAt(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isWhitespace(I)Z

    move-result v3

    if-nez v3, :cond_3

    .line 15
    iget-object p1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->X0:Lcom/apple/android/music/collection/DialogFlowViewModel;

    const v0, 0x7f1407f5

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    return-void

    .line 16
    :cond_3
    invoke-static {v0}, Ljava/lang/Character;->charCount(I)I

    move-result v0

    add-int/2addr v2, v0

    goto :goto_1

    .line 17
    :cond_4
    iget-object p1, p0, Lcom/apple/android/music/common/activity/TopNavigationActivity;->X0:Lcom/apple/android/music/collection/DialogFlowViewModel;

    const v0, 0x7f1407f6

    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/DialogFlowViewModel;->notifyPromptMessage(Ljava/lang/String;)V

    :cond_5
    return-void
.end method

.method public bridge synthetic onUpdate(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/activity/TopNavigationActivity$4;->onUpdate(Ljava/lang/Integer;)V

    return-void
.end method
