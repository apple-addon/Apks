.class public final synthetic Lk8/K1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;I)V
    .locals 0

    .line 1
    iput p2, p0, Lk8/K1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lk8/K1;->b:Lz0/t0;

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
    .locals 4

    .line 1
    iget v0, p0, Lk8/K1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lm1/A;

    .line 7
    .line 8
    iget-object p0, p0, Lk8/K1;->b:Lz0/t0;

    .line 9
    .line 10
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    .line 15
    return-object p0

    .line 16
    :pswitch_0
    check-cast p1, LO1/c;

    .line 17
    .line 18
    const-string v0, "$this$offset"

    .line 19
    .line 20
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Lk8/K1;->b:Lz0/t0;

    .line 24
    .line 25
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, LU0/d;

    .line 30
    .line 31
    iget p0, p0, LU0/d;->d:F

    .line 32
    .line 33
    invoke-static {p0}, Lqi/a;->b(F)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    const/4 p1, 0x0

    .line 38
    int-to-long v0, p1

    .line 39
    const/16 p1, 0x20

    .line 40
    .line 41
    shl-long/2addr v0, p1

    .line 42
    int-to-long p0, p0

    .line 43
    const-wide v2, 0xffffffffL

    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    and-long/2addr p0, v2

    .line 49
    or-long/2addr p0, v0

    .line 50
    new-instance v0, LO1/j;

    .line 51
    .line 52
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 53
    .line 54
    .line 55
    return-object v0

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
