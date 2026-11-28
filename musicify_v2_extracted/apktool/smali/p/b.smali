.class public abstract Lp/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/c;


# instance fields
.field public final a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lp/b;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp/b;->a:Ljava/lang/Object;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 5
    iput-object v0, p0, Lp/b;->b:Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Lp/b;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public b()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lp/b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lp/b;->a:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object v0, p0, Lp/b;->c:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {p0}, Lp/b;->o()V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public j(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lp/b;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lp/b;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lp/b;->c:Ljava/lang/Object;

    .line 11
    .line 12
    return-void
.end method

.method public l()V
    .locals 2

    .line 1
    iget-object v0, p0, Lp/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Lp/b;->c:Ljava/lang/Object;

    .line 16
    .line 17
    return-void
.end method

.method public m(Landroid/view/MenuItem;)Landroid/view/MenuItem;
    .locals 2

    .line 1
    instance-of v0, p1, Lp2/b;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, Lp2/b;

    .line 6
    .line 7
    iget-object v0, p0, Lp/b;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, LF/b0;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, LF/b0;

    .line 14
    .line 15
    invoke-direct {v0}, LF/b0;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lp/b;->b:Ljava/lang/Object;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lp/b;->b:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, LF/b0;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/view/MenuItem;

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    new-instance v0, Lp/c;

    .line 33
    .line 34
    iget-object v1, p0, Lp/b;->a:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Landroid/content/Context;

    .line 37
    .line 38
    invoke-direct {v0, v1, p1}, Lp/c;-><init>(Landroid/content/Context;Lp2/b;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lp/b;->b:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, LF/b0;

    .line 44
    .line 45
    invoke-virtual {p0, p1, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    :cond_1
    return-object v0

    .line 49
    :cond_2
    return-object p1
.end method

.method public n(Landroid/view/SubMenu;)Landroid/view/SubMenu;
    .locals 2

    .line 1
    instance-of v0, p1, Lp2/c;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    check-cast p1, Lp2/c;

    .line 6
    .line 7
    iget-object v0, p0, Lp/b;->c:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, LF/b0;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, LF/b0;

    .line 14
    .line 15
    invoke-direct {v0}, LF/b0;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lp/b;->c:Ljava/lang/Object;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lp/b;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, LF/b0;

    .line 23
    .line 24
    invoke-virtual {v0, p1}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Landroid/view/SubMenu;

    .line 29
    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    new-instance v0, Lp/g;

    .line 33
    .line 34
    iget-object v1, p0, Lp/b;->a:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v1, Landroid/content/Context;

    .line 37
    .line 38
    invoke-direct {v0, v1, p1}, Lp/g;-><init>(Landroid/content/Context;Lp2/c;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, p0, Lp/b;->c:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p0, LF/b0;

    .line 44
    .line 45
    invoke-virtual {p0, p1, v0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    :cond_1
    return-object v0

    .line 49
    :cond_2
    return-object p1
.end method

.method public abstract o()V
.end method
