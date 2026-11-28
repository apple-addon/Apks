.class public final LS0/u;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LS0/u;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LS0/u;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LS0/u;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Ljava/lang/Throwable;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, LS0/u;->b:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Landroid/os/CancellationSignal;

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/os/CancellationSignal;->cancel()V

    .line 15
    .line 16
    .line 17
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_0
    check-cast p1, LE1/w;

    .line 21
    .line 22
    invoke-interface {p1}, LE1/w;->a()V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, LS0/u;->b:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Lp1/F0;

    .line 28
    .line 29
    iget-object v0, p0, Lp1/F0;->d:LB0/c;

    .line 30
    .line 31
    iget-object v1, v0, LB0/c;->a:[Ljava/lang/Object;

    .line 32
    .line 33
    iget v0, v0, LB0/c;->c:I

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    :goto_0
    if-ge v2, v0, :cond_2

    .line 37
    .line 38
    aget-object v3, v1, v2

    .line 39
    .line 40
    check-cast v3, Lo1/O0;

    .line 41
    .line 42
    invoke-static {v3, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_1

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v2, -0x1

    .line 53
    :goto_1
    iget-object p1, p0, Lp1/F0;->d:LB0/c;

    .line 54
    .line 55
    if-ltz v2, :cond_3

    .line 56
    .line 57
    invoke-virtual {p1, v2}, LB0/c;->t(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    :cond_3
    iget p1, p1, LB0/c;->c:I

    .line 61
    .line 62
    if-nez p1, :cond_4

    .line 63
    .line 64
    iget-object p0, p0, Lp1/F0;->b:Lcom/apple/android/music/collection/mediaapi/fragment/A0;

    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/apple/android/music/collection/mediaapi/fragment/A0;->invoke()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    :pswitch_1
    check-cast p1, LV0/M;

    .line 73
    .line 74
    iget-object p0, p0, LS0/u;->b:Ljava/lang/Object;

    .line 75
    .line 76
    check-cast p0, LS0/v;

    .line 77
    .line 78
    iget v0, p0, LS0/v;->a:F

    .line 79
    .line 80
    invoke-interface {p1, v0}, LO1/c;->A1(F)F

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    invoke-interface {p1, v0}, LV0/M;->Q0(F)V

    .line 85
    .line 86
    .line 87
    iget-object v0, p0, LS0/v;->b:LV0/f0;

    .line 88
    .line 89
    invoke-interface {p1, v0}, LV0/M;->B1(LV0/f0;)V

    .line 90
    .line 91
    .line 92
    iget-boolean v0, p0, LS0/v;->c:Z

    .line 93
    .line 94
    invoke-interface {p1, v0}, LV0/M;->v0(Z)V

    .line 95
    .line 96
    .line 97
    iget-wide v0, p0, LS0/v;->d:J

    .line 98
    .line 99
    invoke-interface {p1, v0, v1}, LV0/M;->o0(J)V

    .line 100
    .line 101
    .line 102
    iget-wide v0, p0, LS0/v;->e:J

    .line 103
    .line 104
    invoke-interface {p1, v0, v1}, LV0/M;->z0(J)V

    .line 105
    .line 106
    .line 107
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    .line 109
    return-object p0

    .line 110
    nop

    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
