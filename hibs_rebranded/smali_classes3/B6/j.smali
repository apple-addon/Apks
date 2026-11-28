.class public LB6/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LC6/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lx6/a;LC6/b;)V
    .locals 2

    .line 1
    iget-object v0, p2, Lx6/a;->d:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "drawable"

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget p2, p2, Lx6/a;->b:I

    .line 12
    .line 13
    invoke-interface {p3, p2}, LC6/b;->b(I)Landroid/graphics/drawable/Drawable;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    check-cast p1, Lcom/kyleduo/switchbutton/SwitchButton;

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Lcom/kyleduo/switchbutton/SwitchButton;->setBackDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
