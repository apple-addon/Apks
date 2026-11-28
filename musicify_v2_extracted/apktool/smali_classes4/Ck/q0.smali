.class public final LCk/q0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LCk/n;
.implements LS1/S;
.implements LVe/b;
.implements LJ0/f;


# instance fields
.field public final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    new-instance v0, LJ0/d;

    invoke-direct {v0}, LJ0/d;-><init>()V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object v0, p0, LCk/q0;->a:Ljava/lang/Object;

    .line 5
    iget-boolean p0, v0, LJ0/d;->b:Z

    if-eqz p0, :cond_0

    return-void

    .line 6
    :cond_0
    iget-boolean p0, v0, LJ0/d;->c:Z

    if-eqz p0, :cond_1

    .line 7
    const-string p0, "ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?"

    .line 8
    invoke-static {p0}, LK0/a;->a(Ljava/lang/String;)V

    .line 9
    :cond_1
    invoke-virtual {v0}, LJ0/d;->a()V

    const/4 p0, 0x1

    .line 10
    iput-boolean p0, v0, LJ0/d;->c:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LCk/q0;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public U(FLI/l0;LCk/T;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/q0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LU/L;

    .line 4
    .line 5
    invoke-static {p0, p1, p2, p3}, LD1/c;->c(LO/e1;FLI/E;Lgi/c;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public a(LO1/k;JLO1/n;J)J
    .locals 7

    .line 1
    iget-object p0, p0, LCk/q0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, Loi/a;

    .line 4
    .line 5
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LO1/j;

    .line 10
    .line 11
    iget-wide v0, p0, LO1/j;->a:J

    .line 12
    .line 13
    iget p0, p1, LO1/k;->a:I

    .line 14
    .line 15
    const/16 v2, 0x20

    .line 16
    .line 17
    shr-long v3, v0, v2

    .line 18
    .line 19
    long-to-int v3, v3

    .line 20
    add-int/2addr p0, v3

    .line 21
    shr-long v3, p5, v2

    .line 22
    .line 23
    long-to-int v3, v3

    .line 24
    shr-long v4, p2, v2

    .line 25
    .line 26
    long-to-int v4, v4

    .line 27
    sget-object v5, LO1/n;->Ltr:LO1/n;

    .line 28
    .line 29
    const/4 v6, 0x1

    .line 30
    if-ne p4, v5, :cond_0

    .line 31
    .line 32
    move p4, v6

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p4, 0x0

    .line 35
    :goto_0
    invoke-static {p0, v3, v4, p4}, Lcom/apple/android/music/library3/librarypin/q;->f(IIIZ)I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    const-wide v3, 0xffffffffL

    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    and-long/2addr v0, v3

    .line 45
    long-to-int p4, v0

    .line 46
    iget p1, p1, LO1/k;->b:I

    .line 47
    .line 48
    add-int/2addr p1, p4

    .line 49
    and-long p4, p5, v3

    .line 50
    .line 51
    long-to-int p4, p4

    .line 52
    and-long/2addr p2, v3

    .line 53
    long-to-int p2, p2

    .line 54
    invoke-static {p1, p4, p2, v6}, Lcom/apple/android/music/library3/librarypin/q;->f(IIIZ)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    int-to-long p2, p0

    .line 59
    shl-long/2addr p2, v2

    .line 60
    int-to-long p0, p1

    .line 61
    and-long/2addr p0, v3

    .line 62
    or-long/2addr p0, p2

    .line 63
    return-wide p0
.end method

.method public b(Ljava/lang/Object;)Ljava/lang/String;
    .locals 6

    .line 1
    new-instance v1, Ljava/io/StringWriter;

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/io/StringWriter;-><init>()V

    .line 4
    .line 5
    .line 6
    :try_start_0
    new-instance v0, LKg/e;

    .line 7
    .line 8
    iget-object p0, p0, LCk/q0;->a:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LKg/d;

    .line 11
    .line 12
    iget-object v2, p0, LKg/d;->a:Ljava/util/HashMap;

    .line 13
    .line 14
    iget-object v3, p0, LKg/d;->b:Ljava/util/HashMap;

    .line 15
    .line 16
    iget-object v4, p0, LKg/d;->c:LKg/a;

    .line 17
    .line 18
    iget-boolean v5, p0, LKg/d;->d:Z

    .line 19
    .line 20
    invoke-direct/range {v0 .. v5}, LKg/e;-><init>(Ljava/io/Writer;Ljava/util/HashMap;Ljava/util/HashMap;LKg/a;Z)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, LKg/e;->h(Ljava/lang/Object;)LKg/e;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, LKg/e;->j()V

    .line 27
    .line 28
    .line 29
    iget-object p0, v0, LKg/e;->b:Landroid/util/JsonWriter;

    .line 30
    .line 31
    invoke-virtual {p0}, Landroid/util/JsonWriter;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 32
    .line 33
    .line 34
    :catch_0
    invoke-virtual {v1}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
.end method

.method public c(LVe/k;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p1}, LVe/k;->o()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object p0, p0, LCk/q0;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, LVe/l;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, LVe/k;->k()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Landroid/location/Location;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LVe/l;->d(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p1}, LVe/k;->j()Ljava/lang/Exception;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0, p1}, LVe/l;->a(Ljava/lang/Exception;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    :goto_0
    iget-object p0, p0, LVe/l;->a:LVe/F;

    .line 31
    .line 32
    return-object p0
.end method

.method public n0()LCk/m;
    .locals 1

    .line 1
    iget-object p0, p0, LCk/q0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LU/L;

    .line 4
    .line 5
    invoke-virtual {p0}, LU/L;->j()LU/w;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance v0, LCk/p0;

    .line 10
    .line 11
    invoke-direct {v0, p0}, LCk/p0;-><init>(LU/w;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public t()I
    .locals 0

    .line 1
    iget-object p0, p0, LCk/q0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LU/L;

    .line 4
    .line 5
    invoke-virtual {p0}, LU/L;->i()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public u()I
    .locals 0

    .line 1
    iget-object p0, p0, LCk/q0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LU/L;

    .line 4
    .line 5
    invoke-virtual {p0}, LU/L;->h()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public y(II)Lkotlin/Unit;
    .locals 0

    .line 1
    iget-object p0, p0, LCk/q0;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LU/L;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LU/L;->k(II)V

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method
