.class public final LV/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LV/H;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    new-instance v5, LV/c0$a;

    .line 2
    .line 3
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v13, Lbi/x;->a:Lbi/x;

    .line 7
    .line 8
    sget-object v17, LO/D0;->Vertical:LO/D0;

    .line 9
    .line 10
    invoke-static {}, Lg1/c;->b()LO1/d;

    .line 11
    .line 12
    .line 13
    move-result-object v9

    .line 14
    sget-object v0, Lei/f;->a:Lei/f;

    .line 15
    .line 16
    invoke-static {v0}, LNj/H;->a(Lei/e;)LUj/d;

    .line 17
    .line 18
    .line 19
    move-result-object v8

    .line 20
    new-instance v0, LV/H;

    .line 21
    .line 22
    new-instance v11, LCk/J;

    .line 23
    .line 24
    const/4 v1, 0x4

    .line 25
    invoke-direct {v11, v1}, LCk/J;-><init>(I)V

    .line 26
    .line 27
    .line 28
    new-instance v12, LSb/A2;

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    invoke-direct {v12, v1}, LSb/A2;-><init>(I)V

    .line 32
    .line 33
    .line 34
    const/4 v15, 0x0

    .line 35
    const/16 v16, 0x0

    .line 36
    .line 37
    const/4 v1, 0x0

    .line 38
    const/4 v2, 0x0

    .line 39
    const/4 v3, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    const/4 v6, 0x0

    .line 42
    const/4 v7, 0x0

    .line 43
    const/4 v10, 0x0

    .line 44
    const/4 v14, 0x0

    .line 45
    const/16 v18, 0x0

    .line 46
    .line 47
    const/16 v19, 0x0

    .line 48
    .line 49
    invoke-direct/range {v0 .. v19}, LV/H;-><init>(LV/J;IZFLm1/b0;FZLNj/G;LO1/c;ILoi/l;Loi/l;Ljava/util/List;IIILO/D0;II)V

    .line 50
    .line 51
    .line 52
    sput-object v0, LV/c0;->a:LV/H;

    .line 53
    .line 54
    return-void
.end method

.method public static final a(Lz0/n;)LV/Z;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    sget-object v2, LV/Z;->w:LL0/u;

    .line 5
    .line 6
    invoke-interface {p0, v0}, Lz0/n;->e(I)Z

    .line 7
    .line 8
    .line 9
    move-result v3

    .line 10
    invoke-interface {p0, v0}, Lz0/n;->e(I)Z

    .line 11
    .line 12
    .line 13
    move-result v4

    .line 14
    or-int/2addr v3, v4

    .line 15
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 22
    .line 23
    if-ne v4, v3, :cond_1

    .line 24
    .line 25
    :cond_0
    new-instance v4, LV/b0;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct {v4, v3}, LV/b0;-><init>(I)V

    .line 29
    .line 30
    .line 31
    invoke-interface {p0, v4}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    check-cast v4, Loi/a;

    .line 35
    .line 36
    invoke-static {v1, v2, v4, p0, v0}, LL0/d;->b([Ljava/lang/Object;LL0/u;Loi/a;Lz0/n;I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    check-cast p0, LV/Z;

    .line 41
    .line 42
    return-object p0
.end method
