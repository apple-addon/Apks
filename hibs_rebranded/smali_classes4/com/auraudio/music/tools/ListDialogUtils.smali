.class public Lcom/auraudio/music/tools/ListDialogUtils;
.super Ljava/lang/Object;
.source "SourceFile"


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

.method public static showDialog(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Landroid/widget/AdapterView$OnItemClickListener;)LP6/A;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/widget/AdapterView$OnItemClickListener;",
            ")",
            "LP6/A;"
        }
    .end annotation

    .line 15
    new-instance v0, LP6/A;

    const v1, 0x7f140154

    const/4 v2, 0x1

    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 16
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    const/4 v1, 0x6

    .line 17
    invoke-virtual {v0, v1}, LP6/A;->O(I)V

    const v1, 0x7f0d00e4

    .line 18
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 19
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    move-result-object v1

    const v2, 0x7f0a0258

    .line 20
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ListView;

    .line 21
    iget-object v2, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 22
    iget-object v3, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 23
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 24
    new-instance p1, Lcom/auraudio/music/tools/ListDialogUtils$1;

    invoke-direct {p1, v0}, Lcom/auraudio/music/tools/ListDialogUtils$1;-><init>(LP6/A;)V

    invoke-virtual {v2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 25
    new-instance p1, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 26
    invoke-virtual {v1, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 27
    invoke-virtual {v1, p3}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 28
    invoke-virtual {v0}, LP6/A;->show()V

    return-object v0
.end method

.method public static showDialog(Landroid/content/Context;Ljava/lang/String;Ljava/util/List;Landroid/widget/AdapterView$OnItemClickListener;Landroid/view/View$OnClickListener;)LP6/A;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/widget/AdapterView$OnItemClickListener;",
            "Landroid/view/View$OnClickListener;",
            ")",
            "LP6/A;"
        }
    .end annotation

    .line 1
    new-instance v0, LP6/A;

    const v1, 0x7f140154

    const/4 v2, 0x1

    invoke-direct {v0, p0, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    .line 2
    invoke-virtual {v0, v2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    const/4 v1, 0x6

    .line 3
    invoke-virtual {v0, v1}, LP6/A;->O(I)V

    const v1, 0x7f0d00e4

    .line 4
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 5
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    move-result-object v1

    const v2, 0x7f0a0258

    .line 6
    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/ListView;

    .line 7
    iget-object v2, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 8
    iget-object v3, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 9
    invoke-virtual {v3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    invoke-virtual {v2, p4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    new-instance p1, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    invoke-direct {p1, p0, p2}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;)V

    .line 12
    invoke-virtual {v1, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 13
    invoke-virtual {v1, p3}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 14
    invoke-virtual {v0}, LP6/A;->show()V

    return-object v0
.end method

.method public static showDialog(ZLandroid/content/Context;Ljava/lang/String;Ljava/util/List;Landroid/widget/AdapterView$OnItemClickListener;ZZ)LP6/A;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/widget/AdapterView$OnItemClickListener;",
            "ZZ)",
            "LP6/A;"
        }
    .end annotation

    .line 29
    new-instance v0, LP6/A;

    const v1, 0x7f140154

    const/16 v2, 0x64

    invoke-direct {v0, p1, v1, v2}, LP6/A;-><init>(Landroid/content/Context;II)V

    const/4 v1, 0x1

    .line 30
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    const/4 v1, 0x3

    .line 31
    invoke-virtual {v0, v1}, LP6/A;->O(I)V

    const v2, 0x7f0d00e4

    .line 32
    invoke-virtual {v0, v2}, LP6/A;->o(I)V

    .line 33
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    move-result-object v2

    const v3, 0x7f0a0258

    .line 34
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ListView;

    .line 35
    iget-object v3, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 36
    iget-object v4, v0, LP6/A;->f:Landroid/widget/TextView;

    if-eqz p0, :cond_0

    .line 37
    invoke-virtual {v0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    move-result-object p0

    .line 38
    invoke-virtual {p0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v5

    const/16 v6, 0x11

    .line 39
    invoke-virtual {p0, v6}, Landroid/view/Window;->setGravity(I)V

    .line 40
    invoke-virtual {p0}, Landroid/view/Window;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v6

    .line 41
    invoke-interface {v6}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v6

    .line 42
    invoke-virtual {v6}, Landroid/view/Display;->getHeight()I

    move-result v6

    div-int/2addr v6, v1

    mul-int/lit8 v6, v6, 0x2

    iput v6, v5, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 43
    invoke-virtual {p0, v5}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 44
    :cond_0
    invoke-virtual {v4, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    new-instance p0, Lcom/auraudio/music/tools/ListDialogUtils$2;

    invoke-direct {p0, v0}, Lcom/auraudio/music/tools/ListDialogUtils$2;-><init>(LP6/A;)V

    invoke-virtual {v3, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    new-instance p0, Lcom/auraudio/music/ui/adapters/DialogAdapter;

    const/4 p2, 0x0

    invoke-direct {p0, p1, p3, p2, p6}, Lcom/auraudio/music/ui/adapters/DialogAdapter;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    .line 47
    invoke-virtual {v2, p0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 48
    new-instance p0, Lcom/auraudio/music/tools/ListDialogUtils$3;

    invoke-direct {p0, p4, p5, v0}, Lcom/auraudio/music/tools/ListDialogUtils$3;-><init>(Landroid/widget/AdapterView$OnItemClickListener;ZLP6/A;)V

    invoke-virtual {v2, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 49
    invoke-virtual {v0}, LP6/A;->show()V

    return-object v0
.end method
