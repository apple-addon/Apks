.class public final Landroidx/appcompat/widget/b$a;
.super Landroid/widget/BaseAdapter;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/widget/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:Landroidx/appcompat/widget/b;


# direct methods
.method public constructor <init>(Landroidx/appcompat/widget/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/widget/b$a;->a:Landroidx/appcompat/widget/b;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getCount()I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/b$a;->a:Landroidx/appcompat/widget/b;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/appcompat/widget/b;->b:Landroidx/appcompat/widget/LinearLayoutCompat;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final getItem(I)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/appcompat/widget/b$a;->a:Landroidx/appcompat/widget/b;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/appcompat/widget/b;->b:Landroidx/appcompat/widget/LinearLayoutCompat;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/appcompat/widget/b$b;

    .line 10
    .line 11
    iget-object p0, p0, Landroidx/appcompat/widget/b$b;->a:Lk/a$c;

    .line 12
    .line 13
    return-object p0
.end method

.method public final getItemId(I)J
    .locals 0

    .line 1
    int-to-long p0, p1

    .line 2
    return-wide p0
.end method

.method public final getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 0

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/b$a;->getItem(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lk/a$c;

    .line 8
    .line 9
    iget-object p0, p0, Landroidx/appcompat/widget/b$a;->a:Landroidx/appcompat/widget/b;

    .line 10
    .line 11
    new-instance p2, Landroidx/appcompat/widget/b$b;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    invoke-direct {p2, p0, p3, p1}, Landroidx/appcompat/widget/b$b;-><init>(Landroidx/appcompat/widget/b;Landroid/content/Context;Lk/a$c;)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p2, p1}, Landroid/view/View;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 22
    .line 23
    .line 24
    new-instance p1, Landroid/widget/AbsListView$LayoutParams;

    .line 25
    .line 26
    const/4 p3, -0x1

    .line 27
    iget p0, p0, Landroidx/appcompat/widget/b;->g:I

    .line 28
    .line 29
    invoke-direct {p1, p3, p0}, Landroid/widget/AbsListView$LayoutParams;-><init>(II)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 33
    .line 34
    .line 35
    return-object p2

    .line 36
    :cond_0
    move-object p3, p2

    .line 37
    check-cast p3, Landroidx/appcompat/widget/b$b;

    .line 38
    .line 39
    invoke-virtual {p0, p1}, Landroidx/appcompat/widget/b$a;->getItem(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Lk/a$c;

    .line 44
    .line 45
    iput-object p0, p3, Landroidx/appcompat/widget/b$b;->a:Lk/a$c;

    .line 46
    .line 47
    invoke-virtual {p3}, Landroidx/appcompat/widget/b$b;->a()V

    .line 48
    .line 49
    .line 50
    return-object p2
.end method
