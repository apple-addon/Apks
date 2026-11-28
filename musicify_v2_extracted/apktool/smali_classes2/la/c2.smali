.class public final synthetic Lla/c2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Lla/l2;


# direct methods
.method public synthetic constructor <init>(Lla/l2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/c2;->a:Lla/l2;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lm1/d0;

    .line 2
    .line 3
    check-cast p2, Lm1/Z;

    .line 4
    .line 5
    check-cast p3, LO1/a;

    .line 6
    .line 7
    const-string v0, "$this$layout"

    .line 8
    .line 9
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    const-string v0, "measurable"

    .line 13
    .line 14
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-wide v0, p3, LO1/a;->a:J

    .line 18
    .line 19
    invoke-interface {p2, v0, v1}, Lm1/Z;->z(J)Lm1/y0;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    iget v0, p2, Lm1/y0;->b:I

    .line 24
    .line 25
    iget-object p0, p0, Lla/c2;->a:Lla/l2;

    .line 26
    .line 27
    iget v1, p0, Lla/l2;->a:I

    .line 28
    .line 29
    if-le v0, v1, :cond_0

    .line 30
    .line 31
    iput v0, p0, Lla/l2;->a:I

    .line 32
    .line 33
    :cond_0
    iget v0, p2, Lm1/y0;->a:I

    .line 34
    .line 35
    iget p0, p0, Lla/l2;->a:I

    .line 36
    .line 37
    iget-wide v1, p3, LO1/a;->a:J

    .line 38
    .line 39
    invoke-static {p0, v1, v2}, LO1/b;->f(IJ)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    new-instance p3, Lb9/a;

    .line 44
    .line 45
    const/4 v1, 0x6

    .line 46
    invoke-direct {p3, p2, v1}, Lb9/a;-><init>(Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    sget-object p2, Lbi/y;->a:Lbi/y;

    .line 50
    .line 51
    invoke-interface {p1, v0, p0, p2, p3}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method
