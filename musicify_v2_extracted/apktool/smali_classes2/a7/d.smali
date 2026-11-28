.class public final synthetic La7/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La7/d;->a:Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    sget v0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->k:I

    .line 2
    .line 3
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_1

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    if-eq p2, p0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->performClick()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_1
    iget-object p0, p0, La7/d;->a:Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/common/BaseActivityFragment;->dismissKeyboard()V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lcom/apple/android/music/amplify/AmplifyRedeemCodeFragment;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 24
    .line 25
    if-eqz p0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0}, Landroid/view/View;->clearFocus()V

    .line 28
    .line 29
    .line 30
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 31
    return p0
.end method
