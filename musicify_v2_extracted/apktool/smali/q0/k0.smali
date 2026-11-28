.class public final Lq0/k0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LS/t1;


# instance fields
.field public final a:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 3
    new-instance v0, LS/L;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LS/L;-><init>(I)V

    .line 4
    invoke-direct {p0, v0}, Lq0/k0;-><init>(LS/t1;)V

    return-void
.end method

.method public constructor <init>(LS/t1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lq0/k0;->a:Lz0/C0;

    return-void
.end method


# virtual methods
.method public final a(LO1/c;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/k0;->a:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS/t1;

    .line 8
    .line 9
    invoke-interface {p0, p1}, LS/t1;->a(LO1/c;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final b(LO1/c;LO1/n;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/k0;->a:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS/t1;

    .line 8
    .line 9
    invoke-interface {p0, p1, p2}, LS/t1;->b(LO1/c;LO1/n;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final c(LO1/c;LO1/n;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/k0;->a:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS/t1;

    .line 8
    .line 9
    invoke-interface {p0, p1, p2}, LS/t1;->c(LO1/c;LO1/n;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final d(LO1/c;)I
    .locals 0

    .line 1
    iget-object p0, p0, Lq0/k0;->a:Lz0/C0;

    .line 2
    .line 3
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LS/t1;

    .line 8
    .line 9
    invoke-interface {p0, p1}, LS/t1;->d(LO1/c;)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
