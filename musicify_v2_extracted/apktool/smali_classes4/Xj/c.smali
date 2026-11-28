.class public final LXj/c;
.super LXj/f;
.source "MusicApp"


# static fields
.field public static final c:LXj/c;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LXj/c;

    .line 2
    .line 3
    sget v2, LXj/i;->c:I

    .line 4
    .line 5
    sget v6, LXj/i;->d:I

    .line 6
    .line 7
    sget-wide v3, LXj/i;->e:J

    .line 8
    .line 9
    sget-object v5, LXj/i;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v0}, LNj/i0;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v1, LXj/a;

    .line 15
    .line 16
    invoke-direct/range {v1 .. v6}, LXj/a;-><init>(IJLjava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    iput-object v1, v0, LXj/f;->b:LXj/a;

    .line 20
    .line 21
    sput-object v0, LXj/c;->c:LXj/c;

    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final close()V
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string v0, "Dispatchers.Default cannot be closed"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Dispatchers.Default"

    .line 2
    .line 3
    return-object p0
.end method

.method public final v0(ILjava/lang/String;)LNj/C;
    .locals 0

    .line 1
    invoke-static {p1}, LG/b;->f(I)V

    .line 2
    .line 3
    .line 4
    sget p2, LXj/i;->c:I

    .line 5
    .line 6
    if-lt p1, p2, :cond_0

    .line 7
    .line 8
    return-object p0

    .line 9
    :cond_0
    const/4 p2, 0x0

    .line 10
    invoke-super {p0, p1, p2}, LNj/C;->v0(ILjava/lang/String;)LNj/C;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
