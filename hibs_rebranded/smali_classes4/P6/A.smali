.class public LP6/A;
.super Landroid/app/Dialog;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LP6/A$f;,
        LP6/A$g;
    }
.end annotation


# static fields
.field public static final C:I = 0x5b

.field public static final D:Ljava/lang/String; = "CommanDialog"

.field public static final s:I = 0x63

.field public static final t:I = 0x62

.field public static final u:I = 0x61

.field public static final v:I = 0x60

.field public static final w:I = 0x5f

.field public static final x:I = 0x5e

.field public static final y:I = 0x5d

.field public static final z:I = 0x5c


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/widget/LinearLayout;

.field public c:Landroid/widget/TextView;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/TextView;

.field public g:Landroid/widget/TextView;

.field public h:Landroid/os/Handler;

.field public i:Landroid/view/View;

.field public j:I

.field public k:Z

.field public l:Landroid/view/View;

.field public m:LP6/A$g;

.field public n:LP6/A$f;

.field public o:Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;

.field public p:Landroid/content/DialogInterface$OnDismissListener;

.field public final q:Ljava/lang/Runnable;

.field public r:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/content/DialogInterface$OnDismissListener;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, LP6/A;->h:Landroid/os/Handler;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, LP6/A;->j:I

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, LP6/A;->k:Z

    .line 5
    new-instance v0, LP6/x;

    invoke-direct {v0, p0}, LP6/x;-><init>(LP6/A;)V

    iput-object v0, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 7
    iput-object p1, p0, LP6/A;->a:Landroid/content/Context;

    .line 8
    invoke-virtual {p0}, LP6/A;->v()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .line 17
    invoke-direct {p0, p1, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 18
    new-instance p2, Landroid/os/Handler;

    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    iput-object p2, p0, LP6/A;->h:Landroid/os/Handler;

    const/4 p2, -0x1

    .line 19
    iput p2, p0, LP6/A;->j:I

    const/4 p2, 0x0

    .line 20
    iput-boolean p2, p0, LP6/A;->k:Z

    .line 21
    new-instance p2, LP6/x;

    invoke-direct {p2, p0}, LP6/x;-><init>(LP6/A;)V

    iput-object p2, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 22
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 23
    iput-object p1, p0, LP6/A;->a:Landroid/content/Context;

    .line 24
    invoke-virtual {p0}, LP6/A;->v()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;II)V
    .locals 0

    .line 25
    invoke-direct {p0, p1, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 26
    new-instance p2, Landroid/os/Handler;

    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    iput-object p2, p0, LP6/A;->h:Landroid/os/Handler;

    const/4 p2, -0x1

    .line 27
    iput p2, p0, LP6/A;->j:I

    const/4 p2, 0x0

    .line 28
    iput-boolean p2, p0, LP6/A;->k:Z

    .line 29
    new-instance p2, LP6/x;

    invoke-direct {p2, p0}, LP6/x;-><init>(LP6/A;)V

    iput-object p2, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 30
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 31
    iput-object p1, p0, LP6/A;->a:Landroid/content/Context;

    const/16 p1, 0x64

    if-ne p3, p1, :cond_0

    .line 32
    invoke-virtual {p0}, LP6/A;->F()V

    goto :goto_0

    :cond_0
    const/16 p1, 0x62

    if-ne p3, p1, :cond_1

    .line 33
    invoke-virtual {p0}, LP6/A;->A()V

    goto :goto_0

    :cond_1
    const/16 p1, 0x63

    if-ne p3, p1, :cond_2

    .line 34
    invoke-virtual {p0}, LP6/A;->H()V

    goto :goto_0

    :cond_2
    const/16 p1, 0x61

    if-ne p3, p1, :cond_3

    .line 35
    invoke-virtual {p0}, LP6/A;->D()V

    goto :goto_0

    :cond_3
    const/16 p1, 0x60

    if-ne p3, p1, :cond_4

    .line 36
    invoke-virtual {p0}, LP6/A;->x()V

    goto :goto_0

    :cond_4
    const/16 p1, 0x5f

    if-ne p3, p1, :cond_5

    .line 37
    invoke-virtual {p0}, LP6/A;->C()V

    goto :goto_0

    :cond_5
    const/16 p1, 0x5e

    if-ne p3, p1, :cond_6

    .line 38
    invoke-virtual {p0}, LP6/A;->w()V

    goto :goto_0

    :cond_6
    const/16 p1, 0x5d

    if-ne p3, p1, :cond_7

    .line 39
    invoke-virtual {p0}, LP6/A;->B()V

    goto :goto_0

    :cond_7
    const/16 p1, 0x5c

    if-ne p3, p1, :cond_8

    .line 40
    invoke-virtual {p0}, LP6/A;->z()V

    goto :goto_0

    :cond_8
    const/16 p1, 0x5b

    if-ne p3, p1, :cond_9

    .line 41
    invoke-virtual {p0}, LP6/A;->y()V

    goto :goto_0

    .line 42
    :cond_9
    invoke-virtual {p0}, LP6/A;->I()V

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;IZ)V
    .locals 0

    .line 43
    invoke-direct {p0, p1, p2}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    .line 44
    new-instance p2, Landroid/os/Handler;

    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    iput-object p2, p0, LP6/A;->h:Landroid/os/Handler;

    const/4 p2, -0x1

    .line 45
    iput p2, p0, LP6/A;->j:I

    const/4 p2, 0x0

    .line 46
    iput-boolean p2, p0, LP6/A;->k:Z

    .line 47
    new-instance p2, LP6/x;

    invoke-direct {p2, p0}, LP6/x;-><init>(LP6/A;)V

    iput-object p2, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 48
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 49
    iput-object p1, p0, LP6/A;->a:Landroid/content/Context;

    if-eqz p3, :cond_0

    .line 50
    invoke-virtual {p0}, LP6/A;->G()V

    goto :goto_0

    .line 51
    :cond_0
    invoke-virtual {p0}, LP6/A;->E()V

    :goto_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 0

    .line 9
    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 10
    new-instance p2, Landroid/os/Handler;

    invoke-direct {p2}, Landroid/os/Handler;-><init>()V

    iput-object p2, p0, LP6/A;->h:Landroid/os/Handler;

    const/4 p2, -0x1

    .line 11
    iput p2, p0, LP6/A;->j:I

    const/4 p2, 0x0

    .line 12
    iput-boolean p2, p0, LP6/A;->k:Z

    .line 13
    new-instance p2, LP6/x;

    invoke-direct {p2, p0}, LP6/x;-><init>(LP6/A;)V

    iput-object p2, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 14
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    iput-object p2, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 15
    iput-object p1, p0, LP6/A;->a:Landroid/content/Context;

    .line 16
    invoke-virtual {p0}, LP6/A;->I()V

    return-void
