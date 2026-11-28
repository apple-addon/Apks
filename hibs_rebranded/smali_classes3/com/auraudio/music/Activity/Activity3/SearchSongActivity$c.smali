.class public Lcom/auraudio/music/Activity/Activity3/SearchSongActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->initButtonListener()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->B3(Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;)Landroid/widget/EditText;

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
    iget-object p3, p0, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;

    .line 16
    .line 17
    invoke-static {p3}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->z3(Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;)Lcom/auraudio/music/Presenter/SearchSongActivityPresenter;

    .line 18
    .line 19
    .line 20
    move-result-object p3

    .line 21
    invoke-virtual {p3, p2}, Lcom/auraudio/music/Presenter/SearchSongActivityPresenter;->filterString(Ljava/lang/String;)Ljava/lang/String;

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
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;

    .line 32
    .line 33
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->B3(Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;)Landroid/widget/EditText;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 38
    .line 39
    .line 40
    iget-object p2, p0, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;

    .line 41
    .line 42
    invoke-static {p2}, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;->B3(Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;)Landroid/widget/EditText;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result p3

    .line 50
    invoke-virtual {p2, p3}, Landroid/widget/EditText;->setSelection(I)V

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
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/SearchSongActivity$c;->a:Lcom/auraudio/music/Activity/Activity3/SearchSongActivity;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object p2

    .line 67
    const p3, 0x7f13070c

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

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
    return-void
.end method
