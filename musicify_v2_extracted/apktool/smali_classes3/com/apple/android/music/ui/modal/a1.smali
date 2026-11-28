.class public final Lcom/apple/android/music/ui/modal/a1;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method public static final a(ILz0/n;I)Lcom/apple/android/music/ui/modal/c0;
    .locals 11

    .line 1
    const p2, -0x47ab924d

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, p2}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    sget-object p2, LO0/i$a;->a:LO0/i$a;

    .line 8
    .line 9
    sget-object v0, LRb/n;->c:Lz0/E1;

    .line 10
    .line 11
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lbc/l;

    .line 16
    .line 17
    iget v0, v0, Lbc/l;->g:F

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, 0x2

    .line 21
    invoke-static {p2, v0, v1, v2}, LS/O0;->h(LO0/i;FFI)LO0/i;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    sget-object v0, LO0/c$a;->k:LO0/e$b;

    .line 26
    .line 27
    invoke-static {p2, v0, v2}, LS/f1;->v(LO0/i;LO0/e$b;I)LO0/i;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    sget-object p2, LRb/n;->d:Lz0/E1;

    .line 32
    .line 33
    invoke-interface {p1, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p2

    .line 37
    check-cast p2, Lbc/a;

    .line 38
    .line 39
    iget-wide v6, p2, Lbc/a;->z:J

    .line 40
    .line 41
    invoke-static {p1, p0}, LO1/q;->s(Lz0/n;I)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    sget-object p0, LRb/n;->e:Lz0/E1;

    .line 46
    .line 47
    invoke-interface {p1, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lbc/g;

    .line 52
    .line 53
    iget-object p0, p0, Lbc/g;->l:Lg8/a;

    .line 54
    .line 55
    invoke-virtual {p0, p1}, Lg8/a;->d(Lz0/n;)Lz1/X;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    new-instance v3, Lcom/apple/android/music/ui/modal/c0;

    .line 60
    .line 61
    const/16 v10, 0x70

    .line 62
    .line 63
    const/4 v9, 0x0

    .line 64
    invoke-direct/range {v3 .. v10}, Lcom/apple/android/music/ui/modal/c0;-><init>(LO0/i;Ljava/lang/String;JLz1/X;II)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1}, Lz0/n;->J()V

    .line 68
    .line 69
    .line 70
    return-object v3
.end method
