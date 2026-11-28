.class public final LIi/b;
.super LEi/q0;
.source "MusicApp"


# static fields
.field public static final d:LIi/b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LIi/b;

    .line 2
    .line 3
    const-string v1, "protected_and_package"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    invoke-direct {v0, v1, v2}, LEi/q0;-><init>(Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LIi/b;->d:LIi/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(LEi/q0;)Ljava/lang/Integer;
    .locals 2

    .line 1
    const-string v0, "visibility"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    const/4 v0, 0x0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object p0, LEi/p0$b;->d:LEi/p0$b;

    .line 19
    .line 20
    if-ne p1, p0, :cond_1

    .line 21
    .line 22
    const/4 p0, 0x0

    .line 23
    return-object p0

    .line 24
    :cond_1
    sget-object p0, LEi/p0;->a:Lci/c;

    .line 25
    .line 26
    sget-object p0, LEi/p0$e;->d:LEi/p0$e;

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    if-eq p1, p0, :cond_2

    .line 30
    .line 31
    sget-object p0, LEi/p0$f;->d:LEi/p0$f;

    .line 32
    .line 33
    if-ne p1, p0, :cond_3

    .line 34
    .line 35
    :cond_2
    move v0, v1

    .line 36
    :cond_3
    if-eqz v0, :cond_4

    .line 37
    .line 38
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    return-object p0

    .line 43
    :cond_4
    const/4 p0, -0x1

    .line 44
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method

.method public final s()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "protected/*protected and package*/"

    .line 2
    .line 3
    return-object p0
.end method

.method public final u()LEi/q0;
    .locals 0

    .line 1
    sget-object p0, LEi/p0$g;->d:LEi/p0$g;

    .line 2
    .line 3
    return-object p0
.end method
