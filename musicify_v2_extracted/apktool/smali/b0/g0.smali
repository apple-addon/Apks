.class public final synthetic Lb0/g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lb0/U0;

.field public final synthetic b:LT0/A;

.field public final synthetic c:Z

.field public final synthetic d:Lp0/p0;

.field public final synthetic e:LE1/B;


# direct methods
.method public synthetic constructor <init>(Lb0/U0;LT0/A;ZLp0/p0;LE1/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/g0;->a:Lb0/U0;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/g0;->b:LT0/A;

    .line 7
    .line 8
    iput-boolean p3, p0, Lb0/g0;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lb0/g0;->d:Lp0/p0;

    .line 11
    .line 12
    iput-object p5, p0, Lb0/g0;->e:LE1/B;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LU0/c;

    .line 2
    .line 3
    iget-object v0, p0, Lb0/g0;->a:Lb0/U0;

    .line 4
    .line 5
    invoke-virtual {v0}, Lb0/U0;->b()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lb0/g0;->b:LT0/A;

    .line 12
    .line 13
    invoke-static {v1}, LT0/A;->a(LT0/A;)Z

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v1, v0, Lb0/U0;->c:Lp1/a1;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-interface {v1}, Lp1/a1;->a()V

    .line 22
    .line 23
    .line 24
    :cond_1
    :goto_0
    invoke-virtual {v0}, Lb0/U0;->b()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_3

    .line 29
    .line 30
    iget-boolean v1, p0, Lb0/g0;->c:Z

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    invoke-virtual {v0}, Lb0/U0;->a()Lb0/G0;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    sget-object v2, Lb0/G0;->Selection:Lb0/G0;

    .line 39
    .line 40
    if-eq v1, v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lb0/U0;->d()Lb0/O1;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    iget-wide v2, p1, LU0/c;->a:J

    .line 49
    .line 50
    const/4 p1, 0x1

    .line 51
    invoke-virtual {v1, v2, v3, p1}, Lb0/O1;->b(JZ)I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    iget-object p0, p0, Lb0/g0;->e:LE1/B;

    .line 56
    .line 57
    invoke-interface {p0, p1}, LE1/B;->a(I)I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    iget-object p1, v0, Lb0/U0;->d:LE1/l;

    .line 62
    .line 63
    iget-object p1, p1, LE1/l;->a:LE1/L;

    .line 64
    .line 65
    invoke-static {p0, p0}, LNj/u0;->d(II)J

    .line 66
    .line 67
    .line 68
    move-result-wide v1

    .line 69
    const/4 p0, 0x0

    .line 70
    const/4 v3, 0x5

    .line 71
    invoke-static {p1, p0, v1, v2, v3}, LE1/L;->a(LE1/L;Lz1/c;JI)LE1/L;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    iget-object p1, v0, Lb0/U0;->v:LU5/V;

    .line 76
    .line 77
    invoke-virtual {p1, p0}, LU5/V;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    iget-object p0, v0, Lb0/U0;->a:Lb0/k1;

    .line 81
    .line 82
    iget-object p0, p0, Lb0/k1;->a:Lz1/c;

    .line 83
    .line 84
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    if-lez p0, :cond_3

    .line 91
    .line 92
    sget-object p0, Lb0/G0;->Cursor:Lb0/G0;

    .line 93
    .line 94
    iget-object p1, v0, Lb0/U0;->k:Lz0/C0;

    .line 95
    .line 96
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_2
    iget-object p0, p0, Lb0/g0;->d:Lp0/p0;

    .line 101
    .line 102
    invoke-virtual {p0, p1}, Lp0/p0;->g(LU0/c;)V

    .line 103
    .line 104
    .line 105
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0
.end method