.end method

.method public static synthetic a(LP6/A;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->K()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(LP6/A;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->L()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(LP6/A;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LP6/A;->J(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic f(LP6/A;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LP6/A;->k:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic g(LP6/A;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(LP6/A;)I
    .locals 0

    .line 1
    iget p0, p0, LP6/A;->j:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic i(LP6/A;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, LP6/A;->h:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic j(LP6/A;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->M()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(LP6/A;)V
    .locals 0

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->show()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public A()V
    .locals 2

    .line 1
    const v0, 0x7f0d00c2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a0193

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/ImageView;

    .line 37
    .line 38
    new-instance v1, LP6/A$b;

    .line 39
    .line 40
    invoke-direct {v1, p0}, LP6/A$b;-><init>(LP6/A;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public B()V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsUserLandScreenSmallLayout(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const v0, 0x7f0d00c5

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const v0, 0x7f0d00c4

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 20
    .line 21
    .line 22
    :goto_0
    const v0, 0x7f0a020a

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Landroid/widget/LinearLayout;

    .line 30
    .line 31
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 32
    .line 33
    const v0, 0x7f0a0899

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, Landroid/widget/TextView;

    .line 41
    .line 42
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 43
    .line 44
    const v0, 0x7f0a011d

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/widget/TextView;

    .line 52
    .line 53
    iput-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 54
    .line 55
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    if-eqz v0, :cond_1

    .line 60
    .line 61
    iget-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 62
    .line 63
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 64
    .line 65
    .line 66
    iget-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 67
    .line 68
    invoke-virtual {p0, v0}, LP6/A;->d(Landroid/view/ViewGroup;)V

    .line 69
    .line 70
    .line 71
    :cond_1
    return-void
.end method

.method public C()V
    .locals 2

    .line 1
    const v0, 0x7f0d00c3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a01c9

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const/16 v1, 0x8

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    const v0, 0x7f0a0899

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Landroid/widget/TextView;

    .line 38
    .line 39
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 40
    .line 41
    return-void
.end method

.method public D()V
    .locals 1

    .line 1
    const v0, 0x7f0d00c1

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    return-void
.end method

.method public E()V
    .locals 1

    .line 1
    const v0, 0x7f0d00c0

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a011d

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 39
    .line 40
    const v0, 0x7f0a0118

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/TextView;

    .line 48
    .line 49
    iput-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 50
    .line 51
    return-void
.end method

.method public F()V
    .locals 1

    .line 1
    const v0, 0x7f0d00bf

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a0139

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iget-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public G()V
    .locals 1

    .line 1
    const v0, 0x7f0d00be

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    return-void
.end method

.method public H()V
    .locals 1

    .line 1
    const v0, 0x7f0d00c1

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    return-void
.end method

.method public I()V
    .locals 1

    .line 1
    const v0, 0x7f0d00bd

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a0139

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 39
    .line 40
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_0

    .line 45
    .line 46
    iget-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
.end method

.method public final synthetic J(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LP6/A;->dismiss()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic K()V
    .locals 0

    .line 1
    invoke-static {p0}, LP6/A;->k(LP6/A;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic L()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    instance-of v1, v0, Landroid/app/Activity;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    check-cast v0, Landroid/app/Activity;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 16
    .line 17
    check-cast v0, Landroid/app/Activity;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catch_0
    move-exception v0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    return-void

    .line 29
    :cond_1
    new-instance v0, LP6/z;

    .line 30
    .line 31
    invoke-direct {v0, p0}, LP6/z;-><init>(LP6/A;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    .line 37
    goto :goto_2

    .line 38
    :goto_1
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 39
    .line 40
    .line 41
    :goto_2
    return-void
.end method

.method public final M()V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/content/DialogInterface$OnDismissListener;

    .line 18
    .line 19
    invoke-interface {v1, p0}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-static {}, LP6/I;->c()LP6/I;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p0}, LP6/I;->d(LP6/A;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public N(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LP6/A;->k:Z

    .line 2
    .line 3
    return-void
.end method

.method public O(I)V
    .locals 0

    .line 1
    iput p1, p0, LP6/A;->j:I

    .line 2
    .line 3
    return-void
.end method

.method public P(LP6/A$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/A;->m:LP6/A$g;

    .line 2
    .line 3
    return-void
.end method

.method public Q(J)V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    instance-of v1, v0, Landroid/app/Activity;

    .line 7
    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    check-cast v0, Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 19
    .line 20
    check-cast v0, Landroid/app/Activity;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :cond_1
    return-void

    .line 29
    :cond_2
    iget-object v0, p0, LP6/A;->n:LP6/A$f;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-interface {v0}, LP6/A$f;->a()V

    .line 34
    .line 35
    .line 36
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    iget-object v1, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iget-object v1, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 58
    .line 59
    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, LP6/A;->u()V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public cancel()V
    .locals 2

    .line 1
    invoke-super {p0}, Landroid/app/Dialog;->cancel()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, LP6/A;->m:LP6/A$g;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {v0}, LP6/A$g;->cancelDialog()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final d(Landroid/view/ViewGroup;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, LP6/A$c;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, LP6/A$c;-><init>(LP6/A;Landroid/view/ViewGroup;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public dismiss()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, LP6/A;->m:LP6/A$g;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-interface {v0}, LP6/A$g;->cancelDialog()V

    .line 19
    .line 20
    .line 21
    :cond_0
    :try_start_0
    invoke-super {p0}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    return-void
.end method

.method public final e(Landroid/widget/TextView;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, LP6/A$d;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, LP6/A$d;-><init>(LP6/A;Landroid/widget/TextView;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final l(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f1404a4

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/Window;->setWindowAnimations(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public m(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x50

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, LP6/A;->q(II)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LP6/A;->r(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public n(I)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v0, 0x50

    .line 6
    .line 7
    invoke-virtual {p0, p1, v0}, LP6/A;->q(II)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    iget-object v0, p0, LP6/A;->i:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public o(I)V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LP6/A;->i:Landroid/view/View;

    .line 15
    .line 16
    iget-object p1, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    invoke-virtual {p0, p1}, LP6/A;->r(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 2
    .param p2    # Landroid/view/KeyEvent;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/MediaPlayer;->getInstance()Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer;->getCurrentRender()Lcom/hiby/music/sdk/MediaPlayer$MediaRender;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/hiby/music/sdk/MediaPlayer$MediaRender;->devices()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/16 v1, 0xe3

    .line 14
    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    const/16 v1, 0xe6

    .line 18
    .line 19
    if-ne v0, v1, :cond_2

    .line 20
    .line 21
    :cond_0
    const/16 v0, 0x18

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    if-ne p1, v0, :cond_1

    .line 25
    .line 26
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->volUp()V

    .line 31
    .line 32
    .line 33
    return v1

    .line 34
    :cond_1
    const/16 v0, 0x19

    .line 35
    .line 36
    if-ne p1, v0, :cond_2

    .line 37
    .line 38
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->volDown()V

    .line 43
    .line 44
    .line 45
    return v1

    .line 46
    :cond_2
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    return p1
.end method

.method public onWindowAttributesChanged(Landroid/view/WindowManager$LayoutParams;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->onWindowAttributesChanged(Landroid/view/WindowManager$LayoutParams;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->onWindowFocusChanged(Z)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LP6/A;->o:Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-interface {v0, p1}, Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;->onWindowFocusChanged(Z)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public p(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LP6/A;->r(Landroid/view/View;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public q(II)V
    .locals 2

    .line 1
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, -0x1

    .line 10
    if-eq p2, v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p2}, Landroid/view/Window;->setGravity(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p2, p0, LP6/A;->a:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/GetSize;->getscreenWidth(Landroid/content/Context;)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget v1, v1, Landroid/view/WindowManager$LayoutParams;->height:I

    .line 30
    .line 31
    invoke-virtual {v0, p2, v1}, Landroid/view/Window;->setLayout(II)V

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, LP6/A;->a:Landroid/content/Context;

    .line 35
    .line 36
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-virtual {p2, p1, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, LP6/A;->i:Landroid/view/View;

    .line 46
    .line 47
    iget-object p1, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, LP6/A;->l(Landroid/view/View;)V

    .line 50
    .line 51
    .line 52
    :cond_1
    return-void
.end method

.method public final r(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LP6/A$a;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1}, LP6/A$a;-><init>(LP6/A;Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public removeDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method

.method public s()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LP6/A;->i:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public setOnDialogShowListener(LP6/A$f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/A;->n:LP6/A$f;

    .line 2
    .line 3
    return-void
.end method

.method public setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V
    .locals 1
    .param p1    # Landroid/content/DialogInterface$OnDismissListener;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, LP6/A;->p:Landroid/content/DialogInterface$OnDismissListener;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LP6/A$e;

    .line 6
    .line 7
    invoke-direct {v0, p0}, LP6/A$e;-><init>(LP6/A;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LP6/A;->p:Landroid/content/DialogInterface$OnDismissListener;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, LP6/A;->p:Landroid/content/DialogInterface$OnDismissListener;

    .line 21
    .line 22
    invoke-super {p0, v0}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, LP6/A;->r:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public setOnWindowFocusChangedListener(Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/A;->o:Landroid/view/ViewTreeObserver$OnWindowFocusChangeListener;

    .line 2
    .line 3
    return-void
.end method

.method public show()V
    .locals 4

    .line 1
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    instance-of v1, v0, Landroid/app/Activity;

    .line 7
    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    check-cast v0, Landroid/app/Activity;

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 19
    .line 20
    check-cast v0, Landroid/app/Activity;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    :cond_1
    return-void

    .line 29
    :cond_2
    iget-object v0, p0, LP6/A;->n:LP6/A$f;

    .line 30
    .line 31
    if-eqz v0, :cond_3

    .line 32
    .line 33
    invoke-interface {v0}, LP6/A$f;->a()V

    .line 34
    .line 35
    .line 36
    :cond_3
    invoke-static {}, LP6/I;->c()LP6/I;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, p0}, LP6/I;->a(LP6/A;)V

    .line 41
    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    iget-object v1, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getMainHandler()Landroid/os/Handler;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object v1, p0, LP6/A;->q:Ljava/lang/Runnable;

    .line 65
    .line 66
    const-wide/16 v2, 0x0

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, LP6/A;->u()V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method public t(Landroid/app/Activity;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Landroid/view/Display;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 14
    .line 15
    const/high16 v1, 0x43200000    # 160.0f

    .line 16
    .line 17
    invoke-static {v0, v1}, Lcom/auraudio/music/smartplayer/utils/GetSize;->dip2px(Landroid/content/Context;F)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    sub-int/2addr p1, v0

    .line 22
    return p1
.end method

.method public final u()V
    .locals 4

    .line 1
    iget-object v0, p0, LP6/A;->a:Landroid/content/Context;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->isTalkbackEnabled(Landroid/content/Context;)Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    iget-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    new-instance v1, Ljava/lang/StringBuilder;

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 20
    .line 21
    .line 22
    iget-object v2, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 23
    .line 24
    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v2, ","

    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v2, p0, LP6/A;->a:Landroid/content/Context;

    .line 37
    .line 38
    const v3, 0x7f130102

    .line 39
    .line 40
    .line 41
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 56
    .line 57
    new-instance v1, LP6/y;

    .line 58
    .line 59
    invoke-direct {v1, p0}, LP6/y;-><init>(LP6/A;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    return-void
.end method

.method public v()V
    .locals 1

    .line 1
    const v0, 0x7f0d00ba

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a046d

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 39
    .line 40
    const v0, 0x7f0a046a

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/TextView;

    .line 48
    .line 49
    iput-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 50
    .line 51
    const v0, 0x7f0a01cb

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    iput-object v0, p0, LP6/A;->l:Landroid/view/View;

    .line 59
    .line 60
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_0

    .line 65
    .line 66
    iget-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 67
    .line 68
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 72
    .line 73
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    return-void
.end method

.method public w()V
    .locals 2

    .line 1
    const v0, 0x7f0d00c3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a011d

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 39
    .line 40
    const v0, 0x7f0a0118

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/TextView;

    .line 48
    .line 49
    iput-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 50
    .line 51
    const/16 v1, 0x8

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_0

    .line 61
    .line 62
    iget-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 68
    .line 69
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 70
    .line 71
    .line 72
    :cond_0
    return-void
.end method

.method public x()V
    .locals 1

    .line 1
    const v0, 0x7f0d00c3

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a011d

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 39
    .line 40
    const v0, 0x7f0a0118

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/TextView;

    .line 48
    .line 49
    iput-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 50
    .line 51
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    iget-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 63
    .line 64
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 65
    .line 66
    .line 67
    :cond_0
    return-void
.end method

.method public y()V
    .locals 1

    .line 1
    const v0, 0x7f0d00bc

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a011d

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 39
    .line 40
    const v0, 0x7f0a0118

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/TextView;

    .line 48
    .line 49
    iput-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 50
    .line 51
    const v0, 0x7f0a0920

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroid/widget/TextView;

    .line 59
    .line 60
    iput-object v0, p0, LP6/A;->g:Landroid/widget/TextView;

    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_0

    .line 67
    .line 68
    iget-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 69
    .line 70
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 74
    .line 75
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 76
    .line 77
    .line 78
    :cond_0
    return-void
.end method

.method public z()V
    .locals 1

    .line 1
    const v0, 0x7f0d00bb

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->setContentView(I)V

    .line 5
    .line 6
    .line 7
    const v0, 0x7f0a020a

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/widget/LinearLayout;

    .line 15
    .line 16
    iput-object v0, p0, LP6/A;->b:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const v0, 0x7f0a0899

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Landroid/widget/TextView;

    .line 26
    .line 27
    iput-object v0, p0, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    const v0, 0x7f0a011d

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Landroid/widget/TextView;

    .line 37
    .line 38
    iput-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 39
    .line 40
    const v0, 0x7f0a0118

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Landroid/widget/TextView;

    .line 48
    .line 49
    iput-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 50
    .line 51
    const v0, 0x7f0a0123

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Landroid/widget/TextView;

    .line 59
    .line 60
    iput-object v0, p0, LP6/A;->e:Landroid/widget/TextView;

    .line 61
    .line 62
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_0

    .line 67
    .line 68
    iget-object v0, p0, LP6/A;->c:Landroid/widget/TextView;

    .line 69
    .line 70
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, LP6/A;->d:Landroid/widget/TextView;

    .line 74
    .line 75
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 76
    .line 77
    .line 78
    iget-object v0, p0, LP6/A;->e:Landroid/widget/TextView;

    .line 79
    .line 80
    invoke-virtual {p0, v0}, LP6/A;->e(Landroid/widget/TextView;)V

    .line 81
    .line 82
    .line 83
    :cond_0
    return-void
.end method
