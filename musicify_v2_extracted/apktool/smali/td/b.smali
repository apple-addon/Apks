.class public Ltd/b;
.super Ltd/a;
.source "MusicApp"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ltd/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const-class p0, Ljava/beans/Transient;

    .line 5
    .line 6
    const-class p0, Ljava/beans/ConstructorProperties;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lud/k;)Lod/r;
    .locals 1

    .line 1
    iget-object p0, p1, Lud/k;->d:Lud/l;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const-class v0, Ljava/beans/ConstructorProperties;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/beans/ConstructorProperties;

    .line 12
    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-interface {p0}, Ljava/beans/ConstructorProperties;->value()[Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    array-length v0, p0

    .line 20
    iget p1, p1, Lud/k;->f:I

    .line 21
    .line 22
    if-ge p1, v0, :cond_0

    .line 23
    .line 24
    aget-object p0, p0, p1

    .line 25
    .line 26
    invoke-static {p0}, Lod/r;->a(Ljava/lang/String;)Lod/r;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return-object p0
.end method

.method public final b(Lud/g;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    const-class p0, Ljava/beans/Transient;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lud/g;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/beans/Transient;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/beans/Transient;->value()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return-object p0
.end method

.method public final c(Ljava/lang/Class;)Ltd/c;
    .locals 0

    .line 1
    const-class p0, Ljava/nio/file/Path;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    new-instance p0, Ltd/c;

    .line 10
    .line 11
    const-class p1, Ljava/nio/file/Path;

    .line 12
    .line 13
    invoke-direct {p0, p1}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 14
    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0
.end method

.method public final d(Lde/f;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    const-class p0, Ljava/beans/ConstructorProperties;

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Lde/f;->P0(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Ljava/beans/ConstructorProperties;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return-object p0
.end method
