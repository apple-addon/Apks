.class public LT4/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/widget/PopupWindow;

.field public b:Landroid/view/View;

.field public c:Landroid/app/Activity;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Landroid/view/View;I)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LT4/a;->b:Landroid/view/View;

    .line 5
    .line 6
    iput-object p1, p0, LT4/a;->c:Landroid/app/Activity;

    .line 7
    .line 8
    new-instance v0, Landroid/widget/PopupWindow;

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    const/4 v2, -0x2

    .line 12
    invoke-direct {v0, p2, v1, v2}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;II)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, LT4/a;->a:Landroid/widget/PopupWindow;

    .line 16
    .line 17
    const/4 p2, 0x1

    .line 18
    invoke-virtual {v0, p2}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, LT4/a;->a:Landroid/widget/PopupWindow;

    .line 22
    .line 23
    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    .line 24
    .line 25
    const/high16 v1, -0x50000000

    .line 26
    .line 27
    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p2, v0}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 31
    .line 32
    .line 33
    iget-object p2, p0, LT4/a;->a:Landroid/widget/PopupWindow;

    .line 34
    .line 35
    invoke-virtual {p2, p3}, Landroid/widget/PopupWindow;->setAnimationStyle(I)V

    .line 36
    .line 37
    .line 38
    iget-object p2, p0, LT4/a;->a:Landroid/widget/PopupWindow;

    .line 39
    .line 40
    new-instance p3, LT4/a$a;

    .line 41
    .line 42
    invoke-direct {p3, p0, p1}, LT4/a$a;-><init>(LT4/a;Landroid/app/Activity;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p2, p3}, Landroid/widget/PopupWindow;->setOnDismissListener(Landroid/widget/PopupWindow$OnDismissListener;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 1
    iget-object v0, p0, LT4/a;->a:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0, v0}, LT4/a;->c(III)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public c(III)V
    .locals 2

    .line 1
    iget-object v0, p0, LT4/a;->a:Landroid/widget/PopupWindow;

    .line 2
    .line 3
    iget-object v1, p0, LT4/a;->b:Landroid/view/View;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1, p2, p3}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LT4/a;->c:Landroid/app/Activity;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const/high16 p2, 0x3f000000    # 0.5f

    .line 19
    .line 20
    iput p2, p1, Landroid/view/WindowManager$LayoutParams;->alpha:F

    .line 21
    .line 22
    iget-object p2, p0, LT4/a;->c:Landroid/app/Activity;

    .line 23
    .line 24
    invoke-virtual {p2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    invoke-virtual {p2, p1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
