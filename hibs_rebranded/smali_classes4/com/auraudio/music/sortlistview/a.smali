.class public Lcom/auraudio/music/sortlistview/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/sortlistview/a$g;,
        Lcom/auraudio/music/sortlistview/a$h;
    }
.end annotation


# static fields
.field public static v:Lcom/auraudio/music/sortlistview/a; = null

.field public static w:Ljava/lang/String; = "artristlistString"

.field public static x:Ljava/lang/String; = "albumlistString"

.field public static y:Ljava/lang/String; = "stylelistString"

.field public static z:Ljava/lang/String; = "allsongString"


# instance fields
.field public a:Z

.field public b:Landroid/widget/ListView;

.field public c:Landroid/widget/GridView;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field public j:Lcom/auraudio/music/sortlistview/SideBar;

.field public k:Landroid/widget/BaseAdapter;

.field public l:LF6/d;

.field public m:LF6/a;

.field public n:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation
.end field

.field public o:Landroid/os/Handler;

.field public p:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;>;"
        }
    .end annotation
.end field

.field public q:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;>;"
        }
    .end annotation
.end field

.field public r:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;>;"
        }
    .end annotation
.end field

.field public s:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "LF6/e;",
            ">;>;"
        }
    .end annotation
.end field

.field public t:LF6/c;

.field public u:Lcom/auraudio/music/tools/HandlerThreadTool;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/sortlistview/a;->a:Z

    .line 6
    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/auraudio/music/sortlistview/a;->p:Ljava/util/List;

    .line 13
    .line 14
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    .line 16
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/auraudio/music/sortlistview/a;->q:Ljava/util/List;

    .line 20
    .line 21
    new-instance v0, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/auraudio/music/sortlistview/a;->r:Ljava/util/List;

    .line 27
    .line 28
    new-instance v0, Ljava/util/HashMap;

    .line 29
    .line 30
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 34
    .line 35
    new-instance v0, Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 36
    .line 37
    const-string v1, "sortThread"

    .line 38
    .line 39
    invoke-direct {v0, v1}, Lcom/auraudio/music/tools/HandlerThreadTool;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    iput-object v0, p0, Lcom/auraudio/music/sortlistview/a;->u:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 43
    .line 44
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->l:LF6/d;

    .line 45
    .line 46
    if-nez v0, :cond_0

    .line 47
    .line 48
    new-instance v0, LF6/d;

    .line 49
    .line 50
    invoke-direct {v0}, LF6/d;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v0, p0, Lcom/auraudio/music/sortlistview/a;->l:LF6/d;

    .line 54
    .line 55
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->t:LF6/c;

    .line 56
    .line 57
    if-nez v0, :cond_1

    .line 58
    .line 59
    new-instance v0, LF6/c;

    .line 60
    .line 61
    invoke-direct {v0}, LF6/c;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object v0, p0, Lcom/auraudio/music/sortlistview/a;->t:LF6/c;

    .line 65
    .line 66
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->m:LF6/a;

    .line 67
    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    new-instance v0, LF6/a;

    .line 71
    .line 72
    invoke-direct {v0}, LF6/a;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lcom/auraudio/music/sortlistview/a;->m:LF6/a;

    .line 76
    .line 77
    :cond_2
    return-void
.end method

.method public static O()Lcom/auraudio/music/sortlistview/a;
    .locals 1

    .line 1
    sget-object v0, Lcom/auraudio/music/sortlistview/a;->v:Lcom/auraudio/music/sortlistview/a;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/auraudio/music/sortlistview/a;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/auraudio/music/sortlistview/a;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/auraudio/music/sortlistview/a;->v:Lcom/auraudio/music/sortlistview/a;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/auraudio/music/sortlistview/a;->v:Lcom/auraudio/music/sortlistview/a;

    .line 13
    .line 14
    return-object v0
.end method

