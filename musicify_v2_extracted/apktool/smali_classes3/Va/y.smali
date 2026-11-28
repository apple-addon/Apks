.class public final synthetic LVa/y;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LO1/c;

.field public final synthetic b:Loi/a;

.field public final synthetic c:F

.field public final synthetic d:Lz0/q0;


# direct methods
.method public synthetic constructor <init>(LO1/c;Loi/a;FLz0/q0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVa/y;->a:LO1/c;

    .line 5
    .line 6
    iput-object p2, p0, LVa/y;->b:Loi/a;

    .line 7
    .line 8
    iput p3, p0, LVa/y;->c:F

    .line 9
    .line 10
    iput-object p4, p0, LVa/y;->d:Lz0/q0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LO1/c;

    .line 2
    .line 3
    const-string v0, "$this$offset"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LVa/y;->b:Loi/a;

    .line 9
    .line 10
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Ljava/lang/Number;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const v0, 0x3f59999a    # 0.85f

    .line 21
    .line 22
    .line 23
    iget v1, p0, LVa/y;->c:F

    .line 24
    .line 25
    mul-float/2addr v1, v0

    .line 26
    sub-float/2addr p1, v1

    .line 27
    iget-object p0, p0, LVa/y;->d:Lz0/q0;

    .line 28
    .line 29
    invoke-interface {p0}, Lz0/W;->a()F

    .line 30
    .line 31
    .line 32
    move-result p0

    .line 33
    sub-float/2addr p1, p0

    .line 34
    float-to-int p0, p1

    .line 35
    const/4 p1, 0x0

    .line 36
    int-to-long v0, p1

    .line 37
    const/16 p1, 0x20

    .line 38
    .line 39
    shl-long/2addr v0, p1

    .line 40
    int-to-long p0, p0

    .line 41
    const-wide v2, 0xffffffffL

    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    and-long/2addr p0, v2

    .line 47
    or-long/2addr p0, v0

    .line 48
    new-instance v0, LO1/j;

    .line 49
    .line 50
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method
