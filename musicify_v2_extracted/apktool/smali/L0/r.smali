.class public final LL0/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LL0/n;
.implements Lk5/e;


# instance fields
.field public final synthetic a:LL0/o;

.field public b:Landroidx/lifecycle/D;

.field public c:Lk5/d;


# direct methods
.method public constructor <init>(LL0/o;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL0/r;->a:LL0/o;

    .line 5
    .line 6
    const-string v0, "androidx.savedstate.SavedStateRegistry"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, LL0/o;->d(Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    instance-of v2, v1, Landroid/os/Bundle;

    .line 13
    .line 14
    if-eqz v2, :cond_0

    .line 15
    .line 16
    check-cast v1, Landroid/os/Bundle;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v1, 0x0

    .line 20
    :goto_0
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-object v2, p0, LL0/r;->c:Lk5/d;

    .line 23
    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    new-instance v2, Lm5/b;

    .line 27
    .line 28
    new-instance v3, LI/x0;

    .line 29
    .line 30
    const/16 v4, 0x9

    .line 31
    .line 32
    invoke-direct {v3, p0, v4}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-direct {v2, p0, v3}, Lm5/b;-><init>(Lk5/e;LI/x0;)V

    .line 36
    .line 37
    .line 38
    new-instance v3, Lk5/d;

    .line 39
    .line 40
    invoke-direct {v3, v2}, Lk5/d;-><init>(Lm5/b;)V

    .line 41
    .line 42
    .line 43
    iput-object v3, p0, LL0/r;->c:Lk5/d;

    .line 44
    .line 45
    invoke-virtual {v3, v1}, Lk5/d;->a(Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    :cond_1
    new-instance v1, LCk/D;

    .line 49
    .line 50
    const/4 v2, 0x1

    .line 51
    invoke-direct {v1, p0, v2}, LCk/D;-><init>(Ljava/lang/Object;I)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0, v1}, LL0/o;->b(Ljava/lang/String;Loi/a;)LL0/n$a;

    .line 55
    .line 56
    .line 57
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LL0/r;->a:LL0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LL0/o;->a(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final b(Ljava/lang/String;Loi/a;)LL0/n$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Loi/a<",
            "+",
            "Ljava/lang/Object;",
            ">;)",
            "LL0/n$a;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LL0/r;->a:LL0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LL0/o;->b(Ljava/lang/String;Loi/a;)LL0/n$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final c()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LL0/r;->a:LL0/o;

    .line 2
    .line 3
    invoke-virtual {p0}, LL0/o;->c()Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final d(Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LL0/r;->a:LL0/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LL0/o;->d(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getLifecycle()Landroidx/lifecycle/u;
    .locals 2

    .line 1
    iget-object v0, p0, LL0/r;->b:Landroidx/lifecycle/D;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Landroidx/lifecycle/D;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, p0, v1}, Landroidx/lifecycle/D;-><init>(Landroidx/lifecycle/C;Z)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LL0/r;->b:Landroidx/lifecycle/D;

    .line 12
    .line 13
    :cond_0
    return-object v0
.end method

.method public final getSavedStateRegistry()Lk5/c;
    .locals 3

    .line 1
    iget-object v0, p0, LL0/r;->c:Lk5/d;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lm5/b;

    .line 6
    .line 7
    new-instance v1, LI/x0;

    .line 8
    .line 9
    const/16 v2, 0x9

    .line 10
    .line 11
    invoke-direct {v1, p0, v2}, LI/x0;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, p0, v1}, Lm5/b;-><init>(Lk5/e;LI/x0;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lk5/d;

    .line 18
    .line 19
    invoke-direct {v1, v0}, Lk5/d;-><init>(Lm5/b;)V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, LL0/r;->c:Lk5/d;

    .line 23
    .line 24
    const/4 p0, 0x0

    .line 25
    invoke-virtual {v1, p0}, Lk5/d;->a(Landroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    move-object v0, v1

    .line 29
    :cond_0
    iget-object p0, v0, Lk5/d;->b:Lk5/c;

    .line 30
    .line 31
    return-object p0
.end method
