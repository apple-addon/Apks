.class public LP6/H;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/H$a;
    }
.end annotation


# instance fields
.field public a:LP6/A;

.field public b:Landroid/content/Context;

.field public c:LP6/H$a;


# direct methods
.method public constructor <init>(Landroid/content/Context;LP6/H$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP6/H;->b:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, LP6/H;->c:LP6/H$a;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(LP6/H;Landroid/widget/EditText;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LP6/H;->d(Landroid/widget/EditText;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/H;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/H;->e(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final c()V
    .locals 7

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LP6/H;->b:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f140154

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x63

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LP6/H;->a:LP6/A;

    .line 14
    .line 15
    const v1, 0x7f0d00de

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, LP6/H;->a:LP6/A;

    .line 22
    .line 23
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, LP6/H;->a:LP6/A;

    .line 28
    .line 29
    invoke-virtual {v1}, LP6/A;->show()V

    .line 30
    .line 31
    .line 32
    const v1, 0x7f0a01b3

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Landroid/widget/TextView;

    .line 40
    .line 41
    const v2, 0x7f0a0138

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    check-cast v2, Landroid/widget/TextView;

    .line 49
    .line 50
    const v3, 0x7f0a02b3

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Landroid/widget/EditText;

    .line 58
    .line 59
    const v4, 0x7f0a0178

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v4

    .line 66
    check-cast v4, Landroid/widget/CheckBox;

    .line 67
    .line 68
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    const v6, 0x7f0804c4

    .line 73
    .line 74
    .line 75
    invoke-virtual {v5, v4, v6}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 76
    .line 77
    .line 78
    const v4, 0x7f0a06e7

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const/16 v4, 0x8

    .line 86
    .line 87
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3}, Landroid/view/View;->requestFocus()Z

    .line 91
    .line 92
    .line 93
    new-instance v0, LP6/F;

    .line 94
    .line 95
    invoke-direct {v0, p0, v3}, LP6/F;-><init>(LP6/H;Landroid/widget/EditText;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 99
    .line 100
    .line 101
    new-instance v0, LP6/G;

    .line 102
    .line 103
    invoke-direct {v0, p0}, LP6/G;-><init>(LP6/H;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 107
    .line 108
    .line 109
    return-void
.end method

.method public final synthetic d(Landroid/widget/EditText;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-lez p2, :cond_0

    .line 14
    .line 15
    iget-object p2, p0, LP6/H;->a:LP6/A;

    .line 16
    .line 17
    invoke-virtual {p2}, LP6/A;->dismiss()V

    .line 18
    .line 19
    .line 20
    iget-object p2, p0, LP6/H;->c:LP6/H$a;

    .line 21
    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    invoke-interface {p2, p1}, LP6/H$a;->a(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, LP6/H;->b:Landroid/content/Context;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-object p2, p0, LP6/H;->b:Landroid/content/Context;

    .line 35
    .line 36
    invoke-virtual {p2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const v0, 0x7f130270

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
    return-void
.end method

.method public final synthetic e(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/H;->a:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/H;->c()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
