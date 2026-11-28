.class public final synthetic Lfc/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:[Lkotlin/Pair;

.field public final synthetic b:F

.field public final synthetic c:Lz0/q0;


# direct methods
.method public synthetic constructor <init>([Lkotlin/Pair;FLz0/q0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfc/f;->a:[Lkotlin/Pair;

    .line 5
    .line 6
    iput p2, p0, Lfc/f;->b:F

    .line 7
    .line 8
    iput-object p3, p0, Lfc/f;->c:Lz0/q0;

    .line 9
    .line 10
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
    iget-object p1, p0, Lfc/f;->c:Lz0/q0;

    .line 10
    .line 11
    invoke-interface {p1}, Lz0/W;->a()F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x2

    .line 16
    int-to-float v2, v2

    .line 17
    div-float v2, v1, v2

    .line 18
    .line 19
    invoke-interface {p1}, Lz0/W;->a()F

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    invoke-interface {p1}, Lz0/W;->a()F

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    int-to-long v3, v1

    .line 32
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    int-to-long v5, p1

    .line 37
    const/16 p1, 0x20

    .line 38
    .line 39
    shl-long/2addr v3, p1

    .line 40
    const-wide v7, 0xffffffffL

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    and-long/2addr v5, v7

    .line 46
    or-long/2addr v3, v5

    .line 47
    iget-object p1, p0, Lfc/f;->a:[Lkotlin/Pair;

    .line 48
    .line 49
    const/4 v1, 0x3

    .line 50
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, [Lkotlin/Pair;

    .line 55
    .line 56
    const/16 v1, 0x8

    .line 57
    .line 58
    iget p0, p0, Lfc/f;->b:F

    .line 59
    .line 60
    invoke-static {p1, v3, v4, p0, v1}, LV0/v$a;->f([Lkotlin/Pair;JFI)LV0/Z;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const/4 v5, 0x0

    .line 65
    const/4 v6, 0x0

    .line 66
    const-wide/16 v3, 0x0

    .line 67
    .line 68
    const/16 v7, 0x7c

    .line 69
    .line 70
    invoke-static/range {v0 .. v7}, LX0/e;->M1(LX0/e;LV0/v;FJLX0/i;II)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0
.end method
