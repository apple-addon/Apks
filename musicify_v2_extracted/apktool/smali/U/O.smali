.class public final LU/O;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LU/z;


# direct methods
.method static constructor <clinit>()V
    .locals 19

    .line 1
    new-instance v5, LU/O$a;

    .line 2
    .line 3
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v12, Lbi/x;->a:Lbi/x;

    .line 7
    .line 8
    sget-object v16, LO/D0;->Vertical:LO/D0;

    .line 9
    .line 10
    sget-object v0, Lei/f;->a:Lei/f;

    .line 11
    .line 12
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 13
    .line 14
    .line 15
    move-result-object v8

    .line 16
    invoke-static {}, Lg1/c;->b()LO1/d;

    .line 17
    .line 18
    .line 19
    move-result-object v9

    .line 20
    const/16 v0, 0xf

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-static {v1, v1, v0}, LO1/b;->b(III)J

    .line 24
    .line 25
    .line 26
    move-result-wide v10

    .line 27
    new-instance v0, LU/z;

    .line 28
    .line 29
    const/4 v15, 0x0

    .line 30
    const/16 v17, 0x0

    .line 31
    .line 32
    const/4 v1, 0x0

    .line 33
    const/4 v2, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    const/4 v4, 0x0

    .line 36
    const/4 v6, 0x0

    .line 37
    const/4 v7, 0x0

    .line 38
    const/4 v13, 0x0

    .line 39
    const/4 v14, 0x0

    .line 40
    const/16 v18, 0x0

    .line 41
    .line 42
    invoke-direct/range {v0 .. v18}, LU/z;-><init>(LU/A;IZFLm1/b0;FZLNj/G;LO1/c;JLjava/util/List;IIILO/D0;II)V

    .line 43
    .line 44
    .line 45
    sput-object v0, LU/O;->a:LU/z;

    .line 46
    .line 47
    return-void
.end method

.method public static final a(ILz0/n;I)LU/L;
    .locals 4

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    move p0, v0

    .line 7
    :cond_0
    new-array p2, v0, [Ljava/lang/Object;

    .line 8
    .line 9
    sget-object v1, LU/L;->x:LL0/u;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Lz0/n;->e(I)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-interface {p1, v0}, Lz0/n;->e(I)Z

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    or-int/2addr v2, v3

    .line 20
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    if-nez v2, :cond_1

    .line 25
    .line 26
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 27
    .line 28
    if-ne v3, v2, :cond_2

    .line 29
    .line 30
    :cond_1
    new-instance v3, LU/N;

    .line 31
    .line 32
    invoke-direct {v3, p0}, LU/N;-><init>(I)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    check-cast v3, Loi/a;

    .line 39
    .line 40
    invoke-static {p2, v1, v3, p1, v0}, LL0/d;->b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    check-cast p0, LU/L;

    .line 45
    .line 46
    return-object p0
.end method
