.class public final Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/text/TextWatcher;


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
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$c;->a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 7

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog$c;->a:Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;

    .line 2
    .line 3
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->d:Lcom/apple/android/music/common/views/CustomEditText;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lq/k;->getText()Landroid/text/Editable;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    const/4 v0, 0x0

    .line 20
    if-eqz p1, :cond_9

    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    const/4 v2, 0x1

    .line 27
    sub-int/2addr v1, v2

    .line 28
    move v3, v0

    .line 29
    move v4, v3

    .line 30
    :goto_1
    if-gt v3, v1, :cond_6

    .line 31
    .line 32
    if-nez v4, :cond_1

    .line 33
    .line 34
    move v5, v3

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    move v5, v1

    .line 37
    :goto_2
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    const/16 v6, 0x20

    .line 42
    .line 43
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->h(II)I

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-gtz v5, :cond_2

    .line 48
    .line 49
    move v5, v2

    .line 50
    goto :goto_3

    .line 51
    :cond_2
    move v5, v0

    .line 52
    :goto_3
    if-nez v4, :cond_4

    .line 53
    .line 54
    if-nez v5, :cond_3

    .line 55
    .line 56
    move v4, v2

    .line 57
    goto :goto_1

    .line 58
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_4
    if-nez v5, :cond_5

    .line 62
    .line 63
    goto :goto_4

    .line 64
    :cond_5
    add-int/lit8 v1, v1, -0x1

    .line 65
    .line 66
    goto :goto_1

    .line 67
    :cond_6
    :goto_4
    add-int/2addr v1, v2

    .line 68
    invoke-virtual {p1, v3, v1}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_7

    .line 81
    .line 82
    goto :goto_5

    .line 83
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 84
    .line 85
    if-eqz p1, :cond_8

    .line 86
    .line 87
    invoke-virtual {p1, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 88
    .line 89
    .line 90
    :cond_8
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 91
    .line 92
    if-eqz p0, :cond_b

    .line 93
    .line 94
    invoke-virtual {p0, v2}, Landroid/view/View;->setClickable(Z)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :cond_9
    :goto_5
    iget-object p1, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 99
    .line 100
    if-eqz p1, :cond_a

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Landroid/view/View;->setEnabled(Z)V

    .line 103
    .line 104
    .line 105
    :cond_a
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/GiftCardRedeemDialog;->b:Lcom/apple/android/music/common/views/CustomTextButton;

    .line 106
    .line 107
    if-eqz p0, :cond_b

    .line 108
    .line 109
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 110
    .line 111
    .line 112
    :cond_b
    return-void
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    return-void
.end method
