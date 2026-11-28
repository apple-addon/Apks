.class public Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->initButtonListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Landroid/widget/EditText;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 16
    .line 17
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->H3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Lh6/P;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p3, p2}, Lh6/P;->filterString(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-nez p2, :cond_0

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 32
    .line 33
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Landroid/widget/EditText;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 41
    .line 42
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Landroid/widget/EditText;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result p4

    .line 50
    invoke-virtual {p2, p4}, Landroid/widget/EditText;->setSelection(I)V

    .line 51
    .line 52
    .line 53
    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    const/16 p2, 0x28

    .line 58
    .line 59
    if-lt p1, p2, :cond_1

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    const p4, 0x7f13070c

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, p4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 78
    .line 79
    invoke-static {p1}, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;)Lcom/auraudio/music/ui/widgets/ChildViewPager;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    const/4 p2, 0x3

    .line 88
    if-ne p1, p2, :cond_3

    .line 89
    .line 90
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    if-nez p1, :cond_3

    .line 95
    .line 96
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 97
    .line 98
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->T:Landroid/os/Handler;

    .line 99
    .line 100
    const/4 p2, 0x1

    .line 101
    invoke-virtual {p1, p2}, Landroid/os/Handler;->hasMessages(I)Z

    .line 102
    .line 103
    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_2

    .line 106
    .line 107
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 108
    .line 109
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->T:Landroid/os/Handler;

    .line 110
    .line 111
    invoke-virtual {p1, p2}, Landroid/os/Handler;->removeMessages(I)V

    .line 112
    .line 113
    .line 114
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity$i;->a:Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;

    .line 115
    .line 116
    iget-object p1, p1, Lcom/auraudio/music/onlinesource/sonyhires/SonySearchActivity;->T:Landroid/os/Handler;

    .line 117
    .line 118
    const-wide/16 p3, 0x1f4

    .line 119
    .line 120
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->sendEmptyMessageDelayed(IJ)Z

    .line 121
    .line 122
    .line 123
    :cond_3
    return-void
.end method
