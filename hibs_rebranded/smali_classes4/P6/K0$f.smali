.class public LP6/K0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/text/TextWatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LP6/K0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public a:I

.field public b:Z

.field public final synthetic c:LP6/K0;


# direct methods
.method public constructor <init>(LP6/K0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/K0$f;->c:LP6/K0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput p1, p0, LP6/K0$f;->a:I

    .line 8
    .line 9
    iput-boolean p1, p0, LP6/K0$f;->b:Z

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 2

    .line 1
    iget-boolean p1, p0, LP6/K0$f;->b:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget p1, p0, LP6/K0$f;->a:I

    .line 6
    .line 7
    iget-object v0, p0, LP6/K0$f;->c:LP6/K0;

    .line 8
    .line 9
    invoke-static {v0}, LP6/K0;->s(LP6/K0;)Landroid/widget/EditText;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, LP6/K0$f;->c:LP6/K0;

    .line 14
    .line 15
    invoke-static {v1}, LP6/K0;->p(LP6/K0;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, LP6/K0$f;->c:LP6/K0;

    .line 23
    .line 24
    invoke-static {v0}, LP6/K0;->s(LP6/K0;)Landroid/widget/EditText;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setSelection(I)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget-object p2, p0, LP6/K0$f;->c:LP6/K0;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p2, p1}, LP6/K0;->q(LP6/K0;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 1

    .line 1
    iput p2, p0, LP6/K0$f;->a:I

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    iget-object p3, p0, LP6/K0$f;->c:LP6/K0;

    .line 6
    .line 7
    invoke-static {p3}, LP6/K0;->p(LP6/K0;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {p3, v0, p1, p2, p4}, LP6/K0;->r(LP6/K0;Ljava/lang/String;Ljava/lang/String;II)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    iput-boolean p1, p0, LP6/K0$f;->b:Z

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, LP6/K0$f;->b:Z

    .line 24
    .line 25
    :goto_0
    return-void
.end method
