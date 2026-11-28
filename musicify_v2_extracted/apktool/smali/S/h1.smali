.class public final LS/h1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# static fields
.field public static final a:LS/h1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LS/h1;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LS/h1;->a:LS/h1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    invoke-static {p3, p4}, LO1/a;->f(J)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 p2, 0x0

    .line 6
    if-eqz p0, :cond_0

    .line 7
    .line 8
    invoke-static {p3, p4}, LO1/a;->h(J)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move p0, p2

    .line 14
    :goto_0
    invoke-static {p3, p4}, LO1/a;->e(J)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-static {p3, p4}, LO1/a;->g(J)I

    .line 21
    .line 22
    .line 23
    move-result p2

    .line 24
    :cond_1
    new-instance p3, LI/e1;

    .line 25
    .line 26
    const/4 p4, 0x2

    .line 27
    invoke-direct {p3, p4}, LI/e1;-><init>(I)V

    .line 28
    .line 29
    .line 30
    sget-object p4, Lbi/y;->a:Lbi/y;

    .line 31
    .line 32
    invoke-interface {p1, p0, p2, p4, p3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method
