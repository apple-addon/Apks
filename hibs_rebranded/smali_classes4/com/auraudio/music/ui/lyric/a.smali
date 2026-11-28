.class public Lcom/auraudio/music/ui/lyric/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/lyric/a$b;,
        Lcom/auraudio/music/ui/lyric/a$d;,
        Lcom/auraudio/music/ui/lyric/a$c;
    }
.end annotation


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/view/View;

.field public c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

.field public d:Landroid/widget/ImageButton;

.field public e:Landroid/widget/ImageButton;

.field public f:LN6/a;

.field public g:Landroid/widget/ImageButton;

.field public h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/ui/lyric/SongLrc;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lcom/auraudio/music/ui/lyric/a$d;

.field public j:Loa/c;

.field public k:Lcom/auraudio/music/ui/lyric/a$b;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->a:Landroid/content/Context;

    .line 5
    .line 6
    const v0, 0x7f0d01ea

    .line 7
    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-static {p1, v0, v1}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->b:Landroid/view/View;

    .line 15
    .line 16
    const v1, 0x7f0a0687

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 26
    .line 27
    new-instance v0, LN6/a;

    .line 28
    .line 29
    invoke-direct {v0, p1}, LN6/a;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->f:LN6/a;

    .line 33
    .line 34
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/ui/lyric/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/a;->r(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic b(Lcom/auraudio/music/ui/lyric/a;Loa/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/a;->q(Loa/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/lyric/a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/a;->s(Ljava/lang/Throwable;)V

    return-void
.end method

.method public static synthetic d(Ljava/util/List;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/ui/lyric/a;->o(Ljava/util/List;)Z

    move-result p0

    return p0
.end method

.method public static synthetic e(Lcom/auraudio/music/ui/lyric/a;Ljava/util/List;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/lyric/a;->p(Ljava/util/List;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic f(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/PlayLyricView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic g(Lcom/auraudio/music/ui/lyric/a;)LN6/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/lyric/a;->f:LN6/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic h(Lcom/auraudio/music/ui/lyric/a;)Lcom/auraudio/music/ui/lyric/a$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/lyric/a;->k:Lcom/auraudio/music/ui/lyric/a$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic o(Ljava/util/List;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-lez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    :goto_0
    return p0
.end method


# virtual methods
.method public i()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->j:Loa/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->isDisposed()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->j:Loa/c;

    .line 12
    .line 13
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->j:Loa/c;

    .line 18
    .line 19
    :cond_0
    return-void
.end method

.method public j()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->getBlLrc()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public k()LN6/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->f:LN6/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Lcom/auraudio/music/ui/lyric/PlayLyricView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    return-object v0
.end method

.method public m()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/auraudio/music/ui/lyric/SongLrc;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->f:LN6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LN6/a;->i()Ljava/util/ArrayList;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public n()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->b:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->a:Landroid/content/Context;

    .line 10
    .line 11
    const v2, 0x7f0d01e9

    .line 12
    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {v0, v2, v3}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    new-instance v2, Lcom/auraudio/music/ui/lyric/a$c;

    .line 20
    .line 21
    invoke-direct {v2, p0}, Lcom/auraudio/music/ui/lyric/a$c;-><init>(Lcom/auraudio/music/ui/lyric/a;)V

    .line 22
    .line 23
    .line 24
    const v3, 0x7f0a0513

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Landroid/widget/Button;

    .line 32
    .line 33
    invoke-virtual {v3, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    const v3, 0x7f0a0511

    .line 37
    .line 38
    .line 39
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    check-cast v3, Landroid/widget/Button;

    .line 44
    .line 45
    invoke-virtual {v3, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 46
    .line 47
    .line 48
    const v3, 0x7f0a0515

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    check-cast v3, Landroid/widget/Button;

    .line 56
    .line 57
    invoke-virtual {v3, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 58
    .line 59
    .line 60
    const v3, 0x7f0a0514

    .line 61
    .line 62
    .line 63
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    check-cast v3, Landroid/widget/Button;

    .line 68
    .line 69
    invoke-virtual {v3, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 70
    .line 71
    .line 72
    new-instance v2, Landroid/widget/PopupWindow;

    .line 73
    .line 74
    const/4 v3, -0x2

    .line 75
    invoke-direct {v2, v0, v3, v3}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;II)V

    .line 76
    .line 77
    .line 78
    const/16 v0, 0x30

    .line 79
    .line 80
    invoke-virtual {v2, v0}, Landroid/widget/PopupWindow;->setWidth(I)V

    .line 81
    .line 82
    .line 83
    const/16 v3, 0x146

    .line 84
    .line 85
    invoke-virtual {v2, v3}, Landroid/widget/PopupWindow;->setHeight(I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v2, v1}, Landroid/widget/PopupWindow;->setFocusable(Z)V

    .line 89
    .line 90
    .line 91
    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    .line 92
    .line 93
    const/4 v3, 0x0

    .line 94
    invoke-direct {v1, v3}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v2, v1}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Landroid/view/View;

    .line 105
    .line 106
    const/16 v1, 0xc4

    .line 107
    .line 108
    const/16 v3, 0x6c

    .line 109
    .line 110
    invoke-virtual {v2, p1, v0, v1, v3}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V

    .line 111
    .line 112
    .line 113
    :goto_0
    return-void
.end method

.method public final synthetic p(Ljava/util/List;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Ljava/lang/String;

    .line 16
    .line 17
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->f:LN6/a;

    .line 24
    .line 25
    invoke-virtual {p1, v0}, LN6/a;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    return-object p1

    .line 30
    :cond_1
    const/4 p1, 0x0

    .line 31
    return-object p1
.end method

.method public final synthetic q(Loa/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setBlLrc(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public final synthetic r(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    const-string v0, "OK"

    .line 8
    .line 9
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->f:LN6/a;

    .line 16
    .line 17
    invoke-virtual {p1}, LN6/a;->i()Ljava/util/ArrayList;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->h:Ljava/util/ArrayList;

    .line 22
    .line 23
    if-eqz p1, :cond_2

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    if-lez p1, :cond_2

    .line 30
    .line 31
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->k:Lcom/auraudio/music/ui/lyric/a$b;

    .line 32
    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->f:LN6/a;

    .line 36
    .line 37
    invoke-virtual {v0}, LN6/a;->h()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {p1, v0}, Lcom/auraudio/music/ui/lyric/a$b;->a(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->h:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 58
    .line 59
    const/4 v0, 0x0

    .line 60
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setBlLrc(Z)V

    .line 61
    .line 62
    .line 63
    :cond_2
    :goto_0
    return-void
.end method

.method public final synthetic s(Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setBlLrc(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public setSettingsOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->g:Landroid/widget/ImageButton;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public t(Lcom/auraudio/music/ui/lyric/a$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->k:Lcom/auraudio/music/ui/lyric/a$b;

    .line 2
    .line 3
    return-void
.end method

.method public u(Lcom/auraudio/music/ui/lyric/PlayLyricView$c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->setLyricUpdateListener(Lcom/auraudio/music/ui/lyric/PlayLyricView$c;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public v()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->H()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public w(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/a;->i()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/auraudio/music/ui/lyric/a$d;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, p0, v1}, Lcom/auraudio/music/ui/lyric/a$d;-><init>(Lcom/auraudio/music/ui/lyric/a;Lcom/auraudio/music/ui/lyric/a$a;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->i:Lcom/auraudio/music/ui/lyric/a$d;

    .line 11
    .line 12
    filled-new-array {p1, p2}, [Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {v0, p1}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public x(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->f:LN6/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LN6/a;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->f:LN6/a;

    .line 7
    .line 8
    invoke-virtual {p1}, LN6/a;->i()Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/lyric/a;->c:Lcom/auraudio/music/ui/lyric/PlayLyricView;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/lyric/PlayLyricView;->E(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public y(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/lyric/a;->i()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, LF5/e;->f()LF5/e;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p1}, LF5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/e;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LF5/e;->e()Lja/B;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {}, LF5/e;->f()LF5/e;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1, p1}, LF5/e;->h(Lcom/auraudio/music/musicinfofetchermaster/model/MusicInfo;)LF5/e;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1}, LF5/e;->b()Lja/B;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-static {v0, p1}, Lja/B;->concat(Lja/G;Lja/G;)Lja/B;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    new-instance v0, LN6/b;

    .line 33
    .line 34
    invoke-direct {v0}, LN6/b;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Lja/B;->filter(Lra/r;)Lja/B;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Lja/B;->firstElement()Lja/s;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    new-instance v0, LN6/c;

    .line 46
    .line 47
    invoke-direct {v0, p0}, LN6/c;-><init>(Lcom/auraudio/music/ui/lyric/a;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lja/s;->v0(Lra/o;)Lja/s;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance v0, LN6/d;

    .line 55
    .line 56
    invoke-direct {v0, p0}, LN6/d;-><init>(Lcom/auraudio/music/ui/lyric/a;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Lja/s;->T(Lra/g;)Lja/s;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {}, Lma/b;->c()Lja/J;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {p1, v0}, Lja/s;->O0(Lja/J;)Lja/s;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    new-instance v0, LN6/e;

    .line 72
    .line 73
    invoke-direct {v0, p0}, LN6/e;-><init>(Lcom/auraudio/music/ui/lyric/a;)V

    .line 74
    .line 75
    .line 76
    new-instance v1, LN6/f;

    .line 77
    .line 78
    invoke-direct {v1, p0}, LN6/f;-><init>(Lcom/auraudio/music/ui/lyric/a;)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0, v1}, Lja/s;->n1(Lra/g;Lra/g;)Loa/c;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    iput-object p1, p0, Lcom/auraudio/music/ui/lyric/a;->j:Loa/c;

    .line 86
    .line 87
    return-void
.end method
