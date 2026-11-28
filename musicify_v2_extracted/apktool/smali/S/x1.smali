.class public final LS/x1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LS/L;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LS/L;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LS/L;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LS/x1;->a:LS/L;

    .line 8
    .line 9
    return-void
.end method

.method public static a(FFI)LS/K;
    .locals 3

    .line 1
    and-int/lit8 v0, p2, 0x1

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    int-to-float p0, v1

    .line 7
    :cond_0
    int-to-float v0, v1

    .line 8
    int-to-float v2, v1

    .line 9
    and-int/lit8 p2, p2, 0x8

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    int-to-float p1, v1

    .line 14
    :cond_1
    new-instance p2, LS/K;

    .line 15
    .line 16
    invoke-direct {p2, p0, v0, v2, p1}, LS/K;-><init>(FFFF)V

    .line 17
    .line 18
    .line 19
    return-object p2
.end method

.method public static final b(LS/t1;Lz0/n;)LS/m0;
    .locals 2

    .line 1
    new-instance v0, LS/m0;

    .line 2
    .line 3
    sget-object v1, Lp1/o0;->h:Lz0/E1;

    .line 4
    .line 5
    invoke-interface {p1, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LO1/c;

    .line 10
    .line 11
    invoke-direct {v0, p0, p1}, LS/m0;-><init>(LS/t1;LO1/c;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
