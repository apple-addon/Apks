.class public LL4/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/lang/String; = "chart"

.field public static final b:Ljava/lang/String; = "title"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final A(Landroid/content/Context;LN4/g;LO4/e;)Landroid/content/Intent;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0}, LL4/a;->B(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;)Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final B(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/q;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, LM4/q;-><init>(LN4/g;LO4/e;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final C(Landroid/content/Context;LN4/g;LO4/e;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/q;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, LM4/q;-><init>(LN4/g;LO4/e;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public static final D(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;)Landroid/content/Intent;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3, v0}, LL4/a;->E(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final E(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/r;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, LM4/r;-><init>(LN4/g;LO4/e;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p3}, LM4/r;->b0(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string p1, "chart"

    .line 20
    .line 21
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 22
    .line 23
    .line 24
    const-string p0, "title"

    .line 25
    .line 26
    invoke-virtual {v0, p0, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 27
    .line 28
    .line 29
    return-object v0
.end method

.method public static final F(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/r;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, LM4/r;-><init>(LN4/g;LO4/e;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, p3}, LM4/r;->b0(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 13
    .line 14
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 15
    .line 16
    .line 17
    return-object p1
.end method

.method public static a(LN4/b;I)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, LN4/b;->d()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    :goto_0
    if-ge v2, p1, :cond_1

    .line 10
    .line 11
    if-eqz v3, :cond_1

    .line 12
    .line 13
    invoke-virtual {p0, v2}, LN4/b;->h(I)[D

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    array-length v3, v3

    .line 18
    invoke-virtual {p0, v2}, LN4/b;->g(I)[Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    array-length v4, v4

    .line 23
    if-ne v3, v4, :cond_0

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const/4 v3, 0x0

    .line 28
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return v3
.end method

.method public static b(LN4/a;LO4/b;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LN4/a;->e()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-virtual {p1}, LO4/b;->q()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-ne p0, p1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string p1, "Dataset and renderer should be not null and the dataset number of items should be equal to the number of series renderers"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public static c(LN4/b;LO4/b;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, LO4/b;->q()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, LL4/a;->a(LN4/b;I)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string p1, "Titles and values should be not null and the dataset number of items should be equal to the number of series renderers"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public static d(LN4/g;LO4/e;)V
    .locals 0

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, LN4/g;->g()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-virtual {p1}, LO4/b;->q()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-ne p0, p1, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 17
    .line 18
    const-string p1, "Dataset and renderer should be not null and should have the same number of series"

    .line 19
    .line 20
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p0
.end method

.method public static final e(Landroid/content/Context;LN4/g;LO4/e;LM4/b$a;)Landroid/content/Intent;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3, v0}, LL4/a;->f(Landroid/content/Context;LN4/g;LO4/e;LM4/b$a;Ljava/lang/String;)Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final f(Landroid/content/Context;LN4/g;LO4/e;LM4/b$a;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/b;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2, p3}, LM4/b;-><init>(LN4/g;LO4/e;LM4/b$a;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final g(Landroid/content/Context;LN4/g;LO4/e;LM4/b$a;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/b;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2, p3}, LM4/b;-><init>(LN4/g;LO4/e;LM4/b$a;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public static final h(Landroid/content/Context;LN4/g;LO4/e;)Landroid/content/Intent;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0}, LL4/a;->i(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;)Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final i(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/c;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, LM4/c;-><init>(LN4/g;LO4/e;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final j(Landroid/content/Context;LN4/g;LO4/e;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/c;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, LM4/c;-><init>(LN4/g;LO4/e;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public static final k(Landroid/content/Context;LN4/g;LO4/e;[LM4/e$a;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/e;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2, p3}, LM4/e;-><init>(LN4/g;LO4/e;[LM4/e$a;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final l(Landroid/content/Context;LN4/g;LO4/e;[LM4/e$a;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/e;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2, p3}, LM4/e;-><init>(LN4/g;LO4/e;[LM4/e$a;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public static final m(Landroid/content/Context;LN4/g;LO4/e;F)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/f;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2, p3}, LM4/f;-><init>(LN4/g;LO4/e;F)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public static final n(Landroid/content/Context;LN4/g;LO4/e;F)Landroid/content/Intent;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {p0, p1, p2, p3, v0}, LL4/a;->o(Landroid/content/Context;LN4/g;LO4/e;FLjava/lang/String;)Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final o(Landroid/content/Context;LN4/g;LO4/e;FLjava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/f;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2, p3}, LM4/f;-><init>(LN4/g;LO4/e;F)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final p(Landroid/content/Context;LN4/a;LO4/c;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->b(LN4/a;LO4/b;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/g;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, LM4/g;-><init>(LN4/a;LO4/c;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final q(Landroid/content/Context;LN4/a;LO4/c;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->b(LN4/a;LO4/b;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/g;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, LM4/g;-><init>(LN4/a;LO4/c;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public static final r(Landroid/content/Context;LN4/b;LO4/b;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->c(LN4/b;LO4/b;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/h;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, LM4/h;-><init>(LN4/b;LO4/b;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final s(Landroid/content/Context;LN4/b;LO4/b;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->c(LN4/b;LO4/b;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/h;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, LM4/h;-><init>(LN4/b;LO4/b;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public static final t(Landroid/content/Context;LN4/g;LO4/e;)Landroid/content/Intent;
    .locals 1

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    invoke-static {p0, p1, p2, v0}, LL4/a;->u(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;)Landroid/content/Intent;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final u(Landroid/content/Context;LN4/g;LO4/e;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/i;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, LM4/i;-><init>(LN4/g;LO4/e;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final v(Landroid/content/Context;LN4/g;LO4/e;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/i;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, LM4/i;-><init>(LN4/g;LO4/e;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public static final w(Landroid/content/Context;LN4/a;LO4/b;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->b(LN4/a;LO4/b;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/j;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2}, LM4/j;-><init>(LN4/a;LO4/b;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final x(Landroid/content/Context;LN4/a;LO4/b;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->b(LN4/a;LO4/b;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/j;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2}, LM4/j;-><init>(LN4/a;LO4/b;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public static final y(Landroid/content/Context;LN4/g;LO4/e;LM4/b$a;Ljava/lang/String;)Landroid/content/Intent;
    .locals 2

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/content/Intent;

    .line 5
    .line 6
    const-class v1, Lcom/auraudio/music/achart/GraphicalActivity;

    .line 7
    .line 8
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LM4/n;

    .line 12
    .line 13
    invoke-direct {p0, p1, p2, p3}, LM4/n;-><init>(LN4/g;LO4/e;LM4/b$a;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "chart"

    .line 17
    .line 18
    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string p0, "title"

    .line 22
    .line 23
    invoke-virtual {v0, p0, p4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 24
    .line 25
    .line 26
    return-object v0
.end method

.method public static final z(Landroid/content/Context;LN4/g;LO4/e;LM4/b$a;)Lcom/auraudio/music/achart/GraphicalView;
    .locals 1

    .line 1
    invoke-static {p1, p2}, LL4/a;->d(LN4/g;LO4/e;)V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM4/n;

    .line 5
    .line 6
    invoke-direct {v0, p1, p2, p3}, LM4/n;-><init>(LN4/g;LO4/e;LM4/b$a;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, Lcom/auraudio/music/achart/GraphicalView;

    .line 10
    .line 11
    invoke-direct {p1, p0, v0}, Lcom/auraudio/music/achart/GraphicalView;-><init>(Landroid/content/Context;LM4/a;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method
