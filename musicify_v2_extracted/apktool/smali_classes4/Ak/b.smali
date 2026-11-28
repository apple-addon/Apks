.class public final LAk/b;
.super LAk/h$a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAk/b$d;,
        LAk/b$a;,
        LAk/b$c;,
        LAk/b$b;,
        LAk/b$e;,
        LAk/b$f;
    }
.end annotation


# virtual methods
.method public final a(Ljava/lang/reflect/Type;)LAk/h;
    .locals 0

    .line 1
    const-class p0, Ljk/C;

    .line 2
    .line 3
    invoke-static {p1}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    sget-object p0, LAk/b$b;->a:LAk/b$b;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    const/4 p0, 0x0

    .line 17
    return-object p0
.end method

.method public final b(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;LAk/G;)LAk/h;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "LAk/G;",
            ")",
            "LAk/h<",
            "Ljk/F;",
            "*>;"
        }
    .end annotation

    .line 1
    const-class p0, Ljk/F;

    .line 2
    .line 3
    if-ne p1, p0, :cond_1

    .line 4
    .line 5
    const-class p0, LBk/w;

    .line 6
    .line 7
    invoke-static {p0, p2}, LAk/K;->h(Ljava/lang/Class;[Ljava/lang/annotation/Annotation;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    sget-object p0, LAk/b$c;->a:LAk/b$c;

    .line 14
    .line 15
    return-object p0

    .line 16
    :cond_0
    sget-object p0, LAk/b$a;->a:LAk/b$a;

    .line 17
    .line 18
    return-object p0

    .line 19
    :cond_1
    const-class p0, Ljava/lang/Void;

    .line 20
    .line 21
    if-ne p1, p0, :cond_2

    .line 22
    .line 23
    sget-object p0, LAk/b$f;->a:LAk/b$f;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_2
    invoke-static {p1}, LAk/K;->i(Ljava/lang/reflect/Type;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_3

    .line 31
    .line 32
    sget-object p0, LAk/b$e;->a:LAk/b$e;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_3
    const/4 p0, 0x0

    .line 36
    return-object p0
.end method
