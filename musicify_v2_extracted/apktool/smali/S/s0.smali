.class public final synthetic LS/s0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lm1/y0;


# direct methods
.method public synthetic constructor <init>(ILm1/y0;)V
    .locals 0

    .line 1
    iput p1, p0, LS/s0;->a:I

    .line 2
    .line 3
    iput-object p2, p0, LS/s0;->b:Lm1/y0;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget v0, p0, LS/s0;->a:I

    .line 2
    .line 3
    check-cast p1, Lm1/y0$a;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LS/s0;->b:Lm1/y0;

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-static {p1, p0, v0, v0}, Lm1/y0$a;->i(Lm1/y0$a;Lm1/y0;II)V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0

    .line 17
    :pswitch_0
    invoke-virtual {p1}, Lm1/y0$a;->f()LO1/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sget-object v1, LO1/n;->Ltr:LO1/n;

    .line 22
    .line 23
    iget-object p0, p0, LS/s0;->b:Lm1/y0;

    .line 24
    .line 25
    const-wide/16 v2, 0x0

    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    const/4 v5, 0x0

    .line 29
    if-eq v0, v1, :cond_1

    .line 30
    .line 31
    invoke-virtual {p1}, Lm1/y0$a;->g()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p1}, Lm1/y0$a;->g()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iget v1, p0, Lm1/y0;->a:I

    .line 43
    .line 44
    sub-int/2addr v0, v1

    .line 45
    long-to-int v1, v2

    .line 46
    sub-int/2addr v0, v1

    .line 47
    int-to-long v2, v0

    .line 48
    const/16 v0, 0x20

    .line 49
    .line 50
    shl-long/2addr v2, v0

    .line 51
    int-to-long v0, v1

    .line 52
    const-wide v6, 0xffffffffL

    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    and-long/2addr v0, v6

    .line 58
    or-long/2addr v0, v2

    .line 59
    invoke-static {p1, p0}, Lm1/y0$a;->b(Lm1/y0$a;Lm1/y0;)V

    .line 60
    .line 61
    .line 62
    iget-wide v2, p0, Lm1/y0;->e:J

    .line 63
    .line 64
    invoke-static {v0, v1, v2, v3}, LO1/j;->d(JJ)J

    .line 65
    .line 66
    .line 67
    move-result-wide v0

    .line 68
    invoke-virtual {p0, v0, v1, v4, v5}, Lm1/y0;->X(JFLoi/l;)V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    :goto_0
    invoke-static {p1, p0}, Lm1/y0$a;->b(Lm1/y0$a;Lm1/y0;)V

    .line 73
    .line 74
    .line 75
    iget-wide v0, p0, Lm1/y0;->e:J

    .line 76
    .line 77
    invoke-static {v2, v3, v0, v1}, LO1/j;->d(JJ)J

    .line 78
    .line 79
    .line 80
    move-result-wide v0

    .line 81
    invoke-virtual {p0, v0, v1, v4, v5}, Lm1/y0;->X(JFLoi/l;)V

    .line 82
    .line 83
    .line 84
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0

    .line 87
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
