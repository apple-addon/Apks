.class public final Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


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
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$d;->a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$d;->a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/View;->isEnabled()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/4 p2, 0x1

    .line 12
    if-ne p1, p2, :cond_0

    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 15
    .line 16
    if-eqz p0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->callOnClick()Z

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return p0
.end method
