.class public LB6/g;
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
    instance-of v0, p1, Landroid/widget/ListView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    check-cast p1, Landroid/widget/ListView;

    .line 7
    .line 8
    iget-object v0, p2, Lx6/a;->d:Ljava/lang/String;

    .line 9
    .line 10
    const-string v1, "color"

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget p2, p2, Lx6/a;->b:I

    .line 19
    .line 20
    invoke-interface {p3, p2}, LC6/b;->g(I)I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    new-instance p3, Landroid/graphics/drawable/ColorDrawable;

    .line 25
    .line 26
    invoke-direct {p3, p2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p3}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const-string v0, "drawable"

    .line 34
    .line 35
    iget-object v1, p2, Lx6/a;->d:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iget p2, p2, Lx6/a;->b:I

    .line 44
    .line 45
    invoke-interface {p3, p2}, LC6/b;->b(I)Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p1, p2}, Landroid/widget/ListView;->setDivider(Landroid/graphics/drawable/Drawable;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    :goto_0
    return-void
.end method
