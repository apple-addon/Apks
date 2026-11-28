.class public Lcom/auraudio/music/ui/widgets/CircleIndicator;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/widgets/CircleIndicator$c;
    }
.end annotation


# static fields
.field public static final p:I = 0x5


# instance fields
.field public a:Landroidx/viewpager/widget/ViewPager;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:LH7/a;

.field public j:LH7/a;

.field public k:LH7/a;

.field public l:LH7/a;

.field public m:I

.field public final n:Landroidx/viewpager/widget/ViewPager$j;

.field public o:Landroid/database/DataSetObserver;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b:I

    .line 3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c:I

    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d:I

    const v1, 0x7f010017

    .line 5
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->f:I

    const v1, 0x7f08041c

    .line 7
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    const v1, 0x7f08041d

    .line 8
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 9
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->m:I

    .line 10
    new-instance v0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;-><init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->n:Landroidx/viewpager/widget/ViewPager$j;

    .line 11
    new-instance v0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;-><init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->o:Landroid/database/DataSetObserver;

    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->r(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 13
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, -0x1

    .line 14
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b:I

    .line 15
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c:I

    .line 16
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d:I

    const v1, 0x7f010017

    .line 17
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    const/4 v1, 0x0

    .line 18
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->f:I

    const v1, 0x7f08041c

    .line 19
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    const v1, 0x7f08041d

    .line 20
    iput v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 21
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->m:I

    .line 22
    new-instance v0, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;-><init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->n:Landroidx/viewpager/widget/ViewPager$j;

    .line 23
    new-instance v0, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;

    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;-><init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V

    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->o:Landroid/database/DataSetObserver;

    .line 24
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->r(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    .line 25
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p3, -0x1

    .line 26
    iput p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b:I

    .line 27
    iput p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c:I

    .line 28
    iput p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d:I

    const v0, 0x7f010017

    .line 29
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    const/4 v0, 0x0

    .line 30
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->f:I

    const v0, 0x7f08041c

    .line 31
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    const v0, 0x7f08041d

    .line 32
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 33
    iput p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->m:I

    .line 34
    new-instance p3, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;

    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;-><init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->n:Landroidx/viewpager/widget/ViewPager$j;

    .line 35
    new-instance p3, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;

    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;-><init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->o:Landroid/database/DataSetObserver;

    .line 36
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->r(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .line 37
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p3, -0x1

    .line 38
    iput p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b:I

    .line 39
    iput p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c:I

    .line 40
    iput p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d:I

    const p4, 0x7f010017

    .line 41
    iput p4, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    const/4 p4, 0x0

    .line 42
    iput p4, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->f:I

    const p4, 0x7f08041c

    .line 43
    iput p4, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    const p4, 0x7f08041d

    .line 44
    iput p4, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 45
    iput p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->m:I

    .line 46
    new-instance p3, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;

    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator$a;-><init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->n:Landroidx/viewpager/widget/ViewPager$j;

    .line 47
    new-instance p3, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;

    invoke-direct {p3, p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator$b;-><init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V

    iput-object p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->o:Landroid/database/DataSetObserver;

    .line 48
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->r(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/widgets/CircleIndicator;)Landroidx/viewpager/widget/ViewPager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->j:LH7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/widgets/CircleIndicator;)LH7/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->i:LH7/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/widgets/CircleIndicator;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->m:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/widgets/CircleIndicator;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->m:I

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/widgets/CircleIndicator;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/widgets/CircleIndicator;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic h(Lcom/auraudio/music/ui/widgets/CircleIndicator;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->o()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getDataSetObserver()Landroid/database/DataSetObserver;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->o:Landroid/database/DataSetObserver;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(ILH7/a;)V
    .locals 2
    .param p1    # I
        .annotation build Lf/v;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p2}, LH7/a;->g()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p2}, LH7/a;->c()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, LH7/a;->cancel()V

    .line 11
    .line 12
    .line 13
    :cond_0
    new-instance v0, Landroid/view/View;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-direct {v0, v1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 23
    .line 24
    .line 25
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c:I

    .line 26
    .line 27
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d:I

    .line 28
    .line 29
    invoke-virtual {p0, v0, p1, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;II)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 37
    .line 38
    iget v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b:I

    .line 39
    .line 40
    iput v1, p1, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 41
    .line 42
    iput v1, p1, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 43
    .line 44
    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_1

    .line 52
    .line 53
    const/4 p1, 0x0

    .line 54
    invoke-virtual {v0, p1}, Landroid/view/View;->setFocusable(Z)V

    .line 55
    .line 56
    .line 57
    :cond_1
    invoke-virtual {p2, v0}, LH7/a;->n(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p2}, LH7/a;->r()V

    .line 61
    .line 62
    .line 63
    return-void
.end method

.method public final j(Landroid/content/Context;)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c:I

    .line 2
    .line 3
    const/high16 v1, 0x40a00000    # 5.0f

    .line 4
    .line 5
    if-gez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->p(F)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :cond_0
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c:I

    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d:I

    .line 14
    .line 15
    if-gez v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->p(F)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    :cond_1
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d:I

    .line 22
    .line 23
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b:I

    .line 24
    .line 25
    if-gez v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->p(F)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    :cond_2
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b:I

    .line 32
    .line 33
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    .line 34
    .line 35
    if-nez v0, :cond_3

    .line 36
    .line 37
    const v0, 0x7f010017

    .line 38
    .line 39
    .line 40
    :cond_3
    iput v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    .line 41
    .line 42
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->n(Landroid/content/Context;)LH7/a;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->i:LH7/a;

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->n(Landroid/content/Context;)LH7/a;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->k:LH7/a;

    .line 53
    .line 54
    const-wide/16 v1, 0x0

    .line 55
    .line 56
    invoke-virtual {v0, v1, v2}, LH7/a;->k(J)LH7/a;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->m(Landroid/content/Context;)LH7/a;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    iput-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->j:LH7/a;

    .line 64
    .line 65
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->m(Landroid/content/Context;)LH7/a;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->l:LH7/a;

    .line 70
    .line 71
    invoke-virtual {p1, v1, v2}, LH7/a;->k(J)LH7/a;

    .line 72
    .line 73
    .line 74
    iget p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    .line 75
    .line 76
    if-nez p1, :cond_4

    .line 77
    .line 78
    const p1, 0x7f08041d

    .line 79
    .line 80
    .line 81
    :cond_4
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    .line 82
    .line 83
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 84
    .line 85
    if-nez v0, :cond_5

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_5
    move p1, v0

    .line 89
    :goto_0
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 90
    .line 91
    return-void
.end method

.method public k(III)V
    .locals 8

    .line 1
    const v6, 0x7f08041d

    .line 2
    .line 3
    .line 4
    const v7, 0x7f08041d

    .line 5
    .line 6
    .line 7
    const v4, 0x7f010017

    .line 8
    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    move-object v0, p0

    .line 12
    move v1, p1

    .line 13
    move v2, p2

    .line 14
    move v3, p3

    .line 15
    invoke-virtual/range {v0 .. v7}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->l(IIIIIII)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public l(IIIIIII)V
    .locals 0
    .param p4    # I
        .annotation build Lf/b;
        .end annotation
    .end param
    .param p5    # I
        .annotation build Lf/b;
        .end annotation
    .end param
    .param p6    # I
        .annotation build Lf/v;
        .end annotation
    .end param
    .param p7    # I
        .annotation build Lf/v;
        .end annotation
    .end param

    .line 1
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c:I

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d:I

    .line 4
    .line 5
    iput p3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b:I

    .line 6
    .line 7
    iput p4, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    .line 8
    .line 9
    iput p5, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->f:I

    .line 10
    .line 11
    iput p6, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    .line 12
    .line 13
    iput p7, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->j(Landroid/content/Context;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final m(Landroid/content/Context;)LH7/a;
    .locals 2

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->f:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    .line 6
    .line 7
    invoke-static {p1, v0}, LH7/b;->c(Landroid/content/Context;I)LH7/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    new-instance v0, Lcom/auraudio/music/ui/widgets/CircleIndicator$c;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/widgets/CircleIndicator$c;-><init>(Lcom/auraudio/music/ui/widgets/CircleIndicator;Lcom/auraudio/music/ui/widgets/CircleIndicator$a;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, LH7/a;->l(Landroid/view/animation/Interpolator;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {p1, v0}, LH7/b;->c(Landroid/content/Context;I)LH7/a;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    :goto_0
    return-object p1
.end method

.method public final n(Landroid/content/Context;)LH7/a;
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    .line 2
    .line 3
    invoke-static {p1, v0}, LH7/b;->c(Landroid/content/Context;I)LH7/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final o()V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a:Landroidx/viewpager/widget/ViewPager;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0}, Lg1/a;->getCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-gtz v0, :cond_0

    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object v1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a:Landroidx/viewpager/widget/ViewPager;

    .line 18
    .line 19
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    :goto_0
    if-ge v2, v0, :cond_2

    .line 25
    .line 26
    if-ne v1, v2, :cond_1

    .line 27
    .line 28
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    .line 29
    .line 30
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->k:LH7/a;

    .line 31
    .line 32
    invoke-virtual {p0, v3, v4}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->i(ILH7/a;)V

    .line 33
    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget v3, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 37
    .line 38
    iget-object v4, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->l:LH7/a;

    .line 39
    .line 40
    invoke-virtual {p0, v3, v4}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->i(ILH7/a;)V

    .line 41
    .line 42
    .line 43
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    return-void
.end method

.method public p(F)I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 10
    .line 11
    mul-float p1, p1, v0

    .line 12
    .line 13
    const/high16 v0, 0x3f000000    # 0.5f

    .line 14
    .line 15
    add-float/2addr p1, v0

    .line 16
    float-to-int p1, p1

    .line 17
    return p1
.end method

.method public final q(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    sget-object v0, Lcom/auraudio/music/R$styleable;->CircleIndicator:[I

    .line 5
    .line 6
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const/16 p2, 0x8

    .line 11
    .line 12
    const/4 v0, -0x1

    .line 13
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    iput p2, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->c:I

    .line 18
    .line 19
    const/4 p2, 0x5

    .line 20
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    iput p2, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->d:I

    .line 25
    .line 26
    const/4 p2, 0x6

    .line 27
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    iput p2, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->b:I

    .line 32
    .line 33
    const p2, 0x7f010017

    .line 34
    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-virtual {p1, v1, p2}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    iput p2, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->e:I

    .line 42
    .line 43
    const/4 p2, 0x1

    .line 44
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->f:I

    .line 49
    .line 50
    const/4 v2, 0x2

    .line 51
    const v3, 0x7f08041c

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    .line 59
    .line 60
    const/4 v2, 0x3

    .line 61
    const v3, 0x7f08041d

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    iput v2, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->h:I

    .line 69
    .line 70
    const/4 v2, 0x7

    .line 71
    invoke-virtual {p1, v2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-ne v2, p2, :cond_1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_1
    const/4 p2, 0x0

    .line 79
    :goto_0
    invoke-virtual {p0, p2}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 80
    .line 81
    .line 82
    const/4 p2, 0x4

    .line 83
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 84
    .line 85
    .line 86
    move-result v0

    .line 87
    if-ltz v0, :cond_2

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_2
    const/16 v0, 0x11

    .line 91
    .line 92
    :goto_1
    invoke-virtual {p0, v0}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 93
    .line 94
    .line 95
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-eqz v0, :cond_3

    .line 100
    .line 101
    invoke-virtual {p0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 102
    .line 103
    .line 104
    :cond_3
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 105
    .line 106
    .line 107
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-virtual {p1}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-ne p1, p2, :cond_4

    .line 116
    .line 117
    const p1, 0x7f08041b

    .line 118
    .line 119
    .line 120
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->g:I

    .line 121
    .line 122
    :cond_4
    return-void
.end method

.method public final r(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->q(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->j(Landroid/content/Context;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->removeOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a:Landroidx/viewpager/widget/ViewPager;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 15
    .line 16
    const-string v0, "can not find Viewpager , setViewPager first"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1
.end method

.method public setViewPager(Landroidx/viewpager/widget/ViewPager;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getAdapter()Lg1/a;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, -0x1

    .line 12
    iput p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->m:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/ui/widgets/CircleIndicator;->o()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a:Landroidx/viewpager/widget/ViewPager;

    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->n:Landroidx/viewpager/widget/ViewPager$j;

    .line 20
    .line 21
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->removeOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 22
    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a:Landroidx/viewpager/widget/ViewPager;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->n:Landroidx/viewpager/widget/ViewPager$j;

    .line 27
    .line 28
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->addOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->n:Landroidx/viewpager/widget/ViewPager$j;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/ui/widgets/CircleIndicator;->a:Landroidx/viewpager/widget/ViewPager;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    invoke-interface {p1, v0}, Landroidx/viewpager/widget/ViewPager$j;->onPageSelected(I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    return-void
.end method
