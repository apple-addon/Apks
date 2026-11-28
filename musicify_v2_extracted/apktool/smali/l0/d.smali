.class public final Ll0/d;
.super Ll0/h1;
.source "MusicApp"


# virtual methods
.method public final a(Landroid/view/KeyEvent;Ll0/m1;Ll0/l1;Lm0/q;LK/b0;Lp1/a1;ZZLI/s0;)Z
    .locals 2

    .line 1
    invoke-static {p1}, Lg1/c;->j(Landroid/view/KeyEvent;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    const/16 v0, 0x101

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/InputEvent;->isFromSource(I)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-static {p1}, LBj/a;->i(Landroid/view/KeyEvent;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-static {p1}, LW/K;->f(Landroid/view/KeyEvent;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 29
    .line 30
    iget-object v1, p4, Lm0/q;->l:Lz0/C0;

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-super/range {p0 .. p9}, Ll0/h1;->a(Landroid/view/KeyEvent;Ll0/m1;Ll0/l1;Lm0/q;LK/b0;Lp1/a1;ZZLI/s0;)Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    return p0
.end method
