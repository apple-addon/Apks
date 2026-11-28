.class public final La7/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/widget/TextView$OnEditorActionListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La7/k;->a:Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onEditorAction(Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getAction()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const/16 p2, 0x42

    .line 14
    .line 15
    if-ne p1, p2, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, La7/k;->a:Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->dismissKeyboard()V

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
.end method
