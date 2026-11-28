.class public final synthetic LQj/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(JI)V
    .locals 0

    .line 1
    iput p3, p0, LQj/o;->a:I

    .line 2
    .line 3
    packed-switch p3, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, LQj/o;->b:J

    .line 10
    .line 11
    return-void

    .line 12
    :pswitch_0
    sget p3, Lcom/apple/android/music/profiles/f0;->a:F

    .line 13
    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-wide p1, p0, LQj/o;->b:J

    .line 18
    .line 19
    return-void

    .line 20
    nop

    .line 21
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, LQj/o;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, LX0/c;

    .line 8
    .line 9
    const-string p1, "$this$drawWithContent"

    .line 10
    .line 11
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v1}, LX0/c;->Z1()V

    .line 15
    .line 16
    .line 17
    new-instance p1, LV0/y;

    .line 18
    .line 19
    iget-wide v2, p0, LQj/o;->b:J

    .line 20
    .line 21
    invoke-direct {p1, v2, v3}, LV0/y;-><init>(J)V

    .line 22
    .line 23
    .line 24
    sget-wide v2, LV0/y;->h:J

    .line 25
    .line 26
    new-instance p0, LV0/y;

    .line 27
    .line 28
    invoke-direct {p0, v2, v3}, LV0/y;-><init>(J)V

    .line 29
    .line 30
    .line 31
    filled-new-array {p1, p0}, [LV0/y;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    sget p1, Lcom/apple/android/music/profiles/f0;->f:F

    .line 40
    .line 41
    invoke-interface {v1, p1}, LO1/c;->A1(F)F

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const/16 v2, 0xa

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    invoke-static {p0, v3, v0, v2}, LV0/v$a;->g(Ljava/util/List;FFI)LV0/S;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    invoke-interface {v1}, LX0/e;->c()J

    .line 53
    .line 54
    .line 55
    move-result-wide v3

    .line 56
    invoke-interface {v1, p1}, LO1/c;->A1(F)F

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    const/16 p1, 0x20

    .line 61
    .line 62
    shr-long/2addr v3, p1

    .line 63
    long-to-int v0, v3

    .line 64
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    int-to-long v3, v0

    .line 73
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 74
    .line 75
    .line 76
    move-result p0

    .line 77
    int-to-long v5, p0

    .line 78
    shl-long p0, v3, p1

    .line 79
    .line 80
    const-wide v3, 0xffffffffL

    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    and-long/2addr v3, v5

    .line 86
    or-long v5, p0, v3

    .line 87
    .line 88
    const/4 v9, 0x0

    .line 89
    const/4 v10, 0x0

    .line 90
    const-wide/16 v3, 0x0

    .line 91
    .line 92
    const/4 v7, 0x0

    .line 93
    const/4 v8, 0x0

    .line 94
    const/16 v11, 0x7a

    .line 95
    .line 96
    invoke-static/range {v1 .. v11}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 97
    .line 98
    .line 99
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 100
    .line 101
    return-object p0

    .line 102
    :pswitch_0
    iget-wide p0, p0, LQj/o;->b:J

    .line 103
    .line 104
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0

    .line 109
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
