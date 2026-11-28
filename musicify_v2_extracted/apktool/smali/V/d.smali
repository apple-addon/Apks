.class public final LV/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV/Q;


# instance fields
.field public final a:LV/g;

.field public b:J

.field public c:F

.field public d:LV/P;


# direct methods
.method public constructor <init>(LV/g;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/d;->a:LV/g;

    .line 5
    .line 6
    const/16 p1, 0xf

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    invoke-static {v0, v0, p1}, LO1/b;->b(III)J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    iput-wide v0, p0, LV/d;->b:J

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LW/W;J)LV/P;
    .locals 8

    .line 1
    iget-object v0, p0, LV/d;->d:LV/P;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-wide v0, p0, LV/d;->b:J

    .line 6
    .line 7
    invoke-static {v0, v1, p2, p3}, LO1/a;->b(JJ)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget v0, p0, LV/d;->c:F

    .line 14
    .line 15
    invoke-interface {p1}, LO1/c;->getDensity()F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    cmpg-float v0, v0, v1

    .line 20
    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object p0, p0, LV/d;->d:LV/P;

    .line 24
    .line 25
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_0
    iput-wide p2, p0, LV/d;->b:J

    .line 30
    .line 31
    invoke-interface {p1}, LO1/c;->getDensity()F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iput v0, p0, LV/d;->c:F

    .line 36
    .line 37
    iget-object v0, p0, LV/d;->a:LV/g;

    .line 38
    .line 39
    invoke-static {p2, p3}, LO1/a;->h(J)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    const v2, 0x7fffffff

    .line 44
    .line 45
    .line 46
    if-eq v1, v2, :cond_1

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const-string v1, "LazyVerticalGrid\'s width should be bound by parent."

    .line 50
    .line 51
    invoke-static {v1}, LR/d;->a(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    :goto_0
    invoke-static {p2, p3}, LO1/a;->h(J)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    iget-object p2, v0, LV/g;->c:Ljava/lang/Object;

    .line 59
    .line 60
    move-object v2, p2

    .line 61
    check-cast v2, LS/e$e;

    .line 62
    .line 63
    invoke-interface {v2}, LS/e$e;->a()F

    .line 64
    .line 65
    .line 66
    move-result p2

    .line 67
    invoke-interface {p1, p2}, LO1/c;->x0(F)I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    iget-object p3, v0, LV/g;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p3, LV/b$a;

    .line 74
    .line 75
    invoke-interface {p3, v4, p2}, LV/b;->a(II)Ljava/util/ArrayList;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    invoke-static {p2}, Lbi/v;->L0(Ljava/util/Collection;)[I

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    array-length p2, v5

    .line 84
    new-array v7, p2, [I

    .line 85
    .line 86
    sget-object v6, LO1/n;->Ltr:LO1/n;

    .line 87
    .line 88
    move-object v3, p1

    .line 89
    invoke-interface/range {v2 .. v7}, LS/e$e;->c(LO1/c;I[ILO1/n;[I)V

    .line 90
    .line 91
    .line 92
    new-instance p1, LV/P;

    .line 93
    .line 94
    invoke-direct {p1, v5, v7}, LV/P;-><init>([I[I)V

    .line 95
    .line 96
    .line 97
    iput-object p1, p0, LV/d;->d:LV/P;

    .line 98
    .line 99
    return-object p1
.end method
