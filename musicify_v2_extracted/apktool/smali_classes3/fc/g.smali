.class public final synthetic Lfc/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:J

.field public final synthetic c:Lz0/q0;


# direct methods
.method public synthetic constructor <init>(FJLz0/q0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lfc/g;->a:F

    .line 5
    .line 6
    iput-wide p2, p0, Lfc/g;->b:J

    .line 7
    .line 8
    iput-object p4, p0, Lfc/g;->c:Lz0/q0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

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
    iget-object p1, p0, Lfc/g;->c:Lz0/q0;

    .line 10
    .line 11
    invoke-interface {p1}, Lz0/W;->a()F

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    int-to-long v1, p1

    .line 20
    iget p1, p0, Lfc/g;->a:F

    .line 21
    .line 22
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    int-to-long v3, v3

    .line 27
    const/16 v5, 0x20

    .line 28
    .line 29
    shl-long/2addr v1, v5

    .line 30
    const-wide v5, 0xffffffffL

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    and-long/2addr v3, v5

    .line 36
    or-long/2addr v1, v3

    .line 37
    new-instance v3, LV0/y;

    .line 38
    .line 39
    iget-wide v4, p0, Lfc/g;->b:J

    .line 40
    .line 41
    invoke-direct {v3, v4, v5}, LV0/y;-><init>(J)V

    .line 42
    .line 43
    .line 44
    sget-wide v4, LV0/y;->h:J

    .line 45
    .line 46
    new-instance p0, LV0/y;

    .line 47
    .line 48
    invoke-direct {p0, v4, v5}, LV0/y;-><init>(J)V

    .line 49
    .line 50
    .line 51
    filled-new-array {v3, p0}, [LV0/y;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const/16 v3, 0x8

    .line 60
    .line 61
    invoke-static {p1, v3, v1, v2, p0}, LV0/v$a;->e(FIJLjava/util/List;)LV0/Z;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    const/4 v8, 0x0

    .line 66
    const/4 v9, 0x0

    .line 67
    const-wide/16 v2, 0x0

    .line 68
    .line 69
    const-wide/16 v4, 0x0

    .line 70
    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v7, 0x0

    .line 73
    const/16 v10, 0x7e

    .line 74
    .line 75
    invoke-static/range {v0 .. v10}, LX0/e;->J1(LX0/e;LV0/v;JJFLX0/f;LV0/z;II)V

    .line 76
    .line 77
    .line 78
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 79
    .line 80
    return-object p0
.end method
