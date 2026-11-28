.class public final synthetic Lcom/apple/android/music/utils/e0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LV0/f0;

.field public final synthetic b:F

.field public final synthetic c:J

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(LV0/f0;FJJ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/e0;->a:LV0/f0;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/utils/e0;->b:F

    .line 7
    .line 8
    iput-wide p3, p0, Lcom/apple/android/music/utils/e0;->c:J

    .line 9
    .line 10
    iput-wide p5, p0, Lcom/apple/android/music/utils/e0;->d:J

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v3, p1

    .line 2
    check-cast v3, LS0/f;

    .line 3
    .line 4
    const-string p1, "$this$drawWithCache"

    .line 5
    .line 6
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, v3, LS0/f;->d:LS0/d$a;

    .line 10
    .line 11
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1}, LS0/d$a;->invoke()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, LV0/I;

    .line 19
    .line 20
    invoke-interface {p1}, LV0/I;->c()LY0/e;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {}, LV0/m;->a()LV0/k;

    .line 25
    .line 26
    .line 27
    move-result-object v11

    .line 28
    iget-object v0, v3, LS0/f;->a:LS0/b;

    .line 29
    .line 30
    invoke-interface {v0}, LS0/b;->c()J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    iget-object v2, v3, LS0/f;->a:LS0/b;

    .line 35
    .line 36
    invoke-interface {v2}, LS0/b;->getLayoutDirection()LO1/n;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    iget-object v4, p0, Lcom/apple/android/music/utils/e0;->a:LV0/f0;

    .line 41
    .line 42
    invoke-interface {v4, v0, v1, v2, v3}, LV0/f0;->a(JLO1/n;LO1/c;)LV0/U;

    .line 43
    .line 44
    .line 45
    move-result-object v7

    .line 46
    invoke-static {p1, v7}, LY0/g;->b(LY0/e;LV0/U;)V

    .line 47
    .line 48
    .line 49
    new-instance v1, LI/U0;

    .line 50
    .line 51
    const/4 v0, 0x4

    .line 52
    invoke-direct {v1, v0}, LI/U0;-><init>(I)V

    .line 53
    .line 54
    .line 55
    iget-object v0, v3, LS0/f;->a:LS0/b;

    .line 56
    .line 57
    invoke-interface {v0}, LS0/b;->getLayoutDirection()LO1/n;

    .line 58
    .line 59
    .line 60
    move-result-object v4

    .line 61
    iget-object v0, v3, LS0/f;->a:LS0/b;

    .line 62
    .line 63
    invoke-interface {v0}, LS0/b;->c()J

    .line 64
    .line 65
    .line 66
    move-result-wide v5

    .line 67
    invoke-static {v5, v6}, LO1/m;->b(J)J

    .line 68
    .line 69
    .line 70
    move-result-wide v8

    .line 71
    iget-object v2, v3, LS0/f;->c:Lo1/H;

    .line 72
    .line 73
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    iget-object v0, v2, Lo1/H;->a:LX0/a;

    .line 77
    .line 78
    iget-object v5, v0, LX0/a;->b:LX0/a$b;

    .line 79
    .line 80
    invoke-virtual {v5}, LX0/a$b;->b()LO1/c;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    iget-object v0, v0, LX0/a;->b:LX0/a$b;

    .line 85
    .line 86
    invoke-virtual {v0}, LX0/a$b;->c()LO1/n;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    new-instance v0, LS0/g;

    .line 91
    .line 92
    invoke-direct/range {v0 .. v6}, LS0/g;-><init>(LI/U0;Lo1/H;LS0/f;LO1/n;LO1/c;LO1/n;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, v8, v9, p1, v0}, Lo1/H;->h1(JLY0/e;Loi/l;)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {v11}, LV0/k;->t()V

    .line 99
    .line 100
    .line 101
    invoke-static {v11, v7}, LV0/V;->a(LV0/k;LV0/U;)V

    .line 102
    .line 103
    .line 104
    new-instance v4, Lcom/apple/android/music/utils/a0;

    .line 105
    .line 106
    iget-wide v7, p0, Lcom/apple/android/music/utils/e0;->c:J

    .line 107
    .line 108
    iget-wide v9, p0, Lcom/apple/android/music/utils/e0;->d:J

    .line 109
    .line 110
    iget v6, p0, Lcom/apple/android/music/utils/e0;->b:F

    .line 111
    .line 112
    move-object v5, p1

    .line 113
    invoke-direct/range {v4 .. v11}, Lcom/apple/android/music/utils/a0;-><init>(LY0/e;FJJLV0/k;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v3, v4}, LS0/f;->b(Loi/l;)Llh/f;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    return-object p0
.end method
