.class public final LH0/i;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH0/i;->a:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
.end method

.method public static final a(II)I
    .locals 0

    .line 1
    rem-int/lit8 p1, p1, 0xa

    .line 2
    .line 3
    mul-int/lit8 p1, p1, 0x3

    .line 4
    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    shl-int/2addr p0, p1

    .line 8
    return p0
.end method

.method public static final b(Lz0/n;ILkotlin/jvm/internal/n;)LH0/h;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, v0}, Ljava/lang/Integer;->rotateLeft(II)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    sget-object v2, LH0/i;->a:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-interface {p0, v1, v2}, Lz0/n;->F(ILjava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0}, Lz0/n;->A()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    sget-object v2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 16
    .line 17
    if-ne v1, v2, :cond_0

    .line 18
    .line 19
    new-instance v1, LH0/h;

    .line 20
    .line 21
    invoke-direct {v1, p1, p2, v0}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p0, v1}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const-string p1, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl"

    .line 29
    .line 30
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    check-cast v1, LH0/h;

    .line 34
    .line 35
    invoke-virtual {v1, p2}, LH0/h;->h(Lai/f;)V

    .line 36
    .line 37
    .line 38
    :goto_0
    invoke-interface {p0}, Lz0/n;->M()V

    .line 39
    .line 40
    .line 41
    return-object v1
.end method

.method public static final c(IZLai/f;Lz0/n;)LH0/h;
    .locals 2

    .line 1
    invoke-interface {p3}, Lz0/n;->A()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    new-instance v0, LH0/h;

    .line 10
    .line 11
    invoke-direct {v0, p0, p2, p1}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p3, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    check-cast v0, LH0/h;

    .line 18
    .line 19
    invoke-virtual {v0, p2}, LH0/h;->h(Lai/f;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public static final d(Lz0/Q0;Lz0/Q0;)Z
    .locals 2

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    instance-of v0, p0, Lz0/S0;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    instance-of v0, p1, Lz0/S0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object v0, p0

    .line 12
    check-cast v0, Lz0/S0;

    .line 13
    .line 14
    invoke-virtual {v0}, Lz0/S0;->b()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    iget-object p0, v0, Lz0/S0;->c:Lz0/a;

    .line 27
    .line 28
    check-cast p1, Lz0/S0;

    .line 29
    .line 30
    iget-object p1, p1, Lz0/S0;->c:Lz0/a;

    .line 31
    .line 32
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    const/4 p0, 0x0

    .line 40
    return p0

    .line 41
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 42
    return p0
.end method
