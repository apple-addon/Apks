.class public final synthetic LO/y1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LO/B1;

.field public final synthetic b:F

.field public final synthetic c:Loi/l;


# direct methods
.method public synthetic constructor <init>(LO/B1;FLoi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/y1;->a:LO/B1;

    .line 5
    .line 6
    iput p2, p0, LO/y1;->b:F

    .line 7
    .line 8
    iput-object p3, p0, LO/y1;->c:Loi/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-object p1, p0, LO/y1;->a:LO/B1;

    .line 8
    .line 9
    iget-wide v2, p1, LO/B1;->b:J

    .line 10
    .line 11
    const-wide/high16 v4, -0x8000000000000000L

    .line 12
    .line 13
    cmp-long v2, v2, v4

    .line 14
    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    iput-wide v0, p1, LO/B1;->b:J

    .line 18
    .line 19
    :cond_0
    new-instance v6, LI/o;

    .line 20
    .line 21
    iget v2, p1, LO/B1;->e:F

    .line 22
    .line 23
    invoke-direct {v6, v2}, LI/o;-><init>(F)V

    .line 24
    .line 25
    .line 26
    iget v2, p0, LO/y1;->b:F

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    cmpg-float v3, v2, v3

    .line 30
    .line 31
    if-nez v3, :cond_1

    .line 32
    .line 33
    new-instance v2, LI/o;

    .line 34
    .line 35
    iget v3, p1, LO/B1;->e:F

    .line 36
    .line 37
    invoke-direct {v2, v3}, LI/o;-><init>(F)V

    .line 38
    .line 39
    .line 40
    iget-object v3, p1, LO/B1;->c:LI/o;

    .line 41
    .line 42
    iget-object v4, p1, LO/B1;->a:LI/j1;

    .line 43
    .line 44
    sget-object v5, LO/B1;->f:LI/o;

    .line 45
    .line 46
    invoke-interface {v4, v2, v5, v3}, LI/j1;->b(LI/s;LI/s;LI/s;)J

    .line 47
    .line 48
    .line 49
    move-result-wide v2

    .line 50
    :goto_0
    move-wide v4, v2

    .line 51
    goto :goto_1

    .line 52
    :cond_1
    iget-wide v3, p1, LO/B1;->b:J

    .line 53
    .line 54
    sub-long v3, v0, v3

    .line 55
    .line 56
    long-to-float v3, v3

    .line 57
    div-float/2addr v3, v2

    .line 58
    float-to-double v2, v3

    .line 59
    invoke-static {v2, v3}, Lqi/a;->c(D)J

    .line 60
    .line 61
    .line 62
    move-result-wide v2

    .line 63
    goto :goto_0

    .line 64
    :goto_1
    iget-object v8, p1, LO/B1;->c:LI/o;

    .line 65
    .line 66
    sget-object v7, LO/B1;->f:LI/o;

    .line 67
    .line 68
    iget-object v3, p1, LO/B1;->a:LI/j1;

    .line 69
    .line 70
    invoke-interface/range {v3 .. v8}, LI/j1;->h(JLI/s;LI/s;LI/s;)LI/s;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    check-cast v2, LI/o;

    .line 75
    .line 76
    iget v2, v2, LI/o;->a:F

    .line 77
    .line 78
    iget-object v3, p1, LO/B1;->a:LI/j1;

    .line 79
    .line 80
    iget-object v8, p1, LO/B1;->c:LI/o;

    .line 81
    .line 82
    invoke-interface/range {v3 .. v8}, LI/j1;->i(JLI/s;LI/s;LI/s;)LI/s;

    .line 83
    .line 84
    .line 85
    move-result-object v3

    .line 86
    check-cast v3, LI/o;

    .line 87
    .line 88
    iput-object v3, p1, LO/B1;->c:LI/o;

    .line 89
    .line 90
    iput-wide v0, p1, LO/B1;->b:J

    .line 91
    .line 92
    iget v0, p1, LO/B1;->e:F

    .line 93
    .line 94
    sub-float/2addr v0, v2

    .line 95
    iput v2, p1, LO/B1;->e:F

    .line 96
    .line 97
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    iget-object p0, p0, LO/y1;->c:Loi/l;

    .line 102
    .line 103
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0
.end method
