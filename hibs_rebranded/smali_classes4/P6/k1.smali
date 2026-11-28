.class public LP6/k1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/k1$a;
    }
.end annotation


# instance fields
.field public a:LP6/A;

.field public b:Landroid/widget/EditText;

.field public c:Landroid/widget/ImageButton;

.field public d:Landroid/content/Context;

.field public e:Ljava/lang/String;

.field public f:LP6/k1$a;

.field public g:Landroid/view/View$OnClickListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LP6/k1;->d:Landroid/content/Context;

    .line 3
    invoke-virtual {p0}, LP6/k1;->e()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LP6/k1;->d:Landroid/content/Context;

    .line 6
    iput-object p2, p0, LP6/k1;->e:Ljava/lang/String;

    .line 7
    invoke-virtual {p0}, LP6/k1;->e()V

    return-void
.end method

.method public static synthetic a(LP6/k1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/k1;->h()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/k1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/k1;->f(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/k1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/k1;->g(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public d()LP6/A;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()V
    .locals 4

    .line 1
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    new-instance v0, LP6/A;

    .line 6
    .line 7
    iget-object v1, p0, LP6/k1;->d:Landroid/content/Context;

    .line 8
    .line 9
    const v2, 0x7f140154

    .line 10
    .line 11
    .line 12
    const/16 v3, 0x60

    .line 13
    .line 14
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, LP6/k1;->a:LP6/A;

    .line 18
    .line 19
    const v1, 0x7f0d00ec

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 26
    .line 27
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const v1, 0x7f0a0319

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Landroid/widget/EditText;

    .line 39
    .line 40
    iput-object v1, p0, LP6/k1;->b:Landroid/widget/EditText;

    .line 41
    .line 42
    const v1, 0x7f0a03f5

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, Landroid/widget/ImageButton;

    .line 50
    .line 51
    iput-object v0, p0, LP6/k1;->c:Landroid/widget/ImageButton;

    .line 52
    .line 53
    iget-object v0, p0, LP6/k1;->e:Ljava/lang/String;

    .line 54
    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    iget-object v1, p0, LP6/k1;->a:LP6/A;

    .line 58
    .line 59
    iget-object v1, v1, LP6/A;->f:Landroid/widget/TextView;

    .line 60
    .line 61
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 62
    .line 63
    .line 64
    :cond_0
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 65
    .line 66
    const/4 v1, 0x1

    .line 67
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 71
    .line 72
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 73
    .line 74
    new-instance v1, LP6/h1;

    .line 75
    .line 76
    invoke-direct {v1, p0}, LP6/h1;-><init>(LP6/k1;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 80
    .line 81
    .line 82
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 83
    .line 84
    iget-object v0, v0, LP6/A;->d:Landroid/widget/TextView;

    .line 85
    .line 86
    new-instance v1, LP6/i1;

    .line 87
    .line 88
    invoke-direct {v1, p0}, LP6/i1;-><init>(LP6/k1;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 92
    .line 93
    .line 94
    :cond_1
    iget-object v0, p0, LP6/k1;->b:Landroid/widget/EditText;

    .line 95
    .line 96
    const-string v1, ""

    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public final synthetic f(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/k1;->j()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic g(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/k1;->i()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic h()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/k1;->b:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setSelection(I)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LP6/k1;->b:Landroid/widget/EditText;

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->requestFocus()Z

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LP6/k1;->b:Landroid/widget/EditText;

    .line 20
    .line 21
    iget-object v1, p0, LP6/k1;->a:LP6/A;

    .line 22
    .line 23
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/AudioOptionTool;->showKeyboard(Landroid/widget/EditText;Landroid/app/Dialog;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final i()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->cancel()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, LP6/k1;->b:Landroid/widget/EditText;

    .line 17
    .line 18
    const-string v1, ""

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final j()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/k1;->b:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, LP6/k1;->d:Landroid/content/Context;

    .line 22
    .line 23
    const-string v1, "value required"

    .line 24
    .line 25
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object v1, p0, LP6/k1;->f:LP6/k1$a;

    .line 30
    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    invoke-interface {v1, v0}, LP6/k1$a;->a(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    return-void

    .line 40
    :cond_1
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, LP6/k1;->a:LP6/A;

    .line 51
    .line 52
    invoke-virtual {v0}, LP6/A;->cancel()V

    .line 53
    .line 54
    .line 55
    :cond_2
    return-void
.end method

.method public k(Ljava/lang/String;LP6/k1$a;)V
    .locals 2

    .line 1
    iput-object p2, p0, LP6/k1;->f:LP6/k1$a;

    .line 2
    .line 3
    iget-object p2, p0, LP6/k1;->a:LP6/A;

    .line 4
    .line 5
    if-eqz p2, :cond_1

    .line 6
    .line 7
    iget-object p2, p0, LP6/k1;->b:Landroid/widget/EditText;

    .line 8
    .line 9
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, LP6/k1;->a:LP6/A;

    .line 13
    .line 14
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-nez p1, :cond_0

    .line 19
    .line 20
    iget-object p1, p0, LP6/k1;->a:LP6/A;

    .line 21
    .line 22
    invoke-virtual {p1}, LP6/A;->show()V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-eqz p1, :cond_1

    .line 34
    .line 35
    new-instance p2, LP6/j1;

    .line 36
    .line 37
    invoke-direct {p2, p0}, LP6/j1;-><init>(LP6/k1;)V

    .line 38
    .line 39
    .line 40
    const-wide/16 v0, 0x64

    .line 41
    .line 42
    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    return-void
.end method
