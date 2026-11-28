.class public LI3/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final f:[LJ3/q;

.field public static final g:[LJ3/g;

.field public static final h:[LG3/a;

.field public static final i:[LJ3/z;

.field public static final j:[LJ3/r;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:[LJ3/q;

.field public final b:[LJ3/r;

.field public final c:[LJ3/g;

.field public final d:[LG3/a;

.field public final e:[LJ3/z;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [LJ3/q;

    .line 3
    .line 4
    sput-object v1, LI3/f;->f:[LJ3/q;

    .line 5
    .line 6
    new-array v1, v0, [LJ3/g;

    .line 7
    .line 8
    sput-object v1, LI3/f;->g:[LJ3/g;

    .line 9
    .line 10
    new-array v1, v0, [LG3/a;

    .line 11
    .line 12
    sput-object v1, LI3/f;->h:[LG3/a;

    .line 13
    .line 14
    new-array v1, v0, [LJ3/z;

    .line 15
    .line 16
    sput-object v1, LI3/f;->i:[LJ3/z;

    .line 17
    .line 18
    new-instance v1, LL3/C;

    .line 19
    .line 20
    invoke-direct {v1}, LL3/C;-><init>()V

    .line 21
    .line 22
    .line 23
    const/4 v2, 0x1

    .line 24
    new-array v2, v2, [LJ3/r;

    .line 25
    .line 26
    aput-object v1, v2, v0

    .line 27
    .line 28
    sput-object v2, LI3/f;->j:[LJ3/r;

    .line 29
    .line 30
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    .line 2
    invoke-direct/range {v0 .. v5}, LI3/f;-><init>([LJ3/q;[LJ3/r;[LJ3/g;[LG3/a;[LJ3/z;)V

    return-void
.end method

.method public constructor <init>([LJ3/q;[LJ3/r;[LJ3/g;[LG3/a;[LJ3/z;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 4
    sget-object p1, LI3/f;->f:[LJ3/q;

    :cond_0
    iput-object p1, p0, LI3/f;->a:[LJ3/q;

    if-nez p2, :cond_1

    .line 5
    sget-object p2, LI3/f;->j:[LJ3/r;

    :cond_1
    iput-object p2, p0, LI3/f;->b:[LJ3/r;

    if-nez p3, :cond_2

    .line 6
    sget-object p3, LI3/f;->g:[LJ3/g;

    :cond_2
    iput-object p3, p0, LI3/f;->c:[LJ3/g;

    if-nez p4, :cond_3

    .line 7
    sget-object p4, LI3/f;->h:[LG3/a;

    :cond_3
    iput-object p4, p0, LI3/f;->d:[LG3/a;

    if-nez p5, :cond_4

    .line 8
    sget-object p5, LI3/f;->i:[LJ3/z;

    :cond_4
    iput-object p5, p0, LI3/f;->e:[LJ3/z;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Iterable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LG3/a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, La4/d;

    .line 2
    .line 3
    iget-object v1, p0, LI3/f;->d:[LG3/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La4/d;-><init>([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public b()Ljava/lang/Iterable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LJ3/g;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, La4/d;

    .line 2
    .line 3
    iget-object v1, p0, LI3/f;->c:[LJ3/g;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La4/d;-><init>([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public c()Ljava/lang/Iterable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LJ3/q;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, La4/d;

    .line 2
    .line 3
    iget-object v1, p0, LI3/f;->a:[LJ3/q;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La4/d;-><init>([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/f;->d:[LG3/a;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/f;->c:[LJ3/g;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/f;->a:[LJ3/q;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public g()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/f;->b:[LJ3/r;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public h()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/f;->e:[LJ3/z;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    if-lez v0, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    return v0
.end method

.method public i()Ljava/lang/Iterable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LJ3/r;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, La4/d;

    .line 2
    .line 3
    iget-object v1, p0, LI3/f;->b:[LJ3/r;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La4/d;-><init>([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public j()Ljava/lang/Iterable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LJ3/z;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, La4/d;

    .line 2
    .line 3
    iget-object v1, p0, LI3/f;->e:[LJ3/z;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La4/d;-><init>([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public k(LG3/a;)LI3/f;
    .locals 6

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LI3/f;->d:[LG3/a;

    .line 4
    .line 5
    invoke-static {v0, p1}, La4/c;->j([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    move-object v4, p1

    .line 10
    check-cast v4, [LG3/a;

    .line 11
    .line 12
    new-instance p1, LI3/f;

    .line 13
    .line 14
    iget-object v1, p0, LI3/f;->a:[LJ3/q;

    .line 15
    .line 16
    iget-object v2, p0, LI3/f;->b:[LJ3/r;

    .line 17
    .line 18
    iget-object v3, p0, LI3/f;->c:[LJ3/g;

    .line 19
    .line 20
    iget-object v5, p0, LI3/f;->e:[LJ3/z;

    .line 21
    .line 22
    move-object v0, p1

    .line 23
    invoke-direct/range {v0 .. v5}, LI3/f;-><init>([LJ3/q;[LJ3/r;[LJ3/g;[LG3/a;[LJ3/z;)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string v0, "Cannot pass null resolver"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public l(LJ3/q;)LI3/f;
    .locals 6

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LI3/f;->a:[LJ3/q;

    .line 4
    .line 5
    invoke-static {v0, p1}, La4/c;->j([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, [LJ3/q;

    .line 11
    .line 12
    new-instance p1, LI3/f;

    .line 13
    .line 14
    iget-object v2, p0, LI3/f;->b:[LJ3/r;

    .line 15
    .line 16
    iget-object v3, p0, LI3/f;->c:[LJ3/g;

    .line 17
    .line 18
    iget-object v4, p0, LI3/f;->d:[LG3/a;

    .line 19
    .line 20
    iget-object v5, p0, LI3/f;->e:[LJ3/z;

    .line 21
    .line 22
    move-object v0, p1

    .line 23
    invoke-direct/range {v0 .. v5}, LI3/f;-><init>([LJ3/q;[LJ3/r;[LJ3/g;[LG3/a;[LJ3/z;)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string v0, "Cannot pass null Deserializers"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public m(LJ3/r;)LI3/f;
    .locals 6

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LI3/f;->b:[LJ3/r;

    .line 4
    .line 5
    invoke-static {v0, p1}, La4/c;->j([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    move-object v2, p1

    .line 10
    check-cast v2, [LJ3/r;

    .line 11
    .line 12
    new-instance p1, LI3/f;

    .line 13
    .line 14
    iget-object v1, p0, LI3/f;->a:[LJ3/q;

    .line 15
    .line 16
    iget-object v3, p0, LI3/f;->c:[LJ3/g;

    .line 17
    .line 18
    iget-object v4, p0, LI3/f;->d:[LG3/a;

    .line 19
    .line 20
    iget-object v5, p0, LI3/f;->e:[LJ3/z;

    .line 21
    .line 22
    move-object v0, p1

    .line 23
    invoke-direct/range {v0 .. v5}, LI3/f;-><init>([LJ3/q;[LJ3/r;[LJ3/g;[LG3/a;[LJ3/z;)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string v0, "Cannot pass null KeyDeserializers"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public n(LJ3/g;)LI3/f;
    .locals 6

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LI3/f;->c:[LJ3/g;

    .line 4
    .line 5
    invoke-static {v0, p1}, La4/c;->j([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    move-object v3, p1

    .line 10
    check-cast v3, [LJ3/g;

    .line 11
    .line 12
    new-instance p1, LI3/f;

    .line 13
    .line 14
    iget-object v1, p0, LI3/f;->a:[LJ3/q;

    .line 15
    .line 16
    iget-object v2, p0, LI3/f;->b:[LJ3/r;

    .line 17
    .line 18
    iget-object v4, p0, LI3/f;->d:[LG3/a;

    .line 19
    .line 20
    iget-object v5, p0, LI3/f;->e:[LJ3/z;

    .line 21
    .line 22
    move-object v0, p1

    .line 23
    invoke-direct/range {v0 .. v5}, LI3/f;-><init>([LJ3/q;[LJ3/r;[LJ3/g;[LG3/a;[LJ3/z;)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string v0, "Cannot pass null modifier"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method

.method public o(LJ3/z;)LI3/f;
    .locals 6

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LI3/f;->e:[LJ3/z;

    .line 4
    .line 5
    invoke-static {v0, p1}, La4/c;->j([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, [LJ3/z;

    .line 11
    .line 12
    new-instance p1, LI3/f;

    .line 13
    .line 14
    iget-object v1, p0, LI3/f;->a:[LJ3/q;

    .line 15
    .line 16
    iget-object v2, p0, LI3/f;->b:[LJ3/r;

    .line 17
    .line 18
    iget-object v3, p0, LI3/f;->c:[LJ3/g;

    .line 19
    .line 20
    iget-object v4, p0, LI3/f;->d:[LG3/a;

    .line 21
    .line 22
    move-object v0, p1

    .line 23
    invoke-direct/range {v0 .. v5}, LI3/f;-><init>([LJ3/q;[LJ3/r;[LJ3/g;[LG3/a;[LJ3/z;)V

    .line 24
    .line 25
    .line 26
    return-object p1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 28
    .line 29
    const-string v0, "Cannot pass null resolver"

    .line 30
    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method
