.class public final synthetic LCk/f0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LCk/f0;->a:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget p0, p0, LCk/f0;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LL0/w;

    .line 7
    .line 8
    check-cast p2, LO1/p;

    .line 9
    .line 10
    sget-wide v0, LO1/p;->c:J

    .line 11
    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-wide v2, p2, LO1/p;->a:J

    .line 17
    .line 18
    invoke-static {v2, v3, v0, v1}, LO1/p;->a(JJ)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    :goto_0
    if-eqz p0, :cond_1

    .line 23
    .line 24
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    iget-wide v0, p2, LO1/p;->a:J

    .line 28
    .line 29
    invoke-static {v0, v1}, LO1/p;->c(J)F

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    iget-wide v0, p2, LO1/p;->a:J

    .line 38
    .line 39
    invoke-static {v0, v1}, LO1/p;->b(J)J

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    new-instance p2, LO1/r;

    .line 44
    .line 45
    invoke-direct {p2, v0, v1}, LO1/r;-><init>(J)V

    .line 46
    .line 47
    .line 48
    sget-object v0, Lz1/H;->y:Lz1/I;

    .line 49
    .line 50
    invoke-static {p2, v0, p1}, Lz1/H;->a(Ljava/lang/Object;LL0/s;LL0/w;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    filled-new-array {p0, p1}, [Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    invoke-static {p0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    :goto_1
    return-object p0

    .line 63
    :pswitch_0
    check-cast p1, LU0/d;

    .line 64
    .line 65
    check-cast p2, LU0/d;

    .line 66
    .line 67
    const-string p0, "draggingItem"

    .line 68
    .line 69
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    const-string p0, "item"

    .line 73
    .line 74
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2}, LU0/d;->d()J

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    const-wide v2, 0xffffffffL

    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    and-long/2addr v0, v2

    .line 87
    long-to-int p0, v0

    .line 88
    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    iget p2, p1, LU0/d;->b:F

    .line 93
    .line 94
    cmpl-float p2, p0, p2

    .line 95
    .line 96
    if-ltz p2, :cond_2

    .line 97
    .line 98
    iget p1, p1, LU0/d;->d:F

    .line 99
    .line 100
    cmpg-float p0, p0, p1

    .line 101
    .line 102
    if-gez p0, :cond_2

    .line 103
    .line 104
    const/4 p0, 0x1

    .line 105
    goto :goto_2

    .line 106
    :cond_2
    const/4 p0, 0x0

    .line 107
    :goto_2
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    return-object p0

    .line 112
    nop

    .line 113
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
