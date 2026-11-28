.class public final Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$b;->a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$b;->a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-virtual {p0, p1}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->e1(Z)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 8
    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, Lq/k;->getText()Landroid/text/Editable;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    :goto_0
    invoke-virtual {p0}, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d1()Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0, p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->getRedeemCodeDetails(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
