.class public LO6/t;
.super LO6/w;
.source "SourceFile"


# static fields
.field public static final g:Ljava/lang/String; = "RadioButtonListView"


# instance fields
.field public a:Landroid/content/Context;

.field public b:LE4/a;

.field public c:I

.field public d:Landroid/widget/ListView;

.field public e:Lcom/auraudio/music/ui/adapters3/q;

.field public f:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;LE4/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO6/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LO6/t;->b:LE4/a;

    .line 5
    .line 6
    iput-object p1, p0, LO6/t;->a:Landroid/content/Context;

    .line 7
    .line 8
    iput p3, p0, LO6/t;->c:I

    .line 9
    .line 10
    invoke-direct {p0}, LO6/t;->m()V

    .line 11
    .line 12
    .line 13
    invoke-direct {p0}, LO6/t;->l()V

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public static synthetic j(LO6/t;)Lcom/auraudio/music/ui/adapters3/q;
    .locals 0

    .line 1
    iget-object p0, p0, LO6/t;->e:Lcom/auraudio/music/ui/adapters3/q;

    .line 2
    .line 3
    return-object p0
.end method

.method private l()V
    .locals 2

    .line 1
    iget-object v0, p0, LO6/t;->b:LE4/a;

    .line 2
    .line 3
    check-cast v0, LE4/i;

    .line 4
    .line 5
    invoke-virtual {v0}, LE4/i;->y()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, LO6/t;->e:Lcom/auraudio/music/ui/adapters3/q;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lcom/auraudio/music/ui/adapters3/q;->e(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private m()V
    .locals 3

    .line 1
    iget-object v0, p0, LO6/t;->a:Landroid/content/Context;

    .line 2
    .line 3
    const v1, 0x7f0d0264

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
    iput-object v0, p0, LO6/t;->f:Landroid/view/View;

    .line 12
    .line 13
    const v1, 0x7f0a04af

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroid/widget/ListView;

    .line 21
    .line 22
    iput-object v0, p0, LO6/t;->d:Landroid/widget/ListView;

    .line 23
    .line 24
    new-instance v0, Lcom/auraudio/music/ui/adapters3/q;

    .line 25
    .line 26
    invoke-direct {v0}, Lcom/auraudio/music/ui/adapters3/q;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v0, p0, LO6/t;->e:Lcom/auraudio/music/ui/adapters3/q;

    .line 30
    .line 31
    iget-object v1, p0, LO6/t;->d:Landroid/widget/ListView;

    .line 32
    .line 33
    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, p0, LO6/t;->d:Landroid/widget/ListView;

    .line 37
    .line 38
    new-instance v1, LO6/t$a;

    .line 39
    .line 40
    invoke-direct {v1, p0}, LO6/t$a;-><init>(LO6/t;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LO6/t;->e:Lcom/auraudio/music/ui/adapters3/q;

    .line 47
    .line 48
    new-instance v1, LO6/t$b;

    .line 49
    .line 50
    invoke-direct {v1, p0}, LO6/t$b;-><init>(LO6/t;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters3/q;->f(Lcom/auraudio/music/ui/adapters3/q$b;)V

    .line 54
    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public k()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, LO6/t;->f:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method
