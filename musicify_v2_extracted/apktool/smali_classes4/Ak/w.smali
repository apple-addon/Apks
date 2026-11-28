.class public final LAk/w;
.super LAk/h$a;
.source "MusicApp"


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x18
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LAk/w$a;
    }
.end annotation

.annotation build Lorg/codehaus/mojo/animal_sniffer/IgnoreJRERequirement;
.end annotation


# virtual methods
.method public final b(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;LAk/G;)LAk/h;
    .locals 1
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
    invoke-static {p1}, LAk/K;->e(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-class v0, Ljava/util/Optional;

    .line 6
    .line 7
    if-eq p0, v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    check-cast p1, Ljava/lang/reflect/ParameterizedType;

    .line 12
    .line 13
    const/4 p0, 0x0

    .line 14
    invoke-static {p0, p1}, LAk/K;->d(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p3, p0, p2}, LAk/G;->c(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)LAk/h;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    new-instance p1, LAk/w$a;

    .line 23
    .line 24
    invoke-direct {p1, p0}, LAk/w$a;-><init>(LAk/h;)V

    .line 25
    .line 26
    .line 27
    return-object p1
.end method
