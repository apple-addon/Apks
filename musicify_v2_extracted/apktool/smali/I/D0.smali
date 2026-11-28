.class public final synthetic LI/D0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LI/C0;

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(LI/C0;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/D0;->a:LI/C0;

    .line 5
    .line 6
    iput p2, p0, LI/D0;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    iget-object p1, p0, LI/D0;->a:LI/C0;

    .line 8
    .line 9
    invoke-virtual {p1}, LI/C0;->f()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_4

    .line 14
    .line 15
    iget-object v2, p1, LI/C0;->g:Lz0/B0;

    .line 16
    .line 17
    invoke-virtual {v2}, Lz0/r1;->m()J

    .line 18
    .line 19
    .line 20
    move-result-wide v3

    .line 21
    const-wide/high16 v5, -0x8000000000000000L

    .line 22
    .line 23
    cmp-long v3, v3, v5

    .line 24
    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v2, v0, v1}, Lz0/r1;->r(J)V

    .line 28
    .line 29
    .line 30
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 31
    .line 32
    iget-object v4, p1, LI/C0;->a:LI/b0;

    .line 33
    .line 34
    iget-object v4, v4, LI/Q0;->a:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v4, Lz0/C0;

    .line 37
    .line 38
    invoke-virtual {v4, v3}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    invoke-virtual {v2}, Lz0/r1;->m()J

    .line 42
    .line 43
    .line 44
    move-result-wide v2

    .line 45
    sub-long/2addr v0, v2

    .line 46
    iget p0, p0, LI/D0;->b:F

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    cmpg-float v2, p0, v2

    .line 50
    .line 51
    if-nez v2, :cond_1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    long-to-double v0, v0

    .line 55
    float-to-double v3, p0

    .line 56
    div-double/2addr v0, v3

    .line 57
    invoke-static {v0, v1}, Lqi/a;->c(D)J

    .line 58
    .line 59
    .line 60
    move-result-wide v0

    .line 61
    :goto_0
    iget-object p0, p1, LI/C0;->b:LI/C0;

    .line 62
    .line 63
    if-nez p0, :cond_2

    .line 64
    .line 65
    iget-object p0, p1, LI/C0;->f:Lz0/B0;

    .line 66
    .line 67
    invoke-virtual {p0, v0, v1}, Lz0/r1;->r(J)V

    .line 68
    .line 69
    .line 70
    :cond_2
    if-nez v2, :cond_3

    .line 71
    .line 72
    const/4 p0, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const/4 p0, 0x0

    .line 75
    :goto_1
    invoke-virtual {p1, v0, v1, p0}, LI/C0;->g(JZ)V

    .line 76
    .line 77
    .line 78
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0
.end method
