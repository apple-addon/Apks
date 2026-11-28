.class public LP6/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/b$d;,
        LP6/b$c;
    }
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/widget/ImageView;

.field public c:I

.field public d:I

.field public e:Landroid/os/Handler;

.field public f:Landroid/widget/TextView;

.field public g:LP6/b$d;

.field public h:Z

.field public i:Landroid/widget/LinearLayout;

.field public j:LP6/b$c;

.field public k:J

.field public l:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    iput v0, p0, LP6/b;->c:I

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, LP6/b;->d:I

    .line 9
    .line 10
    new-instance v1, Landroid/os/Handler;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, LP6/b;->e:Landroid/os/Handler;

    .line 16
    .line 17
    iput-boolean v0, p0, LP6/b;->h:Z

    .line 18
    .line 19
    const v0, 0x7f0d007a

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {p1, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iput-object v0, p0, LP6/b;->a:Landroid/view/View;

    .line 28
    .line 29
    iput-object p1, p0, LP6/b;->l:Landroid/content/Context;

    .line 30
    .line 31
    invoke-virtual {p0, v0}, LP6/b;->k(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public static synthetic a(LP6/b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/b;->l:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LP6/b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, LP6/b;->k:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static synthetic c(LP6/b;)LP6/b$c;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/b;->j:LP6/b$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(LP6/b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LP6/b;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic e(LP6/b;)I
    .locals 0

    .line 1
    iget p0, p0, LP6/b;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic f(LP6/b;)I
    .locals 2

    .line 1
    iget v0, p0, LP6/b;->d:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, -0x1

    .line 4
    .line 5
    iput v1, p0, LP6/b;->d:I

    .line 6
    .line 7
    return v0
.end method

.method public static synthetic g(LP6/b;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/b;->f:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(LP6/b;)LP6/b$d;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/b;->g:LP6/b$d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic i(LP6/b;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/b;->e:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public j()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/b;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a0071

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageView;

    .line 9
    .line 10
    iput-object v0, p0, LP6/b;->b:Landroid/widget/ImageView;

    .line 11
    .line 12
    const v0, 0x7f0a0069

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, LP6/b;->f:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a0068

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    iput-object p1, p0, LP6/b;->i:Landroid/widget/LinearLayout;

    .line 33
    .line 34
    iget-object p1, p0, LP6/b;->f:Landroid/widget/TextView;

    .line 35
    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    iget v1, p0, LP6/b;->c:I

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ""

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, LP6/b;->l()V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, LP6/b;->b:Landroid/widget/ImageView;

    .line 62
    .line 63
    new-instance v0, LP6/b$a;

    .line 64
    .line 65
    invoke-direct {v0, p0}, LP6/b$a;-><init>(LP6/b;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, LP6/b;->i:Landroid/widget/LinearLayout;

    .line 72
    .line 73
    new-instance v0, LP6/b$b;

    .line 74
    .line 75
    invoke-direct {v0, p0}, LP6/b$b;-><init>(LP6/b;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method

.method public final l()V
    .locals 4

    .line 1
    new-instance v0, Lcom/auraudio/music/tools/SystemBarTintManager;

    .line 2
    .line 3
    iget-object v1, p0, LP6/b;->l:Landroid/content/Context;

    .line 4
    .line 5
    check-cast v1, Landroid/app/Activity;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/SystemBarTintManager;-><init>(Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager;->getConfig()Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SystemBarTintManager$SystemBarConfig;->getStatusBarHeight()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, LP6/b;->i:Landroid/widget/LinearLayout;

    .line 19
    .line 20
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/widget/RelativeLayout$LayoutParams;

    .line 25
    .line 26
    iget-object v2, p0, LP6/b;->l:Landroid/content/Context;

    .line 27
    .line 28
    const/high16 v3, 0x41400000    # 12.0f

    .line 29
    .line 30
    invoke-static {v2, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    add-int/2addr v2, v0

    .line 35
    iget-object v0, p0, LP6/b;->l:Landroid/content/Context;

    .line 36
    .line 37
    invoke-static {v0, v3}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v3, 0x0

    .line 42
    invoke-virtual {v1, v3, v2, v0, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, LP6/b;->i:Landroid/widget/LinearLayout;

    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public m()V
    .locals 4

    .line 1
    new-instance v0, LP6/b$d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LP6/b$d;-><init>(LP6/b;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, LP6/b;->g:LP6/b$d;

    .line 7
    .line 8
    iget v0, p0, LP6/b;->c:I

    .line 9
    .line 10
    iput v0, p0, LP6/b;->d:I

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, LP6/b;->h:Z

    .line 14
    .line 15
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 16
    .line 17
    .line 18
    move-result-wide v0

    .line 19
    iput-wide v0, p0, LP6/b;->k:J

    .line 20
    .line 21
    iget-object v0, p0, LP6/b;->e:Landroid/os/Handler;

    .line 22
    .line 23
    iget-object v1, p0, LP6/b;->g:LP6/b$d;

    .line 24
    .line 25
    const-wide/16 v2, 0x3e8

    .line 26
    .line 27
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public n(LP6/b$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/b;->j:LP6/b$c;

    .line 2
    .line 3
    return-void
.end method

.method public o()V
    .locals 0

    .line 1
    return-void
.end method

.method public p()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LP6/b;->h:Z

    .line 3
    .line 4
    return-void
.end method
