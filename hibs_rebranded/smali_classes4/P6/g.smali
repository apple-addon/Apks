.class public LP6/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/g$a;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:LP6/A;

.field public c:Landroid/view/View;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/ListView;

.field public g:LP6/g$a;

.field public h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

.field public i:Ljava/lang/String;

.field public j:Lcom/auraudio/music/smartplayer/medialist/MediaList;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP6/g;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, LP6/g;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 7
    .line 8
    invoke-virtual {p0}, LP6/g;->f()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LP6/g;->e()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static synthetic a(LP6/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/g;->h()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/g;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/g;->i()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/g;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/g;->g(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LP6/g;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/medialist/MediaList;->size()I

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
    iget-object v1, p0, LP6/g;->a:Landroid/content/Context;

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
    iget-object v3, p0, LP6/g;->a:Landroid/content/Context;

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
    iget-object v1, p0, LP6/g;->a:Landroid/content/Context;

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

.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/g;->e:Landroid/widget/TextView;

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
    iget-object v0, p0, LP6/g;->e:Landroid/widget/TextView;

    .line 10
    .line 11
    new-instance v1, LP6/f;

    .line 12
    .line 13
    invoke-direct {v1, p0}, LP6/f;-><init>(LP6/g;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LP6/g;->c:Landroid/view/View;

    .line 20
    .line 21
    const v1, 0x7f0a0258

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/widget/ListView;

    .line 29
    .line 30
    iput-object v0, p0, LP6/g;->f:Landroid/widget/ListView;

    .line 31
    .line 32
    new-instance v0, LP6/g$a;

    .line 33
    .line 34
    iget-object v1, p0, LP6/g;->a:Landroid/content/Context;

    .line 35
    .line 36
    invoke-direct {v0, p0, v1}, LP6/g$a;-><init>(LP6/g;Landroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    iput-object v0, p0, LP6/g;->g:LP6/g$a;

    .line 40
    .line 41
    iget-object v1, p0, LP6/g;->f:Landroid/widget/ListView;

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LP6/g;->f:Landroid/widget/ListView;

    .line 47
    .line 48
    invoke-virtual {v0, p0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 49
    .line 50
    .line 51
    return-void
.end method

.method public final f()V
    .locals 4

    .line 1
    new-instance v0, LP6/A;

    .line 2
    .line 3
    iget-object v1, p0, LP6/g;->a:Landroid/content/Context;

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
    iput-object v0, p0, LP6/g;->b:LP6/A;

    .line 14
    .line 15
    new-instance v1, LP6/d;

    .line 16
    .line 17
    invoke-direct {v1, p0}, LP6/d;-><init>(LP6/g;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, LP6/A;->setOnDialogShowListener(LP6/A$f;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/g;->b:LP6/A;

    .line 24
    .line 25
    new-instance v1, LP6/e;

    .line 26
    .line 27
    invoke-direct {v1, p0}, LP6/e;-><init>(LP6/g;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0, v1}, LP6/A;->P(LP6/A$g;)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, LP6/g;->b:LP6/A;

    .line 34
    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-virtual {v0, v1}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, LP6/g;->b:LP6/A;

    .line 40
    .line 41
    const v1, 0x7f0d00e5

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, LP6/A;->o(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LP6/g;->b:LP6/A;

    .line 48
    .line 49
    invoke-virtual {v0}, LP6/A;->s()Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, LP6/g;->c:Landroid/view/View;

    .line 54
    .line 55
    iget-object v0, p0, LP6/g;->b:LP6/A;

    .line 56
    .line 57
    iget-object v1, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 58
    .line 59
    iput-object v1, p0, LP6/g;->d:Landroid/widget/TextView;

    .line 60
    .line 61
    iget-object v0, v0, LP6/A;->c:Landroid/widget/TextView;

    .line 62
    .line 63
    iput-object v0, p0, LP6/g;->e:Landroid/widget/TextView;

    .line 64
    .line 65
    return-void
.end method

.method public final synthetic g(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP6/g;->b:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic h()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/g;->k()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic i()V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/g;->j()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final j()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/g;->g:LP6/g$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->removePlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final k()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/g;->g:LP6/g$a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CommonBaseAdapter;->addPlayStateListener()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public l(Ljava/lang/String;Lcom/auraudio/music/smartplayer/medialist/MediaList;)V
    .locals 1

    .line 1
    iput-object p1, p0, LP6/g;->i:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v0, p0, LP6/g;->d:Landroid/widget/TextView;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    iput-object p2, p0, LP6/g;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 9
    .line 10
    iget-object p1, p0, LP6/g;->g:LP6/g$a;

    .line 11
    .line 12
    invoke-virtual {p1, p2}, LP6/g$a;->setDatas(Lcom/auraudio/music/smartplayer/medialist/MediaList;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public m()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/g;->b:LP6/A;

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
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LP6/g;->c:Landroid/view/View;

    .line 12
    .line 13
    const v1, 0x7f0a01d3

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {p0, v0}, LP6/g;->d(Landroid/view/View;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, LP6/g;->b:LP6/A;

    .line 24
    .line 25
    invoke-virtual {v0}, LP6/A;->show()V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LP6/g;->h:Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p2, p0, LP6/g;->j:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 6
    .line 7
    invoke-virtual {p1, p2, p3}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaExplorer;->playTrack(Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method
