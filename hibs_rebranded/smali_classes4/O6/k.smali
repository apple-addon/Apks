.class public LO6/k;
.super LO6/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO6/k$d;
    }
.end annotation


# static fields
.field public static final j:Ljava/lang/String; = "HiByLinkSettingMenuView"


# instance fields
.field public a:Landroid/view/View;

.field public b:Landroid/content/Context;

.field public c:LE4/a;

.field public d:Landroid/widget/ListView;

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LE4/g;",
            ">;"
        }
    .end annotation
.end field

.field public f:Lcom/auraudio/music/ui/adapters3/m;

.field public g:Ljava/lang/String;

.field public h:Landroid/os/Handler;

.field public i:Lt5/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;LE4/a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, LO6/w;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LO6/k$d;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, LO6/k$d;-><init>(LO6/k$a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LO6/k;->h:Landroid/os/Handler;

    .line 11
    .line 12
    iput-object p1, p0, LO6/k;->b:Landroid/content/Context;

    .line 13
    .line 14
    iput-object p2, p0, LO6/k;->c:LE4/a;

    .line 15
    .line 16
    invoke-virtual {p0}, LO6/k;->t()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, LO6/k;->u()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static synthetic j(LO6/k;ILjava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO6/k;->v(ILjava/lang/String;Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic k(LO6/k;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, LO6/k;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic l(LO6/k;)Lcom/auraudio/music/ui/adapters3/m;
    .locals 0

    .line 1
    iget-object p0, p0, LO6/k;->f:Lcom/auraudio/music/ui/adapters3/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic m(LO6/k;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LO6/k;->w(ILjava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(LO6/k;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, LO6/k;->x(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(LO6/k;I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO6/k;->y(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic p(LO6/k;)Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, LO6/k;->d:Landroid/widget/ListView;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public A(ILjava/lang/String;Ljava/lang/String;)V
    .locals 6

    .line 1
    iget-object v0, p0, LO6/k;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LE4/g;

    .line 8
    .line 9
    invoke-virtual {v0}, LE4/g;->b()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v0}, LE4/g;->a()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getLinkType(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    const-string v2, "#&#"

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    array-length v2, v1

    .line 34
    const/4 v3, 0x1

    .line 35
    if-lt v2, v3, :cond_2

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    aget-object v2, v1, v2

    .line 39
    .line 40
    const-string v4, "refresh_link"

    .line 41
    .line 42
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    :goto_0
    array-length v2, v1

    .line 49
    if-ge v3, v2, :cond_2

    .line 50
    .line 51
    aget-object v2, v1, v3

    .line 52
    .line 53
    invoke-virtual {p0, v2}, LO6/k;->r(Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v4

    .line 57
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 58
    .line 59
    .line 60
    move-result-object v5

    .line 61
    invoke-virtual {v5, p2, v2}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    const/16 v5, 0x66

    .line 66
    .line 67
    if-ne v5, v0, :cond_0

    .line 68
    .line 69
    invoke-virtual {p0, v4, v2}, LO6/k;->s(ILjava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    const/16 v5, 0x65

    .line 74
    .line 75
    if-ne v5, v0, :cond_1

    .line 76
    .line 77
    invoke-virtual {p0, v4, v2}, LO6/k;->C(ILjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0, p2, p3}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p2

    .line 91
    invoke-virtual {p0, p1, p2}, LO6/k;->s(ILjava/lang/String;)V

    .line 92
    .line 93
    .line 94
    return-void
.end method

.method public B(ILjava/lang/String;)V
    .locals 5

    .line 1
    iget-object v0, p0, LO6/k;->e:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LE4/g;

    .line 8
    .line 9
    invoke-virtual {p1}, LE4/g;->b()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, LE4/g;->a()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-static {p1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getLinkType(Ljava/lang/String;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    const-string v1, "#&#"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    array-length v1, v0

    .line 34
    const/4 v2, 0x1

    .line 35
    if-lt v1, v2, :cond_2

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    aget-object v1, v0, v1

    .line 39
    .line 40
    const-string v3, "refresh_link"

    .line 41
    .line 42
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    :goto_0
    array-length v1, v0

    .line 49
    if-ge v2, v1, :cond_2

    .line 50
    .line 51
    aget-object v1, v0, v2

    .line 52
    .line 53
    invoke-virtual {p0, v1}, LO6/k;->r(Ljava/lang/String;)I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    invoke-virtual {v4, p2, v1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const/16 v4, 0x66

    .line 66
    .line 67
    if-ne v4, p1, :cond_0

    .line 68
    .line 69
    invoke-virtual {p0, v3, v1}, LO6/k;->s(ILjava/lang/String;)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_0
    const/16 v4, 0x65

    .line 74
    .line 75
    if-ne v4, p1, :cond_1

    .line 76
    .line 77
    invoke-virtual {p0, v3, v1}, LO6/k;->C(ILjava/lang/String;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_2
    return-void
.end method

.method public final C(ILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LO6/k;->e:Ljava/util/List;

    .line 8
    .line 9
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LE4/g;

    .line 14
    .line 15
    invoke-virtual {v0, p2}, LE4/g;->k(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, LO6/k;->y(I)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method

.method public a()V
    .locals 2

    .line 1
    invoke-super {p0}, LO6/w;->a()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, LO6/k;->b:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v1, p0, LO6/k;->h:Landroid/os/Handler;

    .line 8
    .line 9
    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public q()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LO6/k;->a:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public final r(Ljava/lang/String;)I
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, LO6/k;->e:Ljava/util/List;

    .line 3
    .line 4
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_1

    .line 9
    .line 10
    iget-object v1, p0, LO6/k;->e:Ljava/util/List;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, LE4/g;

    .line 17
    .line 18
    invoke-virtual {v1}, LE4/g;->a()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1, p1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    return v0

    .line 29
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p1, -0x1

    .line 33
    return p1
.end method

.method public final s(ILjava/lang/String;)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->getInstance()Lcom/auraudio/music/tools/HiByLinkSettingUtils;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, LO6/k$b;

    .line 6
    .line 7
    invoke-direct {v1, p0, p2, p1}, LO6/k$b;-><init>(LO6/k;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HiByLinkSettingUtils;->addlGetValueLienter(Lcom/auraudio/music/tools/HiByLinkSettingUtils$SettingUtilGetValueLienter;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final t()V
    .locals 2

    .line 1
    iget-object v0, p0, LO6/k;->c:LE4/a;

    .line 2
    .line 3
    check-cast v0, LE4/d;

    .line 4
    .line 5
    invoke-virtual {v0}, LE4/d;->y()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput-object v1, p0, LO6/k;->e:Ljava/util/List;

    .line 10
    .line 11
    invoke-virtual {v0}, LE4/a;->c()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, LO6/k;->g:Ljava/lang/String;

    .line 16
    .line 17
    return-void
.end method

.method public final u()V
    .locals 3

    .line 1
    iget-object v0, p0, LO6/k;->b:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f0d0205

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-static {v0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, LO6/k;->a:Landroid/view/View;

    .line 12
    .line 13
    const v1, 0x7f0a0856

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1, p0}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, LO6/k;->a:Landroid/view/View;

    .line 20
    .line 21
    const v1, 0x7f0a04aa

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
    iput-object v0, p0, LO6/k;->d:Landroid/widget/ListView;

    .line 31
    .line 32
    new-instance v0, Lcom/auraudio/music/ui/adapters3/m;

    .line 33
    .line 34
    iget-object v1, p0, LO6/k;->d:Landroid/widget/ListView;

    .line 35
    .line 36
    iget-object v2, p0, LO6/k;->b:Landroid/content/Context;

    .line 37
    .line 38
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/ui/adapters3/m;-><init>(Landroid/widget/ListView;Landroid/content/Context;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, p0, LO6/k;->f:Lcom/auraudio/music/ui/adapters3/m;

    .line 42
    .line 43
    iget-object v1, p0, LO6/k;->d:Landroid/widget/ListView;

    .line 44
    .line 45
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p0, LO6/k;->f:Lcom/auraudio/music/ui/adapters3/m;

    .line 49
    .line 50
    iget-object v1, p0, LO6/k;->e:Ljava/util/List;

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/m;->l(Ljava/util/List;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, LO6/k;->f:Lcom/auraudio/music/ui/adapters3/m;

    .line 56
    .line 57
    iget-object v1, p0, LO6/k;->g:Ljava/lang/String;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/m;->m(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, LO6/k;->f:Lcom/auraudio/music/ui/adapters3/m;

    .line 63
    .line 64
    new-instance v1, LO6/k$a;

    .line 65
    .line 66
    invoke-direct {v1, p0}, LO6/k$a;-><init>(LO6/k;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/m;->n(Lcom/auraudio/music/ui/adapters3/m$d;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final v(ILjava/lang/String;Z)V
    .locals 1

    .line 1
    iget-object v0, p0, LO6/k;->i:Lt5/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lt5/c;->c(ILjava/lang/String;Z)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final w(ILjava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO6/k;->i:Lt5/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2, p3}, Lt5/c;->b(ILjava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final x(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, LO6/k;->i:Lt5/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1, p2}, Lt5/c;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final y(I)V
    .locals 3

    .line 1
    iget-object v0, p0, LO6/k;->f:Lcom/auraudio/music/ui/adapters3/m;

    .line 2
    .line 3
    iget-object v1, p0, LO6/k;->e:Ljava/util/List;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/m;->o(Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, LO6/k;->d:Landroid/widget/ListView;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/widget/AdapterView;->getFirstVisiblePosition()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iget-object v1, p0, LO6/k;->d:Landroid/widget/ListView;

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/widget/AdapterView;->getLastVisiblePosition()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-lt p1, v0, :cond_0

    .line 21
    .line 22
    if-ge p1, v1, :cond_0

    .line 23
    .line 24
    iget-object v1, p0, LO6/k;->h:Landroid/os/Handler;

    .line 25
    .line 26
    new-instance v2, LO6/k$c;

    .line 27
    .line 28
    invoke-direct {v2, p0, p1, v0}, LO6/k$c;-><init>(LO6/k;II)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method

.method public z(Lt5/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO6/k;->i:Lt5/c;

    .line 2
    .line 3
    return-void
.end method
