.class public La6/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/content/Context;

.field public b:La6/b;

.field public c:I

.field public d:I

.field public e:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x2

    .line 5
    iput v0, p0, La6/a;->c:I

    .line 6
    .line 7
    iput v0, p0, La6/a;->d:I

    .line 8
    .line 9
    iput-object p1, p0, La6/a;->a:Landroid/content/Context;

    .line 10
    .line 11
    iput-object p2, p0, La6/a;->e:Landroid/view/View;

    .line 12
    .line 13
    invoke-virtual {p0}, La6/a;->c()V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    invoke-virtual {v0}, La6/b;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b()La6/b;
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, La6/b;

    .line 6
    .line 7
    iget-object v1, p0, La6/a;->a:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {v0, v1}, La6/b;-><init>(Landroid/content/Context;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, La6/a;->b:La6/b;

    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 15
    .line 16
    iget v1, p0, La6/a;->d:I

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 22
    .line 23
    iget v1, p0, La6/a;->c:I

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 29
    .line 30
    iget-object v1, p0, La6/a;->e:Landroid/view/View;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, La6/b;->setContentView(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public d()La6/a;
    .locals 2

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public e(Landroid/graphics/drawable/Drawable;)La6/a;
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, La6/b;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public f(Z)La6/a;
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public g()La6/a;
    .locals 2

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    const/4 v1, -0x2

    .line 4
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 8
    .line 9
    const/4 v1, -0x1

    .line 10
    invoke-virtual {v0, v1}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method

.method public h(Z)La6/a;
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, La6/b;->setOutsideTouchable(Z)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public i(I)La6/a;
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public j(Landroid/view/View;)La6/a;
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, La6/b;->showAsDropDown(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public k(Landroid/view/View;II)La6/a;
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, La6/b;->showAsDropDown(Landroid/view/View;II)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public l(Landroid/view/View;III)La6/a;
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, La6/b;->showAsDropDown(Landroid/view/View;III)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public m(Landroid/view/View;III)La6/a;
    .locals 1

    .line 1
    iget-object v0, p0, La6/a;->b:La6/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, La6/b;->showAtLocation(Landroid/view/View;III)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method
