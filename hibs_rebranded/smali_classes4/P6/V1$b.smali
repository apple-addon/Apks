.class public LP6/V1$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LE5/r$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/V1;->n(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/V1;


# direct methods
.method public constructor <init>(LP6/V1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/V1$b;->a:LP6/V1;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V1$b;->a:LP6/V1;

    .line 2
    .line 3
    iget-object v0, v0, LP6/V1;->h:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public b(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/V1$b;->a:LP6/V1;

    .line 2
    .line 3
    invoke-static {v0}, LP6/V1;->e(LP6/V1;)Lcom/kyleduo/switchbutton/SwitchButton;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lcom/kyleduo/switchbutton/SwitchButton;->setCheckedNoEvent(Z)V

    .line 8
    .line 9
    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, LP6/V1$b;->a:LP6/V1;

    .line 13
    .line 14
    iget-object p1, p1, LP6/V1;->h:Landroid/widget/TextView;

    .line 15
    .line 16
    const-string v0, ""

    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
