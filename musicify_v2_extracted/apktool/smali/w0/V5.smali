.class public final Lw0/V5;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    const/16 v1, 0x8

    .line 5
    .line 6
    int-to-float v1, v1

    .line 7
    invoke-static {v0, v1}, LEi/k0;->b(FF)J

    .line 8
    .line 9
    .line 10
    const/16 v0, 0xc8

    .line 11
    .line 12
    int-to-float v0, v0

    .line 13
    sput v0, Lw0/V5;->a:F

    .line 14
    .line 15
    return-void
.end method

.method public static a(Lz0/n;)Lw0/d6;
    .locals 3

    .line 1
    sget v0, Lw0/c6;->a:F

    .line 2
    .line 3
    sget-object v1, Lp1/o0;->h:Lz0/E1;

    .line 4
    .line 5
    invoke-interface {p0, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, LO1/c;

    .line 10
    .line 11
    invoke-interface {v1, v0}, LO1/c;->x0(F)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-interface {p0, v0}, Lz0/n;->e(I)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-nez v1, :cond_0

    .line 24
    .line 25
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 26
    .line 27
    if-ne v2, v1, :cond_1

    .line 28
    .line 29
    :cond_0
    new-instance v2, Lw0/d6;

    .line 30
    .line 31
    invoke-direct {v2, v0}, Lw0/d6;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-interface {p0, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    check-cast v2, Lw0/d6;

    .line 38
    .line 39
    return-object v2
.end method
