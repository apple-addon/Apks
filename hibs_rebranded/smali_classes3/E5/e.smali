.class public LE5/e;
.super Li4/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Li4/b<",
        "Lcom/auraudio/music/tools/DspPluginItemInfo;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Li4/b;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic t(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LE5/e;->v(LP6/A;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u(LE5/e;Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LE5/e;->x(Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic v(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public e()I
    .locals 1

    .line 1
    const v0, 0x7f0d0128

    .line 2
    .line 3
    .line 4
    return v0
.end method

.method public bridge synthetic m(Li4/a;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    check-cast p2, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LE5/e;->w(Li4/a;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public w(Li4/a;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 4
    .param p1    # Li4/a;
        .annotation build Lf/O;
        .end annotation
    .end param
    .param p2    # Lcom/auraudio/music/tools/DspPluginItemInfo;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    const v0, 0x7f0a02a4

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, v0}, Li4/h;->j(Landroidx/recyclerview/widget/RecyclerView$E;I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    const v1, 0x7f0a02a7

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1, v1}, Li4/h;->j(Landroidx/recyclerview/widget/RecyclerView$E;I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/TextView;

    .line 18
    .line 19
    const v2, 0x7f0a02a3

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, v2}, Li4/h;->j(Landroidx/recyclerview/widget/RecyclerView$E;I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/TextView;

    .line 27
    .line 28
    const v3, 0x7f0a06ca

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1, v3}, Li4/h;->j(Landroidx/recyclerview/widget/RecyclerView$E;I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroid/widget/ImageView;

    .line 36
    .line 37
    invoke-virtual {p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getVersionNumber()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 49
    .line 50
    .line 51
    const v0, 0x7f0a07b9

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0, p2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    new-instance v0, LE5/e$a;

    .line 58
    .line 59
    invoke-direct {v0, p0}, LE5/e$a;-><init>(LE5/e;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getAppContext()Landroid/content/Context;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/DspManagerUtils;->checkIsHaveNewVersion(Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)Z

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_0

    .line 74
    .line 75
    const/4 p1, 0x0

    .line 76
    invoke-virtual {v2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_0
    const/16 p1, 0x8

    .line 81
    .line 82
    invoke-virtual {v2, p1}, Landroid/view/View;->setVisibility(I)V

    .line 83
    .line 84
    .line 85
    :goto_0
    return-void
.end method

.method public final x(Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 3

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    const v1, 0x7f140154

    .line 4
    .line 5
    .line 6
    const/16 v2, 0x5d

    .line 7
    .line 8
    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-virtual {v0, p1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 16
    .line 17
    invoke-virtual {p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getShowName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    const v1, 0x7f0d02d3

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const v2, 0x7f0a0881

    .line 35
    .line 36
    .line 37
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Landroid/widget/TextView;

    .line 42
    .line 43
    invoke-virtual {p2}, Lcom/auraudio/music/tools/DspPluginItemInfo;->getDescribes()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    const/high16 p2, 0x41700000    # 15.0f

    .line 51
    .line 52
    invoke-virtual {v1, p2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    const v2, 0x7f0603e2

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v1, v2}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v1, p1}, Landroid/view/View;->setScrollbarFadingEnabled(Z)V

    .line 66
    .line 67
    .line 68
    invoke-static {}, Landroid/text/method/ScrollingMovementMethod;->getInstance()Landroid/text/method/MovementMethod;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setMovementMethod(Landroid/text/method/MovementMethod;)V

    .line 73
    .line 74
    .line 75
    iget-object p1, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 76
    .line 77
    new-instance p2, LE5/d;

    .line 78
    .line 79
    invoke-direct {p2, v0}, LE5/d;-><init>(LP6/A;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v0}, LP6/A;->show()V

    .line 86
    .line 87
    .line 88
    return-void
.end method
