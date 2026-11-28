.class public LP6/L1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/L1$b;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:LP6/A;

.field public c:Landroid/view/View;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroidx/recyclerview/widget/RecyclerView;

.field public g:LK6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK6/a<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;"
        }
    .end annotation
.end field

.field public i:LP6/L1$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LP6/L1;->h:Ljava/util/List;

    .line 10
    .line 11
    iput-object p1, p0, LP6/L1;->a:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {p0}, LP6/L1;->i()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, LP6/L1;->h()V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public static synthetic a(LP6/L1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/L1;->m()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/L1;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/L1;->l()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/L1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/L1;->k(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(LP6/L1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/L1;->j(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(LP6/L1;)LP6/L1$b;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/L1;->i:LP6/L1$b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final f(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LP6/L1;->h:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/high16 v2, 0x42380000    # 46.0f

    .line 12
    .line 13
    const/4 v3, 0x5

    .line 14
    if-le v1, v3, :cond_0

    .line 15
    .line 16
    iget-object v1, p0, LP6/L1;->a:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    mul-int/lit8 v1, v1, 0x5

    .line 23
    .line 24
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    if-lez v1, :cond_1

    .line 28
    .line 29
    iget-object v3, p0, LP6/L1;->a:Landroid/content/Context;

    .line 30
    .line 31
    invoke-static {v3, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    mul-int v2, v2, v1

    .line 36
    .line 37
    iput v2, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v1, p0, LP6/L1;->a:Landroid/content/Context;

    .line 41
    .line 42
    const/high16 v2, 0x41a00000    # 20.0f

    .line 43
    .line 44
    invoke-static {v1, v2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    iput v1, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 49
    .line 50
    :goto_0
    invoke-virtual {p1, v0}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 51
    .line 52
    .line 53
    return-void
.end method

.method public g()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/L1;->b:LP6/A;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LP6/L1;->b:LP6/A;

    .line 12
    .line 13
    invoke-virtual {v0}, LP6/A;->dismiss()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public final h()V
    .locals 5

    .line 1
    iget-object v0, p0, LP6/L1;->e:Landroid/widget/TextView;

    .line 2
    .line 3
    const v1, 0x7f1300b1

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LP6/L1;->e:Landroid/widget/TextView;

    .line 10
    .line 11
    new-instance v1, LP6/I1;

    .line 12
    .line 13
    invoke-direct {v1, p0}, LP6/I1;-><init>(LP6/L1;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LP6/L1;->c:Landroid/view/View;

    .line 20
    .line 21
    const v1, 0x7f0a06ee

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    .line 30
    iput-object v0, p0, LP6/L1;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 31
    .line 32
    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 33
    .line 34
    iget-object v2, p0, LP6/L1;->a:Landroid/content/Context;

    .line 35
    .line 36
    const/4 v3, 0x1

    .line 37
    const/4 v4, 0x0

    .line 38
    invoke-direct {v1, v2, v3, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;IZ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 42
    .line 43
    .line 44
    new-instance v0, LP6/L1$a;

    .line 45
    .line 46
    iget-object v1, p0, LP6/L1;->a:Landroid/content/Context;

    .line 47
    .line 48
    new-instance v2, Ljava/util/ArrayList;

    .line 49
    .line 50
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 51
    .line 52
    .line 53
    const v3, 0x7f0d01ca

    .line 54
    .line 55
    .line 56
    invoke-direct {v0, p0, v1, v3, v2}, LP6/L1$a;-><init>(LP6/L1;Landroid/content/Context;ILjava/util/List;)V

    .line 57
    .line 58
    .line 59
    iput-object v0, p0, LP6/L1;->g:LK6/a;

    .line 60
    .line 61
    iget-object v1, p0, LP6/L1;->f:Landroidx/recyclerview/widget/RecyclerView;

    .line 62
    .line 63
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, LP6/L1;->c:Landroid/view/View;

    .line 67
    .line 68
    const v1, 0x7f0a04d9

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    new-instance v1, LP6/J1;

    .line 76
    .line 77
    invoke-direct {v1, p0}, LP6/J1;-><init>(LP6/L1;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    return-void
.end method

.method public final i()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LP6/L1;->a:Landroid/content/Context;

    .line 4
    .line 5
    const v2, 0x7f14016a

    .line 6
    .line 7
    .line 8
    const/16 v3, 0x5d

    .line 9
    .line 10
    invoke-direct {v0, v1, v2, v3}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 11
    .line 12
    .line 13
    iput-object v0, p0, LP6/L1;->b:LP6/A;

    .line 14
    .line 15
    new-instance v1, LP6/G1;

    .line 16
    .line 17
    invoke-direct {v1, p0}, LP6/G1;-><init>(LP6/L1;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LP6/A;->setOnDialogShowListener(LP6/A$f;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/L1;->b:LP6/A;

    .line 24
    .line 25
    new-instance v1, LP6/H1;

    .line 26
    .line 27
    invoke-direct {v1, p0}, LP6/H1;-><init>(LP6/L1;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, LP6/A;->P(LP6/A$g;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LP6/L1;->b:LP6/A;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LP6/L1;->b:LP6/A;

    .line 40
    .line 41
    const v1, 0x7f0d00f5

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LP6/L1;->b:LP6/A;

    .line 48
    .line 49
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, LP6/L1;->c:Landroid/view/View;

    .line 54
    .line 55
    iget-object v0, p0, LP6/L1;->b:LP6/A;

    .line 56
    .line 57
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 58
    .line 59
    iput-object v1, p0, LP6/L1;->d:Landroid/widget/TextView;

    .line 60
    .line 61
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 62
    .line 63
    iput-object v0, p0, LP6/L1;->e:Landroid/widget/TextView;

    .line 64
    .line 65
    return-void
.end method

.method public final synthetic j(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/L1;->b:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic k(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, LP6/L1;->i:LP6/L1$b;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const/4 v0, -0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-interface {p1, v0, v1}, LP6/L1$b;->a(ILcom/auraudio/music/soundeffect/SoundEffectConfig;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, LP6/L1;->g()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final l()V
    .locals 0

    .line 1
    return-void
.end method

.method public final m()V
    .locals 0

    .line 1
    return-void
.end method

.method public n(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/soundeffect/SoundEffectConfig;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LP6/L1;->h:Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, LP6/L1;->g:LK6/a;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LK6/b;->addData(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public o(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/L1;->d:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LP6/L1;->b:LP6/A;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/app/Dialog;->isShowing()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    iget-object p1, p0, LP6/L1;->b:LP6/A;

    .line 17
    .line 18
    invoke-virtual {p1}, LP6/A;->show()V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public setOnSaveListener(LP6/L1$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/L1;->i:LP6/L1$b;

    .line 2
    .line 3
    return-void
.end method
