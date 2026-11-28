.class public LT4/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Lcom/auraudio/music/smartplayer/meta/AudioItem;

.field public c:Landroid/view/View;

.field public d:Landroid/widget/TextView;

.field public e:Landroid/widget/TextView;

.field public f:Landroid/widget/ListView;

.field public g:Lcom/auraudio/music/ui/adapters/SongMenuAdapter;

.field public h:LT4/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/AudioItem;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT4/b;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, LT4/b;->b:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 7
    .line 8
    const p2, 0x7f0d027a

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p1, p2, v0}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iput-object p2, p0, LT4/b;->c:Landroid/view/View;

    .line 17
    .line 18
    new-instance v0, LT4/a;

    .line 19
    .line 20
    check-cast p1, Landroid/app/Activity;

    .line 21
    .line 22
    const v1, 0x7f1404a4

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, p1, p2, v1}, LT4/a;-><init>(Landroid/app/Activity;Landroid/view/View;I)V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, LT4/b;->h:LT4/a;

    .line 29
    .line 30
    iget-object p1, p0, LT4/b;->a:Landroid/content/Context;

    .line 31
    .line 32
    invoke-static {p1}, LU4/a;->b(Landroid/content/Context;)Ljava/util/List;

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, LT4/b;->c:Landroid/view/View;

    .line 36
    .line 37
    invoke-virtual {p0, p1}, LT4/b;->b(Landroid/view/View;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public static synthetic a(LT4/b;)LT4/a;
    .locals 0

    .line 1
    iget-object p0, p0, LT4/b;->h:LT4/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final b(Landroid/view/View;)V
    .locals 3

    .line 1
    const v0, 0x7f0a07fd

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/TextView;

    .line 9
    .line 10
    iput-object v0, p0, LT4/b;->d:Landroid/widget/TextView;

    .line 11
    .line 12
    const v0, 0x7f0a07fc

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/ListView;

    .line 20
    .line 21
    iput-object v0, p0, LT4/b;->f:Landroid/widget/ListView;

    .line 22
    .line 23
    const v0, 0x7f0a07fe

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroid/widget/TextView;

    .line 31
    .line 32
    iput-object p1, p0, LT4/b;->e:Landroid/widget/TextView;

    .line 33
    .line 34
    iget-object p1, p0, LT4/b;->d:Landroid/widget/TextView;

    .line 35
    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    iget-object v1, p0, LT4/b;->a:Landroid/content/Context;

    .line 42
    .line 43
    const v2, 0x7f130628

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ":"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 63
    .line 64
    .line 65
    iget-object p1, p0, LT4/b;->b:Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 66
    .line 67
    if-eqz p1, :cond_0

    .line 68
    .line 69
    iget-object v0, p0, LT4/b;->e:Landroid/widget/TextView;

    .line 70
    .line 71
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 74
    .line 75
    .line 76
    :cond_0
    new-instance p1, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;

    .line 77
    .line 78
    iget-object v0, p0, LT4/b;->a:Landroid/content/Context;

    .line 79
    .line 80
    invoke-direct {p1, v0}, Lcom/auraudio/music/ui/adapters/SongMenuAdapter;-><init>(Landroid/content/Context;)V

    .line 81
    .line 82
    .line 83
    iput-object p1, p0, LT4/b;->g:Lcom/auraudio/music/ui/adapters/SongMenuAdapter;

    .line 84
    .line 85
    iget-object v0, p0, LT4/b;->f:Landroid/widget/ListView;

    .line 86
    .line 87
    invoke-virtual {v0, p1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    .line 88
    .line 89
    .line 90
    iget-object p1, p0, LT4/b;->f:Landroid/widget/ListView;

    .line 91
    .line 92
    new-instance v0, LT4/b$a;

    .line 93
    .line 94
    invoke-direct {v0, p0}, LT4/b$a;-><init>(LT4/b;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {p1, v0}, Landroid/widget/AdapterView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public c()V
    .locals 2

    .line 1
    iget-object v0, p0, LT4/b;->h:LT4/a;

    .line 2
    .line 3
    const/16 v1, 0x50

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LT4/a;->b(I)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
