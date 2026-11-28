.class public final LK/a1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz0/J;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LK/Z0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LK/Z0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, Lz0/J;

    .line 8
    .line 9
    invoke-direct {v1, v0}, Lz0/J;-><init>(Loi/l;)V

    .line 10
    .line 11
    .line 12
    sput-object v1, LK/a1;->a:Lz0/J;

    .line 13
    .line 14
    return-void
.end method

.method public static final a(Lz0/n;)LK/X0;
    .locals 3

    .line 1
    const v0, 0x10dd5ab0

    .line 2
    .line 3
    .line 4
    invoke-interface {p0, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object v0, LK/a1;->a:Lz0/J;

    .line 8
    .line 9
    invoke-interface {p0, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, LK/Y0;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-interface {p0}, Lz0/n;->J()V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x0

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-interface {p0, v0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 33
    .line 34
    if-ne v2, v1, :cond_2

    .line 35
    .line 36
    :cond_1
    invoke-interface {v0}, LK/Y0;->a()LK/k;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-interface {p0, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_2
    check-cast v2, LK/X0;

    .line 44
    .line 45
    invoke-interface {p0}, Lz0/n;->J()V

    .line 46
    .line 47
    .line 48
    return-object v2
.end method
