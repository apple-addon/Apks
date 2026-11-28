.class public final synthetic Lfc/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:F


# direct methods
.method public synthetic constructor <init>(JF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lfc/h;->a:J

    .line 5
    .line 6
    iput p3, p0, Lfc/h;->b:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LX0/e;

    .line 3
    .line 4
    const-string p1, "$this$Canvas"

    .line 5
    .line 6
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    new-instance p1, LV0/y;

    .line 10
    .line 11
    iget-wide v1, p0, Lfc/h;->a:J

    .line 12
    .line 13
    invoke-direct {p1, v1, v2}, LV0/y;-><init>(J)V

    .line 14
    .line 15
    .line 16
    sget-wide v1, LV0/y;->h:J

    .line 17
    .line 18
    new-instance v3, LV0/y;

    .line 19
    .line 20
    invoke-direct {v3, v1, v2}, LV0/y;-><init>(J)V

    .line 21
    .line 22
    .line 23
    filled-new-array {p1, v3}, [LV0/y;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    int-to-long v2, v2

    .line 37
    iget p0, p0, Lfc/h;->b:F

    .line 38
    .line 39
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    int-to-long v4, v4

    .line 44
    const/16 v6, 0x20

    .line 45
    .line 46
    shl-long/2addr v2, v6

    .line 47
    const-wide v7, 0xffffffffL

    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    and-long/2addr v4, v7

    .line 53
    or-long/2addr v2, v4

    .line 54
    const/16 v4, 0x8

    .line 55
    .line 56
    invoke-static {p0, v4, v2, v3, p1}, LV0/v$a;->e(FIJLjava/util/List;)LV0/Z;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    int-to-long v1, v1

    .line 65
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    int-to-long v3, v3

    .line 70
    shl-long/2addr v1, v6

    .line 71
    and-long/2addr v3, v7

    .line 72
    or-long/2addr v3, v1

    .line 73
    sget-object v5, LX0/i;->a:LX0/i;

    .line 74
    .line 75
    const/16 v7, 0x68

    .line 76
    .line 77
    const/4 v6, 0x0

    .line 78
    move v2, p0

    .line 79
    move-object v1, p1

    .line 80
    invoke-static/range {v0 .. v7}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V

    .line 81
    .line 82
    .line 83
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0
.end method
