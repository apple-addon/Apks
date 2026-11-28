.class public Ly5/C0$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/C0;->N2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/a<",
        "Ly4/r;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ly5/C0;


# direct methods
.method public constructor <init>(Ly5/C0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ly5/C0$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/C0$d;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ly5/C0$d;Ly4/r;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/C0$d;->e(Ly4/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ly5/C0$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/C0$d;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic f()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/C0;->S1(Ly5/C0;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic g()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/C0;->S1(Ly5/C0;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/C0$d;->h(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic e(Ly4/r;)V
    .locals 5

    .line 1
    iget-object v0, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/C0;->S1(Ly5/C0;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 12
    .line 13
    invoke-static {v0}, Ly5/C0;->l2(Ly5/C0;)LK6/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 18
    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 30
    .line 31
    invoke-static {p1}, Ly5/C0;->l2(Ly5/C0;)LK6/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1, v0}, LK6/b;->addData(Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 39
    .line 40
    invoke-static {p1}, Ly5/C0;->T1(Ly5/C0;)Landroid/widget/TextView;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    iget-object v2, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 45
    .line 46
    const v3, 0x7f1306e6

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v3}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    move-result v3

    .line 57
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    const/4 v4, 0x1

    .line 62
    new-array v4, v4, [Ljava/lang/Object;

    .line 63
    .line 64
    aput-object v3, v4, v1

    .line 65
    .line 66
    invoke-static {v2, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 74
    .line 75
    invoke-static {p1}, Ly5/C0;->U1(Ly5/C0;)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-nez p1, :cond_0

    .line 83
    .line 84
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-static {p1}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Ly4/d;

    .line 101
    .line 102
    invoke-virtual {v0}, Ly4/d;->getId()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-virtual {v2, v0}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    invoke-virtual {p1, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 111
    .line 112
    .line 113
    move-result-object p1

    .line 114
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    const v1, 0x7f080491

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-virtual {p1, v0}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    iget-object v0, p0, Ly5/C0$d;->a:Ly5/C0;

    .line 130
    .line 131
    invoke-static {v0}, Ly5/C0;->V1(Ly5/C0;)Landroid/widget/ImageView;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {p1, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 136
    .line 137
    .line 138
    :cond_0
    return-void
.end method

.method public h(Ly4/r;)V
    .locals 1

    .line 1
    new-instance v0, Ly5/D0;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Ly5/D0;-><init>(Ly5/C0$d;Ly4/r;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    new-instance p1, Ly5/E0;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Ly5/E0;-><init>(Ly5/C0$d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    new-instance v0, Ly5/F0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ly5/F0;-><init>(Ly5/C0$d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
