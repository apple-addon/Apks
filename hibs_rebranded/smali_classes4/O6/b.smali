.class public LO6/b;
.super LO6/w;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO6/b$b;,
        LO6/b$a;
    }
.end annotation


# static fields
.field public static l:I = 0x0

.field public static final m:I = 0x1


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/widget/Button;

.field public c:LE4/a;

.field public d:I

.field public e:Z

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:I

.field public i:LO6/b$b;

.field public j:Ljava/lang/String;

.field public k:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LE4/a;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 11
    invoke-direct {p0}, LO6/w;-><init>()V

    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, LO6/b;->e:Z

    .line 13
    iput-object p1, p0, LO6/b;->a:Landroid/content/Context;

    .line 14
    iput-object p2, p0, LO6/b;->c:LE4/a;

    .line 15
    iput p5, p0, LO6/b;->h:I

    .line 16
    sget p2, LO6/b;->l:I

    iput p2, p0, LO6/b;->d:I

    .line 17
    iput-object p3, p0, LO6/b;->f:Ljava/lang/String;

    .line 18
    iput-object p4, p0, LO6/b;->g:Ljava/lang/String;

    const p2, 0x7f0d008a

    const/4 p3, 0x0

    .line 19
    invoke-static {p1, p2, p3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    iput-object p1, p0, LO6/b;->b:Landroid/widget/Button;

    .line 20
    new-instance p2, LO6/b$a;

    invoke-direct {p2, p0}, LO6/b$a;-><init>(LO6/b;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LE4/a;ILO6/b$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, LO6/w;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, LO6/b;->e:Z

    .line 3
    iput-object p1, p0, LO6/b;->a:Landroid/content/Context;

    .line 4
    iput-object p3, p0, LO6/b;->c:LE4/a;

    .line 5
    iput p4, p0, LO6/b;->h:I

    .line 6
    iput-object p5, p0, LO6/b;->i:LO6/b$b;

    const/4 p3, 0x1

    .line 7
    iput p3, p0, LO6/b;->d:I

    const p3, 0x7f0d008a

    const/4 p4, 0x0

    .line 8
    invoke-static {p1, p3, p4}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/Button;

    iput-object p1, p0, LO6/b;->b:Landroid/widget/Button;

    .line 9
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    iget-object p1, p0, LO6/b;->b:Landroid/widget/Button;

    new-instance p2, LO6/b$a;

    invoke-direct {p2, p0}, LO6/b$a;-><init>(LO6/b;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public static synthetic j(LO6/b;)I
    .locals 0

    .line 1
    iget p0, p0, LO6/b;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic k(LO6/b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LO6/b;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic l(LO6/b;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, LO6/b;->e:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic m(LO6/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LO6/b;->p()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public c()V
    .locals 2

    .line 1
    iget-object v0, p0, LO6/b;->b:Landroid/widget/Button;

    .line 2
    .line 3
    iget-object v1, p0, LO6/b;->g:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public d()V
    .locals 2

    .line 1
    iget-object v0, p0, LO6/b;->b:Landroid/widget/Button;

    .line 2
    .line 3
    iget-object v1, p0, LO6/b;->f:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, LO6/b;->i:LO6/b$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, LO6/b$b;->Onclick()Ljava/lang/Void;

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public n()Landroid/widget/Button;
    .locals 1

    .line 1
    iget-object v0, p0, LO6/b;->b:Landroid/widget/Button;

    .line 2
    .line 3
    return-object v0
.end method

.method public o(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LO6/b;->e:Z

    .line 2
    .line 3
    invoke-virtual {p0}, LO6/b;->p()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final p()V
    .locals 3

    .line 1
    iget-boolean v0, p0, LO6/b;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LO6/b;->b:Landroid/widget/Button;

    .line 6
    .line 7
    iget-object v1, p0, LO6/b;->f:Ljava/lang/String;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, LO6/b;->b:Landroid/widget/Button;

    .line 14
    .line 15
    iget-object v1, p0, LO6/b;->g:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    iget-object v0, p0, LO6/b;->c:LE4/a;

    .line 21
    .line 22
    check-cast v0, LE4/e;

    .line 23
    .line 24
    invoke-virtual {v0}, LE4/e;->t()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/tools/DSPCtrl;->getInstance()Lcom/auraudio/music/tools/DSPCtrl;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Lcom/auraudio/music/tools/DSPCtrl;->getAllViewlintener()Ljava/util/Map;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Ljava/util/List;

    .line 47
    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    check-cast v1, LO6/w;

    .line 65
    .line 66
    invoke-virtual {v1, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_1

    .line 71
    .line 72
    iget-boolean v2, p0, LO6/b;->e:Z

    .line 73
    .line 74
    if-eqz v2, :cond_2

    .line 75
    .line 76
    invoke-virtual {v1}, LO6/w;->d()V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_2
    invoke-virtual {v1}, LO6/w;->c()V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    return-void
.end method
