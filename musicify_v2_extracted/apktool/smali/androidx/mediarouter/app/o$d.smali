.class public final Landroidx/mediarouter/app/o$d;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/mediarouter/app/o$d$b;,
        Landroidx/mediarouter/app/o$d$a;,
        Landroidx/mediarouter/app/o$d$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "Landroidx/recyclerview/widget/RecyclerView$D;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/mediarouter/app/o$d$b;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Landroid/view/LayoutInflater;

.field public final f:Landroid/graphics/drawable/Drawable;

.field public final g:Landroid/graphics/drawable/Drawable;

.field public final h:Landroid/graphics/drawable/Drawable;

.field public final i:Landroid/graphics/drawable/Drawable;

.field public final synthetic j:Landroidx/mediarouter/app/o;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/o;)V
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/mediarouter/app/o$d;->j:Landroidx/mediarouter/app/o;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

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
    iput-object v0, p0, Landroidx/mediarouter/app/o$d;->d:Ljava/util/ArrayList;

    .line 12
    .line 13
    iget-object v0, p1, Landroidx/mediarouter/app/o;->h:Landroid/content/Context;

    .line 14
    .line 15
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/mediarouter/app/o$d;->e:Landroid/view/LayoutInflater;

    .line 20
    .line 21
    iget-object p1, p1, Landroidx/mediarouter/app/o;->h:Landroid/content/Context;

    .line 22
    .line 23
    const v0, 0x7f0403e0

    .line 24
    .line 25
    .line 26
    invoke-static {p1, v0}, Landroidx/mediarouter/app/s;->d(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Landroidx/mediarouter/app/o$d;->f:Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    const v0, 0x7f0403e9

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v0}, Landroidx/mediarouter/app/s;->d(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Landroidx/mediarouter/app/o$d;->g:Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    const v0, 0x7f0403e6

    .line 42
    .line 43
    .line 44
    invoke-static {p1, v0}, Landroidx/mediarouter/app/s;->d(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Landroidx/mediarouter/app/o$d;->h:Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    const v0, 0x7f0403e5

    .line 51
    .line 52
    .line 53
    invoke-static {p1, v0}, Landroidx/mediarouter/app/s;->d(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iput-object p1, p0, Landroidx/mediarouter/app/o$d;->i:Landroid/graphics/drawable/Drawable;

    .line 58
    .line 59
    invoke-virtual {p0}, Landroidx/mediarouter/app/o$d;->w()V

    .line 60
    .line 61
    .line 62
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/o$d;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final f(I)I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/o$d;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/mediarouter/app/o$d$b;

    .line 8
    .line 9
    iget p0, p0, Landroidx/mediarouter/app/o$d$b;->b:I

    .line 10
    .line 11
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 5

    .line 1
    invoke-virtual {p0, p2}, Landroidx/mediarouter/app/o$d;->f(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p0, p0, Landroidx/mediarouter/app/o$d;->d:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {p0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroidx/mediarouter/app/o$d$b;

    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    if-eq v0, p2, :cond_5

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    if-eq v0, v1, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    check-cast p1, Landroidx/mediarouter/app/o$d$c;

    .line 21
    .line 22
    iget-object p0, p0, Landroidx/mediarouter/app/o$d$b;->a:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, LN4/m$g;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    iget-object v2, p1, Landroidx/mediarouter/app/o$d$c;->u:Landroid/view/View;

    .line 28
    .line 29
    invoke-virtual {v2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p1, Landroidx/mediarouter/app/o$d$c;->w:Landroid/widget/ProgressBar;

    .line 33
    .line 34
    const/4 v3, 0x4

    .line 35
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Landroidx/mediarouter/app/p;

    .line 39
    .line 40
    invoke-direct {v0, p1, p0}, Landroidx/mediarouter/app/p;-><init>(Landroidx/mediarouter/app/o$d$c;LN4/m$g;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, LN4/m$g;->d:Ljava/lang/String;

    .line 47
    .line 48
    iget-object v2, p1, Landroidx/mediarouter/app/o$d$c;->x:Landroid/widget/TextView;

    .line 49
    .line 50
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    iget-object v0, p1, Landroidx/mediarouter/app/o$d$c;->y:Landroidx/mediarouter/app/o$d;

    .line 54
    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 56
    .line 57
    .line 58
    iget-object v2, p0, LN4/m$g;->f:Landroid/net/Uri;

    .line 59
    .line 60
    if-eqz v2, :cond_1

    .line 61
    .line 62
    :try_start_0
    iget-object v3, v0, Landroidx/mediarouter/app/o$d;->j:Landroidx/mediarouter/app/o;

    .line 63
    .line 64
    iget-object v3, v3, Landroidx/mediarouter/app/o;->h:Landroid/content/Context;

    .line 65
    .line 66
    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v3, v2}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    const/4 v4, 0x0

    .line 75
    invoke-static {v3, v4}, Landroid/graphics/drawable/Drawable;->createFromStream(Ljava/io/InputStream;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 76
    .line 77
    .line 78
    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 79
    if-eqz v2, :cond_1

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :catch_0
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    :cond_1
    iget v2, p0, LN4/m$g;->n:I

    .line 86
    .line 87
    if-eq v2, p2, :cond_4

    .line 88
    .line 89
    if-eq v2, v1, :cond_3

    .line 90
    .line 91
    invoke-virtual {p0}, LN4/m$g;->e()Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    if-eqz p0, :cond_2

    .line 96
    .line 97
    iget-object p0, v0, Landroidx/mediarouter/app/o$d;->i:Landroid/graphics/drawable/Drawable;

    .line 98
    .line 99
    :goto_0
    move-object v2, p0

    .line 100
    goto :goto_1

    .line 101
    :cond_2
    iget-object p0, v0, Landroidx/mediarouter/app/o$d;->f:Landroid/graphics/drawable/Drawable;

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_3
    iget-object p0, v0, Landroidx/mediarouter/app/o$d;->h:Landroid/graphics/drawable/Drawable;

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_4
    iget-object p0, v0, Landroidx/mediarouter/app/o$d;->g:Landroid/graphics/drawable/Drawable;

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :goto_1
    iget-object p0, p1, Landroidx/mediarouter/app/o$d$c;->v:Landroid/widget/ImageView;

    .line 111
    .line 112
    invoke-virtual {p0, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 113
    .line 114
    .line 115
    :goto_2
    return-void

    .line 116
    :cond_5
    check-cast p1, Landroidx/mediarouter/app/o$d$a;

    .line 117
    .line 118
    iget-object p0, p0, Landroidx/mediarouter/app/o$d$b;->a:Ljava/lang/Object;

    .line 119
    .line 120
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    iget-object p1, p1, Landroidx/mediarouter/app/o$d$a;->u:Landroid/widget/TextView;

    .line 125
    .line 126
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 127
    .line 128
    .line 129
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Landroidx/mediarouter/app/o$d;->e:Landroid/view/LayoutInflater;

    .line 4
    .line 5
    if-eq p2, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    if-ne p2, v0, :cond_0

    .line 9
    .line 10
    const p2, 0x7f0d0454

    .line 11
    .line 12
    .line 13
    invoke-virtual {v2, p2, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance p2, Landroidx/mediarouter/app/o$d$c;

    .line 18
    .line 19
    invoke-direct {p2, p0, p1}, Landroidx/mediarouter/app/o$d$c;-><init>(Landroidx/mediarouter/app/o$d;Landroid/view/View;)V

    .line 20
    .line 21
    .line 22
    return-object p2

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    const p0, 0x7f0d0453

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, p0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance p1, Landroidx/mediarouter/app/o$d$a;

    .line 37
    .line 38
    invoke-direct {p1, p0}, Landroidx/recyclerview/widget/RecyclerView$D;-><init>(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    const p2, 0x7f0a07ef

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Landroid/widget/TextView;

    .line 49
    .line 50
    iput-object p0, p1, Landroidx/mediarouter/app/o$d$a;->u:Landroid/widget/TextView;

    .line 51
    .line 52
    return-object p1
.end method

.method public final w()V
    .locals 5

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/o$d;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroidx/mediarouter/app/o$d$b;

    .line 7
    .line 8
    iget-object v2, p0, Landroidx/mediarouter/app/o$d;->j:Landroidx/mediarouter/app/o;

    .line 9
    .line 10
    iget-object v3, v2, Landroidx/mediarouter/app/o;->h:Landroid/content/Context;

    .line 11
    .line 12
    const v4, 0x7f14070c

    .line 13
    .line 14
    .line 15
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-direct {v1, v3}, Landroidx/mediarouter/app/o$d$b;-><init>(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    iget-object v1, v2, Landroidx/mediarouter/app/o;->k:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eqz v2, :cond_0

    .line 36
    .line 37
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, LN4/m$g;

    .line 42
    .line 43
    new-instance v3, Landroidx/mediarouter/app/o$d$b;

    .line 44
    .line 45
    invoke-direct {v3, v2}, Landroidx/mediarouter/app/o$d$b;-><init>(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 53
    .line 54
    .line 55
    return-void
.end method
