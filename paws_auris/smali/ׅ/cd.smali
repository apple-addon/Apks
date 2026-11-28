.class public abstract Lׅ/cd;
.super Lׅ/vh0;
.source "_"

# interfaces
.implements Lׅ/z61;
.implements Lׅ/b71;
.implements Lׅ/d71;
.implements Lׅ/a71;


# instance fields
.field public final C:I

.field public O:Landroid/database/Cursor;

.field public c:I

.field public o:J

.field public p:Lׅ/em0;

.field public О:Lׅ/t8;

.field public final С:Lcom/auris/widget/list/PowerList;

.field public final о:Lׅ/mg1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/e72;Lcom/auris/widget/list/PowerList;I)V
    .locals 1

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/e4;-><init>(Landroid/content/Context;Lׅ/e72;)V

    .line 2
    .line 3
    .line 4
    instance-of p2, p1, Landroid/app/Application;

    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p2, p1

    .line 14
    :goto_0
    const-string v0, "RestLibrary"

    .line 15
    .line 16
    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Lׅ/mg1;

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    iput-object p2, p0, Lׅ/cd;->о:Lׅ/mg1;

    .line 25
    .line 26
    iput-object p3, p0, Lׅ/cd;->С:Lcom/auris/widget/list/PowerList;

    .line 27
    .line 28
    if-eqz p4, :cond_1

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    sget-object p2, Lׅ/rx1;->А:Landroid/util/TypedValue;

    .line 35
    .line 36
    const/4 p3, 0x1

    .line 37
    invoke-virtual {p1, p4, p2, p3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    .line 38
    .line 39
    .line 40
    iget p1, p2, Landroid/util/TypedValue;->resourceId:I

    .line 41
    .line 42
    iput p1, p0, Lׅ/cd;->C:I

    .line 43
    .line 44
    :cond_1
    return-void

    .line 45
    :cond_2
    new-instance p1, Ljava/lang/AssertionError;

    .line 46
    .line 47
    invoke-direct {p1}, Ljava/lang/AssertionError;-><init>()V

    .line 48
    .line 49
    .line 50
    throw p1
.end method


# virtual methods
.method public final A()V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cd;->p:Lׅ/em0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lׅ/cd;->a(Lׅ/em0;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lׅ/cd;->p:Lׅ/em0;

    .line 10
    .line 11
    :cond_0
    return-void
.end method

.method public final B([J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    invoke-static {p1, v0}, Lׅ/e4;->C([JLandroid/database/Cursor;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public a(Lׅ/em0;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lׅ/f71;->y()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Lׅ/em0;->А()Landroid/database/Cursor;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {p0, v1}, Lׅ/f71;->p(I)V

    .line 20
    .line 21
    .line 22
    iput-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 23
    .line 24
    iget-object v0, p0, Lׅ/vh0;->р:Lׅ/em0;

    .line 25
    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    if-eq p1, v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0}, Lׅ/em0;->A()V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    iput-object v0, p0, Lׅ/vh0;->р:Lׅ/em0;

    .line 35
    .line 36
    :cond_1
    iput-object p1, p0, Lׅ/vh0;->р:Lׅ/em0;

    .line 37
    .line 38
    invoke-virtual {p0}, Lׅ/cd;->f()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lׅ/f71;->К()V

    .line 42
    .line 43
    .line 44
    :cond_2
    iget v0, p0, Lׅ/cd;->c:I

    .line 45
    .line 46
    if-lez v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0, p1}, Lׅ/cd;->g(Lׅ/em0;)V

    .line 49
    .line 50
    .line 51
    iget p1, p0, Lׅ/cd;->c:I

    .line 52
    .line 53
    add-int/lit8 p1, p1, -0x1

    .line 54
    .line 55
    iput p1, p0, Lׅ/cd;->c:I

    .line 56
    .line 57
    :cond_3
    return-void
.end method

.method public b(Lׅ/fs;)Lׅ/j01;
    .locals 0

    .line 1
    invoke-virtual {p1}, Lׅ/fs;->В()Lׅ/oc;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final c(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0d0265

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/auris/widget/base/BusActionButton;

    .line 9
    .line 10
    iget-object v0, p1, Lcom/auris/widget/base/BusActionButton;->z0:Lcom/auris/widget/base/BusActionBehavior;

    .line 11
    .line 12
    const-string v1, "audio_tweaks"

    .line 13
    .line 14
    iput-object v1, v0, Lcom/auris/widget/base/BusActionBehavior;->P:Ljava/lang/String;

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p1, v0}, Lcom/auris/widget/base/BusActionButton;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    new-instance v0, Lׅ/bd;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-direct {v0, v1, p0}, Lׅ/bd;-><init>(ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public abstract d()J
.end method

.method public abstract e(I)Ljava/lang/String;
.end method

.method public f()V
    .locals 0

    .line 1
    return-void
.end method

.method public g(Lׅ/em0;)V
    .locals 5

    .line 1
    iget v0, p1, Lׅ/em0;->Р:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    iget-wide v1, p1, Lׅ/em0;->H:J

    .line 7
    .line 8
    iget-wide v3, p0, Lׅ/cd;->o:J

    .line 9
    .line 10
    cmp-long p1, v1, v3

    .line 11
    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    add-int/lit8 v0, v0, -0x1

    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    iget-object v0, p0, Lׅ/cd;->С:Lcom/auris/widget/list/PowerList;

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/auris/widget/list/PowerList;->A(I)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public o(I)I
    .locals 1

    .line 1
    const/4 v0, -0x4

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    const p1, 0x7f04006a

    .line 5
    .line 6
    .line 7
    return p1

    .line 8
    :cond_0
    invoke-super {p0, p1}, Lׅ/e4;->o(I)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final В(JIIIZ)I
    .locals 7

    .line 1
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    move-wide v1, p1

    .line 4
    move v3, p3

    .line 5
    move v4, p4

    .line 6
    move v5, p5

    .line 7
    move v6, p6

    .line 8
    invoke-static/range {v0 .. v6}, Lׅ/l2;->g(Landroid/database/Cursor;JIIIZ)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final С()V
    .locals 4

    .line 1
    iget-object v0, p0, Lׅ/cd;->p:Lׅ/em0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Lׅ/em0;->A()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lׅ/cd;->p:Lׅ/em0;

    .line 12
    .line 13
    :cond_0
    iget-object v0, p0, Lׅ/e4;->P:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v0, Landroid/content/Context;

    .line 16
    .line 17
    iget-object v1, p0, Lׅ/cd;->О:Lׅ/t8;

    .line 18
    .line 19
    if-nez v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "__Executors"

    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Lׅ/p20;

    .line 32
    .line 33
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v2, "__DataAPI"

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lׅ/fs;

    .line 44
    .line 45
    new-instance v2, Lׅ/t8;

    .line 46
    .line 47
    const/4 v3, 0x2

    .line 48
    invoke-direct {v2, v3, p0}, Lׅ/t8;-><init>(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0, v0}, Lׅ/cd;->b(Lׅ/fs;)Lׅ/j01;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0, v2}, Lׅ/j01;->А(Lׅ/j01;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, v1, Lׅ/p20;->В:Lׅ/gd;

    .line 59
    .line 60
    invoke-virtual {v2, v0}, Lׅ/j01;->y(Lׅ/l20;)V

    .line 61
    .line 62
    .line 63
    iput-object v2, p0, Lׅ/cd;->О:Lׅ/t8;

    .line 64
    .line 65
    move-object v1, v2

    .line 66
    goto :goto_0

    .line 67
    :cond_1
    invoke-virtual {v1}, Lׅ/j01;->В()V

    .line 68
    .line 69
    .line 70
    :goto_0
    invoke-virtual {p0}, Lׅ/cd;->с()Lׅ/em0;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {p0}, Lׅ/cd;->d()J

    .line 75
    .line 76
    .line 77
    move-result-wide v2

    .line 78
    iput-wide v2, p0, Lׅ/cd;->o:J

    .line 79
    .line 80
    iput-wide v2, v0, Lׅ/em0;->H:J

    .line 81
    .line 82
    invoke-virtual {v1, v0}, Lׅ/j01;->х(Ljava/lang/Object;)Lׅ/j01;

    .line 83
    .line 84
    .line 85
    return-void
.end method

.method public р()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 3
    .line 4
    iget-object v1, p0, Lׅ/vh0;->р:Lׅ/em0;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Lׅ/em0;->A()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/vh0;->р:Lׅ/em0;

    .line 12
    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    invoke-virtual {p0, v1}, Lׅ/f71;->p(I)V

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lׅ/cd;->p:Lׅ/em0;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v1}, Lׅ/em0;->A()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lׅ/cd;->p:Lׅ/em0;

    .line 25
    .line 26
    :cond_1
    return-void
.end method

.method public abstract с()Lׅ/em0;
.end method

.method public х(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/cd;->O:Landroid/database/Cursor;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-interface {v0, p1}, Landroid/database/Cursor;->moveToPosition(I)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-interface {v0, p1}, Landroid/database/Cursor;->getLong(I)J

    .line 13
    .line 14
    .line 15
    move-result-wide v0

    .line 16
    return-wide v0

    .line 17
    :cond_0
    const-wide/16 v0, 0x0

    .line 18
    .line 19
    return-wide v0
.end method
