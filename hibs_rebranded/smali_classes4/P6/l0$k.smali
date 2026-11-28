.class public LP6/l0$k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->H()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Landroid/widget/CheckBox;

.field public final synthetic c:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;Landroid/widget/EditText;Landroid/widget/CheckBox;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/l0$k;->c:LP6/l0;

    .line 2
    .line 3
    iput-object p2, p0, LP6/l0$k;->a:Landroid/widget/EditText;

    .line 4
    .line 5
    iput-object p3, p0, LP6/l0$k;->b:Landroid/widget/CheckBox;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object p1, p0, LP6/l0$k;->a:Landroid/widget/EditText;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, LP6/l0$k;->b:Landroid/widget/CheckBox;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/widget/CompoundButton;->isChecked()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v0, p0, LP6/l0$k;->c:LP6/l0;

    .line 27
    .line 28
    invoke-static {v0, p1}, LP6/l0;->f(LP6/l0;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LP6/l0$k;->c:LP6/l0;

    .line 32
    .line 33
    invoke-static {v0}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-static {v0, v2}, LP6/l0;->m(LP6/l0;Landroid/content/Context;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, LP6/l0$k;->c:LP6/l0;

    .line 41
    .line 42
    invoke-static {v0}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v0, v2, p1}, LP6/l0;->n(LP6/l0;Landroid/content/Context;Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, LP6/l0$k;->c:LP6/l0;

    .line 50
    .line 51
    invoke-static {v0, v1, p1}, LP6/l0;->o(LP6/l0;ILjava/lang/String;)V

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, LP6/l0$k;->c:LP6/l0;

    .line 55
    .line 56
    invoke-static {p1}, LP6/l0;->p(LP6/l0;)LP6/A;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    iget-object v0, p0, LP6/l0$k;->c:LP6/l0;

    .line 65
    .line 66
    invoke-static {v0, v1, p1}, LP6/l0;->o(LP6/l0;ILjava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iget-object p1, p0, LP6/l0$k;->c:LP6/l0;

    .line 71
    .line 72
    invoke-static {p1}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iget-object v0, p0, LP6/l0$k;->c:LP6/l0;

    .line 81
    .line 82
    invoke-static {v0}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    const v1, 0x7f130270

    .line 91
    .line 92
    .line 93
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    :goto_0
    return-void
.end method
