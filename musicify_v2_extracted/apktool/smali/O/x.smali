.class public final synthetic LO/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LO/w;LO/B1;LNj/r0;LO/B0;)V
    .locals 0

    .line 1
    const/4 p2, 0x0

    iput p2, p0, LO/x;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO/x;->b:Ljava/lang/Object;

    iput-object p3, p0, LO/x;->c:Ljava/lang/Object;

    iput-object p4, p0, LO/x;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lp0/q;Lp0/E;Lkotlin/jvm/internal/B;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LO/x;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO/x;->b:Ljava/lang/Object;

    iput-object p2, p0, LO/x;->c:Ljava/lang/Object;

    iput-object p3, p0, LO/x;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, LO/x;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Li1/x;

    .line 7
    .line 8
    iget-wide v0, p1, Li1/x;->c:J

    .line 9
    .line 10
    iget-object v2, p0, LO/x;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v2, Lp0/E;

    .line 13
    .line 14
    iget-object v3, p0, LO/x;->b:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Lp0/q;

    .line 17
    .line 18
    invoke-interface {v3, v0, v1, v2}, Lp0/q;->d(JLp0/E;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Li1/x;->a()V

    .line 25
    .line 26
    .line 27
    iget-object p0, p0, LO/x;->d:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast p0, Lkotlin/jvm/internal/B;

    .line 30
    .line 31
    const/4 p1, 0x1

    .line 32
    iput-boolean p1, p0, Lkotlin/jvm/internal/B;->a:Z

    .line 33
    .line 34
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_0
    check-cast p1, Ljava/lang/Float;

    .line 38
    .line 39
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-object v0, p0, LO/x;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v0, LO/w;

    .line 46
    .line 47
    iget-boolean v1, v0, LO/w;->Q:Z

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    const/high16 v1, 0x3f800000    # 1.0f

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/high16 v1, -0x40800000    # -1.0f

    .line 55
    .line 56
    :goto_0
    mul-float v2, v1, p1

    .line 57
    .line 58
    iget-object v0, v0, LO/w;->M:LO/m1;

    .line 59
    .line 60
    invoke-virtual {v0, v2}, LO/m1;->h(F)J

    .line 61
    .line 62
    .line 63
    move-result-wide v2

    .line 64
    invoke-virtual {v0, v2, v3}, LO/m1;->e(J)J

    .line 65
    .line 66
    .line 67
    move-result-wide v2

    .line 68
    iget-object v4, p0, LO/x;->d:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v4, LO/B0;

    .line 71
    .line 72
    invoke-interface {v4, v2, v3}, LO/B0;->a(J)J

    .line 73
    .line 74
    .line 75
    move-result-wide v2

    .line 76
    invoke-virtual {v0, v2, v3}, LO/m1;->e(J)J

    .line 77
    .line 78
    .line 79
    move-result-wide v2

    .line 80
    invoke-virtual {v0, v2, v3}, LO/m1;->g(J)F

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    mul-float/2addr v0, v1

    .line 85
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    cmpg-float v1, v1, v2

    .line 94
    .line 95
    if-gez v1, :cond_2

    .line 96
    .line 97
    new-instance v1, Ljava/lang/StringBuilder;

    .line 98
    .line 99
    const-string v2, "Scroll animation cancelled because scroll was not consumed ("

    .line 100
    .line 101
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v0, " < "

    .line 108
    .line 109
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const/16 p1, 0x29

    .line 116
    .line 117
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    iget-object p0, p0, LO/x;->c:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast p0, LNj/r0;

    .line 127
    .line 128
    invoke-static {p0, p1}, LNj/u0;->f(LNj/r0;Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 132
    .line 133
    return-object p0

    .line 134
    nop

    .line 135
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
