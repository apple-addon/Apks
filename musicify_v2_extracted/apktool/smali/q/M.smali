.class public final Lq/M;
.super Lq/K;
.source "MusicApp"

# interfaces
.implements Lq/L;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq/M$c;,
        Lq/M$a;,
        Lq/M$b;
    }
.end annotation


# instance fields
.field public c0:Landroidx/appcompat/view/menu/b$c;


# virtual methods
.method public final d(Landroidx/appcompat/view/menu/f;Landroidx/appcompat/view/menu/h;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq/M;->c0:Landroidx/appcompat/view/menu/b$c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/view/menu/b$c;->d(Landroidx/appcompat/view/menu/f;Landroidx/appcompat/view/menu/h;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final m(Landroidx/appcompat/view/menu/f;Landroidx/appcompat/view/menu/h;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lq/M;->c0:Landroidx/appcompat/view/menu/b$c;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/appcompat/view/menu/b$c;->m(Landroidx/appcompat/view/menu/f;Landroidx/appcompat/view/menu/h;)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final q(Landroid/content/Context;Z)Lq/G;
    .locals 1

    .line 1
    new-instance v0, Lq/M$c;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lq/M$c;-><init>(Landroid/content/Context;Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, Lq/M$c;->setHoverListener(Lq/L;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method