.method public static synthetic b(Lcom/auraudio/music/sortlistview/a;)Landroid/widget/ListView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->b:Landroid/widget/ListView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/sortlistview/a;)Landroid/widget/GridView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->c:Landroid/widget/GridView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic d(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;Landroid/content/Context;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/sortlistview/a;->C(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic g(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->f:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->f:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic i(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/sortlistview/a;->F(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lcom/auraudio/music/sortlistview/a;)LF6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->m:LF6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic k(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic l(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic m(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic n(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic o(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;Landroid/content/Context;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/sortlistview/a;->A(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Lcom/auraudio/music/sortlistview/a;)LF6/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->l:LF6/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic q(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->n:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic r(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->n:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic s(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic t(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic u(Lcom/auraudio/music/sortlistview/a;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->o:Landroid/os/Handler;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic v(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;Landroid/content/Context;)Ljava/util/List;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/sortlistview/a;->B(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic w(Lcom/auraudio/music/sortlistview/a;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/sortlistview/a;->h:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic x(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->h:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method


# virtual methods
.method public final A(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-ge v2, v3, :cond_4

    .line 13
    .line 14
    new-instance v3, LF6/e;

    .line 15
    .line 16
    invoke-direct {v3}, LF6/e;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    if-nez v4, :cond_0

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    return-object p1

    .line 27
    :cond_0
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 32
    .line 33
    iget-object v4, v4, Lcom/auraudio/music/smartplayer/meta/AudioItem;->name:Ljava/lang/String;

    .line 34
    .line 35
    if-eqz v4, :cond_1

    .line 36
    .line 37
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v5

    .line 41
    if-eqz v5, :cond_2

    .line 42
    .line 43
    :cond_1
    const v4, 0x7f130737

    .line 44
    .line 45
    .line 46
    invoke-static {p2, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    :cond_2
    invoke-virtual {v3, v4}, LF6/e;->j(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    check-cast v5, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 58
    .line 59
    invoke-virtual {v3, v5}, LF6/e;->h(Lcom/auraudio/music/smartplayer/meta/AudioItem;)V

    .line 60
    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    invoke-virtual {v4, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v4

    .line 67
    invoke-static {v4}, Ltd/c;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v4

    .line 71
    invoke-virtual {v4, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    const-string v6, "[A-Z]"

    .line 80
    .line 81
    invoke-virtual {v5, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_3

    .line 86
    .line 87
    invoke-virtual {v3, v4}, LF6/e;->k(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    const-string v4, "#"

    .line 92
    .line 93
    invoke-virtual {v3, v4}, LF6/e;->k(Ljava/lang/String;)V

    .line 94
    .line 95
    .line 96
    :goto_1
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    add-int/lit8 v2, v2, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_4
    return-object v0
.end method

.method public final B(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_4

    .line 17
    .line 18
    new-instance v3, LF6/e;

    .line 19
    .line 20
    invoke-direct {v3}, LF6/e;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-nez v5, :cond_1

    .line 36
    .line 37
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/Album;->sDefault_Album_Name:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v5

    .line 43
    if-eqz v5, :cond_2

    .line 44
    .line 45
    :cond_1
    const v4, 0x7f130737

    .line 46
    .line 47
    .line 48
    invoke-static {p2, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v4

    .line 52
    :cond_2
    invoke-virtual {v3, v4}, LF6/e;->j(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const/4 v5, 0x1

    .line 56
    invoke-virtual {v4, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v4

    .line 60
    invoke-static {v4}, Ltd/c;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    invoke-virtual {v4, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    const-string v6, "[A-Z]"

    .line 73
    .line 74
    invoke-virtual {v5, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    if-eqz v5, :cond_3

    .line 79
    .line 80
    invoke-virtual {v3, v4}, LF6/e;->k(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_3
    const-string v4, "#"

    .line 85
    .line 86
    invoke-virtual {v3, v4}, LF6/e;->k(Ljava/lang/String;)V

    .line 87
    .line 88
    .line 89
    :goto_1
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    add-int/lit8 v2, v2, 0x1

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    return-object v0
.end method

.method public final C(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_4

    .line 17
    .line 18
    new-instance v3, LF6/e;

    .line 19
    .line 20
    invoke-direct {v3}, LF6/e;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    check-cast v4, Ljava/lang/String;

    .line 28
    .line 29
    if-eqz v4, :cond_1

    .line 30
    .line 31
    const-string v5, ""

    .line 32
    .line 33
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-nez v5, :cond_1

    .line 38
    .line 39
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/Artist;->sDefault_Artist_Name:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v5

    .line 45
    if-nez v5, :cond_1

    .line 46
    .line 47
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/Style;->sDefault_Style_Name:Ljava/lang/String;

    .line 48
    .line 49
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_2

    .line 54
    .line 55
    :cond_1
    const v4, 0x7f130737

    .line 56
    .line 57
    .line 58
    invoke-static {p2, v4}, Lcom/auraudio/music/smartplayer/utils/NameString;->getResoucesString(Landroid/content/Context;I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    :cond_2
    invoke-virtual {v3, v4}, LF6/e;->j(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    const/4 v5, 0x1

    .line 66
    invoke-virtual {v4, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    invoke-static {v4}, Ltd/c;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v4, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-virtual {v4}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    const-string v6, "[A-Z]"

    .line 83
    .line 84
    invoke-virtual {v5, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    if-eqz v5, :cond_3

    .line 89
    .line 90
    invoke-virtual {v3, v4}, LF6/e;->k(Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    const-string v4, "#"

    .line 95
    .line 96
    invoke-virtual {v3, v4}, LF6/e;->k(Ljava/lang/String;)V

    .line 97
    .line 98
    .line 99
    :goto_1
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    add-int/lit8 v2, v2, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_4
    return-object v0
.end method

.method public final D(Ljava/util/List;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_2

    .line 17
    .line 18
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Ljava/io/File;

    .line 23
    .line 24
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    new-instance v4, LF6/e;

    .line 29
    .line 30
    invoke-direct {v4}, LF6/e;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v4, v3}, LF6/e;->j(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    check-cast v5, Ljava/io/File;

    .line 41
    .line 42
    invoke-virtual {v4, v5}, LF6/e;->i(Ljava/io/File;)V

    .line 43
    .line 44
    .line 45
    const/4 v5, 0x1

    .line 46
    invoke-virtual {v3, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-static {v3}, Ltd/c;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    invoke-virtual {v3, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    const-string v6, "[A-Z]"

    .line 63
    .line 64
    invoke-virtual {v5, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_1

    .line 69
    .line 70
    invoke-virtual {v4, v3}, LF6/e;->k(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_1
    const-string v3, "#"

    .line 75
    .line 76
    invoke-virtual {v4, v3}, LF6/e;->k(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    :goto_1
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    add-int/lit8 v2, v2, 0x1

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_2
    return-object v0
.end method

.method public final E([Ljava/io/File;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Ljava/io/File;",
            ")",
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    array-length v3, p1

    .line 13
    if-ge v2, v3, :cond_2

    .line 14
    .line 15
    aget-object v3, p1, v2

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    new-instance v4, LF6/e;

    .line 22
    .line 23
    invoke-direct {v4}, LF6/e;-><init>()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v3}, LF6/e;->j(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    aget-object v5, p1, v2

    .line 30
    .line 31
    invoke-virtual {v4, v5}, LF6/e;->i(Ljava/io/File;)V

    .line 32
    .line 33
    .line 34
    const/4 v5, 0x1

    .line 35
    invoke-virtual {v3, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-static {v3}, Ltd/c;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v3, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const-string v6, "[A-Z]"

    .line 52
    .line 53
    invoke-virtual {v5, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 54
    .line 55
    .line 56
    move-result v5

    .line 57
    if-eqz v5, :cond_1

    .line 58
    .line 59
    invoke-virtual {v4, v3}, LF6/e;->k(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    const-string v3, "#"

    .line 64
    .line 65
    invoke-virtual {v4, v3}, LF6/e;->k(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    :goto_1
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    add-int/lit8 v2, v2, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    return-object v0
.end method

.method public final F(Ljava/util/List;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Ljava/io/File;

    .line 22
    .line 23
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    new-instance v3, LF6/e;

    .line 28
    .line 29
    invoke-direct {v3}, LF6/e;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v2}, LF6/e;->j(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Ljava/io/File;

    .line 40
    .line 41
    invoke-virtual {v3, v2}, LF6/e;->i(Ljava/io/File;)V

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getInstance()Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v2}, Lcom/auraudio/music/smartplayer/sort/SortPolicyManager;->getSortPolicyUtil()Lcom/auraudio/music/smartplayer/sort/ISortUtil;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    check-cast v4, Ljava/io/File;

    .line 57
    .line 58
    invoke-interface {v2, v4}, Lcom/auraudio/music/smartplayer/sort/ISortUtil;->getFileNameSortKey(Ljava/io/File;)J

    .line 59
    .line 60
    .line 61
    move-result-wide v4

    .line 62
    invoke-virtual {v3, v4, v5}, LF6/e;->g(J)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    add-int/lit8 v1, v1, 0x1

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_1
    return-object v0
.end method

.method public G()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->h:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public H()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->g:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public I()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->e:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public J(Ljava/util/List;Ljava/util/List;Lcom/auraudio/music/sortlistview/a$h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;",
            "Lcom/auraudio/music/sortlistview/a$h;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->u:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/sortlistview/a$f;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2, p3}, Lcom/auraudio/music/sortlistview/a$f;-><init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;Ljava/util/List;Lcom/auraudio/music/sortlistview/a$h;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HandlerThreadTool;->post(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public K(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/auraudio/music/sortlistview/a;->F(Ljava/util/List;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->m:LF6/a;

    .line 13
    .line 14
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-ge p1, v1, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, LF6/e;

    .line 33
    .line 34
    invoke-virtual {v1}, LF6/e;->c()Ljava/io/File;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    add-int/lit8 p1, p1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-object v0
.end method

.method public L()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->i:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public M(Ljava/util/List;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Lcom/auraudio/music/sortlistview/a;->F(Ljava/util/List;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->m:LF6/a;

    .line 13
    .line 14
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-ge p1, v1, :cond_0

    .line 25
    .line 26
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    check-cast v1, LF6/e;

    .line 33
    .line 34
    invoke-virtual {v1}, LF6/e;->c()Ljava/io/File;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    add-int/lit8 p1, p1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    return-object v0
.end method

.method public N([Ljava/io/File;)[Ljava/io/File;
    .locals 2

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    array-length v0, p1

    .line 8
    new-array v0, v0, [Ljava/io/File;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/auraudio/music/sortlistview/a;->E([Ljava/io/File;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->l:LF6/d;

    .line 17
    .line 18
    invoke-static {p1, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-ge p1, v1, :cond_1

    .line 29
    .line 30
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, LF6/e;

    .line 37
    .line 38
    invoke-virtual {v1}, LF6/e;->c()Ljava/io/File;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    aput-object v1, v0, p1

    .line 43
    .line 44
    add-int/lit8 p1, p1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return-object v0

    .line 48
    :cond_2
    :goto_1
    return-object p1
.end method

.method public P(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/sortlistview/a;->A(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 6
    .line 7
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->l:LF6/d;

    .line 8
    .line 9
    invoke-static {p1, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->e:Ljava/util/List;

    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 21
    .line 22
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-ge p1, p2, :cond_0

    .line 27
    .line 28
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->e:Ljava/util/List;

    .line 29
    .line 30
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 31
    .line 32
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    check-cast v0, LF6/e;

    .line 37
    .line 38
    invoke-virtual {v0}, LF6/e;->b()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    add-int/lit8 p1, p1, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->e:Ljava/util/List;

    .line 49
    .line 50
    return-object p1
.end method

.method public Q(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->t:LF6/c;

    .line 2
    .line 3
    invoke-static {p1, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 4
    .line 5
    .line 6
    return-object p1
.end method

.method public R(I)I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->k:Landroid/widget/BaseAdapter;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a;->k:Landroid/widget/BaseAdapter;

    .line 8
    .line 9
    invoke-interface {v2}, Landroid/widget/Adapter;->getCount()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_1

    .line 14
    .line 15
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-le v2, v1, :cond_0

    .line 22
    .line 23
    iget-object v2, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, LF6/e;

    .line 30
    .line 31
    invoke-virtual {v2}, LF6/e;->e()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-ne v2, p1, :cond_0

    .line 44
    .line 45
    return v1

    .line 46
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 p1, -0x1

    .line 50
    return p1
.end method

.method public S(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/sortlistview/a;->C(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->l:LF6/d;

    .line 13
    .line 14
    invoke-static {p1, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 15
    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 19
    .line 20
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    if-ge p1, p2, :cond_0

    .line 25
    .line 26
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    check-cast p2, LF6/e;

    .line 33
    .line 34
    invoke-virtual {p2}, LF6/e;->d()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-interface {v0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    add-int/lit8 p1, p1, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    return-object v0
.end method

.method public T()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->f:Ljava/util/List;

    .line 2
    .line 3
    return-object v0
.end method

.method public U(Landroid/view/View;Landroid/widget/GridView;Landroid/os/Handler;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/auraudio/music/sortlistview/a;->c:Landroid/widget/GridView;

    .line 2
    .line 3
    iput-object p3, p0, Lcom/auraudio/music/sortlistview/a;->o:Landroid/os/Handler;

    .line 4
    .line 5
    const p2, 0x7f0a07bb

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    check-cast p2, Lcom/auraudio/music/sortlistview/SideBar;

    .line 13
    .line 14
    iput-object p2, p0, Lcom/auraudio/music/sortlistview/a;->j:Lcom/auraudio/music/sortlistview/SideBar;

    .line 15
    .line 16
    const p2, 0x7f0a0254

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Landroid/widget/TextView;

    .line 24
    .line 25
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->j:Lcom/auraudio/music/sortlistview/SideBar;

    .line 26
    .line 27
    invoke-virtual {p2, p1}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->j:Lcom/auraudio/music/sortlistview/SideBar;

    .line 31
    .line 32
    new-instance p2, Lcom/auraudio/music/sortlistview/a$g;

    .line 33
    .line 34
    invoke-direct {p2, p0}, Lcom/auraudio/music/sortlistview/a$g;-><init>(Lcom/auraudio/music/sortlistview/a;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, p2}, Lcom/auraudio/music/sortlistview/SideBar;->setOnTouchingLetterChangedListener(Lcom/auraudio/music/sortlistview/SideBar$a;)V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public V(Landroid/view/View;Landroid/widget/ListView;Landroid/os/Handler;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/auraudio/music/sortlistview/a;->b:Landroid/widget/ListView;

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/sortlistview/a;->o:Landroid/os/Handler;

    .line 6
    .line 7
    :cond_0
    const p2, 0x7f0a07bb

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/auraudio/music/sortlistview/SideBar;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/auraudio/music/sortlistview/a;->j:Lcom/auraudio/music/sortlistview/SideBar;

    .line 17
    .line 18
    const p2, 0x7f0a0254

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroid/widget/TextView;

    .line 26
    .line 27
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->j:Lcom/auraudio/music/sortlistview/SideBar;

    .line 28
    .line 29
    invoke-virtual {p2, p1}, Lcom/auraudio/music/sortlistview/SideBar;->setTextView(Landroid/widget/TextView;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->j:Lcom/auraudio/music/sortlistview/SideBar;

    .line 33
    .line 34
    new-instance p2, Lcom/auraudio/music/sortlistview/a$g;

    .line 35
    .line 36
    invoke-direct {p2, p0}, Lcom/auraudio/music/sortlistview/a$g;-><init>(Lcom/auraudio/music/sortlistview/a;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p2}, Lcom/auraudio/music/sortlistview/SideBar;->setOnTouchingLetterChangedListener(Lcom/auraudio/music/sortlistview/SideBar$a;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public W(Landroid/widget/GridView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->c:Landroid/widget/GridView;

    .line 2
    .line 3
    return-void
.end method

.method public X(Landroid/widget/BaseAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->k:Landroid/widget/BaseAdapter;

    .line 2
    .line 3
    return-void
.end method

.method public Y(Landroid/widget/BaseAdapter;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->k:Landroid/widget/BaseAdapter;

    .line 2
    .line 3
    sget-object p1, Lcom/auraudio/music/sortlistview/a;->w:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 12
    .line 13
    sget-object p2, Lcom/auraudio/music/sortlistview/a;->w:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_3

    .line 20
    .line 21
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 22
    .line 23
    sget-object p2, Lcom/auraudio/music/sortlistview/a;->w:Ljava/lang/String;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, Ljava/util/List;

    .line 30
    .line 31
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    sget-object p1, Lcom/auraudio/music/sortlistview/a;->x:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 43
    .line 44
    sget-object p2, Lcom/auraudio/music/sortlistview/a;->x:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_3

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 53
    .line 54
    sget-object p2, Lcom/auraudio/music/sortlistview/a;->x:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    check-cast p1, Ljava/util/List;

    .line 61
    .line 62
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    sget-object p1, Lcom/auraudio/music/sortlistview/a;->y:Ljava/lang/String;

    .line 66
    .line 67
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-eqz p1, :cond_2

    .line 72
    .line 73
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 74
    .line 75
    sget-object p2, Lcom/auraudio/music/sortlistview/a;->y:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_3

    .line 82
    .line 83
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 84
    .line 85
    sget-object p2, Lcom/auraudio/music/sortlistview/a;->y:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Ljava/util/List;

    .line 92
    .line 93
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    sget-object p1, Lcom/auraudio/music/sortlistview/a;->z:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result p1

    .line 102
    if-eqz p1, :cond_3

    .line 103
    .line 104
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 105
    .line 106
    sget-object p2, Lcom/auraudio/music/sortlistview/a;->z:Ljava/lang/String;

    .line 107
    .line 108
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p1

    .line 112
    if-eqz p1, :cond_3

    .line 113
    .line 114
    iget-object p1, p0, Lcom/auraudio/music/sortlistview/a;->s:Ljava/util/HashMap;

    .line 115
    .line 116
    sget-object p2, Lcom/auraudio/music/sortlistview/a;->z:Ljava/lang/String;

    .line 117
    .line 118
    invoke-virtual {p1, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    check-cast p1, Ljava/util/List;

    .line 123
    .line 124
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 125
    .line 126
    :cond_3
    :goto_0
    return-void
.end method

.method public Z(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/GetSmbFile;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/GetSmbFile;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/sortlistview/a;->a(Ljava/util/List;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/sortlistview/a;->l:LF6/d;

    .line 6
    .line 7
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 11
    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-ge v1, v2, :cond_0

    .line 19
    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    check-cast v2, LF6/e;

    .line 25
    .line 26
    invoke-virtual {v2}, LF6/e;->f()Lcom/auraudio/music/tools/GetSmbFile;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    return-object p1
.end method

.method public final a(Ljava/util/List;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/tools/GetSmbFile;",
            ">;)",
            "Ljava/util/List<",
            "LF6/e;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_2

    .line 17
    .line 18
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Lcom/auraudio/music/tools/GetSmbFile;

    .line 23
    .line 24
    iget-object v3, v3, Lcom/auraudio/music/tools/GetSmbFile;->mSmbFile:LLb/P;

    .line 25
    .line 26
    invoke-virtual {v3}, LLb/P;->getName()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    new-instance v4, LF6/e;

    .line 31
    .line 32
    invoke-direct {v4}, LF6/e;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v4, v3}, LF6/e;->j(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    check-cast v5, Lcom/auraudio/music/tools/GetSmbFile;

    .line 43
    .line 44
    invoke-virtual {v4, v5}, LF6/e;->m(Lcom/auraudio/music/tools/GetSmbFile;)V

    .line 45
    .line 46
    .line 47
    const/4 v5, 0x1

    .line 48
    invoke-virtual {v3, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-static {v3}, Ltd/c;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    invoke-virtual {v3, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    const-string v6, "[A-Z]"

    .line 65
    .line 66
    invoke-virtual {v5, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-eqz v5, :cond_1

    .line 71
    .line 72
    invoke-virtual {v4, v3}, LF6/e;->k(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const-string v3, "#"

    .line 77
    .line 78
    invoke-virtual {v4, v3}, LF6/e;->k(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    :goto_1
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    add-int/lit8 v2, v2, 0x1

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_2
    return-object v0
.end method

.method public a0(Ljava/util/Collection;Landroid/content/Context;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lcom/auraudio/music/smartplayer/meta/Album;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->u:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/sortlistview/a$b;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/sortlistview/a$b;-><init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/Collection;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HandlerThreadTool;->post(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public b0(Ljava/util/List;Landroid/content/Context;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->u:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/sortlistview/a$a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/sortlistview/a$a;-><init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HandlerThreadTool;->post(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public c0(Ljava/util/Collection;Landroid/content/Context;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lcom/auraudio/music/smartplayer/meta/Artist;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->u:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/sortlistview/a$c;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/sortlistview/a$c;-><init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/Collection;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HandlerThreadTool;->post(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public d0(Ljava/util/List;Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/sortlistview/a;->A(Ljava/util/List;Landroid/content/Context;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->l:LF6/d;

    .line 11
    .line 12
    invoke-static {p1, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->e:Ljava/util/List;

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    :goto_0
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 24
    .line 25
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-ge p1, p2, :cond_1

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/sortlistview/a;->e:Ljava/util/List;

    .line 32
    .line 33
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->d:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    check-cast v0, LF6/e;

    .line 40
    .line 41
    invoke-virtual {v0}, LF6/e;->b()Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-interface {p2, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    add-int/lit8 p1, p1, 0x1

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    return-void
.end method

.method public e0(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/io/File;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->u:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/sortlistview/a$e;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/auraudio/music/sortlistview/a$e;-><init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HandlerThreadTool;->post(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public f0(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/meta/AudioItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->t:LF6/c;

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/sortlistview/a;->e:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public g0(Ljava/util/Collection;Landroid/content/Context;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "Lcom/auraudio/music/smartplayer/meta/Style;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/sortlistview/a;->u:Lcom/auraudio/music/tools/HandlerThreadTool;

    .line 2
    .line 3
    new-instance v1, Lcom/auraudio/music/sortlistview/a$d;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lcom/auraudio/music/sortlistview/a$d;-><init>(Lcom/auraudio/music/sortlistview/a;Ljava/util/Collection;Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/HandlerThreadTool;->post(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public y(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;",
            ">;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/auraudio/music/sortlistview/a;->z(Ljava/util/List;Z)Ljava/util/List;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lcom/auraudio/music/dingfang/sort/CommoditySortComparator;

    .line 7
    .line 8
    invoke-direct {v1}, Lcom/auraudio/music/dingfang/sort/CommoditySortComparator;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    if-ge v1, v2, :cond_0

    .line 23
    .line 24
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    check-cast v2, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;

    .line 29
    .line 30
    invoke-virtual {v2}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;->getmCommodityItem()Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-interface {p1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    add-int/lit8 v1, v1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return-object p1
.end method

.method public final z(Ljava/util/List;Z)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;",
            ">;Z)",
            "Ljava/util/List<",
            "Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    if-nez p1, :cond_0

    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    return-object p1

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-ge v2, v3, :cond_8

    .line 17
    .line 18
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;

    .line 23
    .line 24
    new-instance v4, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;

    .line 25
    .line 26
    invoke-direct {v4}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4, v3}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;->setmCommodityItem(Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;)V

    .line 30
    .line 31
    .line 32
    if-eqz p2, :cond_1

    .line 33
    .line 34
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getSort()I

    .line 35
    .line 36
    .line 37
    move-result v3

    .line 38
    invoke-virtual {v4, v3}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;->setSort(I)V

    .line 39
    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/commodity/CommodityItem;->getList()Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const/4 v5, 0x0

    .line 51
    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-eqz v6, :cond_7

    .line 56
    .line 57
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    check-cast v6, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;

    .line 62
    .line 63
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;->getType()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-nez v8, :cond_3

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const-string v8, "1"

    .line 75
    .line 76
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v8

    .line 80
    if-eqz v8, :cond_5

    .line 81
    .line 82
    invoke-virtual {v4}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;->getMonth()I

    .line 83
    .line 84
    .line 85
    move-result v7

    .line 86
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;->getNumber()I

    .line 87
    .line 88
    .line 89
    move-result v6

    .line 90
    add-int/2addr v7, v6

    .line 91
    invoke-virtual {v4, v7}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;->setMonth(I)V

    .line 92
    .line 93
    .line 94
    if-eqz v5, :cond_4

    .line 95
    .line 96
    const/4 v6, 0x2

    .line 97
    if-ne v5, v6, :cond_2

    .line 98
    .line 99
    :cond_4
    add-int/lit8 v5, v5, 0x1

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_5
    const-string v8, "2"

    .line 103
    .line 104
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 105
    .line 106
    .line 107
    move-result v7

    .line 108
    if-eqz v7, :cond_2

    .line 109
    .line 110
    invoke-virtual {v4}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;->getSongCount()I

    .line 111
    .line 112
    .line 113
    move-result v7

    .line 114
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/commodity/PricingPackageInfo;->getNumber()I

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    add-int/2addr v7, v6

    .line 119
    invoke-virtual {v4, v7}, Lcom/auraudio/music/dingfang/sort/SortCommodityItemModle;->setSongCount(I)V

    .line 120
    .line 121
    .line 122
    if-eqz v5, :cond_6

    .line 123
    .line 124
    const/4 v6, 0x1

    .line 125
    if-ne v5, v6, :cond_2

    .line 126
    .line 127
    :cond_6
    add-int/lit8 v5, v5, 0x2

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_7
    :goto_2
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 131
    .line 132
    .line 133
    add-int/lit8 v2, v2, 0x1

    .line 134
    .line 135
    goto :goto_0

    .line 136
    :cond_8
    return-object v0
.end method
