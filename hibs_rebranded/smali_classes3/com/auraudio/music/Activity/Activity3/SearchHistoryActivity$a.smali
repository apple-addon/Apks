.class public Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->initListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->C3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)Landroid/widget/EditText;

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
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    iget-object p3, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 20
    .line 21
    invoke-static {p3}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->D3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)Lt5/T;

    .line 22
    .line 23
    .line 24
    move-result-object p3

    .line 25
    invoke-interface {p3, p2}, Lt5/T;->filterString(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p3

    .line 29
    invoke-virtual {p2, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    if-nez p2, :cond_0

    .line 34
    .line 35
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 36
    .line 37
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->C3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)Landroid/widget/EditText;

    .line 38
    .line 39
    .line 40
    move-result-object p2

    .line 41
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 45
    .line 46
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;->C3(Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;)Landroid/widget/EditText;

    .line 47
    .line 48
    .line 49
    move-result-object p2

    .line 50
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 51
    .line 52
    .line 53
    move-result p3

    .line 54
    invoke-virtual {p2, p3}, Landroid/widget/EditText;->setSelection(I)V

    .line 55
    .line 56
    .line 57
    :cond_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    const/16 p2, 0x28

    .line 62
    .line 63
    if-lt p1, p2, :cond_1

    .line 64
    .line 65
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity$a;->a:Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    const p3, 0x7f13070c

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :cond_1
    return-void
.end method
