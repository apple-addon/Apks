.class public LP6/l0$t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/l0;->G(IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/widget/EditText;

.field public final synthetic b:Z

.field public final synthetic c:I

.field public final synthetic d:LP6/l0;


# direct methods
.method public constructor <init>(LP6/l0;Landroid/widget/EditText;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/l0$t;->d:LP6/l0;

    .line 2
    .line 3
    iput-object p2, p0, LP6/l0$t;->a:Landroid/widget/EditText;

    .line 4
    .line 5
    iput-boolean p3, p0, LP6/l0$t;->b:Z

    .line 6
    .line 7
    iput p4, p0, LP6/l0$t;->c:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, LP6/l0$t;->a:Landroid/widget/EditText;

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
    iget-boolean v0, p0, LP6/l0$t;->b:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, LP6/l0$t;->d:LP6/l0;

    .line 22
    .line 23
    invoke-static {v0, p1}, LP6/l0;->s(LP6/l0;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, LP6/l0$t;->d:LP6/l0;

    .line 27
    .line 28
    invoke-static {p1}, LP6/l0;->p(LP6/l0;)LP6/A;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    iget-object v0, p0, LP6/l0$t;->d:LP6/l0;

    .line 37
    .line 38
    iget v1, p0, LP6/l0$t;->c:I

    .line 39
    .line 40
    invoke-static {v0, v1, p1}, LP6/l0;->o(LP6/l0;ILjava/lang/String;)V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iget-object p1, p0, LP6/l0$t;->d:LP6/l0;

    .line 45
    .line 46
    invoke-static {p1}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iget-object v0, p0, LP6/l0$t;->d:LP6/l0;

    .line 55
    .line 56
    invoke-static {v0}, LP6/l0;->g(LP6/l0;)Landroid/content/Context;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    const v1, 0x7f130270

    .line 65
    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    :goto_0
    return-void
.end method
