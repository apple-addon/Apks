.class public final LI3/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final d:[LW3/s;

.field public static final e:[LW3/h;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:[LW3/s;

.field public final b:[LW3/s;

.field public final c:[LW3/h;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [LW3/s;

    .line 3
    .line 4
    sput-object v1, LI3/m;->d:[LW3/s;

    .line 5
    .line 6
    new-array v0, v0, [LW3/h;

    .line 7
    .line 8
    sput-object v0, LI3/m;->e:[LW3/h;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, v0, v0}, LI3/m;-><init>([LW3/s;[LW3/s;[LW3/h;)V

    return-void
.end method

.method public constructor <init>([LW3/s;[LW3/s;[LW3/h;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    .line 4
    sget-object p1, LI3/m;->d:[LW3/s;

    :cond_0
    iput-object p1, p0, LI3/m;->a:[LW3/s;

    if-nez p2, :cond_1

    .line 5
    sget-object p2, LI3/m;->d:[LW3/s;

    :cond_1
    iput-object p2, p0, LI3/m;->b:[LW3/s;

    if-nez p3, :cond_2

    .line 6
    sget-object p3, LI3/m;->e:[LW3/h;

    :cond_2
    iput-object p3, p0, LI3/m;->c:[LW3/h;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/m;->b:[LW3/s;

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

.method public b()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/m;->c:[LW3/h;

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

.method public c()Z
    .locals 1

    .line 1
    iget-object v0, p0, LI3/m;->a:[LW3/s;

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

.method public d()Ljava/lang/Iterable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LW3/s;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, La4/d;

    .line 2
    .line 3
    iget-object v1, p0, LI3/m;->b:[LW3/s;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La4/d;-><init>([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public e()Ljava/lang/Iterable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LW3/h;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, La4/d;

    .line 2
    .line 3
    iget-object v1, p0, LI3/m;->c:[LW3/h;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La4/d;-><init>([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public f()Ljava/lang/Iterable;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Iterable<",
            "LW3/s;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, La4/d;

    .line 2
    .line 3
    iget-object v1, p0, LI3/m;->a:[LW3/s;

    .line 4
    .line 5
    invoke-direct {v0, v1}, La4/d;-><init>([Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public g(LW3/s;)LI3/m;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LI3/m;->b:[LW3/s;

    .line 4
    .line 5
    invoke-static {v0, p1}, La4/c;->j([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, [LW3/s;

    .line 10
    .line 11
    new-instance v0, LI3/m;

    .line 12
    .line 13
    iget-object v1, p0, LI3/m;->a:[LW3/s;

    .line 14
    .line 15
    iget-object v2, p0, LI3/m;->c:[LW3/h;

    .line 16
    .line 17
    invoke-direct {v0, v1, p1, v2}, LI3/m;-><init>([LW3/s;[LW3/s;[LW3/h;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string v0, "Cannot pass null Serializers"

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public h(LW3/s;)LI3/m;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LI3/m;->a:[LW3/s;

    .line 4
    .line 5
    invoke-static {v0, p1}, La4/c;->j([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, [LW3/s;

    .line 10
    .line 11
    new-instance v0, LI3/m;

    .line 12
    .line 13
    iget-object v1, p0, LI3/m;->b:[LW3/s;

    .line 14
    .line 15
    iget-object v2, p0, LI3/m;->c:[LW3/h;

    .line 16
    .line 17
    invoke-direct {v0, p1, v1, v2}, LI3/m;-><init>([LW3/s;[LW3/s;[LW3/h;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string v0, "Cannot pass null Serializers"

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method

.method public i(LW3/h;)LI3/m;
    .locals 3

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LI3/m;->c:[LW3/h;

    .line 4
    .line 5
    invoke-static {v0, p1}, La4/c;->j([Ljava/lang/Object;Ljava/lang/Object;)[Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, [LW3/h;

    .line 10
    .line 11
    new-instance v0, LI3/m;

    .line 12
    .line 13
    iget-object v1, p0, LI3/m;->a:[LW3/s;

    .line 14
    .line 15
    iget-object v2, p0, LI3/m;->b:[LW3/s;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2, p1}, LI3/m;-><init>([LW3/s;[LW3/s;[LW3/h;)V

    .line 18
    .line 19
    .line 20
    return-object v0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 22
    .line 23
    const-string v0, "Cannot pass null modifier"

    .line 24
    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p1
.end method
